package agents;

import com.google.adk.agents.LlmAgent;
import com.google.adk.agents.LoopAgent;
import com.google.adk.agents.SequentialAgent;

public class StoryAgents {

    private static final String MODEL_NAME = "gemini-2.0-flash"; // Ensure this model is available

    // --- Define the individual LLM agents ---
    LlmAgent storyGenerator =
            LlmAgent.builder()
                    .name("StoryGenerator")
                    .model(MODEL_NAME)
                    .description("Generates the initial story.")
                    .instruction(
                            """
                                    You are a story writer. Write a short story (around 100 words) about a cat,
                                    based on the topic: {topic}
                                    """)
                    .inputSchema(null)
                    .outputKey("current_story") // Key for storing output in session state
                    .build();

    LlmAgent critic =
            LlmAgent.builder()
                    .name("Critic")
                    .model(MODEL_NAME)
                    .description("Critiques the story.")
                    .instruction(
                            """
                                    You are a story critic. Review the story: {current_story}. Provide 1-2 sentences of constructive criticism
                                    on how to improve it. Focus on plot or character.
                                    """)
                    .inputSchema(null)
                    .outputKey("criticism") // Key for storing criticism in session state
                    .build();

    LlmAgent reviser =
            LlmAgent.builder()
                    .name("Reviser")
                    .model(MODEL_NAME)
                    .description("Revises the story based on criticism.")
                    .instruction(
                            """
                                    You are a story reviser. Revise the story: {current_story}, based on the criticism: {criticism}. Output only the revised story.
                                    """)
                    .inputSchema(null)
                    .outputKey("current_story") // Overwrites the original story
                    .build();

    LlmAgent grammarCheck =
            LlmAgent.builder()
                    .name("GrammarCheck")
                    .model(MODEL_NAME)
                    .description("Checks grammar and suggests corrections.")
                    .instruction(
                            """
                                    You are a grammar checker. Check the grammar of the story: {current_story}. Output only the suggested
                                    corrections as a list, or output 'Grammar is good!' if there are no errors.
                                    """)
                    .outputKey("grammar_suggestions")
                    .build();

    LlmAgent toneCheck =
            LlmAgent.builder()
                    .name("ToneCheck")
                    .model(MODEL_NAME)
                    .description("Analyzes the tone of the story.")
                    .instruction(
                            """
                                    You are a tone analyzer. Analyze the tone of the story: {current_story}. Output only one word: 'positive' if
                                    the tone is generally positive, 'negative' if the tone is generally negative, or 'neutral'
                                    otherwise.
                                    """)
                    .outputKey("tone_check_result") // This agent's output determines the conditional flow
                    .build();

    LoopAgent loopAgent =
            LoopAgent.builder()
                    .name("CriticReviserLoop")
                    .description("Iteratively critiques and revises the story.")
                    .subAgents(critic, reviser)
                    .maxIterations(2)
                    .build();

    SequentialAgent sequentialAgent =
            SequentialAgent.builder()
                    .name("PostProcessing")
                    .description("Performs grammar and tone checks sequentially.")
                    .subAgents(grammarCheck, toneCheck)
                    .build();

    public LlmAgent getCritic() {
        return critic;
    }

    public LlmAgent getGrammarCheck() {
        return grammarCheck;
    }

    public LlmAgent getReviser() {
        return reviser;
    }

    public LlmAgent getStoryGenerator() {
        return storyGenerator;
    }

    public LlmAgent getToneCheck() {
        return toneCheck;
    }

    public LoopAgent getLoopAgent() {
        return loopAgent;
    }

    public SequentialAgent getSequentialAgent() {
        return sequentialAgent;
    }
}

package agents;

import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.GoogleSearchTool;

public class ResearchAgents {

    private final String GEMINI_MODEL = "gemini-2.0-flash";

    private final GoogleSearchTool googleSearchTool = new GoogleSearchTool();

    private LlmAgent researcherAgent1 = LlmAgent.builder()
            .name("RenewableEnergyResearcher")
            .model(GEMINI_MODEL)
            .instruction("""
                    You are an AI Research Assistant specializing in energy.
                    Research the latest advancements in 'renewable energy sources'.
                    Use the Google Search tool provided.
                    Summarize your key findings concisely (1-2 sentences).
                    Output *only* the summary.
                    """)
            .description("Researches renewable energy sources.")
            .tools(googleSearchTool)
            .outputKey("renewable_energy_result") // Store result in state
            .build();

    // Researcher 2: Electric Vehicles
    private LlmAgent researcherAgent2 = LlmAgent.builder()
            .name("EVResearcher")
            .model(GEMINI_MODEL)
            .instruction("""
                    You are an AI Research Assistant specializing in transportation.
                    Research the latest developments in 'electric vehicle technology'.
                    Use the Google Search tool provided.
                    Summarize your key findings concisely (1-2 sentences).
                    Output *only* the summary.
                    """)
            .description("Researches electric vehicle technology.")
            .tools(googleSearchTool)
            .outputKey("ev_technology_result") // Store result in state
            .build();

    // Researcher 3: Carbon Capture
    private LlmAgent researcherAgent3 = LlmAgent.builder()
            .name("CarbonCaptureResearcher")
            .model(GEMINI_MODEL)
            .instruction("""
                    You are an AI Research Assistant specializing in climate solutions.
                    Research the current state of 'carbon capture methods'.
                    Use the Google Search tool provided.
                    Summarize your key findings concisely (1-2 sentences).
                    Output *only* the summary.
                    """)
            .description("Researches carbon capture methods.")
            .tools(googleSearchTool)
            .outputKey("carbon_capture_result") // Store result in state
            .build();

    public LlmAgent getResearcherAgent1() {
        return researcherAgent1;
    }

    public LlmAgent getResearcherAgent2() {
        return researcherAgent2;
    }

    public LlmAgent getResearcherAgent3() {
        return researcherAgent3;
    }
}

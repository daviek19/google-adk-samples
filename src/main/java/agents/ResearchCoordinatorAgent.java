package agents;

import com.google.adk.agents.LlmAgent;
import com.google.adk.agents.ParallelAgent;
import com.google.adk.agents.SequentialAgent;


/***
 * The ResearchCoordinatorAgent Orchestrates the overall flow
 * This is the main agent that will be run. It first executes the ParallelAgent
 * to populate the state, and then executes the MergerAgent to produce the final output.
 */
public class ResearchCoordinatorAgent {
    private ParallelAgent parallelResearchAgent;
    private LlmAgent researchMergerAgent;

    public ResearchCoordinatorAgent() {
        this.parallelResearchAgent = new ParallelResearchAgent().initParallelResearchAgent();
        this.researchMergerAgent = new ResearchMergerAgent().initResearchMergerAgent();
    }

    public SequentialAgent InitResearchCoordinatorAgent() {
        SequentialAgent sequentialPipelineAgent =
                SequentialAgent.builder()
                        .name("SequentialResearchCoordinatorAgent")
                        .subAgents(parallelResearchAgent, researchMergerAgent)
                        .description("Coordinates parallel research and synthesizes the results.")
                        .build();

        return sequentialPipelineAgent;
    }

}

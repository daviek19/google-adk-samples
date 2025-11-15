package agents;

import com.google.adk.agents.LlmAgent;
import com.google.adk.agents.ParallelAgent;

/***
 *  The ParallelResearchAgent Runs researchers concurrently
 *  It orchestrates the concurrent execution of the researchers.
 *  It finishes once all researchers have completed and stored their results in state.
 */
public class ParallelResearchAgent {

    private LlmAgent researcherAgent1, researcherAgent2, researcherAgent3;

    public ParallelResearchAgent() {
        ResearchAgents researchAgent = new ResearchAgents();
        researcherAgent1 = researchAgent.getResearcherAgent1();
        researcherAgent2 = researchAgent.getResearcherAgent2();
        researcherAgent3 = researchAgent.getResearcherAgent3();
    }

    public ParallelAgent initParallelResearchAgent() {
        ParallelAgent parallelResearchAgent =
                ParallelAgent.builder()
                        .name("ParallelResearchAgent")
                        .subAgents(researcherAgent1, researcherAgent2, researcherAgent3)
                        .description("Runs multiple research agents in parallel to gather information.")
                        .build();

        return parallelResearchAgent;
    }
}

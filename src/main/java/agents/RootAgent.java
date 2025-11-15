package agents;

import com.google.adk.agents.BaseAgent;

/***
 * Entry point. This allows us to run our agent with Dev UI.
 */
public class RootAgent {

    // The ROOT_AGENT should be a global public static final variable.
    public static final BaseAgent ROOT_AGENT = initAgent();

    public static BaseAgent initAgent() {
        return new ResearchCoordinatorAgent().InitResearchCoordinatorAgent();
    }
}

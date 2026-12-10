package io.github.damiano_deorazi;

public class AppConfig {
    private String jiraURL;
    private String githubURL;

    public String getGithubURL() {
        return githubURL;
    }

    public void setGithubURL(String githubURL) {
        this.githubURL = githubURL;
    }

    public String getJiraURL() {
        return jiraURL;
    }

    public void setJiraURL(String jiraURL) {
        this.jiraURL = jiraURL;
    }
}

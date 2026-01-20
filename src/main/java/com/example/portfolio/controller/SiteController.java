
package com.example.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Controller
public class SiteController {

    @GetMapping({"/", "/index"})
    public String index(Model model) {
        model.addAttribute("name", "Latha T");
        model.addAttribute("role", "Senior Engineer — Product & Platform Engineering");
        model.addAttribute("location", "Bengaluru");
        model.addAttribute("focus", List.of(
                "Platform engineering", "Cloud-native architectures", "CI/CD", "SRE", "Observability", "Automation", "Security-by-default"));
        model.addAttribute("skills", Map.of(
                "Cloud", List.of("Azure", "AWS"),
                "Containers", List.of("Docker", "Kubernetes"),
                "IaC", List.of("Terraform", "Helm"),
                "CI/CD", List.of("GitHub Actions", "Azure DevOps", "ArgoCD"),
                "Languages", List.of("Java", "Python", "Bash"),
                "Data & Messaging", List.of("Postgres", "Redis", "Kafka"),
                "Observability", List.of("OpenTelemetry", "Prometheus", "Grafana", "Loki"),
                "Security", List.of("OIDC", "Secrets mgmt", "OPA")
        ));
        return "index";
    }

    @GetMapping("/projects")
    public String projects(Model model) {
        record Project(String slug, String title, String stack, String impact){}
        List<Project> projects = List.of(
                new Project("cicd-platform-migration", "Automated CI/CD Platform Migration",
                        "Kubernetes, GitHub Actions, ArgoCD, Terraform", "Reduced lead time and failures"),
                new Project("observability-as-a-service", "Observability-as-a-Service",
                        "OpenTelemetry, Prometheus, Grafana, Loki", "MTTR improved by 35%"),
                new Project("api-platform-hardening", "API Platform Hardening & Rate Limiting",
                        "Kong/Nginx, Redis, OAuth2/OIDC, K6", "p95 < 150ms; abuse prevented")
        );
        model.addAttribute("projects", projects);
        return "projects/list";
    }
}

package dev.brain.sandbox;

public final class RoutePolicy {
    public enum Route { LANGUAGE, INTRO, HOME }

    private RoutePolicy() {}

    public static Route route(boolean firstOpen, boolean organic,
                              boolean reopenLanguage, boolean reopenOnboarding) {
        if (firstOpen || (!organic && reopenLanguage)) return Route.LANGUAGE;
        // Deliberately incomplete: the sandbox PR will add the onboarding route.
        return Route.HOME;
    }
}

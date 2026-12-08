package dev.brain.sandbox;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public final class RoutePolicyTest {
    @Test public void firstOpenStartsAtLanguage() {
        assertEquals(RoutePolicy.Route.LANGUAGE, RoutePolicy.route(true, true, false, false));
    }

    @Test public void completedOrganicSessionGoesHome() {
        assertEquals(RoutePolicy.Route.HOME, RoutePolicy.route(false, true, false, false));
    }

    @Test public void nonOrganicOnboardingReopenStartsAtIntro() {
        assertEquals(RoutePolicy.Route.INTRO, RoutePolicy.route(false, false, false, true));
    }

    @Test public void languageTakesPriorityWhenBothReopenFlagsAreSet() {
        assertEquals(RoutePolicy.Route.LANGUAGE, RoutePolicy.route(false, false, true, true));
    }

    @Test public void organicSessionIgnoresReopenFlags() {
        assertEquals(RoutePolicy.Route.HOME, RoutePolicy.route(false, true, true, true));
    }

    @Test public void disabledReopenFlagsGoHome() {
        assertEquals(RoutePolicy.Route.HOME, RoutePolicy.route(false, false, false, false));
    }
}

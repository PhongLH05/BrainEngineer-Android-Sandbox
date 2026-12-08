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
}

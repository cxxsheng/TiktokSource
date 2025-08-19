package com.tt.miniapp.report.pagetimeline;

/* loaded from: classes4.dex */
public abstract class RouteType {
    public final String name;

    public String toString() {
        return this.name;
    }

    public static final class ColdBoot extends RouteType {
        public static final ColdBoot INSTANCE = new ColdBoot();

        public ColdBoot() {
            super("coldBoot");
        }
    }

    public static final class History extends RouteType {
        public static final History INSTANCE = new History();

        public History() {
            super("history");
        }
    }

    public static final class Launch extends RouteType {
        public static final Launch INSTANCE = new Launch();

        public Launch() {
            super("appLaunch");
        }
    }

    public static final class NavigateBack extends RouteType {
        public static final NavigateBack INSTANCE = new NavigateBack();

        public NavigateBack() {
            super("navigateBack");
        }
    }

    public static final class NavigateTo extends RouteType {
        public static final NavigateTo INSTANCE = new NavigateTo();

        public NavigateTo() {
            super("navigateTo");
        }
    }

    public static final class ReLaunch extends RouteType {
        public static final ReLaunch INSTANCE = new ReLaunch();

        public ReLaunch() {
            super("reLaunch");
        }
    }

    public static final class RedirectTo extends RouteType {
        public static final RedirectTo INSTANCE = new RedirectTo();

        public RedirectTo() {
            super("redirectTo");
        }
    }

    public static final class SwitchTab extends RouteType {
        public static final SwitchTab INSTANCE = new SwitchTab();

        public SwitchTab() {
            super("switchTab");
        }
    }

    public static final class WarmBoot extends RouteType {
        public static final WarmBoot INSTANCE = new WarmBoot();

        public WarmBoot() {
            super("warmBoot");
        }
    }

    public RouteType(String str) {
        this.name = str;
    }
}

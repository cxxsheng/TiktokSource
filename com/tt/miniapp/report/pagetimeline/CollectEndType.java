package com.tt.miniapp.report.pagetimeline;

/* loaded from: classes4.dex */
public abstract class CollectEndType {
    public final String name;

    public String toString() {
        return this.name;
    }

    public static final class Destroy extends CollectEndType {
        public static final Destroy INSTANCE = new Destroy();

        public Destroy() {
            super("destroy");
        }
    }

    public static final class Error extends CollectEndType {
        public static final Error INSTANCE = new Error();

        public Error() {
            super("error");
        }
    }

    public static final class Lcp extends CollectEndType {
        public static final Lcp INSTANCE = new Lcp();

        public Lcp() {
            super("lcp");
        }
    }

    public static final class Leave extends CollectEndType {
        public static final Leave INSTANCE = new Leave();

        public Leave() {
            super("leave");
        }
    }

    public static final class NoRoute extends CollectEndType {
        public static final NoRoute INSTANCE = new NoRoute();

        public NoRoute() {
            super("no_route");
        }
    }

    public static final class NotReady extends CollectEndType {
        public static final NotReady INSTANCE = new NotReady();

        public NotReady() {
            super("not_ready");
        }
    }

    public static final class Route extends CollectEndType {
        public static final Route INSTANCE = new Route();

        public Route() {
            super("route");
        }
    }

    public static final class Timeout extends CollectEndType {
        public static final Timeout INSTANCE = new Timeout();

        public Timeout() {
            super("timeout");
        }
    }

    public CollectEndType(String str) {
        this.name = str;
    }
}

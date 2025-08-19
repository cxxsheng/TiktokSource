package com.tt.miniapp.report.pagetimeline;

/* loaded from: classes4.dex */
public abstract class JsLoadStatus {
    public final String name;

    public String toString() {
        return this.name;
    }

    public static final class BeginEval extends JsLoadStatus {
        public static final BeginEval INSTANCE = new BeginEval();

        public BeginEval() {
            super("begin_eval");
        }
    }

    public static final class BeginLoad extends JsLoadStatus {
        public static final BeginLoad INSTANCE = new BeginLoad();

        public BeginLoad() {
            super("begin_load");
        }
    }

    public static final class EndEval extends JsLoadStatus {
        public static final EndEval INSTANCE = new EndEval();

        public EndEval() {
            super("end_eval");
        }
    }

    public static final class NotLoad extends JsLoadStatus {
        public static final NotLoad INSTANCE = new NotLoad();

        public NotLoad() {
            super("not_load");
        }
    }

    public JsLoadStatus(String str) {
        this.name = str;
    }
}

package com.tt.miniapp.report.pagetimeline;

/* loaded from: classes4.dex */
public abstract class DoubleReadyType {
    public final String name;

    public String toString() {
        return this.name;
    }

    public static final class Jsc extends DoubleReadyType {
        public static final Jsc INSTANCE = new Jsc();

        public Jsc() {
            super("jsc");
        }
    }

    public static final class Page extends DoubleReadyType {
        public static final Page INSTANCE = new Page();

        public Page() {
            super("page");
        }
    }

    public DoubleReadyType(String str) {
        this.name = str;
    }
}

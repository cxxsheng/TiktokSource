package com.bytedance.bdp.app.miniapp.pkg.base;

/* loaded from: classes4.dex */
public abstract class PkgSourceType {
    public final String LIZ;

    public final String toString() {
        return this.LIZ;
    }

    public static final class Local extends PkgSourceType {
        public static final Local INSTANCE = new Local();

        public Local() {
            super("Local");
        }
    }

    public static final class Net extends PkgSourceType {
        public static final Net INSTANCE = new Net();

        public Net() {
            super("Net");
        }
    }

    public PkgSourceType(String str) {
        this.LIZ = str;
    }
}

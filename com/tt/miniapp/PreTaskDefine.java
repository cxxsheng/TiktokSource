package com.tt.miniapp;

/* loaded from: classes4.dex */
public abstract class PreTaskDefine {
    public final boolean canExcluded;
    public final int level;
    public final String name;

    public static final class BASE_INIT extends PreTaskDefine {
        public static final BASE_INIT INSTANCE = new BASE_INIT();

        public BASE_INIT() {
            super(1, "base_init", false);
        }
    }

    public static final class CHILD_ASYNC_INIT extends PreTaskDefine {
        public static final CHILD_ASYNC_INIT INSTANCE = new CHILD_ASYNC_INIT();

        public CHILD_ASYNC_INIT() {
            super(4, "child_async_init", true);
        }
    }

    public static final class CHILD_JSC extends PreTaskDefine {
        public static final CHILD_JSC INSTANCE = new CHILD_JSC();

        public CHILD_JSC() {
            super(5, "child_jsc", true);
        }
    }

    public static final class CHILD_WEB extends PreTaskDefine {
        public static final CHILD_WEB INSTANCE = new CHILD_WEB();

        public CHILD_WEB() {
            super(5, "child_web", true);
        }
    }

    public static final class CREATE_PROCESS extends PreTaskDefine {
        public static final CREATE_PROCESS INSTANCE = new CREATE_PROCESS();

        public CREATE_PROCESS() {
            super(3, "create_process", false);
        }
    }

    public static final class MAIN_ASYNC_INIT extends PreTaskDefine {
        public static final MAIN_ASYNC_INIT INSTANCE = new MAIN_ASYNC_INIT();

        public MAIN_ASYNC_INIT() {
            super(2, "main_async_init", true);
        }
    }

    public static final class MAIN_JSC extends PreTaskDefine {
        public static final MAIN_JSC INSTANCE = new MAIN_JSC();

        public MAIN_JSC() {
            super(3, "main_jsc", true);
        }
    }

    public static final class MAIN_WEB extends PreTaskDefine {
        public static final MAIN_WEB INSTANCE = new MAIN_WEB();

        public MAIN_WEB() {
            super(3, "main_web", true);
        }
    }

    public static final class META_PKG extends PreTaskDefine {
        public static final META_PKG INSTANCE = new META_PKG();

        public META_PKG() {
            super(2, "meta_pkg", false);
        }
    }

    public static final class SDK_PLUGIN extends PreTaskDefine {
        public static final SDK_PLUGIN INSTANCE = new SDK_PLUGIN();

        public SDK_PLUGIN() {
            super(0, "sdk_plugin", false);
        }
    }

    public PreTaskDefine(int i, String str, boolean z) {
        this.level = i;
        this.name = str;
        this.canExcluded = z;
    }
}

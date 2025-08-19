package com.lynx.tasm;

/* loaded from: classes46.dex */
public class LynxEnvLazyInitializer {
    public static Initializer sInitializer;

    public interface Initializer {
        void init();
    }

    public static Initializer getsInitializer() {
        return sInitializer;
    }

    public static void setLazyInitializer(Initializer initializer) {
        sInitializer = initializer;
    }
}

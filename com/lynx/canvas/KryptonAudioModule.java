package com.lynx.canvas;

import X.InterfaceC1765750vwQ;

/* loaded from: classes30.dex */
public abstract class KryptonAudioModule extends KryptonModule {

    /* loaded from: classes13.dex */
    public enum AudioStatus {
        INIT,
        PAUSE,
        RESUME,
        DESTROY
    }

    public static String moduleName() {
        return "audio";
    }

    public abstract String engineType();

    public abstract boolean loadAudioEffectModule(String str);

    public abstract boolean loadAudioModule();

    public abstract void setStatusListener(InterfaceC1765750vwQ interfaceC1765750vwQ);

    public abstract boolean startAudioEngine(KryptonApp kryptonApp);
}

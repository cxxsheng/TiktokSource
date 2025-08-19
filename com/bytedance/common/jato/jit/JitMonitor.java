package com.bytedance.common.jato.jit;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes21.dex */
public class JitMonitor {
    public boolean inited;

    public static class InstanceHolder {
        public static final JitMonitor INSTANCE = new JitMonitor();
    }

    private native String nativeDumpJit();

    private native String nativeDumpProfileSaver();

    private native boolean nativeInit();

    public static JitMonitor getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public String dumpJit() {
        if (!this.inited) {
            return null;
        }
        return nativeDumpJit();
    }

    public String dumpProfileSaver() {
        if (!this.inited) {
            return null;
        }
        return nativeDumpProfileSaver();
    }

    public JitMonitor() {
        boolean z;
        if (JatoNativeLoader.loadLibrary() && nativeInit()) {
            z = true;
        } else {
            z = false;
        }
        this.inited = z;
    }
}

package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes11.dex */
public interface INLEListenerCompile {
    void onCompileDone();

    void onCompileError(int i, int i2, float f, String str);

    void onCompileProgress(float f);
}

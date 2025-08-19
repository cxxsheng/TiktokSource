package com.bytedance.ies.cutsame.veadapter;

/* loaded from: classes.dex */
public interface CompileListener {
    void onCompileDone();

    void onCompileError(int i, int i2, float f, String str);

    void onCompileProgress(float f);
}

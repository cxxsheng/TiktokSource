package com.bytedance.bdp.serviceapi.hostimpl.video;

/* loaded from: classes30.dex */
public interface BdpVideoEditorListener {
    void onCompileDone();

    void onCompileError(int i, int i2, float f, String str);

    void onProgress(float f);
}

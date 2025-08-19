package com.bytedance.android.xferrari.livecore;

/* loaded from: classes.dex */
public interface LiveCoreEventCallback {
    void onLiveCoreError(int i, int i2, Exception exc);

    void onLiveCoreInfo(int i, int i2, int i3);

    void onSEIDataReceive(String str);

    void onVideoFilterError(int i, String str);

    void onVideoFilterMessageReceived(int i, int i2, int i3, String str);
}

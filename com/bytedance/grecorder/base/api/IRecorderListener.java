package com.bytedance.grecorder.base.api;

/* loaded from: classes30.dex */
public interface IRecorderListener {
    void onError(int i, String str);

    void onResume();

    void onStart();

    void onStop();
}

package com.tt.miniapp.livecast.core;

/* loaded from: classes4.dex */
public interface ILiveCastStateListener {
    void onLiveCastException(String str);

    void onLiveCastPause();

    void onLiveCastResume();

    void onLiveCastStart();

    void onLiveCastStop(String str);
}

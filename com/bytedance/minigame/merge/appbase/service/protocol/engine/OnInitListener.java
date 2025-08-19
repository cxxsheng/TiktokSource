package com.bytedance.minigame.merge.appbase.service.protocol.engine;

/* loaded from: classes30.dex */
public interface OnInitListener {
    void firstPaintCallback();

    void maybeGameLoaded(long j, float f);

    void onHandle(String str);

    void onSetupError(Exception exc);
}

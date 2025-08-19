package com.bytedance.android.livesdkapi.service;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.platformplayer.layout.LivePlayerEvent;

/* loaded from: classes16.dex */
public interface IFeedRevenueContext {
    boolean getInnerMovePlayer();

    LiveData<LivePlayerEvent> getPlayerEvent();

    void requestPlayerRelayout(boolean z, int i, boolean z2, int i2);
}

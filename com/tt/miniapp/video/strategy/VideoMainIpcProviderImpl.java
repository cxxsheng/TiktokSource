package com.tt.miniapp.video.strategy;

import com.ss.ttvideoengine.TTVideoEngine;

/* loaded from: classes30.dex */
public final class VideoMainIpcProviderImpl implements VideoMainIpcProvider {
    @Override // com.tt.miniapp.video.strategy.VideoMainIpcProvider
    public float getNetworkSpeed() {
        return TTVideoEngine.getNetworkSpeedFromPredictor();
    }
}

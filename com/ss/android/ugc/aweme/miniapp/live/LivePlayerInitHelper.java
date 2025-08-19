package com.ss.android.ugc.aweme.miniapp.live;

import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerClientPool;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp.ad.LivePlayerHostServiceImpl;

/* loaded from: classes40.dex */
public final class LivePlayerInitHelper {
    public static final LivePlayerInitHelper INSTANCE = new LivePlayerInitHelper();
    public static volatile boolean isLivePlayerInitialized;

    public final boolean isLivePlayerInitialized() {
        return isLivePlayerInitialized;
    }

    private final boolean isLivePluginAvailable() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.isLiveAvailable()) {
            return true;
        }
        return false;
    }

    public final synchronized void tryInitLivePlayer() {
        if (isLivePlayerInitialized) {
            return;
        }
        if (!isLivePluginAvailable()) {
            return;
        }
        isLivePlayerInitialized = true;
        LivePlayer.playerService().inject(new LivePlayerHostServiceImpl(), true);
        ServiceManager.registerService(ILivePlayerClientPool.class, LivePlayerClientPool.INSTANCE);
    }
}

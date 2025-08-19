package com.ss.bytertc.engine.live;

import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes8.dex */
public class MixedStreamSyncControlConfig {
    public int baseStreamStartDelayMs;
    public MixedStreamSyncStrategy syncStrategy = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_NO_SYNC;
    public int maxCacheTimeMs = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    public boolean videoNeedSdkMix = true;
    public String baseUserID = "";
    public String baseRoomID = "";
    public MixedStreamVideoType baseStreamType = MixedStreamVideoType.MIXED_STREAM_VIDEO_TYPE_MAIN;
}

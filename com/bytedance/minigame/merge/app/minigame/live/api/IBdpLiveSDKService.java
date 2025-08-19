package com.bytedance.minigame.merge.app.minigame.live.api;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.minigame.merge.app.minigame.live.api.audience.ILiveAudience;
import com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMessage;
import com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream;

/* loaded from: classes35.dex */
public interface IBdpLiveSDKService extends IBdpService {
    void canStartLive(IActionCallback iActionCallback);

    void destroy();

    ILiveAudience getAudienceModule();

    ILiveMessage getMessageModule();

    ILivePushStream getPushStream();

    void initTTLiveSDK(IActionCallback iActionCallback);
}

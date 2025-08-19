package com.bytedance.android.livesdkapi.minigame;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.broadcast.BroadcastMiniGameService")
/* loaded from: classes25.dex */
public interface IBroadcastMiniGameService extends IService {
    void authorize(Context context, AuthorizeCallback authorizeCallback);

    void canStartLive(CanStartLiveCallback canStartLiveCallback);

    IAudienceModule getAudienceModule();

    IMessageModule getMessageModule();

    IPushStream getPushStream();

    void initTTLiveSDK(InitLiveSDKCallback initLiveSDKCallback);

    void onDestroy();

    void twoElementAuth(TwoElementAuthCallback twoElementAuthCallback);
}

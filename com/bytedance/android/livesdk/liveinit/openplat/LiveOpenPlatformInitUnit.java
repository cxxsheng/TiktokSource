package com.bytedance.android.livesdk.liveinit.openplat;

import X.C1484630od0;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdkapi.openplatform.IOpenPlatformOuterService;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class LiveOpenPlatformInitUnit extends AbsLiveInitUnit {
    public static final LiveOpenPlatformInitUnit INSTANCE = new LiveOpenPlatformInitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveOpenPlatformInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_INIT;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        C1484630od0.LIZ(IOpenPlatformAnchorService.class, AFLambdaS328S0000000_30.get$arr$(436));
        C1484630od0.LIZ(IOpenPlatformAudienceService.class, AFLambdaS328S0000000_30.get$arr$(437));
        LiveServiceProviderManager.LIZ(IOpenPlatformOuterService.class, AFLambdaS328S0000000_30.get$arr$(438));
        C1484630od0.LIZ(IOpenPlatformMgAnchorService.class, AFLambdaS328S0000000_30.get$arr$(439));
        C1484630od0.LIZ(IOpenPlatformMgAudienceService.class, AFLambdaS328S0000000_30.get$arr$(440));
    }
}

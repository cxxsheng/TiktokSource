package com.bytedance.android.livesdk.liveinit.other;

import X.C1484630od0;
import X.C1775106qY;
import X.C442650HHg;
import X.InterfaceC18559078o;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.live.base.service.IVSReportService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractSourceManager;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.livepullstream.api.ICastScreenStreamService;
import com.bytedance.android.live.search.api.ILiveSearchService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.skin.SkinPreloader;
import com.bytedance.android.livesdkapi.service.vs.IVSVideoService;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class LiveOtherInitUnit extends AbsLiveInitUnit {
    public static final LiveOtherInitUnit INSTANCE = new LiveOtherInitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveOtherInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_INIT;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        LiveServiceProviderManager.LIZ(IVSReportService.class, AFLambdaS299S0000000_3.get$arr$(317));
        LiveServiceProviderManager.LIZ(IVSPlayerService.class, AFLambdaS299S0000000_3.get$arr$(318));
        C1484630od0.LIZ(IInteractGameService.class, AFLambdaS328S0000000_30.get$arr$(441));
        LiveServiceProviderManager.LIZ(IInteractGameMonitorService.class, AFLambdaS328S0000000_30.get$arr$(442));
        LiveServiceProviderManager.LIZ(IInteractSourceManager.class, AFLambdaS328S0000000_30.get$arr$(443));
        LiveServiceProviderManager.LIZ(ILiveSearchService.class, AFLambdaS302S0000000_6.get$arr$(275));
        C1484630od0.LIZ(IVSVideoService.class, AFLambdaS299S0000000_3.get$arr$(319));
        LiveServiceProviderManager.LIZ(ICastScreenStreamService.class, AFLambdaS306S0000000_10.get$arr$(15));
        LiveServiceProviderManager.LIZ(InterfaceC18559078o.class, AFLambdaS299S0000000_3.get$arr$(320));
        if (LiveFlavorUtils.isDouyinOnly) {
            C1484630od0.LIZIZ("com.bytedance.android.format.service.FormatSDKService", null);
        }
        SkinPreloader.fetchSkinList(true, LiveFlavorUtils.isDouyin);
        C442650HHg.LIZ().registerActivityLifecycleCallbacks(ActivityUtil.LJ);
        int i = C1775106qY.LIZ;
    }
}

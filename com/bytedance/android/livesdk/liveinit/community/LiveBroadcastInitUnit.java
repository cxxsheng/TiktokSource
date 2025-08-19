package com.bytedance.android.livesdk.liveinit.community;

import X.C1484630od0;
import X.C14NB;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.live.broadcast.BroadcastInitService;
import com.bytedance.android.live.broadcast.api.scope.global.IBroadcastInitService;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class LiveBroadcastInitUnit extends AbsLiveInitUnit {
    public static final LiveBroadcastInitUnit INSTANCE = new LiveBroadcastInitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveBroadcastInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_INIT;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        ServiceManager.registerService(IBroadcastInitService.class, new BroadcastInitService());
        LiveServiceProviderManager.LIZ(IPushStreamService.class, AFLambdaS312S0000000_15.get$arr$(201));
        LivePluginSPIManager livePluginSPIManager = LivePluginSPIManager.LJFF;
        C14NB c14nb = new C14NB() { // from class: X.0oEX
            @Override // X.C14NB
            public final void LIZ() {
                C1484630od0.LIZIZ("com.bytedance.android.live.broadcast.viewmodel.dialog.BroadcastDialogManager", "com.bytedance.android.live.broadcast.api.dummy.BroadcastDialogManagerDummy");
            }
        };
        livePluginSPIManager.getClass();
        LivePluginSPIManager.LJ(c14nb);
        if (LiveFlavorUtils.isDouyin && !LiveFlavorUtils.isDylite) {
            LivePluginSPIManager.LJ(new C14NB() { // from class: X.0oEY
                @Override // X.C14NB
                public final void LIZ() {
                    C1484630od0.LIZIZ("com.bytedance.android.live.broadcast.BroadcastMiniGameService", null);
                }
            });
        }
        LiveServiceProviderManager.LIZ(ILiveBroadcastSDKService.class, AFLambdaS328S0000000_30.get$arr$(408));
        C1484630od0.LIZIZ("com.bytedance.android.live.broadcast.BroadcastService", "com.bytedance.android.live.broadcast.api.dummy.BroadcastServiceDummy");
        C1484630od0.LIZIZ("com.bytedance.android.live.broadcast.ScopeCollectBroadcastService", "com.bytedance.android.live.broadcast.api.dummy.ScopeCollectServiceDummy");
    }
}

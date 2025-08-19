package com.bytedance.android.livesdk.liveinit.multilink;

import X.C1487030ogs;
import X.C1487060ogv;
import com.bytedance.android.live.multilink.external.api.IMultiLinkService;
import com.bytedance.android.live.soloktv.ISoloKtvService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.live.livelink.kmp.impl.core.instance.AndroidLiveLinkService;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;

/* loaded from: classes25.dex */
public final class LiveMultiLinkInitUnit extends AbsLiveInitUnit {
    public static final LiveMultiLinkInitUnit INSTANCE = new LiveMultiLinkInitUnit();
    public static final C1487030ogs serviceInitializer = new C1487030ogs();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveMultiLinkInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_INIT;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        ServiceManager.registerService(IMultiLinkService.class, new C1487060ogv());
        ServiceManager.LJIIIZ(IKtvService.class, AFLambdaS312S0000000_15.get$arr$(202));
        ServiceManager.LJIIIZ(ISoloKtvService.class, AFLambdaS312S0000000_15.get$arr$(203));
        serviceInitializer.LIZJ();
        new AndroidLiveLinkService();
    }
}

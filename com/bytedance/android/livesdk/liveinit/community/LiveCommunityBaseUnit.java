package com.bytedance.android.livesdk.liveinit.community;

import X.C1484630od0;
import X.InterfaceC939760aSB;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.profile.api.IProfileService;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.dsl.api.IDSLManagerService;
import com.bytedance.android.livesdk.dslservice.DSLServiceImpl;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.service.RoomReadOnlyHookSet;
import com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService;
import com.vivo.push.BuildConfig;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class LiveCommunityBaseUnit extends AbsLiveInitUnit {
    public static final LiveCommunityBaseUnit INSTANCE = new LiveCommunityBaseUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveCommunityInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_INIT;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        C1484630od0.LIZIZ("com.bytedance.android.livesdk.projectmode.LiveSdkProjectModeServiceImpl", "com.bytedance.android.livesdk.projectmode.LiveSdkProjectModeServiceDummy");
        C1484630od0.LIZ(IBaseLiveActionHandler.class, AFLambdaS328S0000000_30.get$arr$(409));
        LiveServiceProviderManager.LIZ(ILiveSDKService.class, AFLambdaS328S0000000_30.get$arr$(410));
        LiveServiceProviderManager.LIZ(IHostFeed.class, AFLambdaS328S0000000_30.get$arr$(411));
        LiveServiceProviderManager.LIZ(IProfileService.class, AFLambdaS320S0000000_22.get$arr$(502));
        LiveServiceProviderManager.LIZ(IUserServiceV2.class, AFLambdaS299S0000000_3.get$arr$(304));
        C1484630od0.LIZ(IRoomModuleService.class, AFLambdaS320S0000000_22.get$arr$(503));
        new RoomReadOnlyHookSet();
        LiveServiceProviderManager.LIZ(IInternalFollowTool.class, AFLambdaS328S0000000_30.get$arr$(412));
        C1484630od0.LIZIZ("com.bytedance.android.livesdk.utils.SaaSEmptyStub", null);
        LiveServiceProviderManager.LIZ(InterfaceC939760aSB.class, AFLambdaS320S0000000_22.get$arr$(BuildConfig.VERSION_CODE));
        C1484630od0.LIZ(ILiveAudienceSDKService.class, AFLambdaS302S0000000_6.get$arr$(274));
        C1484630od0.LIZ(IInteractService.class, AFLambdaS302S0000000_6.get$arr$(273));
        ServiceManager.registerService(IDSLManagerService.class, new DSLServiceImpl());
    }
}

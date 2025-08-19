package com.bytedance.gamecp.cloudgame_impl.providerv2;

import O.O;
import X.C123Y;
import X.C124M;
import X.C124W;
import X.C129P;
import X.C197348123b;
import X.C197349123c;
import X.C19758012Bz;
import X.C19776212Iz;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.BootConfigResponse;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class CGBootConfigProvider extends C123Y implements C129P {
    public static boolean c;
    public static final Lazy<Boolean> d = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(28));
    public BootConfigResponse b;

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        this.a = null;
        this.b = null;
    }

    public final void LJJJJZI() {
        IXPlayApiForLive.CloudGameState cloudGameState;
        Object objCreateFailure;
        C124M c124mLIZIZ;
        C124W c124wLIZIZ;
        String businessExtra;
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        C19758012Bz c19758012Bz = this.a;
        String businessExtra2 = null;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
            cloudGameState = iXPlayApiForLive.getCloudGameState();
        } else {
            cloudGameState = null;
        }
        try {
            Gson gson = C19776212Iz.LIZJ;
            if (cloudGameState != null) {
                businessExtra = cloudGameState.getBusinessExtra();
            } else {
                businessExtra = null;
            }
            objCreateFailure = (BootConfigResponse) gson.fromJson(businessExtra, BootConfigResponse.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.CGBootConfigProvider", "parseBootConfigResponse", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        BootConfigResponse bootConfigResponse = (BootConfigResponse) objCreateFailure;
        this.b = bootConfigResponse;
        if (bootConfigResponse != null) {
            C19758012Bz c19758012Bz2 = this.a;
            if (c19758012Bz2 != null && (c124wLIZIZ = C197349123c.LIZIZ(c19758012Bz2)) != null) {
                c124wLIZIZ.LJJJZ(bootConfigResponse);
                return;
            }
            return;
        }
        C19758012Bz c19758012Bz3 = this.a;
        if (c19758012Bz3 == null || (c124mLIZIZ = C197348123b.LIZIZ(c19758012Bz3)) == null) {
            return;
        }
        int status = CloudGameCloseStatus.FAIL.getStatus();
        if (cloudGameState != null) {
            businessExtra2 = cloudGameState.getBusinessExtra();
        }
        c124mLIZIZ.LJIIJJI(status, O.C("businessExtra: ", businessExtra2));
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.b = null;
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.b = null;
    }
}

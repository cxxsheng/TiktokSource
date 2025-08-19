package com.bytedance.gamecp.cloudgame_impl.helper.performance.precise;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C125D;
import X.C125E;
import X.InterfaceC197421125w;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PreciseExposureHelper extends AbstractC197420125v {
    public static final Lazy<C125E> c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(247));
    public static final Lazy<C125D> d = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(246));

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        PreciseMatchHelper.LIZ.clear();
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        PreciseMatchHelper.LIZ.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreciseExposureHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
    }

    @Override // X.AbstractC197420125v
    public final void LJII(Integer num, String str, boolean z) {
        String core;
        String str2;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        IXPlayApiForLive.CloudGameState cloudGameState;
        IXPlayApiForLive iXPlayApiForLiveLJFF2;
        IXPlayApiForLive.CloudGameState cloudGameState2;
        if (z) {
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            if (interfaceC197421125w == null || (iXPlayApiForLiveLJFF2 = interfaceC197421125w.LJFF()) == null || (cloudGameState2 = iXPlayApiForLiveLJFF2.getCloudGameState()) == null || (core = cloudGameState2.getCore()) == null) {
                core = "";
            }
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w2.LJFF()) != null && (cloudGameState = iXPlayApiForLiveLJFF.getCloudGameState()) != null && cloudGameState.LJIIIZ == 3) {
                str2 = "llama";
            } else {
                str2 = "rtc";
            }
            try {
                PreciseMatchHelper.LIZJ(core, str2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.h.pe.precise.pre104", "oinres", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}

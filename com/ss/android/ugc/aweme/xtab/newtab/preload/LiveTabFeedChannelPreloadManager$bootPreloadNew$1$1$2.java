package com.ss.android.ugc.aweme.xtab.newtab.preload;

import X.C384370EvQ;
import X.C778310UYg;
import X.C932210aG0;
import X.C932400aGJ;
import X.C932530aGW;
import X.C932790aGw;
import X.C933210aHc;
import X.C933560aIB;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$2", f = "LiveTabFeedChannelPreloadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $enterParams;
    public final /* synthetic */ RefreshMethod $preloadMethod;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$2(RefreshMethod refreshMethod, Bundle bundle, Continuation<? super LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$2> continuation) {
        super(2, continuation);
        this.$preloadMethod = refreshMethod;
        this.$enterParams = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$2(this.$preloadMethod, this.$enterParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ISkylightViewModel iSkylightViewModel;
        ISkylightViewModel iSkylightViewModel2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C932400aGJ c932400aGJ = C932400aGJ.LIZ;
            C932400aGJ.LIZJ(this.$preloadMethod, this.$enterParams);
            Bundle bundle = this.$enterParams;
            C778310UYg c778310UYg = new C778310UYg(null);
            c932400aGJ.LIZ(c778310UYg, bundle);
            HashMap<String, String> map = c778310UYg.LIZ;
            try {
                C384370EvQ c384370EvQLIZ = C933210aHc.LIZ(this.$preloadMethod);
                if (c384370EvQLIZ != null) {
                    C932530aGW.LJ("kmp_skylight", "use kmp preload");
                    C932790aGw c932790aGw = C932210aG0.LJFF;
                    if (c932790aGw != null && (iSkylightViewModel2 = c932790aGw.LIZIZ().LJIIJ) != null) {
                        iSkylightViewModel2.LJIIIIZZ(c384370EvQLIZ, map);
                    }
                }
                if (C933560aIB.LJI.LIZIZ()) {
                    C932530aGW.LIZIZ("liveTabMinify", "liveTab preload init: ");
                    C932790aGw c932790aGw2 = C932210aG0.LJFF;
                    if (c932790aGw2 != null && (iSkylightViewModel = c932790aGw2.LIZIZ().LJIIJ) != null) {
                        iSkylightViewModel.LJIIJ();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.pre1.LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C932530aGW.LIZLLL("kmp_skylight", "eeeee", e);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

package com.ss.android.ugc.aweme.dsp.download;

import X.C12OC;
import X.C12PE;
import X.C12XE;
import X.C19883912kE;
import X.C2199171AvQ;
import Y.AConsumerS126S0100000_39;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.dsp.download.ClearDownloadCacheInitTask$run$1$1", f = "ClearDownloadCacheInitTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes35.dex */
public final class ClearDownloadCacheInitTask$run$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public ClearDownloadCacheInitTask$run$1$1(Continuation<? super ClearDownloadCacheInitTask$run$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClearDownloadCacheInitTask$run$1$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                if (!LunaDownloadUtils.LIZJ && !LunaDownloadUtils.LIZLLL) {
                    LunaDownloadUtils.LIZIZ(false);
                } else {
                    GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_DETAIL_GUIDE_DIALOG);
                    if (C12PE.LIZ().LIZ()) {
                        String zlinkId = C12XE.LIZLLL(guideUseLunaSceneLIZ).LIZ;
                        String channelName = guideUseLunaSceneLIZ.getChannelName();
                        Intrinsics.checkNotNullParameter(zlinkId, "zlinkId");
                        C19883912kE.LIZ.getLunaDownloadInfo(zlinkId, channelName, ProfileManager.VERSION).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(203), 125), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(204), 125));
                    } else {
                        LunaDownloadUtils.LIZIZ(false);
                        C12OC.LJFF();
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.do.ClearDownloadCacheInitTask$run$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

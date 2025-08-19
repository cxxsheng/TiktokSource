package com.ss.android.ugc.aweme.ml.video.channel.pad;

import X.C2202821B3d;
import X.C2202831B3e;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheFromType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.MLVideoTabLandingConfigChangeListener$refreshCache$1", f = "MPFMLVideoTabLandingComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class MLVideoTabLandingConfigChangeListener$refreshCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public MLVideoTabLandingConfigChangeListener$refreshCache$1(Continuation<? super MLVideoTabLandingConfigChangeListener$refreshCache$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MLVideoTabLandingConfigChangeListener$refreshCache$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String imprId;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                if (strTryGetDeviceId != null && strTryGetDeviceId.length() != 0) {
                    OutFlowParams outFlowParams = new OutFlowParams(0);
                    outFlowParams.LIZIZ = 100;
                    outFlowParams.LIZ = true;
                    outFlowParams.LJ(PullType.FIRST_PAGE_PRELOAD);
                    C2202831B3e c2202831B3eLIZIZ = outFlowParams.LIZIZ();
                    MLViewChannelResponse mLViewChannelResponse = (MLViewChannelResponse) C2202821B3d.LIZ(c2202831B3eLIZIZ.LIZ, c2202831B3eLIZIZ.LIZIZ).execute().body();
                    LogPbBean logPb = mLViewChannelResponse.getLogPb();
                    if (logPb == null || (imprId = logPb.getImprId()) == null) {
                        imprId = "";
                    }
                    Lazy lazy = CacheRepository.LIZ;
                    List<Aweme> cards = mLViewChannelResponse.getFeedList();
                    if (cards == null) {
                        cards = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CacheFromType fromType = CacheFromType.FIRST_DATA;
                    Intrinsics.checkNotNullParameter(cards, "cards");
                    Intrinsics.checkNotNullParameter(fromType, "fromType");
                    CacheRepository.LIZ().LJIIL(cards, fromType, imprId);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.pad1.MLVideoTabLandingConfigChangeListener$refreshCache$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

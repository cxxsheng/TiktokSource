package com.ss.android.ugc.aweme.ml.video.channel.tab;

import X.C020E;
import X.C09IB;
import X.C21331418Td;
import X.C2202831B3e;
import X.C410180Fvx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.tab.MLFeedPreloadRepository$onRequestRelatedVideo$1", f = "MLFeedPreloadRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class MLFeedPreloadRepository$onRequestRelatedVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Long $authorId;
    public final /* synthetic */ String $groupId;
    public final /* synthetic */ C2202831B3e $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLFeedPreloadRepository$onRequestRelatedVideo$1(String str, Long l, C2202831B3e c2202831B3e, Continuation<? super MLFeedPreloadRepository$onRequestRelatedVideo$1> continuation) {
        super(2, continuation);
        this.$groupId = str;
        this.$authorId = l;
        this.$params = c2202831B3e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MLFeedPreloadRepository$onRequestRelatedVideo$1(this.$groupId, this.$authorId, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        SsResponse<C020E> ssResponseExecute;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$groupId;
            Long l = this.$authorId;
            C2202831B3e c2202831B3e = this.$params;
            try {
                C21331418Td.LIZLLL();
                try {
                    MLVideoChannelApi.LIZ.getClass();
                    ssResponseExecute = MLVideoChannelApi.Companion.LIZJ.getMediumRelatedVideo(1, 0, str, str, 1, l.longValue()).execute();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.tab.MLFeedPreloadRepository$onRequestRelatedVideo$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    objCreateFailure = C09IB.LIZ(e);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.tab.MLFeedPreloadRepository$onRequestRelatedVideo$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (ssResponseExecute.isSuccessful()) {
                C020E c020eBody = ssResponseExecute.body();
                Intrinsics.checkNotNullExpressionValue(c020eBody, "body(...)");
                C020E c020e = c020eBody;
                C21331418Td.LIZJ("MLFeedPreloadRepository onRequestRelatedVideo");
                List<C410180Fvx> listLIZIZ = c020e.LIZIZ();
                MLFeedPreloadRepository.LJII = listLIZIZ;
                objCreateFailure = MLFeedPreloadRepository.LIZ(listLIZIZ, c2202831B3e);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1869exceptionOrNullimpl(objCreateFailure);
                return Unit.INSTANCE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unexpected response code: ");
            sb.append(ssResponseExecute.code());
            throw new Exception(StringBuilderCache.release(sb));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

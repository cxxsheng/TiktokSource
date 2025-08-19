package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils;

import X.C1046970dF6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoListRepository$loadMoreVideos$2", f = "KolVideoListRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class KolVideoListRepository$loadMoreVideos$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ECKolVideoListResponse>, Object> {
    public final /* synthetic */ C1046970dF6 $requestParams;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KolVideoListRepository$loadMoreVideos$2(C1046970dF6 c1046970dF6, Continuation<? super KolVideoListRepository$loadMoreVideos$2> continuation) {
        super(2, continuation);
        this.$requestParams = c1046970dF6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        KolVideoListRepository$loadMoreVideos$2 kolVideoListRepository$loadMoreVideos$2 = new KolVideoListRepository$loadMoreVideos$2(this.$requestParams, continuation);
        kolVideoListRepository$loadMoreVideos$2.L$0 = obj;
        return kolVideoListRepository$loadMoreVideos$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ECKolVideoListResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ECKolVideoListResponse eCKolVideoListResponseCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1046970dF6 c1046970dF6 = this.$requestParams;
            try {
                eCKolVideoListResponseCreateFailure = KolVideoListRepository.b.loadMoreVideos(c1046970dF6.LIZ, c1046970dF6.LIZIZ, c1046970dF6.LIZJ, c1046970dF6.LIZLLL).execute().body();
                Result.m1866constructorimpl(eCKolVideoListResponseCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.eck.ut.KolVideoListRepository$loadMoreVideos$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                eCKolVideoListResponseCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(eCKolVideoListResponseCreateFailure);
            }
            if (Result.m1872isFailureimpl(eCKolVideoListResponseCreateFailure)) {
                return null;
            }
            return eCKolVideoListResponseCreateFailure;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

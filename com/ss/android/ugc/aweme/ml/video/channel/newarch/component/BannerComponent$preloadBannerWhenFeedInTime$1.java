package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B4M;
import X.C21331418Td;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelBannerCardsBean;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent$preloadBannerWhenFeedInTime$1", f = "BannerComponent.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BannerComponent$preloadBannerWhenFeedInTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BannerComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerComponent$preloadBannerWhenFeedInTime$1(BannerComponent bannerComponent, Continuation<? super BannerComponent$preloadBannerWhenFeedInTime$1> continuation) {
        super(2, continuation);
        this.this$0 = bannerComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BannerComponent$preloadBannerWhenFeedInTime$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Integer numBoxInt2 = null;
        boolean z = true;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C21331418Td.LIZIZ("BannerCover banner feed 实时下发，开始预加载独立接口");
                this.label = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                if (MLVBannerListExp.LIZJ()) {
                    numBoxInt = Boxing.boxInt(1);
                } else {
                    numBoxInt = null;
                }
                MLVideoChannelApi.LIZ.getClass();
                Call<MLChannelBannerCardsBean> mediumBannerData = MLVideoChannelApi.Companion.LIZJ.getMediumBannerData(numBoxInt);
                cancellableContinuationImpl.invokeOnCancellation(new ALambdaS897S0100000_13(mediumBannerData, (Call<MLChannelBannerCardsBean>) 579));
                try {
                    objCreateFailure = mediumBannerData.execute();
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.com3.BannerComponent$preloadBannerWhenFeedInTime$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                SsResponse ssResponse = (SsResponse) objCreateFailure;
                if (cancellableContinuationImpl.isActive()) {
                    Result.m1866constructorimpl(ssResponse);
                    cancellableContinuationImpl.resumeWith(ssResponse);
                }
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SsResponse ssResponse2 = (SsResponse) obj;
            if (ssResponse2 == null || !ssResponse2.isSuccessful()) {
                z = false;
            }
            if (z) {
                List<C1B4M> cardBeanList = ((MLChannelBannerCardsBean) ssResponse2.body()).getCardBeanList();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BannerCover banner feed 实时下发，接口请求成功，开始预加载 size:");
                if (cardBeanList != null) {
                    numBoxInt2 = Boxing.boxInt(cardBeanList.size());
                }
                sb.append(numBoxInt2);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                this.this$0.LJJIIJZLJL(cardBeanList);
                MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
                if (cardBeanList == null) {
                    cardBeanList = CollectionsKt__CollectionsKt.emptyList();
                }
                MLListBannerUtils.LJI(mLListBannerUtils, cardBeanList);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.com3.BannerComponent$preloadBannerWhenFeedInTime$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C21331418Td.LIZIZ("BannerCover banner feed 实时下发，预加载失败 " + ExceptionsKt__ExceptionsKt.stackTraceToString(e));
        }
        return Unit.INSTANCE;
    }
}

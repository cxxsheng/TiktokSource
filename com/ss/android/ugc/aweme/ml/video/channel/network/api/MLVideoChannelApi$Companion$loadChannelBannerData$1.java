package com.ss.android.ugc.aweme.ml.video.channel.network.api;

import X.C1B4M;
import X.C21331418Td;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelBannerCardsBean;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi$Companion$loadChannelBannerData$1", f = "MLVideoChannelApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MLVideoChannelApi$Companion$loadChannelBannerData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public MLVideoChannelApi$Companion$loadChannelBannerData$1(Continuation<? super MLVideoChannelApi$Companion$loadChannelBannerData$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MLVideoChannelApi$Companion$loadChannelBannerData$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Integer numBoxInt;
        C1B4M c1b4m;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                C21331418Td.LIZIZ("MLChannelFirstBannerUtils loadChannelBannerData start");
                boolean z = true;
                Long lBoxLong = null;
                if (MLVBannerListExp.LIZJ()) {
                    numBoxInt = Boxing.boxInt(1);
                } else {
                    numBoxInt = null;
                }
                SsResponse<MLChannelBannerCardsBean> ssResponseExecute = MLVideoChannelApi.Companion.LIZJ.getMediumBannerData(numBoxInt).execute();
                if (!ssResponseExecute.isSuccessful()) {
                    MLChannelFirstBannerUtils.LIZIZ("request_fail", "");
                } else {
                    MLChannelBannerCardsBean mLChannelBannerCardsBeanBody = ssResponseExecute.body();
                    if (MLVBannerListExp.LIZJ()) {
                        MLListBannerUtils.LIZ.LJIIIIZZ(mLChannelBannerCardsBeanBody.getCardBeanList());
                    } else {
                        List<C1B4M> cardBeanList = mLChannelBannerCardsBeanBody.getCardBeanList();
                        if (cardBeanList != null && !cardBeanList.isEmpty()) {
                            z = false;
                        }
                        if (!z && ((C1B4M) CollectionsKt___CollectionsKt.first((List) mLChannelBannerCardsBeanBody.getCardBeanList())).LJFF() > System.currentTimeMillis() / 1000) {
                            Aweme aweme = MLChannelFirstBannerUtils.LIZ;
                            MLChannelFirstBannerUtils.LIZ((C1B4M) CollectionsKt___CollectionsKt.first((List) mLChannelBannerCardsBeanBody.getCardBeanList()));
                            MLChannelFirstBannerUtils.LIZIZ("write_data_in_keva", "");
                        } else {
                            MLChannelFirstBannerUtils.LIZ(null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("endTime_");
                            List<C1B4M> cardBeanList2 = mLChannelBannerCardsBeanBody.getCardBeanList();
                            if (cardBeanList2 != null && (c1b4m = (C1B4M) CollectionsKt___CollectionsKt.first((List) cardBeanList2)) != null) {
                                lBoxLong = Boxing.boxLong(c1b4m.LJFF());
                            }
                            sb.append(lBoxLong);
                            sb.append("_localTime_");
                            sb.append(System.currentTimeMillis() / 1000);
                            MLChannelFirstBannerUtils.LIZIZ("data_null_or_expired", StringBuilderCache.release(sb));
                            return Unit.INSTANCE;
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.n.api.MLVideoChannelApi$Companion$loadChannelBannerData$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                MLChannelFirstBannerUtils.LIZIZ("request_fail_2", "");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

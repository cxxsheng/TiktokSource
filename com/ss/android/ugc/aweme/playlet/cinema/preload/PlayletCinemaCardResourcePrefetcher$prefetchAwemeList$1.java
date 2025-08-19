package com.ss.android.ugc.aweme.playlet.cinema.preload;

import X.C0URD;
import X.C1700390uF0;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.DetailFeedService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.QueryAwemeDetailParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.playlet.exp.PlayletCinemaPreRequestAwemeExperiment;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaCardResourcePrefetcher$prefetchAwemeList$1", f = "PlayletCinemaCardResourcePrefetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class PlayletCinemaCardResourcePrefetcher$prefetchAwemeList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $awemeIdList;
    public final /* synthetic */ String $awemeIds;
    public final /* synthetic */ List<C1700390uF0> $cardInfoList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaCardResourcePrefetcher$prefetchAwemeList$1(String str, List<String> list, List<C1700390uF0> list2, Continuation<? super PlayletCinemaCardResourcePrefetcher$prefetchAwemeList$1> continuation) {
        super(2, continuation);
        this.$awemeIds = str;
        this.$awemeIdList = list;
        this.$cardInfoList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletCinemaCardResourcePrefetcher$prefetchAwemeList$1(this.$awemeIds, this.$awemeIdList, this.$cardInfoList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        String imprId;
        int iIndexOf;
        C1700390uF0 c1700390uF0;
        PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct;
        PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$awemeIds;
            try {
                DetailFeedManager.LIZ.getClass();
                DetailFeedService detailFeedServiceLIZ = DetailFeedManager.LIZ();
                QueryAwemeDetailParam queryAwemeDetailParam = new QueryAwemeDetailParam();
                queryAwemeDetailParam.LJIIIIZZ("[" + str + ']');
                queryAwemeDetailParam.LJIIIZ(300);
                objCreateFailure = detailFeedServiceLIZ.queryBatchAweme(queryAwemeDetailParam);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.cin.pre1.PlayletCinemaCardResourcePrefetcher$prefetchAwemeList$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            List<String> list = this.$awemeIdList;
            List<C1700390uF0> list2 = this.$cardInfoList;
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                BatchDetailList batchDetailList = (BatchDetailList) objCreateFailure;
                LogPbBean logPbBean = batchDetailList.getLogPbBean();
                if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                    imprId = "";
                }
                List<Aweme> items = batchDetailList.getItems();
                if (items != null) {
                    for (Aweme aweme : items) {
                        aweme.setRequestId(imprId);
                        AwemeService.LJIJI().LLIIIZ(aweme);
                        if (((C0URD) PlayletCinemaPreRequestAwemeExperiment.LIZIZ.getValue()).LIZ()) {
                            if (list != null) {
                                String aid = aweme.getAid();
                                if (aid == null) {
                                    aid = "";
                                }
                                iIndexOf = list.indexOf(aid);
                            } else {
                                iIndexOf = -1;
                            }
                            String aid2 = aweme.getAid();
                            if (aid2 == null) {
                                aid2 = "";
                            }
                            String str2 = null;
                            if (list2 != null) {
                                c1700390uF0 = (C1700390uF0) CollectionsKt___CollectionsKt.getOrNull(list2, iIndexOf);
                            } else {
                                c1700390uF0 = null;
                            }
                            if (iIndexOf > 0 && aid2.length() > 0) {
                                if (c1700390uF0 != null && (playletCinemaCardFeedStruct2 = c1700390uF0.a) != null) {
                                    str2 = playletCinemaCardFeedStruct2.aId;
                                }
                                if (TextUtils.equals(str2, aid2) && c1700390uF0 != null && (playletCinemaCardFeedStruct = c1700390uF0.a) != null) {
                                    playletCinemaCardFeedStruct.aweme = aweme;
                                }
                            }
                        }
                    }
                }
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ALog.e("PlayletCinemaCardResourcePrefetcher", "prefetchAwemeList, error: " + thM1869exceptionOrNullimpl.getMessage());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

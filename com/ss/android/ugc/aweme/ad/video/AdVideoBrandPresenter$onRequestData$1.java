package com.ss.android.ugc.aweme.ad.video;

import X.C145N;
import X.C145Q;
import X.C202508145n;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.video.utils.AdVideoBrandResponse;
import com.ss.android.ugc.aweme.ad.video.utils.AwemeLongVideoAds;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.video.AdVideoBrandPresenter$onRequestData$1", f = "AdVideoBrandPresenter.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class AdVideoBrandPresenter$onRequestData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C145N this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdVideoBrandPresenter$onRequestData$1(C145N c145n, Continuation<? super AdVideoBrandPresenter$onRequestData$1> continuation) {
        super(2, continuation);
        this.this$0 = c145n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdVideoBrandPresenter$onRequestData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        long request_time_out_limit;
        ArrayList<AwemeRawAd> adList;
        ArrayList<AwemeRawAd> arrayList;
        int duration;
        int size;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C202508145n.LIZLLL("ad_request_start");
            AwemeLongVideoAds awemeLongVideoAds = AwemeLongVideoAds.INSTANCE;
            if (awemeLongVideoAds.get().getRequest_time_out_limit() > 0.0f) {
                request_time_out_limit = (long) (awemeLongVideoAds.get().getRequest_time_out_limit() * 1000);
            } else {
                request_time_out_limit = 1500;
            }
            AdVideoBrandPresenter$onRequestData$1$result$1 adVideoBrandPresenter$onRequestData$1$result$1 = new AdVideoBrandPresenter$onRequestData$1$result$1(this.this$0, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(request_time_out_limit, adVideoBrandPresenter$onRequestData$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AdVideoBrandResponse adVideoBrandResponse = (AdVideoBrandResponse) obj;
        if (adVideoBrandResponse != null) {
            Integer code = adVideoBrandResponse.getCode();
            if (code != null && code.intValue() == 0 && adVideoBrandResponse.getData() != null && (adList = adVideoBrandResponse.getData().getAdList()) != null && adList.size() > 0) {
                C202508145n.LIZJ(0, null, "ad_request_end", adVideoBrandResponse.getMessage(), "0", Boxing.boxInt(1));
                C145N c145n = this.this$0;
                c145n.e = 1;
                C145Q c145q = c145n.g;
                if (c145q != null) {
                    c145q.LJ = adVideoBrandResponse.getData().getAdList();
                }
                C145Q c145q2 = this.this$0.g;
                if (c145q2 != null) {
                    c145q2.LJIIIIZZ = adVideoBrandResponse.getData().getSkip_ad_seconds();
                }
                C145Q c145q3 = this.this$0.g;
                if (c145q3 != null) {
                    ArrayList<AwemeRawAd> arrayList2 = c145q3.LJ;
                    if (arrayList2 != null) {
                        size = arrayList2.size();
                    } else {
                        size = 0;
                    }
                    c145q3.LJI = size;
                }
                C145Q c145q4 = this.this$0.g;
                if (c145q4 != null && (arrayList = c145q4.LJ) != null && arrayList.size() > 0) {
                    C145Q c145q5 = this.this$0.g;
                    Intrinsics.checkNotNull(c145q5);
                    ArrayList<AwemeRawAd> arrayList3 = c145q5.LJ;
                    Intrinsics.checkNotNull(arrayList3);
                    Iterator<AwemeRawAd> it = arrayList3.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        AwemeRawAd next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        C145Q c145q6 = this.this$0.g;
                        Intrinsics.checkNotNull(c145q6);
                        int i2 = c145q6.LJII;
                        Video videoInfo = next.getVideoInfo();
                        if (videoInfo != null) {
                            duration = videoInfo.getDuration();
                        } else {
                            duration = 0;
                        }
                        c145q6.LJII = i2 + duration;
                    }
                }
                this.this$0.V();
                C145N c145n2 = this.this$0;
                if (c145n2.d) {
                    c145n2.LIZLLL();
                }
                return Unit.INSTANCE;
            }
            Integer numBoxInt = Boxing.boxInt(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code: ");
            sb.append(adVideoBrandResponse.getCode());
            sb.append(" message: ");
            sb.append(adVideoBrandResponse.getMessage());
            C202508145n.LIZJ(0, null, "ad_request_end", StringBuilderCache.release(sb), "0", numBoxInt);
        } else {
            C202508145n.LIZJ(0, null, "ad_request_end", "request timeout", "0", Boxing.boxInt(0));
        }
        C145N c145n3 = this.this$0;
        c145n3.e = 2;
        if (c145n3.d) {
            c145n3.T();
        }
        return Unit.INSTANCE;
    }
}

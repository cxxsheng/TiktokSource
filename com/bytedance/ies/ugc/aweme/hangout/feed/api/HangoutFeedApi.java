package com.bytedance.ies.ugc.aweme.hangout.feed.api;

import X.C0G0D;
import X.C20292914Ls;
import X.C20293014Lt;
import X.C2335991GPi;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import android.os.SystemClock;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutLaunchReporter;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Call;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.core.fastloader.preload.CacheStatus;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* loaded from: classes36.dex */
public final class HangoutFeedApi {
    public static boolean LIZLLL;
    public static long LJ;
    public static boolean LJFF;
    public static volatile ListenableFuture<HangoutFeedListResponse> LJII;
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
    public static final C20292914Ls LIZIZ = new C20292914Ls();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(49));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(50));

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/commit/dislike/item/")
        Observable<BaseResponse> dislikeItem(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/wanna/feed/")
        Call<HangoutFeedListResponse> getFeedsCall(@FieldMap HangoutFeedRequestParam hangoutFeedRequestParam);

        @FormUrlEncoded
        @POST("/aweme/v1/wanna/feed/")
        ListenableFuture<HangoutFeedListResponse> getFeedsFuture(@FieldMap HangoutFeedRequestParam hangoutFeedRequestParam);

        @GET("/aweme/v1/wanna/feed/")
        Observable<HangoutFeedListResponse> getFeedsObservable(@QueryMap HangoutFeedRequestParam hangoutFeedRequestParam);
    }

    public static HangoutFeedRequestParam LIZJ() {
        return (HangoutFeedRequestParam) LJI.getValue();
    }

    public static Observable LIZ(HangoutFeedRequestParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Observable map = CommonUtilsKt.LJJIFFI(LIZ.getFeedsObservable(param)).map(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(param, 4), 3));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static HangoutFeedListResponse LIZIZ(HangoutFeedRequestParam param) throws ExecutionException, InterruptedException {
        HangoutFeedListResponse hangoutFeedListResponseBody;
        long j;
        CacheStatus cacheStatus;
        ListenableFuture<HangoutFeedListResponse> listenableFuture;
        Intrinsics.checkNotNullParameter(param, "param");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int status = 0;
        long j2 = 0;
        if (Intrinsics.areEqual(param, LIZJ())) {
            j = jCurrentTimeMillis - LJ;
            String str = (String) param.get("insert_items");
            if (str != null && str.length() != 0) {
                if (!Intrinsics.areEqual(str, LIZJ().get((Object) "insert_items")) || (listenableFuture = LJII) == null || (hangoutFeedListResponseBody = listenableFuture.get()) == null) {
                    hangoutFeedListResponseBody = LIZ.getFeedsFuture(param).get();
                }
            } else {
                hangoutFeedListResponseBody = ((RealApi) LIZJ.getValue()).getFeedsCall(param).execute().body();
            }
            LJII = null;
        } else {
            hangoutFeedListResponseBody = LIZ.getFeedsFuture(param).get();
            j = 0;
        }
        C20293014Lt c20293014Lt = LIZIZ.LIZIZ;
        if (c20293014Lt != null && (cacheStatus = c20293014Lt.LIZ) != null) {
            status = cacheStatus.getStatus();
        }
        if (!LJFF) {
            LJFF = true;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis2);
            eventMapBuilderNewBuilder.appendParam("reusePreloadStatus", status);
            eventMapBuilderNewBuilder.appendParam("hasPreload", Boolean.valueOf(LIZLLL));
            if (LIZLLL) {
                j2 = j;
            }
            eventMapBuilderNewBuilder.appendParam("reduce_time", j2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_first_time_request_duration", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi", "com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi", "reportFirstTimeApiDuration", "(JJI)V", "0");
        }
        hangoutFeedListResponseBody.setReqParam(param);
        hangoutFeedListResponseBody.setSourceType(param.getSourceType());
        hangoutFeedListResponseBody.setLocalTime(System.currentTimeMillis());
        return hangoutFeedListResponseBody;
    }

    public static void LIZLLL(final String str) {
        boolean z;
        if (LIZLLL) {
            return;
        }
        if (str != null && str.length() != 0) {
            LIZJ().insertItems(str);
        }
        LIZLLL = true;
        HangoutFeedRequestParam hangoutFeedRequestParamLIZJ = LIZJ();
        if (C2CommonParamExp.LIZ()) {
            C2VariableStore.INSTANCE.getClass();
            String strLJIILLIIL = C2VariableStore.LJIILLIIL("homepage_hangout");
            if (strLJIILLIIL != null) {
                hangoutFeedRequestParamLIZJ.addLatestClickedIds(strLJIILLIIL);
            }
            String strLJIILL = C2VariableStore.LJIILL("homepage_hangout");
            if (strLJIILL != null) {
                hangoutFeedRequestParamLIZJ.addLast2hDislikeIds(strLJIILL);
            }
            String strLJIILIIL = C2VariableStore.LJIILIIL("homepage_hangout");
            if (strLJIILIIL != null) {
                hangoutFeedRequestParamLIZJ.addInnerLatestFinishedIds(strLJIILIIL);
            }
            hangoutFeedRequestParamLIZJ.addIsLastFeedClicked(C2VariableStore.LJIIIZ("homepage_hangout").LJIIIZ);
            Collection collectionLJIJ = C2VariableStore.LJIJ("homepage_hangout");
            if (collectionLJIJ != null) {
                hangoutFeedRequestParamLIZJ.addNoClickItems(FormatExtensionKtKt.toJSONString(collectionLJIJ));
            }
            hangoutFeedRequestParamLIZJ.addRefreshType(0);
            hangoutFeedRequestParamLIZJ.addUseCacheType(0);
            hangoutFeedRequestParamLIZJ.addReqOffset(0);
            hangoutFeedRequestParamLIZJ.addListReqCnt(0);
            hangoutFeedRequestParamLIZJ.addSessionReqCnt(0);
            hangoutFeedRequestParamLIZJ.addReqOffsetForAction(0);
            hangoutFeedRequestParamLIZJ.addListReqCntForAction(0);
            String str2 = C2VariableStore.LJIIIZ("homepage_hangout").LJIJJ;
            if (str2.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                hangoutFeedRequestParamLIZJ.addFeedAwemeGid(str2);
            }
            String str3 = C2VariableStore.LJIIIZ("homepage_hangout").LJIJI;
            if (str3.length() > 0) {
                hangoutFeedRequestParamLIZJ.addEnterFromPage(str3);
            }
        }
        LJ = System.currentTimeMillis();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi$preloadFeedList$disposable$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<HangoutFeedListResponse> it) throws ExecutionException, IllegalAccessException, InterruptedException, SecurityException, IllegalArgumentException {
                HangoutFeedListResponse hangoutFeedListResponseBody;
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(it, "it");
                HangoutLaunchReporter.LJJ = Long.valueOf(SystemClock.elapsedRealtime());
                String str4 = str;
                if (str4 != null && str4.length() != 0) {
                    HangoutFeedApi.RealApi realApi = HangoutFeedApi.LIZ;
                    ListenableFuture<HangoutFeedListResponse> feedsFuture = realApi.getFeedsFuture(HangoutFeedApi.LIZJ());
                    HangoutFeedApi.LJII = feedsFuture;
                    hangoutFeedListResponseBody = feedsFuture.get();
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    List<Aweme> feedList = hangoutFeedListResponseBody.getFeedList();
                    if (feedList != null) {
                        boolValueOf = Boolean.valueOf(HangoutUtilsKt.LJIIJ(feedList, listSplit$default, (HangoutFeedApi$preloadFeedList$disposable$1$response$1) new Function2<Aweme, String, Boolean>() { // from class: com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi$preloadFeedList$disposable$1$response$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme, String str5) {
                                Aweme aweme2 = aweme;
                                String aid = str5;
                                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                Intrinsics.checkNotNullParameter(aid, "aid");
                                return Boolean.valueOf(Intrinsics.areEqual(aweme2.getAid(), aid));
                            }
                        }));
                    } else {
                        boolValueOf = null;
                    }
                    if (!C0G0D.LIZLLL(boolValueOf)) {
                        ListenableFuture<HangoutFeedListResponse> feedsFuture2 = realApi.getFeedsFuture(HangoutFeedApi.LIZJ());
                        HangoutFeedApi.LJII = feedsFuture2;
                        hangoutFeedListResponseBody = feedsFuture2.get();
                    }
                } else {
                    Call<HangoutFeedListResponse> feedsCall = ((HangoutFeedApi.RealApi) HangoutFeedApi.LIZJ.getValue()).getFeedsCall(HangoutFeedApi.LIZJ());
                    C2335991GPi.LIZ(feedsCall);
                    hangoutFeedListResponseBody = feedsCall.execute().body();
                }
                it.onNext(hangoutFeedListResponseBody);
                it.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        CommonUtilsKt.LJJIFFI(observableCreate).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(10), 7), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(207), 7));
    }
}

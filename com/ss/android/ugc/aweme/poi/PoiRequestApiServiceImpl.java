package com.ss.android.ugc.aweme.poi;

import X.C103G;
import X.C1101620efF;
import X.C1504080p8N;
import X.C1681320tkF;
import X.C16F0;
import X.C16F6;
import X.C16F7;
import X.C192384108d;
import X.C20687615qZ;
import X.C20784216Er;
import X.C20796516Jk;
import X.C412210FzE;
import X.InterfaceC20784116Eq;
import Y.AConsumerS129S0100000_42;
import Y.AFunctionS474S0100000_42;
import android.widget.RemoteViews;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commercialize.coupon.api.CouponApi;
import com.ss.android.ugc.aweme.follow.card.api.FollowPoiCardUnsubscribeApi;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.api.PoiRecommendByAwemeApi;
import com.ss.android.ugc.aweme.poi.api.PoiRecommendByMiniApi;
import com.ss.android.ugc.aweme.poi.model.PoiDetailModelForIM;
import com.ss.android.ugc.aweme.poi.rate.api.PoiFTaskFeedApi;
import com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService;
import com.ss.android.ugc.aweme.poi.ui.PoiPageService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public final class PoiRequestApiServiceImpl implements IPoiRequestApiService {
    public static volatile PoiRequestApiServiceImpl LIZ;

    public static PoiRequestApiServiceImpl LJIILIIL() {
        if (LIZ == null) {
            synchronized (PoiRequestApiServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiRequestApiServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final void LIZIZ() {
        CouponApi.LIZ.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final C20796516Jk LJIIJJI() {
        return new C20796516Jk();
    }

    public static IPoiRequestApiService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiRequestApiService.class, false);
        if (serviceFromMap != null) {
            return (IPoiRequestApiService) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final void LJIIIZ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        PoiPageService.LIZIZ(awemeId);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final void LJIIIIZZ(boolean z, final C1681320tkF callback) throws Throwable {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FollowPoiCardUnsubscribeApi.LIZ.getClass();
        SchedulerUtilKt.io2main(C412210FzE.LIZ().setSetting("life_feed_spu_card_switch", !z ? 1 : 0)).subscribe(new SingleObserver<BaseResponse>() { // from class: X.108k
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                callback.onError();
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                BaseResponse t2 = baseResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.status_code == 0) {
                    callback.LIZ(t2);
                } else {
                    callback.onError();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final void LIZJ(String str, C20784216Er callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        PoiRecommendByMiniApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiRecommendByMiniApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((PoiRecommendByMiniApi) objCreate).recommendPoiByMini(zIsLocationEnabled ? 1 : 0, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42((C16F7) callback, 371), 79), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42((C16F7) callback, 372), 79));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final void LJIIJ(String poiId, InterfaceC20784116Eq callback) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        PoiDetailModelForIM.PoiDetailApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PoiDetailModelForIM.PoiDetailApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((PoiDetailModelForIM.PoiDetailApi) objCreate).getPoiDetail(zIsLocationEnabled ? 1 : 0, poiId, 6).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(callback, 373), 79), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(callback, 374), 79));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final void LIZLLL(String str, int i, final C192384108d callback) throws Throwable {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FollowPoiCardUnsubscribeApi.LIZ.getClass();
        FollowPoiCardUnsubscribeApi followPoiCardUnsubscribeApiLIZ = C412210FzE.LIZ();
        if (str == null) {
            str = "";
        }
        SchedulerUtilKt.io2main(followPoiCardUnsubscribeApiLIZ.unSubscribeProductUser(str, i)).subscribe(new SingleObserver<BaseResponse>() { // from class: X.108i
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                callback.onError();
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                BaseResponse t2 = baseResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.status_code == 0) {
                    callback.LIZ(t2);
                } else {
                    callback.onError();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final void LJ(String longitude, String latitude, String creationId, C1101620efF callback) {
        Intrinsics.checkNotNullParameter(longitude, "longitude");
        Intrinsics.checkNotNullParameter(latitude, "latitude");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new PoiRequestApiServiceImpl$getRecommendPoi$1(longitude, latitude, creationId, callback, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final void LJII(String taskName, String scenceName, Function0 errorback, Function1 callback) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(scenceName, "scenceName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(errorback, "errorback");
        PoiFTaskFeedApi.LIZ.getClass();
        SchedulerUtilKt.io2main(C103G.LIZ().startFTask(taskName, scenceName)).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(callback, 375), 79), new AConsumerS129S0100000_42((Function1) new ALambdaS888S0100000_4(errorback, (Function0<Unit>) 635), 79));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final void LJFF(String str, String str2, String str3, String str4, C16F0 c16f0) {
        PoiRecommendByAwemeApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiRecommendByAwemeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((PoiRecommendByAwemeApi) objCreate).recommendPoiByAweme(C1504080p8N.LIZIZ(str), C1504080p8N.LIZIZ(str2), str3, str4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42((C16F6) c16f0, 370), 79), new AConsumerS129S0100000_42((Function1) AFLambdaS383S0000000_25.get$arr$(479), 79));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final void LJI(String taskName, String scenceName, String token, Function0 errorback, Function1 callback) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(scenceName, "scenceName");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(errorback, "errorback");
        PoiFTaskFeedApi.LIZ.getClass();
        SchedulerUtilKt.io2main(C103G.LIZ().uploadFTaskFinish(taskName, scenceName, token)).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS909S0100000_25(callback, (Function1<? super RemoteViews, Unit>) 164), 79), new AConsumerS129S0100000_42((Function1) new ALambdaS888S0100000_4(errorback, (Function0<Unit>) 636), 79));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService
    public final Observable<Boolean> LIZ(String poiId, int i, String str, String str2, String str3, String str4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Observable<Boolean> observable = C20687615qZ.LIZ().collectPoi(poiId, i, str, str2, str3, str4, str5, z).map(new AFunctionS474S0100000_42(AFLambdaS401S0000000_42.get$arr$(90), 27)).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        return observable;
    }
}

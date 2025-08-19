package com.ss.android.ugc.aweme.poi.model.helper;

import X.C1006140cBF;
import Y.AConsumerS110S0100000_23;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.bean.PoiNearbyRecommendStruct;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class PoiMapNearbyRecommendModel {

    public interface PoiNearbyRecommendApi {
        @GET("/aweme/v1/life/mall/list/nearby/")
        Observable<PoiNearbyRecommendStruct> getResponse(@Query("poi_id") String str, @Query("location_permission") int i, @Query("sale_channel") String str2, @Query("city_code") String str3);
    }

    public static void LIZ(String poiId, String saleChannel, MutableLiveData nearbyRecommendData) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(saleChannel, "saleChannel");
        Intrinsics.checkNotNullParameter(nearbyRecommendData, "nearbyRecommendData");
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiNearbyRecommendApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        ((PoiNearbyRecommendApi) objCreate).getResponse(poiId, zIsLocationEnabled ? 1 : 0, saleChannel, C1006140cBF.LIZJ()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(nearbyRecommendData, (MutableLiveData<PoiNearbyRecommendStruct>) 449), 71), new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(nearbyRecommendData, (MutableLiveData<PoiNearbyRecommendStruct>) 450), 71));
    }
}

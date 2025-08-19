package com.ss.android.ugc.aweme.poi.model;

import X.C1006140cBF;
import X.C1490140olt;
import Y.AConsumerS118S0100000_31;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.viewmodel.PoiMapParams;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes26.dex */
public final class PoiMapDetailModel {

    /* loaded from: classes38.dex */
    public interface PoiMapApi {
        public static final C1490140olt LIZ = C1490140olt.LIZ;

        @GET("/aweme/v1/poi/detail/")
        Observable<PoiDetail> getMapDetail(@Query("location_permission") int i, @Query("poi_id") String str, @Query("top_spu_id") String str2, @Query("extensions") String str3, @Query("display_style") int i2, @Query("is_preview") int i3, @Query("from_ads") int i4, @Query("item_id") String str4, @Query("scene_type") int i5, @Query("detail_struct_type") int i6, @Query("spu_platform_sources") String str5, @Query("detail_color_type") int i7, @Query("city_code") String str6, @Query("is_indirect_poi") int i8, @Query("enter_source") String str7);
    }

    public static void LIZ(PoiMapParams poiParams, MutableLiveData detailData) {
        Intrinsics.checkNotNullParameter(poiParams, "poiParams");
        Intrinsics.checkNotNullParameter(detailData, "detailData");
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        PoiMapApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PoiMapApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((PoiMapApi) objCreate).getMapDetail(zIsLocationEnabled ? 1 : 0, poiParams.getPoiId(), "", "all", 3, 0, 0, poiParams.getAid(), 5, 2, "", 1, C1006140cBF.LIZJ(), 0, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS893S0100000_9(detailData, (MutableLiveData<PoiDetail>) 271), 24), new AConsumerS118S0100000_31((Function1) AFLambdaS383S0000000_25.get$arr$(482), 24));
    }
}

package com.ss.android.ugc.aweme.poi.photopage.model;

import X.C1489380okf;
import X.C16HZ;
import X.C778370UYm;
import Y.AConsumerS129S0100000_42;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS123S1200000_42;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public final class AlbumPageModel {
    public boolean LIZ;
    public boolean LIZIZ;

    public interface PoiAlbumCommonInfoApi {
        public static final C16HZ LIZ = C16HZ.LIZ;

        @GET("/aweme/v1/poi_api/poi_detail_co/")
        Observable<C778370UYm> getAlbumCommonInfo(@Query("poi_id") String str, @Query("poi_backend_type") String str2, @Query("poi_enter_id") String str3, @Query("enter_method") String str4, @Query("enter_from") String str5, @Query("item_id") String str6, @Query("sale_channel") String str7, @Query("co_type") int i, @Query(Scene.SCENE_SERVICE) int i2);
    }

    public interface PoiAlbumPageApi {
        public static final C1489380okf LIZ = C1489380okf.LIZ;

        @POST("/aweme/v1/poi_api/album_middle_page/")
        Observable<AlbumStruct> getAlbumDetail(@Query("limit") int i, @Query("poi_id") String str, @Query("tab_id") String str2, @Query("page_index") int i2, @Query("poi_backend_type") String str3, @Query("page_type") int i3, @Query("top_item_id") String str4);
    }

    public final void LIZ(String tabId, AlbumPageInfo albumPageInfo, String poiId, String poiBackendType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(albumPageInfo, "albumPageInfo");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(poiBackendType, "poiBackendType");
        if (this.LIZ) {
            return;
        }
        int iIntValue = 1;
        this.LIZ = true;
        PoiAlbumPageApi.LIZ.getClass();
        PoiAlbumPageApi poiAlbumPageApiLIZ = C1489380okf.LIZ();
        Integer nextOffset = albumPageInfo.getNextOffset();
        if (nextOffset != null) {
            iIntValue = nextOffset.intValue();
        }
        poiAlbumPageApiLIZ.getAlbumDetail(20, poiId, tabId, iIntValue, poiBackendType, 0, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS123S1200000_42(this, albumPageInfo, tabId, 9), 83), new AConsumerS129S0100000_42((Function1) new ALambdaS167S1100000_42(tabId, this, 16), 83));
    }
}

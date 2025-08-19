package com.ss.android.ugc.aweme.movie.api;

import X.C087P;
import X.C1342130kvA;
import X.C423120Gbj;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.movie.model.MvDetailListModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class MovieDetailAPi {
    public static final String LIZ = Api.LIZIZ;

    public interface MvDetail {
        @FormUrlEncoded
        @POST("/aweme/v1/ulike/collect/template/")
        ListenableFuture<C423120Gbj> collectTemplate(@FieldMap Map<String, Object> map);

        @GET("/aweme/v1/ulike/merged/template/detail/")
        Observable<C087P> getMergedMvDetail(@Query("templates") String str, @Query("cut_same_sdk_version") String str2, @Query("city_code") String str3, @Query("template_source") int i, @Query("effect_sdk_version") String str4, @Query("simply_result") boolean z, @Query("need_nle_filter") boolean z2, @Query("feature_bits") String str5);

        @GET("/aweme/v1/mv/detail/")
        ListenableFuture<C1342130kvA> getMvDetail(@Query("mv_id") String str);

        @GET("/aweme/v1/mv/aweme/")
        ListenableFuture<MvDetailListModel> getMvDetailList(@Query("mv_id") String str, @Query("template_type") int i, @Query("cursor") long j, @Query("need_music_backup") boolean z, @Query("music_backup_cursor") long j2, @Query("ug_id") long j3, @Query(Constants.EXTRA_KEY_APP_VERSION) String str2);

        @GET("/aweme/v1/ulike/template/detail/")
        ListenableFuture<C1342130kvA> getNewMvDetail(@Query("template_id") String str, @Query("city_code") String str2, @Query("cut_same_sdk_version") String str3, @Query("template_source") Integer num, @Query("feature_bits") String str4);
    }
}

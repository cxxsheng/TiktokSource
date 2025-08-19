package com.ss.android.ugc.aweme.qrcode.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.model.ScanGuideInfo;
import com.ss.android.ugc.aweme.qrcode.model.ScanMaterialResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public final class QRCodeApi {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ);
    public static final IRetrofitService LIZIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/qrcode/info/")
        ListenableFuture<QRCodeInfo> getQRCodeInfo(@Field("schema_type") int i, @Field("object_id") String str, @Field("edition_uid") String str2);

        @FormUrlEncoded
        @POST("/aweme/v1/fancy/qrcode/info/")
        ListenableFuture<QRCodeInfo> getQRCodeInfoV2(@Field("schema_type") int i, @Field("object_id") String str, @Field("meta_params") String str2, @Field("qrcode_type") int i2, @Field("activity_info") String str3, @Field("share_scene") String str4);

        @FormUrlEncoded
        @POST("/aweme/v1/fancy/qrcode/info/")
        Observable<QRCodeInfo> getQRCodeInfoV2CommonObservable(@Field("schema_type") int i, @Field("object_id") String str, @Field("qrcode_type") int i2, @Field("activity_info") String str2, @Field("share_scene") String str3, @FieldMap(encoded = true) HashMap<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/fancy/qrcode/info/")
        Observable<QRCodeInfo> getQRCodeInfoV2Observable(@Field("schema_type") int i, @Field("object_id") String str, @Field("meta_params") String str2, @Field("qrcode_type") int i2, @Field("activity_info") String str3, @Field("share_scene") String str4, @Field("qr_code_size") String str5);

        @GET("/aweme/v1/commerce/scan/guide/")
        ListenableFuture<ScanGuideInfo> getScanGuideInfo();

        @GET("/aweme/v1/commerce/scan/material/")
        ListenableFuture<ScanMaterialResponse> scanMaterialResult(@Query("target_id") String str);
    }

    public static ScanGuideInfo LJ() {
        try {
            return ((RealApi) LIZ.create(RealApi.class)).getScanGuideInfo().get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.api.qrc2", "gscagui", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw LIZIZ.propagateCompatibleException(e);
        }
    }

    public static ScanMaterialResponse LJFF(String str) {
        try {
            return ((RealApi) LIZ.create(RealApi.class)).scanMaterialResult(str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.api.qrc2", "scamat1res", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw LIZIZ.propagateCompatibleException(e);
        }
    }

    public static Observable LIZJ(String str, String str2) {
        return ((RealApi) LIZ.create(RealApi.class)).getQRCodeInfoV2Observable(4, str, null, 1, null, null, str2);
    }

    public static QRCodeInfo LIZ(int i, String str, String str2) {
        try {
            return ((RealApi) LIZ.create(RealApi.class)).getQRCodeInfo(i, str, str2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.api.qrc2", "gqrcodi", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw LIZIZ.propagateCompatibleException(e);
        }
    }

    public static Observable<QRCodeInfo> LIZLLL(int i, String str, String str2, HashMap<String, String> map) {
        return ((RealApi) LIZ.create(RealApi.class)).getQRCodeInfoV2CommonObservable(i, str, 0, null, str2, map);
    }

    public static QRCodeInfo LIZIZ(int i, String str, int i2, String str2, String str3, HashMap map) {
        String json;
        if (map != null && !map.isEmpty()) {
            json = GsonUtil.toJson(map);
        } else {
            json = null;
        }
        try {
            return ((RealApi) LIZ.create(RealApi.class)).getQRCodeInfoV2(i, str, str2, i2, json, str3).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.api.qrc2", "gqrcodiv2", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw LIZIZ.propagateCompatibleException(e);
        }
    }
}

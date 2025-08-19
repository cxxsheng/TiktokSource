package com.ss.android.ugc.aweme.account.business.qrcode.submit;

import X.C01H3;
import X.C18R8;
import io.reactivex.Observable;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

/* loaded from: classes40.dex */
public interface LoginQrCodeSubmitApi {
    public static final C18R8 LIZ = C18R8.LIZ;

    @POST("/passport/mobile/upload_qrimage/")
    @Multipart
    Observable<C01H3> postLoginQrCodeImage(@Part("qrcode_index_url") RequestBody requestBody, @Part("position_x") RequestBody requestBody2, @Part("position_y") RequestBody requestBody3, @Part("height") RequestBody requestBody4, @Part("width") RequestBody requestBody5, @Part("image_type") RequestBody requestBody6, @Part MultipartBody.Part part);
}

package com.ss.android.ugc.aweme.commercialize.coupon.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public final class CouponRedeemApi {
    public static volatile RetroApi LIZ;

    public static class CouponDetail extends ModelChecker implements Serializable {

        @SerializedName("user_avatar")
        @Required
        public UrlModel avatar;

        @SerializedName("coupon_type")
        public int couponType;

        @SerializedName("head_image_url")
        @Required
        public UrlModel headImage;

        @SerializedName("merchant_name")
        @Required
        public String merchantName;

        @SerializedName(MiPushMessage.KEY_TITLE)
        @Required
        public String title;

        @SerializedName("username")
        @Required
        public String username;
    }

    public static class CouponDetailApiResponse implements Serializable {

        @SerializedName("coupon")
        public CouponDetail coupon;

        @SerializedName("status_code")
        public int statusCode;

        @SerializedName("status_msg")
        public String statusMsg;
    }

    public static class CouponRedeemApiResponse implements Serializable {

        @SerializedName("status_code")
        public int statusCode;

        @SerializedName("status_msg")
        public String statusMsg;
    }

    public interface RetroApi {
        @GET("/aweme/v2/coupon/qrcode/detail/")
        ListenableFuture<CouponDetailApiResponse> getCouponDetail(@Query("code_id") String str, @Query("source") int i);

        @GET("/aweme/v2/coupon/validate/")
        ListenableFuture<CouponRedeemApiResponse> redeemCoupon(@Query("code_id") String str);
    }

    public static RetroApi LIZ() {
        if (LIZ == null) {
            synchronized (CouponRedeemApi.class) {
                if (LIZ == null) {
                    LIZ = (RetroApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(RetroApi.class);
                }
            }
        }
        return LIZ;
    }
}

package com.ss.android.ugc.aweme.compliance.protection.parentalplatform.api;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.entity.BindFromChildResponse;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.entity.ChildDynamicPassword;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.entity.UserRedDotResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.host.service.net.TeenRetrofitFactoryServiceImpl;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public final class ParentalPlatformApi {
    public static final ParentalApi LIZ = (ParentalApi) TeenRetrofitFactoryServiceImpl.LIZJ().LIZIZ().create(Api.LIZIZ).create(ParentalApi.class);

    public interface ParentalApi {
        @FormUrlEncoded
        @POST("/aweme/v1/guardian/platform/bind/from/child/")
        Observable<BindFromChildResponse> bindFromChild(@Field("qr_code") long j, @Field("password") String str, @Field("check_type") int i);

        @GET("/aweme/v1/guardian/platform/dynamic/password/")
        ListenableFuture<ChildDynamicPassword> getDynamicPassword(@Query("user_id") String str, @Query("sec_user_id") String str2);

        @GET("/aweme/v1/minor/user/reddot/")
        Observable<UserRedDotResponse> getWeeklyReportState();

        @FormUrlEncoded
        @POST("/aweme/v1/guardian/platform/child/manage/")
        ListenableFuture<BaseResponse> modifyChildSetting(@FieldMap Map<String, String> map);

        @GET("/aweme/v1/guardian/platform/verify/password/")
        ListenableFuture<BaseResponse> verifyPassword(@Query("password") String str);
    }

    public static Observable<UserRedDotResponse> LIZJ() {
        CrashlyticsWrapper.log("ParentalPlatformApi", "get weekly report state");
        return LIZ.getWeeklyReportState();
    }

    public static ListenableFuture<BaseResponse> LJ(String str) {
        CrashlyticsWrapper.log("ParentalPlatformApi", "verify");
        return LIZ.verifyPassword(str);
    }

    public static Observable LIZ(long j, String str) {
        CrashlyticsWrapper.log("ParentalPlatformApi", "bind from child");
        return LIZ.bindFromChild(j, str, 1);
    }

    public static ListenableFuture<ChildDynamicPassword> LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get dynamic password  ");
        sb.append(str);
        CrashlyticsWrapper.log("ParentalPlatformApi", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return LIZ.getDynamicPassword(str, str2);
    }

    public static ListenableFuture<BaseResponse> LIZLLL(String str, String str2, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            CrashlyticsWrapper.log("ParentalPlatformApi", "modify setting uid empty");
            return null;
        }
        if (map == null) {
            CrashlyticsWrapper.log("ParentalPlatformApi", "modify setting map null");
            return null;
        }
        if (map.isEmpty()) {
            CrashlyticsWrapper.log("ParentalPlatformApi", "modify map is empty");
            return null;
        }
        map.put("user_id", str);
        map.put("sec_user_id", str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("modify setting ");
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        CrashlyticsWrapper.log("ParentalPlatformApi", StringBuilderCache.release(sb));
        return LIZ.modifyChildSetting(map);
    }
}

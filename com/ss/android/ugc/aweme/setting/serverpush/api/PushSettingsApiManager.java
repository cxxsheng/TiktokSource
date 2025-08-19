package com.ss.android.ugc.aweme.setting.serverpush.api;

import X.C2397761Imx;
import X.C411480Fy3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import java.util.concurrent.ExecutionException;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class PushSettingsApiManager {
    public static final PushUserSettingsApi LIZ = (PushUserSettingsApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PushUserSettingsApi.class);

    public interface PushUserSettingsApi {
        @GET("/maya/user/registered/")
        ListenableFuture<Object> getRegisterDuoshanStatus();

        @GET("/aweme/v1/user/settings/")
        ListenableFuture<PushSettings> getUserSettings(@Header("x-tt-request-tag") String str, @Query("last_settings_version") String str2, @Query("is_fetch_frequency_control") String str3);

        @GET("/aweme/v1/user/settings/")
        ListenableFuture<PushSettings> getUserSettingsV2(@Header("x-tt-request-tag") String str, @Query("request_source") String str2, @Query("is_fetch_frequency_control") String str3);

        @GET("/aweme/v1/user/settings/")
        ListenableFuture<PushSettings> getUserSettingsV2(@Header("x-tt-request-tag") String str, @Query("request_source") String str2, @Query("is_fetch_frequency_control") String str3, @Query("use_new_push_settings") int i);

        @GET("/aweme/v1/user/settings/")
        ListenableFuture<PushSettings> getUserSettingsV2(@Header("x-tt-request-tag") String str, @Query("request_source") String str2, @Query("is_fetch_frequency_control") String str3, @Query("use_new_push_settings") int i, @Query("use_new_push_settings_v4") int i2);

        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        ListenableFuture<BaseResponse> setItem(@Field("field") String str, @Field("value") int i);

        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        ListenableFuture<BaseResponse> setItem(@Field("field") String str, @Field("value") int i, @Field("use_new_push_settings") int i2);

        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        ListenableFuture<BaseResponse> setItem(@Field("field") String str, @Field("value") int i, @Field("use_new_push_settings") int i2, @Field("use_new_push_settings_v4") int i3);

        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        ListenableFuture<BaseResponse> setItem(@Field("field") String str, @Field("value") String str2);

        @GET("/aweme/v1/user/set/settings/")
        ListenableFuture<BaseResponse> setItemOld(@Query("field") String str, @Query("value") int i);

        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        ListenableFuture<BaseResponse> setPrivateItem(@Field("field") String str, @Field("private_setting") int i);

        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        ListenableFuture<BaseResponse> setPrivateItem(@Field("field") String str, @Field("private_setting") int i, @Field("aweme_id") String str2);

        @FormUrlEncoded
        @POST("/aweme/v1/user/mobile_search/sync/")
        ListenableFuture<BaseResponse> syncSearchMobileSwitchStatus(@Field("status") int i, @Field("request_source") String str);
    }

    public static String LIZ(IBDNetworkTagContextProvider iBDNetworkTagContextProvider) {
        if (iBDNetworkTagContextProvider == null) {
            return "";
        }
        return (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(iBDNetworkTagContextProvider).second;
    }

    public static BaseResponse LJ(int i, String str) {
        try {
            return LIZ.setPrivateItem(str, i).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.api.pus30", "setPrivateSettingItem", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static BaseResponse LJIIIZ(int i, String str) {
        try {
            return LIZ.syncSearchMobileSwitchStatus(i, str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.api.pus30", "syncSearchMobileSwitchStatus", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static BaseResponse LJI(int i, String str) throws ExecutionException, InterruptedException {
        String str2;
        try {
            BaseResponse baseResponse = LIZ.setItem(str, i, 1).get();
            if (baseResponse != null && baseResponse.status_code == 0) {
                BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
                if (serverTimeExtra != null) {
                    str2 = serverTimeExtra.logid;
                } else {
                    str2 = "";
                }
                C2397761Imx.LIZIZ.setSettingChecker().LIZ(new C411480Fy3(str, String.valueOf(i), str2));
                return baseResponse;
            }
            return baseResponse;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.api.pus30", "sepussetit", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static BaseResponse LJII(String str, int i) {
        String str2;
        try {
            BaseResponse baseResponse = LIZ.setItem(str, i).get();
            if (baseResponse != null && baseResponse.status_code == 0) {
                BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
                if (serverTimeExtra != null) {
                    str2 = serverTimeExtra.logid;
                } else {
                    str2 = "";
                }
                C2397761Imx.LIZIZ.setSettingChecker().LIZ(new C411480Fy3(str, String.valueOf(i), str2));
                return baseResponse;
            }
            return baseResponse;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.api.pus30", "sepussetit", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static BaseResponse LJIIIIZZ(int i, String str) throws ExecutionException, InterruptedException {
        String str2;
        try {
            BaseResponse baseResponse = LIZ.setItem(str, i, 1, 1).get();
            if (baseResponse != null && baseResponse.status_code == 0) {
                BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
                if (serverTimeExtra != null) {
                    str2 = serverTimeExtra.logid;
                } else {
                    str2 = "";
                }
                C2397761Imx.LIZIZ.setSettingChecker().LIZ(new C411480Fy3(str, String.valueOf(i), str2));
                return baseResponse;
            }
            return baseResponse;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.api.pus30", "sepussetit", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static BaseResponse LJFF(int i, String str, String str2) {
        try {
            return LIZ.setPrivateItem(str, i, str2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.api.pus30", "setPrivateSettingItem", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static PushSettings LIZIZ(String str, boolean z, IBDNetworkTagContextProvider iBDNetworkTagContextProvider) {
        String str2;
        String strLIZ = LIZ(iBDNetworkTagContextProvider);
        try {
            PushUserSettingsApi pushUserSettingsApi = LIZ;
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            return pushUserSettingsApi.getUserSettingsV2(strLIZ, str, str2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.api.pus30", "safg", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static PushSettings LIZJ(String str, boolean z, IBDNetworkTagContextProvider iBDNetworkTagContextProvider) {
        String str2;
        String strLIZ = LIZ(iBDNetworkTagContextProvider);
        try {
            PushUserSettingsApi pushUserSettingsApi = LIZ;
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            return pushUserSettingsApi.getUserSettingsV2(strLIZ, str, str2, 1).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.api.pus30", "safg", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static PushSettings LIZLLL(String str, boolean z, IBDNetworkTagContextProvider iBDNetworkTagContextProvider) {
        String str2;
        String strLIZ = LIZ(iBDNetworkTagContextProvider);
        try {
            PushUserSettingsApi pushUserSettingsApi = LIZ;
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            return pushUserSettingsApi.getUserSettingsV2(strLIZ, str, str2, 1, 1).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.api.pus30", "safg", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }
}

package com.ss.android.ugc.aweme.app.tea.launch_log;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventReport$ChengFeng;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Flowable;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class SchemaEventReport$ChengFeng {

    public interface SchemaRecognitionApi {
        @GET("/aweme/track/report")
        Flowable<BaseResponse> trackReport(@Query("cps_track") String str, @Query("source") int i, @Query("client_ts") String str2);
    }

    public interface SchemaRecognitionApiV2 {
        @Deprecated(message = "该方法已经废弃")
        @FormUrlEncoded
        @POST("/ecom/cf/track/report")
        Flowable<BaseResponse> trackReportV2(@Field("ecom_cf_track") String str);

        @FormUrlEncoded
        @POST("/ecom/cf/track/report")
        Flowable<BaseResponse> trackReportV2New(@Field("ecom_ad_link") String str, @Field("ecom_cf_track") String str2, @Field("ecom_ad_track") String str3);
    }

    @SettingsKey("upgrade_track_report_v2_enable")
    /* loaded from: classes.dex */
    public static final class UpgradeTrackReportV2EnableSetting {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SchemaEventReport$ChengFeng$UpgradeTrackReportV2EnableSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventReport$ChengFeng$UpgradeTrackReportV2EnableSetting$enable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object objCreateFailure;
                try {
                    objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("upgrade_track_report_v2_enable", true));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.tea.lau3.SchemaEventReport$ChengFeng$UpgradeTrackReportV2EnableSetting$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    Lazy lazy = SchemaEventReport$ChengFeng.UpgradeTrackReportV2EnableSetting.LIZ;
                    objCreateFailure = Boolean.TRUE;
                }
                return (Boolean) objCreateFailure;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(android.net.Uri r20) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventReport$ChengFeng.LIZ(android.net.Uri):void");
    }
}

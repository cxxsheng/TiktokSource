package com.ss.android.ugc.aweme.goldbooster.settings;

import X.C1139710feg;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.goldbooster_api.model.ActivitySettingsModel;
import io.reactivex.Observable;

/* loaded from: classes45.dex */
public interface ActivitySettingsApi {
    @POST("/luckycat/aweme/v1/activity/conf_settings")
    Observable<C1139710feg<ActivitySettingsModel>> getActivitySettings(@Body JsonObject jsonObject, @Header("x-tt-request-tag") String str, @Query("probe_update") Integer num);
}

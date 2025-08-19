package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C021S;
import X.C021T;
import X.C975740bOD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2CommonRequestParams {
    public static final C975740bOD Companion = new C975740bOD();

    @SerializedName("control_param")
    public String controlParam;

    @SerializedName("device_platform")
    public int devicePlatform;

    @SerializedName("first_pull_scene")
    public int firstPullScene;

    @SerializedName("is_cold_start")
    public boolean isColdStart;

    @SerializedName("location_permission")
    public boolean locationPermission;

    @SerializedName("need_personal_recommend")
    public String needPersonalRecommend;

    @SerializedName("page_type")
    public int pageType;

    @SerializedName("roam_to_level")
    public int roamLevel;

    @SerializedName("server_trans_param")
    public String serverTransParam;

    @SerializedName("city_code")
    public String cityCode = "";

    @SerializedName("roam_city_name")
    public String roamCityName = "";

    @SerializedName("roam_city_code")
    public String roamCityCode = "";

    @SerializedName("guide_param")
    public String guideParam = "";

    @SerializedName("nearby_request_mode")
    public int nearbyRequestMode = NearbyFeedStyle.DUAL.ordinal();

    @SerializedName("life_mall_track_params")
    public String lifeMallTrackParams = "";

    @SerializedName("float_info")
    public String floatInfo = "";

    @SerializedName("nearby_app_session")
    public String appSession = "";

    @SerializedName("trans_param")
    public String transParam = "";

    @SerializedName("refresh")
    public String refresh = "";

    @SerializedName("common_trans_info")
    public String commonTransInfo = "";

    @SerializedName("district_code")
    public String districtCode = "";

    @SerializedName("lynx_request_param")
    public String lynxRequestParam = "";

    @SerializedName("restart_store_param")
    public String restartStoreParam = "";

    @SerializedName("dito_version")
    public String ditoVersion = "0.0.2";

    @SerializedName("groupon_transformer_version")
    public Integer transformerVersion = 0;

    @JvmStatic
    public static final NearbyC2CommonRequestParams build(Function1<? super NearbyC2CommonRequestParams, Unit> function1) {
        Companion.getClass();
        return C975740bOD.LIZ(function1);
    }

    public final String getAppSession() {
        return this.appSession;
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final String getCommonTransInfo() {
        return this.commonTransInfo;
    }

    public final String getControlParam() {
        return this.controlParam;
    }

    public final int getDevicePlatform() {
        return this.devicePlatform;
    }

    public final String getDistrictCode() {
        return this.districtCode;
    }

    public final String getDitoVersion() {
        return this.ditoVersion;
    }

    public final int getFirstPullScene() {
        return this.firstPullScene;
    }

    public final String getFloatInfo() {
        return this.floatInfo;
    }

    public final String getGuideParam() {
        return this.guideParam;
    }

    public final String getLifeMallTrackParams() {
        return this.lifeMallTrackParams;
    }

    public final boolean getLocationPermission() {
        return this.locationPermission;
    }

    public final String getLynxRequestParam() {
        return this.lynxRequestParam;
    }

    public final int getNearbyRequestMode() {
        return this.nearbyRequestMode;
    }

    public final String getNeedPersonalRecommend() {
        return this.needPersonalRecommend;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final String getRefresh() {
        return this.refresh;
    }

    public final String getRestartStoreParam() {
        return this.restartStoreParam;
    }

    public final String getRoamCityCode() {
        return this.roamCityCode;
    }

    public final String getRoamCityName() {
        return this.roamCityName;
    }

    public final int getRoamLevel() {
        return this.roamLevel;
    }

    public final String getServerTransParam() {
        return this.serverTransParam;
    }

    public final String getTransParam() {
        return this.transParam;
    }

    public final Integer getTransformerVersion() {
        return this.transformerVersion;
    }

    public final boolean isColdStart() {
        return this.isColdStart;
    }

    public final Map<String, Object> toFieldMap() {
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C021T.LIZIZ(), this);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            return C021S.LJIIJ(jSONObjectAnyToJSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.mo.nea75", "tfiema", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public final void setAppSession(String str) {
        this.appSession = str;
    }

    public final void setCityCode(String str) {
        this.cityCode = str;
    }

    public final void setColdStart(boolean z) {
        this.isColdStart = z;
    }

    public final void setCommonTransInfo(String str) {
        this.commonTransInfo = str;
    }

    public final void setControlParam(String str) {
        this.controlParam = str;
    }

    public final void setDevicePlatform(int i) {
        this.devicePlatform = i;
    }

    public final void setDistrictCode(String str) {
        this.districtCode = str;
    }

    public final void setDitoVersion(String str) {
        this.ditoVersion = str;
    }

    public final void setFirstPullScene(int i) {
        this.firstPullScene = i;
    }

    public final void setFloatInfo(String str) {
        this.floatInfo = str;
    }

    public final void setGuideParam(String str) {
        this.guideParam = str;
    }

    public final void setLifeMallTrackParams(String str) {
        this.lifeMallTrackParams = str;
    }

    public final void setLocationPermission(boolean z) {
        this.locationPermission = z;
    }

    public final void setLynxRequestParam(String str) {
        this.lynxRequestParam = str;
    }

    public final void setNearbyRequestMode(int i) {
        this.nearbyRequestMode = i;
    }

    public final void setNeedPersonalRecommend(String str) {
        this.needPersonalRecommend = str;
    }

    public final void setPageType(int i) {
        this.pageType = i;
    }

    public final void setRefresh(String str) {
        this.refresh = str;
    }

    public final void setRestartStoreParam(String str) {
        this.restartStoreParam = str;
    }

    public final void setRoamCityCode(String str) {
        this.roamCityCode = str;
    }

    public final void setRoamCityName(String str) {
        this.roamCityName = str;
    }

    public final void setRoamLevel(int i) {
        this.roamLevel = i;
    }

    public final void setServerTransParam(String str) {
        this.serverTransParam = str;
    }

    public final void setTransParam(String str) {
        this.transParam = str;
    }

    public final void setTransformerVersion(Integer num) {
        this.transformerVersion = num;
    }
}

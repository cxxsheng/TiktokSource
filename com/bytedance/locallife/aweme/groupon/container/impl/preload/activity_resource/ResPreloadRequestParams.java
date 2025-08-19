package com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource;

import X.C021S;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class ResPreloadRequestParams {

    @SerializedName("control_param")
    public String controlParam;

    @SerializedName("first_pull_scene")
    public Integer firstPullScene;

    @SerializedName("groupon_transformer_version")
    public Integer grouponTransformerVersion;

    @SerializedName("is_pad")
    public boolean isPad;

    @SerializedName("page_style")
    public Integer pageStyle;

    @SerializedName("target_date")
    public Long targetDate;

    @SerializedName("city_code")
    public String cityCode = "";

    @SerializedName("dito_version")
    public String ditoVersion = "";

    @SerializedName("multi_tab_enable")
    public boolean multiTabEnable = true;

    public final String getCityCode() {
        return this.cityCode;
    }

    public final String getControlParam() {
        return this.controlParam;
    }

    public final String getDitoVersion() {
        return this.ditoVersion;
    }

    public final Integer getFirstPullScene() {
        return this.firstPullScene;
    }

    public final Integer getGrouponTransformerVersion() {
        return this.grouponTransformerVersion;
    }

    public final boolean getMultiTabEnable() {
        return this.multiTabEnable;
    }

    public final Integer getPageStyle() {
        return this.pageStyle;
    }

    public final Long getTargetDate() {
        return this.targetDate;
    }

    public final boolean isPad() {
        return this.isPad;
    }

    public final Map<String, Object> toFieldMap() {
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonHolder.LIZIZ().getGson(), this);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            return C021S.LJIIJ(jSONObjectAnyToJSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.pre1.activity_resource.ResPreloadRequestParams", "tfiema", "org/json/JSONException", ProfileManager.VERSION);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public final void setCityCode(String str) {
        this.cityCode = str;
    }

    public final void setControlParam(String str) {
        this.controlParam = str;
    }

    public final void setDitoVersion(String str) {
        this.ditoVersion = str;
    }

    public final void setFirstPullScene(Integer num) {
        this.firstPullScene = num;
    }

    public final void setGrouponTransformerVersion(Integer num) {
        this.grouponTransformerVersion = num;
    }

    public final void setMultiTabEnable(boolean z) {
        this.multiTabEnable = z;
    }

    public final void setPad(boolean z) {
        this.isPad = z;
    }

    public final void setPageStyle(Integer num) {
        this.pageStyle = num;
    }

    public final void setTargetDate(Long l) {
        this.targetDate = l;
    }
}

package com.ss.android.ugc.aweme.poi.ui.publish;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiCouponActivityStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;

/* loaded from: classes38.dex */
public class PoiStructInToolsLine {

    @SerializedName("mPoiRateId")
    public String mPoiRateId;

    @SerializedName("mPoiRatePrompt")
    public String mPoiRatePrompt;
    public PoiStruct poi;
    public PoiCouponActivityStruct poiActivity;
    public final int version = 1;

    public String getPoiId() {
        return this.poi.poiId;
    }

    public String getPoiName() {
        return this.poi.poiName;
    }

    public String toJson() {
        return GsonProtectorUtils.toJson(new Gson(), this);
    }

    public static String filter(String str) {
        PoiStructInToolsLine poiStructInToolsLineFromJson = fromJson(str);
        if (poiStructInToolsLineFromJson != null) {
            return poiStructInToolsLineFromJson.toJson();
        }
        return null;
    }

    public static boolean hasPoiActivity(PoiStructInToolsLine poiStructInToolsLine) {
        if (poiStructInToolsLine != null && poiStructInToolsLine.poiActivity != null) {
            return true;
        }
        return false;
    }

    public static String filterForDraft(String str) {
        PoiStructInToolsLine poiStructInToolsLineFromJson = fromJson(str);
        if (hasPoiActivity(poiStructInToolsLineFromJson)) {
            poiStructInToolsLineFromJson.poiActivity = null;
            return poiStructInToolsLineFromJson.toJson();
        }
        if (poiStructInToolsLineFromJson == null || poiStructInToolsLineFromJson.poi == null) {
            return null;
        }
        return str;
    }

    public static PoiStructInToolsLine fromJson(String str) {
        try {
            return (PoiStructInToolsLine) new Gson().fromJson(str, PoiStructInToolsLine.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.pu.poi229", "fj", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}

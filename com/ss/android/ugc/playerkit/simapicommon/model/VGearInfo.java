package com.ss.android.ugc.playerkit.simapicommon.model;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class VGearInfo implements Serializable {
    public final String uVmaf;
    public final String vGearId;
    public final String vGearTag;

    public VGearInfo() {
        this(null);
    }

    public Map<String, String> toMap() {
        HashMap map = new HashMap();
        map.put("v_gear_id", this.vGearId);
        if (!PlayerSettingCenter.getTurnOffSusPectedEvent()) {
            map.put("v_gear_tag", this.vGearTag);
        }
        map.put("u_vmaf", this.uVmaf);
        return map;
    }

    public VGearInfo(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.vGearId = "";
            this.vGearTag = "";
            this.uVmaf = "";
        } else {
            this.vGearId = jSONObject.optString("v_gear_id", "");
            this.vGearTag = jSONObject.optString("v_gear_tag", "");
            this.uVmaf = jSONObject.optString("u_vmaf", "");
        }
    }
}

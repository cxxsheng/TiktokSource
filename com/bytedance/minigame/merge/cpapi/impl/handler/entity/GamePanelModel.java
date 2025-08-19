package com.bytedance.minigame.merge.cpapi.impl.handler.entity;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.utils.NativeDimenUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class GamePanelModel {
    public String callFrom;
    public boolean isDataIllegal;
    public int left;
    public String oneGameSize;
    public int operateId;
    public String operation;
    public JSONObject query;
    public JSONObject stylePosition;
    public int top;
    public String type;

    public Boolean isNineType() {
        return Boolean.TRUE;
    }

    public boolean hasPositionData() {
        if (this.stylePosition != null) {
            return true;
        }
        return false;
    }

    public String getLocation() {
        if ("ad".equals(this.callFrom)) {
            return "grid_ad";
        }
        return "grid_cp";
    }

    public Boolean isFourType() {
        return Boolean.valueOf("four".equals(this.type));
    }

    public Boolean isOneType() {
        return Boolean.valueOf("one".equals(this.type));
    }

    public String getRecommendType() {
        String str = this.type;
        str.getClass();
        if (!str.equals("four")) {
            if (!str.equals("nine")) {
                return "one_style_type";
            }
            return "nine_style_type";
        }
        return "four_style_type";
    }

    public String getQuery(String str) {
        JSONObject jSONObject = this.query;
        if (jSONObject == null) {
            return "";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public GamePanelModel(String str) {
        this.operation = "";
        this.oneGameSize = "medium";
        this.callFrom = "ad";
        this.type = str;
    }

    public void parseOneGameGamePanel(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("position");
        this.stylePosition = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject != null) {
            this.left = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("left", 0));
            this.top = NativeDimenUtil.convertRxToPx(this.stylePosition.optInt("top", 0));
        }
    }

    public GamePanelModel(String str, String str2) {
        this.operation = "";
        this.oneGameSize = "medium";
        this.callFrom = str2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.operation = jSONObject.optString("operation");
            this.query = jSONObject.optJSONObject("query");
            this.type = jSONObject.optString("type");
            this.operateId = jSONObject.optInt("operateId", -1);
            if (this.type.isEmpty()) {
                this.type = jSONObject.optString("gridCount");
            }
            this.oneGameSize = jSONObject.optString("size");
            if (this.operation.isEmpty()) {
                this.isDataIllegal = true;
            }
            if ("one".equals(this.type)) {
                parseOneGameGamePanel(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ent1.gam114", "<i", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("GamePanelModel", e);
        }
    }
}

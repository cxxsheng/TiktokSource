package com.bytedance.minigame.merge.cpapi.impl.handler.entity;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class GridGamePanelModel extends GamePanelModel {
    public GridGamePanelModel(String str) {
        super(str);
    }

    @Override // com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel
    public String getQuery(String str) {
        if (this.query == null || str.isEmpty()) {
            return "";
        }
        return this.query.optString(str, "");
    }

    public GridGamePanelModel(BdpAppContext bdpAppContext, String str, String str2) {
        super(str, str2);
        this.callFrom = str2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("gridCount");
            this.type = strOptString;
            if ("one".equals(strOptString)) {
                parseOneGameGamePanel(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ent1.gri2", "<i", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("GamePanelModel", e);
        }
    }
}

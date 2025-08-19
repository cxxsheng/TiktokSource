package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SubscribeUpdateObj {
    public final boolean mainswitch;
    public final List<SwitchesObj> switches;

    public final String paramErrMsg() {
        return null;
    }

    public static final class SwitchesObj {
        public final boolean accept;
        public final String tplid;

        public final String paramErrMsg() {
            if (this.tplid.length() == 0) {
                return "tplid is empty!";
            }
            return null;
        }

        public final JSONObject toJSON() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tpl_id", this.tplid);
            jSONObject.put("accept", this.accept);
            return jSONObject;
        }

        public SwitchesObj(String tplid, boolean z) {
            Intrinsics.checkNotNullParameter(tplid, "tplid");
            this.tplid = tplid;
            this.accept = z;
        }
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("main_switch", this.mainswitch);
        List<SwitchesObj> list = this.switches;
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(((SwitchesObj) it.next()).toJSON());
        }
        jSONObject.put("switches", jSONArray);
        return jSONObject;
    }

    public SubscribeUpdateObj(boolean z, List<SwitchesObj> switches) {
        Intrinsics.checkNotNullParameter(switches, "switches");
        this.mainswitch = z;
        this.switches = switches;
    }
}

package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class OpenKtvChallengeModel extends BaseSchemaModel {
    public ArrayList<Integer> playMode;

    @SerializedName("source_params")
    public String sourceParams;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_open_ktv_challenge";
    }

    public final ArrayList<Integer> getPlayMode() {
        return this.playMode;
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }

    public final ArrayList<Integer> getPlayModes() {
        ArrayList<Integer> arrayList = null;
        if (this.sourceParams == null) {
            return null;
        }
        ArrayList<Integer> arrayList2 = this.playMode;
        if (arrayList2 != null) {
            return arrayList2;
        }
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(this.sourceParams), "play_mode");
            if (jSONArray != null) {
                ArrayList<Integer> arrayList3 = new ArrayList<>();
                try {
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        arrayList3.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(jSONArray, i)));
                    }
                    arrayList = arrayList3;
                } catch (Exception e) {
                    e = e;
                    arrayList = arrayList3;
                    CatcherTrace.reportThrowable(e, "c.b.a.li.sc.mo.ope143", "gplmod5", "java/lang/Exception", ProfileManager.VERSION);
                    this.playMode = arrayList;
                    return arrayList;
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        this.playMode = arrayList;
        return arrayList;
    }

    public final void setPlayMode(ArrayList<Integer> arrayList) {
        this.playMode = arrayList;
    }

    public final void setSourceParams(String str) {
        this.sourceParams = str;
    }
}

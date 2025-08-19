package com.bytedance.vcloud.networkpredictor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SpeedPredictorRecord {
    public String mFileId = "";
    public ArrayList<SpeedPredictorRecordItem> mSpeedRecordItems;

    public String getFileId() {
        return this.mFileId;
    }

    public ArrayList<SpeedPredictorRecordItem> getSpeedRecordItems() {
        return this.mSpeedRecordItems;
    }

    public void setFileId(String str) {
        this.mFileId = str;
    }

    public void setSpeedRecordItems(ArrayList<SpeedPredictorRecordItem> arrayList) {
        this.mSpeedRecordItems = arrayList;
    }

    public void extractFields(JSONObject jSONObject) throws Exception {
        if (jSONObject == null) {
            return;
        }
        this.mFileId = jSONObject.optString("stream_id");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("downinfo");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            this.mSpeedRecordItems = new ArrayList<>();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    SpeedPredictorRecordItem speedPredictorRecordItem = new SpeedPredictorRecordItem();
                    speedPredictorRecordItem.extractFields(jSONObject2);
                    this.mSpeedRecordItems.add(speedPredictorRecordItem);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.vcloud.networkpredictor.SpeedPredictorRecord", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
                    throw e;
                }
            }
        }
    }
}

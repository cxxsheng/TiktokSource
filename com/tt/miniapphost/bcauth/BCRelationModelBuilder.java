package com.tt.miniapphost.bcauth;

import com.bytedance.bdp.appbase.json.Constraints;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BCRelationModelBuilder {
    public BCRelationModel data;
    public JSONObject jsonObject;

    public BCRelationModel data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public BCRelationModelBuilder(BCRelationModel bCRelationModel) throws JSONException {
        this.data = bCRelationModel;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("uid", bCRelationModel.uid);
        this.jsonObject.put("sec_uid", bCRelationModel.secUid);
        this.jsonObject.put("open_id", bCRelationModel.openId);
    }

    public BCRelationModelBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        BCRelationModel bCRelationModel = new BCRelationModel();
        this.data = bCRelationModel;
        bCRelationModel.uid = (String) JsonFieldUtils.opt(jSONObject, true, "uid", String.class, bCRelationModel.uid, Constraints.REQUIRED);
        BCRelationModel bCRelationModel2 = this.data;
        bCRelationModel2.secUid = (String) JsonFieldUtils.opt(jSONObject, true, "sec_uid", String.class, bCRelationModel2.secUid, Constraints.REQUIRED);
        BCRelationModel bCRelationModel3 = this.data;
        bCRelationModel3.openId = (String) JsonFieldUtils.opt(jSONObject, true, "open_id", String.class, bCRelationModel3.openId, Constraints.REQUIRED);
    }
}

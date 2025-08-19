package com.tt.miniapp.encrypt;

import com.bytedance.bdp.appbase.json.Constraints;
import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class EncryptModelBuilder {
    public EncryptModel data;
    public JSONObject jsonObject;

    public EncryptModel data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public EncryptModelBuilder(EncryptModel encryptModel) throws JSONException {
        this.data = encryptModel;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("encrypt_key", encryptModel.encryptKey);
        this.jsonObject.put("version", encryptModel.version);
        this.jsonObject.put("expire_at", encryptModel.expireTime);
        this.jsonObject.put("iv", encryptModel.iv);
        this.jsonObject.put("create_time", encryptModel.createTime);
    }

    public EncryptModelBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        EncryptModel encryptModel = new EncryptModel();
        this.data = encryptModel;
        encryptModel.encryptKey = (String) JsonFieldUtils.opt(jSONObject, true, "encrypt_key", String.class, encryptModel.encryptKey, new JsonFieldConstraint[0]);
        EncryptModel encryptModel2 = this.data;
        Class cls = Long.TYPE;
        encryptModel2.version = (Long) JsonFieldUtils.opt(jSONObject, true, "version", cls, encryptModel2.version, new JsonFieldConstraint[0]);
        EncryptModel encryptModel3 = this.data;
        encryptModel3.expireTime = (Long) JsonFieldUtils.opt(jSONObject, true, "expire_at", cls, encryptModel3.expireTime, Constraints.REQUIRED);
        EncryptModel encryptModel4 = this.data;
        encryptModel4.iv = (String) JsonFieldUtils.opt(jSONObject, true, "iv", String.class, encryptModel4.iv, new JsonFieldConstraint[0]);
        EncryptModel encryptModel5 = this.data;
        encryptModel5.createTime = (Long) JsonFieldUtils.opt(jSONObject, true, "create_time", cls, encryptModel5.createTime, new JsonFieldConstraint[0]);
    }
}

package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class LiveCertModel extends BaseSchemaModel {

    @SerializedName("cert_app_id")
    public String cert_app_id;

    @SerializedName("extra_params")
    public String extra_params;

    @SerializedName("face_only")
    public int face_only;

    @SerializedName("flow")
    public String flow;

    @SerializedName("identity_code")
    public String identity_code;

    @SerializedName("identity_name")
    public String identity_name;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("ticket")
    public String ticket;

    @SerializedName("unique_id")
    public String uniqueId;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_live_cert";
    }

    public final String getCert_app_id() {
        return this.cert_app_id;
    }

    public final String getExtra_params() {
        return this.extra_params;
    }

    public final int getFace_only() {
        return this.face_only;
    }

    public final String getFlow() {
        return this.flow;
    }

    public final String getIdentity_code() {
        return this.identity_code;
    }

    public final String getIdentity_name() {
        return this.identity_name;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public LiveCertModel() {
        this.uniqueId = "";
    }

    public final void setCert_app_id(String str) {
        this.cert_app_id = str;
    }

    public final void setExtra_params(String str) {
        this.extra_params = str;
    }

    public final void setFace_only(int i) {
        this.face_only = i;
    }

    public final void setFlow(String str) {
        this.flow = str;
    }

    public final void setIdentity_code(String str) {
        this.identity_code = str;
    }

    public final void setIdentity_name(String str) {
        this.identity_name = str;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setTicket(String str) {
        this.ticket = str;
    }

    public final void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public LiveCertModel(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7) {
        this();
        this.flow = str;
        this.scene = str2;
        this.ticket = str3;
        this.cert_app_id = str4;
        this.identity_name = str5;
        this.identity_code = str6;
        this.face_only = i;
        this.extra_params = str7;
    }
}

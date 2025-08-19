package com.bytedance.unbridge.model;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BridgeMsg {
    public String callbackId;
    public int code;
    public JSONObject data;
    public String failMsg;
    public String msgId;
    public int nativeSdkVer;
    public JSONObject param;
    public int source;
    public String target;
    public int type;
    public int unitySdkVer;

    public String getCallbackId() {
        return this.callbackId;
    }

    public int getCode() {
        return this.code;
    }

    public JSONObject getData() {
        return this.data;
    }

    public String getFailMsg() {
        return this.failMsg;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public int getNativeSdkVer() {
        return this.nativeSdkVer;
    }

    public JSONObject getParam() {
        return this.param;
    }

    public int getSource() {
        return this.source;
    }

    public String getTarget() {
        return this.target;
    }

    public int getType() {
        return this.type;
    }

    public int getUnitySdkVer() {
        return this.unitySdkVer;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BridgeMsg{msgId=");
        sb.append(this.msgId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", callbackId=");
        sb.append(this.callbackId);
        sb.append(", target='");
        sb.append(this.target);
        sb.append('\'');
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", param=");
        sb.append(this.param);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", failMsg='");
        sb.append(this.failMsg);
        sb.append('\'');
        sb.append(", unitySdkVer=");
        sb.append(this.unitySdkVer);
        sb.append(", nativeSdkVer=");
        sb.append(this.nativeSdkVer);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCallbackId(String str) {
        this.callbackId = str;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setData(JSONObject jSONObject) {
        this.data = jSONObject;
    }

    public void setFailMsg(String str) {
        this.failMsg = str;
    }

    public void setMsgId(String str) {
        this.msgId = str;
    }

    public void setNativeSdkVer(int i) {
        this.nativeSdkVer = i;
    }

    public void setParam(JSONObject jSONObject) {
        this.param = jSONObject;
    }

    public void setSource(int i) {
        this.source = i;
    }

    public void setTarget(String str) {
        this.target = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUnitySdkVer(int i) {
        this.unitySdkVer = i;
    }
}

package com.ss.android.ugc.aweme.hamlet.impl.vbridge.model;

import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BridgeMsg {
    public long callbackId;
    public int code;
    public JSONObject data;
    public String failMsg;
    public int isCallback;
    public long msgId;
    public JSONObject param;
    public String target;
    public int type;

    public long getCallbackId() {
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

    public int getIsCallback() {
        return this.isCallback;
    }

    public long getMsgId() {
        return this.msgId;
    }

    public JSONObject getParam() {
        return this.param;
    }

    public String getTarget() {
        return this.target;
    }

    public int getType() {
        return this.type;
    }

    public String toString() {
        return "BridgeMsg{msgId=" + this.msgId + ", type=" + this.type + ", callbackId=" + this.callbackId + ", target='" + this.target + "', isCallback=" + this.isCallback + ", data=" + this.data + ", param=" + this.param + ", code=" + this.code + ", failMsg='" + this.failMsg + "'}";
    }

    public void setCallbackId(long j) {
        this.callbackId = j;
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

    public void setIsCallback(boolean z) {
        this.isCallback = z ? 1 : 0;
    }

    public void setMsgId(long j) {
        this.msgId = j;
    }

    public void setParam(JSONObject jSONObject) {
        this.param = jSONObject;
    }

    public void setTarget(String str) {
        this.target = str;
    }

    public void setType(int i) {
        this.type = i;
    }
}

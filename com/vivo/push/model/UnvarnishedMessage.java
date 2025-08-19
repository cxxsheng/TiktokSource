package com.vivo.push.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.vivo.push.util.q;
import com.vivo.push.util.t;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class UnvarnishedMessage {
    public String mMessage;
    public long mMsgId;
    public int mTargetType;
    public String mTragetContent;
    public Map<String, String> mParams = new HashMap();
    public int mTransmissionMessageEventType = 0;

    public String getMessage() {
        return this.mMessage;
    }

    public long getMsgId() {
        return this.mMsgId;
    }

    public Map<String, String> getParams() {
        return this.mParams;
    }

    public int getTargetType() {
        return this.mTargetType;
    }

    public String getTragetContent() {
        return this.mTragetContent;
    }

    public boolean isTransMsgArrive() {
        if (this.mTransmissionMessageEventType == 0) {
            return true;
        }
        return false;
    }

    public boolean isTransMsgExpired() {
        if (this.mTransmissionMessageEventType == 1) {
            return true;
        }
        return false;
    }

    public UnvarnishedMessage() {
    }

    public String unpackToJson() {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(this.mTargetType);
        jSONArray.put(this.mTragetContent);
        jSONArray.put(this.mMessage);
        Object map = this.mParams;
        if (map == null) {
            map = new HashMap();
        }
        jSONArray.put(map);
        return jSONArray.toString();
    }

    public void setMessage(String str) {
        this.mMessage = str;
    }

    public void setMsgId(long j) {
        this.mMsgId = j;
    }

    public void setParams(Map<String, String> map) {
        this.mParams = map;
    }

    public void setTargetType(int i) {
        this.mTargetType = i;
    }

    public void setTragetContent(String str) {
        this.mTragetContent = str;
    }

    public void setTransmissionMessageEventType(int i) {
        this.mTransmissionMessageEventType = i;
    }

    public UnvarnishedMessage(String str) {
        packToObj(str);
    }

    private void packToObj(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                t.a("UnvarnishedMessage", "unvarnishedMsg pack to obj is null");
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            this.mTargetType = jSONArray.optInt(0);
            this.mTragetContent = JSONArrayProtectorUtils.getString(jSONArray, 1);
            this.mMessage = JSONArrayProtectorUtils.getString(jSONArray, 2);
            this.mParams = q.a(new JSONObject(JSONArrayProtectorUtils.getString(jSONArray, 3)));
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            t.a("UnvarnishedMessage", "unvarnishedMsg pack to obj error", e);
        }
    }
}

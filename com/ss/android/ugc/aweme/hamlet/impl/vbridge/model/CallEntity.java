package com.ss.android.ugc.aweme.hamlet.impl.vbridge.model;

import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;

/* loaded from: classes35.dex */
public class CallEntity {
    public long addTime;
    public String callName;
    public VBridgeCallback callback;
    public long timeout;

    public long getAddTime() {
        return this.addTime;
    }

    public String getCallName() {
        return this.callName;
    }

    public VBridgeCallback getCallback() {
        return this.callback;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public void setAddTime(long j) {
        this.addTime = j;
    }

    public void setCallName(String str) {
        this.callName = str;
    }

    public void setCallback(VBridgeCallback vBridgeCallback) {
        this.callback = vBridgeCallback;
    }

    public void setTimeout(long j) {
        this.timeout = j;
    }
}

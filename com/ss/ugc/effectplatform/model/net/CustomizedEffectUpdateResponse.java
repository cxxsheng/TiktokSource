package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import java.io.Serializable;

/* loaded from: classes24.dex */
public class CustomizedEffectUpdateResponse extends AbstractC2317351FgY<CustomizedEffectUpdateResponse> implements Serializable {
    public String message;
    public int status_code;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CustomizedEffectUpdateResponse getResponseData() {
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    public int getStatus_code() {
        return this.status_code;
    }

    public CustomizedEffectUpdateResponse() {
        this(0, null);
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ CustomizedEffectUpdateResponse getResponseData() {
        getResponseData();
        return this;
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return getMessage();
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return getStatus_code();
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setStatus_code(int i) {
        this.status_code = i;
    }

    public CustomizedEffectUpdateResponse(int i, String str) {
        this.status_code = i;
        this.message = str;
    }
}

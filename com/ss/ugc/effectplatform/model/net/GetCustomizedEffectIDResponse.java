package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class GetCustomizedEffectIDResponse extends AbstractC2317351FgY<GetCustomizedEffectIDData> implements Serializable {
    public GetCustomizedEffectIDData data;
    public String message;
    public int status_code;

    public GetCustomizedEffectIDData getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public int getStatus_code() {
        return this.status_code;
    }

    public GetCustomizedEffectIDResponse() {
        this(null, 0, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public GetCustomizedEffectIDData getResponseData() {
        return getData();
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return getMessage();
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return getStatus_code();
    }

    public void setData(GetCustomizedEffectIDData getCustomizedEffectIDData) {
        this.data = getCustomizedEffectIDData;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setStatus_code(int i) {
        this.status_code = i;
    }

    public GetCustomizedEffectIDResponse(GetCustomizedEffectIDData getCustomizedEffectIDData, int i, String str) {
        this.data = getCustomizedEffectIDData;
        this.status_code = i;
        this.message = str;
    }
}

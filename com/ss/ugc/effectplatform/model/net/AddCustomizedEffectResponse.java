package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import java.io.Serializable;

/* loaded from: classes47.dex */
public class AddCustomizedEffectResponse extends AbstractC2317351FgY<AddCustomizedEffectResponse> implements Serializable {
    public AddCustomizedEffectData data;
    public String effectZipPath;
    public String iconPath;
    public String message;
    public int status_code;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public AddCustomizedEffectResponse getResponseData() {
        return this;
    }

    public AddCustomizedEffectData getData() {
        return this.data;
    }

    public String getEffectZipPath() {
        return this.effectZipPath;
    }

    public String getIconPath() {
        return this.iconPath;
    }

    public String getMessage() {
        return this.message;
    }

    public int getStatus_code() {
        return this.status_code;
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ AddCustomizedEffectResponse getResponseData() {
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

    public AddCustomizedEffectResponse() {
        this(0, null, null, null, null);
    }

    public void setData(AddCustomizedEffectData addCustomizedEffectData) {
        this.data = addCustomizedEffectData;
    }

    public void setEffectZipPath(String str) {
        this.effectZipPath = str;
    }

    public void setIconPath(String str) {
        this.iconPath = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setStatus_code(int i) {
        this.status_code = i;
    }

    public AddCustomizedEffectResponse(int i, String str, AddCustomizedEffectData addCustomizedEffectData, String str2, String str3) {
        this.status_code = i;
        this.message = str;
        this.data = addCustomizedEffectData;
        this.effectZipPath = str2;
        this.iconPath = str3;
    }
}

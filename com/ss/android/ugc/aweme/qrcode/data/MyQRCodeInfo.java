package com.ss.android.ugc.aweme.qrcode.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class MyQRCodeInfo implements Serializable {

    @SerializedName("aigc_qr")
    public AiQRCodeStruct aigcCode;

    @SerializedName("code_url")
    public UrlModel originCodeUrl;

    public final AiQRCodeStruct getAigcCode() {
        return this.aigcCode;
    }

    public final UrlModel getOriginCodeUrl() {
        return this.originCodeUrl;
    }

    public final void setAigcCode(AiQRCodeStruct aiQRCodeStruct) {
        this.aigcCode = aiQRCodeStruct;
    }

    public final void setOriginCodeUrl(UrlModel urlModel) {
        this.originCodeUrl = urlModel;
    }
}

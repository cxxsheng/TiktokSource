package com.ss.android.ugc.aweme.qrcode.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class AiQRCodeStruct implements Serializable {

    @SerializedName("created_at")
    public long createAt;

    @SerializedName("background_url")
    public UrlModel qrImageBgModel;

    @SerializedName("code_url")
    public UrlModel qrImageModel;

    @SerializedName("type")
    public int type;

    public final long getCreateAt() {
        return this.createAt;
    }

    public final UrlModel getQrImageBgModel() {
        return this.qrImageBgModel;
    }

    public final UrlModel getQrImageModel() {
        return this.qrImageModel;
    }

    public final int getType() {
        return this.type;
    }

    public final String getId() {
        String uri;
        UrlModel urlModel = this.qrImageModel;
        if (urlModel == null || (uri = urlModel.getUri()) == null) {
            return "";
        }
        return uri;
    }

    public final void setCreateAt(long j) {
        this.createAt = j;
    }

    public final void setQrImageBgModel(UrlModel urlModel) {
        this.qrImageBgModel = urlModel;
    }

    public final void setQrImageModel(UrlModel urlModel) {
        this.qrImageModel = urlModel;
    }

    public final void setType(int i) {
        this.type = i;
    }
}

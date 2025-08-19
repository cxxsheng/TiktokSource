package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StickerUploadAuthKeyResponse extends AbstractC2317351FgY<StickerUploadAuthKeyResponse> implements Serializable {
    public int status_code;
    public String status_msg;
    public StickerUploadAuthKeyModel upload_sticker_config;

    public final StickerUploadAuthKeyResponse copy(StickerUploadAuthKeyModel stickerUploadAuthKeyModel, String str, int i) {
        return new StickerUploadAuthKeyResponse(stickerUploadAuthKeyModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerUploadAuthKeyResponse)) {
            return false;
        }
        StickerUploadAuthKeyResponse stickerUploadAuthKeyResponse = (StickerUploadAuthKeyResponse) obj;
        return Intrinsics.areEqual(this.upload_sticker_config, stickerUploadAuthKeyResponse.upload_sticker_config) && Intrinsics.areEqual(this.status_msg, stickerUploadAuthKeyResponse.status_msg) && this.status_code == stickerUploadAuthKeyResponse.status_code;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public StickerUploadAuthKeyResponse getResponseData() {
        return this;
    }

    public int hashCode() {
        StickerUploadAuthKeyModel stickerUploadAuthKeyModel = this.upload_sticker_config;
        int iHashCode = (stickerUploadAuthKeyModel == null ? 0 : stickerUploadAuthKeyModel.hashCode()) * 31;
        String str = this.status_msg;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerUploadAuthKeyResponse(upload_sticker_config=");
        sb.append(this.upload_sticker_config);
        sb.append(", status_msg=");
        sb.append((Object) this.status_msg);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return this.status_msg;
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return this.status_code;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final String getStatus_msg() {
        return this.status_msg;
    }

    public final StickerUploadAuthKeyModel getUpload_sticker_config() {
        return this.upload_sticker_config;
    }

    public StickerUploadAuthKeyResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ StickerUploadAuthKeyResponse getResponseData() {
        getResponseData();
        return this;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public final void setStatus_msg(String str) {
        this.status_msg = str;
    }

    public final void setUpload_sticker_config(StickerUploadAuthKeyModel stickerUploadAuthKeyModel) {
        this.upload_sticker_config = stickerUploadAuthKeyModel;
    }

    public StickerUploadAuthKeyResponse(StickerUploadAuthKeyModel stickerUploadAuthKeyModel, String str, int i) {
        this.upload_sticker_config = stickerUploadAuthKeyModel;
        this.status_msg = str;
        this.status_code = i;
    }
}

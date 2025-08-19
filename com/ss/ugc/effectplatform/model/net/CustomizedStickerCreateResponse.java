package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CustomizedStickerCreateResponse extends AbstractC2317351FgY<CustomizedStickerCreateResponse> implements Serializable {
    public int status_code;
    public String status_msg;
    public Long sticker_id;

    public final CustomizedStickerCreateResponse copy(Long l, String str, int i) {
        return new CustomizedStickerCreateResponse(l, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomizedStickerCreateResponse)) {
            return false;
        }
        CustomizedStickerCreateResponse customizedStickerCreateResponse = (CustomizedStickerCreateResponse) obj;
        return Intrinsics.areEqual(this.sticker_id, customizedStickerCreateResponse.sticker_id) && Intrinsics.areEqual(this.status_msg, customizedStickerCreateResponse.status_msg) && this.status_code == customizedStickerCreateResponse.status_code;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CustomizedStickerCreateResponse getResponseData() {
        return this;
    }

    public int hashCode() {
        Long l = this.sticker_id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.status_msg;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomizedStickerCreateResponse(sticker_id=");
        sb.append(this.sticker_id);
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

    public final Long getSticker_id() {
        return this.sticker_id;
    }

    public CustomizedStickerCreateResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ CustomizedStickerCreateResponse getResponseData() {
        getResponseData();
        return this;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public final void setStatus_msg(String str) {
        this.status_msg = str;
    }

    public final void setSticker_id(Long l) {
        this.sticker_id = l;
    }

    public CustomizedStickerCreateResponse(Long l, String str, int i) {
        this.sticker_id = l;
        this.status_msg = str;
        this.status_code = i;
    }
}

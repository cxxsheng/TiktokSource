package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfoStickerListResponse extends AbstractC2317351FgY<InfoStickerListResponse> implements Serializable {
    public InfoStickerListModel data;
    public String message;
    public int status_code;

    public final InfoStickerListResponse copy(InfoStickerListModel infoStickerListModel, String str, int i) {
        return new InfoStickerListResponse(infoStickerListModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfoStickerListResponse)) {
            return false;
        }
        InfoStickerListResponse infoStickerListResponse = (InfoStickerListResponse) obj;
        return Intrinsics.areEqual(this.data, infoStickerListResponse.data) && Intrinsics.areEqual(this.message, infoStickerListResponse.message) && this.status_code == infoStickerListResponse.status_code;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public InfoStickerListResponse getResponseData() {
        return this;
    }

    public int hashCode() {
        InfoStickerListModel infoStickerListModel = this.data;
        int iHashCode = (infoStickerListModel == null ? 0 : infoStickerListModel.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoStickerListResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InfoStickerListModel getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return this.message;
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return this.status_code;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public InfoStickerListResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ InfoStickerListResponse getResponseData() {
        getResponseData();
        return this;
    }

    public final void setData(InfoStickerListModel infoStickerListModel) {
        this.data = infoStickerListModel;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public InfoStickerListResponse(InfoStickerListModel infoStickerListModel, String str, int i) {
        this.data = infoStickerListModel;
        this.message = str;
        this.status_code = i;
    }
}

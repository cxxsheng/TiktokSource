package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PreloadResponse extends AbstractC2317351FgY<PreloadResponse> implements Serializable {
    public PreloadResponseModel data;
    public int status_code;
    public String status_msg;

    public final PreloadResponse copy(PreloadResponseModel preloadResponseModel, String str, int i) {
        return new PreloadResponse(preloadResponseModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadResponse)) {
            return false;
        }
        PreloadResponse preloadResponse = (PreloadResponse) obj;
        return Intrinsics.areEqual(this.data, preloadResponse.data) && Intrinsics.areEqual(this.status_msg, preloadResponse.status_msg) && this.status_code == preloadResponse.status_code;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public PreloadResponse getResponseData() {
        return this;
    }

    public int hashCode() {
        PreloadResponseModel preloadResponseModel = this.data;
        int iHashCode = (preloadResponseModel == null ? 0 : preloadResponseModel.hashCode()) * 31;
        String str = this.status_msg;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadResponse(data=");
        sb.append(this.data);
        sb.append(", status_msg=");
        sb.append((Object) this.status_msg);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PreloadResponseModel getData() {
        return this.data;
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

    public PreloadResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ PreloadResponse getResponseData() {
        getResponseData();
        return this;
    }

    public final void setData(PreloadResponseModel preloadResponseModel) {
        this.data = preloadResponseModel;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public final void setStatus_msg(String str) {
        this.status_msg = str;
    }

    public PreloadResponse(PreloadResponseModel preloadResponseModel, String str, int i) {
        this.data = preloadResponseModel;
        this.status_msg = str;
        this.status_code = i;
    }
}

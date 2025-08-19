package com.ss.android.ugc.aweme.sticker.repository.params;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class GenericTemplatePanelResp {
    public final GenericTemplatePanelData data;
    public final String message;
    public final int status_code;

    public final GenericTemplatePanelResp copy(String str, int i, GenericTemplatePanelData genericTemplatePanelData) {
        return new GenericTemplatePanelResp(str, i, genericTemplatePanelData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericTemplatePanelResp)) {
            return false;
        }
        GenericTemplatePanelResp genericTemplatePanelResp = (GenericTemplatePanelResp) obj;
        return Intrinsics.areEqual(this.message, genericTemplatePanelResp.message) && this.status_code == genericTemplatePanelResp.status_code && Intrinsics.areEqual(this.data, genericTemplatePanelResp.data);
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.status_code) * 31;
        GenericTemplatePanelData genericTemplatePanelData = this.data;
        return iHashCode + (genericTemplatePanelData != null ? genericTemplatePanelData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplatePanelResp(message=");
        sb.append(this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GenericTemplatePanelData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public GenericTemplatePanelResp() {
        this(null, 0, null);
    }

    public GenericTemplatePanelResp(String str, int i, GenericTemplatePanelData genericTemplatePanelData) {
        this.message = str;
        this.status_code = i;
        this.data = genericTemplatePanelData;
    }
}

package com.bytedance.android.window.shop.repository.dto;

import X.C0D50;
import X.C319110CWc;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class WindowAuthorInfoResponseDTO extends CommerceBaseResponse {

    @SerializedName("window_author_info")
    public final C0D50 windowAuthorInfo;

    @SerializedName("cart_entry_info")
    public final C319110CWc windowCartEntryInfo;

    public final WindowAuthorInfoResponseDTO copy(C0D50 c0d50, C319110CWc c319110CWc) {
        return new WindowAuthorInfoResponseDTO(c0d50, c319110CWc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowAuthorInfoResponseDTO)) {
            return false;
        }
        WindowAuthorInfoResponseDTO windowAuthorInfoResponseDTO = (WindowAuthorInfoResponseDTO) obj;
        return Intrinsics.areEqual(this.windowAuthorInfo, windowAuthorInfoResponseDTO.windowAuthorInfo) && Intrinsics.areEqual(this.windowCartEntryInfo, windowAuthorInfoResponseDTO.windowCartEntryInfo);
    }

    public int hashCode() {
        C0D50 c0d50 = this.windowAuthorInfo;
        int iHashCode = (c0d50 == null ? 0 : c0d50.hashCode()) * 31;
        C319110CWc c319110CWc = this.windowCartEntryInfo;
        return iHashCode + (c319110CWc != null ? c319110CWc.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowAuthorInfoResponseDTO(windowAuthorInfo=");
        sb.append(this.windowAuthorInfo);
        sb.append(", windowCartEntryInfo=");
        sb.append(this.windowCartEntryInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0D50 getWindowAuthorInfo() {
        return this.windowAuthorInfo;
    }

    public final C319110CWc getWindowCartEntryInfo() {
        return this.windowCartEntryInfo;
    }

    public WindowAuthorInfoResponseDTO() {
        this(null, null);
    }

    public WindowAuthorInfoResponseDTO(C0D50 c0d50, C319110CWc c319110CWc) {
        this.windowAuthorInfo = c0d50;
        this.windowCartEntryInfo = c319110CWc;
    }
}

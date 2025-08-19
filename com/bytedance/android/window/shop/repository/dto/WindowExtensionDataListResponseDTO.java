package com.bytedance.android.window.shop.repository.dto;

import X.C606960NkZ;
import X.C607000Nkd;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowExtensionDataListResponseDTO extends CommerceBaseResponse {

    @SerializedName("control_info")
    public final C607000Nkd controlInfo;

    @SerializedName("mix_full_cards")
    public final List<C606960NkZ> mixFullCards;

    public final WindowExtensionDataListResponseDTO copy(List<C606960NkZ> list, C607000Nkd c607000Nkd) {
        return new WindowExtensionDataListResponseDTO(list, c607000Nkd);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowExtensionDataListResponseDTO)) {
            return false;
        }
        WindowExtensionDataListResponseDTO windowExtensionDataListResponseDTO = (WindowExtensionDataListResponseDTO) obj;
        return Intrinsics.areEqual(this.mixFullCards, windowExtensionDataListResponseDTO.mixFullCards) && Intrinsics.areEqual(this.controlInfo, windowExtensionDataListResponseDTO.controlInfo);
    }

    public int hashCode() {
        List<C606960NkZ> list = this.mixFullCards;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C607000Nkd c607000Nkd = this.controlInfo;
        return iHashCode + (c607000Nkd != null ? c607000Nkd.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowExtensionDataListResponseDTO(mixFullCards=");
        sb.append(this.mixFullCards);
        sb.append(", controlInfo=");
        sb.append(this.controlInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C607000Nkd getControlInfo() {
        return this.controlInfo;
    }

    public final List<C606960NkZ> getMixFullCards() {
        return this.mixFullCards;
    }

    public WindowExtensionDataListResponseDTO() {
        this(null, null);
    }

    public WindowExtensionDataListResponseDTO(List<C606960NkZ> list, C607000Nkd c607000Nkd) {
        this.mixFullCards = list;
        this.controlInfo = c607000Nkd;
    }
}

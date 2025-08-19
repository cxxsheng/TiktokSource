package com.bytedance.android.window.shop.repository.dto;

import X.C606960NkZ;
import X.C609650Nou;
import X.C609670Now;
import X.C609750Np4;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHeaderResponseDTO extends CommerceBaseResponse {

    @SerializedName("inventories")
    public final C606960NkZ productListInfo;

    @SerializedName("window_header_basic_info")
    public final C609650Nou shopHeaderBaseInfo;

    @SerializedName("window_header_control_info")
    public final C609670Now shopHeaderControl;

    @SerializedName("window_header_bff")
    public final C609750Np4 windowHeaderBffDataData;

    public final WindowHeaderResponseDTO copy(C609650Nou c609650Nou, C609670Now c609670Now, C606960NkZ c606960NkZ, C609750Np4 c609750Np4) {
        return new WindowHeaderResponseDTO(c609650Nou, c609670Now, c606960NkZ, c609750Np4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowHeaderResponseDTO)) {
            return false;
        }
        WindowHeaderResponseDTO windowHeaderResponseDTO = (WindowHeaderResponseDTO) obj;
        return Intrinsics.areEqual(this.shopHeaderBaseInfo, windowHeaderResponseDTO.shopHeaderBaseInfo) && Intrinsics.areEqual(this.shopHeaderControl, windowHeaderResponseDTO.shopHeaderControl) && Intrinsics.areEqual(this.productListInfo, windowHeaderResponseDTO.productListInfo) && Intrinsics.areEqual(this.windowHeaderBffDataData, windowHeaderResponseDTO.windowHeaderBffDataData);
    }

    public int hashCode() {
        C609650Nou c609650Nou = this.shopHeaderBaseInfo;
        int iHashCode = (c609650Nou == null ? 0 : c609650Nou.hashCode()) * 31;
        C609670Now c609670Now = this.shopHeaderControl;
        int iHashCode2 = (iHashCode + (c609670Now == null ? 0 : c609670Now.hashCode())) * 31;
        C606960NkZ c606960NkZ = this.productListInfo;
        int iHashCode3 = (iHashCode2 + (c606960NkZ == null ? 0 : c606960NkZ.hashCode())) * 31;
        C609750Np4 c609750Np4 = this.windowHeaderBffDataData;
        return iHashCode3 + (c609750Np4 != null ? c609750Np4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHeaderResponseDTO(shopHeaderBaseInfo=");
        sb.append(this.shopHeaderBaseInfo);
        sb.append(", shopHeaderControl=");
        sb.append(this.shopHeaderControl);
        sb.append(", productListInfo=");
        sb.append(this.productListInfo);
        sb.append(", windowHeaderBffDataData=");
        sb.append(this.windowHeaderBffDataData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C606960NkZ getProductListInfo() {
        return this.productListInfo;
    }

    public final C609650Nou getShopHeaderBaseInfo() {
        return this.shopHeaderBaseInfo;
    }

    public final C609670Now getShopHeaderControl() {
        return this.shopHeaderControl;
    }

    public final C609750Np4 getWindowHeaderBffDataData() {
        return this.windowHeaderBffDataData;
    }

    public WindowHeaderResponseDTO() {
        this(null, null, null, null);
    }

    public WindowHeaderResponseDTO(C609650Nou c609650Nou, C609670Now c609670Now, C606960NkZ c606960NkZ, C609750Np4 c609750Np4) {
        this.shopHeaderBaseInfo = c609650Nou;
        this.shopHeaderControl = c609670Now;
        this.productListInfo = c606960NkZ;
        this.windowHeaderBffDataData = c609750Np4;
    }
}

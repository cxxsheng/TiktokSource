package com.bytedance.android.shopping.anchorv4.dto.business;

import X.C02NM;
import X.InterfaceC321780Ccf;
import com.bytedance.android.shopping.anchorv4.data.FindSameSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PicSearchGoodsResponseWrapperDTO implements Serializable, InterfaceC321780Ccf {

    @SerializedName("business_data")
    public final List<PicSearchGoodsData> businessData;

    @SerializedName("source")
    public FindSameSource source;

    @SerializedName("status_code")
    public final Integer statusCode;

    public final PicSearchGoodsResponseWrapperDTO copy(List<PicSearchGoodsData> list, Integer num, FindSameSource findSameSource) {
        return new PicSearchGoodsResponseWrapperDTO(list, num, findSameSource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PicSearchGoodsResponseWrapperDTO)) {
            return false;
        }
        PicSearchGoodsResponseWrapperDTO picSearchGoodsResponseWrapperDTO = (PicSearchGoodsResponseWrapperDTO) obj;
        return Intrinsics.areEqual(this.businessData, picSearchGoodsResponseWrapperDTO.businessData) && Intrinsics.areEqual(this.statusCode, picSearchGoodsResponseWrapperDTO.statusCode) && this.source == picSearchGoodsResponseWrapperDTO.source;
    }

    @Override // X.InterfaceC321780Ccf
    public List<SameGoodsItem> getFeedStruct() {
        return null;
    }

    public C02NM getPageStruct() {
        return null;
    }

    public int hashCode() {
        List<PicSearchGoodsData> list = this.businessData;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        FindSameSource findSameSource = this.source;
        return iHashCode2 + (findSameSource != null ? findSameSource.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PicSearchGoodsResponseWrapperDTO(businessData=");
        sb.append(this.businessData);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PicSearchGoodsData> getBusinessData() {
        return this.businessData;
    }

    @Override // X.InterfaceC321780Ccf
    public List<PicSearchGoodsData> getBusinessDataStruct() {
        return this.businessData;
    }

    public final FindSameSource getSource() {
        return this.source;
    }

    @Override // X.InterfaceC321780Ccf
    public FindSameSource getSourceType() {
        return this.source;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    @Override // X.InterfaceC321780Ccf
    public Integer getStatusCodeInt() {
        return this.statusCode;
    }

    public PicSearchGoodsResponseWrapperDTO() {
        this(null, null, null);
    }

    public final void setSource(FindSameSource findSameSource) {
        this.source = findSameSource;
    }

    public PicSearchGoodsResponseWrapperDTO(List<PicSearchGoodsData> list, Integer num, FindSameSource findSameSource) {
        this.businessData = list;
        this.statusCode = num;
        this.source = findSameSource;
    }
}

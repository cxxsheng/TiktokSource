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
public final class IFindSameGoodsResponseWrapperDTO implements Serializable, InterfaceC321780Ccf {

    @SerializedName("feed")
    public final List<SameGoodsItem> feed;

    @SerializedName("page")
    public final C02NM page;

    @SerializedName("source")
    public FindSameSource source;

    @SerializedName("status_code")
    public final Integer statusCode;

    public final IFindSameGoodsResponseWrapperDTO copy(C02NM c02nm, List<SameGoodsItem> list, Integer num, FindSameSource findSameSource) {
        return new IFindSameGoodsResponseWrapperDTO(c02nm, list, num, findSameSource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IFindSameGoodsResponseWrapperDTO)) {
            return false;
        }
        IFindSameGoodsResponseWrapperDTO iFindSameGoodsResponseWrapperDTO = (IFindSameGoodsResponseWrapperDTO) obj;
        return Intrinsics.areEqual(this.page, iFindSameGoodsResponseWrapperDTO.page) && Intrinsics.areEqual(this.feed, iFindSameGoodsResponseWrapperDTO.feed) && Intrinsics.areEqual(this.statusCode, iFindSameGoodsResponseWrapperDTO.statusCode) && this.source == iFindSameGoodsResponseWrapperDTO.source;
    }

    @Override // X.InterfaceC321780Ccf
    public List<PicSearchGoodsData> getBusinessDataStruct() {
        return null;
    }

    public int hashCode() {
        C02NM c02nm = this.page;
        int iHashCode = (c02nm == null ? 0 : c02nm.hashCode()) * 31;
        List<SameGoodsItem> list = this.feed;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.statusCode;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        FindSameSource findSameSource = this.source;
        return iHashCode3 + (findSameSource != null ? findSameSource.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IFindSameGoodsResponseWrapperDTO(page=");
        sb.append(this.page);
        sb.append(", feed=");
        sb.append(this.feed);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<SameGoodsItem> getFeed() {
        return this.feed;
    }

    @Override // X.InterfaceC321780Ccf
    public List<SameGoodsItem> getFeedStruct() {
        return this.feed;
    }

    public final C02NM getPage() {
        return this.page;
    }

    public C02NM getPageStruct() {
        return this.page;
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

    public IFindSameGoodsResponseWrapperDTO() {
        this(null, null, null, null);
    }

    public final void setSource(FindSameSource findSameSource) {
        this.source = findSameSource;
    }

    public IFindSameGoodsResponseWrapperDTO(C02NM c02nm, List<SameGoodsItem> list, Integer num, FindSameSource findSameSource) {
        this.page = c02nm;
        this.feed = list;
        this.statusCode = num;
        this.source = findSameSource;
    }
}

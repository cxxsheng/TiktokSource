package com.bytedance.android.shopping.api.mall.model;

import X.C583570Mnw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HomePageDTO {
    public static final C583570Mnw Companion = new Object() { // from class: X.0Mnw
    };

    @SerializedName("bff_data")
    public final HomePageBffDTO bff;

    @SerializedName("chunked_data_list")
    public List<ChunkedSectionData> chunkDataList;

    @SerializedName("chunked_section")
    public String chunkedSection;

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName("data_reuse_status")
    public Integer dataReuseStatus;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("server_time")
    public Map<String, ? extends Object> serverTiming;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_message")
    public final String statusMessage;

    public final HomePageDTO copy(HomePageBffDTO homePageBffDTO, boolean z, int i, Integer num, String str, String str2, Map<String, ? extends Object> map, List<ChunkedSectionData> list, Integer num2) {
        return new HomePageDTO(homePageBffDTO, z, i, num, str, str2, map, list, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomePageDTO)) {
            return false;
        }
        HomePageDTO homePageDTO = (HomePageDTO) obj;
        return Intrinsics.areEqual(this.bff, homePageDTO.bff) && this.hasMore == homePageDTO.hasMore && this.cursor == homePageDTO.cursor && Intrinsics.areEqual(this.statusCode, homePageDTO.statusCode) && Intrinsics.areEqual(this.statusMessage, homePageDTO.statusMessage) && Intrinsics.areEqual(this.chunkedSection, homePageDTO.chunkedSection) && Intrinsics.areEqual(this.serverTiming, homePageDTO.serverTiming) && Intrinsics.areEqual(this.chunkDataList, homePageDTO.chunkDataList) && Intrinsics.areEqual(this.dataReuseStatus, homePageDTO.dataReuseStatus);
    }

    public int hashCode() {
        HomePageBffDTO homePageBffDTO = this.bff;
        int iHashCode = (((((homePageBffDTO == null ? 0 : homePageBffDTO.hashCode()) * 31) + (this.hasMore ? 1231 : 1237)) * 31) + this.cursor) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.statusMessage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.chunkedSection;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, ? extends Object> map = this.serverTiming;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        List<ChunkedSectionData> list = this.chunkDataList;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.dataReuseStatus;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageDTO(bff=");
        sb.append(this.bff);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMessage=");
        sb.append(this.statusMessage);
        sb.append(", chunkedSection=");
        sb.append(this.chunkedSection);
        sb.append(", serverTiming=");
        sb.append(this.serverTiming);
        sb.append(", chunkDataList=");
        sb.append(this.chunkDataList);
        sb.append(", dataReuseStatus=");
        sb.append(this.dataReuseStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HomePageBffDTO getBff() {
        return this.bff;
    }

    public final List<ChunkedSectionData> getChunkDataList() {
        return this.chunkDataList;
    }

    public final String getChunkedSection() {
        return this.chunkedSection;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final Integer getDataReuseStatus() {
        return this.dataReuseStatus;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final Map<String, Object> getServerTiming() {
        return this.serverTiming;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public HomePageDTO() {
        this(null, true, 0, 0, null, null, null, null, 0);
    }

    public final void setChunkDataList(List<ChunkedSectionData> list) {
        this.chunkDataList = list;
    }

    public final void setChunkedSection(String str) {
        this.chunkedSection = str;
    }

    public final void setDataReuseStatus(Integer num) {
        this.dataReuseStatus = num;
    }

    public final void setServerTiming(Map<String, ? extends Object> map) {
        this.serverTiming = map;
    }

    public HomePageDTO(HomePageBffDTO homePageBffDTO, boolean z, int i, Integer num, String str, String str2, Map<String, ? extends Object> map, List<ChunkedSectionData> list, Integer num2) {
        this.bff = homePageBffDTO;
        this.hasMore = z;
        this.cursor = i;
        this.statusCode = num;
        this.statusMessage = str;
        this.chunkedSection = str2;
        this.serverTiming = map;
        this.chunkDataList = list;
        this.dataReuseStatus = num2;
    }
}

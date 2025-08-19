package com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto;

import X.C1030840cp5;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommerceHybridRequestParams implements Serializable {
    public static final C1030840cp5 Companion = new Object() { // from class: X.0cp5
    };
    public final String blockName;
    public String entranceType;
    public String ids;
    public String metaParam;
    public Integer pageCount;
    public Integer pageCursor;
    public String recEntranceId;
    public String recFilters;
    public String recPageName;
    public Integer recPageNum;
    public String recRelated;
    public String requestId;
    public final String sceneId;

    public final CommerceHybridRequestParams copy(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, String str6, String str7, String str8, String str9, String str10) {
        return new CommerceHybridRequestParams(str, str2, str3, str4, str5, num, num2, num3, str6, str7, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommerceHybridRequestParams)) {
            return false;
        }
        CommerceHybridRequestParams commerceHybridRequestParams = (CommerceHybridRequestParams) obj;
        return Intrinsics.areEqual(this.sceneId, commerceHybridRequestParams.sceneId) && Intrinsics.areEqual(this.blockName, commerceHybridRequestParams.blockName) && Intrinsics.areEqual(this.recEntranceId, commerceHybridRequestParams.recEntranceId) && Intrinsics.areEqual(this.recRelated, commerceHybridRequestParams.recRelated) && Intrinsics.areEqual(this.recPageName, commerceHybridRequestParams.recPageName) && Intrinsics.areEqual(this.recPageNum, commerceHybridRequestParams.recPageNum) && Intrinsics.areEqual(this.pageCursor, commerceHybridRequestParams.pageCursor) && Intrinsics.areEqual(this.pageCount, commerceHybridRequestParams.pageCount) && Intrinsics.areEqual(this.recFilters, commerceHybridRequestParams.recFilters) && Intrinsics.areEqual(this.requestId, commerceHybridRequestParams.requestId) && Intrinsics.areEqual(this.entranceType, commerceHybridRequestParams.entranceType) && Intrinsics.areEqual(this.ids, commerceHybridRequestParams.ids) && Intrinsics.areEqual(this.metaParam, commerceHybridRequestParams.metaParam);
    }

    public int hashCode() {
        String str = this.sceneId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.blockName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.recEntranceId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.recRelated;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.recPageName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.recPageNum;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pageCursor;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.pageCount;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.recFilters;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.requestId;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.entranceType;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.ids;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.metaParam;
        return iHashCode12 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "CommerceHybridRequestParams(sceneId=" + this.sceneId + ", blockName=" + this.blockName + ", recEntranceId=" + this.recEntranceId + ", recRelated=" + this.recRelated + ", recPageName=" + this.recPageName + ", recPageNum=" + this.recPageNum + ", pageCursor=" + this.pageCursor + ", pageCount=" + this.pageCount + ", recFilters=" + this.recFilters + ", requestId=" + this.requestId + ", entranceType=" + this.entranceType + ", ids=" + this.ids + ", metaParam=" + this.metaParam + ')';
    }

    public final String getBlockName() {
        return this.blockName;
    }

    public final String getEntranceType() {
        return this.entranceType;
    }

    public final String getIds() {
        return this.ids;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final Integer getPageCount() {
        return this.pageCount;
    }

    public final Integer getPageCursor() {
        return this.pageCursor;
    }

    public final String getRecEntranceId() {
        return this.recEntranceId;
    }

    public final String getRecFilters() {
        return this.recFilters;
    }

    public final String getRecPageName() {
        return this.recPageName;
    }

    public final Integer getRecPageNum() {
        return this.recPageNum;
    }

    public final String getRecRelated() {
        return this.recRelated;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public CommerceHybridRequestParams() {
        this(null, null, null, null, null, 0, 0, 0, null, null, null, null, null);
    }

    public final void setEntranceType(String str) {
        this.entranceType = str;
    }

    public final void setIds(String str) {
        this.ids = str;
    }

    public final void setMetaParam(String str) {
        this.metaParam = str;
    }

    public final void setPageCount(Integer num) {
        this.pageCount = num;
    }

    public final void setPageCursor(Integer num) {
        this.pageCursor = num;
    }

    public final void setRecEntranceId(String str) {
        this.recEntranceId = str;
    }

    public final void setRecFilters(String str) {
        this.recFilters = str;
    }

    public final void setRecPageName(String str) {
        this.recPageName = str;
    }

    public final void setRecPageNum(Integer num) {
        this.recPageNum = num;
    }

    public final void setRecRelated(String str) {
        this.recRelated = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public CommerceHybridRequestParams(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, String str6, String str7, String str8, String str9, String str10) {
        this.sceneId = str;
        this.blockName = str2;
        this.recEntranceId = str3;
        this.recRelated = str4;
        this.recPageName = str5;
        this.recPageNum = num;
        this.pageCursor = num2;
        this.pageCount = num3;
        this.recFilters = str6;
        this.requestId = str7;
        this.entranceType = str8;
        this.ids = str9;
        this.metaParam = str10;
    }
}

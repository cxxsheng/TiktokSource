package com.ss.android.ugc.aweme.services.external;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DuetMobEventConfig {
    public String anchorTag;
    public String anchorTitle;
    public String anchorType;
    public String chainType;
    public int duetDuration;
    public Integer duetEntrType;
    public String enterFrom;
    public String enterMethod;
    public String eventName;
    public Map<String, String> extraMapParams;
    public String groupId;
    public String originalAuthorId;
    public String originalGroupId;

    public final DuetMobEventConfig copy(String eventName, String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, String chainType, Map<String, String> map, Integer num) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(chainType, "chainType");
        return new DuetMobEventConfig(eventName, str, str2, i, str3, str4, str5, str6, str7, str8, chainType, map, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DuetMobEventConfig)) {
            return false;
        }
        DuetMobEventConfig duetMobEventConfig = (DuetMobEventConfig) obj;
        return Intrinsics.areEqual(this.eventName, duetMobEventConfig.eventName) && Intrinsics.areEqual(this.originalGroupId, duetMobEventConfig.originalGroupId) && Intrinsics.areEqual(this.groupId, duetMobEventConfig.groupId) && this.duetDuration == duetMobEventConfig.duetDuration && Intrinsics.areEqual(this.enterMethod, duetMobEventConfig.enterMethod) && Intrinsics.areEqual(this.enterFrom, duetMobEventConfig.enterFrom) && Intrinsics.areEqual(this.originalAuthorId, duetMobEventConfig.originalAuthorId) && Intrinsics.areEqual(this.anchorTitle, duetMobEventConfig.anchorTitle) && Intrinsics.areEqual(this.anchorTag, duetMobEventConfig.anchorTag) && Intrinsics.areEqual(this.anchorType, duetMobEventConfig.anchorType) && Intrinsics.areEqual(this.chainType, duetMobEventConfig.chainType) && Intrinsics.areEqual(this.extraMapParams, duetMobEventConfig.extraMapParams) && Intrinsics.areEqual(this.duetEntrType, duetMobEventConfig.duetEntrType);
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        String str = this.originalGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.groupId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.duetDuration) * 31;
        String str3 = this.enterMethod;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.enterFrom;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.originalAuthorId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.anchorTitle;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.anchorTag;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.anchorType;
        int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.chainType.hashCode()) * 31;
        Map<String, String> map = this.extraMapParams;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.duetEntrType;
        return iHashCode10 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "DuetMobEventConfig(eventName=" + this.eventName + ", originalGroupId=" + this.originalGroupId + ", groupId=" + this.groupId + ", duetDuration=" + this.duetDuration + ", enterMethod=" + this.enterMethod + ", enterFrom=" + this.enterFrom + ", originalAuthorId=" + this.originalAuthorId + ", anchorTitle=" + this.anchorTitle + ", anchorTag=" + this.anchorTag + ", anchorType=" + this.anchorType + ", chainType=" + this.chainType + ", extraMapParams=" + this.extraMapParams + ", duetEntrType=" + this.duetEntrType + ')';
    }

    public final String getAnchorTag() {
        return this.anchorTag;
    }

    public final String getAnchorTitle() {
        return this.anchorTitle;
    }

    public final String getAnchorType() {
        return this.anchorType;
    }

    public final String getChainType() {
        return this.chainType;
    }

    public final int getDuetDuration() {
        return this.duetDuration;
    }

    public final Integer getDuetEntrType() {
        return this.duetEntrType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final Map<String, String> getExtraMapParams() {
        return this.extraMapParams;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getOriginalAuthorId() {
        return this.originalAuthorId;
    }

    public final String getOriginalGroupId() {
        return this.originalGroupId;
    }

    public final void setAnchorTag(String str) {
        this.anchorTag = str;
    }

    public final void setAnchorTitle(String str) {
        this.anchorTitle = str;
    }

    public final void setAnchorType(String str) {
        this.anchorType = str;
    }

    public final void setDuetDuration(int i) {
        this.duetDuration = i;
    }

    public final void setDuetEntrType(Integer num) {
        this.duetEntrType = num;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setExtraMapParams(Map<String, String> map) {
        this.extraMapParams = map;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setOriginalAuthorId(String str) {
        this.originalAuthorId = str;
    }

    public final void setOriginalGroupId(String str) {
        this.originalGroupId = str;
    }

    public final void setChainType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chainType = str;
    }

    public final void setEventName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventName = str;
    }

    public DuetMobEventConfig(String eventName, String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, String chainType, Map<String, String> map, Integer num) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(chainType, "chainType");
        this.eventName = eventName;
        this.originalGroupId = str;
        this.groupId = str2;
        this.duetDuration = i;
        this.enterMethod = str3;
        this.enterFrom = str4;
        this.originalAuthorId = str5;
        this.anchorTitle = str6;
        this.anchorTag = str7;
        this.anchorType = str8;
        this.chainType = chainType;
        this.extraMapParams = map;
        this.duetEntrType = num;
    }
}

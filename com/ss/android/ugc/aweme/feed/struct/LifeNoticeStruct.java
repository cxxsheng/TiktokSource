package com.ss.android.ugc.aweme.feed.struct;

import X.C1005850cAm;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LifeNoticeStruct {
    public static final C1005850cAm Companion = new Object() { // from class: X.0cAm
    };

    @SerializedName("action")
    public String actionType;

    @SerializedName("biz_id")
    public int bizId;

    @SerializedName("bubble_cache_trigger")
    public String bubbleCacheTrigger;

    @SerializedName("bubble_data")
    public List<LifeNoticeStruct> bubbleData;

    @SerializedName("cache_source")
    public Integer cacheSource;

    @SerializedName("remove_collect_card_id")
    public String deleteCollectCardAid;

    @SerializedName("leave_card_id")
    public String leaveCardAid;

    @SerializedName("link_type")
    public String linkType;

    @SerializedName("log_id")
    public String logId;

    @SerializedName("nearby_data")
    public List<LifeNoticeStruct> nearbyData;
    public String nearbyGeneralBubbleSource;

    @SerializedName("notice_type")
    public int noticeType;

    @SerializedName("data")
    public String rawData;

    @SerializedName("template_type")
    public Integer templateType;

    @SerializedName("time_stamp")
    public long timeStamp;

    public final LifeNoticeStruct copy(int i, String str, String str2, long j, int i2, String str3, Integer num, String str4, List<LifeNoticeStruct> list, String str5, String str6, List<LifeNoticeStruct> list2) {
        return new LifeNoticeStruct(i, str, str2, j, i2, str3, num, str4, list, str5, str6, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeNoticeStruct)) {
            return false;
        }
        LifeNoticeStruct lifeNoticeStruct = (LifeNoticeStruct) obj;
        return this.noticeType == lifeNoticeStruct.noticeType && Intrinsics.areEqual(this.rawData, lifeNoticeStruct.rawData) && Intrinsics.areEqual(this.logId, lifeNoticeStruct.logId) && this.timeStamp == lifeNoticeStruct.timeStamp && this.bizId == lifeNoticeStruct.bizId && Intrinsics.areEqual(this.actionType, lifeNoticeStruct.actionType) && Intrinsics.areEqual(this.templateType, lifeNoticeStruct.templateType) && Intrinsics.areEqual(this.deleteCollectCardAid, lifeNoticeStruct.deleteCollectCardAid) && Intrinsics.areEqual(this.bubbleData, lifeNoticeStruct.bubbleData) && Intrinsics.areEqual(this.linkType, lifeNoticeStruct.linkType) && Intrinsics.areEqual(this.leaveCardAid, lifeNoticeStruct.leaveCardAid) && Intrinsics.areEqual(this.nearbyData, lifeNoticeStruct.nearbyData);
    }

    public int hashCode() {
        int i = this.noticeType * 31;
        String str = this.rawData;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.logId;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.timeStamp;
        int i2 = (((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.bizId) * 31;
        String str3 = this.actionType;
        int iHashCode3 = (i2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.templateType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.deleteCollectCardAid;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<LifeNoticeStruct> list = this.bubbleData;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.linkType;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.leaveCardAid;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<LifeNoticeStruct> list2 = this.nearbyData;
        return iHashCode8 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "LifeNoticeStruct(noticeType=" + this.noticeType + ", rawData=" + this.rawData + ", logId=" + this.logId + ", timeStamp=" + this.timeStamp + ", bizId=" + this.bizId + ", actionType=" + this.actionType + ", templateType=" + this.templateType + ", deleteCollectCardAid=" + this.deleteCollectCardAid + ", bubbleData=" + this.bubbleData + ", linkType=" + this.linkType + ", leaveCardAid=" + this.leaveCardAid + ", nearbyData=" + this.nearbyData + ')';
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final int getBizId() {
        return this.bizId;
    }

    public final String getBubbleCacheTrigger() {
        return this.bubbleCacheTrigger;
    }

    public final List<LifeNoticeStruct> getBubbleData() {
        return this.bubbleData;
    }

    public final Integer getCacheSource() {
        return this.cacheSource;
    }

    public final String getDeleteCollectCardAid() {
        return this.deleteCollectCardAid;
    }

    public final String getLeaveCardAid() {
        return this.leaveCardAid;
    }

    public final String getLinkType() {
        return this.linkType;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final List<LifeNoticeStruct> getNearbyData() {
        return this.nearbyData;
    }

    public final String getNearbyGeneralBubbleSource() {
        return this.nearbyGeneralBubbleSource;
    }

    public final int getNoticeType() {
        return this.noticeType;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final Integer getTemplateType() {
        return this.templateType;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public LifeNoticeStruct() {
        this(-1, null, null, 0L, -1, null, null, null, null, null, null, null);
    }

    public final void setActionType(String str) {
        this.actionType = str;
    }

    public final void setBizId(int i) {
        this.bizId = i;
    }

    public final void setBubbleCacheTrigger(String str) {
        this.bubbleCacheTrigger = str;
    }

    public final void setBubbleData(List<LifeNoticeStruct> list) {
        this.bubbleData = list;
    }

    public final void setCacheSource(Integer num) {
        this.cacheSource = num;
    }

    public final void setDeleteCollectCardAid(String str) {
        this.deleteCollectCardAid = str;
    }

    public final void setLeaveCardAid(String str) {
        this.leaveCardAid = str;
    }

    public final void setLinkType(String str) {
        this.linkType = str;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setNearbyData(List<LifeNoticeStruct> list) {
        this.nearbyData = list;
    }

    public final void setNearbyGeneralBubbleSource(String str) {
        this.nearbyGeneralBubbleSource = str;
    }

    public final void setNoticeType(int i) {
        this.noticeType = i;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }

    public final void setTemplateType(Integer num) {
        this.templateType = num;
    }

    public final void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public LifeNoticeStruct(int i, String str, String str2, long j, int i2, String str3, Integer num, String str4, List<LifeNoticeStruct> list, String str5, String str6, List<LifeNoticeStruct> list2) {
        this.noticeType = i;
        this.rawData = str;
        this.logId = str2;
        this.timeStamp = j;
        this.bizId = i2;
        this.actionType = str3;
        this.templateType = num;
        this.deleteCollectCardAid = str4;
        this.bubbleData = list;
        this.linkType = str5;
        this.leaveCardAid = str6;
        this.nearbyData = list2;
        this.cacheSource = 0;
    }
}

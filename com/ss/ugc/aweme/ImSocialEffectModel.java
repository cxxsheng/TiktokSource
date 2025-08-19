package com.ss.ugc.aweme;

import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ImSocialEffectModel implements Serializable {
    public String conversationId;
    public Long conversationShortId;
    public Integer conversationType;
    public String curSecUid;
    public String curUid;
    public String customPanelName;
    public String effectId;
    public Map<String, EffectRelationData> effectRelationMap;
    public String groupCategory;
    public int groupMemberCount;
    public boolean isGroupChat;
    public int maxRecordDuration;
    public int randomGroupMemberCount;
    public String senderSecUid;
    public String senderUid;
    public String slideCategory;
    public String slideCategoryName;

    public final ImSocialEffectModel copy(String str, Long l, Integer num, String str2, String str3, String str4, String str5, int i, String str6, int i2, int i3, Map<String, EffectRelationData> map, String str7, String str8, String str9, boolean z, String str10) {
        return new ImSocialEffectModel(str, l, num, str2, str3, str4, str5, i, str6, i2, i3, map, str7, str8, str9, z, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImSocialEffectModel)) {
            return false;
        }
        ImSocialEffectModel imSocialEffectModel = (ImSocialEffectModel) obj;
        return Intrinsics.areEqual(this.conversationId, imSocialEffectModel.conversationId) && Intrinsics.areEqual(this.conversationShortId, imSocialEffectModel.conversationShortId) && Intrinsics.areEqual(this.conversationType, imSocialEffectModel.conversationType) && Intrinsics.areEqual(this.curSecUid, imSocialEffectModel.curSecUid) && Intrinsics.areEqual(this.curUid, imSocialEffectModel.curUid) && Intrinsics.areEqual(this.senderSecUid, imSocialEffectModel.senderSecUid) && Intrinsics.areEqual(this.senderUid, imSocialEffectModel.senderUid) && this.groupMemberCount == imSocialEffectModel.groupMemberCount && Intrinsics.areEqual(this.groupCategory, imSocialEffectModel.groupCategory) && this.randomGroupMemberCount == imSocialEffectModel.randomGroupMemberCount && this.maxRecordDuration == imSocialEffectModel.maxRecordDuration && Intrinsics.areEqual(this.effectRelationMap, imSocialEffectModel.effectRelationMap) && Intrinsics.areEqual(this.customPanelName, imSocialEffectModel.customPanelName) && Intrinsics.areEqual(this.slideCategory, imSocialEffectModel.slideCategory) && Intrinsics.areEqual(this.slideCategoryName, imSocialEffectModel.slideCategoryName) && this.isGroupChat == imSocialEffectModel.isGroupChat && Intrinsics.areEqual(this.effectId, imSocialEffectModel.effectId);
    }

    public int hashCode() {
        String str = this.conversationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.conversationShortId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.conversationType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.curSecUid;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.curUid;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.senderSecUid;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.senderUid;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.groupMemberCount) * 31;
        String str6 = this.groupCategory;
        int iHashCode8 = (((((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.randomGroupMemberCount) * 31) + this.maxRecordDuration) * 31;
        Map<String, EffectRelationData> map = this.effectRelationMap;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        String str7 = this.customPanelName;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.slideCategory;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.slideCategoryName;
        int iHashCode12 = (((iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31) + (this.isGroupChat ? 1231 : 1237)) * 31;
        String str10 = this.effectId;
        return iHashCode12 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "ImSocialEffectModel(conversationId=" + this.conversationId + ", conversationShortId=" + this.conversationShortId + ", conversationType=" + this.conversationType + ", curSecUid=" + this.curSecUid + ", curUid=" + this.curUid + ", senderSecUid=" + this.senderSecUid + ", senderUid=" + this.senderUid + ", groupMemberCount=" + this.groupMemberCount + ", groupCategory=" + this.groupCategory + ", randomGroupMemberCount=" + this.randomGroupMemberCount + ", maxRecordDuration=" + this.maxRecordDuration + ", effectRelationMap=" + this.effectRelationMap + ", customPanelName=" + this.customPanelName + ", slideCategory=" + this.slideCategory + ", slideCategoryName=" + this.slideCategoryName + ", isGroupChat=" + this.isGroupChat + ", effectId=" + this.effectId + ')';
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Long getConversationShortId() {
        return this.conversationShortId;
    }

    public final Integer getConversationType() {
        return this.conversationType;
    }

    public final String getCurSecUid() {
        return this.curSecUid;
    }

    public final String getCurUid() {
        return this.curUid;
    }

    public final String getCustomPanelName() {
        return this.customPanelName;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final Map<String, EffectRelationData> getEffectRelationMap() {
        return this.effectRelationMap;
    }

    public final String getGroupCategory() {
        return this.groupCategory;
    }

    public final int getGroupMemberCount() {
        return this.groupMemberCount;
    }

    public final int getMaxRecordDuration() {
        return this.maxRecordDuration;
    }

    public final int getRandomGroupMemberCount() {
        return this.randomGroupMemberCount;
    }

    public final String getSenderSecUid() {
        return this.senderSecUid;
    }

    public final String getSenderUid() {
        return this.senderUid;
    }

    public final String getSlideCategory() {
        return this.slideCategory;
    }

    public final String getSlideCategoryName() {
        return this.slideCategoryName;
    }

    public final boolean isGroupChat() {
        return this.isGroupChat;
    }

    public final boolean isSocialEffectDuetType() {
        if (getCurDuetData() != null) {
            return true;
        }
        return false;
    }

    public ImSocialEffectModel() {
        this(null, null, null, null, null, null, null, 0, null, 0, 60, null, null, null, null, false, null);
    }

    public final DuetData getCurDuetData() {
        Map<String, EffectRelationData> map = this.effectRelationMap;
        if (map != null) {
            String str = this.effectId;
            if (str == null) {
                str = "";
            }
            EffectRelationData effectRelationData = map.get(str);
            if (effectRelationData != null) {
                return effectRelationData.getDuetData();
            }
            return null;
        }
        return null;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationShortId(Long l) {
        this.conversationShortId = l;
    }

    public final void setConversationType(Integer num) {
        this.conversationType = num;
    }

    public final void setCurSecUid(String str) {
        this.curSecUid = str;
    }

    public final void setCurUid(String str) {
        this.curUid = str;
    }

    public final void setCustomPanelName(String str) {
        this.customPanelName = str;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEffectRelationMap(Map<String, EffectRelationData> map) {
        this.effectRelationMap = map;
    }

    public final void setGroupCategory(String str) {
        this.groupCategory = str;
    }

    public final void setGroupChat(boolean z) {
        this.isGroupChat = z;
    }

    public final void setGroupMemberCount(int i) {
        this.groupMemberCount = i;
    }

    public final void setMaxRecordDuration(int i) {
        this.maxRecordDuration = i;
    }

    public final void setRandomGroupMemberCount(int i) {
        this.randomGroupMemberCount = i;
    }

    public final void setSenderSecUid(String str) {
        this.senderSecUid = str;
    }

    public final void setSenderUid(String str) {
        this.senderUid = str;
    }

    public final void setSlideCategory(String str) {
        this.slideCategory = str;
    }

    public final void setSlideCategoryName(String str) {
        this.slideCategoryName = str;
    }

    public final DuetData getDuetData(String str) {
        Map<String, EffectRelationData> map = this.effectRelationMap;
        if (map != null) {
            if (str == null) {
                str = "";
            }
            EffectRelationData effectRelationData = map.get(str);
            if (effectRelationData != null) {
                return effectRelationData.getDuetData();
            }
            return null;
        }
        return null;
    }

    public final EffectRelationData getEffectRelationData(String str) {
        Map<String, EffectRelationData> map = this.effectRelationMap;
        if (map != null) {
            if (str == null) {
                str = "";
            }
            return map.get(str);
        }
        return null;
    }

    public ImSocialEffectModel(String str, Long l, Integer num, String str2, String str3, String str4, String str5, int i, String str6, int i2, int i3, Map<String, EffectRelationData> map, String str7, String str8, String str9, boolean z, String str10) {
        this.conversationId = str;
        this.conversationShortId = l;
        this.conversationType = num;
        this.curSecUid = str2;
        this.curUid = str3;
        this.senderSecUid = str4;
        this.senderUid = str5;
        this.groupMemberCount = i;
        this.groupCategory = str6;
        this.randomGroupMemberCount = i2;
        this.maxRecordDuration = i3;
        this.effectRelationMap = map;
        this.customPanelName = str7;
        this.slideCategory = str8;
        this.slideCategoryName = str9;
        this.isGroupChat = z;
        this.effectId = str10;
    }
}

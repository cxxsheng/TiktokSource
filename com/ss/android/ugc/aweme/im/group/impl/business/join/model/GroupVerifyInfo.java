package com.ss.android.ugc.aweme.im.group.impl.business.join.model;

import X.C1837210xng;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.EntryInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes31.dex */
public final class GroupVerifyInfo implements Serializable {
    public static final C1837210xng Companion = new Object() { // from class: X.0xng
    };

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("conversation_short_id")
    public String conversationShortId;

    @SerializedName("entry_limit")
    public List<EntryInfo> entryLimit;

    @SerializedName("group_avatar")
    public String groupAvatar;

    @SerializedName("group_category")
    public final String groupCategory;

    @SerializedName("group_create_type")
    public String groupCreateType = "0";

    @SerializedName("group_desc")
    public String groupDesc;

    @SerializedName("group_entry_limit")
    public final String groupEntryLimit;

    @SerializedName("group_member_count")
    public Integer groupMemberCount;

    @SerializedName("group_name")
    public String groupName;

    @SerializedName("group_owner_info")
    public GroupOwnerInfo groupOwner;

    @SerializedName("group_audit_question")
    public String groupQuestion;

    @SerializedName("group_tags")
    public List<String> groupTags;

    @SerializedName("group_type")
    public String groupType;

    @SerializedName("group_type_new")
    public final String groupTypeNew;

    @SerializedName("inviter_id")
    public String inviterUserId;

    @SerializedName("join_ext")
    public final HashMap<String, String> joinExt;

    @SerializedName("join_text")
    public final String joinText;

    @SerializedName("need_crop_icon")
    public boolean needCropIcon;

    @SerializedName("popup_view_data")
    public final PopupViewData popupViewData;

    @SerializedName("related_user_list")
    public final List<Object> relatedUserList;

    @SerializedName("group_second_avatar")
    public String secondGroupAvatar;

    @SerializedName("share_channel")
    public Integer shareChannel;

    @SerializedName("share_scene")
    public Integer shareScene;

    @SerializedName("share_type")
    public Integer shareType;

    @SerializedName("ticket")
    public String ticket;

    @SerializedName("to_follow_user_list")
    public List<? extends IMUser> toFollowUserList;

    /* loaded from: classes45.dex */
    public static final class PopupViewData implements Serializable {

        @SerializedName("notice_list")
        public final List<Object> noticeList;

        @SerializedName("type")
        public final int type;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class PopupViewType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ PopupViewType[] $VALUES;
            public static final PopupViewType DEFAULT;
            public static final PopupViewType SOCIAL_GROUP;
            public final int value;

            public static EnumEntries<PopupViewType> getEntries() {
                return $ENTRIES;
            }

            public final int getValue() {
                return this.value;
            }

            public static PopupViewType[] values() {
                return (PopupViewType[]) $VALUES.clone();
            }

            static {
                PopupViewType popupViewType = new PopupViewType("DEFAULT", 0, 0);
                DEFAULT = popupViewType;
                PopupViewType popupViewType2 = new PopupViewType("SOCIAL_GROUP", 1, 1);
                SOCIAL_GROUP = popupViewType2;
                PopupViewType[] popupViewTypeArr = {popupViewType, popupViewType2};
                $VALUES = popupViewTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(popupViewTypeArr);
            }

            public static PopupViewType valueOf(String str) {
                return (PopupViewType) Enum.valueOf(PopupViewType.class, str);
            }

            public PopupViewType(String str, int i, int i2) {
                this.value = i2;
            }
        }

        public final List<Object> getNoticeList() {
            return this.noticeList;
        }

        public final int getType() {
            return this.type;
        }
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getConversationShortId() {
        return this.conversationShortId;
    }

    public final List<EntryInfo> getEntryLimit() {
        return this.entryLimit;
    }

    public final String getGroupAvatar() {
        return this.groupAvatar;
    }

    public final String getGroupCategory() {
        return this.groupCategory;
    }

    public final String getGroupCreateType() {
        return this.groupCreateType;
    }

    public final String getGroupDesc() {
        return this.groupDesc;
    }

    public final String getGroupEntryLimit() {
        return this.groupEntryLimit;
    }

    public final Integer getGroupMemberCount() {
        return this.groupMemberCount;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final GroupOwnerInfo getGroupOwner() {
        return this.groupOwner;
    }

    public final String getGroupQuestion() {
        return this.groupQuestion;
    }

    public final List<String> getGroupTags() {
        return this.groupTags;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final String getGroupTypeNew() {
        return this.groupTypeNew;
    }

    public final String getInviterUserId() {
        return this.inviterUserId;
    }

    public final HashMap<String, String> getJoinExt() {
        return this.joinExt;
    }

    public final String getJoinText() {
        return this.joinText;
    }

    public final boolean getNeedCropIcon() {
        return this.needCropIcon;
    }

    public final PopupViewData getPopupViewData() {
        return this.popupViewData;
    }

    public final List<Object> getRelatedUserList() {
        return this.relatedUserList;
    }

    public final String getSecondGroupAvatar() {
        return this.secondGroupAvatar;
    }

    public final Integer getShareChannel() {
        return this.shareChannel;
    }

    public final Integer getShareScene() {
        return this.shareScene;
    }

    public final Integer getShareType() {
        return this.shareType;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public final List<IMUser> getToFollowUserList() {
        return this.toFollowUserList;
    }

    public final String getLogTagsString() {
        List<String> list = this.groupTags;
        String strRelease = "";
        if (list != null) {
            boolean z = true;
            for (String str : list) {
                if (z) {
                    strRelease = str;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(',');
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                }
                z = false;
            }
        }
        return strRelease;
    }

    public String toString() {
        return "GroupVerifyInfo(groupName=" + this.groupName + ", groupAvatar=" + this.groupAvatar + ", groupMemberCount=" + this.groupMemberCount + ", conversationId=" + this.conversationId + ", conversationShortId=" + this.conversationShortId + ", inviterUserId=" + this.inviterUserId + ", shareType=" + this.shareType + ", shareScene=" + this.shareScene + ", ticket=" + this.ticket + ", toFollowUserList=" + this.toFollowUserList + ", secondGroupAvatar=" + this.secondGroupAvatar + ", shareChannel=" + this.shareChannel + ", groupOwner=" + this.groupOwner + ", groupDesc=" + this.groupDesc + ", groupTags=" + this.groupTags + ", entryLimit=" + this.entryLimit + ", groupType=" + this.groupType + ')';
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationShortId(String str) {
        this.conversationShortId = str;
    }

    public final void setEntryLimit(List<EntryInfo> list) {
        this.entryLimit = list;
    }

    public final void setGroupAvatar(String str) {
        this.groupAvatar = str;
    }

    public final void setGroupCreateType(String str) {
        this.groupCreateType = str;
    }

    public final void setGroupDesc(String str) {
        this.groupDesc = str;
    }

    public final void setGroupMemberCount(Integer num) {
        this.groupMemberCount = num;
    }

    public final void setGroupName(String str) {
        this.groupName = str;
    }

    public final void setGroupOwner(GroupOwnerInfo groupOwnerInfo) {
        this.groupOwner = groupOwnerInfo;
    }

    public final void setGroupQuestion(String str) {
        this.groupQuestion = str;
    }

    public final void setGroupTags(List<String> list) {
        this.groupTags = list;
    }

    public final void setGroupType(String str) {
        this.groupType = str;
    }

    public final void setInviterUserId(String str) {
        this.inviterUserId = str;
    }

    public final void setNeedCropIcon(boolean z) {
        this.needCropIcon = z;
    }

    public final void setSecondGroupAvatar(String str) {
        this.secondGroupAvatar = str;
    }

    public final void setShareChannel(Integer num) {
        this.shareChannel = num;
    }

    public final void setShareScene(Integer num) {
        this.shareScene = num;
    }

    public final void setShareType(Integer num) {
        this.shareType = num;
    }

    public final void setTicket(String str) {
        this.ticket = str;
    }

    public final void setToFollowUserList(List<? extends IMUser> list) {
        this.toFollowUserList = list;
    }
}

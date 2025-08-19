package com.ss.android.ugc.aweme.im.service.model;

import android.text.SpannableStringBuilder;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes31.dex */
public class IMConversation extends IMContact {
    public ConversationCoreInfo coreInfo;
    public String groupLimitDetail;
    public String groupTypeMob;
    public boolean isFansGroup;
    public boolean isGroupStatusValid = true;
    public boolean isIncentiveChat;
    public boolean isMember;
    public boolean isNormalGroup;
    public long lastMsgTime;
    public UrlModel mConversationAvatar;
    public String mConversationDesc;
    public String mConversationId;
    public int mConversationMemberCount;
    public String mConversationName;
    public long mConversationShortId;
    public int mConversationType;
    public int mGroupType;
    public String mInitialName;
    public long mOwnerId;
    public String mPinYinName;
    public long mSelectTime;
    public transient SpannableStringBuilder mSpannableStringBuilder;
    public String newGroupType;
    public boolean openItemAutoSync;
    public int searchType;
    public int status;

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getNickName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getSecUid() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getUserName() {
        return null;
    }

    public UrlModel getConversationAvatar() {
        return this.mConversationAvatar;
    }

    public String getConversationDesc() {
        return this.mConversationDesc;
    }

    public String getConversationId() {
        return this.mConversationId;
    }

    public int getConversationMemberCount() {
        return this.mConversationMemberCount;
    }

    public String getConversationName() {
        return this.mConversationName;
    }

    public long getConversationShortId() {
        return this.mConversationShortId;
    }

    public int getConversationType() {
        return this.mConversationType;
    }

    public ConversationCoreInfo getCoreInfo() {
        return this.coreInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public UrlModel getDisplayAvatar() {
        return this.mConversationAvatar;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getDisplayName() {
        return this.mConversationName;
    }

    public String getGroupLimitDetail() {
        return this.groupLimitDetail;
    }

    public int getGroupType() {
        return this.mGroupType;
    }

    public String getGroupTypeMob() {
        return this.groupTypeMob;
    }

    public String getInitialName() {
        return this.mInitialName;
    }

    public long getLastHintMsgTime() {
        return this.lastMsgTime;
    }

    public String getNewGroupType() {
        return this.newGroupType;
    }

    public boolean getOpenItemAutoSync() {
        return this.openItemAutoSync;
    }

    public long getOwner() {
        return this.mOwnerId;
    }

    public String getPinYinName() {
        return this.mPinYinName;
    }

    public int getSearchType() {
        return this.searchType;
    }

    public SpannableStringBuilder getSpannableStringBuilder() {
        return this.mSpannableStringBuilder;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isFansGroup() {
        return this.isFansGroup;
    }

    public boolean isGroupStatusValid() {
        return this.isGroupStatusValid;
    }

    public boolean isIncentiveChat() {
        return this.isIncentiveChat;
    }

    public boolean isMember() {
        return this.isMember;
    }

    public boolean isNormalGroup() {
        return this.isNormalGroup;
    }

    public Long getSelectTime() {
        return Long.valueOf(this.mSelectTime);
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getSingleId() {
        return getConversationId();
    }

    public boolean isDissolved() {
        if (IMEnum.ConversationStatus.Dissolve.get(this.status) == 1) {
            return true;
        }
        return false;
    }

    public boolean isGroupChat() {
        if (IMEnum.ConversationType.GROUP_CHAT == this.mConversationType) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (getConversationId() != null) {
            return getConversationId().hashCode();
        }
        return 0;
    }

    public boolean isSocialGroup() {
        CreateGroupParams.Companion.getClass();
        return CreateGroupParams.socialGroupTypes.contains(Integer.valueOf(this.mGroupType));
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String toUidString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMConversation{mConversationType=");
        sb.append(this.mConversationType);
        sb.append(", mConversationId='");
        sb.append(this.mConversationId);
        sb.append('\'');
        sb.append(", mConversationName='");
        sb.append(this.mConversationName);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMConversation{mConversationType=");
        sb.append(this.mConversationType);
        sb.append(", mConversationId='");
        sb.append(this.mConversationId);
        sb.append('\'');
        sb.append(", mConversationShortId ='");
        sb.append(this.mConversationShortId);
        sb.append('\'');
        sb.append(", mConversationName='");
        sb.append(this.mConversationName);
        sb.append('\'');
        sb.append(", mConversationMemberCount=");
        sb.append(this.mConversationMemberCount);
        sb.append(", mConversationAvatar=");
        sb.append(this.mConversationAvatar);
        sb.append(", relationListItemType=");
        sb.append(this.relationListItemType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setConversationAvatar(UrlModel urlModel) {
        this.mConversationAvatar = urlModel;
    }

    public void setConversationDesc(String str) {
        this.mConversationDesc = str;
    }

    public void setConversationId(String str) {
        this.mConversationId = str;
    }

    public void setConversationMemberCount(int i) {
        this.mConversationMemberCount = i;
    }

    public void setConversationName(String str) {
        this.mConversationName = str;
    }

    public void setConversationShortId(long j) {
        this.mConversationShortId = j;
    }

    public void setConversationType(int i) {
        this.mConversationType = i;
    }

    public void setCoreInfo(ConversationCoreInfo conversationCoreInfo) {
        this.coreInfo = conversationCoreInfo;
    }

    public void setFansGroup(boolean z) {
        this.isFansGroup = z;
    }

    public void setGroupLimitDetail(String str) {
        this.groupLimitDetail = str;
    }

    public void setGroupStatusValid(boolean z) {
        this.isGroupStatusValid = z;
    }

    public void setGroupType(int i) {
        this.mGroupType = i;
    }

    public void setGroupTypeMob(String str) {
        this.groupTypeMob = str;
    }

    public void setIncentiveChat(boolean z) {
        this.isIncentiveChat = z;
    }

    public void setInitialName(String str) {
        this.mInitialName = str;
    }

    public void setLastHintMsgTime(long j) {
        this.lastMsgTime = j;
    }

    public void setMember(boolean z) {
        this.isMember = z;
    }

    public void setNewGroupType(String str) {
        this.newGroupType = str;
    }

    public void setNormalGroup(boolean z) {
        this.isNormalGroup = z;
    }

    public void setOpenItemAutoSync(boolean z) {
        this.openItemAutoSync = z;
    }

    public void setOwner(long j) {
        this.mOwnerId = j;
    }

    public void setPinYinName(String str) {
        this.mPinYinName = str;
    }

    public void setSearchType(int i) {
        this.searchType = i;
    }

    public void setSpannableStringBuilder(SpannableStringBuilder spannableStringBuilder) {
        this.mSpannableStringBuilder = spannableStringBuilder;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setSelectTime(Long l) {
        this.mSelectTime = l.longValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMConversation)) {
            return false;
        }
        IMConversation iMConversation = (IMConversation) obj;
        if (getConversationId() != null) {
            return getConversationId().equals(iMConversation.getConversationId());
        }
        if (iMConversation.getConversationId() == null) {
            return true;
        }
        return false;
    }
}

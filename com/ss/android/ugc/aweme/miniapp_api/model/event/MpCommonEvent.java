package com.ss.android.ugc.aweme.miniapp_api.model.event;

import java.io.Serializable;

/* loaded from: classes30.dex */
public class MpCommonEvent implements Serializable {
    public int code;
    public Serializable conversationIds;
    public Serializable extra;
    public String message;
    public Serializable selectedContact;
    public boolean success;
    public String type;

    public interface Type {
    }

    public static class VideoPublishExtra implements Serializable {
        public String anchorAppId;
        public String contentStyle;
        public String creationId;
        public String groupId;
        public boolean hasAnchorAttach;
        public boolean isFromShortCutPublish;
        public boolean isPrivateShare;
        public String shareBgmId;
        public int shareBgmResultStatusCode;
        public String usedStickerId;

        public String getAnchorAppId() {
            return this.anchorAppId;
        }

        public String getContentStyle() {
            return this.contentStyle;
        }

        public String getCreationId() {
            return this.creationId;
        }

        public String getGroupId() {
            return this.groupId;
        }

        public boolean getIsPrivateShare() {
            return this.isPrivateShare;
        }

        public String getShareBgmId() {
            return this.shareBgmId;
        }

        public int getShareBgmResultStatusCode() {
            return this.shareBgmResultStatusCode;
        }

        public String getUsedStickerId() {
            return this.usedStickerId;
        }

        public boolean isFromShortCutPublish() {
            return this.isFromShortCutPublish;
        }

        public boolean isHasAnchorAttach() {
            return this.hasAnchorAttach;
        }

        public void setAnchorAppId(String str) {
            this.anchorAppId = str;
        }

        public void setContentStyle(String str) {
            this.contentStyle = str;
        }

        public void setCreationId(String str) {
            this.creationId = str;
        }

        public void setFromShortCutPublish(boolean z) {
            this.isFromShortCutPublish = z;
        }

        public void setGroupId(String str) {
            this.groupId = str;
        }

        public void setHasAnchorAttach(boolean z) {
            this.hasAnchorAttach = z;
        }

        public void setIsPrivateShare(boolean z) {
            this.isPrivateShare = z;
        }

        public void setShareBgmId(String str) {
            this.shareBgmId = str;
        }

        public void setShareBgmResultStatusCode(int i) {
            this.shareBgmResultStatusCode = i;
        }

        public void setUsedStickerId(String str) {
            this.usedStickerId = str;
        }
    }

    public int getCode() {
        return this.code;
    }

    public Serializable getConversationIds() {
        return this.conversationIds;
    }

    public Serializable getExtra() {
        return this.extra;
    }

    public String getMessage() {
        return this.message;
    }

    public Serializable getSelectedContact() {
        return this.selectedContact;
    }

    public String getType() {
        return this.type;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public static final class Builder {
        public int code;
        public Serializable conversationIds;
        public Serializable extra;
        public String message;
        public Serializable selectedContact;
        public boolean success;
        public String type;

        public MpCommonEvent build() {
            MpCommonEvent mpCommonEvent = new MpCommonEvent();
            mpCommonEvent.type = this.type;
            mpCommonEvent.message = this.message;
            mpCommonEvent.code = this.code;
            mpCommonEvent.success = this.success;
            mpCommonEvent.extra = this.extra;
            mpCommonEvent.selectedContact = this.selectedContact;
            mpCommonEvent.conversationIds = this.conversationIds;
            return mpCommonEvent;
        }

        public Builder code(int i) {
            this.code = i;
            return this;
        }

        public Builder conversationIds(Serializable serializable) {
            this.conversationIds = serializable;
            return this;
        }

        public Builder extra(Serializable serializable) {
            this.extra = serializable;
            return this;
        }

        public Builder message(String str) {
            this.message = str;
            return this;
        }

        public Builder selectedContact(Serializable serializable) {
            this.selectedContact = serializable;
            return this;
        }

        public Builder success(boolean z) {
            this.success = z;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setConversationIds(Serializable serializable) {
        this.conversationIds = serializable;
    }

    public void setExtra(Serializable serializable) {
        this.extra = serializable;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setSelectedContact(Serializable serializable) {
        this.selectedContact = serializable;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public void setType(String str) {
        this.type = str;
    }
}

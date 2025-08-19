package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import X.InterfaceC2246151Cp0;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;

/* loaded from: classes44.dex */
public abstract class ImNotificationContent extends BannerInfo implements InterfaceC2246151Cp0 {
    public final String aId;
    public final UrlModel avatar;
    public final String avatarUrl;
    public final Integer commentLevel;
    public final String conversationId;
    public CharSequence description;
    public CharSequence firstDescription;
    public final String mCommentId;
    public final Integer messageType;
    public final Integer noticeStaticDrawable;
    public final String parentCommentId;
    public final String secUid;
    public String secondTitle;
    public String title;
    public int type;
    public final String uid;

    @Override // X.InterfaceC2246151Cp0
    public boolean canReply() {
        return false;
    }

    @Override // X.InterfaceC2246151Cp0
    public void enterCurrentConversation(int i) {
    }

    @Override // X.InterfaceC2246151Cp0
    public boolean isCommentPush() {
        return false;
    }

    @Override // X.InterfaceC2246151Cp0
    public boolean isCommentWithMentionPush() {
        return false;
    }

    @Override // X.InterfaceC2246151Cp0
    public boolean isImMsgPush() {
        return false;
    }

    @Override // X.InterfaceC2246151Cp0
    public boolean isMentionPush() {
        return false;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getAId() {
        return this.aId;
    }

    @Override // X.InterfaceC2246151Cp0
    public UrlModel getAvatar() {
        return this.avatar;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    @Override // X.InterfaceC2246151Cp0
    public Integer getCommentLevel() {
        return this.commentLevel;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getConversationId() {
        return this.conversationId;
    }

    @Override // X.InterfaceC2246151Cp0
    public CharSequence getDescription() {
        return this.description;
    }

    @Override // X.InterfaceC2246151Cp0
    public CharSequence getFirstDescription() {
        return this.firstDescription;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getMCommentId() {
        return this.mCommentId;
    }

    @Override // X.InterfaceC2246151Cp0
    public Integer getMessageType() {
        return this.messageType;
    }

    @Override // X.InterfaceC2246151Cp0
    public Integer getNoticeStaticDrawable() {
        return this.noticeStaticDrawable;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getParentCommentId() {
        return this.parentCommentId;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getSecUid() {
        return this.secUid;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getSecondTitle() {
        return this.secondTitle;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getTitle() {
        return this.title;
    }

    @Override // X.InterfaceC2246151Cp0
    public int getType() {
        return this.type;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getUid() {
        return this.uid;
    }

    public ImNotificationContent() {
        this(null, null, null, 0, "", null, null, null, null, null, null, null, 0, null, null, null);
    }

    public void setDescription(CharSequence charSequence) {
        this.description = charSequence;
    }

    public void setFirstDescription(CharSequence charSequence) {
        this.firstDescription = charSequence;
    }

    public void setSecondTitle(String str) {
        this.secondTitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public ImNotificationContent(String str, String str2, String str3, Integer num, String str4, UrlModel urlModel, String str5, Integer num2, String str6, String str7, CharSequence charSequence, CharSequence charSequence2, int i, Integer num3, String str8, String str9) {
        this.aId = str;
        this.uid = str2;
        this.secUid = str3;
        this.commentLevel = num;
        this.parentCommentId = str4;
        this.avatar = urlModel;
        this.avatarUrl = str5;
        this.noticeStaticDrawable = num2;
        this.title = str6;
        this.secondTitle = str7;
        this.description = charSequence;
        this.firstDescription = charSequence2;
        this.type = i;
        this.messageType = num3;
        this.mCommentId = str8;
        this.conversationId = str9;
    }
}

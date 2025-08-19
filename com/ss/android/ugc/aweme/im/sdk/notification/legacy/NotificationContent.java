package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import X.C0FEA;
import X.C0FF8;
import X.C205139158s;
import X.C2246011Com;
import X.C559630LqQ;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NotificationContent extends ImNotificationContent {
    public final String aId;
    public final Long anchorId;
    public final Integer anchorType;
    public final UrlModel avatar;
    public final String avatarUrl;
    public final BaseContent baseContent;
    public final String commentId;
    public final Integer commentLevel;
    public final Integer commentPermission;
    public final String conversationId;
    public final Integer conversationType;
    public CharSequence description;
    public final String episodeStage;
    public CharSequence firstDescription;
    public final String fromSecUid;
    public final String fromUserId;
    public boolean hasEnterConversation;
    public Message imMessage;
    public final boolean isAssemble;
    public final Boolean isCanComment;
    public final boolean isLivePush;
    public final Boolean isSameUserAssemble;
    public final Boolean isSameUserPush;
    public String likeReplyStr;
    public final Integer messageType;
    public final Map<String, String> msgExt;
    public final long msgId;
    public Integer msgNumber;
    public final String msgPushType;
    public boolean needReportMetrics;
    public C2246011Com newMessageArriveMetrics;
    public NoticeUserAction noticeUserAction;
    public final String parentCommentId;
    public final List<String> pushAssembleAvatarUrl;
    public final String pushType;
    public final String schema;
    public String secondTitle;
    public String sourceType;
    public String title;
    public int type;
    public String userName;
    public final HashSet<String> userSet;

    public final NotificationContent copy(int i, Integer num, String str, Message message, Integer num2, BaseContent baseContent, Map<String, String> map, UrlModel urlModel, String str2, String str3, String str4, String str5, CharSequence charSequence, CharSequence charSequence2, String str6, Long l, Integer num3, boolean z, List<String> list, Integer num4, String str7, String fromUserId, String str8, String str9, String str10, Integer num5, String str11, NoticeUserAction noticeUserAction, HashSet<String> hashSet, Boolean bool, Boolean bool2, boolean z2, C2246011Com c2246011Com, boolean z3, Integer num6, Boolean bool3, String str12, String str13, long j, String str14) {
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        return new NotificationContent(i, num, str, message, num2, baseContent, map, urlModel, str2, str3, str4, str5, charSequence, charSequence2, str6, l, num3, z, list, num4, str7, fromUserId, str8, str9, str10, num5, str11, noticeUserAction, hashSet, bool, bool2, z2, c2246011Com, z3, num6, bool3, str12, str13, j, str14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationContent)) {
            return false;
        }
        NotificationContent notificationContent = (NotificationContent) obj;
        return this.type == notificationContent.type && Intrinsics.areEqual(this.conversationType, notificationContent.conversationType) && Intrinsics.areEqual(this.conversationId, notificationContent.conversationId) && Intrinsics.areEqual(this.imMessage, notificationContent.imMessage) && Intrinsics.areEqual(this.messageType, notificationContent.messageType) && Intrinsics.areEqual(this.baseContent, notificationContent.baseContent) && Intrinsics.areEqual(this.msgExt, notificationContent.msgExt) && Intrinsics.areEqual(this.avatar, notificationContent.avatar) && Intrinsics.areEqual(this.avatarUrl, notificationContent.avatarUrl) && Intrinsics.areEqual(this.userName, notificationContent.userName) && Intrinsics.areEqual(this.title, notificationContent.title) && Intrinsics.areEqual(this.secondTitle, notificationContent.secondTitle) && Intrinsics.areEqual(this.description, notificationContent.description) && Intrinsics.areEqual(this.firstDescription, notificationContent.firstDescription) && Intrinsics.areEqual(this.schema, notificationContent.schema) && Intrinsics.areEqual(this.anchorId, notificationContent.anchorId) && Intrinsics.areEqual(this.anchorType, notificationContent.anchorType) && this.isAssemble == notificationContent.isAssemble && Intrinsics.areEqual(this.pushAssembleAvatarUrl, notificationContent.pushAssembleAvatarUrl) && Intrinsics.areEqual(this.msgNumber, notificationContent.msgNumber) && Intrinsics.areEqual(this.pushType, notificationContent.pushType) && Intrinsics.areEqual(this.fromUserId, notificationContent.fromUserId) && Intrinsics.areEqual(this.aId, notificationContent.aId) && Intrinsics.areEqual(this.commentId, notificationContent.commentId) && Intrinsics.areEqual(this.parentCommentId, notificationContent.parentCommentId) && Intrinsics.areEqual(this.commentLevel, notificationContent.commentLevel) && Intrinsics.areEqual(this.fromSecUid, notificationContent.fromSecUid) && Intrinsics.areEqual(this.noticeUserAction, notificationContent.noticeUserAction) && Intrinsics.areEqual(this.userSet, notificationContent.userSet) && Intrinsics.areEqual(this.isSameUserPush, notificationContent.isSameUserPush) && Intrinsics.areEqual(this.isSameUserAssemble, notificationContent.isSameUserAssemble) && this.isLivePush == notificationContent.isLivePush && Intrinsics.areEqual(this.newMessageArriveMetrics, notificationContent.newMessageArriveMetrics) && this.needReportMetrics == notificationContent.needReportMetrics && Intrinsics.areEqual(this.commentPermission, notificationContent.commentPermission) && Intrinsics.areEqual(this.isCanComment, notificationContent.isCanComment) && Intrinsics.areEqual(this.episodeStage, notificationContent.episodeStage) && Intrinsics.areEqual(this.sourceType, notificationContent.sourceType) && this.msgId == notificationContent.msgId && Intrinsics.areEqual(this.msgPushType, notificationContent.msgPushType);
    }

    public int hashCode() {
        int i = this.type * 31;
        Integer num = this.conversationType;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.conversationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Message message = this.imMessage;
        int iHashCode3 = (iHashCode2 + (message == null ? 0 : message.hashCode())) * 31;
        Integer num2 = this.messageType;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        BaseContent baseContent = this.baseContent;
        int iHashCode5 = (iHashCode4 + (baseContent == null ? 0 : baseContent.hashCode())) * 31;
        Map<String, String> map = this.msgExt;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        UrlModel urlModel = this.avatar;
        int iHashCode7 = (iHashCode6 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.avatarUrl;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userName;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondTitle;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        CharSequence charSequence = this.description;
        int iHashCode12 = (iHashCode11 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.firstDescription;
        int iHashCode13 = (iHashCode12 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        String str6 = this.schema;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l = this.anchorId;
        int iHashCode15 = (iHashCode14 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num3 = this.anchorType;
        int iHashCode16 = (((iHashCode15 + (num3 == null ? 0 : num3.hashCode())) * 31) + (this.isAssemble ? 1231 : 1237)) * 31;
        List<String> list = this.pushAssembleAvatarUrl;
        int iHashCode17 = (iHashCode16 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num4 = this.msgNumber;
        int iHashCode18 = (iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.pushType;
        int iHashCode19 = (((iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.fromUserId.hashCode()) * 31;
        String str8 = this.aId;
        int iHashCode20 = (iHashCode19 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.commentId;
        int iHashCode21 = (iHashCode20 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.parentCommentId;
        int iHashCode22 = (iHashCode21 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num5 = this.commentLevel;
        int iHashCode23 = (iHashCode22 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str11 = this.fromSecUid;
        int iHashCode24 = (iHashCode23 + (str11 == null ? 0 : str11.hashCode())) * 31;
        NoticeUserAction noticeUserAction = this.noticeUserAction;
        int iHashCode25 = (iHashCode24 + (noticeUserAction == null ? 0 : noticeUserAction.hashCode())) * 31;
        HashSet<String> hashSet = this.userSet;
        int iHashCode26 = (iHashCode25 + (hashSet == null ? 0 : hashSet.hashCode())) * 31;
        Boolean bool = this.isSameUserPush;
        int iHashCode27 = (iHashCode26 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isSameUserAssemble;
        int iHashCode28 = (((iHashCode27 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + (this.isLivePush ? 1231 : 1237)) * 31;
        C2246011Com c2246011Com = this.newMessageArriveMetrics;
        int iHashCode29 = (((iHashCode28 + (c2246011Com == null ? 0 : c2246011Com.hashCode())) * 31) + (this.needReportMetrics ? 1231 : 1237)) * 31;
        Integer num6 = this.commentPermission;
        int iHashCode30 = (iHashCode29 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Boolean bool3 = this.isCanComment;
        int iHashCode31 = (iHashCode30 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str12 = this.episodeStage;
        int iHashCode32 = (iHashCode31 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.sourceType;
        int iHashCode33 = str13 == null ? 0 : str13.hashCode();
        long j = this.msgId;
        int i2 = (((iHashCode32 + iHashCode33) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str14 = this.msgPushType;
        return i2 + (str14 != null ? str14.hashCode() : 0);
    }

    public String toString() {
        return "NotificationContent(type=" + this.type + ", conversationType=" + this.conversationType + ", conversationId=" + this.conversationId + ", imMessage=" + this.imMessage + ", messageType=" + this.messageType + ", baseContent=" + this.baseContent + ", msgExt=" + this.msgExt + ", avatar=" + this.avatar + ", avatarUrl=" + this.avatarUrl + ", userName=" + this.userName + ", title=" + this.title + ", secondTitle=" + this.secondTitle + ", description=" + ((Object) this.description) + ", firstDescription=" + ((Object) this.firstDescription) + ", schema=" + this.schema + ", anchorId=" + this.anchorId + ", anchorType=" + this.anchorType + ", isAssemble=" + this.isAssemble + ", pushAssembleAvatarUrl=" + this.pushAssembleAvatarUrl + ", msgNumber=" + this.msgNumber + ", pushType=" + this.pushType + ", fromUserId=" + this.fromUserId + ", aId=" + this.aId + ", commentId=" + this.commentId + ", parentCommentId=" + this.parentCommentId + ", commentLevel=" + this.commentLevel + ", fromSecUid=" + this.fromSecUid + ", noticeUserAction=" + this.noticeUserAction + ", userSet=" + this.userSet + ", isSameUserPush=" + this.isSameUserPush + ", isSameUserAssemble=" + this.isSameUserAssemble + ", isLivePush=" + this.isLivePush + ", newMessageArriveMetrics=" + this.newMessageArriveMetrics + ", needReportMetrics=" + this.needReportMetrics + ", commentPermission=" + this.commentPermission + ", isCanComment=" + this.isCanComment + ", episodeStage=" + this.episodeStage + ", sourceType=" + this.sourceType + ", msgId=" + this.msgId + ", msgPushType=" + this.msgPushType + ')';
    }

    public final class NoticeUserAction implements Serializable {
        public String actionClickTips;
        public String actionMuteTips;
        public final boolean canNoticePushReply;
        public final boolean canReply;
        public final boolean isImMsgPush;
        public Integer noticeStaticDrawable;

        public final String getActionClickTips() {
            return this.actionClickTips;
        }

        public final String getActionMuteTips() {
            return this.actionMuteTips;
        }

        public final boolean getCanNoticePushReply() {
            return this.canNoticePushReply;
        }

        public final boolean getCanReply() {
            return this.canReply;
        }

        public final Integer getNoticeStaticDrawable() {
            return this.noticeStaticDrawable;
        }

        public final boolean isImMsgPush() {
            return this.isImMsgPush;
        }

        public final void setActionClickTips(String str) {
            this.actionClickTips = str;
        }

        public final void setActionMuteTips(String str) {
            this.actionMuteTips = str;
        }

        public final void setNoticeStaticDrawable(Integer num) {
            this.noticeStaticDrawable = num;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        public NoticeUserAction() {
            boolean z;
            boolean z2;
            if (!TextUtils.isEmpty(NotificationContent.this.getConversationId()) && NotificationContent.this.getConversationType() != null) {
                z = true;
            } else {
                z = false;
            }
            this.isImMsgPush = z;
            String pushType = NotificationContent.this.getPushType();
            if (!Intrinsics.areEqual("2", pushType) && !Intrinsics.areEqual("4", pushType)) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.canNoticePushReply = z2;
            this.canReply = (z || z2) && !NotificationContent.this.isAssemble();
            this.actionClickTips = "";
            this.actionMuteTips = "";
            if (NotificationContent.this.isAssemble()) {
                this.actionClickTips = C0FEA.LIZ(R.string.__res_0x7f1146bc);
                this.actionMuteTips = "";
                return;
            }
            if (z) {
                this.actionClickTips = C0FEA.LIZ(R.string.__res_0x7f1146bd);
                this.actionMuteTips = C0FEA.LIZIZ(R.string.__res_0x7f1146e6, NotificationContent.this.getUserName());
                return;
            }
            String pushType2 = NotificationContent.this.getPushType();
            if (pushType2 != null) {
                int iHashCode = pushType2.hashCode();
                if (iHashCode != 54) {
                    if (iHashCode != 55) {
                        if (iHashCode != 57) {
                            if (iHashCode != 757150365) {
                                switch (iHashCode) {
                                    case 49:
                                        if (pushType2.equals(ProfileManager.VERSION)) {
                                            this.actionClickTips = C0FEA.LIZ(R.string.__res_0x7f1146bc);
                                            return;
                                        }
                                        break;
                                    case 50:
                                        if (pushType2.equals("2")) {
                                            this.actionClickTips = C0FEA.LIZ(R.string.__res_0x7f1146bd);
                                            this.actionMuteTips = C0FEA.LIZ(R.string.__res_0x7f1146e8);
                                            this.noticeStaticDrawable = Integer.valueOf(R.drawable.im_awemenotice_ic_notice_comment);
                                            return;
                                        }
                                        break;
                                    case 51:
                                        if (pushType2.equals("3")) {
                                            this.actionClickTips = C0FEA.LIZ(R.string.__res_0x7f1146bc);
                                            this.actionMuteTips = C0FEA.LIZ(R.string.__res_0x7f1146e9);
                                            this.noticeStaticDrawable = Integer.valueOf(R.drawable.im_awemenotice_ic_notice_like);
                                            return;
                                        }
                                        break;
                                    case 52:
                                        if (pushType2.equals("4")) {
                                            this.actionClickTips = C0FEA.LIZ(R.string.__res_0x7f1146bd);
                                            this.actionMuteTips = C0FEA.LIZIZ(R.string.__res_0x7f1146ea, NotificationContent.this.getUserName());
                                            this.noticeStaticDrawable = Integer.valueOf(R.drawable.im_awemenotice_ic_notice_at);
                                            return;
                                        }
                                        break;
                                }
                            } else if (pushType2.equals("inapp_push")) {
                                this.actionClickTips = C0FEA.LIZ(R.string.__res_0x7f1146bc);
                                this.actionMuteTips = C0FEA.LIZ(R.string.__res_0x7f1146bc);
                                this.noticeStaticDrawable = Integer.valueOf(R.drawable.im_awemenotice_ic_notice_forward);
                                return;
                            }
                        } else if (pushType2.equals(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                            this.actionClickTips = C0FEA.LIZ(R.string.__res_0x7f1146bc);
                            this.actionMuteTips = C0FEA.LIZ(R.string.__res_0x7f1146bc);
                            this.noticeStaticDrawable = Integer.valueOf(R.drawable.im_awemenotice_ic_notice_forward);
                            return;
                        }
                    } else if (pushType2.equals("7")) {
                        this.actionClickTips = C0FEA.LIZ(R.string.__res_0x7f1146bc);
                        return;
                    }
                } else if (pushType2.equals("6")) {
                    this.actionClickTips = C0FEA.LIZ(R.string.__res_0x7f1146bc);
                    this.actionMuteTips = C0FEA.LIZIZ(R.string.__res_0x7f1146eb, NotificationContent.this.getUserName());
                    this.noticeStaticDrawable = Integer.valueOf(R.drawable.im_awemenotice_ic_notice_publish_new);
                    return;
                }
            }
            this.actionClickTips = "";
            this.actionMuteTips = "";
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public String getAId() {
        return this.aId;
    }

    public final Long getAnchorId() {
        return this.anchorId;
    }

    public final Integer getAnchorType() {
        return this.anchorType;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public UrlModel getAvatar() {
        return this.avatar;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final BaseContent getBaseContent() {
        return this.baseContent;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public Integer getCommentLevel() {
        return this.commentLevel;
    }

    public final Integer getCommentPermission() {
        return this.commentPermission;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public String getConversationId() {
        return this.conversationId;
    }

    public final Integer getConversationType() {
        return this.conversationType;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public CharSequence getDescription() {
        return this.description;
    }

    public final String getEpisodeStage() {
        return this.episodeStage;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public CharSequence getFirstDescription() {
        return this.firstDescription;
    }

    public final String getFromSecUid() {
        return this.fromSecUid;
    }

    public final String getFromUserId() {
        return this.fromUserId;
    }

    public final boolean getHasEnterConversation() {
        return this.hasEnterConversation;
    }

    public final Message getImMessage() {
        return this.imMessage;
    }

    public final String getLikeReplyStr() {
        return this.likeReplyStr;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public Integer getMessageType() {
        return this.messageType;
    }

    public final Map<String, String> getMsgExt() {
        return this.msgExt;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final Integer getMsgNumber() {
        return this.msgNumber;
    }

    public final String getMsgPushType() {
        return this.msgPushType;
    }

    public final boolean getNeedReportMetrics() {
        return this.needReportMetrics;
    }

    public final C2246011Com getNewMessageArriveMetrics() {
        return this.newMessageArriveMetrics;
    }

    public final NoticeUserAction getNoticeUserAction() {
        return this.noticeUserAction;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public String getParentCommentId() {
        return this.parentCommentId;
    }

    public final List<String> getPushAssembleAvatarUrl() {
        return this.pushAssembleAvatarUrl;
    }

    public final String getPushType() {
        return this.pushType;
    }

    public final String getSchema() {
        return this.schema;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public String getSecondTitle() {
        return this.secondTitle;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public int getType() {
        return this.type;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final HashSet<String> getUserSet() {
        return this.userSet;
    }

    public final boolean isAssemble() {
        return this.isAssemble;
    }

    public final Boolean isCanComment() {
        return this.isCanComment;
    }

    public final boolean isLivePush() {
        return this.isLivePush;
    }

    public final Boolean isSameUserAssemble() {
        return this.isSameUserAssemble;
    }

    public final Boolean isSameUserPush() {
        return this.isSameUserPush;
    }

    /* renamed from: getNoticeUserAction, reason: collision with other method in class */
    public final String m913getNoticeUserAction() {
        NoticeUserAction noticeUserAction = this.noticeUserAction;
        Intrinsics.checkNotNull(noticeUserAction);
        return noticeUserAction.getActionClickTips();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public boolean isCommentPush() {
        return Intrinsics.areEqual("2", this.pushType);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public boolean isCommentWithMentionPush() {
        Integer commentLevel = getCommentLevel();
        if (commentLevel == null || commentLevel.intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean isGroupChat() {
        Integer num = this.conversationType;
        int i = IMEnum.ConversationType.GROUP_CHAT;
        if (num != null && num.intValue() == i) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public boolean isMentionPush() {
        return Intrinsics.areEqual("4", this.pushType);
    }

    public final boolean LIZ() {
        C205139158s c205139158s = C205139158s.LIZIZ;
        if (!c205139158s.LIZIZ().LIZIZ()) {
            return false;
        }
        c205139158s.LJJIJL(64, "push", "shuren_follow_back_push", "shuren_follow_back_push", null, null, null);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public boolean canReply() {
        if (this.noticeUserAction == null) {
            C559630LqQ.LJI(new NullPointerException("noticeUserAction null"), false, false, 14);
        }
        NoticeUserAction noticeUserAction = this.noticeUserAction;
        if (noticeUserAction == null || !noticeUserAction.getCanReply()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    public boolean isImMsgPush() {
        if (this.noticeUserAction == null) {
            C559630LqQ.LJI(new NullPointerException("noticeUserAction null"), false, false, 14);
        }
        NoticeUserAction noticeUserAction = this.noticeUserAction;
        if (noticeUserAction == null || !noticeUserAction.isImMsgPush()) {
            return false;
        }
        return true;
    }

    public final boolean isImPush() {
        Integer num = this.conversationType;
        int i = IMEnum.ConversationType.GROUP_CHAT;
        if (num == null || num.intValue() != i) {
            Integer num2 = this.conversationType;
            int i2 = IMEnum.ConversationType.SINGLE_CHAT;
            if (num2 != null && num2.intValue() == i2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean isNoticePush() {
        String str = this.pushType;
        if (!Intrinsics.areEqual("2", str) && !Intrinsics.areEqual(ProfileManager.VERSION, str) && !Intrinsics.areEqual("6", str) && !Intrinsics.areEqual("3", str) && !Intrinsics.areEqual(GeckoXAdapter.DEFAULT_BUCKET_ID, str) && !Intrinsics.areEqual("7", str) && !Intrinsics.areEqual("4", str)) {
            return false;
        }
        return true;
    }

    public final IMUser toIMUser() {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = "";
        userRequestParam.LIZIZ = this.fromSecUid;
        c0ff8.LIZ.LJ = "visitor_push";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        return IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
    }

    public NotificationContent() {
        this(0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 0, null, "", null, "", "", 0, null, null, null, Boolean.FALSE, Boolean.FALSE, false, null, false, 0, Boolean.TRUE, null, null, -1L, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent
    public void setDescription(CharSequence charSequence) {
        this.description = charSequence;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent
    public void setFirstDescription(CharSequence charSequence) {
        this.firstDescription = charSequence;
    }

    public final void setHasEnterConversation(boolean z) {
        this.hasEnterConversation = z;
    }

    public final void setImMessage(Message message) {
        this.imMessage = message;
    }

    public final void setLikeReplyStr(String str) {
        this.likeReplyStr = str;
    }

    public final void setMsgNumber(Integer num) {
        this.msgNumber = num;
    }

    public final void setNeedReportMetrics(boolean z) {
        this.needReportMetrics = z;
    }

    public final void setNewMessageArriveMetrics(C2246011Com c2246011Com) {
        this.newMessageArriveMetrics = c2246011Com;
    }

    public final void setNoticeUserAction(NoticeUserAction noticeUserAction) {
        this.noticeUserAction = noticeUserAction;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent
    public void setSecondTitle(String str) {
        this.secondTitle = str;
    }

    public final void setSourceType(String str) {
        this.sourceType = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent
    public void setTitle(String str) {
        this.title = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent
    public void setType(int i) {
        this.type = i;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0279  */
    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent, X.InterfaceC2246151Cp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void enterCurrentConversation(int r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent.enterCurrentConversation(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void enterCurrentConversation$jumpWithTargetMsg(com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r89, int r90, android.content.Context r91, com.bytedance.im.core.model.Message r92) {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent.enterCurrentConversation$jumpWithTargetMsg(com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent, int, android.content.Context, com.bytedance.im.core.model.Message):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NotificationContent(int i, Integer num, String str, Message message, Integer num2, BaseContent baseContent, Map<String, String> map, UrlModel urlModel, String str2, String str3, String str4, String str5, CharSequence charSequence, CharSequence charSequence2, String str6, Long l, Integer num3, boolean z, List<String> list, Integer num4, String str7, String fromUserId, String str8, String str9, String str10, Integer num5, String str11, NoticeUserAction noticeUserAction, HashSet<String> hashSet, Boolean bool, Boolean bool2, boolean z2, C2246011Com c2246011Com, boolean z3, Integer num6, Boolean bool3, String str12, String str13, long j, String str14) {
        Integer noticeStaticDrawable;
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        if (noticeUserAction != null) {
            noticeStaticDrawable = noticeUserAction.getNoticeStaticDrawable();
        } else {
            noticeStaticDrawable = null;
        }
        super(str8, fromUserId, str11, num5, str10, urlModel, str2, noticeStaticDrawable, str4, str5, charSequence, charSequence2, i, num2, null, str);
        this.type = i;
        this.conversationType = num;
        this.conversationId = str;
        this.imMessage = message;
        this.messageType = num2;
        this.baseContent = baseContent;
        this.msgExt = map;
        this.avatar = urlModel;
        this.avatarUrl = str2;
        this.userName = str3;
        this.title = str4;
        this.secondTitle = str5;
        this.description = charSequence;
        this.firstDescription = charSequence2;
        this.schema = str6;
        this.anchorId = l;
        this.anchorType = num3;
        this.isAssemble = z;
        this.pushAssembleAvatarUrl = list;
        this.msgNumber = num4;
        this.pushType = str7;
        this.fromUserId = fromUserId;
        this.aId = str8;
        this.commentId = str9;
        this.parentCommentId = str10;
        this.commentLevel = num5;
        this.fromSecUid = str11;
        this.noticeUserAction = noticeUserAction;
        this.userSet = hashSet;
        this.isSameUserPush = bool;
        this.isSameUserAssemble = bool2;
        this.isLivePush = z2;
        this.newMessageArriveMetrics = c2246011Com;
        this.needReportMetrics = z3;
        this.commentPermission = num6;
        this.isCanComment = bool3;
        this.episodeStage = str12;
        this.sourceType = str13;
        this.msgId = j;
        this.msgPushType = str14;
        this.noticeUserAction = new NoticeUserAction();
    }
}

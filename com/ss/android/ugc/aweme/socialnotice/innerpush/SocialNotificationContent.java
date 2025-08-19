package com.ss.android.ugc.aweme.socialnotice.innerpush;

import X.C205139158s;
import X.C2245811CoS;
import X.InterfaceC2246151Cp0;
import android.net.Uri;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialNotificationContent extends BannerInfo implements InterfaceC2246151Cp0 {
    public static final C2245811CoS Companion = new C2245811CoS();
    public final String aId;
    public final UrlModel avatar;
    public Integer avatarStyle;
    public final String avatarUrl;
    public final String commentId;
    public final Integer commentLevel;
    public final String conversationId;
    public CharSequence description;
    public String extAvatarUrls;
    public String extButtonText;
    public String extContent;
    public String extImageUrl;
    public int extInteractivePushType;
    public int extLiteInteraction;
    public String extLiteInteractionSource;
    public String extTag;
    public ExtTagColorSocialInteractionConfig extTagColorSocialInteractionConfig;
    public Integer extTailType;
    public CharSequence firstDescription;
    public final String fromSecUid;
    public final String fromUserId;
    public String innerCoverImageUrl;
    public final boolean isAssemble;
    public final String mCommentId;
    public int mediaType;
    public final InnerPushMessage message;
    public final Integer messageType;
    public String multiAccountDescription;
    public boolean needReportMetrics;
    public String normalMobParams;
    public long noticeId;
    public final Integer noticeStaticDrawable;
    public NoticeUserAction noticeUserAction;
    public final String parentCommentId;
    public final List<String> pushAssembleAvatarUrl;
    public final String pushType;
    public String schema;
    public final String secUid;
    public String secondTitle;
    public final String specPushType;
    public String title;
    public int type;
    public final String uid;
    public String userName;
    public final HashSet<Long> userSet;

    public final SocialNotificationContent copy(String str, String str2, Integer num, Integer num2, String str3, String str4, int i, UrlModel urlModel, String str5, String str6, String str7, String str8, ExtTagColorSocialInteractionConfig extTagColorSocialInteractionConfig, String str9, CharSequence charSequence, CharSequence charSequence2, String str10, boolean z, List<String> list, String str11, String str12, int i2, String fromUserId, String str13, String str14, String str15, Integer num3, String str16, InnerPushMessage innerPushMessage, NoticeUserAction noticeUserAction, HashSet<Long> hashSet, boolean z2, String str17, String str18, String str19, int i3, String extLiteInteractionSource, int i4, String str20, String str21, String str22, long j, Integer num4, Integer num5, String str23) {
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(extLiteInteractionSource, "extLiteInteractionSource");
        return new SocialNotificationContent(str, str2, num, num2, str3, str4, i, urlModel, str5, str6, str7, str8, extTagColorSocialInteractionConfig, str9, charSequence, charSequence2, str10, z, list, str11, str12, i2, fromUserId, str13, str14, str15, num3, str16, innerPushMessage, noticeUserAction, hashSet, z2, str17, str18, str19, i3, extLiteInteractionSource, i4, str20, str21, str22, j, num4, num5, str23);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocialNotificationContent)) {
            return false;
        }
        SocialNotificationContent socialNotificationContent = (SocialNotificationContent) obj;
        return Intrinsics.areEqual(this.uid, socialNotificationContent.uid) && Intrinsics.areEqual(this.secUid, socialNotificationContent.secUid) && Intrinsics.areEqual(this.noticeStaticDrawable, socialNotificationContent.noticeStaticDrawable) && Intrinsics.areEqual(this.messageType, socialNotificationContent.messageType) && Intrinsics.areEqual(this.mCommentId, socialNotificationContent.mCommentId) && Intrinsics.areEqual(this.conversationId, socialNotificationContent.conversationId) && this.type == socialNotificationContent.type && Intrinsics.areEqual(this.avatar, socialNotificationContent.avatar) && Intrinsics.areEqual(this.avatarUrl, socialNotificationContent.avatarUrl) && Intrinsics.areEqual(this.userName, socialNotificationContent.userName) && Intrinsics.areEqual(this.title, socialNotificationContent.title) && Intrinsics.areEqual(this.extTag, socialNotificationContent.extTag) && Intrinsics.areEqual(this.extTagColorSocialInteractionConfig, socialNotificationContent.extTagColorSocialInteractionConfig) && Intrinsics.areEqual(this.secondTitle, socialNotificationContent.secondTitle) && Intrinsics.areEqual(this.description, socialNotificationContent.description) && Intrinsics.areEqual(this.firstDescription, socialNotificationContent.firstDescription) && Intrinsics.areEqual(this.schema, socialNotificationContent.schema) && this.isAssemble == socialNotificationContent.isAssemble && Intrinsics.areEqual(this.pushAssembleAvatarUrl, socialNotificationContent.pushAssembleAvatarUrl) && Intrinsics.areEqual(this.pushType, socialNotificationContent.pushType) && Intrinsics.areEqual(this.specPushType, socialNotificationContent.specPushType) && this.mediaType == socialNotificationContent.mediaType && Intrinsics.areEqual(this.fromUserId, socialNotificationContent.fromUserId) && Intrinsics.areEqual(this.aId, socialNotificationContent.aId) && Intrinsics.areEqual(this.commentId, socialNotificationContent.commentId) && Intrinsics.areEqual(this.parentCommentId, socialNotificationContent.parentCommentId) && Intrinsics.areEqual(this.commentLevel, socialNotificationContent.commentLevel) && Intrinsics.areEqual(this.fromSecUid, socialNotificationContent.fromSecUid) && Intrinsics.areEqual(this.message, socialNotificationContent.message) && Intrinsics.areEqual(this.noticeUserAction, socialNotificationContent.noticeUserAction) && Intrinsics.areEqual(this.userSet, socialNotificationContent.userSet) && this.needReportMetrics == socialNotificationContent.needReportMetrics && Intrinsics.areEqual(this.extButtonText, socialNotificationContent.extButtonText) && Intrinsics.areEqual(this.extContent, socialNotificationContent.extContent) && Intrinsics.areEqual(this.extImageUrl, socialNotificationContent.extImageUrl) && this.extLiteInteraction == socialNotificationContent.extLiteInteraction && Intrinsics.areEqual(this.extLiteInteractionSource, socialNotificationContent.extLiteInteractionSource) && this.extInteractivePushType == socialNotificationContent.extInteractivePushType && Intrinsics.areEqual(this.extAvatarUrls, socialNotificationContent.extAvatarUrls) && Intrinsics.areEqual(this.normalMobParams, socialNotificationContent.normalMobParams) && Intrinsics.areEqual(this.multiAccountDescription, socialNotificationContent.multiAccountDescription) && this.noticeId == socialNotificationContent.noticeId && Intrinsics.areEqual(this.extTailType, socialNotificationContent.extTailType) && Intrinsics.areEqual(this.avatarStyle, socialNotificationContent.avatarStyle) && Intrinsics.areEqual(this.innerCoverImageUrl, socialNotificationContent.innerCoverImageUrl);
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secUid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.noticeStaticDrawable;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.messageType;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.mCommentId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.conversationId;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.type) * 31;
        UrlModel urlModel = this.avatar;
        int iHashCode7 = (iHashCode6 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str5 = this.avatarUrl;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.userName;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.title;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.extTag;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        ExtTagColorSocialInteractionConfig extTagColorSocialInteractionConfig = this.extTagColorSocialInteractionConfig;
        int iHashCode12 = (iHashCode11 + (extTagColorSocialInteractionConfig == null ? 0 : extTagColorSocialInteractionConfig.hashCode())) * 31;
        String str9 = this.secondTitle;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        CharSequence charSequence = this.description;
        int iHashCode14 = (iHashCode13 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.firstDescription;
        int iHashCode15 = (iHashCode14 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        String str10 = this.schema;
        int iHashCode16 = (((iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31) + (this.isAssemble ? 1231 : 1237)) * 31;
        List<String> list = this.pushAssembleAvatarUrl;
        int iHashCode17 = (iHashCode16 + (list == null ? 0 : list.hashCode())) * 31;
        String str11 = this.pushType;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.specPushType;
        int iHashCode19 = (((((iHashCode18 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.mediaType) * 31) + this.fromUserId.hashCode()) * 31;
        String str13 = this.aId;
        int iHashCode20 = (iHashCode19 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.commentId;
        int iHashCode21 = (iHashCode20 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.parentCommentId;
        int iHashCode22 = (iHashCode21 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num3 = this.commentLevel;
        int iHashCode23 = (iHashCode22 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str16 = this.fromSecUid;
        int iHashCode24 = (iHashCode23 + (str16 == null ? 0 : str16.hashCode())) * 31;
        InnerPushMessage innerPushMessage = this.message;
        int iHashCode25 = (iHashCode24 + (innerPushMessage == null ? 0 : innerPushMessage.hashCode())) * 31;
        NoticeUserAction noticeUserAction = this.noticeUserAction;
        int iHashCode26 = (iHashCode25 + (noticeUserAction == null ? 0 : noticeUserAction.hashCode())) * 31;
        HashSet<Long> hashSet = this.userSet;
        int iHashCode27 = (((iHashCode26 + (hashSet == null ? 0 : hashSet.hashCode())) * 31) + (this.needReportMetrics ? 1231 : 1237)) * 31;
        String str17 = this.extButtonText;
        int iHashCode28 = (iHashCode27 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.extContent;
        int iHashCode29 = (iHashCode28 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.extImageUrl;
        int iHashCode30 = (((((((iHashCode29 + (str19 == null ? 0 : str19.hashCode())) * 31) + this.extLiteInteraction) * 31) + this.extLiteInteractionSource.hashCode()) * 31) + this.extInteractivePushType) * 31;
        String str20 = this.extAvatarUrls;
        int iHashCode31 = (iHashCode30 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.normalMobParams;
        int iHashCode32 = (iHashCode31 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.multiAccountDescription;
        int iHashCode33 = str22 == null ? 0 : str22.hashCode();
        long j = this.noticeId;
        int i = (((iHashCode32 + iHashCode33) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num4 = this.extTailType;
        int iHashCode34 = (i + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.avatarStyle;
        int iHashCode35 = (iHashCode34 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str23 = this.innerCoverImageUrl;
        return iHashCode35 + (str23 != null ? str23.hashCode() : 0);
    }

    @Override // X.InterfaceC2246151Cp0
    public boolean isImMsgPush() {
        return false;
    }

    public String toString() {
        return "SocialNotificationContent(uid=" + this.uid + ", secUid=" + this.secUid + ", noticeStaticDrawable=" + this.noticeStaticDrawable + ", messageType=" + this.messageType + ", mCommentId=" + this.mCommentId + ", conversationId=" + this.conversationId + ", type=" + this.type + ", avatar=" + this.avatar + ", avatarUrl=" + this.avatarUrl + ", userName=" + this.userName + ", title=" + this.title + ", extTag=" + this.extTag + ", extTagColorSocialInteractionConfig=" + this.extTagColorSocialInteractionConfig + ", secondTitle=" + this.secondTitle + ", description=" + ((Object) this.description) + ", firstDescription=" + ((Object) this.firstDescription) + ", schema=" + this.schema + ", isAssemble=" + this.isAssemble + ", pushAssembleAvatarUrl=" + this.pushAssembleAvatarUrl + ", pushType=" + this.pushType + ", specPushType=" + this.specPushType + ", mediaType=" + this.mediaType + ", fromUserId=" + this.fromUserId + ", aId=" + this.aId + ", commentId=" + this.commentId + ", parentCommentId=" + this.parentCommentId + ", commentLevel=" + this.commentLevel + ", fromSecUid=" + this.fromSecUid + ", message=" + this.message + ", noticeUserAction=" + this.noticeUserAction + ", userSet=" + this.userSet + ", needReportMetrics=" + this.needReportMetrics + ", extButtonText=" + this.extButtonText + ", extContent=" + this.extContent + ", extImageUrl=" + this.extImageUrl + ", extLiteInteraction=" + this.extLiteInteraction + ", extLiteInteractionSource=" + this.extLiteInteractionSource + ", extInteractivePushType=" + this.extInteractivePushType + ", extAvatarUrls=" + this.extAvatarUrls + ", normalMobParams=" + this.normalMobParams + ", multiAccountDescription=" + this.multiAccountDescription + ", noticeId=" + this.noticeId + ", extTailType=" + this.extTailType + ", avatarStyle=" + this.avatarStyle + ", innerCoverImageUrl=" + this.innerCoverImageUrl + ')';
    }

    public final class NoticeUserAction implements Serializable {
        public String actionClickTips;
        public String actionMuteTips;
        public final boolean canNoticePushReply;
        public final boolean canReply;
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

        public final void setActionClickTips(String str) {
            this.actionClickTips = str;
        }

        public final void setActionMuteTips(String str) {
            this.actionMuteTips = str;
        }

        public final void setNoticeStaticDrawable(Integer num) {
            this.noticeStaticDrawable = num;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
        
            if (r2.equals("follow") == false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00b1, code lost:
        
            if (r2.equals("digg_recommend") == false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00f1, code lost:
        
            if (r2.equals("digg") == false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0113, code lost:
        
            if (r2.equals("flash") == false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x0183, code lost:
        
            if (r2.equals("open_video_red_packet") == false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x018d, code lost:
        
            r11.actionClickTips = X.C817760Vvn.LJFF(com.ss.android.ugc.aweme.R.string.__res_0x7f110b8e);
            r11.actionMuteTips = X.C817760Vvn.LJFF(com.ss.android.ugc.aweme.R.string.__res_0x7f110b91);
            r11.noticeStaticDrawable = java.lang.Integer.valueOf(com.ss.android.ugc.aweme.R.drawable.__res_0x7f080931);
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x01a6, code lost:
        
            r11.actionClickTips = X.C817760Vvn.LJFF(com.ss.android.ugc.aweme.R.string.__res_0x7f110b8e);
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public NoticeUserAction() {
            /*
                Method dump skipped, instructions count: 488
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent.NoticeUserAction.<init>(com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent):void");
        }
    }

    @Override // X.InterfaceC2246151Cp0
    public String getAId() {
        return this.aId;
    }

    @Override // X.InterfaceC2246151Cp0
    public UrlModel getAvatar() {
        return this.avatar;
    }

    public final Integer getAvatarStyle() {
        return this.avatarStyle;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getCommentId() {
        return this.commentId;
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

    public final String getExtAvatarUrls() {
        return this.extAvatarUrls;
    }

    public final String getExtButtonText() {
        return this.extButtonText;
    }

    public final String getExtContent() {
        return this.extContent;
    }

    public final String getExtImageUrl() {
        return this.extImageUrl;
    }

    public final int getExtInteractivePushType() {
        return this.extInteractivePushType;
    }

    public final int getExtLiteInteraction() {
        return this.extLiteInteraction;
    }

    public final String getExtLiteInteractionSource() {
        return this.extLiteInteractionSource;
    }

    public final String getExtTag() {
        return this.extTag;
    }

    public final ExtTagColorSocialInteractionConfig getExtTagColorSocialInteractionConfig() {
        return this.extTagColorSocialInteractionConfig;
    }

    public final Integer getExtTailType() {
        return this.extTailType;
    }

    @Override // X.InterfaceC2246151Cp0
    public CharSequence getFirstDescription() {
        return this.firstDescription;
    }

    public final String getFromSecUid() {
        return this.fromSecUid;
    }

    public final String getFromUserId() {
        return this.fromUserId;
    }

    public final String getInnerCoverImageUrl() {
        return this.innerCoverImageUrl;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getMCommentId() {
        return this.mCommentId;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final InnerPushMessage getMessage() {
        return this.message;
    }

    @Override // X.InterfaceC2246151Cp0
    public Integer getMessageType() {
        return this.messageType;
    }

    public final String getMultiAccountDescription() {
        return this.multiAccountDescription;
    }

    public final boolean getNeedReportMetrics() {
        return this.needReportMetrics;
    }

    public final String getNormalMobParams() {
        return this.normalMobParams;
    }

    public final long getNoticeId() {
        return this.noticeId;
    }

    @Override // X.InterfaceC2246151Cp0
    public Integer getNoticeStaticDrawable() {
        return this.noticeStaticDrawable;
    }

    public final NoticeUserAction getNoticeUserAction() {
        return this.noticeUserAction;
    }

    @Override // X.InterfaceC2246151Cp0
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

    @Override // X.InterfaceC2246151Cp0
    public String getSecUid() {
        return this.secUid;
    }

    @Override // X.InterfaceC2246151Cp0
    public String getSecondTitle() {
        return this.secondTitle;
    }

    public final String getSpecPushType() {
        return this.specPushType;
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

    public final String getUserName() {
        return this.userName;
    }

    public final HashSet<Long> getUserSet() {
        return this.userSet;
    }

    public final boolean isAssemble() {
        return this.isAssemble;
    }

    @Override // X.InterfaceC2246151Cp0
    public boolean isCommentPush() {
        return Intrinsics.areEqual(UGCMonitor.EVENT_COMMENT, this.pushType);
    }

    @Override // X.InterfaceC2246151Cp0
    public boolean isCommentWithMentionPush() {
        return Intrinsics.areEqual("comment_at", this.specPushType);
    }

    @Override // X.InterfaceC2246151Cp0
    public boolean isMentionPush() {
        return Intrinsics.areEqual("mention", this.pushType);
    }

    public final boolean LIZ() {
        C205139158s c205139158s = C205139158s.LIZIZ;
        if (!c205139158s.LIZIZ().LIZIZ()) {
            return false;
        }
        c205139158s.LJJIJL(64, "push", "shuren_follow_back_push", "shuren_follow_back_push", null, null, null);
        return true;
    }

    @Override // X.InterfaceC2246151Cp0
    public boolean canReply() {
        if (this.noticeUserAction == null) {
            EnsureManager.ensureNotReachHere("noticeUserAction null");
        }
        NoticeUserAction noticeUserAction = this.noticeUserAction;
        if (noticeUserAction == null || !noticeUserAction.getCanReply()) {
            return false;
        }
        return true;
    }

    /* renamed from: getNoticeUserAction, reason: collision with other method in class */
    public final String m979getNoticeUserAction() {
        if (this.noticeUserAction == null) {
            EnsureManager.ensureNotReachHere("noticeUserAction null");
        }
        NoticeUserAction noticeUserAction = this.noticeUserAction;
        if (noticeUserAction != null) {
            return noticeUserAction.getActionClickTips();
        }
        return null;
    }

    public SocialNotificationContent() {
        this(null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, "", null, "", "", 0, null, null, null, null, false, null, null, null, 0, "click_inner_push", InteractivePushType.TYPE_DEFAULT.getType(), null, null, null, 0L, null, null, null);
    }

    public final void setAvatarStyle(Integer num) {
        this.avatarStyle = num;
    }

    public void setDescription(CharSequence charSequence) {
        this.description = charSequence;
    }

    public final void setExtAvatarUrls(String str) {
        this.extAvatarUrls = str;
    }

    public final void setExtButtonText(String str) {
        this.extButtonText = str;
    }

    public final void setExtContent(String str) {
        this.extContent = str;
    }

    public final void setExtImageUrl(String str) {
        this.extImageUrl = str;
    }

    public final void setExtInteractivePushType(int i) {
        this.extInteractivePushType = i;
    }

    public final void setExtLiteInteraction(int i) {
        this.extLiteInteraction = i;
    }

    public final void setExtTag(String str) {
        this.extTag = str;
    }

    public final void setExtTagColorSocialInteractionConfig(ExtTagColorSocialInteractionConfig extTagColorSocialInteractionConfig) {
        this.extTagColorSocialInteractionConfig = extTagColorSocialInteractionConfig;
    }

    public final void setExtTailType(Integer num) {
        this.extTailType = num;
    }

    public void setFirstDescription(CharSequence charSequence) {
        this.firstDescription = charSequence;
    }

    public final void setInnerCoverImageUrl(String str) {
        this.innerCoverImageUrl = str;
    }

    public final void setMediaType(int i) {
        this.mediaType = i;
    }

    public final void setMultiAccountDescription(String str) {
        this.multiAccountDescription = str;
    }

    public final void setNeedReportMetrics(boolean z) {
        this.needReportMetrics = z;
    }

    public final void setNormalMobParams(String str) {
        this.normalMobParams = str;
    }

    public final void setNoticeId(long j) {
        this.noticeId = j;
    }

    public final void setNoticeUserAction(NoticeUserAction noticeUserAction) {
        this.noticeUserAction = noticeUserAction;
    }

    public final void setSchema(String str) {
        this.schema = str;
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

    public final void setUserName(String str) {
        this.userName = str;
    }

    public final void setExtLiteInteractionSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extLiteInteractionSource = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0313 A[PHI: r1
      0x0313: PHI (r1v16 java.lang.String) = (r1v14 java.lang.String), (r1v15 java.lang.String), (r1v17 java.lang.String) binds: [B:116:0x0310, B:104:0x02e8, B:101:0x02df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC2246151Cp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void enterCurrentConversation(int r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent.enterCurrentConversation(int):void");
    }

    public SocialNotificationContent(String str, String str2, Integer num, Integer num2, String str3, String str4, int i, UrlModel urlModel, String str5, String str6, String str7, String str8, ExtTagColorSocialInteractionConfig extTagColorSocialInteractionConfig, String str9, CharSequence charSequence, CharSequence charSequence2, String str10, boolean z, List<String> list, String str11, String str12, int i2, String fromUserId, String str13, String str14, String str15, Integer num3, String str16, InnerPushMessage innerPushMessage, NoticeUserAction noticeUserAction, HashSet<Long> hashSet, boolean z2, String str17, String str18, String str19, int i3, String extLiteInteractionSource, int i4, String str20, String str21, String str22, long j, Integer num4, Integer num5, String str23) {
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(extLiteInteractionSource, "extLiteInteractionSource");
        this.uid = str;
        this.secUid = str2;
        this.noticeStaticDrawable = num;
        this.messageType = num2;
        this.mCommentId = str3;
        this.conversationId = str4;
        this.type = i;
        this.avatar = urlModel;
        this.avatarUrl = str5;
        this.userName = str6;
        this.title = str7;
        this.extTag = str8;
        this.extTagColorSocialInteractionConfig = extTagColorSocialInteractionConfig;
        this.secondTitle = str9;
        this.description = charSequence;
        this.firstDescription = charSequence2;
        this.schema = str10;
        this.isAssemble = z;
        this.pushAssembleAvatarUrl = list;
        this.pushType = str11;
        this.specPushType = str12;
        this.mediaType = i2;
        this.fromUserId = fromUserId;
        this.aId = str13;
        this.commentId = str14;
        this.parentCommentId = str15;
        this.commentLevel = num3;
        this.fromSecUid = str16;
        this.message = innerPushMessage;
        this.noticeUserAction = noticeUserAction;
        this.userSet = hashSet;
        this.needReportMetrics = z2;
        this.extButtonText = str17;
        this.extContent = str18;
        this.extImageUrl = str19;
        this.extLiteInteraction = i3;
        this.extLiteInteractionSource = extLiteInteractionSource;
        this.extInteractivePushType = i4;
        this.extAvatarUrls = str20;
        this.normalMobParams = str21;
        this.multiAccountDescription = str22;
        this.noticeId = j;
        this.extTailType = num4;
        this.avatarStyle = num5;
        this.innerCoverImageUrl = str23;
        this.noticeUserAction = new NoticeUserAction(this);
        if (this.mediaType == 43) {
            Uri.Builder builderBuildUpon = Uri.parse(this.schema).buildUpon();
            builderBuildUpon.appendQueryParameter("push_extra", GsonUtil.toJson(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("media_type", Integer.valueOf(this.mediaType)))));
            this.schema = builderBuildUpon.toString();
        }
    }
}

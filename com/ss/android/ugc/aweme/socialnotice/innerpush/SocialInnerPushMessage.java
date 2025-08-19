package com.ss.android.ugc.aweme.socialnotice.innerpush;

import X.C2245741CoL;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialInnerPushMessage implements Serializable {
    public static final C2245741CoL Companion = new C2245741CoL();

    @SerializedName("aggr_notice_type")
    public String aggrNoticeType;

    @SerializedName("author_id")
    public long authorId;

    @SerializedName("single_avatar_style")
    public Integer avatarStyle;

    @SerializedName("comment_id")
    public long commentId;

    @SerializedName("comment_level")
    public String commentLevel;

    @SerializedName("create_time_to_now")
    public long createTimeToNow;

    @SerializedName("ext_avatar_urls")
    public String extAvatarUrls;

    @SerializedName("ext_button_action")
    public String extButtonAction;

    @SerializedName("ext_button_text")
    public String extButtonText;

    @SerializedName("ext_content")
    public String extContent;

    @SerializedName("ext_image_url")
    public String extImageUrl;

    @SerializedName("ext_lite_interaction")
    public int extLiteInteraction;

    @SerializedName("ext_tag")
    public String extTag;

    @SerializedName("ext_tag_color_social_interaction_config")
    public String extTagColorSocialInteractionConfig;

    @SerializedName("ext_tail_type")
    public Integer extTailType;

    @SerializedName("ext_title")
    public String extTitle;

    @SerializedName("inner_cover_image_url")
    public String innerCoverImageUrl;

    @SerializedName("item_type")
    public String itemType;

    @SerializedName("log_id")
    public String logId;

    @SerializedName("media_type")
    public int mediaType;
    public transient InnerPushMessage message;

    @SerializedName("normal_mob_params")
    public String normalMobParams;

    @SerializedName("notice_id")
    public long noticeId;

    @SerializedName("parent_comment_id")
    public String parentCommentId;

    @SerializedName("push_type")
    public String pushType;

    @SerializedName("related_group_id")
    public long relatedGroupId;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("spec_notice_type")
    public String specNoticeType;

    @SerializedName("from_sec_uid")
    public String fromSecUid = "";

    @SerializedName("ext_lite_interaction_source")
    public String extLiteInteractionSource = "click_inner_push";

    @SerializedName("ext_interactive_push_type")
    public int extInteractivePushType = InteractivePushType.TYPE_DEFAULT.getType();

    public final String getAggrNoticeType() {
        return this.aggrNoticeType;
    }

    public final long getAuthorId() {
        return this.authorId;
    }

    public final Integer getAvatarStyle() {
        return this.avatarStyle;
    }

    public final long getCommentId() {
        return this.commentId;
    }

    public final String getCommentLevel() {
        return this.commentLevel;
    }

    public final long getCreateTimeToNow() {
        return this.createTimeToNow;
    }

    public final String getExtAvatarUrls() {
        return this.extAvatarUrls;
    }

    public final String getExtButtonAction() {
        return this.extButtonAction;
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

    public final String getExtTagColorSocialInteractionConfig() {
        return this.extTagColorSocialInteractionConfig;
    }

    public final Integer getExtTailType() {
        return this.extTailType;
    }

    public final String getExtTitle() {
        return this.extTitle;
    }

    public final String getFromSecUid() {
        return this.fromSecUid;
    }

    public final String getInnerCoverImageUrl() {
        return this.innerCoverImageUrl;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final InnerPushMessage getMessage() {
        return this.message;
    }

    public final String getNormalMobParams() {
        return this.normalMobParams;
    }

    public final long getNoticeId() {
        return this.noticeId;
    }

    public final String getParentCommentId() {
        return this.parentCommentId;
    }

    public final String getPushType() {
        return this.pushType;
    }

    public final long getRelatedGroupId() {
        return this.relatedGroupId;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final String getSpecNoticeType() {
        return this.specNoticeType;
    }

    public final void setAggrNoticeType(String str) {
        this.aggrNoticeType = str;
    }

    public final void setAuthorId(long j) {
        this.authorId = j;
    }

    public final void setAvatarStyle(Integer num) {
        this.avatarStyle = num;
    }

    public final void setCommentId(long j) {
        this.commentId = j;
    }

    public final void setCommentLevel(String str) {
        this.commentLevel = str;
    }

    public final void setCreateTimeToNow(long j) {
        this.createTimeToNow = j;
    }

    public final void setExtAvatarUrls(String str) {
        this.extAvatarUrls = str;
    }

    public final void setExtButtonAction(String str) {
        this.extButtonAction = str;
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

    public final void setExtTagColorSocialInteractionConfig(String str) {
        this.extTagColorSocialInteractionConfig = str;
    }

    public final void setExtTailType(Integer num) {
        this.extTailType = num;
    }

    public final void setExtTitle(String str) {
        this.extTitle = str;
    }

    public final void setFromSecUid(String str) {
        this.fromSecUid = str;
    }

    public final void setInnerCoverImageUrl(String str) {
        this.innerCoverImageUrl = str;
    }

    public final void setItemType(String str) {
        this.itemType = str;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setMediaType(int i) {
        this.mediaType = i;
    }

    public final void setMessage(InnerPushMessage innerPushMessage) {
        this.message = innerPushMessage;
    }

    public final void setNormalMobParams(String str) {
        this.normalMobParams = str;
    }

    public final void setNoticeId(long j) {
        this.noticeId = j;
    }

    public final void setParentCommentId(String str) {
        this.parentCommentId = str;
    }

    public final void setPushType(String str) {
        this.pushType = str;
    }

    public final void setRelatedGroupId(long j) {
        this.relatedGroupId = j;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public final void setSpecNoticeType(String str) {
        this.specNoticeType = str;
    }

    public final void setExtLiteInteractionSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extLiteInteractionSource = str;
    }
}

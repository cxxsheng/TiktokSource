package com.ss.android.ugc.aweme.comment.model;

import X.InterfaceC1045700dD3;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes18.dex */
public final class CommentItemList extends BaseCommentResponse implements InterfaceC1045700dD3 {

    @SerializedName("user_avatar_schema")
    public UserAvatarScheme avatarScheme;

    @SerializedName("chunk_idx")
    public Integer chunkIdx;

    @SerializedName("comment_image_feed_strategy")
    public CmtFeedLoadConfig cmtFeedLoadConfig = new CmtFeedLoadConfig(0, 5, 2, 20);

    @SerializedName("comment_effect_egg")
    public CommentEffectEgg commentEffectEgg;

    @SerializedName("comment_footer_text")
    public final String commentFooterText;

    @SerializedName("user_commented")
    public int commentStateForAaweme;

    @SerializedName("comment_surprise")
    public CommentSurprise commentSurprise;

    @SerializedName("comment_config")
    public CommentConfigStruct configStruct;

    @SerializedName("control_comment_info")
    public final CommentControlInfo controlCommentInfo;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("folded_comment_count")
    public final Integer foldedCommentCount;

    @SerializedName("function_notice")
    public CommentFunctionNotice functionNotice;

    @SerializedName("general_comment_config")
    public GeneralCommentConfig generalConfig;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("hint_bar")
    public CommentHintInfo hintBar;

    @SerializedName("hotsoon_filtered_count")
    public int hotsoonFilteredCount;

    @SerializedName("hotsoon_has_more")
    public int hotsoonHasMore;

    @SerializedName("hotsoon_text")
    public String hotsoonText;

    @SerializedName("show_friend_comment_desc")
    public boolean isShowFriendCommentDesc;

    @SerializedName("comments")
    public List<? extends Comment> items;

    @SerializedName("need_fix_total")
    public Boolean needFixTotal;

    @SerializedName("new_insert_ids")
    public String newInsertIds;

    @SerializedName("comment_guide_type")
    public final int publishGuideType;

    @SerializedName("fast_response_comment")
    public QuickComments quickComments;

    @SerializedName("reply_style")
    public int replyStyle;

    @SerializedName("comment_report_info")
    public CommentReportInfo reportInfo;

    @SerializedName("comment_common_data")
    public String serverCommentData;

    @SerializedName("session_id")
    public String sessionId;

    @SerializedName("show_management_entry_point")
    public int showManagePoint;

    @SerializedName("total")
    public long total;

    @SerializedName("translate_config")
    public TranslateConfig translateConfig;

    @SerializedName("xigua_text")
    public String xiguaText;

    @SerializedName("zero_info")
    public CommentZeroPanelInfo zeroPanelInfo;

    public final void LJZI() {
        this.functionNotice = null;
    }

    public final void LLFF() {
        this.quickComments = null;
    }

    public final void LLFFF() {
        this.replyStyle = 2;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.chunkIdx;
    }

    public final CmtFeedLoadConfig LJJLIIJ() {
        return this.cmtFeedLoadConfig;
    }

    public final CommentEffectEgg LJJLJ() {
        return this.commentEffectEgg;
    }

    public final String LJJLJLI() {
        return this.commentFooterText;
    }

    public final CommentSurprise LJJLL() {
        return this.commentSurprise;
    }

    public final CommentConfigStruct LJJZ() {
        return this.configStruct;
    }

    public final CommentControlInfo LJJZZI() {
        return this.controlCommentInfo;
    }

    public final Integer LJJZZIII() {
        return this.foldedCommentCount;
    }

    public final CommentFunctionNotice LJLI() {
        return this.functionNotice;
    }

    public final GeneralCommentConfig LJLIIL() {
        return this.generalConfig;
    }

    public final CommentHintInfo LJLIL() {
        return this.hintBar;
    }

    public final int LJLILLLLZI() {
        return this.hotsoonFilteredCount;
    }

    public final int LJLJJI() {
        return this.hotsoonHasMore;
    }

    public final String LJLJJL() {
        return this.hotsoonText;
    }

    public final Boolean LJLJJLL() {
        return this.needFixTotal;
    }

    public final String LJLJL() {
        return this.newInsertIds;
    }

    public final int LJLJLJ() {
        return this.publishGuideType;
    }

    public final QuickComments LJLJLLL() {
        return this.quickComments;
    }

    public final int LJLL() {
        return this.replyStyle;
    }

    public final CommentReportInfo LJLLI() {
        return this.reportInfo;
    }

    public final String LJLLILLLL() {
        return this.serverCommentData;
    }

    public final int LJLLJ() {
        return this.showManagePoint;
    }

    public final TranslateConfig LJLLL() {
        return this.translateConfig;
    }

    public final String LJLLLL() {
        return this.xiguaText;
    }

    public final CommentZeroPanelInfo LJLLLLLL() {
        return this.zeroPanelInfo;
    }

    public final boolean LJLZ() {
        return this.isShowFriendCommentDesc;
    }

    @Override // X.InterfaceC1045700dD3
    public final long getCursor() {
        return this.cursor;
    }

    @Override // X.InterfaceC1045700dD3
    public final List<Comment> getItems() {
        return this.items;
    }

    @Override // X.InterfaceC1045700dD3
    public final int getStatusCode() {
        return this.status_code;
    }

    @Override // X.InterfaceC1045700dD3
    public final long getTotal() {
        return this.total;
    }

    @Override // X.InterfaceC1045700dD3
    public final boolean isHasMore() {
        return this.hasMore;
    }

    public final void LL(int i) {
        this.hotsoonFilteredCount = i;
    }

    public final void LLD(int i) {
        this.hotsoonHasMore = i;
    }

    public final void LLF(String str) {
        this.hotsoonText = str;
    }

    public final void LLI(boolean z) {
        this.isShowFriendCommentDesc = z;
    }
}

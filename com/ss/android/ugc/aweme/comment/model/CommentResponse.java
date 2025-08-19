package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.Required;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.TwiceVerifyApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionInfoGetter;
import com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionPopupInfo;
import java.util.List;

/* loaded from: classes18.dex */
public class CommentResponse extends BaseCommentResponse implements FeedBlockInteractionInfoGetter {
    public static final Companion Companion = new Companion();

    @SerializedName("popup")
    public final FeedBlockInteractionPopupInfo blockInteractionPopupInfo;

    @SerializedName("can_retry_code")
    public final int canRetryCode;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    @Required
    public Comment comment;

    @SerializedName("comment_effect_egg")
    public CommentEffectEgg commentEffectEgg;

    @SerializedName("intention")
    public final CommentIntentionStruct commentIntentionStruct;

    @SerializedName("comment_surprise")
    public CommentSurprise commentSurprise;

    @SerializedName("second_verify_type")
    public final String decision_type;

    @SerializedName("user_guide_info")
    public FirstPublishGuideInfo firstPublishGuideInfo;

    @SerializedName("comment_mark")
    public final boolean isCommentMark;

    @SerializedName("is_part_see_item")
    public boolean isPartSee;

    @SerializedName("left_quota")
    public final Integer leftQuota;

    @SerializedName("lite_inspire")
    public final AwemeLiteInspireStruct liteInspireStruct;

    @SerializedName("risk_remind_info")
    public RiskRemindInfo mRiskRemindInfo;

    @SerializedName("text_music_info")
    public List<CommentTextMusic> musicInfoList;

    @SerializedName("comment_publish_retry_time_interval")
    public final Integer retryTime;

    @SerializedName("label_info")
    public String starFakeLabel;

    @SerializedName("success_toast_msg")
    public final String successToastMsg;

    @SerializedName("toast_type")
    public final Integer toastType;

    @SerializedName("tool_tip_info")
    public final ToolTipInfoStruct toolTipInfoStruct;

    @SerializedName("label_private")
    public UrlModel urlModel;

    public static final class Companion {
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.canRetryCode;
    }

    public final CommentEffectEgg LJJLIIJ() {
        return this.commentEffectEgg;
    }

    public final CommentIntentionStruct LJJLJ() {
        return this.commentIntentionStruct;
    }

    public final CommentSurprise LJJLJLI() {
        return this.commentSurprise;
    }

    public final Integer LJJLL() {
        return this.leftQuota;
    }

    public final Integer LJJZ() {
        return this.retryTime;
    }

    public final String LJJZZI() {
        return this.starFakeLabel;
    }

    public final String LJJZZIII() {
        return this.successToastMsg;
    }

    public final Integer LJLI() {
        return this.toastType;
    }

    public final ToolTipInfoStruct LJLIIL() {
        return this.toolTipInfoStruct;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionInfoGetter
    public final FeedBlockInteractionPopupInfo getPopupInfo() {
        return this.blockInteractionPopupInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker
    public final <T> T checkValid() {
        checkStatusCode();
        super.checkValid();
        return this;
    }

    public final void checkStatusCode() {
        int i = this.status_code;
        if (i != 3299) {
            if (i != 3002148) {
                if (i != 1) {
                    return;
                }
                ApiServerException apiServerException = new ApiServerException(this.status_code);
                apiServerException.setErrorMsg(this.status_msg);
                apiServerException.setResponse(this);
                throw apiServerException;
            }
            PublishRiskCheckApiServerException publishRiskCheckApiServerException = new PublishRiskCheckApiServerException();
            publishRiskCheckApiServerException.setRiskRemindInfo(this.mRiskRemindInfo);
            publishRiskCheckApiServerException.setErrorMsg(this.status_msg);
            publishRiskCheckApiServerException.setPrompt(this.prompts);
            publishRiskCheckApiServerException.setResponse(this);
            throw publishRiskCheckApiServerException;
        }
        TwiceVerifyApiServerException twiceVerifyApiServerException = new TwiceVerifyApiServerException(this.status_code);
        twiceVerifyApiServerException.setDecisionConfig(this.decision_type);
        twiceVerifyApiServerException.setErrorMsg(this.status_msg);
        twiceVerifyApiServerException.setPrompt(this.prompts);
        twiceVerifyApiServerException.setResponse(this);
        throw twiceVerifyApiServerException;
    }
}

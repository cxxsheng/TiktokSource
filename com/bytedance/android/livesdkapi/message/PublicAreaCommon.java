package com.bytedance.android.livesdkapi.message;

import X.C2520109nQ;
import X.C261490A6m;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.im.PublicAreaCommon")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class PublicAreaCommon extends FlexModelBase<IPublicAreaCommon> implements IPublicAreaCommon {
    public static long SUPPORT_PIN = 1;

    @SerializedName("im_action")
    public int actionType;

    @SerializedName("batch_refresh")
    public boolean batchRefresh;

    @SerializedName("mention_info")
    public C2520109nQ chatMentionInfo;

    @SerializedName("forbidden_profile")
    public boolean forbidProfile;

    @SerializedName("force_insertion_priority")
    public long forceInsertionPriority;

    @SerializedName("hover_info")
    public HoverInfo hoverInfo;

    @SerializedName("individual_priority")
    public int individualPriority;

    @SerializedName("individual_strategy_result")
    public Map<String, String> individualStrategyResult;

    @SerializedName("is_ai_msg")
    public boolean isAiMsg;
    public boolean isFirstAggregateHistoryMessage;
    public boolean isFirstFetchBatchMsg;
    public boolean isFirstFetchPartialBatchMsg;

    @SerializedName("is_like_comment")
    public boolean isLikeComment;

    @SerializedName("is_featured")
    public long isSelected;

    @SerializedName("light_interact_mob_params")
    public Map<String, String> lightInteractMobParams;

    @SerializedName("personalized_display_info")
    public C261490A6m personalizedDisplayInfo;

    @SerializedName("should_log_light_interact_mob")
    public boolean shouldLogLightInteractMob;

    @SerializedName("show_in_danmaku")
    public boolean showInDanmaku;

    @SerializedName("suffix_text")
    public SuffixText suffixText;

    @SerializedName("support_pin")
    public long supportPin;

    @SerializedName("tail_interact_type")
    public int tailInteractType;

    @SerializedName("tracking_params")
    public Map<String, String> trackingParams;

    @SerializedName("user_consume_in_room")
    public int userConsume;

    @SerializedName("user_label")
    public ImageModel userLabel;

    @SerializedName("user_send_gift_cnt_in_room")
    public int userSendGiftCount;

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public int getActionType() {
        return this.actionType;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public boolean getBatchRefresh() {
        return this.batchRefresh;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public C2520109nQ getChatMentionInfo() {
        return this.chatMentionInfo;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public boolean getForbidProfile() {
        return this.forbidProfile;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public HoverInfo getHoverInfo() {
        return this.hoverInfo;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public int getIndividualPriority() {
        return this.individualPriority;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public Map<String, String> getIndividualStrategyResult() {
        return this.individualStrategyResult;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public Map<String, String> getLightInteractMobParams() {
        return this.lightInteractMobParams;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public C261490A6m getPersonalizedInfo() {
        return this.personalizedDisplayInfo;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public boolean getShouldLogLightInteractMob() {
        return this.shouldLogLightInteractMob;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public SuffixText getSuffixText() {
        return this.suffixText;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public long getSupportPin() {
        return this.supportPin;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public Map<String, String> getTrackingParams() {
        return this.trackingParams;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public IImageModel getUserLabel() {
        return this.userLabel;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public boolean isAiMsg() {
        return this.isAiMsg;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public boolean isFirstAggregateHistoryMessage() {
        return this.isFirstAggregateHistoryMessage;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public boolean isFirstFetchBatchMsg() {
        return this.isFirstFetchBatchMsg;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public boolean isFirstFetchPartialBatchMsg() {
        return this.isFirstFetchPartialBatchMsg;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public boolean isLikeComment() {
        return this.isLikeComment;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public long isSelected() {
        return this.isSelected;
    }

    public PublicAreaCommon() {
        super(IPublicAreaCommon.class);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public Long getForceInsertionPriority() {
        return Long.valueOf(this.forceInsertionPriority);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public boolean getHasTailButton() {
        if (this.tailInteractType == 1) {
            return true;
        }
        return false;
    }

    public boolean canPin() {
        if (this.supportPin == SUPPORT_PIN) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public void setActionType(int i) {
        this.actionType = i;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public void setFirstAggregateHistoryMessage(boolean z) {
        this.isFirstAggregateHistoryMessage = z;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public void setFirstFetchBatchMsg(boolean z) {
        this.isFirstFetchBatchMsg = z;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public void setFirstFetchPartialBatchMsg(boolean z) {
        this.isFirstFetchPartialBatchMsg = z;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public void setForbidProfile(boolean z) {
        this.forbidProfile = z;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPublicAreaCommon
    public void setIndividualPriority(int i) {
        this.individualPriority = i;
    }
}

package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public final class CommerceChallengeTask extends BaseResponse implements Serializable {
    public static final Parcelable.Creator<CommerceChallengeTask> CREATOR = new C445510HSg(CommerceChallengeTask.class);
    public static final Companion Companion = new Companion();
    public transient boolean a;

    @SerializedName("allow_participate_time")
    public final Long allowParticipateTime;

    @SerializedName("anchor")
    public TaskAnchorInfo anchor;

    @SerializedName("commerce_challenge_task_type")
    public final String commerceChallengeTaskType;

    @SerializedName("desc")
    public String desc;

    @SerializedName("example_awemes")
    @JsonAdapter(JsonToStringAdapter.class)
    public String exampleAwemes;

    @SerializedName("external_task_id")
    public String externalTaskId;

    @SerializedName("gift_reward")
    public final String giftReward;

    @SerializedName("gift_reward_list")
    public final List<String> giftRewards;

    @SerializedName("has_lottery_gift")
    public boolean hasLotteryGift;

    @SerializedName("id")
    public String id;

    @SerializedName("in_audit")
    public final Boolean inAudit;

    @SerializedName("interaction_play_mode")
    public final Integer interactionPlayMode;

    @SerializedName("limit_count")
    public String limitCount;

    @SerializedName("live_record")
    public final LiveRecord liveRecord;

    @SerializedName("lottery_gift_schema")
    public String lotteryGiftSchema;

    @SerializedName("guidence_schema")
    public String lotteryGuideSchema;

    @SerializedName("lottery_logo")
    public String lotteryLogo;

    @SerializedName("report_schema")
    public String lotteryReportSchema;

    @SerializedName("lottery_schema")
    public String lotterySchema;

    @SerializedName("lottery_logo_hide")
    public String lotterySmallLogo;

    @SerializedName("participate_max_count")
    public final Integer maxParticipationCount;

    @SerializedName("max_reward_money")
    public String maxRewardMoney;

    @SerializedName("mentioned_users")
    public List<? extends TaskMentionedUser> mentionedUsers;

    @SerializedName("name")
    public String name;

    @SerializedName("optional_materials")
    public final List<Integer> optionalMaterials;

    @SerializedName("participate_count")
    public final Long participateCount;

    @SerializedName("product_advantages")
    public List<String> productAdvantage;

    @SerializedName("product_desc")
    public String productDesc;

    @SerializedName("product_name")
    public String productName;

    @SerializedName("product_picture")
    public String productPicture;

    @SerializedName("requirement")
    public final String requirement;

    @SerializedName("reward_desc")
    public String rewardDesc;

    @SerializedName("reward_type")
    public final Integer rewardType;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("share_reward")
    public final ShareReward shareReward;

    @SerializedName("status")
    public final Integer status;

    @SerializedName("sticker_text")
    public String stickerText;

    @SerializedName("task_button_struct")
    public final TaskButtonStruct taskButtonStruct;

    @SerializedName("task_type")
    public final Integer taskType;

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeString(this.commerceChallengeTaskType);
        parcel.writeString(this.name);
        parcel.writeString(this.desc);
        parcel.writeString(this.exampleAwemes);
        parcel.writeString(this.schema);
        parcel.writeString(this.requirement);
        if (this.rewardType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.rewardType.intValue());
        }
        parcel.writeString(this.giftReward);
        parcel.writeParcelable(this.shareReward, i);
        parcel.writeTypedList(this.mentionedUsers);
        if (this.status == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.status.intValue());
        }
        if (this.participateCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.participateCount.longValue());
        }
        if (this.allowParticipateTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.allowParticipateTime.longValue());
        }
        if (this.inAudit == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.inAudit.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeStringList(this.giftRewards);
        parcel.writeList(this.optionalMaterials);
        parcel.writeParcelable(this.anchor, i);
        if (this.maxParticipationCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.maxParticipationCount.intValue());
        }
        parcel.writeParcelable(this.liveRecord, i);
        if (this.taskType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.taskType.intValue());
        }
        parcel.writeString(this.stickerText);
        parcel.writeString(this.limitCount);
        parcel.writeString(this.maxRewardMoney);
        parcel.writeString(this.rewardDesc);
        parcel.writeString(this.externalTaskId);
        parcel.writeString(this.productName);
        parcel.writeString(this.productDesc);
        parcel.writeStringList(this.productAdvantage);
        parcel.writeString(this.productPicture);
        parcel.writeByte(this.hasLotteryGift ? (byte) 1 : (byte) 0);
        parcel.writeString(this.lotteryLogo);
        parcel.writeString(this.lotterySmallLogo);
        parcel.writeString(this.lotteryGiftSchema);
        parcel.writeString(this.lotterySchema);
        parcel.writeParcelable(this.taskButtonStruct, i);
        parcel.writeString(this.lotteryReportSchema);
        parcel.writeString(this.lotteryGuideSchema);
        if (this.interactionPlayMode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.interactionPlayMode.intValue());
        }
    }

    public final Long getAllowParticipateTime() {
        return this.allowParticipateTime;
    }

    public final TaskAnchorInfo getAnchor() {
        return this.anchor;
    }

    public final String getCommerceChallengeTaskType() {
        return this.commerceChallengeTaskType;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getExampleAwemes() {
        return this.exampleAwemes;
    }

    public final String getExternalTaskId() {
        return this.externalTaskId;
    }

    public final String getGiftReward() {
        return this.giftReward;
    }

    public final List<String> getGiftRewards() {
        return this.giftRewards;
    }

    public final boolean getHasLotteryGift() {
        return this.hasLotteryGift;
    }

    public final String getId() {
        return this.id;
    }

    public final Boolean getInAudit() {
        return this.inAudit;
    }

    public final Integer getInteractionPlayMode() {
        return this.interactionPlayMode;
    }

    public final String getLimitCount() {
        return this.limitCount;
    }

    public final LiveRecord getLiveRecord() {
        return this.liveRecord;
    }

    public final String getLotteryGiftSchema() {
        return this.lotteryGiftSchema;
    }

    public final String getLotteryGuideSchema() {
        return this.lotteryGuideSchema;
    }

    public final String getLotteryLogo() {
        return this.lotteryLogo;
    }

    public final String getLotteryReportSchema() {
        return this.lotteryReportSchema;
    }

    public final String getLotterySchema() {
        return this.lotterySchema;
    }

    public final String getLotterySmallLogo() {
        return this.lotterySmallLogo;
    }

    public final Integer getMaxParticipationCount() {
        return this.maxParticipationCount;
    }

    public final String getMaxRewardMoney() {
        return this.maxRewardMoney;
    }

    public final List<TaskMentionedUser> getMentionedUsers() {
        return this.mentionedUsers;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Integer> getOptionalMaterials() {
        return this.optionalMaterials;
    }

    public final Long getParticipateCount() {
        return this.participateCount;
    }

    public final List<String> getProductAdvantage() {
        return this.productAdvantage;
    }

    public final String getProductDesc() {
        return this.productDesc;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getProductPicture() {
        return this.productPicture;
    }

    public final String getRequirement() {
        return this.requirement;
    }

    public final String getRewardDesc() {
        return this.rewardDesc;
    }

    public final Integer getRewardType() {
        return this.rewardType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final ShareReward getShareReward() {
        return this.shareReward;
    }

    public final boolean getShouldAddAnchor() {
        return this.a;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getStickerText() {
        return this.stickerText;
    }

    public final TaskButtonStruct getTaskButtonStruct() {
        return this.taskButtonStruct;
    }

    public final Integer getTaskType() {
        return this.taskType;
    }

    public CommerceChallengeTask() {
        this.inAudit = Boolean.FALSE;
        this.a = true;
    }

    public final void setAnchor(TaskAnchorInfo taskAnchorInfo) {
        this.anchor = taskAnchorInfo;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setExampleAwemes(String str) {
        this.exampleAwemes = str;
    }

    public final void setExternalTaskId(String str) {
        this.externalTaskId = str;
    }

    public final void setHasLotteryGift(boolean z) {
        this.hasLotteryGift = z;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLimitCount(String str) {
        this.limitCount = str;
    }

    public final void setLotteryGiftSchema(String str) {
        this.lotteryGiftSchema = str;
    }

    public final void setLotteryGuideSchema(String str) {
        this.lotteryGuideSchema = str;
    }

    public final void setLotteryLogo(String str) {
        this.lotteryLogo = str;
    }

    public final void setLotteryReportSchema(String str) {
        this.lotteryReportSchema = str;
    }

    public final void setLotterySchema(String str) {
        this.lotterySchema = str;
    }

    public final void setLotterySmallLogo(String str) {
        this.lotterySmallLogo = str;
    }

    public final void setMaxRewardMoney(String str) {
        this.maxRewardMoney = str;
    }

    public final void setMentionedUsers(List<? extends TaskMentionedUser> list) {
        this.mentionedUsers = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setProductAdvantage(List<String> list) {
        this.productAdvantage = list;
    }

    public final void setProductDesc(String str) {
        this.productDesc = str;
    }

    public final void setProductName(String str) {
        this.productName = str;
    }

    public final void setProductPicture(String str) {
        this.productPicture = str;
    }

    public final void setRewardDesc(String str) {
        this.rewardDesc = str;
    }

    public final void setShouldAddAnchor(boolean z) {
        this.a = z;
    }

    public final void setStickerText(String str) {
        this.stickerText = str;
    }

    public CommerceChallengeTask(Parcel parcel) {
        boolean z;
        super(parcel);
        this.inAudit = Boolean.FALSE;
        this.a = true;
        this.id = parcel.readString();
        this.commerceChallengeTaskType = parcel.readString();
        this.name = parcel.readString();
        this.desc = parcel.readString();
        this.exampleAwemes = parcel.readString();
        this.schema = parcel.readString();
        this.requirement = parcel.readString();
        if (parcel.readByte() == 0) {
            this.rewardType = null;
        } else {
            this.rewardType = Integer.valueOf(parcel.readInt());
        }
        this.giftReward = parcel.readString();
        this.shareReward = (ShareReward) parcel.readParcelable(ShareReward.class.getClassLoader());
        this.mentionedUsers = parcel.createTypedArrayList(TaskMentionedUser.CREATOR);
        if (parcel.readByte() == 0) {
            this.status = null;
        } else {
            this.status = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.participateCount = null;
        } else {
            this.participateCount = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.allowParticipateTime = null;
        } else {
            this.allowParticipateTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.inAudit = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.inAudit = Boolean.valueOf(z);
        }
        this.giftRewards = parcel.createStringArrayList();
        this.optionalMaterials = parcel.readArrayList(CommerceChallengeTask.class.getClassLoader());
        this.anchor = (TaskAnchorInfo) parcel.readParcelable(TaskAnchorInfo.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.maxParticipationCount = null;
        } else {
            this.maxParticipationCount = Integer.valueOf(parcel.readInt());
        }
        this.liveRecord = (LiveRecord) parcel.readParcelable(LiveRecord.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.taskType = null;
        } else {
            this.taskType = Integer.valueOf(parcel.readInt());
        }
        this.stickerText = parcel.readString();
        this.limitCount = parcel.readString();
        this.maxRewardMoney = parcel.readString();
        this.rewardDesc = parcel.readString();
        this.externalTaskId = parcel.readString();
        this.productName = parcel.readString();
        this.productDesc = parcel.readString();
        this.productAdvantage = parcel.createStringArrayList();
        this.productPicture = parcel.readString();
        this.hasLotteryGift = parcel.readByte() != 0;
        this.lotteryLogo = parcel.readString();
        this.lotterySmallLogo = parcel.readString();
        this.lotteryGiftSchema = parcel.readString();
        this.lotterySchema = parcel.readString();
        this.taskButtonStruct = (TaskButtonStruct) parcel.readParcelable(TaskButtonStruct.class.getClassLoader());
        this.lotteryReportSchema = parcel.readString();
        this.lotteryGuideSchema = parcel.readString();
        if (parcel.readByte() == 0) {
            this.interactionPlayMode = null;
        } else {
            this.interactionPlayMode = Integer.valueOf(parcel.readInt());
        }
    }
}

package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.ugc.aweme.AwemeLiteButtonStruct;
import com.ss.ugc.aweme.AwemeLiteFeedFissionStruct;
import com.ss.ugc.aweme.AwemeLiteInteractionStruct;
import java.io.Serializable;

/* loaded from: classes17.dex */
public class AwemeLiteStruct implements Serializable, Cloneable, Parcelable {

    @SerializedName("aweme_lite_interaction_info")
    public AwemeLiteInteractionStruct awemeLiteInteractionInfo;

    @SerializedName("button")
    public AwemeLiteButtonStruct button;

    @SerializedName("can_done_lite_video_interaction")
    public boolean canDoneLiteVideoInteraction;

    @SerializedName("can_done_share_private_chat_task")
    public Boolean canDoneSharePrivateChatTask;

    @SerializedName("coin_tab_source")
    public String coinTabSource;

    @SerializedName("feed_fission")
    public AwemeLiteFeedFissionStruct feedFission;

    @SerializedName("has_interaction_gift_tab")
    public boolean hasInteractionGiftTab;

    @SerializedName("is_lite_comment_inspire_a")
    public int isLiteCommentInspireA;

    @SerializedName("is_lite_red_pack_item")
    public int isLiteRedPackItem;

    @SerializedName("is_lite_video_interaction_item")
    public boolean isLiteVideoInteractionItem;

    @SerializedName("is_new_challenge_task")
    public boolean isNewChallengeTask;

    @SerializedName("music_cover_button")
    public AwemeLiteButtonStruct musicCoverButton;

    @SerializedName("red_pack_user_status")
    public int redPackUserStatus;

    @SerializedName("show_coin_tab")
    public boolean showCoinTab;

    @SerializedName("show_interaction_gift_tab")
    public boolean showInteractionGiftTab;

    @SerializedName("social_libra_info")
    public String socialLibraInfo;

    @SerializedName("task_token")
    public String taskToken;
    public static final Parcelable.Creator<AwemeLiteStruct> CREATOR = new C445510HSg(AwemeLiteStruct.class);
    public static final ProtoAdapter<AwemeLiteStruct> ADAPTER = new ProtobufAwemeLiteStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeInt(this.isLiteRedPackItem);
        if (this.canDoneSharePrivateChatTask == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.canDoneSharePrivateChatTask.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeByte(this.canDoneLiteVideoInteraction ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLiteVideoInteractionItem ? (byte) 1 : (byte) 0);
        parcel.writeString(this.taskToken);
        parcel.writeInt(this.redPackUserStatus);
        parcel.writeParcelable(this.button, i);
        parcel.writeByte(this.showCoinTab ? (byte) 1 : (byte) 0);
        parcel.writeString(this.coinTabSource);
        parcel.writeString(this.socialLibraInfo);
        parcel.writeByte(this.hasInteractionGiftTab ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showInteractionGiftTab ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.musicCoverButton, i);
        parcel.writeParcelable(this.awemeLiteInteractionInfo, i);
        parcel.writeInt(this.isLiteCommentInspireA);
        parcel.writeParcelable(this.feedFission, i);
        parcel.writeByte(this.isNewChallengeTask ? (byte) 1 : (byte) 0);
    }

    public AwemeLiteStruct() {
    }

    public int getIsRedPacketVideo() {
        return this.isLiteRedPackItem;
    }

    public String getTaskToken() {
        return this.taskToken;
    }

    public boolean isCanDoneLiteVideoInteraction() {
        return this.canDoneLiteVideoInteraction;
    }

    public boolean isLiteVideoInteractionItem() {
        return this.isLiteVideoInteractionItem;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeLiteStruct{isLiteRedPackItem=");
        sb.append(this.isLiteRedPackItem);
        sb.append(", canDoneLiteVideoInteraction=");
        sb.append(this.canDoneLiteVideoInteraction);
        sb.append(", isLiteVideoInteractionItem=");
        sb.append(this.isLiteVideoInteractionItem);
        sb.append(", taskToken='");
        sb.append(this.taskToken);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCanDoneLiteVideoInteraction(boolean z) {
        this.canDoneLiteVideoInteraction = z;
    }

    public void setIsRedPacketVideo(int i) {
        this.isLiteRedPackItem = i;
    }

    public void setLiteVideoInteractionItem(boolean z) {
        this.isLiteVideoInteractionItem = z;
    }

    public void setTaskToken(String str) {
        this.taskToken = str;
    }

    public AwemeLiteStruct update(AwemeLiteStruct awemeLiteStruct) {
        AwemeLiteButtonStruct awemeLiteButtonStruct;
        if (awemeLiteStruct == null) {
            return this;
        }
        if (TextUtils.isEmpty(awemeLiteStruct.taskToken) && !TextUtils.isEmpty(this.taskToken)) {
            awemeLiteStruct.taskToken = this.taskToken;
        }
        if (awemeLiteStruct.musicCoverButton == null && (awemeLiteButtonStruct = this.musicCoverButton) != null) {
            awemeLiteStruct.musicCoverButton = awemeLiteButtonStruct;
        }
        return awemeLiteStruct;
    }

    public AwemeLiteStruct(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.isLiteRedPackItem = parcel.readInt();
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.canDoneSharePrivateChatTask = boolValueOf;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.canDoneLiteVideoInteraction = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isLiteVideoInteractionItem = z3;
        this.taskToken = parcel.readString();
        this.redPackUserStatus = parcel.readInt();
        this.button = (AwemeLiteButtonStruct) parcel.readParcelable(AwemeLiteButtonStruct.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.showCoinTab = z4;
        this.coinTabSource = parcel.readString();
        this.socialLibraInfo = parcel.readString();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.hasInteractionGiftTab = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.showInteractionGiftTab = z6;
        this.musicCoverButton = (AwemeLiteButtonStruct) parcel.readParcelable(AwemeLiteButtonStruct.class.getClassLoader());
        this.awemeLiteInteractionInfo = (AwemeLiteInteractionStruct) parcel.readParcelable(AwemeLiteInteractionStruct.class.getClassLoader());
        this.isLiteCommentInspireA = parcel.readInt();
        this.feedFission = (AwemeLiteFeedFissionStruct) parcel.readParcelable(AwemeLiteFeedFissionStruct.class.getClassLoader());
        this.isNewChallengeTask = parcel.readByte() != 0;
    }
}

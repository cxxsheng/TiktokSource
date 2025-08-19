package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.RapidRedPacketModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class RapidRedPacketModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<RapidRedPacketModel> CREATOR = new Parcelable.Creator<RapidRedPacketModel>() { // from class: X.0LLH
        @Override // android.os.Parcelable.Creator
        public final RapidRedPacketModel[] newArray(int i) {
            return new RapidRedPacketModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RapidRedPacketModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            String string = parcel.readString();
            int i3 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            float f = parcel.readFloat();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i6 = parcel.readInt();
            String string3 = parcel.readString();
            int i7 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            return new RapidRedPacketModel(i, i2, string, i3, z, i4, i5, f, z2, string2, z3, i6, string3, i7, z4, parcel.readString());
        }
    };

    @SerializedName("actual_award_num")
    public int actualAwardNum;

    @SerializedName("auto_show_red_packet")
    public boolean autoShowRedPacket;

    @SerializedName("challenge_task_key")
    public String challengeTaskKey;

    @SerializedName("coefficient")
    public float coefficient;

    @SerializedName("gold_sticker_from")
    public int goldStickerFrom;

    @SerializedName("is_next")
    public boolean isNext;

    @SerializedName("is_over_from_user")
    public boolean isOverFromUser;

    @SerializedName("is_red_pack")
    public boolean isRedPack;

    @SerializedName("limit_award_num")
    public int limitAwardNum;

    @SerializedName("limit_times")
    public int limitTimes;

    @SerializedName("minimum_award_num")
    public int minimumAwardNum;

    @SerializedName("publish_times")
    public int publishTimes;

    @SerializedName("red_packet_prop_type")
    public String redPacketPropType;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("sticker_type")
    public int stickerType;

    @SerializedName("toast")
    public String toast;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.publishTimes);
        dest.writeInt(this.limitTimes);
        dest.writeString(this.toast);
        dest.writeInt(this.actualAwardNum);
        dest.writeInt(this.isRedPack ? 1 : 0);
        dest.writeInt(this.minimumAwardNum);
        dest.writeInt(this.limitAwardNum);
        dest.writeFloat(this.coefficient);
        dest.writeInt(this.isNext ? 1 : 0);
        dest.writeString(this.stickerId);
        dest.writeInt(this.isOverFromUser ? 1 : 0);
        dest.writeInt(this.stickerType);
        dest.writeString(this.challengeTaskKey);
        dest.writeInt(this.goldStickerFrom);
        dest.writeInt(this.autoShowRedPacket ? 1 : 0);
        dest.writeString(this.redPacketPropType);
    }

    public final int getActualAwardNum() {
        return this.actualAwardNum;
    }

    public final boolean getAutoShowRedPacket() {
        return this.autoShowRedPacket;
    }

    public final String getChallengeTaskKey() {
        return this.challengeTaskKey;
    }

    public final float getCoefficient() {
        return this.coefficient;
    }

    public final int getGoldStickerFrom() {
        return this.goldStickerFrom;
    }

    public final int getLimitAwardNum() {
        return this.limitAwardNum;
    }

    public final int getLimitTimes() {
        return this.limitTimes;
    }

    public final int getMinimumAwardNum() {
        return this.minimumAwardNum;
    }

    public final int getPublishTimes() {
        return this.publishTimes;
    }

    public final String getRedPacketPropType() {
        return this.redPacketPropType;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final int getStickerType() {
        return this.stickerType;
    }

    public final String getToast() {
        return this.toast;
    }

    public final boolean isNext() {
        return this.isNext;
    }

    public final boolean isOverFromUser() {
        return this.isOverFromUser;
    }

    public final boolean isRedPack() {
        return this.isRedPack;
    }

    public RapidRedPacketModel() {
        this(0, 0, null, 0, false, 0, 0, 0.0f, false, null, false, -1, "", 0, false, null);
    }

    public final void setActualAwardNum(int i) {
        this.actualAwardNum = i;
    }

    public final void setAutoShowRedPacket(boolean z) {
        this.autoShowRedPacket = z;
    }

    public final void setCoefficient(float f) {
        this.coefficient = f;
    }

    public final void setGoldStickerFrom(int i) {
        this.goldStickerFrom = i;
    }

    public final void setLimitAwardNum(int i) {
        this.limitAwardNum = i;
    }

    public final void setLimitTimes(int i) {
        this.limitTimes = i;
    }

    public final void setMinimumAwardNum(int i) {
        this.minimumAwardNum = i;
    }

    public final void setNext(boolean z) {
        this.isNext = z;
    }

    public final void setOverFromUser(boolean z) {
        this.isOverFromUser = z;
    }

    public final void setPublishTimes(int i) {
        this.publishTimes = i;
    }

    public final void setRedPack(boolean z) {
        this.isRedPack = z;
    }

    public final void setRedPacketPropType(String str) {
        this.redPacketPropType = str;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setStickerType(int i) {
        this.stickerType = i;
    }

    public final void setToast(String str) {
        this.toast = str;
    }

    public final void setChallengeTaskKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.challengeTaskKey = str;
    }

    public RapidRedPacketModel(int i, int i2, String str, int i3, boolean z, int i4, int i5, float f, boolean z2, String str2, boolean z3, int i6, String challengeTaskKey, int i7, boolean z4, String str3) {
        Intrinsics.checkNotNullParameter(challengeTaskKey, "challengeTaskKey");
        this.publishTimes = i;
        this.limitTimes = i2;
        this.toast = str;
        this.actualAwardNum = i3;
        this.isRedPack = z;
        this.minimumAwardNum = i4;
        this.limitAwardNum = i5;
        this.coefficient = f;
        this.isNext = z2;
        this.stickerId = str2;
        this.isOverFromUser = z3;
        this.stickerType = i6;
        this.challengeTaskKey = challengeTaskKey;
        this.goldStickerFrom = i7;
        this.autoShowRedPacket = z4;
        this.redPacketPropType = str3;
    }
}

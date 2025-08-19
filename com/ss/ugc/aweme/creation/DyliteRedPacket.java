package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.DyliteRedPacket;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class DyliteRedPacket implements Parcelable, Serializable {
    public static final Parcelable.Creator<DyliteRedPacket> CREATOR = new Parcelable.Creator<DyliteRedPacket>() { // from class: X.0L8W
        @Override // android.os.Parcelable.Creator
        public final DyliteRedPacket[] newArray(int i) {
            return new DyliteRedPacket[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DyliteRedPacket createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DyliteRedPacket(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("dylite_open_album")
    public String dyliteOpenAlbum;

    @SerializedName("gold_amount")
    public String goldAmount;

    @SerializedName("is_show_red_pack_sticker")
    public String isShowRedPackSticker;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("task_key")
    public String taskKey;

    @SerializedName("task_name")
    public String taskName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.taskKey);
        dest.writeString(this.isShowRedPackSticker);
        dest.writeString(this.taskId);
        dest.writeString(this.taskName);
        dest.writeString(this.dyliteOpenAlbum);
        dest.writeString(this.goldAmount);
    }

    public final String getDyliteOpenAlbum() {
        return this.dyliteOpenAlbum;
    }

    public final String getGoldAmount() {
        return this.goldAmount;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final String isShowRedPackSticker() {
        return this.isShowRedPackSticker;
    }

    public DyliteRedPacket() {
        this(null, null, null, null, null, null);
    }

    public final void setDyliteOpenAlbum(String str) {
        this.dyliteOpenAlbum = str;
    }

    public final void setGoldAmount(String str) {
        this.goldAmount = str;
    }

    public final void setShowRedPackSticker(String str) {
        this.isShowRedPackSticker = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskKey(String str) {
        this.taskKey = str;
    }

    public final void setTaskName(String str) {
        this.taskName = str;
    }

    public DyliteRedPacket(String str, String str2, String str3, String str4, String str5, String str6) {
        this.taskKey = str;
        this.isShowRedPackSticker = str2;
        this.taskId = str3;
        this.taskName = str4;
        this.dyliteOpenAlbum = str5;
        this.goldAmount = str6;
    }
}

package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes49.dex */
public class AwemeControl implements Serializable, Parcelable {

    @SerializedName("can_comment")
    public boolean canComment;

    @SerializedName("can_forward")
    public boolean canForward;

    @SerializedName("can_share")
    public boolean canShare;

    @SerializedName("can_show_comment")
    public boolean canShowComment;

    @SerializedName("disable_collect")
    public boolean disableCollect;

    @SerializedName("disable_digg")
    public boolean disableDigg;

    @SerializedName("from_golden_house")
    public boolean fromGoldenHouse;
    public static final Parcelable.Creator<AwemeControl> CREATOR = new C445510HSg(AwemeControl.class);
    public static final ProtoAdapter<AwemeControl> ADAPTER = new ProtobufAwemeControlStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.canForward ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canShare ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.fromGoldenHouse ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canComment ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canShowComment ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableCollect ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableDigg ? (byte) 1 : (byte) 0);
    }

    public boolean canComment() {
        return this.canComment;
    }

    public boolean canForward() {
        return this.canForward;
    }

    public boolean canShare() {
        return this.canShare;
    }

    public boolean canShowComment() {
        return this.canShowComment;
    }

    public boolean fromGoldenHouse() {
        return this.fromGoldenHouse;
    }

    public AwemeControl() {
        this.canForward = true;
        this.canShare = true;
        this.canComment = true;
        this.canShowComment = true;
    }

    public void setCanComment(boolean z) {
        this.canComment = z;
    }

    public void setCanForward(boolean z) {
        this.canForward = z;
    }

    public void setCanShare(boolean z) {
        this.canShare = z;
    }

    public void setCanShowComment(boolean z) {
        this.canShowComment = z;
    }

    public void setFromGoldenHouse(boolean z) {
        this.fromGoldenHouse = z;
    }

    public AwemeControl(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.canForward = true;
        this.canShare = true;
        this.canComment = true;
        this.canShowComment = true;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.canForward = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.canShare = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.fromGoldenHouse = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.canComment = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.canShowComment = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.disableCollect = z6;
        this.disableDigg = parcel.readByte() != 0;
    }
}

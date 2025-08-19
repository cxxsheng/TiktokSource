package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class VideoMaskInfo implements Serializable, Parcelable {

    @SerializedName("cancel_mask_label")
    public String cancelMaskLabel;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("mask_type")
    public Integer maskType;

    @SerializedName("show_mask")
    public Boolean showMask;

    @SerializedName("status")
    public Integer status;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
    public static final Parcelable.Creator<VideoMaskInfo> CREATOR = new C445510HSg(VideoMaskInfo.class);
    public static final ProtoAdapter<VideoMaskInfo> ADAPTER = new ProtobufMaskStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.showMask == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.showMask.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.maskType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.maskType.intValue());
        }
        if (this.status == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.status.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeString(this.cancelMaskLabel);
    }

    public VideoMaskInfo() {
    }

    public String getCancelMaskLabel() {
        return this.cancelMaskLabel;
    }

    public String getContent() {
        return this.content;
    }

    public Integer getMaskType() {
        return this.maskType;
    }

    public Boolean getShowMask() {
        return this.showMask;
    }

    public Integer getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public VideoMaskInfo(Parcel parcel) {
        boolean z;
        if (parcel.readByte() == 0) {
            this.showMask = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.showMask = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.maskType = null;
        } else {
            this.maskType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.status = null;
        } else {
            this.status = Integer.valueOf(parcel.readInt());
        }
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.cancelMaskLabel = parcel.readString();
    }

    public VideoMaskInfo(Boolean bool, Integer num, Integer num2, String str, String str2, String str3) {
        this.showMask = bool;
        this.maskType = num;
        this.status = num2;
        this.title = str;
        this.content = str2;
        this.cancelMaskLabel = str3;
    }
}

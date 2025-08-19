package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class ComponentDisplayControl implements Serializable, Parcelable {
    public static final Parcelable.Creator<ComponentDisplayControl> CREATOR = new C445510HSg(ComponentDisplayControl.class);

    @SerializedName("is_hide_comment_area")
    public Boolean isHideCommentArea;

    @SerializedName("is_hide_comment_button")
    public Boolean isHideCommentButton;

    @SerializedName("is_strong_user_style")
    public Boolean isStrongUserStyle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.isHideCommentArea == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isHideCommentArea.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isHideCommentButton == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isHideCommentButton.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isStrongUserStyle == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isStrongUserStyle.booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public ComponentDisplayControl() {
    }

    public final Boolean isHideCommentArea() {
        return this.isHideCommentArea;
    }

    public final Boolean isHideCommentButton() {
        return this.isHideCommentButton;
    }

    public final Boolean isStrongUserStyle() {
        return this.isStrongUserStyle;
    }

    public final void setHideCommentArea(Boolean bool) {
        this.isHideCommentArea = bool;
    }

    public final void setHideCommentButton(Boolean bool) {
        this.isHideCommentButton = bool;
    }

    public final void setStrongUserStyle(Boolean bool) {
        this.isStrongUserStyle = bool;
    }

    public ComponentDisplayControl(Parcel parcel) {
        boolean z;
        boolean z2;
        if (parcel.readByte() == 0) {
            this.isHideCommentArea = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.isHideCommentArea = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.isHideCommentButton = null;
        } else {
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.isHideCommentButton = Boolean.valueOf(z2);
        }
        if (parcel.readByte() == 0) {
            this.isStrongUserStyle = null;
        } else {
            this.isStrongUserStyle = Boolean.valueOf(parcel.readByte() != 0);
        }
    }
}

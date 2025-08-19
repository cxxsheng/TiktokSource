package com.hihonor.mcs.media.datacenter.thumbmanager;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes43.dex */
public class PortraitCropRequest implements Parcelable {
    public static final Parcelable.Creator<PortraitCropRequest> CREATOR = new Parcelable.Creator() { // from class: com.hihonor.mcs.media.datacenter.thumbmanager.PortraitCropRequest.1
        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new Object[0];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new PortraitCropRequest(parcel);
        }
    };
    public String mFaceBounder;
    public String mGroupTag;
    public String mMime;
    public int mOrientation;
    public String mPath;
    public float mScaleHeight;
    public float mScaleWidth;
    public float mScaleX;
    public float mScaleY;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFaceBounder() {
        return this.mFaceBounder;
    }

    public String getGroupTag() {
        return this.mGroupTag;
    }

    public String getMime() {
        return this.mMime;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public String getPath() {
        return this.mPath;
    }

    public float getScaleHeight() {
        return this.mScaleHeight;
    }

    public float getScaleWidth() {
        return this.mScaleWidth;
    }

    public float getScaleX() {
        return this.mScaleX;
    }

    public float getScaleY() {
        return this.mScaleY;
    }

    public static class Builder {
        public String mFaceBounder;
        public String mGroupTag;
        public String mMime;
        public int mOrientation;
        public String mPath;
        public float mScaleHeight;
        public float mScaleWidth;
        public float mScaleX;
        public float mScaleY;

        public PortraitCropRequest build() {
            return new PortraitCropRequest(this);
        }

        public Builder setFaceBounder(String str) {
            this.mFaceBounder = str;
            return this;
        }

        public Builder setGroupTag(String str) {
            this.mGroupTag = str;
            return this;
        }

        public Builder setMime(String str) {
            this.mMime = str;
            return this;
        }

        public Builder setOrientation(int i) {
            this.mOrientation = i;
            return this;
        }

        public Builder setPath(String str) {
            this.mPath = str;
            return this;
        }

        public Builder setScaleHeight(float f) {
            this.mScaleHeight = f;
            return this;
        }

        public Builder setScaleWidth(float f) {
            this.mScaleWidth = f;
            return this;
        }

        public Builder setScaleX(float f) {
            this.mScaleX = f;
            return this;
        }

        public Builder setScaleY(float f) {
            this.mScaleY = f;
            return this;
        }
    }

    public PortraitCropRequest(Builder builder) {
        this.mGroupTag = builder.mGroupTag;
        this.mScaleX = builder.mScaleX;
        this.mScaleY = builder.mScaleY;
        this.mScaleWidth = builder.mScaleWidth;
        this.mScaleHeight = builder.mScaleHeight;
        this.mFaceBounder = builder.mFaceBounder;
        this.mPath = builder.mPath;
        this.mMime = builder.mMime;
        this.mOrientation = builder.mOrientation;
    }

    public PortraitCropRequest(Parcel parcel) {
        if (parcel == null) {
            return;
        }
        this.mGroupTag = parcel.readString();
        this.mScaleX = parcel.readFloat();
        this.mScaleY = parcel.readFloat();
        this.mScaleWidth = parcel.readFloat();
        this.mScaleHeight = parcel.readFloat();
        this.mFaceBounder = parcel.readString();
        this.mPath = parcel.readString();
        this.mMime = parcel.readString();
        this.mOrientation = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            parcel.writeString(this.mGroupTag);
            parcel.writeFloat(this.mScaleX);
            parcel.writeFloat(this.mScaleY);
            parcel.writeFloat(this.mScaleWidth);
            parcel.writeFloat(this.mScaleHeight);
            parcel.writeString(this.mFaceBounder);
            parcel.writeString(this.mPath);
            parcel.writeString(this.mMime);
            parcel.writeInt(this.mOrientation);
        }
    }
}

package com.ss.android.vesdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEDisplaySettings;
import java.util.Objects;

/* loaded from: classes30.dex */
public class VEDisplaySettings implements Parcelable {
    public static final Parcelable.Creator<VEDisplaySettings> CREATOR = new Parcelable.Creator<VEDisplaySettings>() { // from class: X.0vrN
        @Override // android.os.Parcelable.Creator
        public final VEDisplaySettings[] newArray(int i) {
            return new VEDisplaySettings[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEDisplaySettings createFromParcel(Parcel parcel) {
            return new VEDisplaySettings(parcel);
        }
    };
    public long mBgColor;
    public VESize mCamOutSize;
    public VESize mCanvasSize;
    public float mDisplayRatio;
    public VEPreviewRadio mDisplayRatioMode;
    public int mDisplayRotation;
    public VEDisPlayEffect mEffect;
    public float mEffectIntensity;
    public int mEffectRotation;
    public VEDisplayFitMode mFitMode;
    public boolean mFlipX;
    public boolean mFlipY;
    public boolean mForceAdaptSurfaceSize;
    public VESize mLayoutSize;
    public VESize mRenderSize;
    public int mRotation;
    public int mTranslateX;
    public int mTranslateY;

    /* loaded from: classes9.dex */
    public enum VEDisPlayEffect {
        NONE,
        GAUSSIAN_BLUR
    }

    public enum VEDisplayFitMode {
        SCALE_MODE_CENTER_CROP,
        SCALE_MODE_CENTER_INSIDE,
        SCALE_MODE_FIT_FULL,
        SCALE_MODE_USER_DEF
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static final class Builder {
        public final VEDisplaySettings mVEPreviewRaidoSettings;

        public VEDisplaySettings build() {
            return this.mVEPreviewRaidoSettings;
        }

        public Builder() {
            this.mVEPreviewRaidoSettings = new VEDisplaySettings();
        }

        public Builder(VEDisplaySettings vEDisplaySettings) {
            this.mVEPreviewRaidoSettings = vEDisplaySettings;
        }

        public Builder setBackgroundColor(long j) {
            this.mVEPreviewRaidoSettings.mBgColor = j;
            return this;
        }

        public Builder setCamOutSize(VESize vESize) {
            this.mVEPreviewRaidoSettings.mCamOutSize = vESize;
            return this;
        }

        public Builder setCanvasSize(VESize vESize) {
            this.mVEPreviewRaidoSettings.mCanvasSize = vESize;
            return this;
        }

        public Builder setDisplayEffect(VEDisPlayEffect vEDisPlayEffect) {
            this.mVEPreviewRaidoSettings.mEffect = vEDisPlayEffect;
            return this;
        }

        public Builder setDisplayEffectIntensity(float f) {
            this.mVEPreviewRaidoSettings.mEffectIntensity = f;
            return this;
        }

        public Builder setDisplayLayoutSize(VESize vESize) {
            this.mVEPreviewRaidoSettings.mLayoutSize = vESize;
            return this;
        }

        public Builder setDisplayRatio(float f) {
            this.mVEPreviewRaidoSettings.mDisplayRatio = f;
            return this;
        }

        public Builder setDisplayRatioMode(VEPreviewRadio vEPreviewRadio) {
            this.mVEPreviewRaidoSettings.mDisplayRatioMode = vEPreviewRadio;
            return this;
        }

        public Builder setDisplayRotation(int i) {
            this.mVEPreviewRaidoSettings.mDisplayRotation = i;
            return this;
        }

        public Builder setEffectRotation(int i) {
            this.mVEPreviewRaidoSettings.mEffectRotation = i;
            return this;
        }

        public Builder setFitMode(VEDisplayFitMode vEDisplayFitMode) {
            this.mVEPreviewRaidoSettings.mFitMode = vEDisplayFitMode;
            return this;
        }

        public Builder setFlipX(boolean z) {
            this.mVEPreviewRaidoSettings.mFlipX = z;
            return this;
        }

        public Builder setFlipY(boolean z) {
            this.mVEPreviewRaidoSettings.mFlipY = z;
            return this;
        }

        public Builder setForceAdaptSurfaceSize(boolean z) {
            this.mVEPreviewRaidoSettings.mForceAdaptSurfaceSize = z;
            return this;
        }

        public Builder setRenderSize(VESize vESize) {
            this.mVEPreviewRaidoSettings.mRenderSize = vESize;
            return this;
        }

        public Builder setRotation(int i) {
            this.mVEPreviewRaidoSettings.mRotation = i;
            return this;
        }

        public Builder setTranslateX(int i) {
            this.mVEPreviewRaidoSettings.mTranslateX = i;
            return this;
        }

        public Builder setTranslateY(int i) {
            this.mVEPreviewRaidoSettings.mTranslateY = i;
            return this;
        }
    }

    public long getBackgroundColor() {
        return this.mBgColor;
    }

    public VESize getCamOutSize() {
        return this.mCamOutSize;
    }

    public VESize getCanvasSize() {
        return this.mCanvasSize;
    }

    public VEDisPlayEffect getDisplayEffect() {
        return this.mEffect;
    }

    public float getDisplayRatio() {
        return this.mDisplayRatio;
    }

    public VEPreviewRadio getDisplayRatioMode() {
        return this.mDisplayRatioMode;
    }

    public int getDisplayRotation() {
        return this.mDisplayRotation;
    }

    public float getEffectIntensity() {
        return this.mEffectIntensity;
    }

    public int getEffectRotation() {
        return this.mEffectRotation;
    }

    public VEDisplayFitMode getFitMode() {
        return this.mFitMode;
    }

    public boolean getFlipX() {
        return this.mFlipX;
    }

    public boolean getFlipY() {
        return this.mFlipY;
    }

    public VESize getLayoutSize() {
        return this.mLayoutSize;
    }

    public VESize getRenderSize() {
        return this.mRenderSize;
    }

    public int getRotation() {
        return this.mRotation;
    }

    public int getTranslateX() {
        return this.mTranslateX;
    }

    public int getTranslateY() {
        return this.mTranslateY;
    }

    public boolean isForceAdaptSurfaceSize() {
        return this.mForceAdaptSurfaceSize;
    }

    public VEDisplaySettings() {
        this.mFitMode = VEDisplayFitMode.SCALE_MODE_CENTER_INSIDE;
        this.mLayoutSize = new VESize(0, 0);
        this.mCamOutSize = new VESize(0, 0);
        this.mForceAdaptSurfaceSize = false;
        this.mCanvasSize = new VESize(0, 0);
        this.mEffect = VEDisPlayEffect.NONE;
        this.mEffectIntensity = 0.0f;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mTranslateX), Integer.valueOf(this.mTranslateY), Boolean.valueOf(this.mFlipX), Boolean.valueOf(this.mFlipY), this.mFitMode, Integer.valueOf(this.mRotation), Integer.valueOf(this.mEffectRotation), Integer.valueOf(this.mDisplayRotation), Long.valueOf(this.mBgColor), Float.valueOf(this.mDisplayRatio), this.mDisplayRatioMode, this.mRenderSize, this.mLayoutSize, this.mCamOutSize, Boolean.valueOf(this.mForceAdaptSurfaceSize), this.mEffect, Float.valueOf(this.mEffectIntensity));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEDisplaySettings{mTranslateX=");
        sb.append(this.mTranslateX);
        sb.append(", mTranslateY=");
        sb.append(this.mTranslateY);
        sb.append(", mFlipX=");
        sb.append(this.mFlipX);
        sb.append(", mFlipY=");
        sb.append(this.mFlipY);
        sb.append(", mFitMode=");
        sb.append(this.mFitMode);
        sb.append(", mRotation=");
        sb.append(this.mRotation);
        sb.append(", mBgColor=");
        sb.append(this.mBgColor);
        sb.append(", mDisplayRatio=");
        sb.append(this.mDisplayRatio);
        sb.append(", mDisplayRatioMode=");
        sb.append(this.mDisplayRatioMode);
        sb.append(", mRenderSize=");
        sb.append(this.mRenderSize);
        sb.append(", mLayoutSize=");
        sb.append(this.mLayoutSize);
        sb.append(", mEffect=");
        sb.append(this.mEffect);
        sb.append(", mEffectIntensity=");
        sb.append(this.mEffectIntensity);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEDisplaySettings(Parcel parcel) {
        VEDisplayFitMode vEDisplayFitMode;
        this.mFitMode = VEDisplayFitMode.SCALE_MODE_CENTER_INSIDE;
        this.mLayoutSize = new VESize(0, 0);
        this.mCamOutSize = new VESize(0, 0);
        this.mForceAdaptSurfaceSize = false;
        this.mCanvasSize = new VESize(0, 0);
        this.mEffect = VEDisPlayEffect.NONE;
        this.mEffectIntensity = 0.0f;
        this.mTranslateX = parcel.readInt();
        this.mTranslateY = parcel.readInt();
        this.mFlipX = parcel.readBoolean();
        this.mFlipY = parcel.readBoolean();
        int i = parcel.readInt();
        if (i == -1) {
            vEDisplayFitMode = null;
        } else {
            vEDisplayFitMode = VEDisplayFitMode.values()[i];
        }
        this.mFitMode = vEDisplayFitMode;
        this.mRotation = parcel.readInt();
        this.mEffectRotation = parcel.readInt();
        this.mDisplayRotation = parcel.readInt();
        this.mBgColor = parcel.readInt();
        this.mDisplayRatio = parcel.readFloat();
        int i2 = parcel.readInt();
        this.mDisplayRatioMode = i2 != -1 ? VEPreviewRadio.values()[i2] : null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VEDisplaySettings vEDisplaySettings = (VEDisplaySettings) obj;
        if (this.mTranslateX == vEDisplaySettings.mTranslateX && this.mTranslateY == vEDisplaySettings.mTranslateY && this.mFlipX == vEDisplaySettings.mFlipX && this.mFlipY == vEDisplaySettings.mFlipY && this.mRotation == vEDisplaySettings.mRotation && this.mEffectRotation == vEDisplaySettings.mEffectRotation && this.mDisplayRotation == vEDisplaySettings.mDisplayRotation && this.mBgColor == vEDisplaySettings.mBgColor && Float.compare(vEDisplaySettings.mDisplayRatio, this.mDisplayRatio) == 0 && this.mForceAdaptSurfaceSize == vEDisplaySettings.mForceAdaptSurfaceSize && Float.compare(vEDisplaySettings.mEffectIntensity, this.mEffectIntensity) == 0 && this.mFitMode == vEDisplaySettings.mFitMode && this.mDisplayRatioMode == vEDisplaySettings.mDisplayRatioMode && this.mRenderSize.equals(vEDisplaySettings.mRenderSize) && this.mLayoutSize.equals(vEDisplaySettings.mLayoutSize) && this.mCamOutSize.equals(vEDisplaySettings.mCamOutSize) && this.mEffect == vEDisplaySettings.mEffect) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iOrdinal;
        parcel.writeInt(this.mTranslateX);
        parcel.writeInt(this.mTranslateY);
        parcel.writeBoolean(this.mFlipX);
        parcel.writeBoolean(this.mFlipY);
        VEDisplayFitMode vEDisplayFitMode = this.mFitMode;
        int iOrdinal2 = -1;
        if (vEDisplayFitMode == null) {
            iOrdinal = -1;
        } else {
            iOrdinal = vEDisplayFitMode.ordinal();
        }
        parcel.writeInt(iOrdinal);
        parcel.writeInt(this.mRotation);
        parcel.writeInt(this.mEffectRotation);
        parcel.writeInt(this.mDisplayRotation);
        parcel.writeLong(this.mBgColor);
        parcel.writeFloat(this.mDisplayRatio);
        VEPreviewRadio vEPreviewRadio = this.mDisplayRatioMode;
        if (vEPreviewRadio != null) {
            iOrdinal2 = vEPreviewRadio.ordinal();
        }
        parcel.writeInt(iOrdinal2);
    }
}

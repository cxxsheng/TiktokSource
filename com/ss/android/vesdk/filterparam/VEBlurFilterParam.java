package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.filterparam.VEBlurFilterParam;

/* loaded from: classes30.dex */
public class VEBlurFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEBlurFilterParam> CREATOR = new Parcelable.Creator<VEBlurFilterParam>() { // from class: X.0vhw
        @Override // android.os.Parcelable.Creator
        public final VEBlurFilterParam[] newArray(int i) {
            return new VEBlurFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEBlurFilterParam createFromParcel(Parcel parcel) {
            return new VEBlurFilterParam(parcel);
        }
    };
    public boolean dynamicIntensity;
    public int height;
    public float intensity;
    public float intensityStep;
    public int lastFacing;
    public float maxIntensity;
    public float minIntensity;
    public boolean usedByEffectBin;
    public int width;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEBlurFilterParam() {
        this.lastFacing = -1;
        this.height = -1;
        this.width = -1;
        this.filterName = "ve_blur";
        this.filterType = 31;
        this.filterDurationType = 1;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setFloat("intensity", this.intensity);
        bundle.setInt("lastFacing", this.lastFacing);
        bundle.setInt("blurHeight", this.height);
        bundle.setInt("blurWidth", this.width);
        bundle.setBool("usedByEffectBin", this.usedByEffectBin);
        bundle.setBool("dynamicIntensity", this.dynamicIntensity);
        bundle.setFloat("minIntensity", this.minIntensity);
        bundle.setFloat("maxIntensity", this.maxIntensity);
        bundle.setFloat("intensityStep", this.intensityStep);
        return bundle;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBlurFilterParam{intensity=");
        sb.append(this.intensity);
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append("usedByEffectBin=");
        sb.append(this.usedByEffectBin);
        sb.append("dynamicIntensity=");
        sb.append(this.dynamicIntensity);
        sb.append("minIntensity=");
        sb.append(this.minIntensity);
        sb.append("maxIntensity=");
        sb.append(this.maxIntensity);
        sb.append("intensityStep=");
        sb.append(this.intensityStep);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEBlurFilterParam(Parcel parcel) {
        super(parcel);
        this.lastFacing = -1;
        this.height = -1;
        this.width = -1;
        this.intensity = parcel.readFloat();
    }

    public void init(int i) {
        this.intensity = 0.0f;
        this.lastFacing = i;
        this.height = 0;
        this.width = 0;
        this.usedByEffectBin = true;
        this.dynamicIntensity = false;
        this.intensityStep = 0.0f;
        this.maxIntensity = 0.0f;
        this.minIntensity = 0.0f;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.intensity);
    }

    public void init(float f, int i) {
        this.intensity = f;
        this.lastFacing = i;
        this.height = 0;
        this.width = 0;
        this.usedByEffectBin = true;
        this.dynamicIntensity = false;
        this.intensityStep = 0.0f;
        this.maxIntensity = 0.0f;
        this.minIntensity = 0.0f;
    }

    public void init(int i, float f, float f2, float f3) {
        this.intensity = 0.0f;
        this.lastFacing = i;
        this.height = 0;
        this.width = 0;
        this.usedByEffectBin = true;
        this.dynamicIntensity = true;
        this.minIntensity = f;
        this.maxIntensity = Math.max(f2, f);
        this.intensityStep = Math.max(f3, 0.0f);
    }

    public void init(float f, int i, int i2, int i3) {
        this.intensity = f;
        this.lastFacing = i;
        this.height = i2;
        this.width = i3;
        this.usedByEffectBin = false;
        this.dynamicIntensity = false;
        this.intensityStep = 0.0f;
        this.maxIntensity = 0.0f;
        this.minIntensity = 0.0f;
    }
}

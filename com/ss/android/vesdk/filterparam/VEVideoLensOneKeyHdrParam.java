package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public class VEVideoLensOneKeyHdrParam extends VEBaseFilterParam {
    public int asf_mode;
    public int hdr_mode;
    public String kernel_path;
    public String model_path;
    public int power_level = 3;
    public int scene_case = 20001;
    public int disable_denoise = 1;

    public VEVideoLensOneKeyHdrParam() {
        this.filterName = "lens one key hdr";
        this.filterType = 35;
        this.filterDurationType = 1;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEVideoAjustmentFilterParam{, model_path=");
        sb.append(this.model_path);
        sb.append(", kernel_path=");
        sb.append(this.kernel_path);
        sb.append(", power_level=");
        sb.append(this.power_level);
        sb.append(", scene_case=");
        sb.append(this.scene_case);
        sb.append(", disable_denoise=");
        sb.append(this.disable_denoise);
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }
}

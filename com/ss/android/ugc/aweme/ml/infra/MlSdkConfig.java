package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes36.dex */
public final class MlSdkConfig implements Parcelable {
    public static final Parcelable.Creator<MlSdkConfig> CREATOR = new C445510HSg(MlSdkConfig.class);

    @SerializedName("extra_package_list")
    public List<String> extraPackageUrlList;

    @SerializedName("out_type")
    public String outType;

    @SerializedName("package")
    public String packageUrl;

    @SerializedName("wait_load_model_ms")
    public long waitLoadModelMs;

    @Deprecated(message = "")
    public static /* synthetic */ void getExtraPackageUrlList$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.packageUrl);
        parcel.writeLong(this.waitLoadModelMs);
        parcel.writeString(this.outType);
        parcel.writeStringList(this.extraPackageUrlList);
    }

    public final List<String> getExtraPackageUrlList() {
        return this.extraPackageUrlList;
    }

    public final String getOutType() {
        return this.outType;
    }

    public final String getPackageUrl() {
        return this.packageUrl;
    }

    public final long getWaitLoadModelMs() {
        return this.waitLoadModelMs;
    }

    public MlSdkConfig() {
        this.waitLoadModelMs = -1L;
    }

    public String toString() {
        return super.toString();
    }

    public final void setExtraPackageUrlList(List<String> list) {
        this.extraPackageUrlList = list;
    }

    public final void setOutType(String str) {
        this.outType = str;
    }

    public final void setPackageUrl(String str) {
        this.packageUrl = str;
    }

    public final void setWaitLoadModelMs(long j) {
        this.waitLoadModelMs = j;
    }

    public MlSdkConfig(Parcel parcel) {
        this.waitLoadModelMs = -1L;
        this.packageUrl = parcel.readString();
        this.waitLoadModelMs = parcel.readLong();
        this.outType = parcel.readString();
        this.extraPackageUrlList = parcel.createStringArrayList();
    }
}

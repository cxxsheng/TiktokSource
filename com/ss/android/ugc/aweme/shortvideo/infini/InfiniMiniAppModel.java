package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniMiniAppModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniMiniAppModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniMiniAppModel> CREATOR = new Parcelable.Creator<InfiniMiniAppModel>() { // from class: X.0TJm
        @Override // android.os.Parcelable.Creator
        public final InfiniMiniAppModel[] newArray(int i) {
            return new InfiniMiniAppModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniMiniAppModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniMiniAppModel((MicroAppModel) parcel.readSerializable(), (AVMusic) parcel.readSerializable(), parcel.readInt(), (OpenPlatformMicroAppExtraInfo) parcel.readSerializable());
        }
    };
    public OpenPlatformMicroAppExtraInfo microAppExtraInfo;
    public MicroAppModel microAppModel;
    public AVMusic miniAppShareBgm;
    public int miniAppShareBgmStatusCode;

    public final InfiniMiniAppModel copy(MicroAppModel microAppModel, AVMusic aVMusic, int i, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo) {
        return new InfiniMiniAppModel(microAppModel, aVMusic, i, openPlatformMicroAppExtraInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniMiniAppModel)) {
            return false;
        }
        InfiniMiniAppModel infiniMiniAppModel = (InfiniMiniAppModel) obj;
        return Intrinsics.areEqual(this.microAppModel, infiniMiniAppModel.microAppModel) && Intrinsics.areEqual(this.miniAppShareBgm, infiniMiniAppModel.miniAppShareBgm) && this.miniAppShareBgmStatusCode == infiniMiniAppModel.miniAppShareBgmStatusCode && Intrinsics.areEqual(this.microAppExtraInfo, infiniMiniAppModel.microAppExtraInfo);
    }

    public int hashCode() {
        MicroAppModel microAppModel = this.microAppModel;
        int iHashCode = (microAppModel == null ? 0 : microAppModel.hashCode()) * 31;
        AVMusic aVMusic = this.miniAppShareBgm;
        int iHashCode2 = (((iHashCode + (aVMusic == null ? 0 : aVMusic.hashCode())) * 31) + this.miniAppShareBgmStatusCode) * 31;
        OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo = this.microAppExtraInfo;
        return iHashCode2 + (openPlatformMicroAppExtraInfo != null ? openPlatformMicroAppExtraInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniMiniAppModel(microAppModel=");
        sb.append(this.microAppModel);
        sb.append(", miniAppShareBgm=");
        sb.append(this.miniAppShareBgm);
        sb.append(", miniAppShareBgmStatusCode=");
        sb.append(this.miniAppShareBgmStatusCode);
        sb.append(", microAppExtraInfo=");
        sb.append(this.microAppExtraInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.microAppModel);
        dest.writeSerializable(this.miniAppShareBgm);
        dest.writeInt(this.miniAppShareBgmStatusCode);
        dest.writeSerializable(this.microAppExtraInfo);
    }

    public final OpenPlatformMicroAppExtraInfo getMicroAppExtraInfo() {
        return this.microAppExtraInfo;
    }

    public final MicroAppModel getMicroAppModel() {
        return this.microAppModel;
    }

    public final AVMusic getMiniAppShareBgm() {
        return this.miniAppShareBgm;
    }

    public final int getMiniAppShareBgmStatusCode() {
        return this.miniAppShareBgmStatusCode;
    }

    public InfiniMiniAppModel() {
        this(null, null, 0, null);
    }

    public final void setMicroAppExtraInfo(OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo) {
        this.microAppExtraInfo = openPlatformMicroAppExtraInfo;
    }

    public final void setMicroAppModel(MicroAppModel microAppModel) {
        this.microAppModel = microAppModel;
    }

    public final void setMiniAppShareBgm(AVMusic aVMusic) {
        this.miniAppShareBgm = aVMusic;
    }

    public final void setMiniAppShareBgmStatusCode(int i) {
        this.miniAppShareBgmStatusCode = i;
    }

    public InfiniMiniAppModel(MicroAppModel microAppModel, AVMusic aVMusic, int i, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo) {
        this.microAppModel = microAppModel;
        this.miniAppShareBgm = aVMusic;
        this.miniAppShareBgmStatusCode = i;
        this.microAppExtraInfo = openPlatformMicroAppExtraInfo;
    }
}

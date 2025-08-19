package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class TransformInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TransformInfo> CREATOR = new C445510HSg(TransformInfo.class);

    @SerializedName("download")
    public final DownloadInfo downloadInfo;

    @SerializedName("land_page")
    public final ButtonInfo landPageInfo;

    @SerializedName("replay")
    public final ButtonInfo replayInfo;

    public final TransformInfo copy(ButtonInfo buttonInfo, DownloadInfo downloadInfo, ButtonInfo buttonInfo2) {
        return new TransformInfo(buttonInfo, downloadInfo, buttonInfo2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformInfo)) {
            return false;
        }
        TransformInfo transformInfo = (TransformInfo) obj;
        return Intrinsics.areEqual(this.landPageInfo, transformInfo.landPageInfo) && Intrinsics.areEqual(this.downloadInfo, transformInfo.downloadInfo) && Intrinsics.areEqual(this.replayInfo, transformInfo.replayInfo);
    }

    public int hashCode() {
        ButtonInfo buttonInfo = this.landPageInfo;
        int iHashCode = (buttonInfo == null ? 0 : buttonInfo.hashCode()) * 31;
        DownloadInfo downloadInfo = this.downloadInfo;
        int iHashCode2 = (iHashCode + (downloadInfo == null ? 0 : downloadInfo.hashCode())) * 31;
        ButtonInfo buttonInfo2 = this.replayInfo;
        return iHashCode2 + (buttonInfo2 != null ? buttonInfo2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransformInfo(landPageInfo=");
        sb.append(this.landPageInfo);
        sb.append(", downloadInfo=");
        sb.append(this.downloadInfo);
        sb.append(", replayInfo=");
        sb.append(this.replayInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.landPageInfo, i);
        parcel.writeParcelable(this.downloadInfo, i);
        parcel.writeParcelable(this.replayInfo, i);
    }

    public final DownloadInfo getDownloadInfo() {
        return this.downloadInfo;
    }

    public final ButtonInfo getLandPageInfo() {
        return this.landPageInfo;
    }

    public final ButtonInfo getReplayInfo() {
        return this.replayInfo;
    }

    public TransformInfo() {
        this(null, null, null);
    }

    public TransformInfo(Parcel parcel) {
        this(null, null, null);
        this.landPageInfo = (ButtonInfo) parcel.readParcelable(ButtonInfo.class.getClassLoader());
        this.downloadInfo = (DownloadInfo) parcel.readParcelable(DownloadInfo.class.getClassLoader());
        this.replayInfo = (ButtonInfo) parcel.readParcelable(ButtonInfo.class.getClassLoader());
    }

    public TransformInfo(ButtonInfo buttonInfo, DownloadInfo downloadInfo, ButtonInfo buttonInfo2) {
        this.landPageInfo = buttonInfo;
        this.downloadInfo = downloadInfo;
        this.replayInfo = buttonInfo2;
    }
}

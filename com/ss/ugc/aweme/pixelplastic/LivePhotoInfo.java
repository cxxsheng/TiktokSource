package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.pixelplastic.ChangeLiveModeResult;
import com.ss.ugc.aweme.pixelplastic.LivePhotoInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LivePhotoInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<LivePhotoInfo> CREATOR = new Parcelable.Creator<LivePhotoInfo>() { // from class: X.0QPy
        @Override // android.os.Parcelable.Creator
        public final LivePhotoInfo[] newArray(int i) {
            return new LivePhotoInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LivePhotoInfo createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new LivePhotoInfo(j, z, ChangeLiveModeResult.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
        }
    };
    public final ChangeLiveModeResult changeLiveModeResult;
    public boolean isLiveMode;
    public String livePhotoStaticPath;
    public final String livePhotoVideoPath;
    public final long videoDuration;

    public final LivePhotoInfo copy(long j, boolean z, ChangeLiveModeResult changeLiveModeResult, String str, String str2) {
        Intrinsics.checkNotNullParameter(changeLiveModeResult, "changeLiveModeResult");
        return new LivePhotoInfo(j, z, changeLiveModeResult, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LivePhotoInfo)) {
            return false;
        }
        LivePhotoInfo livePhotoInfo = (LivePhotoInfo) obj;
        return this.videoDuration == livePhotoInfo.videoDuration && this.isLiveMode == livePhotoInfo.isLiveMode && Intrinsics.areEqual(this.changeLiveModeResult, livePhotoInfo.changeLiveModeResult) && Intrinsics.areEqual(this.livePhotoStaticPath, livePhotoInfo.livePhotoStaticPath) && Intrinsics.areEqual(this.livePhotoVideoPath, livePhotoInfo.livePhotoVideoPath);
    }

    public int hashCode() {
        long j = this.videoDuration;
        int iHashCode = ((((((int) (j ^ (j >>> 32))) * 31) + (this.isLiveMode ? 1231 : 1237)) * 31) + this.changeLiveModeResult.hashCode()) * 31;
        String str = this.livePhotoStaticPath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.livePhotoVideoPath;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePhotoInfo(videoDuration=");
        sb.append(this.videoDuration);
        sb.append(", isLiveMode=");
        sb.append(this.isLiveMode);
        sb.append(", changeLiveModeResult=");
        sb.append(this.changeLiveModeResult);
        sb.append(", livePhotoStaticPath=");
        sb.append(this.livePhotoStaticPath);
        sb.append(", livePhotoVideoPath=");
        sb.append(this.livePhotoVideoPath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.videoDuration);
        dest.writeInt(this.isLiveMode ? 1 : 0);
        this.changeLiveModeResult.writeToParcel(dest, i);
        dest.writeString(this.livePhotoStaticPath);
        dest.writeString(this.livePhotoVideoPath);
    }

    public final ChangeLiveModeResult getChangeLiveModeResult() {
        return this.changeLiveModeResult;
    }

    public final String getLivePhotoStaticPath() {
        return this.livePhotoStaticPath;
    }

    public final String getLivePhotoVideoPath() {
        return this.livePhotoVideoPath;
    }

    public final long getVideoDuration() {
        return this.videoDuration;
    }

    public final boolean isLiveMode() {
        return this.isLiveMode;
    }

    public LivePhotoInfo() {
        this(0L, false, new ChangeLiveModeResult(true, null), null, null);
    }

    public final void setLiveMode(boolean z) {
        this.isLiveMode = z;
    }

    public final void setLivePhotoStaticPath(String str) {
        this.livePhotoStaticPath = str;
    }

    public LivePhotoInfo(long j, boolean z, ChangeLiveModeResult changeLiveModeResult, String str, String str2) {
        Intrinsics.checkNotNullParameter(changeLiveModeResult, "changeLiveModeResult");
        this.videoDuration = j;
        this.isLiveMode = z;
        this.changeLiveModeResult = changeLiveModeResult;
        this.livePhotoStaticPath = str;
        this.livePhotoVideoPath = str2;
    }
}

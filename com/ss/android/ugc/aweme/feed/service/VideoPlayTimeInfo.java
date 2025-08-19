package com.ss.android.ugc.aweme.feed.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.VideoPlayTimeInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VideoPlayTimeInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoPlayTimeInfo> CREATOR = new Parcelable.Creator<VideoPlayTimeInfo>() { // from class: X.0Fkz
        @Override // android.os.Parcelable.Creator
        public final VideoPlayTimeInfo[] newArray(int i) {
            return new VideoPlayTimeInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoPlayTimeInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoPlayTimeInfo((Aweme) parcel.readSerializable(), parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }
    };
    public final Aweme aweme;
    public final String eventType;
    public final String from;
    public final int pageType;
    public final long playTime;
    public final String scene;

    public final VideoPlayTimeInfo copy(Aweme aweme, long j, String str, int i, String str2, String str3) {
        return new VideoPlayTimeInfo(aweme, j, str, i, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoPlayTimeInfo)) {
            return false;
        }
        VideoPlayTimeInfo videoPlayTimeInfo = (VideoPlayTimeInfo) obj;
        return Intrinsics.areEqual(this.aweme, videoPlayTimeInfo.aweme) && this.playTime == videoPlayTimeInfo.playTime && Intrinsics.areEqual(this.eventType, videoPlayTimeInfo.eventType) && this.pageType == videoPlayTimeInfo.pageType && Intrinsics.areEqual(this.from, videoPlayTimeInfo.from) && Intrinsics.areEqual(this.scene, videoPlayTimeInfo.scene);
    }

    public int hashCode() {
        Aweme aweme = this.aweme;
        int iHashCode = aweme == null ? 0 : aweme.hashCode();
        long j = this.playTime;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.eventType;
        int iHashCode2 = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.pageType) * 31;
        String str2 = this.from;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scene;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.aweme);
        dest.writeLong(this.playTime);
        dest.writeString(this.eventType);
        dest.writeInt(this.pageType);
        dest.writeString(this.from);
        dest.writeString(this.scene);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getFrom() {
        return this.from;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final long getPlayTime() {
        return this.playTime;
    }

    public final String getScene() {
        return this.scene;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPlayTimeInfo(playTime=");
        sb.append(this.playTime);
        sb.append(", eventType=");
        sb.append(this.eventType);
        sb.append(", pageType=");
        sb.append(this.pageType);
        sb.append(", from=");
        sb.append(this.from);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public VideoPlayTimeInfo(Aweme aweme, long j, String str, int i, String str2, String str3) {
        this.aweme = aweme;
        this.playTime = j;
        this.eventType = str;
        this.pageType = i;
        this.from = str2;
        this.scene = str3;
    }
}

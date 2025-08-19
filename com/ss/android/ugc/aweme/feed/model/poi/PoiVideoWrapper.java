package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiVideoWrapper implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiVideoWrapper> CREATOR = new C445510HSg(PoiVideoWrapper.class);

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Video video;

    public final PoiVideoWrapper copy(Video video) {
        return new PoiVideoWrapper(video);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiVideoWrapper) && Intrinsics.areEqual(this.video, ((PoiVideoWrapper) obj).video);
    }

    public int hashCode() {
        Video video = this.video;
        if (video == null) {
            return 0;
        }
        return video.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiVideoWrapper(video=");
        sb.append(this.video);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.video, i);
    }

    public final Video getVideo() {
        return this.video;
    }

    public PoiVideoWrapper() {
        this((Video) null);
    }

    public PoiVideoWrapper(Video video) {
        this.video = video;
    }

    public PoiVideoWrapper(Parcel parcel) {
        this((Video) null);
        this.video = (Video) parcel.readParcelable(Video.class.getClassLoader());
    }
}

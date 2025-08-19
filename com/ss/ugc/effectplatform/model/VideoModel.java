package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.ugc.effectplatform.model.VideoModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VideoModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoModel> CREATOR = new Parcelable.Creator<VideoModel>() { // from class: X.0FgA
        @Override // android.os.Parcelable.Creator
        public final VideoModel[] newArray(int i) {
            return new VideoModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoModel((UrlModel) parcel.readParcelable(VideoModel.class.getClassLoader()));
        }
    };
    public UrlModel play_addr;

    public final VideoModel copy(UrlModel urlModel) {
        return new VideoModel(urlModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VideoModel) && Intrinsics.areEqual(this.play_addr, ((VideoModel) obj).play_addr);
    }

    public int hashCode() {
        UrlModel urlModel = this.play_addr;
        if (urlModel == null) {
            return 0;
        }
        return urlModel.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoModel(play_addr=");
        sb.append(this.play_addr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeParcelable(this.play_addr, i);
    }

    public final UrlModel getPlay_addr() {
        return this.play_addr;
    }

    public VideoModel() {
        this(null);
    }

    public final void setPlay_addr(UrlModel urlModel) {
        this.play_addr = urlModel;
    }

    public VideoModel(UrlModel urlModel) {
        this.play_addr = urlModel;
    }
}

package com.ss.android.ugc.aweme.video.preload.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public class PreloadTask implements Parcelable {
    public static final Parcelable.Creator<PreloadTask> CREATOR = new C445510HSg(PreloadTask.class);
    public boolean alreadyPreload;

    @SerializedName("count")
    public int count;

    @SerializedName("offset")
    public int offset;

    @SerializedName("download_progress")
    public int progress;

    @SerializedName("size")
    public int size;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.progress);
        parcel.writeInt(this.offset);
        parcel.writeInt(this.count);
        parcel.writeInt(this.size);
        parcel.writeByte(this.alreadyPreload ? (byte) 1 : (byte) 0);
    }

    public PreloadTask() {
        this.progress = 100;
        this.count = 1;
    }

    public int getVideoPreloadSize() {
        int i = this.size;
        if (i <= 0) {
            return 10485759;
        }
        return i * 1024;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadTask{progress=");
        sb.append(this.progress);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", size=");
        sb.append(this.size);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public PreloadTask(Parcel parcel) {
        this.progress = 100;
        this.count = 1;
        this.progress = parcel.readInt();
        this.offset = parcel.readInt();
        this.count = parcel.readInt();
        this.size = parcel.readInt();
        this.alreadyPreload = parcel.readByte() != 0;
    }

    public PreloadTask(int i, int i2) {
        this.progress = 100;
        this.count = i;
        this.size = i2;
    }
}

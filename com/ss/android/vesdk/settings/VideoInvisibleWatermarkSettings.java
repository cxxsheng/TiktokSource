package com.ss.android.vesdk.settings;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.settings.VideoInvisibleWatermarkSettings;

/* loaded from: classes49.dex */
public class VideoInvisibleWatermarkSettings implements Parcelable {
    public static final Parcelable.Creator<VideoInvisibleWatermarkSettings> CREATOR = new Parcelable.Creator<VideoInvisibleWatermarkSettings>() { // from class: X.1IAf
        @Override // android.os.Parcelable.Creator
        public final VideoInvisibleWatermarkSettings[] newArray(int i) {
            return new VideoInvisibleWatermarkSettings[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoInvisibleWatermarkSettings createFromParcel(Parcel parcel) {
            return new VideoInvisibleWatermarkSettings(parcel);
        }
    };
    public String a;
    public String b;
    public int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public boolean h;
    public int i;
    public int j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public VideoInvisibleWatermarkSettings() {
        this.b = "anti_cut_resize_0";
        this.c = 40;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInvisibleWatermarkSettings watermarkStr:");
        sb.append(this.a);
        sb.append(", algorithmName:");
        sb.append(this.b);
        sb.append(", watermarkInterval:");
        sb.append(this.c);
        sb.append(", modelPath:");
        sb.append(this.d);
        sb.append(", modelPathSec:");
        sb.append(this.e);
        sb.append(", algoVersion:");
        sb.append(this.f);
        sb.append(", endWaterDuration:");
        sb.append(this.g);
        sb.append(", enableDelayInit:");
        sb.append(this.h);
        sb.append(", pFlag:");
        sb.append(this.i);
        sb.append(", memLazyload:");
        sb.append(this.j);
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public VideoInvisibleWatermarkSettings(Parcel parcel) {
        boolean z;
        this.b = "anti_cut_resize_0";
        this.c = 40;
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readInt();
        this.g = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        this.i = parcel.readInt();
        this.j = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeInt(this.f);
        parcel.writeLong(this.g);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
    }
}

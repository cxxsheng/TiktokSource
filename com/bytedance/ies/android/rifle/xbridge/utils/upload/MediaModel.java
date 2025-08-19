package com.bytedance.ies.android.rifle.xbridge.utils.upload;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.android.rifle.xbridge.utils.upload.MediaModel;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes5.dex */
public class MediaModel implements Comparable<MediaModel>, Parcelable {
    public static final Parcelable.Creator<MediaModel> CREATOR = new Parcelable.Creator<MediaModel>() { // from class: X.0L63
        @Override // android.os.Parcelable.Creator
        public final MediaModel[] newArray(int i) {
            return new MediaModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediaModel createFromParcel(Parcel parcel) {
            return new MediaModel(parcel);
        }
    };
    public final long a;
    public String b;
    public long c;
    public final int d;
    public final long e;
    public final long f;
    public final String g;
    public final String h;
    public int i;
    public int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final String f7564m;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        return Long.valueOf(this.a).hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaModel{id=");
        sb.append(this.a);
        sb.append(", filePath='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", date=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", duration=");
        sb.append(this.e);
        sb.append(", fileSize=");
        sb.append(this.f);
        sb.append(", mimeType='");
        sb.append(this.g);
        sb.append('\'');
        sb.append(", thumbnail='");
        sb.append(this.h);
        sb.append('\'');
        sb.append(", width=");
        sb.append(this.i);
        sb.append(", height=");
        sb.append(this.j);
        sb.append(", modify=");
        sb.append(0L);
        sb.append(", startTime=");
        sb.append(this.k);
        sb.append(", endTime=");
        sb.append(this.l);
        sb.append(", speed=");
        sb.append(1.0f);
        sb.append(", extra='");
        sb.append(this.f7564m);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MediaModel(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(MediaModel mediaModel) {
        long j = this.c;
        long j2 = mediaModel.c;
        if (j > j2) {
            return -1;
        }
        if (j < j2) {
            return 1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof MediaModel) && obj != null && this.a == ((MediaModel) obj).a) {
            return true;
        }
        return false;
    }

    public MediaModel(Parcel parcel) {
        this.a = parcel.readLong();
        this.b = parcel.readString();
        this.c = parcel.readLong();
        this.d = parcel.readInt();
        this.e = parcel.readLong();
        this.f = parcel.readLong();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.f7564m = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
        parcel.writeInt(this.d);
        parcel.writeLong(this.e);
        parcel.writeLong(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeString(this.f7564m);
    }
}

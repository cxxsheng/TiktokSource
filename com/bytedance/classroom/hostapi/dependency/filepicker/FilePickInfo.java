package com.bytedance.classroom.hostapi.dependency.filepicker;

import X.C0K5I;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.classroom.hostapi.dependency.filepicker.FilePickInfo;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class FilePickInfo implements Parcelable {
    public static final C0K5I CREATOR = new Parcelable.Creator<FilePickInfo>() { // from class: X.0K5I
        @Override // android.os.Parcelable.Creator
        public final FilePickInfo[] newArray(int i) {
            return new FilePickInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FilePickInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FilePickInfo(parcel);
        }
    };

    @SerializedName("id")
    public long a;

    @SerializedName("type")
    public int b;

    @SerializedName("name")
    public String c;

    @SerializedName("size")
    public long d;

    @SerializedName("mime_type")
    public String e;

    @SerializedName("local_uri")
    public String f;

    @SerializedName("local_url")
    public String g;

    @SerializedName("duration")
    public long h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public FilePickInfo() {
    }

    public final String LIZ() {
        return this.f;
    }

    public final String LIZIZ() {
        return this.g;
    }

    public final String LIZJ() {
        return this.e;
    }

    public final long LIZLLL() {
        return this.d;
    }

    public final int LJ() {
        return this.b;
    }

    public final long getDuration() {
        return this.h;
    }

    public final long getId() {
        return this.a;
    }

    public final String getName() {
        return this.c;
    }

    public final void LJFF(long j) {
        this.a = j;
    }

    public final void LJI(String str) {
        this.f = str;
    }

    public final void LJII(String str) {
        this.g = str;
    }

    public final void LJIIIIZZ(String str) {
        this.e = str;
    }

    public final void LJIIIZ(String str) {
        this.c = str;
    }

    public final void LJIIJ(long j) {
        this.d = j;
    }

    public final void LJIIJJI(int i) {
        this.b = i;
    }

    public final void setDuration(long j) {
        this.h = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilePickInfo(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.a = parcel.readLong();
        this.b = parcel.readInt();
        this.c = parcel.readString();
        this.d = parcel.readLong();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(this.a);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeLong(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeLong(this.h);
    }
}

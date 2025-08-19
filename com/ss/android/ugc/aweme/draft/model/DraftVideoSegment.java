package com.ss.android.ugc.aweme.draft.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.model.DraftVideoSegment;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Try to use EditVideoSegment instead")
/* loaded from: classes10.dex */
public final class DraftVideoSegment implements Parcelable {
    public static final Parcelable.Creator<DraftVideoSegment> CREATOR = new Parcelable.Creator<DraftVideoSegment>() { // from class: X.0SKK
        @Override // android.os.Parcelable.Creator
        public final DraftVideoSegment[] newArray(int i) {
            return new DraftVideoSegment[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DraftVideoSegment createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DraftVideoSegment(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readFloat(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("width")
    public int a;

    @SerializedName("height")
    public int b;

    @SerializedName("start")
    public int c;

    @SerializedName("end")
    public int d;

    @SerializedName("duration")
    public int e;

    @SerializedName("speed")
    public float f;

    @SerializedName("roatete")
    public int g;

    @SerializedName("video_path")
    public String h;

    @SerializedName("audio_path")
    public String i;

    @SerializedName("reverse_path")
    public String j;

    @SerializedName("temp_path")
    public String k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraftVideoSegment)) {
            return false;
        }
        DraftVideoSegment draftVideoSegment = (DraftVideoSegment) obj;
        return this.a == draftVideoSegment.a && this.b == draftVideoSegment.b && this.c == draftVideoSegment.c && this.d == draftVideoSegment.d && this.e == draftVideoSegment.e && Float.compare(this.f, draftVideoSegment.f) == 0 && this.g == draftVideoSegment.g && Intrinsics.areEqual(this.h, draftVideoSegment.h) && Intrinsics.areEqual(this.i, draftVideoSegment.i) && Intrinsics.areEqual(this.j, draftVideoSegment.j) && Intrinsics.areEqual(this.k, draftVideoSegment.k);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + Float.floatToIntBits(this.f)) * 31) + this.g) * 31) + this.h.hashCode()) * 31;
        String str = this.i;
        int iHashCode = (iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "DraftVideoSegment(width=" + this.a + ", height=" + this.b + ", start=" + this.c + ", end=" + this.d + ", duration=" + this.e + ", speed=" + this.f + ", rotate=" + this.g + ", videoPath=" + this.h + ", audioPath=" + this.i + ", reversePath=" + this.j + ", tempVideoPath=" + this.k + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e);
        dest.writeFloat(this.f);
        dest.writeInt(this.g);
        dest.writeString(this.h);
        dest.writeString(this.i);
        dest.writeString(this.j);
        dest.writeString(this.k);
    }

    public final String LIZ() {
        return this.i;
    }

    public final int LIZIZ() {
        return this.d;
    }

    public final String LIZJ() {
        return this.j;
    }

    public final int LIZLLL() {
        return this.g;
    }

    public final float LJ() {
        return this.f;
    }

    public final int LJFF() {
        return this.c;
    }

    public final String LJI() {
        return this.k;
    }

    public final String getVideoPath() {
        return this.h;
    }

    public DraftVideoSegment() {
        this(0, 0, 0, 0, 0, 1.0f, 0, "", null, null, null);
    }

    public final void LJII(String str) {
        this.i = str;
    }

    public final void LJIIIIZZ(String str) {
        this.j = str;
    }

    public final void LJIIIZ(String str) {
        this.k = str;
    }

    public final void setVideoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    public DraftVideoSegment(int i, int i2, int i3, int i4, int i5, float f, int i6, String videoPath, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = f;
        this.g = i6;
        this.h = videoPath;
        this.i = str;
        this.j = str2;
        this.k = str3;
    }
}

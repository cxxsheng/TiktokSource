package com.ixigua.create.publish.video.coverpick.other.entity;

import X.AbstractC1770440w3z;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;

/* loaded from: classes30.dex */
public class VideoAttachment extends AbstractC1770440w3z implements Parcelable {
    public static final Parcelable.Creator<VideoAttachment> CREATOR = new Parcelable.Creator<VideoAttachment>() { // from class: X.0w3y
        @Override // android.os.Parcelable.Creator
        public final VideoAttachment[] newArray(int i) {
            return new VideoAttachment[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoAttachment createFromParcel(Parcel parcel) {
            return new VideoAttachment(parcel);
        }
    };
    public final String A;
    public final String B;
    public final Uri C;
    public final Uri D;
    public int b;
    public String c;
    public String d;
    public String e;
    public final long f;
    public final int g;
    public Uri h;
    public Uri i;
    public int j;
    public long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8207m;
    public final String n;
    public final String o;
    public final int p;
    public final String q;
    public final String r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final float f8208t;
    public final float u;
    public final String v;
    public final String w;
    public final ImageInfo x;
    public final String y;
    public final String z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public VideoAttachment() {
        this.g = -1;
        this.v = "";
        this.w = "";
        this.y = "";
        this.z = "";
        this.A = "";
        this.B = "";
    }

    public VideoAttachment(Parcel parcel) {
        this.g = -1;
        this.v = "";
        this.w = "";
        this.y = "";
        this.z = "";
        this.A = "";
        this.B = "";
        this.a = parcel.readString();
        this.f = parcel.readLong();
        this.b = parcel.readInt();
        this.g = parcel.readInt();
        this.h = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.i = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.k = parcel.readLong();
        this.l = parcel.readInt();
        this.f8207m = parcel.readInt();
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.j = parcel.readInt();
        this.e = parcel.readString();
        this.p = parcel.readInt();
        this.q = parcel.readString();
        this.r = parcel.readString();
        this.s = parcel.readString();
        this.f8208t = parcel.readFloat();
        this.u = parcel.readFloat();
        this.v = parcel.readString();
        this.x = (ImageInfo) parcel.readParcelable(getClass().getClassLoader());
        this.w = parcel.readString();
        this.y = parcel.readString();
        this.z = parcel.readString();
        this.A = parcel.readString();
        this.B = parcel.readString();
        this.C = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.D = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.c = parcel.readString();
        this.d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeLong(this.f);
        parcel.writeInt(this.b);
        parcel.writeInt(this.g);
        parcel.writeParcelable(this.h, i);
        parcel.writeParcelable(this.i, i);
        parcel.writeLong(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.f8207m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeInt(this.j);
        parcel.writeString(this.e);
        parcel.writeInt(this.p);
        parcel.writeString(this.q);
        parcel.writeString(this.r);
        parcel.writeString(this.s);
        parcel.writeFloat(this.f8208t);
        parcel.writeFloat(this.u);
        parcel.writeString(this.v);
        parcel.writeParcelable(this.x, i);
        parcel.writeString(this.w);
        parcel.writeString(this.y);
        parcel.writeString(this.z);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeParcelable(this.C, i);
        parcel.writeParcelable(this.D, i);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }
}

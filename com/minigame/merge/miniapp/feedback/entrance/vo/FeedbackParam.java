package com.minigame.merge.miniapp.feedback.entrance.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.minigame.merge.miniapp.feedback.entrance.vo.FeedbackParam;

/* loaded from: classes4.dex */
public class FeedbackParam implements Parcelable {
    public static final Parcelable.Creator<FeedbackParam> CREATOR = new Parcelable.Creator<FeedbackParam>() { // from class: X.0JEE
        @Override // android.os.Parcelable.Creator
        public final FeedbackParam[] newArray(int i) {
            return new FeedbackParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FeedbackParam createFromParcel(Parcel parcel) {
            return new FeedbackParam(parcel);
        }
    };
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f8301m;
    public int n;
    public SchemaInfo.VersionType o;
    public String p;
    public String q;
    public final String r;
    public final String s;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public FeedbackParam() {
        this.o = SchemaInfo.VersionType.current;
        this.r = "";
        this.s = "";
    }

    public FeedbackParam(Parcel parcel) {
        SchemaInfo.VersionType versionType = SchemaInfo.VersionType.current;
        this.o = versionType;
        this.r = "";
        this.s = "";
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.f8301m = parcel.readString();
        this.n = parcel.readInt();
        this.o = SchemaInfo.VersionType.Companion.from(parcel.readString(), versionType);
        this.p = parcel.readString();
        this.q = parcel.readString();
        this.r = parcel.readString();
        this.s = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.f8301m);
        parcel.writeInt(this.n);
        parcel.writeString(this.o.name());
        parcel.writeString(this.p);
        parcel.writeString(this.q);
        parcel.writeString(this.r);
        parcel.writeString(this.s);
    }
}

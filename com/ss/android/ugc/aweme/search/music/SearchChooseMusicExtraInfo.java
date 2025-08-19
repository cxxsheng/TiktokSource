package com.ss.android.ugc.aweme.search.music;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicExtraInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchChooseMusicExtraInfo implements Parcelable {
    public static final Parcelable.Creator<SearchChooseMusicExtraInfo> CREATOR = new Parcelable.Creator<SearchChooseMusicExtraInfo>() { // from class: X.0ZGZ
        @Override // android.os.Parcelable.Creator
        public final SearchChooseMusicExtraInfo[] newArray(int i) {
            return new SearchChooseMusicExtraInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SearchChooseMusicExtraInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new SearchChooseMusicExtraInfo();
        }
    };
    public boolean a;
    public boolean c;
    public int f;
    public int g;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12141m;
    public boolean n;
    public boolean o;
    public boolean p;
    public String q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f12142t;
    public String b = "";
    public String d = "";
    public String e = "";
    public String h = "";

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}

package com.ss.android.ugc.aweme.musiccard.dailyplaylist;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistInfo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicCardDailyPlaylistInfo implements Parcelable {
    public static final Parcelable.Creator<MusicCardDailyPlaylistInfo> CREATOR = new Parcelable.Creator<MusicCardDailyPlaylistInfo>() { // from class: X.1ArD
        @Override // android.os.Parcelable.Creator
        public final MusicCardDailyPlaylistInfo[] newArray(int i) {
            return new MusicCardDailyPlaylistInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MusicCardDailyPlaylistInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MusicCardDailyPlaylistInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX WARN: Illegal instructions before constructor call */
    public MusicCardDailyPlaylistInfo() {
        String str = null;
        this(str, str, str, str, str, NitaOptAB.OPEN_ALL);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicCardDailyPlaylistInfo)) {
            return false;
        }
        MusicCardDailyPlaylistInfo musicCardDailyPlaylistInfo = (MusicCardDailyPlaylistInfo) obj;
        return Intrinsics.areEqual(this.a, musicCardDailyPlaylistInfo.a) && Intrinsics.areEqual(this.b, musicCardDailyPlaylistInfo.b) && Intrinsics.areEqual(this.c, musicCardDailyPlaylistInfo.c) && Intrinsics.areEqual(this.d, musicCardDailyPlaylistInfo.d) && Intrinsics.areEqual(this.e, musicCardDailyPlaylistInfo.e) && Intrinsics.areEqual(this.f, musicCardDailyPlaylistInfo.f) && Intrinsics.areEqual(this.g, musicCardDailyPlaylistInfo.g);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicCardDailyPlaylistInfo(playlistId=");
        sb.append(this.a);
        sb.append(", maskColor=");
        sb.append(this.b);
        sb.append(", titleColor=");
        sb.append(this.c);
        sb.append(", dateColor=");
        sb.append(this.d);
        sb.append(", date=");
        sb.append(this.e);
        sb.append(", subTitle=");
        sb.append(this.f);
        sb.append(", title=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeString(this.g);
    }

    public /* synthetic */ MusicCardDailyPlaylistInfo(String str, String str2, String str3, String str4, String str5, int i) {
        this((i & 1) != 0 ? "10036" : str, (i & 2) != 0 ? "#EDFEF6" : str2, (i & 4) != 0 ? "#CEEDDE" : str3, (i & 8) != 0 ? "#02B55A" : str4, (i & 16) != 0 ? "" : str5, null, null);
    }

    public MusicCardDailyPlaylistInfo(String playlistId, String maskColor, String titleColor, String dateColor, String date, String str, String str2) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(maskColor, "maskColor");
        Intrinsics.checkNotNullParameter(titleColor, "titleColor");
        Intrinsics.checkNotNullParameter(dateColor, "dateColor");
        Intrinsics.checkNotNullParameter(date, "date");
        this.a = playlistId;
        this.b = maskColor;
        this.c = titleColor;
        this.d = dateColor;
        this.e = date;
        this.f = str;
        this.g = str2;
    }
}

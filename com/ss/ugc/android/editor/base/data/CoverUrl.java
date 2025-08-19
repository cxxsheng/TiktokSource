package com.ss.ugc.android.editor.base.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.base.data.CoverUrl;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoverUrl implements Parcelable {
    public static final Parcelable.Creator<CoverUrl> CREATOR = new Parcelable.Creator<CoverUrl>() { // from class: X.0Fud
        @Override // android.os.Parcelable.Creator
        public final CoverUrl[] newArray(int i) {
            return new CoverUrl[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoverUrl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CoverUrl(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public String cover_hd;
    public String cover_large;
    public String cover_medium;
    public String cover_thumb;

    private Object[] getObjects() {
        return new Object[]{this.cover_hd, this.cover_thumb, this.cover_medium, this.cover_large};
    }

    public final CoverUrl copy(String cover_hd, String cover_thumb, String cover_medium, String cover_large) {
        Intrinsics.checkNotNullParameter(cover_hd, "cover_hd");
        Intrinsics.checkNotNullParameter(cover_thumb, "cover_thumb");
        Intrinsics.checkNotNullParameter(cover_medium, "cover_medium");
        Intrinsics.checkNotNullParameter(cover_large, "cover_large");
        return new CoverUrl(cover_hd, cover_thumb, cover_medium, cover_large);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CoverUrl) {
            return CheckNpe.checkEqual(((CoverUrl) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CoverUrl:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.cover_hd);
        dest.writeString(this.cover_thumb);
        dest.writeString(this.cover_medium);
        dest.writeString(this.cover_large);
    }

    public final String getCover_hd() {
        return this.cover_hd;
    }

    public final String getCover_large() {
        return this.cover_large;
    }

    public final String getCover_medium() {
        return this.cover_medium;
    }

    public final String getCover_thumb() {
        return this.cover_thumb;
    }

    public CoverUrl() {
        this("", "", "", "");
    }

    public final void setCover_hd(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cover_hd = str;
    }

    public final void setCover_large(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cover_large = str;
    }

    public final void setCover_medium(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cover_medium = str;
    }

    public final void setCover_thumb(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cover_thumb = str;
    }

    public CoverUrl(String cover_hd, String cover_thumb, String cover_medium, String cover_large) {
        Intrinsics.checkNotNullParameter(cover_hd, "cover_hd");
        Intrinsics.checkNotNullParameter(cover_thumb, "cover_thumb");
        Intrinsics.checkNotNullParameter(cover_medium, "cover_medium");
        Intrinsics.checkNotNullParameter(cover_large, "cover_large");
        this.cover_hd = cover_hd;
        this.cover_thumb = cover_thumb;
        this.cover_medium = cover_medium;
        this.cover_large = cover_large;
    }
}

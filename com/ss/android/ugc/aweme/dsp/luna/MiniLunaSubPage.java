package com.ss.android.ugc.aweme.dsp.luna;

import X.C2189111AfC;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSubPage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MiniLunaSubPage implements Parcelable, Serializable {

    @SerializedName("page")
    public final String page;
    public static final C2189111AfC Companion = new Object() { // from class: X.1AfC
    };
    public static final Parcelable.Creator<MiniLunaSubPage> CREATOR = new Parcelable.Creator<MiniLunaSubPage>() { // from class: X.1AfB
        @Override // android.os.Parcelable.Creator
        public final MiniLunaSubPage[] newArray(int i) {
            return new MiniLunaSubPage[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MiniLunaSubPage createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MiniLunaSubPage(parcel.readString());
        }
    };
    public static final MiniLunaSubPage SUB_PAGE_LUNA_FAVORITE_TRACK = new MiniLunaSubPage("favorite_track");
    public static final MiniLunaSubPage SUB_PAGE_DOUYIN_FAVORITE_TRACK = new MiniLunaSubPage("library_aweme_collect");
    public static final MiniLunaSubPage SUB_PAGE_COLLECT_PLAYLIST = new MiniLunaSubPage("collect_playlist");
    public static final MiniLunaSubPage SUB_PAGE_SELF_PLAYLIST = new MiniLunaSubPage("self_playlist");
    public static final MiniLunaSubPage SUB_PAGE_OTHER_PLAYLIST = new MiniLunaSubPage("other_playlist");

    public final MiniLunaSubPage copy(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return new MiniLunaSubPage(page);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.page);
    }

    public final String getPage() {
        return this.page;
    }

    public int hashCode() {
        return Objects.hash(this.page);
    }

    public String toString() {
        return CheckNpe.toStringFormat("MiniLunaSubPage:%s", this.page);
    }

    public MiniLunaSubPage(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniLunaSubPage)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((MiniLunaSubPage) obj).page}, new Object[]{this.page});
    }
}

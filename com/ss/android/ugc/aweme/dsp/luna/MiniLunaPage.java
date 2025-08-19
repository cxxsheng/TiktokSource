package com.ss.android.ugc.aweme.dsp.luna;

import X.C2192291AkK;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MiniLunaPage implements Parcelable, Serializable {

    @SerializedName("page")
    public final String page;
    public static final C2192291AkK Companion = new C2192291AkK();
    public static final Parcelable.Creator<MiniLunaPage> CREATOR = new Parcelable.Creator<MiniLunaPage>() { // from class: X.1AkL
        @Override // android.os.Parcelable.Creator
        public final MiniLunaPage[] newArray(int i) {
            return new MiniLunaPage[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MiniLunaPage createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MiniLunaPage(parcel.readString());
        }
    };
    public static final MiniLunaPage TRACK_RECOMMEND = new MiniLunaPage("track_reco");
    public static final MiniLunaPage LIBRARY = new MiniLunaPage("library");
    public static final MiniLunaPage USER = new MiniLunaPage("user");
    public static final MiniLunaPage LONG_LYRICS = new MiniLunaPage("long_lyrics");
    public static final MiniLunaPage LONG_LYRICS_CARD = new MiniLunaPage("long_lyrics_card");
    public static final MiniLunaPage SUB_PLAY_PAGE = new MiniLunaPage("sub_play_page");
    public static final MiniLunaPage SINGLE_PLAY_PAGE = new MiniLunaPage("single_play_page");
    public static final MiniLunaPage PLAYLIST = new MiniLunaPage("playlist");
    public static final MiniLunaPage PLAYLIST_ADD_SONG = new MiniLunaPage("playlist_add_song");
    public static final MiniLunaPage PLAYLIST_MANAGE_SONG = new MiniLunaPage("playlist_manage");
    public static final MiniLunaPage PLAYLIST_LIST = new MiniLunaPage("playlist_list");
    public static final MiniLunaPage DSP_COMMENT = new MiniLunaPage("dsp_comment");

    public final MiniLunaPage copy(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return new MiniLunaPage(page);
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
        return CheckNpe.toStringFormat("MiniLunaPage:%s", this.page);
    }

    public MiniLunaPage(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniLunaPage)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((MiniLunaPage) obj).page}, new Object[]{this.page});
    }
}

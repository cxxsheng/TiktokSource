package com.ss.android.ugc.aweme.dsp.luna;

import X.C2192381AkT;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MiniLunaSceneName implements Parcelable, Serializable {

    @SerializedName("scene_name")
    public final String sceneName;
    public static final C2192381AkT Companion = new C2192381AkT();
    public static final Parcelable.Creator<MiniLunaSceneName> CREATOR = new Parcelable.Creator<MiniLunaSceneName>() { // from class: X.1AkU
        @Override // android.os.Parcelable.Creator
        public final MiniLunaSceneName[] newArray(int i) {
            return new MiniLunaSceneName[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MiniLunaSceneName createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MiniLunaSceneName(parcel.readString());
        }
    };
    public static final MiniLunaSceneName TRACK_RECOMMEND = new MiniLunaSceneName("track_reco");
    public static final MiniLunaSceneName LIBRARY = new MiniLunaSceneName("library");
    public static final MiniLunaSceneName USER = new MiniLunaSceneName("user");
    public static final MiniLunaSceneName SINGLE_PLAY_PAGE = new MiniLunaSceneName("single_play_page");
    public static final MiniLunaSceneName MUSICIAN_PERSONAL_HOMEPAGE = new MiniLunaSceneName("musician_personal_homepage");
    public static final MiniLunaSceneName SEARCH_TRACK_RECO = new MiniLunaSceneName("search_track_reco");
    public static final MiniLunaSceneName SEARCH = new MiniLunaSceneName("search");
    public static final MiniLunaSceneName RECO = new MiniLunaSceneName("reco");
    public static final MiniLunaSceneName AWEME_MANUAL = new MiniLunaSceneName("aweme_manual");
    public static final MiniLunaSceneName EXCITATION = new MiniLunaSceneName("excitation");

    public final MiniLunaSceneName copy(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        return new MiniLunaSceneName(sceneName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.sceneName);
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public int hashCode() {
        return Objects.hash(this.sceneName);
    }

    public String toString() {
        return CheckNpe.toStringFormat("MiniLunaSceneName:%s", this.sceneName);
    }

    public MiniLunaSceneName(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.sceneName = sceneName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniLunaSceneName)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((MiniLunaSceneName) obj).sceneName}, new Object[]{this.sceneName});
    }
}

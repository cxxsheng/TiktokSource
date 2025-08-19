package com.ss.android.ugc.aweme.miniluna.idl.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetSongMakerTeam;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetSongMakerTeam implements Parcelable {
    public static final Parcelable.Creator<NetSongMakerTeam> CREATOR = new Parcelable.Creator<NetSongMakerTeam>() { // from class: X.1Au4
        @Override // android.os.Parcelable.Creator
        public final NetSongMakerTeam[] newArray(int i) {
            return new NetSongMakerTeam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetSongMakerTeam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new NetSongMakerTeam();
        }
    };

    @SerializedName("composers")
    public List<NetSongMaker> composers;

    @SerializedName("lyricists")
    public List<NetSongMaker> lyricists;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final List<NetSongMaker> getComposers() {
        return this.composers;
    }

    public final List<NetSongMaker> getLyricists() {
        return this.lyricists;
    }

    public final void setComposers(List<NetSongMaker> list) {
        this.composers = list;
    }

    public final void setLyricists(List<NetSongMaker> list) {
        this.lyricists = list;
    }

    public final String getAllComposerName(String separate) {
        Intrinsics.checkNotNullParameter(separate, "separate");
        List<NetSongMaker> list = this.composers;
        if (list == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<NetSongMaker> it = list.iterator();
        while (it.hasNext()) {
            String name = it.next().getName();
            if (name != null) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append(separate);
                }
                stringBuffer.append(name);
            }
        }
        String string = stringBuffer.toString();
        if (string == null || string.length() == 0) {
            return null;
        }
        return stringBuffer.toString();
    }

    public final String getAllLyricistName(String separate) {
        Intrinsics.checkNotNullParameter(separate, "separate");
        List<NetSongMaker> list = this.lyricists;
        if (list == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<NetSongMaker> it = list.iterator();
        while (it.hasNext()) {
            String name = it.next().getName();
            if (name != null) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append(separate);
                }
                stringBuffer.append(name);
            }
        }
        String string = stringBuffer.toString();
        if (string == null || string.length() == 0) {
            return null;
        }
        return stringBuffer.toString();
    }
}

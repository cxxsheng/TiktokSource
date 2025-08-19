package com.ss.android.ugc.aweme.music.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShootPlaylistAnchorConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<ShootPlaylistAnchorConfig> CREATOR = new Creator();

    @SerializedName("playlist_extra_log_map")
    public final HashMap<String, String> playlistExtraLogMap;

    public final ShootPlaylistAnchorConfig copy(HashMap<String, String> map) {
        return new ShootPlaylistAnchorConfig(map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShootPlaylistAnchorConfig) && Intrinsics.areEqual(this.playlistExtraLogMap, ((ShootPlaylistAnchorConfig) obj).playlistExtraLogMap);
    }

    public int hashCode() {
        HashMap<String, String> map = this.playlistExtraLogMap;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootPlaylistAnchorConfig(playlistExtraLogMap=");
        sb.append(this.playlistExtraLogMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        HashMap<String, String> map = this.playlistExtraLogMap;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public final HashMap<String, String> getPlaylistExtraLogMap() {
        return this.playlistExtraLogMap;
    }

    public ShootPlaylistAnchorConfig() {
        this(null);
    }

    public static final class Creator implements Parcelable.Creator<ShootPlaylistAnchorConfig> {
        @Override // android.os.Parcelable.Creator
        public final ShootPlaylistAnchorConfig[] newArray(int i) {
            return new ShootPlaylistAnchorConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShootPlaylistAnchorConfig createFromParcel(Parcel parcel) {
            HashMap map;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                map = null;
            } else {
                int i = parcel.readInt();
                map = new HashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    map.put(parcel.readString(), parcel.readString());
                }
            }
            return new ShootPlaylistAnchorConfig(map);
        }
    }

    public ShootPlaylistAnchorConfig(HashMap<String, String> map) {
        this.playlistExtraLogMap = map;
    }
}

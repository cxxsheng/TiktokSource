package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NoteAlbumModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<NoteAlbumModel> CREATOR = new Creator();

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    public final NoteAlbumModel copy(String str, Map<String, String> map) {
        return new NoteAlbumModel(str, map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoteAlbumModel)) {
            return false;
        }
        NoteAlbumModel noteAlbumModel = (NoteAlbumModel) obj;
        return Intrinsics.areEqual(this.enterFrom, noteAlbumModel.enterFrom) && Intrinsics.areEqual(this.extra, noteAlbumModel.extra);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.extra;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoteAlbumModel(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.enterFrom);
        Map<String, String> map = this.extra;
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

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public NoteAlbumModel() {
        this(null, null);
    }

    public static final class Creator implements Parcelable.Creator<NoteAlbumModel> {
        @Override // android.os.Parcelable.Creator
        public final NoteAlbumModel[] newArray(int i) {
            return new NoteAlbumModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NoteAlbumModel createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            return new NoteAlbumModel(string, linkedHashMap);
        }
    }

    public NoteAlbumModel(String str, Map<String, String> map) {
        this.enterFrom = str;
        this.extra = map;
    }
}

package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes37.dex */
public final class SongStruct implements Serializable, Parcelable {

    @SerializedName("artists")
    public List<MusicArtistStruct> artists;

    @SerializedName("chorus")
    public ChorusStruct chorus;

    @SerializedName("chorus_v3_infos")
    public List<ChorusStructV3> chorusV3;

    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
    public static final Parcelable.Creator<SongStruct> CREATOR = new C445510HSg(SongStruct.class);
    public static final ProtoAdapter<SongStruct> ADAPTER = new ProtobufSongStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.idStr);
        parcel.writeString(this.title);
        parcel.writeTypedList(this.artists);
        parcel.writeParcelable(this.chorus, i);
        parcel.writeTypedList(this.chorusV3);
    }

    public SongStruct() {
    }

    public SongStruct(Parcel parcel) {
        this.id = parcel.readLong();
        this.idStr = parcel.readString();
        this.title = parcel.readString();
        this.artists = parcel.createTypedArrayList(MusicArtistStruct.CREATOR);
        this.chorus = (ChorusStruct) parcel.readParcelable(ChorusStruct.class.getClassLoader());
        this.chorusV3 = parcel.createTypedArrayList(ChorusStructV3.CREATOR);
    }
}

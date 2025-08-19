package com.ss.android.ugc.aweme.feed.model.live.tc;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class BonusAuthor implements Serializable, Parcelable {

    @SerializedName("avatar_larger")
    public LiveImageModel avatarLarge;

    @SerializedName("avatar_medium")
    public LiveImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    public LiveImageModel avatarThumb;

    @SerializedName("id")
    public long id;

    @SerializedName("name")
    public String name;
    public static final Parcelable.Creator<BonusAuthor> CREATOR = new C445510HSg(BonusAuthor.class);
    public static final ProtoAdapter<BonusAuthor> ADAPTER = new ProtobufBonusAuthorV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.avatarLarge, i);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeParcelable(this.avatarMedium, i);
    }

    public BonusAuthor() {
    }

    public BonusAuthor(Parcel parcel) {
        this.id = parcel.readLong();
        this.name = parcel.readString();
        this.avatarLarge = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.avatarThumb = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.avatarMedium = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
    }
}

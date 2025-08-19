package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class MixStatisStruct implements Serializable, Parcelable {

    @SerializedName("collect_num")
    public long collectNum;

    @SerializedName("collect_vv")
    public long collectVV;

    @SerializedName("current_episode")
    public long currentEpisode;

    @SerializedName("has_updated_episode")
    public long hasUpdatedEpisode;

    @SerializedName("last_read_episode")
    public long lastReadEpisode;

    @SerializedName("play_vv")
    public long playVV;

    @SerializedName("total_episode")
    public long totalEpisode;

    @SerializedName("updated_to_episode")
    public long updatedToEpisode;
    public static final Parcelable.Creator<MixStatisStruct> CREATOR = new C445510HSg(MixStatisStruct.class);
    public static final ProtoAdapter<MixStatisStruct> ADAPTER = new ProtobufMixStatisStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.playVV);
        parcel.writeLong(this.collectVV);
        parcel.writeLong(this.currentEpisode);
        parcel.writeLong(this.updatedToEpisode);
        parcel.writeLong(this.hasUpdatedEpisode);
        parcel.writeLong(this.lastReadEpisode);
        parcel.writeLong(this.collectNum);
        parcel.writeLong(this.totalEpisode);
    }

    public MixStatisStruct() {
    }

    public MixStatisStruct(Parcel parcel) {
        this.playVV = parcel.readLong();
        this.collectVV = parcel.readLong();
        this.currentEpisode = parcel.readLong();
        this.updatedToEpisode = parcel.readLong();
        this.hasUpdatedEpisode = parcel.readLong();
        this.lastReadEpisode = parcel.readLong();
        this.collectNum = parcel.readLong();
        this.totalEpisode = parcel.readLong();
    }

    public void update(MixStatisStruct mixStatisStruct) {
        long j = mixStatisStruct.playVV;
        if (j == 0) {
            j = this.playVV;
        }
        this.playVV = j;
        long j2 = mixStatisStruct.collectVV;
        if (j2 == 0) {
            j2 = this.collectVV;
        }
        this.collectVV = j2;
        long j3 = mixStatisStruct.currentEpisode;
        if (j3 == 0) {
            j3 = this.currentEpisode;
        }
        this.currentEpisode = j3;
        long j4 = mixStatisStruct.updatedToEpisode;
        if (j4 == 0) {
            j4 = this.updatedToEpisode;
        }
        this.updatedToEpisode = j4;
        long j5 = mixStatisStruct.hasUpdatedEpisode;
        if (j5 == 0) {
            j5 = this.hasUpdatedEpisode;
        }
        this.hasUpdatedEpisode = j5;
        long j6 = mixStatisStruct.collectNum;
        if (j6 == 0) {
            j6 = this.collectNum;
        }
        this.collectNum = j6;
        long j7 = mixStatisStruct.totalEpisode;
        if (j7 == 0) {
            j7 = this.totalEpisode;
        }
        this.totalEpisode = j7;
    }
}

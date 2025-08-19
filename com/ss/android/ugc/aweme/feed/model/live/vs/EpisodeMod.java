package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class EpisodeMod implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodeMod> CREATOR = new C445510HSg(EpisodeMod.class);

    @SerializedName("episode_record_type")
    public int recordType;

    @SerializedName("episode_stage")
    public int stage;

    @SerializedName("episode_sub_type")
    public int subType;

    @SerializedName("episode_type")
    public int type;

    public static class EpisodeStyle {
    }

    public static class RecordType {
    }

    public static class Stage {
    }

    public static class SubType {
    }

    public static class SubTypeStr {
    }

    public static class Type {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.stage);
        parcel.writeInt(this.type);
        parcel.writeInt(this.subType);
        parcel.writeInt(this.recordType);
    }

    public EpisodeMod() {
    }

    public String getSubTypeStr() {
        int i = this.subType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "unknown";
                }
                return "vs_match";
            }
            return "pilot_file";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public EpisodeMod(Parcel parcel) {
        this.stage = parcel.readInt();
        this.type = parcel.readInt();
        this.subType = parcel.readInt();
        this.recordType = parcel.readInt();
    }
}

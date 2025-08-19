package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public class LongVideoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LongVideoStruct> CREATOR = new C445510HSg(LongVideoStruct.class);

    @SerializedName("account_type")
    public int account_type;

    @SerializedName("play_aweme_id")
    public String aid;

    @SerializedName("guide_schema")
    public String guideSchema;

    @SerializedName("guide_type")
    public int guideType;

    @SerializedName("play_highlight_episode_id")
    public String highlightId;

    @SerializedName("intro")
    public String intro;

    @SerializedName("intro_schema")
    public String introSchema;

    @SerializedName("lvideo_count")
    public int lVideoCount;

    @SerializedName("notice")
    public String notice;

    @SerializedName("show_vv")
    public boolean showVV;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.account_type);
        parcel.writeString(this.notice);
        parcel.writeString(this.intro);
        parcel.writeString(this.introSchema);
        parcel.writeByte(this.showVV ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.lVideoCount);
        parcel.writeString(this.guideSchema);
        parcel.writeInt(this.guideType);
        parcel.writeString(this.aid);
        parcel.writeString(this.highlightId);
    }

    public LongVideoStruct() {
    }

    public LongVideoStruct(Parcel parcel) {
        boolean z;
        this.account_type = parcel.readInt();
        this.notice = parcel.readString();
        this.intro = parcel.readString();
        this.introSchema = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showVV = z;
        this.lVideoCount = parcel.readInt();
        this.guideSchema = parcel.readString();
        this.guideType = parcel.readInt();
        this.aid = parcel.readString();
        this.highlightId = parcel.readString();
    }
}

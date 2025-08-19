package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.ugc.aweme.creative.RapidRedPacketModel;
import com.ss.ugc.aweme.creative.RedPacketModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class RedPacketModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<RedPacketModel> CREATOR = new Parcelable.Creator<RedPacketModel>() { // from class: X.0TNk
        @Override // android.os.Parcelable.Creator
        public final RedPacketModel[] newArray(int i) {
            return new RedPacketModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RedPacketModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RedPacketModel((RedPacketInfo) parcel.readParcelable(RedPacketModel.class.getClassLoader()), (RapidRedPacketModel) parcel.readParcelable(RedPacketModel.class.getClassLoader()));
        }
    };

    @SerializedName("rapid_red_packet_info")
    public RapidRedPacketModel rapidRedPacketInfo;

    @SerializedName("red_packet_info")
    public RedPacketInfo redPacketInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.redPacketInfo, i);
        dest.writeParcelable(this.rapidRedPacketInfo, i);
    }

    public final RapidRedPacketModel getRapidRedPacketInfo() {
        return this.rapidRedPacketInfo;
    }

    public final RedPacketInfo getRedPacketInfo() {
        return this.redPacketInfo;
    }

    public RedPacketModel() {
        this(null, null);
    }

    public final void setRapidRedPacketInfo(RapidRedPacketModel rapidRedPacketModel) {
        this.rapidRedPacketInfo = rapidRedPacketModel;
    }

    public final void setRedPacketInfo(RedPacketInfo redPacketInfo) {
        this.redPacketInfo = redPacketInfo;
    }

    public RedPacketModel(RedPacketInfo redPacketInfo, RapidRedPacketModel rapidRedPacketModel) {
        this.redPacketInfo = redPacketInfo;
        this.rapidRedPacketInfo = rapidRedPacketModel;
    }
}

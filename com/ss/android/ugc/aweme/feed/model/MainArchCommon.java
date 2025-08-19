package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class MainArchCommon implements Serializable, Parcelable {
    public static final Parcelable.Creator<MainArchCommon> CREATOR = new C445510HSg(MainArchCommon.class);

    @SerializedName("digg_alienation_info")
    public DiggAlienationInfo diggAlienationInfo;

    @SerializedName("has_transcribe")
    public boolean hasTranscribe;

    @SerializedName("interact_light_info")
    public Double interactLightInfo;

    @SerializedName("message_light_info")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public MessageLightInfo messageLightInfo;

    @SerializedName("music_detail_fail_reason")
    public String musicDetailFailReason;

    @SerializedName("music_detail_fail_toast")
    public String musicDetailFailToast;

    @SerializedName("music_detail_fail_type")
    public int musicDetailFailType;

    @SerializedName("top_light_info")
    public float topLightInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.hasTranscribe ? (byte) 1 : (byte) 0);
        parcel.writeString(this.musicDetailFailReason);
        parcel.writeString(this.musicDetailFailToast);
        parcel.writeInt(this.musicDetailFailType);
        parcel.writeParcelable(this.diggAlienationInfo, i);
        parcel.writeParcelable(this.messageLightInfo, i);
        if (this.interactLightInfo == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.interactLightInfo.doubleValue());
        }
        parcel.writeFloat(this.topLightInfo);
    }

    public MainArchCommon() {
    }

    public MainArchCommon(Parcel parcel) {
        boolean z;
        Double dValueOf;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasTranscribe = z;
        this.musicDetailFailReason = parcel.readString();
        this.musicDetailFailToast = parcel.readString();
        this.musicDetailFailType = parcel.readInt();
        this.diggAlienationInfo = (DiggAlienationInfo) parcel.readParcelable(DiggAlienationInfo.class.getClassLoader());
        this.messageLightInfo = (MessageLightInfo) parcel.readParcelable(MessageLightInfo.class.getClassLoader());
        if (parcel.readByte() == 0) {
            dValueOf = null;
        } else {
            dValueOf = Double.valueOf(parcel.readDouble());
        }
        this.interactLightInfo = dValueOf;
        this.topLightInfo = parcel.readFloat();
    }
}

package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class FeedEventCardInfo implements Serializable, Parcelable {

    @SerializedName("business_id")
    public String businessId;

    @SerializedName("client_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public FeedEventCardClientData clientData;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("fe_data")
    public String feData;

    @SerializedName("feed_card_template")
    public FeedCardTemplateInfo feedCardTemplate;

    @SerializedName("is_feed_card_template")
    public boolean isFeedCardTemplate;

    @SerializedName("is_video_playable")
    public boolean isVideoPlayable;

    @SerializedName("main_fall_feed_card_scene")
    public String mainFallFeedCardScene;

    @SerializedName("schema")
    public String schema;

    @SerializedName("setting_key")
    public String settingKey;
    public static final Parcelable.Creator<FeedEventCardInfo> CREATOR = new C445510HSg(FeedEventCardInfo.class);
    public static final ProtoAdapter<FeedEventCardInfo> ADAPTER = new ProtobufFeedEventCardInfoV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.clientData, i);
        parcel.writeString(this.settingKey);
        parcel.writeString(this.schema);
        parcel.writeString(this.feData);
        parcel.writeString(this.extra);
        parcel.writeParcelable(this.feedCardTemplate, i);
        parcel.writeByte(this.isFeedCardTemplate ? (byte) 1 : (byte) 0);
        parcel.writeString(this.businessId);
        parcel.writeByte(this.isVideoPlayable ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mainFallFeedCardScene);
    }

    public FeedEventCardInfo() {
    }

    public FeedEventCardInfo(Parcel parcel) {
        boolean z;
        this.clientData = (FeedEventCardClientData) parcel.readParcelable(FeedEventCardClientData.class.getClassLoader());
        this.settingKey = parcel.readString();
        this.schema = parcel.readString();
        this.feData = parcel.readString();
        this.extra = parcel.readString();
        this.feedCardTemplate = (FeedCardTemplateInfo) parcel.readParcelable(FeedCardTemplateInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isFeedCardTemplate = z;
        this.businessId = parcel.readString();
        this.isVideoPlayable = parcel.readByte() != 0;
        this.mainFallFeedCardScene = parcel.readString();
    }
}

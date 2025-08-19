package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class AdFeedLynxCard implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdFeedLynxCard> CREATOR = new C445510HSg(AdFeedLynxCard.class);

    @SerializedName("feed_card_type")
    public int cardType;

    @SerializedName("fe_data")
    public String feData;

    @SerializedName("schema")
    public String schema;

    @SerializedName("setting_key")
    public String settingKey;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.cardType);
        parcel.writeString(this.schema);
        parcel.writeString(this.feData);
        parcel.writeString(this.settingKey);
    }

    public AdFeedLynxCard() {
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final String getFeData() {
        return this.feData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSettingKey() {
        return this.settingKey;
    }

    public final boolean checkSelf() {
        String str;
        String str2 = this.schema;
        if (str2 == null || str2.length() == 0 || (str = this.feData) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final FeedEventCardInfo toFeedEventCardInfo() {
        FeedEventCardInfo feedEventCardInfo = new FeedEventCardInfo();
        feedEventCardInfo.schema = this.schema;
        feedEventCardInfo.feData = this.feData;
        feedEventCardInfo.settingKey = this.settingKey;
        return feedEventCardInfo;
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setFeData(String str) {
        this.feData = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSettingKey(String str) {
        this.settingKey = str;
    }

    public AdFeedLynxCard(Parcel parcel) {
        this.cardType = parcel.readInt();
        this.schema = parcel.readString();
        this.feData = parcel.readString();
        this.settingKey = parcel.readString();
    }
}

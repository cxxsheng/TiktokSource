package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class CardEntry implements Serializable, Cloneable, Parcelable {
    public static final Parcelable.Creator<CardEntry> CREATOR = new C445510HSg(CardEntry.class);

    @SerializedName("card_category")
    public String cardCategory;

    @SerializedName("card_data")
    public String cardData;

    @SerializedName("card_id")
    public String cardId;

    @SerializedName("diamond_data")
    public CardEntryDiamondStruct diamondStruct;

    @SerializedName("edit_page_info")
    public EditPageInfoStruct editPageInfo;

    @SerializedName("event_params")
    public String eventParams;

    @SerializedName("goto_url")
    public String gotoUrl;

    @SerializedName("icon_dark")
    public UrlModel iconDark;

    @SerializedName("icon_light")
    public UrlModel iconLight;

    @SerializedName("sub_title")
    public String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.cardCategory);
        parcel.writeString(this.cardId);
        parcel.writeString(this.gotoUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeParcelable(this.iconDark, i);
        parcel.writeParcelable(this.iconLight, i);
        parcel.writeString(this.cardData);
        parcel.writeParcelable(this.editPageInfo, i);
        parcel.writeString(this.eventParams);
        parcel.writeParcelable(this.diamondStruct, i);
    }

    public CardEntry() {
    }

    public CardEntry(Parcel parcel) {
        this.type = parcel.readInt();
        this.cardCategory = parcel.readString();
        this.cardId = parcel.readString();
        this.gotoUrl = parcel.readString();
        this.title = parcel.readString();
        this.subtitle = parcel.readString();
        this.iconDark = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.iconLight = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.cardData = parcel.readString();
        this.editPageInfo = (EditPageInfoStruct) parcel.readParcelable(EditPageInfoStruct.class.getClassLoader());
        this.eventParams = parcel.readString();
        this.diamondStruct = (CardEntryDiamondStruct) parcel.readParcelable(CardEntryDiamondStruct.class.getClassLoader());
    }
}

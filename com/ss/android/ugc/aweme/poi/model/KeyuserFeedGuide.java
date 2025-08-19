package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class KeyuserFeedGuide implements Serializable, Parcelable {
    public static final Parcelable.Creator<KeyuserFeedGuide> CREATOR = new C445510HSg(KeyuserFeedGuide.class);

    @SerializedName("button_text")
    public final KeyuserFeedGuideText buttonText;

    @SerializedName("card_type")
    public final String cardType;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("icon_desc")
    public final KeyuserFeedGuideText iconDesc;

    @SerializedName("schema_url")
    public final String schemaUrl;

    @SerializedName("times")
    public final long times;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final KeyuserFeedGuide copy(long j, String str, String str2, String str3, KeyuserFeedGuideText keyuserFeedGuideText, KeyuserFeedGuideText keyuserFeedGuideText2, UrlModel urlModel) {
        return new KeyuserFeedGuide(j, str, str2, str3, keyuserFeedGuideText, keyuserFeedGuideText2, urlModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyuserFeedGuide)) {
            return false;
        }
        KeyuserFeedGuide keyuserFeedGuide = (KeyuserFeedGuide) obj;
        return this.times == keyuserFeedGuide.times && Intrinsics.areEqual(this.cardType, keyuserFeedGuide.cardType) && Intrinsics.areEqual(this.title, keyuserFeedGuide.title) && Intrinsics.areEqual(this.schemaUrl, keyuserFeedGuide.schemaUrl) && Intrinsics.areEqual(this.iconDesc, keyuserFeedGuide.iconDesc) && Intrinsics.areEqual(this.buttonText, keyuserFeedGuide.buttonText) && Intrinsics.areEqual(this.icon, keyuserFeedGuide.icon);
    }

    public int hashCode() {
        long j = this.times;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.cardType;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schemaUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        KeyuserFeedGuideText keyuserFeedGuideText = this.iconDesc;
        int iHashCode4 = (iHashCode3 + (keyuserFeedGuideText == null ? 0 : keyuserFeedGuideText.hashCode())) * 31;
        KeyuserFeedGuideText keyuserFeedGuideText2 = this.buttonText;
        int iHashCode5 = (iHashCode4 + (keyuserFeedGuideText2 == null ? 0 : keyuserFeedGuideText2.hashCode())) * 31;
        UrlModel urlModel = this.icon;
        return iHashCode5 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyuserFeedGuide(times=");
        sb.append(this.times);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", schemaUrl=");
        sb.append(this.schemaUrl);
        sb.append(", iconDesc=");
        sb.append(this.iconDesc);
        sb.append(", buttonText=");
        sb.append(this.buttonText);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.times);
        parcel.writeString(this.cardType);
        parcel.writeString(this.title);
        parcel.writeString(this.schemaUrl);
        parcel.writeParcelable(this.iconDesc, i);
        parcel.writeParcelable(this.buttonText, i);
        parcel.writeParcelable(this.icon, i);
    }

    public final KeyuserFeedGuideText getButtonText() {
        return this.buttonText;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final KeyuserFeedGuideText getIconDesc() {
        return this.iconDesc;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final long getTimes() {
        return this.times;
    }

    public final String getTitle() {
        return this.title;
    }

    public KeyuserFeedGuide() {
        this(0L, null, null, null, null, null, null);
    }

    public KeyuserFeedGuide(Parcel parcel) {
        this(0L, null, null, null, null, null, null);
        this.times = parcel.readLong();
        this.cardType = parcel.readString();
        this.title = parcel.readString();
        this.schemaUrl = parcel.readString();
        this.iconDesc = (KeyuserFeedGuideText) parcel.readParcelable(KeyuserFeedGuideText.class.getClassLoader());
        this.buttonText = (KeyuserFeedGuideText) parcel.readParcelable(KeyuserFeedGuideText.class.getClassLoader());
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public KeyuserFeedGuide(long j, String str, String str2, String str3, KeyuserFeedGuideText keyuserFeedGuideText, KeyuserFeedGuideText keyuserFeedGuideText2, UrlModel urlModel) {
        this.times = j;
        this.cardType = str;
        this.title = str2;
        this.schemaUrl = str3;
        this.iconDesc = keyuserFeedGuideText;
        this.buttonText = keyuserFeedGuideText2;
        this.icon = urlModel;
    }
}

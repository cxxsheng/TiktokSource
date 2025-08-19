package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.Map;

/* loaded from: classes24.dex */
public final class ConversationTopBannerConf extends IBusinessData {
    public static final Parcelable.Creator<ConversationTopBannerConf> CREATOR = new C445510HSg(ConversationTopBannerConf.class);

    @SerializedName("banner_key")
    public final String a;

    @SerializedName("texts")
    public final Map<String, String> b;

    @SerializedName("icons")
    public final Map<String, String> c;

    public ConversationTopBannerConf(Parcel parcel) {
        super(parcel);
        this.a = parcel.readString();
        this.b = parcel.readHashMap(ConversationTopBannerConf.class.getClassLoader());
        this.c = parcel.readHashMap(ConversationTopBannerConf.class.getClassLoader());
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
        parcel.writeMap(this.b);
        parcel.writeMap(this.c);
    }

    public ConversationTopBannerConf() {
    }

    public final String LIZ() {
        return this.a;
    }
}

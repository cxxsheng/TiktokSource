package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;

/* loaded from: classes21.dex */
public final class ChatRoomRouteConfig extends IBusinessData {
    public static final Parcelable.Creator<ChatRoomRouteConfig> CREATOR = new C445510HSg(ChatRoomRouteConfig.class);

    @SerializedName("schema")
    public String a;

    public ChatRoomRouteConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.readString();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
    }

    public ChatRoomRouteConfig() {
    }

    public final String getSchema() {
        return this.a;
    }
}

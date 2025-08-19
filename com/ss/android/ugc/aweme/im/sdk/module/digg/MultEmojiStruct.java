package com.ss.android.ugc.aweme.im.sdk.module.digg;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public class MultEmojiStruct extends BaseEmojiStruct {
    public static final Parcelable.Creator<MultEmojiStruct> CREATOR = new C445510HSg(MultEmojiStruct.class);
    public static final MultEmojiStruct f = new MultEmojiStruct();

    @SerializedName("display_url")
    public String e;

    public MultEmojiStruct(Parcel parcel) {
        super(parcel);
        this.e = parcel.readString();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.digg.BaseEmojiStruct, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.digg.BaseEmojiStruct, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.e);
    }

    public MultEmojiStruct() {
    }
}

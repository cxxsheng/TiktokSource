package com.ss.android.ugc.aweme.feed.model.live.tc;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class BonusCommerce implements Serializable, Parcelable {

    @SerializedName("id")
    public long id;
    public static final Parcelable.Creator<BonusCommerce> CREATOR = new C445510HSg(BonusCommerce.class);
    public static final ProtoAdapter<BonusCommerce> ADAPTER = new ProtobufBonusCommerceV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
    }

    public BonusCommerce() {
    }

    public BonusCommerce(Parcel parcel) {
        this.id = parcel.readLong();
    }
}

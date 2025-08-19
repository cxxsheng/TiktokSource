package com.bytedance.android.shopping.buynow.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.shopping.buynow.data.model.BuyNowOrderSchema;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BuyNowOrderSchema implements Parcelable {
    public static final Parcelable.Creator<BuyNowOrderSchema> CREATOR = new Parcelable.Creator<BuyNowOrderSchema>() { // from class: X.0eYv
        @Override // android.os.Parcelable.Creator
        public final BuyNowOrderSchema[] newArray(int i) {
            return new BuyNowOrderSchema[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BuyNowOrderSchema createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BuyNowOrderSchema(parcel.readString(), (EntranceInfoScene) parcel.readParcelable(BuyNowOrderSchema.class.getClassLoader()));
        }
    };
    public final String a;
    public final EntranceInfoScene b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeParcelable(this.b, i);
    }

    public BuyNowOrderSchema(String finalUrl, EntranceInfoScene entranceInfoScene) {
        Intrinsics.checkNotNullParameter(finalUrl, "finalUrl");
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        this.a = finalUrl;
        this.b = entranceInfoScene;
    }
}

package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes51.dex */
public class PriceInfo implements Parcelable {
    public static final Parcelable.Creator<PriceInfo> CREATOR = new C445510HSg(PriceInfo.class);

    @SerializedName("priceList")
    public List<StandardMoney> priceList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.priceList);
    }

    public static class StandardMoney implements Parcelable {
        public static final Parcelable.Creator<StandardMoney> CREATOR = new C445510HSg(StandardMoney.class);

        @SerializedName("currency_name")
        public String currencyName;

        @SerializedName("money")
        public long money;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.money);
            parcel.writeString(this.currencyName);
        }

        public StandardMoney() {
        }

        public StandardMoney(Parcel parcel) {
            this.money = parcel.readLong();
            this.currencyName = parcel.readString();
        }
    }

    public PriceInfo() {
    }

    public PriceInfo(Parcel parcel) {
        this.priceList = parcel.createTypedArrayList(StandardMoney.CREATOR);
    }
}

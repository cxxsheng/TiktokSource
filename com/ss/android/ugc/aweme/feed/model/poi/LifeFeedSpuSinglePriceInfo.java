package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LifeFeedSpuSinglePriceInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeFeedSpuSinglePriceInfo> CREATOR = new C445510HSg(LifeFeedSpuSinglePriceInfo.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("price")
    public Integer price;

    public final LifeFeedSpuSinglePriceInfo copy(String str, Integer num) {
        return new LifeFeedSpuSinglePriceInfo(str, num);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeFeedSpuSinglePriceInfo)) {
            return false;
        }
        LifeFeedSpuSinglePriceInfo lifeFeedSpuSinglePriceInfo = (LifeFeedSpuSinglePriceInfo) obj;
        return Intrinsics.areEqual(this.content, lifeFeedSpuSinglePriceInfo.content) && Intrinsics.areEqual(this.price, lifeFeedSpuSinglePriceInfo.price);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.price;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFeedSpuSinglePriceInfo(content=");
        sb.append(this.content);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.content);
        if (this.price == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.price.intValue());
        }
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getPrice() {
        return this.price;
    }

    public LifeFeedSpuSinglePriceInfo() {
        this(null, null);
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setPrice(Integer num) {
        this.price = num;
    }

    public LifeFeedSpuSinglePriceInfo(Parcel parcel) {
        this(null, null);
        this.content = parcel.readString();
        if (parcel.readByte() == 0) {
            this.price = null;
        } else {
            this.price = Integer.valueOf(parcel.readInt());
        }
    }

    public LifeFeedSpuSinglePriceInfo(String str, Integer num) {
        this.content = str;
        this.price = num;
    }
}

package com.ss.android.ugc.aweme.ml.infra;

import X.C1760140vnN;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes30.dex */
public final class PortraitFilterConfig implements Parcelable {
    public static final Parcelable.Creator<PortraitFilterConfig> CREATOR = new C445510HSg(PortraitFilterConfig.class);
    public static final C1760140vnN Companion = new C1760140vnN();

    @SerializedName("conditions")
    public List<PortraitConditionItem> conditions;

    @SerializedName("reverse")
    public boolean reverse;

    @SerializedName("use_in_init")
    public boolean useInInit;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.useInInit ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.reverse ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.conditions);
    }

    public PortraitFilterConfig() {
    }

    public final List<PortraitConditionItem> getConditions() {
        return this.conditions;
    }

    public final boolean getReverse() {
        return this.reverse;
    }

    public final boolean getUseInInit() {
        return this.useInInit;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterConfig(reverse=");
        sb.append(this.reverse);
        sb.append(", conditions=");
        sb.append(this.conditions);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setConditions(List<PortraitConditionItem> list) {
        this.conditions = list;
    }

    public final void setReverse(boolean z) {
        this.reverse = z;
    }

    public final void setUseInInit(boolean z) {
        this.useInInit = z;
    }

    public PortraitFilterConfig(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.useInInit = z;
        this.reverse = parcel.readByte() != 0;
        this.conditions = parcel.createTypedArrayList(PortraitConditionItem.CREATOR);
    }
}

package com.ss.android.ugc.aweme.ml.infra;

import X.C1760150vnO;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes30.dex */
public final class AnchorFilterConfig implements Parcelable {
    public static final Parcelable.Creator<AnchorFilterConfig> CREATOR = new C445510HSg(AnchorFilterConfig.class);
    public static final C1760150vnO Companion = new Object() { // from class: X.0vnO
    };

    @SerializedName("conditions")
    public List<String> conditions;

    @SerializedName("reverse")
    public boolean reverse;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.reverse ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.conditions);
    }

    public AnchorFilterConfig() {
    }

    public final List<String> getConditions() {
        return this.conditions;
    }

    public final boolean getReverse() {
        return this.reverse;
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

    public final void setConditions(List<String> list) {
        this.conditions = list;
    }

    public final void setReverse(boolean z) {
        this.reverse = z;
    }

    public AnchorFilterConfig(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.reverse = z;
        this.conditions = parcel.createStringArrayList();
    }
}

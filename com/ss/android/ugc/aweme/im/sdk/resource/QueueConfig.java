package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public final class QueueConfig implements Parcelable {
    public static final Parcelable.Creator<QueueConfig> CREATOR = new C445510HSg(QueueConfig.class);

    @SerializedName("order_kind")
    public String a;

    @SerializedName("buttons")
    public List<SortButtonConfig> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeTypedList(this.b);
    }

    public QueueConfig() {
    }

    public final List<SortButtonConfig> LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public QueueConfig(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.createTypedArrayList(SortButtonConfig.CREATOR);
    }
}

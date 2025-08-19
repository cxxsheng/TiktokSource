package com.bytedance.im.core.abtest;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes30.dex */
public final class ContinueConfirmConfig implements Parcelable {
    public static final Parcelable.Creator<ContinueConfirmConfig> CREATOR = new C445510HSg(ContinueConfirmConfig.class);

    @SerializedName("enable_filter")
    public boolean a;

    @SerializedName("limit_number")
    public int b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.b);
    }

    public final boolean LIZ() {
        return this.a;
    }

    public final int LIZIZ() {
        return this.b;
    }

    public ContinueConfirmConfig() {
        this.a = true;
        this.b = 20;
    }

    public final void setEnableFilterContinueMsgList(boolean z) {
        this.a = z;
    }

    public ContinueConfirmConfig(Parcel parcel) {
        this.a = true;
        this.b = 20;
        this.a = parcel.readByte() != 0;
        this.b = parcel.readInt();
    }
}

package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DegradeConfig implements Parcelable {
    public static final Parcelable.Creator<DegradeConfig> CREATOR = new C445510HSg(DegradeConfig.class);

    @SerializedName("battery_level")
    public Integer batteryLevel;

    @SerializedName("disable")
    public boolean disable;

    @SerializedName("flag_level")
    public JsonObject flagLevel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Integer getBatteryLevel() {
        return this.batteryLevel;
    }

    public final boolean getDisable() {
        return this.disable;
    }

    public final JsonObject getFlagLevel() {
        return this.flagLevel;
    }

    public String toString() {
        return super.toString();
    }

    public DegradeConfig() {
        this.flagLevel = new JsonObject();
    }

    public final void setBatteryLevel(Integer num) {
        this.batteryLevel = num;
    }

    public final void setDisable(boolean z) {
        this.disable = z;
    }

    public final void setFlagLevel(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<set-?>");
        this.flagLevel = jsonObject;
    }

    public DegradeConfig(Parcel parcel) {
        boolean z;
        Integer numValueOf;
        this.flagLevel = new JsonObject();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disable = z;
        this.flagLevel = (JsonObject) GsonUtil.fromJson(parcel.readString(), JsonObject.class);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.batteryLevel = numValueOf;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String json;
        parcel.writeByte(this.disable ? (byte) 1 : (byte) 0);
        JsonObject jsonObject = this.flagLevel;
        if (jsonObject == null) {
            json = null;
        } else {
            json = GsonUtil.toJson(jsonObject);
        }
        parcel.writeString(json);
        if (this.batteryLevel == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.batteryLevel.intValue());
        }
    }
}

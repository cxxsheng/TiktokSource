package com.ss.android.ugc.aweme.im.sdk.chat.playpanel;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes12.dex */
public final class ConfigFeature implements Serializable, Parcelable {
    public static final Parcelable.Creator<ConfigFeature> CREATOR = new C445510HSg(ConfigFeature.class);

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("invoke_type")
    public Integer invokeType;

    @SerializedName("schema")
    public String schema;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.invokeType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.invokeType.intValue());
        }
        parcel.writeString(this.schema);
        parcel.writeMap(this.extra);
    }

    public ConfigFeature() {
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Integer getInvokeType() {
        return this.invokeType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setInvokeType(Integer num) {
        this.invokeType = num;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public ConfigFeature(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.invokeType = numValueOf;
        this.schema = parcel.readString();
        this.extra = parcel.readHashMap(ConfigFeature.class.getClassLoader());
    }
}

package com.ss.android.ugc.aweme.im.sdk.chat.playpanel;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class DynamicConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<DynamicConfig> CREATOR = new C445510HSg(DynamicConfig.class);

    @SerializedName("is_content_replace")
    public Boolean isContentReplace;

    @SerializedName("key")
    public String key;

    @SerializedName("policy")
    public Integer policy;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.policy == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.policy.intValue());
        }
        parcel.writeString(this.key);
        if (this.isContentReplace == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isContentReplace.booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public DynamicConfig() {
    }

    public final String getKey() {
        return this.key;
    }

    public final Integer getPolicy() {
        return this.policy;
    }

    public final Boolean isContentReplace() {
        return this.isContentReplace;
    }

    public final void setContentReplace(Boolean bool) {
        this.isContentReplace = bool;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setPolicy(Integer num) {
        this.policy = num;
    }

    public DynamicConfig(Parcel parcel) {
        boolean z;
        if (parcel.readByte() == 0) {
            this.policy = null;
        } else {
            this.policy = Integer.valueOf(parcel.readInt());
        }
        this.key = parcel.readString();
        if (parcel.readByte() == 0) {
            this.isContentReplace = null;
            return;
        }
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isContentReplace = Boolean.valueOf(z);
    }
}

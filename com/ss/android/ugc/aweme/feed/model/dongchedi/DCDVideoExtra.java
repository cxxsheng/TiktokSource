package com.ss.android.ugc.aweme.feed.model.dongchedi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class DCDVideoExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<DCDVideoExtra> CREATOR = new C445510HSg(DCDVideoExtra.class);

    @SerializedName("desc")
    public String desc;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.schema);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
    }

    public DCDVideoExtra() {
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public DCDVideoExtra(Parcel parcel) {
        this.schema = parcel.readString();
        this.title = parcel.readString();
        this.desc = parcel.readString();
    }
}

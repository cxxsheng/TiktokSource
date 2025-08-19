package com.ss.android.ugc.aweme.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes14.dex */
public final class AutoMixAuthorInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AutoMixAuthorInfo> CREATOR = new C445510HSg(AutoMixAuthorInfo.class);

    @SerializedName("schema_url")
    public String schemaUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.schemaUrl);
    }

    public AutoMixAuthorInfo() {
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setSchemaUrl(String str) {
        this.schemaUrl = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public AutoMixAuthorInfo(Parcel parcel) {
        this.title = parcel.readString();
        this.schemaUrl = parcel.readString();
    }
}

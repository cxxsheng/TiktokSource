package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class PreviewMeta implements Serializable, Parcelable {
    public static final Parcelable.Creator<PreviewMeta> CREATOR = new C445510HSg(PreviewMeta.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("host")
    public MetaHostInfo host;

    @SerializedName("type")
    public int type;

    public static final class Type {
        public static final Type INSTANCE = new Type();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.host, i);
        parcel.writeString(this.content);
    }

    public PreviewMeta() {
    }

    public final String getContent() {
        return this.content;
    }

    public final MetaHostInfo getHost() {
        return this.host;
    }

    public final int getType() {
        return this.type;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setHost(MetaHostInfo metaHostInfo) {
        this.host = metaHostInfo;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public PreviewMeta(Parcel parcel) {
        this.type = parcel.readInt();
        this.host = (MetaHostInfo) parcel.readParcelable(MetaHostInfo.class.getClassLoader());
        this.content = parcel.readString();
    }
}

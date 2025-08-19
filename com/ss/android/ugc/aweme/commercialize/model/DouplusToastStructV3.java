package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class DouplusToastStructV3 implements Serializable, Parcelable {
    public static final Parcelable.Creator<DouplusToastStructV3> CREATOR = new C445510HSg(DouplusToastStructV3.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("content_id")
    public long contentId;

    @SerializedName("id")
    public long id;

    @SerializedName("redirect_url")
    public String redirectUrl;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeLong(this.contentId);
        parcel.writeInt(this.type);
        parcel.writeString(this.content);
        parcel.writeString(this.redirectUrl);
    }

    public DouplusToastStructV3() {
    }

    public DouplusToastStructV3(Parcel parcel) {
        this.id = parcel.readLong();
        this.contentId = parcel.readLong();
        this.type = parcel.readInt();
        this.content = parcel.readString();
        this.redirectUrl = parcel.readString();
    }
}

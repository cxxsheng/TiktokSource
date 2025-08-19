package com.ss.android.ugc.aweme.editSticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RecCoverTitleBean implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecCoverTitleBean> CREATOR = new Parcelable.Creator<RecCoverTitleBean>() { // from class: X.0T0b
        @Override // android.os.Parcelable.Creator
        public final RecCoverTitleBean[] newArray(int i) {
            return new RecCoverTitleBean[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecCoverTitleBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RecCoverTitleBean(parcel.readLong(), parcel.readString());
        }
    };

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("id")
    public long id;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.id);
        dest.writeString(this.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final long getId() {
        return this.id;
    }

    public RecCoverTitleBean() {
        this(0L, "");
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public RecCoverTitleBean(long j, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.id = j;
        this.content = content;
    }
}

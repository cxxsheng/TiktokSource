package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.model.GifSmallEmojiInfo;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.Map;

/* loaded from: classes24.dex */
public final class ImAnimateEmojiResource extends IBusinessData {
    public static final Parcelable.Creator<ImAnimateEmojiResource> CREATOR = new C445510HSg(ImAnimateEmojiResource.class);

    @SerializedName("android_emoji_id")
    public final long a;

    @SerializedName("animate_resource_url")
    public final String b;

    @SerializedName("animate_version")
    public final int c;

    @SerializedName("animate_resource_map")
    public final Map<String, GifSmallEmojiInfo> d;

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeMap(this.d);
    }

    public final Map<String, GifSmallEmojiInfo> LIZ() {
        return this.d;
    }

    public final long LIZIZ() {
        return this.a;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final int LIZLLL() {
        return this.c;
    }

    public ImAnimateEmojiResource() {
        this.a = -1L;
        this.c = -1;
    }

    public ImAnimateEmojiResource(Parcel parcel) {
        super(parcel);
        this.a = -1L;
        this.c = -1;
        this.a = parcel.readLong();
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readHashMap(ImAnimateEmojiResource.class.getClassLoader());
    }
}

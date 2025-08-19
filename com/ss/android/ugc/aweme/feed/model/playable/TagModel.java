package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TagModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<TagModel> CREATOR = new C445510HSg(TagModel.class);

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final TagModel copy(String str, String str2) {
        return new TagModel(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagModel)) {
            return false;
        }
        TagModel tagModel = (TagModel) obj;
        return Intrinsics.areEqual(this.title, tagModel.title) && Intrinsics.areEqual(this.backgroundColor, tagModel.backgroundColor);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagModel(title=");
        sb.append(this.title);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.backgroundColor);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getTitle() {
        return this.title;
    }

    public TagModel() {
        this(null, null);
    }

    public TagModel(Parcel parcel) {
        this(null, null);
        this.title = parcel.readString();
        this.backgroundColor = parcel.readString();
    }

    public TagModel(String str, String str2) {
        this.title = str;
        this.backgroundColor = str2;
    }
}

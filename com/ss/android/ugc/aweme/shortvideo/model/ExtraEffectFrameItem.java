package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ExtraEffectFrameItem implements Serializable, Parcelable {
    public static final Parcelable.Creator<ExtraEffectFrameItem> CREATOR = new Creator();

    @SerializedName("height")
    public int height;

    @SerializedName("mime_type")
    public int mimeType;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("width")
    public int width;

    public final ExtraEffectFrameItem copy(String str, int i, int i2, int i3) {
        return new ExtraEffectFrameItem(str, i, i2, i3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraEffectFrameItem)) {
            return false;
        }
        ExtraEffectFrameItem extraEffectFrameItem = (ExtraEffectFrameItem) obj;
        return Intrinsics.areEqual(this.path, extraEffectFrameItem.path) && this.width == extraEffectFrameItem.width && this.height == extraEffectFrameItem.height && this.mimeType == extraEffectFrameItem.mimeType;
    }

    public int hashCode() {
        String str = this.path;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.width) * 31) + this.height) * 31) + this.mimeType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraEffectFrameItem(path=");
        sb.append(this.path);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", mimeType=");
        sb.append(this.mimeType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.path);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeInt(this.mimeType);
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getMimeType() {
        return this.mimeType;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getWidth() {
        return this.width;
    }

    public ExtraEffectFrameItem() {
        this(null, 0, 0, 0);
    }

    public static final class Creator implements Parcelable.Creator<ExtraEffectFrameItem> {
        @Override // android.os.Parcelable.Creator
        public final ExtraEffectFrameItem[] newArray(int i) {
            return new ExtraEffectFrameItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ExtraEffectFrameItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExtraEffectFrameItem(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setMimeType(int i) {
        this.mimeType = i;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public ExtraEffectFrameItem(String str, int i, int i2, int i3) {
        this.path = str;
        this.width = i;
        this.height = i2;
        this.mimeType = i3;
    }
}

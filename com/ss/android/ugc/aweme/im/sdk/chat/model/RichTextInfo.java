package com.ss.android.ugc.aweme.im.sdk.chat.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RichTextInfo implements Parcelable, Serializable {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName("info")
    public HashMap<String, String> info;

    @SerializedName("infoType")
    public int infoType;

    @SerializedName("length")
    public int length;

    @SerializedName("location")
    public int location;

    public final RichTextInfo copy(HashMap<String, String> map, int i, int i2, int i3) {
        return new RichTextInfo(map, i, i2, i3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RichTextInfo)) {
            return false;
        }
        RichTextInfo richTextInfo = (RichTextInfo) obj;
        return Intrinsics.areEqual(this.info, richTextInfo.info) && this.infoType == richTextInfo.infoType && this.location == richTextInfo.location && this.length == richTextInfo.length;
    }

    public int hashCode() {
        HashMap<String, String> map = this.info;
        return ((((((map == null ? 0 : map.hashCode()) * 31) + this.infoType) * 31) + this.location) * 31) + this.length;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichTextInfo(info=");
        sb.append(this.info);
        sb.append(", infoType=");
        sb.append(this.infoType);
        sb.append(", location=");
        sb.append(this.location);
        sb.append(", length=");
        sb.append(this.length);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, String> getInfo() {
        return this.info;
    }

    public final int getInfoType() {
        return this.infoType;
    }

    public final int getLength() {
        return this.length;
    }

    public final int getLocation() {
        return this.location;
    }

    public RichTextInfo() {
        this(null, -1, -1, 0);
    }

    public static final class CREATOR implements Parcelable.Creator<RichTextInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RichTextInfo[] newArray(int i) {
            return new RichTextInfo[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RichTextInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RichTextInfo(parcel);
        }
    }

    public final void setInfo(HashMap<String, String> map) {
        this.info = map;
    }

    public final void setInfoType(int i) {
        this.infoType = i;
    }

    public final void setLength(int i) {
        this.length = i;
    }

    public final void setLocation(int i) {
        this.location = i;
    }

    public RichTextInfo(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        HashMap map = new HashMap();
        Bundle bundle = parcel.readBundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    map.put(str, obj);
                }
            }
        }
        this(map, parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Bundle bundle = new Bundle();
        HashMap<String, String> map = this.info;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
        }
        parcel.writeBundle(bundle);
        parcel.writeInt(this.infoType);
        parcel.writeInt(this.location);
        parcel.writeInt(this.length);
    }

    public RichTextInfo(HashMap<String, String> map, int i, int i2, int i3) {
        this.info = map;
        this.infoType = i;
        this.location = i2;
        this.length = i3;
    }
}

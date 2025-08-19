package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiSpuTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiSpuTag> CREATOR = new C445510HSg(PoiSpuTag.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("tag_type")
    public final Integer tagType;

    public final PoiSpuTag copy(Integer num, String str) {
        return new PoiSpuTag(num, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpuTag)) {
            return false;
        }
        PoiSpuTag poiSpuTag = (PoiSpuTag) obj;
        return Intrinsics.areEqual(this.tagType, poiSpuTag.tagType) && Intrinsics.areEqual(this.content, poiSpuTag.content);
    }

    public int hashCode() {
        Integer num = this.tagType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.content;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSpuTag(tagType=");
        sb.append(this.tagType);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.tagType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.tagType.intValue());
        }
        parcel.writeString(this.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getTagType() {
        return this.tagType;
    }

    public PoiSpuTag() {
        this(null, null);
    }

    public PoiSpuTag(Parcel parcel) {
        this(null, null);
        if (parcel.readByte() == 0) {
            this.tagType = null;
        } else {
            this.tagType = Integer.valueOf(parcel.readInt());
        }
        this.content = parcel.readString();
    }

    public PoiSpuTag(Integer num, String str) {
        this.tagType = num;
        this.content = str;
    }
}

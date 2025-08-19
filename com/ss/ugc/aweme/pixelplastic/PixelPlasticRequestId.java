package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticRequestId;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PixelPlasticRequestId implements Parcelable, Serializable {
    public static final Parcelable.Creator<PixelPlasticRequestId> CREATOR = new Parcelable.Creator<PixelPlasticRequestId>() { // from class: X.03WK
        @Override // android.os.Parcelable.Creator
        public final PixelPlasticRequestId[] newArray(int i) {
            return new PixelPlasticRequestId[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PixelPlasticRequestId createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new PixelPlasticRequestId(string, lValueOf);
        }
    };

    @SerializedName("template_id")
    public String templateId;

    @SerializedName("type")
    public Long type;

    public final PixelPlasticRequestId copy(String str, Long l) {
        return new PixelPlasticRequestId(str, l);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PixelPlasticRequestId)) {
            return false;
        }
        PixelPlasticRequestId pixelPlasticRequestId = (PixelPlasticRequestId) obj;
        return Intrinsics.areEqual(this.templateId, pixelPlasticRequestId.templateId) && Intrinsics.areEqual(this.type, pixelPlasticRequestId.type);
    }

    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.type;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PixelPlasticRequestId(templateId=");
        sb.append(this.templateId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        Long l = this.type;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final Long getType() {
        return this.type;
    }

    public PixelPlasticRequestId() {
        this(null, null);
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setType(Long l) {
        this.type = l;
    }

    public PixelPlasticRequestId(String str, Long l) {
        this.templateId = str;
        this.type = l;
    }
}

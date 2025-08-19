package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AnchorPostExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<AnchorPostExtra> CREATOR = new C445510HSg(AnchorPostExtra.class);

    @SerializedName("anchor_content")
    public final String anchorContent;

    @SerializedName("is_recommend")
    public final Boolean isRecommend;

    public final AnchorPostExtra copy(Boolean bool, String str) {
        return new AnchorPostExtra(bool, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorPostExtra)) {
            return false;
        }
        AnchorPostExtra anchorPostExtra = (AnchorPostExtra) obj;
        return Intrinsics.areEqual(this.isRecommend, anchorPostExtra.isRecommend) && Intrinsics.areEqual(this.anchorContent, anchorPostExtra.anchorContent);
    }

    public int hashCode() {
        Boolean bool = this.isRecommend;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.anchorContent;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorPostExtra(isRecommend=");
        sb.append(this.isRecommend);
        sb.append(", anchorContent=");
        sb.append(this.anchorContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        if (this.isRecommend == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.isRecommend.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.anchorContent);
    }

    public final String getAnchorContent() {
        return this.anchorContent;
    }

    public final Boolean isRecommend() {
        return this.isRecommend;
    }

    public AnchorPostExtra() {
        this(Boolean.FALSE, "{}");
    }

    public AnchorPostExtra(Parcel parcel) {
        boolean z;
        this(Boolean.FALSE, "{}");
        if (parcel.readByte() == 0) {
            this.isRecommend = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.isRecommend = Boolean.valueOf(z);
        }
        this.anchorContent = parcel.readString();
    }

    public AnchorPostExtra(Boolean bool, String str) {
        this.isRecommend = bool;
        this.anchorContent = str;
    }
}

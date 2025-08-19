package com.ss.android.ugc.aweme.poi.model;

import X.C1919750zwo;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PoiSchema implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiSchema> CREATOR = new C445510HSg(PoiSchema.class);
    public static final C1919750zwo Companion = new Object() { // from class: X.0zwo
    };

    @SerializedName("open_url")
    public final String openUrl;

    @SerializedName("type")
    public final int type;

    public final PoiSchema copy(int i, String str) {
        return new PoiSchema(i, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSchema)) {
            return false;
        }
        PoiSchema poiSchema = (PoiSchema) obj;
        return this.type == poiSchema.type && Intrinsics.areEqual(this.openUrl, poiSchema.openUrl);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.openUrl;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSchema(type=");
        sb.append(this.type);
        sb.append(", openUrl=");
        sb.append(this.openUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.openUrl);
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final int getType() {
        return this.type;
    }

    public PoiSchema() {
        this(0, null);
    }

    public PoiSchema(Parcel parcel) {
        this(0, null);
        this.type = parcel.readInt();
        this.openUrl = parcel.readString();
    }

    public PoiSchema(int i, String str) {
        this.type = i;
        this.openUrl = str;
    }
}

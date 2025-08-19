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
public final class AppInfoModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<AppInfoModel> CREATOR = new C445510HSg(AppInfoModel.class);

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("type")
    public final Integer type;

    @SerializedName("unit")
    public final String unit;

    @SerializedName("value")
    public final Float value;

    public final AppInfoModel copy(Float f, String str, String str2, Integer num) {
        return new AppInfoModel(f, str, str2, num);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppInfoModel)) {
            return false;
        }
        AppInfoModel appInfoModel = (AppInfoModel) obj;
        return Intrinsics.areEqual((Object) this.value, (Object) appInfoModel.value) && Intrinsics.areEqual(this.unit, appInfoModel.unit) && Intrinsics.areEqual(this.title, appInfoModel.title) && Intrinsics.areEqual(this.type, appInfoModel.type);
    }

    public int hashCode() {
        Float f = this.value;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        String str = this.unit;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.type;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppInfoModel(value=");
        sb.append(this.value);
        sb.append(", unit=");
        sb.append(this.unit);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.value == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.value.floatValue());
        }
        parcel.writeString(this.unit);
        parcel.writeString(this.title);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUnit() {
        return this.unit;
    }

    public final Float getValue() {
        return this.value;
    }

    public AppInfoModel() {
        this(null, null, null, null);
    }

    public AppInfoModel(Parcel parcel) {
        this(null, null, null, null);
        if (parcel.readByte() == 0) {
            this.value = null;
        } else {
            this.value = Float.valueOf(parcel.readFloat());
        }
        this.unit = parcel.readString();
        this.title = parcel.readString();
        if (parcel.readByte() == 0) {
            this.type = null;
        } else {
            this.type = Integer.valueOf(parcel.readInt());
        }
    }

    public AppInfoModel(Float f, String str, String str2, Integer num) {
        this.value = f;
        this.unit = str;
        this.title = str2;
        this.type = num;
    }
}

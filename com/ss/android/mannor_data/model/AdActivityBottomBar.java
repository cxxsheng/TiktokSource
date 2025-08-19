package com.ss.android.mannor_data.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdActivityBottomBar implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdActivityBottomBar> CREATOR = new C445510HSg(AdActivityBottomBar.class);

    @SerializedName("show_second")
    public final Integer showSecond;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final AdActivityBottomBar copy(String str, Integer num) {
        return new AdActivityBottomBar(str, num);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdActivityBottomBar)) {
            return false;
        }
        AdActivityBottomBar adActivityBottomBar = (AdActivityBottomBar) obj;
        return Intrinsics.areEqual(this.title, adActivityBottomBar.title) && Intrinsics.areEqual(this.showSecond, adActivityBottomBar.showSecond);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.showSecond;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdActivityBottomBar(title=");
        sb.append((Object) this.title);
        sb.append(", showSecond=");
        sb.append(this.showSecond);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        if (this.showSecond == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.showSecond.intValue());
        }
    }

    public final Integer getShowSecond() {
        return this.showSecond;
    }

    public final String getTitle() {
        return this.title;
    }

    public AdActivityBottomBar() {
        this(null, null);
    }

    public AdActivityBottomBar(Parcel parcel) {
        this(null, null);
        this.title = parcel.readString();
        if (parcel.readByte() == 0) {
            this.showSecond = null;
        } else {
            this.showSecond = Integer.valueOf(parcel.readInt());
        }
    }

    public AdActivityBottomBar(String str, Integer num) {
        this.title = str;
        this.showSecond = num;
    }
}

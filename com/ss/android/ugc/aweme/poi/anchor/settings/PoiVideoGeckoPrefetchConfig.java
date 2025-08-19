package com.ss.android.ugc.aweme.poi.anchor.settings;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiVideoGeckoPrefetchConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiVideoGeckoPrefetchConfig> CREATOR = new C445510HSg(PoiVideoGeckoPrefetchConfig.class);

    @SerializedName("enable_prefetch_poi_video_source")
    public final Boolean enableGeckoPrefetchOnLaunch;

    public final PoiVideoGeckoPrefetchConfig copy(Boolean bool) {
        return new PoiVideoGeckoPrefetchConfig(bool);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiVideoGeckoPrefetchConfig) && Intrinsics.areEqual(this.enableGeckoPrefetchOnLaunch, ((PoiVideoGeckoPrefetchConfig) obj).enableGeckoPrefetchOnLaunch);
    }

    public int hashCode() {
        Boolean bool = this.enableGeckoPrefetchOnLaunch;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiVideoGeckoPrefetchConfig(enableGeckoPrefetchOnLaunch=");
        sb.append(this.enableGeckoPrefetchOnLaunch);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        if (this.enableGeckoPrefetchOnLaunch == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.enableGeckoPrefetchOnLaunch.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
    }

    public final Boolean getEnableGeckoPrefetchOnLaunch() {
        return this.enableGeckoPrefetchOnLaunch;
    }

    public PoiVideoGeckoPrefetchConfig() {
        this(Boolean.FALSE);
    }

    public PoiVideoGeckoPrefetchConfig(Boolean bool) {
        this.enableGeckoPrefetchOnLaunch = bool;
    }

    public PoiVideoGeckoPrefetchConfig(Parcel parcel) {
        this(Boolean.FALSE);
        if (parcel.readByte() == 0) {
            this.enableGeckoPrefetchOnLaunch = null;
        } else {
            this.enableGeckoPrefetchOnLaunch = Boolean.valueOf(parcel.readByte() != 0);
        }
    }
}

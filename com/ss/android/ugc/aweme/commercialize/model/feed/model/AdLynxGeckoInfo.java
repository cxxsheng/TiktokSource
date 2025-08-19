package com.ss.android.ugc.aweme.commercialize.model.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AdLynxGeckoInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdLynxGeckoInfo> CREATOR = new C445510HSg(AdLynxGeckoInfo.class);

    @SerializedName("canvas_type")
    public final int canvasType;

    @SerializedName("channel")
    public final String channel;

    public final AdLynxGeckoInfo copy(int i, String str) {
        return new AdLynxGeckoInfo(i, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdLynxGeckoInfo)) {
            return false;
        }
        AdLynxGeckoInfo adLynxGeckoInfo = (AdLynxGeckoInfo) obj;
        return this.canvasType == adLynxGeckoInfo.canvasType && Intrinsics.areEqual(this.channel, adLynxGeckoInfo.channel);
    }

    public int hashCode() {
        int i = this.canvasType * 31;
        String str = this.channel;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdLynxGeckoInfo(canvasType=");
        sb.append(this.canvasType);
        sb.append(", channel=");
        sb.append(this.channel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.canvasType);
        parcel.writeString(this.channel);
    }

    public final int getCanvasType() {
        return this.canvasType;
    }

    public final String getChannel() {
        return this.channel;
    }

    public AdLynxGeckoInfo() {
        this(-1, null);
    }

    public AdLynxGeckoInfo(Parcel parcel) {
        this(-1, null);
        this.canvasType = parcel.readInt();
        this.channel = parcel.readString();
    }

    public AdLynxGeckoInfo(int i, String str) {
        this.canvasType = i;
        this.channel = str;
    }
}

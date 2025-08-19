package com.ss.android.ugc.aweme.feed.older_guide;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class OlderGuideConfig implements Parcelable {
    public static final Parcelable.Creator<OlderGuideConfig> CREATOR = new Parcelable.Creator<OlderGuideConfig>() { // from class: X.1Dld
        @Override // android.os.Parcelable.Creator
        public final OlderGuideConfig[] newArray(int i) {
            return new OlderGuideConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OlderGuideConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OlderGuideConfig(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
        }
    };

    @SerializedName("count")
    public final int count;

    @SerializedName("interval")
    public final long interval;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("type")
    public final String type;

    public final OlderGuideConfig copy(String type, String title, long j, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        return new OlderGuideConfig(type, title, j, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OlderGuideConfig)) {
            return false;
        }
        OlderGuideConfig olderGuideConfig = (OlderGuideConfig) obj;
        return Intrinsics.areEqual(this.type, olderGuideConfig.type) && Intrinsics.areEqual(this.title, olderGuideConfig.title) && this.interval == olderGuideConfig.interval && this.count == olderGuideConfig.count;
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.title.hashCode()) * 31;
        long j = this.interval;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.count;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type);
        dest.writeString(this.title);
        dest.writeLong(this.interval);
        dest.writeInt(this.count);
    }

    public final int getCount() {
        return this.count;
    }

    public final long getInterval() {
        return this.interval;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final String type() {
        String str = this.type;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = str.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OlderGuideConfig(type='");
        sb.append(type());
        sb.append("', hint='");
        sb.append(this.title);
        sb.append("', duration=");
        sb.append(this.interval);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public OlderGuideConfig(String type, String title, long j, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.type = type;
        this.title = title;
        this.interval = j;
        this.count = i;
    }
}

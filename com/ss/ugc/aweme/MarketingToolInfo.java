package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MarketingToolInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<MarketingToolInfo> CREATOR = new C445510HSg(MarketingToolInfo.class);
    public final String tool_text;

    public final MarketingToolInfo copy(String str) {
        return new MarketingToolInfo(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MarketingToolInfo) && Intrinsics.areEqual(this.tool_text, ((MarketingToolInfo) obj).tool_text);
    }

    public int hashCode() {
        String str = this.tool_text;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingToolInfo(tool_text=");
        sb.append(this.tool_text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tool_text);
    }

    public final String getTool_text() {
        return this.tool_text;
    }

    public MarketingToolInfo() {
        this((String) null);
    }

    public MarketingToolInfo(String str) {
        this.tool_text = str;
    }

    public MarketingToolInfo(Parcel parcel) {
        this((String) null);
        this.tool_text = parcel.readString();
    }
}

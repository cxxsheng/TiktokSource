package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MarketingExpression implements Serializable, Parcelable {
    public static final Parcelable.Creator<MarketingExpression> CREATOR = new C445510HSg(MarketingExpression.class);
    public final MarketingToolInfo marketing_tool_info;

    public final MarketingExpression copy(MarketingToolInfo marketingToolInfo) {
        return new MarketingExpression(marketingToolInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MarketingExpression) && Intrinsics.areEqual(this.marketing_tool_info, ((MarketingExpression) obj).marketing_tool_info);
    }

    public int hashCode() {
        MarketingToolInfo marketingToolInfo = this.marketing_tool_info;
        if (marketingToolInfo == null) {
            return 0;
        }
        return marketingToolInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingExpression(marketing_tool_info=");
        sb.append(this.marketing_tool_info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.marketing_tool_info, i);
    }

    public final MarketingToolInfo getMarketing_tool_info() {
        return this.marketing_tool_info;
    }

    public MarketingExpression() {
        this((MarketingToolInfo) null);
    }

    public MarketingExpression(MarketingToolInfo marketingToolInfo) {
        this.marketing_tool_info = marketingToolInfo;
    }

    public MarketingExpression(Parcel parcel) {
        this((MarketingToolInfo) null);
        this.marketing_tool_info = (MarketingToolInfo) parcel.readParcelable(MarketingToolInfo.class.getClassLoader());
    }
}

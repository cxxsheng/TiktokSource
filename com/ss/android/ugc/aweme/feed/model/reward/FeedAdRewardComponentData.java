package com.ss.android.ugc.aweme.feed.model.reward;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeedAdRewardComponentData implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeedAdRewardComponentData> CREATOR = new C445510HSg(FeedAdRewardComponentData.class);

    @SerializedName("dual_widget_info")
    public final DualWidgetInfo dualWidgetInfo;

    @SerializedName("_raw_data_str")
    public String rawDataStr;

    public final FeedAdRewardComponentData copy(DualWidgetInfo dualWidgetInfo) {
        return new FeedAdRewardComponentData(dualWidgetInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeedAdRewardComponentData) && Intrinsics.areEqual(this.dualWidgetInfo, ((FeedAdRewardComponentData) obj).dualWidgetInfo);
    }

    public int hashCode() {
        DualWidgetInfo dualWidgetInfo = this.dualWidgetInfo;
        if (dualWidgetInfo == null) {
            return 0;
        }
        return dualWidgetInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedAdRewardComponentData(dualWidgetInfo=");
        sb.append(this.dualWidgetInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.dualWidgetInfo, i);
        parcel.writeString(this.rawDataStr);
    }

    public final DualWidgetInfo getDualWidgetInfo() {
        return this.dualWidgetInfo;
    }

    public final String getRawDataStr() {
        return this.rawDataStr;
    }

    public FeedAdRewardComponentData() {
        this((DualWidgetInfo) null);
    }

    public final boolean isValid() {
        DualWidgetInfo dualWidgetInfo = this.dualWidgetInfo;
        if (dualWidgetInfo != null) {
            return dualWidgetInfo.isValid();
        }
        return false;
    }

    public final String toJson() {
        String str = this.rawDataStr;
        if (str != null && str.length() > 0) {
            return this.rawDataStr;
        }
        return GsonProtectorUtils.toJson(new Gson(), this);
    }

    public final void setRawDataStr(String str) {
        this.rawDataStr = str;
    }

    public FeedAdRewardComponentData(DualWidgetInfo dualWidgetInfo) {
        this.dualWidgetInfo = dualWidgetInfo;
    }

    public FeedAdRewardComponentData(Parcel parcel) {
        this((DualWidgetInfo) null);
        this.dualWidgetInfo = (DualWidgetInfo) parcel.readParcelable(DualWidgetInfo.class.getClassLoader());
        this.rawDataStr = parcel.readString();
    }
}

package com.bytedance.im.core.client;

import X.C02TQ;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes36.dex */
public class OptimizeConvListPullConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<OptimizeConvListPullConfig> CREATOR = new C445510HSg(OptimizeConvListPullConfig.class);

    @SerializedName("batch_query_enable_and_query_limit")
    public int batchQueryEnableAndQueryLimit;

    @SerializedName("full_info_optimize_enable")
    public int fullInfoOptimizeEnable;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Class getGsonSetClass() {
        return OptimizeConvListPullConfig.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -2047974588) {
            if (str.equals("full_info_optimize_enable")) {
                this.fullInfoOptimizeEnable = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == -1855352676 && str.equals("batch_query_enable_and_query_limit")) {
            this.batchQueryEnableAndQueryLimit = C02TQ.LIZLLL(obj);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.batchQueryEnableAndQueryLimit);
        parcel.writeInt(this.fullInfoOptimizeEnable);
    }

    public OptimizeConvListPullConfig() {
        this.batchQueryEnableAndQueryLimit = 50;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batch_query_enable_and_query_limit:");
        sb.append(this.batchQueryEnableAndQueryLimit);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public OptimizeConvListPullConfig(Parcel parcel) {
        this.batchQueryEnableAndQueryLimit = 50;
        this.batchQueryEnableAndQueryLimit = parcel.readInt();
        this.fullInfoOptimizeEnable = parcel.readInt();
    }
}

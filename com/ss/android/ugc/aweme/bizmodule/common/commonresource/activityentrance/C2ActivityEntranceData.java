package com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class C2ActivityEntranceData {

    @SerializedName("comm_data")
    public final CommonDataStruct commonData;

    @SerializedName("layout_config")
    public final String uiConfig;

    public final C2ActivityEntranceData copy(CommonDataStruct commonDataStruct, String str) {
        return new C2ActivityEntranceData(commonDataStruct, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2ActivityEntranceData)) {
            return false;
        }
        C2ActivityEntranceData c2ActivityEntranceData = (C2ActivityEntranceData) obj;
        return Intrinsics.areEqual(this.commonData, c2ActivityEntranceData.commonData) && Intrinsics.areEqual(this.uiConfig, c2ActivityEntranceData.uiConfig);
    }

    public int hashCode() {
        CommonDataStruct commonDataStruct = this.commonData;
        int iHashCode = (commonDataStruct == null ? 0 : commonDataStruct.hashCode()) * 31;
        String str = this.uiConfig;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2ActivityEntranceData(commonData=");
        sb.append(this.commonData);
        sb.append(", uiConfig=");
        sb.append(this.uiConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommonDataStruct getCommonData() {
        return this.commonData;
    }

    public final String getUiConfig() {
        return this.uiConfig;
    }

    public C2ActivityEntranceData(CommonDataStruct commonDataStruct, String str) {
        this.commonData = commonDataStruct;
        this.uiConfig = str;
    }
}

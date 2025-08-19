package com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ClickThroughDialogDataStruct {

    @SerializedName("comm_data")
    public final CommonDataStruct commonData;

    @SerializedName("ui_config")
    public final String uiConfig;

    public final ClickThroughDialogDataStruct copy(CommonDataStruct commonDataStruct, String str) {
        return new ClickThroughDialogDataStruct(commonDataStruct, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickThroughDialogDataStruct)) {
            return false;
        }
        ClickThroughDialogDataStruct clickThroughDialogDataStruct = (ClickThroughDialogDataStruct) obj;
        return Intrinsics.areEqual(this.commonData, clickThroughDialogDataStruct.commonData) && Intrinsics.areEqual(this.uiConfig, clickThroughDialogDataStruct.uiConfig);
    }

    public int hashCode() {
        CommonDataStruct commonDataStruct = this.commonData;
        int iHashCode = (commonDataStruct == null ? 0 : commonDataStruct.hashCode()) * 31;
        String str = this.uiConfig;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickThroughDialogDataStruct(commonData=");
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

    public ClickThroughDialogDataStruct() {
        this(null, null);
    }

    public ClickThroughDialogDataStruct(CommonDataStruct commonDataStruct, String str) {
        this.commonData = commonDataStruct;
        this.uiConfig = str;
    }
}

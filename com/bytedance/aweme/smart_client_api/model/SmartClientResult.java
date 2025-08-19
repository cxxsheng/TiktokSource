package com.bytedance.aweme.smart_client_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartClientResult {

    @SerializedName("rst")
    public SmartClientResultInfo resultInfo;

    private Object[] getObjects() {
        return new Object[]{this.resultInfo};
    }

    public final SmartClientResult copy(SmartClientResultInfo resultInfo) {
        Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
        return new SmartClientResult(resultInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SmartClientResult) {
            return CheckNpe.checkEqual(((SmartClientResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SmartClientResult:%s", getObjects());
    }

    public final SmartClientResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final void setResultInfo(SmartClientResultInfo smartClientResultInfo) {
        Intrinsics.checkNotNullParameter(smartClientResultInfo, "<set-?>");
        this.resultInfo = smartClientResultInfo;
    }

    public SmartClientResult(SmartClientResultInfo resultInfo) {
        Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
        this.resultInfo = resultInfo;
    }
}

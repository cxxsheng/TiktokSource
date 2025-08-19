package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4BaseInfoDisplay implements Serializable {

    @SerializedName("activity_info")
    public final ActivityVO activityInfo;

    @SerializedName("base_info")
    public final BaseInfoVO baseInfo;

    public final AnchorV4BaseInfoDisplay copy(BaseInfoVO baseInfoVO, ActivityVO activityVO) {
        return new AnchorV4BaseInfoDisplay(baseInfoVO, activityVO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4BaseInfoDisplay)) {
            return false;
        }
        AnchorV4BaseInfoDisplay anchorV4BaseInfoDisplay = (AnchorV4BaseInfoDisplay) obj;
        return Intrinsics.areEqual(this.baseInfo, anchorV4BaseInfoDisplay.baseInfo) && Intrinsics.areEqual(this.activityInfo, anchorV4BaseInfoDisplay.activityInfo);
    }

    public int hashCode() {
        BaseInfoVO baseInfoVO = this.baseInfo;
        int iHashCode = (baseInfoVO == null ? 0 : baseInfoVO.hashCode()) * 31;
        ActivityVO activityVO = this.activityInfo;
        return iHashCode + (activityVO != null ? activityVO.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4BaseInfoDisplay(baseInfo=");
        sb.append(this.baseInfo);
        sb.append(", activityInfo=");
        sb.append(this.activityInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ActivityVO getActivityInfo() {
        return this.activityInfo;
    }

    public final BaseInfoVO getBaseInfo() {
        return this.baseInfo;
    }

    public AnchorV4BaseInfoDisplay() {
        this(null, null);
    }

    public AnchorV4BaseInfoDisplay(BaseInfoVO baseInfoVO, ActivityVO activityVO) {
        this.baseInfo = baseInfoVO;
        this.activityInfo = activityVO;
    }
}

package com.bytedance.android.shopping.anchorv3.view;

import X.C0CWY;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SellPointVO implements Serializable {
    public static final C0CWY Companion = new Object() { // from class: X.0CWY
    };
    public final ECUrlModel icon;
    public final int iconRightDistance;
    public final String linkUrl;
    public final String sellPoint;

    public final SellPointVO copy(String str, ECUrlModel eCUrlModel, String str2, int i) {
        return new SellPointVO(str, eCUrlModel, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SellPointVO)) {
            return false;
        }
        SellPointVO sellPointVO = (SellPointVO) obj;
        return Intrinsics.areEqual(this.sellPoint, sellPointVO.sellPoint) && Intrinsics.areEqual(this.icon, sellPointVO.icon) && Intrinsics.areEqual(this.linkUrl, sellPointVO.linkUrl) && this.iconRightDistance == sellPointVO.iconRightDistance;
    }

    public int hashCode() {
        String str = this.sellPoint;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str2 = this.linkUrl;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.iconRightDistance;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SellPointVO(sellPoint=");
        sb.append(this.sellPoint);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", linkUrl=");
        sb.append(this.linkUrl);
        sb.append(", iconRightDistance=");
        sb.append(this.iconRightDistance);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final int getIconRightDistance() {
        return this.iconRightDistance;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final String getSellPoint() {
        return this.sellPoint;
    }

    public SellPointVO(String str, ECUrlModel eCUrlModel, String str2, int i) {
        this.sellPoint = str;
        this.icon = eCUrlModel;
        this.linkUrl = str2;
        this.iconRightDistance = i;
    }
}

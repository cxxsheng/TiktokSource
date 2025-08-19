package com.bytedance.android.shopping.mall.homepage.card.headercard.util;

import com.bytedance.android.shopping.mall.homepage.card.headercard.model.Bcm;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class BtmPositionResult {
    public Bcm bcm;
    public String btm;
    public Map<String, ? extends Object> extra;

    public final BtmPositionResult copy(String str, Map<String, ? extends Object> map, Bcm bcm) {
        return new BtmPositionResult(str, map, bcm);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BtmPositionResult)) {
            return false;
        }
        BtmPositionResult btmPositionResult = (BtmPositionResult) obj;
        return Intrinsics.areEqual(this.btm, btmPositionResult.btm) && Intrinsics.areEqual(this.extra, btmPositionResult.extra) && Intrinsics.areEqual(this.bcm, btmPositionResult.bcm);
    }

    public int hashCode() {
        String str = this.btm;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, ? extends Object> map = this.extra;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Bcm bcm = this.bcm;
        return iHashCode2 + (bcm != null ? bcm.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmPositionResult(btm=");
        sb.append(this.btm);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", bcm=");
        sb.append(this.bcm);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Bcm getBcm() {
        return this.bcm;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public BtmPositionResult() {
        this(null, null, null);
    }

    public final void setBcm(Bcm bcm) {
        this.bcm = bcm;
    }

    public final void setBtm(String str) {
        this.btm = str;
    }

    public final void setExtra(Map<String, ? extends Object> map) {
        this.extra = map;
    }

    public BtmPositionResult(String str, Map<String, ? extends Object> map, Bcm bcm) {
        this.btm = str;
        this.extra = map;
        this.bcm = bcm;
    }
}

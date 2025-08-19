package com.bytedance.ies.ugc.aweme.poi.toolkit.btm.bcm;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BcmNode implements Serializable {
    public final String btm;
    public final Map<String, String> page;
    public final Map<String, String> unit;

    public final BcmNode copy(String str, Map<String, String> page, Map<String, String> unit) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(unit, "unit");
        return new BcmNode(str, page, unit);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BcmNode)) {
            return false;
        }
        BcmNode bcmNode = (BcmNode) obj;
        return Intrinsics.areEqual(this.btm, bcmNode.btm) && Intrinsics.areEqual(this.page, bcmNode.page) && Intrinsics.areEqual(this.unit, bcmNode.unit);
    }

    public int hashCode() {
        String str = this.btm;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.page.hashCode()) * 31) + this.unit.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BcmNode(btm=");
        sb.append(this.btm);
        sb.append(", page=");
        sb.append(this.page);
        sb.append(", unit=");
        sb.append(this.unit);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtm() {
        return this.btm;
    }

    public final Map<String, String> getPage() {
        return this.page;
    }

    public final Map<String, String> getUnit() {
        return this.unit;
    }

    public BcmNode() {
        this(null, new LinkedHashMap(), new LinkedHashMap());
    }

    public BcmNode(String str, Map<String, String> page, Map<String, String> unit) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.btm = str;
        this.page = page;
        this.unit = unit;
    }
}

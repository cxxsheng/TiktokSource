package com.bytedance.android.window.shop.home.tab.common;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class TabTypeRequestParamKey implements WindowTabRequestParamKey {
    public final int tabType;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.tabType)};
    }

    public final TabTypeRequestParamKey copy(int i) {
        return new TabTypeRequestParamKey(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TabTypeRequestParamKey) {
            return CheckNpe.checkEqual(((TabTypeRequestParamKey) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TabTypeRequestParamKey:%s", LIZ());
    }

    public final int getTabType() {
        return this.tabType;
    }

    public TabTypeRequestParamKey(int i) {
        this.tabType = i;
    }
}

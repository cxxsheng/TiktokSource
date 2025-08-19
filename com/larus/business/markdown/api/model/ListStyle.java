package com.larus.business.markdown.api.model;

import X.C2298201Eql;
import X.InterfaceC2298191Eqk;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ListStyle {
    public final boolean enableListInLooseListMargin;
    public final InterfaceC2298191Eqk symbolStrategy;

    private Object[] getObjects() {
        return new Object[]{this.symbolStrategy, Boolean.valueOf(this.enableListInLooseListMargin)};
    }

    public final ListStyle copy(InterfaceC2298191Eqk symbolStrategy, boolean z) {
        Intrinsics.checkNotNullParameter(symbolStrategy, "symbolStrategy");
        return new ListStyle(symbolStrategy, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ListStyle) {
            return CheckNpe.checkEqual(((ListStyle) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ListStyle:%s,%s", getObjects());
    }

    public final boolean getEnableListInLooseListMargin() {
        return this.enableListInLooseListMargin;
    }

    public final InterfaceC2298191Eqk getSymbolStrategy() {
        return this.symbolStrategy;
    }

    public ListStyle() {
        this(new C2298201Eql(), false);
    }

    public ListStyle(InterfaceC2298191Eqk symbolStrategy, boolean z) {
        Intrinsics.checkNotNullParameter(symbolStrategy, "symbolStrategy");
        this.symbolStrategy = symbolStrategy;
        this.enableListInLooseListMargin = z;
    }
}

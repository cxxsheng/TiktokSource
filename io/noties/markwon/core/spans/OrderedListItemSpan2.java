package io.noties.markwon.core.spans;

import X.C2297741Eq1;
import io.noties.markwon.core.MarkwonTheme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class OrderedListItemSpan2 extends C2297741Eq1 {
    public String orderNumber;

    public final String getOrderNumber() {
        return this.orderNumber;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderedListItemSpan2(MarkwonTheme theme, ListMarginInfo listMarginInfo, String orderNumber, int i, boolean z) {
        super(theme, listMarginInfo, orderNumber, i, z);
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        this.orderNumber = orderNumber;
    }
}

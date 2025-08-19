package com.ss.android.ugc.aweme.lancet.miuiwidget;

import X.C709802j7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes14.dex */
public final class MiuiOptLancet {
    public static final MiuiOptLancet INSTANCE = new MiuiOptLancet();
    public static Boolean isMiuiWidget;

    public final boolean isMiuiWidget() throws Throwable {
        Boolean bool = isMiuiWidget;
        if (bool != null) {
            Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
            return bool.booleanValue();
        }
        String strLIZ = C709802j7.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getCurrentProcessName(...)");
        if (StringsKt__StringsJVMKt.endsWith$default(strLIZ, ":widgetProvider", false, 2, null)) {
            isMiuiWidget = Boolean.TRUE;
            return true;
        }
        isMiuiWidget = Boolean.FALSE;
        return false;
    }
}

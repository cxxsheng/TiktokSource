package com.bytedance.ies.bullet.core.kit.bridge;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class BridgeRegistry$Companion$SCOPE_SPLITER$1 extends Lambda implements Function1<String, List<? extends String>> {
    public BridgeRegistry$Companion$SCOPE_SPLITER$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends String> invoke(String str) {
        String it = str;
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt__StringsKt.split$default((CharSequence) it, new String[]{"/"}, false, 0, 6, (Object) null);
    }
}

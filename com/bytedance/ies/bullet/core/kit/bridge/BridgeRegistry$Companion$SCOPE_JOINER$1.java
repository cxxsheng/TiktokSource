package com.bytedance.ies.bullet.core.kit.bridge;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes17.dex */
public final class BridgeRegistry$Companion$SCOPE_JOINER$1 extends Lambda implements Function1<List<? extends String>, String> {
    public BridgeRegistry$Companion$SCOPE_JOINER$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(List<? extends String> list) {
        List<? extends String> it = list;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt___CollectionsKt.joinToString$default(it, "/", null, null, 0, null, null, 62, null);
    }
}

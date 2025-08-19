package com.tt.miniapp.jsbridge;

import com.bytedance.unisus.unicorn.ObjectSerializer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JsBridgeKt {
    public static final void put(ObjectSerializer objectSerializer, String k, String v) {
        Intrinsics.checkNotNullParameter(objectSerializer, "<this>");
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        objectSerializer.key(k).value(v);
    }
}

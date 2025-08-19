package com.bytedance.squirtle.security.sfw.config;

import X.C530501vI;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class SFWCheckControlSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SFWCheckControlSettings$DEFAULT$2) new Function0<C530501vI>() { // from class: com.bytedance.squirtle.security.sfw.config.SFWCheckControlSettings$DEFAULT$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C530501vI invoke() {
            return new C530501vI(MapsKt__MapsKt.mapOf(TuplesKt.to("appjump", CollectionsKt__CollectionsJVMKt.listOf("true")), TuplesKt.to("route_trace", CollectionsKt__CollectionsJVMKt.listOf("false"))));
        }
    });
}

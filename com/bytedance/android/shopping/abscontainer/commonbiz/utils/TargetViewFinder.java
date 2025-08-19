package com.bytedance.android.shopping.abscontainer.commonbiz.utils;

import X.InterfaceC354600DoV;
import X.InterfaceC355370Dpk;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TargetViewFinder {
    @JvmStatic
    public static final InterfaceC354600DoV LIZ(InterfaceC355370Dpk yataAbility, final String targetComponentName, final String targetYataKey) {
        Intrinsics.checkNotNullParameter(yataAbility, "yataAbility");
        Intrinsics.checkNotNullParameter(targetComponentName, "targetComponentName");
        Intrinsics.checkNotNullParameter(targetYataKey, "targetYataKey");
        List<InterfaceC354600DoV> nodeListFilterFields = yataAbility.getNodeListFilterFields(new Function1<InterfaceC354600DoV, Boolean>() { // from class: com.bytedance.android.shopping.abscontainer.commonbiz.utils.TargetViewFinder$findRenderObject$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke(X.InterfaceC354600DoV r3) {
                /*
                    r2 = this;
                    X.0DoV r3 = (X.InterfaceC354600DoV) r3
                    java.lang.String r0 = "renderObject"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    java.lang.String r1 = r3.getNodeName()
                    java.lang.String r0 = r2
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L2f
                    java.util.Map r1 = r3.LIZIZ()
                    if (r1 == 0) goto L2d
                    java.lang.String r0 = "yata_key"
                    java.lang.Object r1 = r1.get(r0)
                L1f:
                    java.lang.String r0 = r3
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L2f
                    r0 = 1
                L28:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    return r0
                L2d:
                    r1 = 0
                    goto L1f
                L2f:
                    r0 = 0
                    goto L28
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.abscontainer.commonbiz.utils.TargetViewFinder$findRenderObject$1.invoke(java.lang.Object):java.lang.Object");
            }
        });
        if (nodeListFilterFields != null) {
            return (InterfaceC354600DoV) CollectionsKt___CollectionsKt.firstOrNull((List) nodeListFilterFields);
        }
        return null;
    }
}

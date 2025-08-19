package com.bytedance.android.livesdk.revenue.service.sti;

import X.C1627920sM7;
import X.C17OW;
import X.C17RP;
import X.C17SB;
import X.InterfaceC1627490sLQ;
import X.InterfaceC1627950sMA;
import X.InterfaceC1627960sMB;
import X.InterfaceC21071517Re;
import com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes27.dex */
public final class IconTemplateProvider {
    public static final List<C1627920sM7<?, ?>> LIZIZ;
    public final Map<InterfaceC1627490sLQ, InterfaceC21071517Re> LIZ = new WeakHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        LIZIZ = arrayList;
        arrayList.add(new C1627920sM7(InterfaceC1627960sMB.class, C17OW.class, IconTemplateProvider$Companion$1.INSTANCE));
        arrayList.add(new C1627920sM7(InterfaceC1627950sMA.class, C17SB.class, IconTemplateProvider$Companion$2.INSTANCE));
        arrayList.add(new C1627920sM7(ITiltedTempIconTemplate.class, C17RP.class, IconTemplateProvider$Companion$3.INSTANCE));
    }

    public final InterfaceC21071517Re LIZ(InterfaceC1627490sLQ template) {
        Intrinsics.checkNotNullParameter(template, "template");
        InterfaceC21071517Re interfaceC21071517Re = (InterfaceC21071517Re) ((WeakHashMap) this.LIZ).get(template);
        if (interfaceC21071517Re != null) {
            return interfaceC21071517Re;
        }
        for (C1627920sM7<?, ?> c1627920sM7 : LIZIZ) {
            if (c1627920sM7.LIZ.isInstance(template)) {
                Function1 function1 = c1627920sM7.LIZJ;
                Intrinsics.checkNotNull(function1, "null cannot be cast to non-null type kotlin.Function1<com.bytedance.android.livesdkapi.sti.framework.IconTemplate, com.bytedance.android.livesdk.revenue.sti.IconTemplate>");
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1);
                InterfaceC21071517Re interfaceC21071517Re2 = (InterfaceC21071517Re) function1.invoke(template);
                ((WeakHashMap) this.LIZ).put(template, interfaceC21071517Re2);
                return interfaceC21071517Re2;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}

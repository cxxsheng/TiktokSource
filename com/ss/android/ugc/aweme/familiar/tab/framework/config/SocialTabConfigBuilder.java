package com.ss.android.ugc.aweme.familiar.tab.framework.config;

import X.C1D10;
import X.C1D1F;
import X.C1D1G;
import X.C1D1U;
import X.C2253221D0z;
import X.InterfaceC1103520eiJ;
import X.InterfaceC2253141D0r;
import X.InterfaceC2253161D0t;
import X.InterfaceC2253181D0v;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public final class SocialTabConfigBuilder {
    public User LIZ;
    public InterfaceC1103520eiJ LIZIZ;
    public InterfaceC2253161D0t LIZJ;
    public C1D1F LIZLLL;
    public InterfaceC2253141D0r LJ;
    public C1D1G LJFF;
    public InterfaceC2253181D0v LJI;
    public C1D10 LJII;
    public C2253221D0z LJIIIIZZ;
    public final SocialTabHolderFactoryRegister LJIIIZ = new SocialTabHolderFactoryRegister();

    /* loaded from: classes.dex */
    public static final class SocialTabHolderFactoryRegister {
        public final List<C1D1U<?>> LIZ = new ArrayList();
        public final Map<Class<?>, Enum<?>> LIZIZ = new LinkedHashMap();
        public final Map<Class<?>, List<Pair<Enum<?>, Function1<Object, Boolean>>>> LIZJ = new LinkedHashMap();

        public final Function1<Object, Enum<?>> LIZ() {
            return new Function1<Object, Enum<?>>() { // from class: com.ss.android.ugc.aweme.familiar.tab.framework.config.SocialTabConfigBuilder$SocialTabHolderFactoryRegister$buildDataMapToEnumType$1
                {
                    super(1);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
                
                    if (r0 != null) goto L15;
                 */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Enum<?> invoke(java.lang.Object r5) throws java.lang.Exception {
                    /*
                        r4 = this;
                        java.lang.String r0 = "<this>"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        com.ss.android.ugc.aweme.familiar.tab.framework.config.SocialTabConfigBuilder$SocialTabHolderFactoryRegister r0 = r4.this$0
                        java.util.Map<java.lang.Class<?>, java.lang.Enum<?>> r1 = r0.LIZIZ
                        java.lang.Class r0 = r5.getClass()
                        java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
                        java.lang.Object r0 = r1.get(r0)
                        java.lang.Enum r0 = (java.lang.Enum) r0
                        if (r0 != 0) goto L5c
                        com.ss.android.ugc.aweme.familiar.tab.framework.config.SocialTabConfigBuilder$SocialTabHolderFactoryRegister r0 = r4.this$0
                        java.util.Map<java.lang.Class<?>, java.util.List<kotlin.Pair<java.lang.Enum<?>, kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean>>>> r1 = r0.LIZJ
                        java.lang.Class r0 = r5.getClass()
                        java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
                        java.lang.Object r0 = r1.get(r0)
                        java.util.List r0 = (java.util.List) r0
                        r3 = 0
                        if (r0 == 0) goto L5f
                        java.util.Iterator r2 = r0.iterator()
                    L2e:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L5d
                        java.lang.Object r1 = r2.next()
                        r0 = r1
                        kotlin.Pair r0 = (kotlin.Pair) r0
                        r0.getFirst()
                        java.lang.Object r0 = r0.getSecond()
                        kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                        java.lang.Object r0 = r0.invoke(r5)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L2e
                    L50:
                        kotlin.Pair r1 = (kotlin.Pair) r1
                        if (r1 == 0) goto L5f
                        java.lang.Object r0 = r1.getFirst()
                        java.lang.Enum r0 = (java.lang.Enum) r0
                        if (r0 == 0) goto L5f
                    L5c:
                        return r0
                    L5d:
                        r1 = r3
                        goto L50
                    L5f:
                        java.lang.Exception r2 = new java.lang.Exception
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "not found by "
                        r1.append(r0)
                        java.lang.Class r0 = r5.getClass()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.<init>(r0)
                        throw r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.tab.framework.config.SocialTabConfigBuilder$SocialTabHolderFactoryRegister$buildDataMapToEnumType$1.invoke(java.lang.Object):java.lang.Object");
                }
            };
        }
    }
}

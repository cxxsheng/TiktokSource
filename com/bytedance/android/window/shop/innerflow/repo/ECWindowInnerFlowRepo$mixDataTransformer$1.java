package com.bytedance.android.window.shop.innerflow.repo;

import X.AbstractC608220Nmb;
import X.C02M6;
import X.C0AQ7;
import X.C0LU3;
import X.C609250NoG;
import X.C612180Nsz;
import X.C612240Nt5;
import X.C612930NuC;
import X.C612940NuD;
import X.C612970NuG;
import X.C612980NuH;
import X.C612990NuI;
import X.C613000NuJ;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowInnerFlowRepo$mixDataTransformer$1 extends FunctionReferenceImpl implements Function1<Object, AbstractC608220Nmb> {
    public ECWindowInnerFlowRepo$mixDataTransformer$1(Object obj) {
        super(1, obj, C0LU3.class, "videoDto2Vo", "videoDto2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/innerflow/entity/vo/ECWindowInnerFlowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final AbstractC608220Nmb invoke(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C612180Nsz c612180Nsz = (C612180Nsz) p0;
        int iLJIIJ = c612180Nsz.LJIIJ();
        boolean z = false;
        C612980NuH c612980NuH = null;
        C612990NuI c612990NuI = null;
        c612980NuH = null;
        C612980NuH c612980NuH2 = null;
        c612980NuH = null;
        if (iLJIIJ != 0) {
            if (iLJIIJ != 1) {
                if (iLJIIJ != 2) {
                    if (iLJIIJ != 3) {
                        if (iLJIIJ != 4) {
                            if (iLJIIJ != 5) {
                                return new AbstractC608220Nmb() { // from class: X.0NuE
                                    @Override // X.InterfaceC609260NoH
                                    public final <T> T LIZ(C609280NoJ<T> elementKey) {
                                        Intrinsics.checkNotNullParameter(elementKey, "elementKey");
                                        return null;
                                    }
                                };
                            }
                        }
                    }
                }
                int i = C613000NuJ.i;
                C613000NuJ c613000NuJ = new C613000NuJ();
                c613000NuJ.h = C02M6.LIZ(c612180Nsz.LIZIZ());
                C612990NuI c612990NuILIZ = C612970NuG.LIZ(c612180Nsz.LJIIL(), c612180Nsz.LJIIJJI());
                if (c612990NuILIZ != null) {
                    if (c613000NuJ.h != null) {
                        z = true;
                    }
                    c612990NuILIZ.LJ = z;
                    c612990NuI = c612990NuILIZ;
                }
                c613000NuJ.e = c612990NuI;
                c613000NuJ.f = C612240Nt5.LIZ(c612180Nsz);
                c613000NuJ.g = C609250NoG.LIZ(c612180Nsz);
                return c613000NuJ;
            }
            int i2 = C612940NuD.k;
            C612940NuD c612940NuD = new C612940NuD();
            c612940NuD.h = C02M6.LIZ(c612180Nsz.LIZIZ());
            C612990NuI c612990NuILIZ2 = C612970NuG.LIZ(c612180Nsz.LJIIL(), c612180Nsz.LJIIJJI());
            if (c612990NuILIZ2 != null) {
                if (c612940NuD.h != null) {
                    z = true;
                }
                c612990NuILIZ2.LJ = z;
            } else {
                c612990NuILIZ2 = null;
            }
            c612940NuD.e = c612990NuILIZ2;
            c612940NuD.f = C612240Nt5.LIZ(c612180Nsz);
            c612940NuD.i = C0AQ7.LIZ(c612180Nsz.LIZJ(), c612180Nsz.LJI());
            List<String> listLJII = c612180Nsz.LJII();
            if (listLJII != null && (!listLJII.isEmpty())) {
                c612980NuH2 = new C612980NuH(listLJII);
            }
            c612940NuD.j = c612980NuH2;
            c612940NuD.g = C609250NoG.LIZ(c612180Nsz);
            return c612940NuD;
        }
        int i3 = C612930NuC.k;
        C612930NuC c612930NuC = new C612930NuC();
        c612930NuC.h = C02M6.LIZ(c612180Nsz.LIZIZ());
        C612990NuI c612990NuILIZ3 = C612970NuG.LIZ(c612180Nsz.LJIIL(), c612180Nsz.LJIIJJI());
        if (c612990NuILIZ3 != null) {
            if (c612930NuC.h != null) {
                z = true;
            }
            c612990NuILIZ3.LJ = z;
        } else {
            c612990NuILIZ3 = null;
        }
        c612930NuC.e = c612990NuILIZ3;
        c612930NuC.f = C612240Nt5.LIZ(c612180Nsz);
        c612930NuC.i = C0AQ7.LIZ(c612180Nsz.LIZJ(), c612180Nsz.LJI());
        List<String> listLJII2 = c612180Nsz.LJII();
        if (listLJII2 != null && (!listLJII2.isEmpty())) {
            c612980NuH = new C612980NuH(listLJII2);
        }
        c612930NuC.j = c612980NuH;
        c612930NuC.g = C609250NoG.LIZ(c612180Nsz);
        return c612930NuC;
    }
}

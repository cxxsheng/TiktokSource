package com.bytedance.frameworks.baselib.netx.weaknet;

import X.C01NU;
import X.C03S9;
import X.C1291990jcI;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class WeakNetworkHandler implements InterfaceC1291470jbS {
    public static final WeakNetworkHandler LIZIZ = new WeakNetworkHandler();
    public static final List<C01NU> LIZ = new CopyOnWriteArrayList();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        int i;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C01NU c01nu = (C01NU) it.next();
                if (Intrinsics.areEqual(c01nu.LIZIZ(), C03S9.LIZ(request)) && (i = C1291990jcI.LIZ.LIZIZ) <= c01nu.LIZJ()) {
                    request.LIZIZ.LJI.LIZLLL("net_lvl", String.valueOf(i));
                    request.LIZIZ.LJI.LIZLLL("net_weak", ProfileManager.VERSION);
                }
            }
        }
    }
}

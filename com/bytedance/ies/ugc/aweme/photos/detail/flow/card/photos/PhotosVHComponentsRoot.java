package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos;

import X.InterfaceC1074910dyA;
import X.InterfaceC1074930dyC;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.IFlowPhotosVHComponentFactory;
import com.ss.android.ugc.aweme.ad.c2.photos.detail.AdFlowPhotosVHComponent;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PhotosVHComponentsRoot implements InterfaceC1074930dyC {
    public final InterfaceC1074910dyA LIZ;
    public final List<InterfaceC1074930dyC> LIZIZ;

    @Override // X.InterfaceC1074930dyC
    public final void LIZ() {
        LIZJ(AFLambdaS382S0000000_24.get$arr$(3));
    }

    @Override // X.InterfaceC1074930dyC
    public final void LIZIZ() {
        LIZJ(AFLambdaS382S0000000_24.get$arr$(2));
    }

    @Override // X.InterfaceC1074930dyC
    public final void onViewCreated() {
        LIZJ(AFLambdaS382S0000000_24.get$arr$(4));
    }

    public final void LIZJ(Function1<? super InterfaceC1074930dyC, Unit> function1) {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public PhotosVHComponentsRoot(InterfaceC1074910dyA vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.LIZ = vhContext;
        this.LIZIZ = new ArrayList();
        Set services = ServiceManager.get().getServices(IFlowPhotosVHComponentFactory.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : services) {
            if (((IFlowPhotosVHComponentFactory) obj).LIZIZ(this.LIZ.LLLLLLLLLL())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IFlowPhotosVHComponentFactory iFlowPhotosVHComponentFactory = (IFlowPhotosVHComponentFactory) it.next();
            List<InterfaceC1074930dyC> list = this.LIZIZ;
            AdFlowPhotosVHComponent adFlowPhotosVHComponentLIZ = iFlowPhotosVHComponentFactory.LIZ(this.LIZ);
            if (adFlowPhotosVHComponentLIZ != null) {
                ((ArrayList) list).add(adFlowPhotosVHComponentLIZ);
            }
        }
    }
}

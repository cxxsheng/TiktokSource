package com.bytedance.android.shopping.abscontainer.arch.core.lifecycle;

import X.AbstractC356710Dru;
import X.C354920Dp1;
import X.C355940Dqf;
import X.C355960Dqh;
import X.C356100Dqv;
import X.C356170Dr2;
import X.C356780Ds1;
import X.C356830Ds6;
import X.C356860Ds9;
import X.C356950DsI;
import X.C358600Dux;
import X.InterfaceC354600DoV;
import android.view.View;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.ALambdaS16S0102000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class LifecycleImp {
    public abstract List<AbstractC356710Dru<?, ?>> LJIIIIZZ(LifecycleEnum lifecycleEnum);

    public final void LIZ() {
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.FLOW_FIRST_SCREEN_RENDER_FINISHED);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS838S0100000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) 135));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LIZIZ() {
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.FLOW_PROTOCOL_DISPATCH_END);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS838S0100000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) 136));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LIZJ() {
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.FLOW_PROTOCOL_RELOAD_END);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS838S0100000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) 137));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final C356950DsI LJIIIZ() {
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.INTERCEPT_CLOSE_PAGE);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS838S0100000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) 138));
        }
        return C356780Ds1.LIZ(arrayList);
    }

    public final void LJIJI() {
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.PAGE_DID_APPEAR);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS838S0100000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) 139));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJIJJ() {
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.PAGE_DID_MOUNT);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS838S0100000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) 140));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJIJJLI() {
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.PAGE_WILL_DISAPPEAR);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS838S0100000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) 141));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJIL() {
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.PAGE_WILL_UNMOUNT);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS838S0100000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) 142));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LIZLLL(C356100Dqv response) {
        Intrinsics.checkNotNullParameter(response, "response");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.FLOW_QUERY_FETCH_FAILED);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS532S0200000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) response, (C356100Dqv) 25));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJ(C355940Dqf response) {
        Intrinsics.checkNotNullParameter(response, "response");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.FLOW_QUERY_FETCH_SUCCEED);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS532S0200000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) response, (C355940Dqf) 26));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJI(C358600Dux model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.FLOW_UPLINK_START);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS532S0200000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) model, (C358600Dux) 27));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final C356950DsI LJIIJJI(C355960Dqh info) {
        Intrinsics.checkNotNullParameter(info, "info");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.INTERCEPT_UPLINK);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS532S0200000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) info, (C355960Dqh) 28));
        }
        return C356780Ds1.LIZ(arrayList);
    }

    public final C356950DsI LJIILIIL(C356170Dr2 triggerInfo) {
        Intrinsics.checkNotNullParameter(triggerInfo, "triggerInfo");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.INTERCEPT_YATA_TRIGGER);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS532S0200000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) triggerInfo, (C356170Dr2) 30));
        }
        return C356780Ds1.LIZ(arrayList);
    }

    public final C356860Ds9 LJIIL(C356830Ds6 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.INTERCEPT_TRACKER);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS532S0200000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) info, (C356830Ds6) 29));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C356860Ds9 c356860Ds9 = (C356860Ds9) ((Function0) it2.next()).invoke();
            if (c356860Ds9.LIZ) {
                return c356860Ds9;
            }
        }
        return new C356860Ds9(null);
    }

    public final void LJFF(C358600Dux model, C356100Dqv response) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(response, "response");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.FLOW_UPLINK_FAILED);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS281S0300000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) model, (C358600Dux) response, (C356100Dqv) 6));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJII(C358600Dux model, C355940Dqf response) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(response, "response");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.FLOW_UPLINK_SUCCEED);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS281S0300000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) model, (C358600Dux) response, (C355940Dqf) 7));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJIILJJIL(int i, int i2) {
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.ON_BODY_CONTAINER_SCROLLED);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS16S0102000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) i, i2, 3));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJIILL(C354920Dp1 c354920Dp1, Map containerMap) {
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.ON_POPUP_DISMISS);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS281S0300000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) c354920Dp1, (InterfaceC354600DoV) containerMap, (Map<String, ? extends View>) 8));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJIILLIIL(C354920Dp1 root, Map containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.ON_POPUP_MASK_CLICK);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS281S0300000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) root, (InterfaceC354600DoV) containerMap, (Map<String, ? extends View>) 9));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJIIZILJ(C354920Dp1 c354920Dp1, Map containerMap) {
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.ON_POPUP_SHOW);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS281S0300000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) c354920Dp1, (InterfaceC354600DoV) containerMap, (Map<String, ? extends View>) 10));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJIJ(C354920Dp1 c354920Dp1, IPopupConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.ON_POPUP_WILL_SHOW);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS281S0300000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) c354920Dp1, (InterfaceC354600DoV) config, (IPopupConfig) 11));
        }
        C356780Ds1.LIZIZ(arrayList);
    }

    public final void LJIIJ(String nodeKey, Map map) {
        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
        List<AbstractC356710Dru<?, ?>> listLJIIIIZZ = LJIIIIZZ(LifecycleEnum.INTERCEPT_PROCESSOR);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ALambdaS136S1200000_7((AbstractC356710Dru) it.next(), (AbstractC356710Dru<?, ?>) nodeKey, (String) map, (Map<String, ? extends Object>) 5));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext() && !((C356950DsI) ((Function0) it2.next()).invoke()).LIZ) {
        }
    }
}

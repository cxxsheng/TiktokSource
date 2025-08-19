package com.bytedance.locallife.dito.core.manager;

import X.C1911960zkF;
import X.InterfaceC1912020zkL;
import X.InterfaceC1912040zkN;
import X.InterfaceC1912060zkP;
import X.InterfaceC1912080zkR;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.provider.DitoSpiComponentManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoActionManager {
    public final List<InterfaceC1912040zkN> LIZ;
    public final Map<String, List<InterfaceC1912060zkP>> LIZIZ;
    public final List<InterfaceC1912020zkL> LIZJ;
    public List<InterfaceC1912080zkR> LIZLLL;
    public final DitoViewModel viewModel;

    public DitoActionManager() {
        throw null;
    }

    public final void LIZIZ(InterfaceC1912040zkN provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ.add(provider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DitoActionManager(DitoViewModel viewModel) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.LIZ = arrayList;
        this.LIZIZ = linkedHashMap;
        this.LIZJ = arrayList2;
        this.LIZLLL = null;
        Lazy<DitoSpiComponentManager> lazy = DitoSpiComponentManager.LJ;
        List<InterfaceC1912080zkR> list = lazy.getValue().LIZJ;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(list);
            this.LIZLLL = arrayList3;
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) lazy.getValue().LIZIZ;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            List list2 = (List) (linkedHashMap2.isEmpty() ? null : entry.getValue());
            if (list2 != null) {
                Object actionType = entry.getKey();
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                List<InterfaceC1912060zkP> list3 = this.LIZIZ.get(actionType);
                if (list3 != null) {
                    list3.addAll(list2);
                } else {
                    Map<String, List<InterfaceC1912060zkP>> map = this.LIZIZ;
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.addAll(list2);
                    map.put(actionType, arrayList4);
                }
            }
        }
    }

    public final void LIZLLL(C1911960zkF ditoAction) {
        InterfaceC1912060zkP interfaceC1912060zkP;
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        List<InterfaceC1912080zkR> list = this.LIZLLL;
        if (list != null) {
            for (InterfaceC1912080zkR interfaceC1912080zkR : list) {
                if (interfaceC1912080zkR.LIZ(this.viewModel, ditoAction)) {
                    interfaceC1912080zkR.LIZIZ(this.viewModel, ditoAction);
                }
            }
        }
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1912020zkL) it.next()).LIZIZ(this.viewModel, ditoAction);
        }
        List<InterfaceC1912060zkP> list2 = this.LIZIZ.get(ditoAction.LIZ.getType());
        if (list2 != null) {
            for (InterfaceC1912060zkP interfaceC1912060zkP2 : list2) {
                Iterator<T> it2 = this.LIZJ.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1912020zkL) it2.next()).LIZ(this.viewModel, ditoAction, interfaceC1912060zkP2);
                }
                interfaceC1912060zkP2.LJJIFFI(this.viewModel, ditoAction);
                Iterator<T> it3 = this.LIZJ.iterator();
                while (it3.hasNext()) {
                    ((InterfaceC1912020zkL) it3.next()).LIZLLL(this.viewModel, ditoAction, interfaceC1912060zkP2);
                }
            }
        }
        Iterator<InterfaceC1912040zkN> it4 = this.LIZ.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            InterfaceC1912040zkN next = it4.next();
            if (next.LIZ().containsKey(ditoAction.LIZ.getType()) && (interfaceC1912060zkP = next.LIZ().get(ditoAction.LIZ.getType())) != null) {
                Iterator<T> it5 = this.LIZJ.iterator();
                while (it5.hasNext()) {
                    ((InterfaceC1912020zkL) it5.next()).LIZ(this.viewModel, ditoAction, interfaceC1912060zkP);
                }
                interfaceC1912060zkP.LJJIFFI(this.viewModel, ditoAction);
                Iterator<T> it6 = this.LIZJ.iterator();
                while (it6.hasNext()) {
                    ((InterfaceC1912020zkL) it6.next()).LIZLLL(this.viewModel, ditoAction, interfaceC1912060zkP);
                }
            }
        }
        Iterator<T> it7 = this.LIZJ.iterator();
        while (it7.hasNext()) {
            ((InterfaceC1912020zkL) it7.next()).LIZJ(this.viewModel, ditoAction);
        }
    }

    public final void LIZJ(String actionType, InterfaceC1912060zkP actionHandler) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        List<InterfaceC1912060zkP> list = this.LIZIZ.get(actionType);
        if (list != null) {
            list.remove(actionHandler);
        }
    }

    public final void LIZ(String actionType, InterfaceC1912060zkP actionHandler) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        List<InterfaceC1912060zkP> list = this.LIZIZ.get(actionType);
        if (list != null) {
            list.add(actionHandler);
        } else {
            this.LIZIZ.put(actionType, CollectionsKt__CollectionsKt.mutableListOf(actionHandler));
        }
    }
}

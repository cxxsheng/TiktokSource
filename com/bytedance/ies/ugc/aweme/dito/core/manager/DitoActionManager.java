package com.bytedance.ies.ugc.aweme.dito.core.manager;

import X.C1911940zkD;
import X.InterfaceC1912010zkK;
import X.InterfaceC1912030zkM;
import X.InterfaceC1912050zkO;
import X.InterfaceC1912070zkQ;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.provider.DitoSpiComponentManager;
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
    public final List<InterfaceC1912030zkM> LIZ;
    public final Map<String, List<InterfaceC1912050zkO>> LIZIZ;
    public final List<InterfaceC1912010zkK> LIZJ;
    public List<InterfaceC1912070zkQ> LIZLLL;
    public final DitoViewModel viewModel;

    public DitoActionManager() {
        throw null;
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
        List<InterfaceC1912070zkQ> list = lazy.getValue().LIZJ;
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
                List<InterfaceC1912050zkO> list3 = this.LIZIZ.get(actionType);
                if (list3 != null) {
                    list3.addAll(list2);
                } else {
                    Map<String, List<InterfaceC1912050zkO>> map = this.LIZIZ;
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.addAll(list2);
                    map.put(actionType, arrayList4);
                }
            }
        }
    }

    public final void LIZJ(C1911940zkD ditoAction) {
        InterfaceC1912050zkO interfaceC1912050zkO;
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        List<InterfaceC1912070zkQ> list = this.LIZLLL;
        if (list != null) {
            for (InterfaceC1912070zkQ interfaceC1912070zkQ : list) {
                if (interfaceC1912070zkQ.LIZIZ(this.viewModel, ditoAction)) {
                    interfaceC1912070zkQ.LIZ(this.viewModel, ditoAction);
                }
            }
        }
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1912010zkK) it.next()).LIZLLL(this.viewModel, ditoAction);
        }
        List<InterfaceC1912050zkO> list2 = this.LIZIZ.get(ditoAction.LIZ.getType());
        if (list2 != null) {
            for (InterfaceC1912050zkO interfaceC1912050zkO2 : list2) {
                Iterator<T> it2 = this.LIZJ.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1912010zkK) it2.next()).LIZIZ(this.viewModel, ditoAction, interfaceC1912050zkO2);
                }
                interfaceC1912050zkO2.LJJIIZ(this.viewModel, ditoAction);
                Iterator<T> it3 = this.LIZJ.iterator();
                while (it3.hasNext()) {
                    ((InterfaceC1912010zkK) it3.next()).LIZ(this.viewModel, ditoAction, interfaceC1912050zkO2);
                }
            }
        }
        Iterator<InterfaceC1912030zkM> it4 = this.LIZ.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            InterfaceC1912030zkM next = it4.next();
            if (next.LIZ().containsKey(ditoAction.LIZ.getType()) && (interfaceC1912050zkO = next.LIZ().get(ditoAction.LIZ.getType())) != null) {
                Iterator<T> it5 = this.LIZJ.iterator();
                while (it5.hasNext()) {
                    ((InterfaceC1912010zkK) it5.next()).LIZIZ(this.viewModel, ditoAction, interfaceC1912050zkO);
                }
                interfaceC1912050zkO.LJJIIZ(this.viewModel, ditoAction);
                Iterator<T> it6 = this.LIZJ.iterator();
                while (it6.hasNext()) {
                    ((InterfaceC1912010zkK) it6.next()).LIZ(this.viewModel, ditoAction, interfaceC1912050zkO);
                }
            }
        }
        Iterator<T> it7 = this.LIZJ.iterator();
        while (it7.hasNext()) {
            ((InterfaceC1912010zkK) it7.next()).LIZJ(this.viewModel, ditoAction);
        }
    }

    public final void LIZIZ(String actionType, InterfaceC1912050zkO actionHandler) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        List<InterfaceC1912050zkO> list = this.LIZIZ.get(actionType);
        if (list != null) {
            list.remove(actionHandler);
        }
    }

    public final void LIZ(String actionType, InterfaceC1912050zkO actionHandler) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        List<InterfaceC1912050zkO> list = this.LIZIZ.get(actionType);
        if (list != null) {
            list.add(actionHandler);
        } else {
            this.LIZIZ.put(actionType, CollectionsKt__CollectionsKt.mutableListOf(actionHandler));
        }
    }
}

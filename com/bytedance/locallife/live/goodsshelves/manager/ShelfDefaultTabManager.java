package com.bytedance.locallife.live.goodsshelves.manager;

import X.C02JJ;
import X.InterfaceC2236371CYe;
import com.bytedance.locallife.live.goodsshelves.bean.ClassifyTabData;
import com.bytedance.locallife.live.goodsshelves.bean.LynxTopbarData;
import com.bytedance.locallife.live.goodsshelves.bean.NewTopBarData;
import com.bytedance.locallife.live.goodsshelves.bean.Tab;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class ShelfDefaultTabManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(15));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(14));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(16));

    public static int LIZIZ() {
        InterfaceC2236371CYe interfaceC2236371CYe;
        if (C02JJ.LIZIZ() != 1 && C02JJ.LIZIZ() != 2) {
            if (C02JJ.LIZIZ() == 3) {
                interfaceC2236371CYe = (InterfaceC2236371CYe) LIZJ.getValue();
            } else {
                interfaceC2236371CYe = (InterfaceC2236371CYe) LIZ.getValue();
            }
        } else {
            interfaceC2236371CYe = (InterfaceC2236371CYe) LIZIZ.getValue();
        }
        return interfaceC2236371CYe.getTabId();
    }

    public static int LIZ(LynxTopbarData lynxTopbarData) {
        NewTopBarData newShelf;
        ClassifyTabData classifyTabs;
        List<Tab> tabs;
        Object next;
        int iLIZIZ = LIZIZ();
        if (lynxTopbarData == null || (newShelf = lynxTopbarData.getNewShelf()) == null || (classifyTabs = newShelf.getClassifyTabs()) == null || (tabs = classifyTabs.getTabs()) == null) {
            return 1;
        }
        Iterator<T> it = tabs.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Tab) next).getId() == iLIZIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Tab tab = (Tab) next;
        if (tab == null) {
            return 1;
        }
        return tab.getId();
    }
}

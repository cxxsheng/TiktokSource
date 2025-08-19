package com.ss.android.ugc.aweme.live.goodsshelves.manager;

import X.C784260Uir;
import X.InterfaceC2236361CYd;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.ClassifyTabData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LynxTopbarData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.NewTopBarData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.Tab;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class ShelfDefaultTabManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(373));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(372));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(374));

    public static int LIZIZ() {
        InterfaceC2236361CYd interfaceC2236361CYd;
        if (C784260Uir.LIZIZ() != 1 && C784260Uir.LIZIZ() != 2) {
            if (C784260Uir.LIZIZ() == 3) {
                interfaceC2236361CYd = (InterfaceC2236361CYd) LIZJ.getValue();
            } else {
                interfaceC2236361CYd = (InterfaceC2236361CYd) LIZ.getValue();
            }
        } else {
            interfaceC2236361CYd = (InterfaceC2236361CYd) LIZIZ.getValue();
        }
        return interfaceC2236361CYd.getTabId();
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

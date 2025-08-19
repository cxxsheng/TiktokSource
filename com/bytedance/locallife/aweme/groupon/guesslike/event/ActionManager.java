package com.bytedance.locallife.aweme.groupon.guesslike.event;

import X.C995960bup;
import X.C996150bv8;
import X.C996170bvA;
import X.InterfaceC996430bva;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ActionManager {
    public final Map<String, List<C996150bv8>> LIZ;
    public final C995960bup viewModel;

    public ActionManager() {
        throw null;
    }

    public ActionManager(C995960bup viewModel) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.LIZ = linkedHashMap;
    }

    public final void LIZ(C996170bvA ditoAction, Integer num) {
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        synchronized (this.LIZ) {
            List<C996150bv8> list = this.LIZ.get(ditoAction.LIZ.getType());
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    C996150bv8 c996150bv8 = (C996150bv8) obj;
                    if (num != null) {
                        if (num.intValue() == c996150bv8.LIZ) {
                        }
                    }
                    arrayList.add(obj);
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C996150bv8) it.next()).LIZIZ);
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC996430bva) it2.next()).LIZ(this.viewModel, ditoAction);
                }
            }
        }
    }
}

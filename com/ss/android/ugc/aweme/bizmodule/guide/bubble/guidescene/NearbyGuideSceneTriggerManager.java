package com.ss.android.ugc.aweme.bizmodule.guide.bubble.guidescene;

import X.C786030Uli;
import X.C786060Ull;
import X.InterfaceC786040Ulj;
import Y.AComparatorS72S0000000_19;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NearbyGuideSceneTriggerManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(385));

    public static void LIZ(FragmentActivity activity, C786060Ull scene) {
        C786030Uli c786030UliLJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ArrayList arrayList = new ArrayList();
        for (InterfaceC786040Ulj interfaceC786040Ulj : (List) LIZ.getValue()) {
            if (interfaceC786040Ulj.LIZLLL(scene) && (c786030UliLJ = interfaceC786040Ulj.LJ(activity, scene)) != null) {
                arrayList.add(c786030UliLJ);
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS72S0000000_19(67));
        }
        if (arrayList.size() > 0) {
            ((C786030Uli) arrayList.get(0)).LIZIZ.LIZ(activity);
            arrayList.remove(0);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C786030Uli) it.next()).LIZIZ.LIZIZ(activity);
        }
    }
}

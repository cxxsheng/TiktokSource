package com.ss.android.ugc.aweme.homepage.touch.mob;

import X.AbstractC1021500ca1;
import X.C1021060cZJ;
import X.C1021070cZK;
import X.C1021350cZm;
import X.C1021470cZy;
import X.C1021510ca2;
import X.C969690bES;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS101S0400000_23;
import kotlin.jvm.internal.ALambdaS11S2300000_23;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MsgReachFunnelChartMobExtKt {
    public static final Function1<C969690bES, Unit> LJI(List<C1021070cZK> list, AbstractC1021500ca1 trigger, MsgReachGlobalContext mrContextRef) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
        return new ALambdaS246S0300000_23((List) list, (List<C1021070cZK>) trigger, (AbstractC1021500ca1) mrContextRef, (MsgReachGlobalContext) 28);
    }

    public static final Function1<C969690bES, Unit> LJIIIIZZ(List<C1021070cZK> list, AbstractC1021500ca1 trigger, MsgReachGlobalContext mrContextRef) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
        return new ALambdaS246S0300000_23((List) list, (List<C1021070cZK>) trigger, (AbstractC1021500ca1) mrContextRef, (MsgReachGlobalContext) 29);
    }

    public static void LJ(C1021510ca2 c1021510ca2, int i, String str) {
        Intrinsics.checkNotNullParameter(c1021510ca2, "<this>");
        List<C1021060cZJ> list = c1021510ca2.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1021070cZK((C1021060cZJ) it.next(), i, str, null));
        }
        MsgReachMobHelper.LIZLLL(arrayList);
    }

    public static final void LIZJ(String str, Integer num, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List<C1021060cZJ> list2 = ((C1021510ca2) it.next()).LIZJ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new C1021070cZK((C1021060cZJ) it2.next(), 19, str, num));
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        MsgReachMobHelper.LIZLLL(arrayList);
    }

    public static final Function1<C969690bES, Unit> LJII(List<C1021070cZK> list, AbstractC1021500ca1 trigger, MsgReachGlobalContext mrContextRef, Set<String> excludedScenes) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
        Intrinsics.checkNotNullParameter(excludedScenes, "excludedScenes");
        return new ALambdaS101S0400000_23((List) list, (List<C1021070cZK>) trigger, (AbstractC1021500ca1) mrContextRef, (MsgReachGlobalContext) excludedScenes, (Set<String>) 13);
    }

    public static final void LIZIZ(C1021470cZy c1021470cZy, int i, String str, Integer num) {
        Intrinsics.checkNotNullParameter(c1021470cZy, "<this>");
        List<C1021510ca2> list = c1021470cZy.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<C1021060cZJ> list2 = ((C1021510ca2) it.next()).LIZJ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new C1021070cZK((C1021060cZJ) it2.next(), i, str, num));
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        MsgReachMobHelper.LIZLLL(arrayList);
    }

    public static final Function1<C969690bES, Unit> LJIIIZ(List<C1021070cZK> list, AbstractC1021500ca1 trigger, MsgReachGlobalContext mrContextRef, String requestUid, String responseUid) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
        Intrinsics.checkNotNullParameter(requestUid, "requestUid");
        Intrinsics.checkNotNullParameter(responseUid, "responseUid");
        return new ALambdaS11S2300000_23((List) list, (List<C1021070cZK>) trigger, (AbstractC1021500ca1) mrContextRef, (MsgReachGlobalContext) requestUid, responseUid, (String) 1);
    }

    public static void LJFF(Queue queue, int i, String str, Integer num, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(queue, "<this>");
        if (!queue.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(queue, 10));
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                C1021060cZJ c1021060cZJ = (C1021060cZJ) it.next();
                Intrinsics.checkNotNull(c1021060cZJ);
                arrayList.add(new C1021070cZK(c1021060cZJ, i, str, num));
            }
            MsgReachMobHelper.LIZLLL(arrayList);
        }
    }

    public static void LIZ(List list, AbstractC1021500ca1 trigger, C969690bES scene, MsgReachGlobalContext mrContextRef, int i, String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
        String strLJI = scene.LJI();
        if (strLJI == null) {
            strLJI = "null";
        }
        List<C1021350cZm> listLIZLLL = scene.LIZLLL();
        if (listLIZLLL != null) {
            for (C1021350cZm c1021350cZm : listLIZLLL) {
                list.add(new C1021070cZK(c1021350cZm.LJJ(trigger, strLJI, mrContextRef.LJ, mrContextRef), strLJI, c1021350cZm, trigger, mrContextRef, i, str, null));
            }
        }
    }

    public static void LIZLLL(C1021060cZJ c1021060cZJ, int i, String str, Integer num, String str2, boolean z, int i2) {
        boolean z2 = z;
        Integer num2 = num;
        String str3 = str;
        String str4 = null;
        if ((i2 & 2) != 0) {
            str3 = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        if ((i2 & 8) == 0) {
            str4 = str2;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(c1021060cZJ, "<this>");
        MsgReachMobHelper.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(new C1021070cZK(c1021060cZJ, i, str3, num2, str4, z2)));
    }
}

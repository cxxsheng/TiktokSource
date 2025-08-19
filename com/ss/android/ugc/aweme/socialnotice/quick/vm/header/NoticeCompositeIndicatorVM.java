package com.ss.android.ugc.aweme.socialnotice.quick.vm.header;

import X.C0LRA;
import X.C1364960lVz;
import X.C1364980lW1;
import X.C1365050lW8;
import X.C1387840m6t;
import X.C15AW;
import X.C2241141Cgv;
import X.C2241511ChW;
import X.C2241861Ci5;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public final class NoticeCompositeIndicatorVM extends BaseNoticeVM<C1364980lW1> {
    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final C0LRA dl1() {
        return new C1364980lW1(CollectionsKt__CollectionsKt.emptyList(), 0);
    }

    public final void hl1() {
        C2241511ChW c2241511ChW;
        List<C1364960lVz> listFl1 = fl1();
        if (listFl1 != null && !listFl1.isEmpty()) {
            C2241141Cgv c2241141Cgv = this.c;
            if (c2241141Cgv != null && (c2241511ChW = c2241141Cgv.a) != null && c2241511ChW.LIZIZ == 1) {
                C1387840m6t c1387840m6t = C1387840m6t.LIZ;
                if (c1387840m6t.LIZ()) {
                    C1387840m6t.LIZJ.LIZIZ(c1387840m6t, C1387840m6t.LIZIZ[0], true);
                }
            }
            setState(new ALambdaS502S0200000_29((List) listFl1, (List<C1364960lVz>) this, (NoticeCompositeIndicatorVM) 84));
        }
    }

    public final List<C1364960lVz> fl1() {
        C2241511ChW c2241511ChW;
        Integer numValueOf;
        int i;
        C2241141Cgv c2241141Cgv = this.c;
        ArrayList arrayList = null;
        if (c2241141Cgv != null && (c2241511ChW = c2241141Cgv.a) != null && (numValueOf = Integer.valueOf(c2241511ChW.LIZIZ)) != null && numValueOf.intValue() == 1) {
            arrayList = new ArrayList();
            boolean z = true;
            arrayList.add(new C1364960lVz(3, -1, "评论", true, new int[]{NoticeConstantsHelper.LJFF()}));
            if (((ArrayList) C15AW.LIZ()).size() <= 1) {
                z = false;
            }
            int[] iArr = {520};
            if (C1387840m6t.LIZ.LIZ()) {
                i = -102;
            } else {
                i = -1;
            }
            arrayList.add(new C1364960lVz(6, i, "弹幕", z, iArr));
        }
        return arrayList;
    }

    public final void gl1(C1365050lW8 event) {
        int i;
        Object next;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = bl1().LIZ.iterator();
        do {
            i = -1;
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (((C1364960lVz) next).LJ == -1);
        C1364960lVz c1364960lVz = (C1364960lVz) next;
        if (c1364960lVz != null && (numValueOf = Integer.valueOf(c1364960lVz.LJ)) != null) {
            for (Object obj : event.LIZIZ) {
                if (((C2241861Ci5) obj).LIZ == numValueOf.intValue()) {
                    if (obj != null) {
                        Iterator<C1364960lVz> it2 = bl1().LIZ.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (it2.next().LIZ == event.LIZ) {
                                i = i2;
                                break;
                            }
                            i2++;
                        }
                        setState(new ALambdaS43S0001000_29(RangesKt___RangesKt.coerceAtLeast(i, 0), 14));
                        return;
                    }
                    return;
                }
            }
        }
    }
}

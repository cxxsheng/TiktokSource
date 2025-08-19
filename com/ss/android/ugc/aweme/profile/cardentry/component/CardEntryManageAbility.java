package com.ss.android.ugc.aweme.profile.cardentry.component;

import X.C1036120cxb;
import X.C19409410pt;
import X.C871203Lv;
import X.InterfaceC19410810q7;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.profile.cardentry.Event;
import com.ss.android.ugc.aweme.profile.cardentry.Page;
import com.ss.android.ugc.aweme.profile.cardentry.Scene;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CardEntryManageAbility extends C1036120cxb {
    public List<? extends CardEntry> b;
    public List<? extends CardEntry> c;

    public final boolean LJFF() {
        if (LIZ().LIZ == Page.ALL_FUNCTION) {
            return true;
        }
        return false;
    }

    @Override // X.C1036120cxb
    public final void LIZJ() {
        List<? extends CardEntry> mutableList;
        List<? extends CardEntry> list;
        List<? extends CardEntry> list2;
        List<? extends CardEntry> mutableList2;
        List<? extends CardEntry> list3;
        List<? extends CardEntry> list4;
        List<? extends CardEntry> mutableList3 = null;
        if (LJFF()) {
            Map<Scene, ? extends List<? extends CardEntry>> map = LIZ().LJ;
            if (map != null && (list4 = map.get(Scene.ALL_FUNCTION_LAYOUT_DISPLAY)) != null) {
                mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list4);
            } else {
                mutableList2 = null;
            }
            this.b = mutableList2;
            Map<Scene, ? extends List<? extends CardEntry>> map2 = LIZ().LJ;
            if (map2 != null && (list3 = map2.get(Scene.ALL_FUNCTION_LAYOUT_NOT_DISPLAY)) != null) {
                mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) list3);
            }
            this.c = mutableList3;
            return;
        }
        if (LIZ().LIZ != Page.ALL_SERVICE) {
            return;
        }
        Map<Scene, ? extends List<? extends CardEntry>> map3 = LIZ().LJ;
        if (map3 != null && (list2 = map3.get(Scene.ALL_SERVICE_LAYOUT_DISPLAY)) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
        } else {
            mutableList = null;
        }
        this.b = mutableList;
        Map<Scene, ? extends List<? extends CardEntry>> map4 = LIZ().LJ;
        if (map4 != null && (list = map4.get(Scene.ALL_SERVICE_LAYOUT_NOT_DISPLAY)) != null) {
            mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        }
        this.c = mutableList3;
    }

    @Override // X.C1036120cxb
    public final void LIZIZ(C19409410pt context) {
        LiveData<Pair<Event, Map<String, Object>>> liveData;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZIZ(context);
        FragmentActivity fragmentActivity = context.LIZIZ;
        if (fragmentActivity != null && (liveData = context.LJIIJ) != null) {
            liveData.observe(fragmentActivity, new C871203Lv(new ALambdaS922S0100000_38(this, 660)));
        }
    }

    public final boolean LJ(List<? extends CardEntry> list) {
        List listEmptyList;
        List<? extends CardEntry> list2 = this.b;
        if (list2 == null || (listEmptyList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (list.size() != listEmptyList.size()) {
            return true;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).type != ((CardEntry) listEmptyList.get(i)).type) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(Scene scene, Scene scene2, int i) {
        List<? extends CardEntry> list;
        List<? extends CardEntry> listMutableListOf;
        InterfaceC19410810q7 interfaceC19410810q7;
        List<? extends CardEntry> list2;
        Map<Scene, ? extends List<? extends CardEntry>> map;
        List<? extends CardEntry> list3;
        InterfaceC19410810q7 interfaceC19410810q72;
        if (LJFF() && (map = LIZ().LJ) != null && (list3 = map.get(scene2)) != null && list3.size() >= 4) {
            Map<Scene, ? extends InterfaceC19410810q7> map2 = LIZ().LJI;
            if (map2 != null && (interfaceC19410810q72 = map2.get(scene2)) != null) {
                interfaceC19410810q72.Kq();
                return;
            }
            return;
        }
        Map<Scene, ? extends List<? extends CardEntry>> map3 = LIZ().LJ;
        if (map3 != null && (list = map3.get(scene)) != null) {
            for (Object obj : list) {
                if (((CardEntry) obj).type == i) {
                    if (obj != 0) {
                        C19409410pt c19409410ptLIZ = LIZ();
                        List<? extends CardEntry> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                        mutableList.remove(obj);
                        c19409410ptLIZ.LIZLLL(scene, mutableList);
                        Map<Scene, ? extends List<? extends CardEntry>> map4 = LIZ().LJ;
                        if (map4 != null && (list2 = map4.get(scene2)) != null && (listMutableListOf = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) != null) {
                            listMutableListOf.add(obj);
                        } else {
                            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(obj);
                        }
                        LIZ().LIZLLL(scene2, listMutableListOf);
                        Map<Scene, ? extends InterfaceC19410810q7> map5 = LIZ().LJI;
                        if (map5 != null && (interfaceC19410810q7 = map5.get(scene2)) != null) {
                            interfaceC19410810q7.tJ(LJ(listMutableListOf));
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d A[PHI: r7
      0x007d: PHI (r7v1 java.util.List<? extends com.ss.android.ugc.aweme.profile.model.CardEntry>) = 
      (r7v0 java.util.List<? extends com.ss.android.ugc.aweme.profile.model.CardEntry>)
      (r7v0 java.util.List<? extends com.ss.android.ugc.aweme.profile.model.CardEntry>)
      (r7v5 java.util.List<? extends com.ss.android.ugc.aweme.profile.model.CardEntry>)
      (r7v5 java.util.List<? extends com.ss.android.ugc.aweme.profile.model.CardEntry>)
     binds: [B:14:0x0040, B:16:0x0048, B:18:0x004e, B:25:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.ss.android.ugc.aweme.profile.cardentry.Scene r13, com.ss.android.ugc.aweme.profile.cardentry.Scene r14, int r15) {
        /*
            r12 = this;
            X.10pt r0 = r12.LIZ()
            java.util.Map<com.ss.android.ugc.aweme.profile.cardentry.Scene, ? extends java.util.List<? extends com.ss.android.ugc.aweme.profile.model.CardEntry>> r0 = r0.LJ
            r7 = 0
            if (r0 == 0) goto Lf0
            java.lang.Object r2 = r0.get(r13)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto Lf0
            java.util.Iterator r1 = r2.iterator()
        L15:
            boolean r0 = r1.hasNext()
            r11 = 0
            r8 = 1
            if (r0 == 0) goto L75
            java.lang.Object r6 = r1.next()
            r0 = r6
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = (com.ss.android.ugc.aweme.profile.model.CardEntry) r0
            int r0 = r0.type
            if (r0 != r15) goto L15
        L28:
            com.ss.android.ugc.aweme.profile.model.CardEntry r6 = (com.ss.android.ugc.aweme.profile.model.CardEntry) r6
            if (r6 == 0) goto Lf0
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r2)
            r4.remove(r6)
            X.10pt r0 = r12.LIZ()
            r0.LIZLLL(r13, r4)
            X.10pt r0 = r12.LIZ()
            java.util.Map<com.ss.android.ugc.aweme.profile.cardentry.Scene, ? extends java.util.List<? extends com.ss.android.ugc.aweme.profile.model.CardEntry>> r0 = r0.LJ
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r0.get(r14)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L7d
            java.util.List r7 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r7 == 0) goto L7d
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r7.iterator()
        L5f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = (com.ss.android.ugc.aweme.profile.model.CardEntry) r0
            int r0 = r0.type
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.add(r0)
            goto L5f
        L75:
            r6 = r7
            goto L28
        L77:
            java.util.Set r10 = kotlin.collections.CollectionsKt.toSet(r2)
            if (r10 != 0) goto L81
        L7d:
            java.util.Set r10 = kotlin.collections.SetsKt__SetsKt.emptySet()
        L81:
            X.10pt r0 = r12.LIZ()
            java.util.Map<com.ss.android.ugc.aweme.profile.cardentry.Scene, ? extends java.util.List<? extends com.ss.android.ugc.aweme.profile.model.CardEntry>> r0 = r0.LJFF
            if (r0 == 0) goto L91
            java.lang.Object r9 = r0.get(r14)
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L95
        L91:
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L95:
            int r5 = r9.size()
            if (r5 < 0) goto Lc2
            r3 = 0
            r2 = 0
        L9d:
            java.lang.Object r0 = r9.get(r3)
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = (com.ss.android.ugc.aweme.profile.model.CardEntry) r0
            int r0 = r0.type
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r10.contains(r0)
            if (r0 == 0) goto Lb1
            int r2 = r2 + 1
        Lb1:
            java.lang.Object r0 = r9.get(r3)
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = (com.ss.android.ugc.aweme.profile.model.CardEntry) r0
            int r1 = r0.type
            int r0 = r6.type
            if (r1 == r0) goto Lc3
            if (r3 == r5) goto Lc3
            int r3 = r3 + 1
            goto L9d
        Lc2:
            r2 = 0
        Lc3:
            if (r7 == 0) goto Le7
            r7.add(r2, r6)
        Lc8:
            X.10pt r0 = r12.LIZ()
            r0.LIZLLL(r14, r7)
            X.10pt r0 = r12.LIZ()
            java.util.Map<com.ss.android.ugc.aweme.profile.cardentry.Scene, ? extends X.10q7> r0 = r0.LJI
            if (r0 == 0) goto Lf0
            java.lang.Object r1 = r0.get(r14)
            X.10q7 r1 = (X.InterfaceC19410810q7) r1
            if (r1 == 0) goto Lf0
            boolean r0 = r12.LJ(r4)
            r1.tJ(r0)
            return
        Le7:
            com.ss.android.ugc.aweme.profile.model.CardEntry[] r0 = new com.ss.android.ugc.aweme.profile.model.CardEntry[r8]
            r0[r11] = r6
            java.util.List r7 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            goto Lc8
        Lf0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryManageAbility.LJI(com.ss.android.ugc.aweme.profile.cardentry.Scene, com.ss.android.ugc.aweme.profile.cardentry.Scene, int):void");
    }
}

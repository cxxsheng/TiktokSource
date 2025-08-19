package com.ss.android.ugc.aweme.discover.hotspot_ai.core;

import X.C0ZCK;
import X.C0ZHL;
import X.C1331610keC;
import X.C874120YAt;
import X.C884030YfO;
import X.C885760YiB;
import X.C898070Z4w;
import X.C898510Z6o;
import X.InterfaceC878920YTf;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC894620YwT;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class HotSpotDynamicTabPageController {
    public final InterfaceC887880Ylb<Object, C898510Z6o> LIZ;
    public final InterfaceC891850Ys0<C898510Z6o> LIZIZ;
    public final C0ZCK LIZJ;
    public final InterfaceC894620YwT LIZLLL;
    public final InterfaceC878920YTf LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final void LIZIZ() {
        InterfaceC894620YwT interfaceC894620YwT;
        InterfaceC894620YwT interfaceC894620YwT2 = this.LIZLLL;
        if (interfaceC894620YwT2 != null) {
            interfaceC894620YwT2.reset();
        }
        IHotSpotFeedService.Companion.getClass();
        if (C1331610keC.LIZIZ.isEnableHotspotSearchAITab() && (interfaceC894620YwT = this.LIZLLL) != null) {
            interfaceC894620YwT.setInterceptTouchEvent(false);
        }
    }

    public final void LJI() {
        BottomBarConfig bottomBarConfigLIZIZ;
        C898510Z6o c898510Z6oH;
        C884030YfO c884030YfO = (C884030YfO) this.LJI.getValue();
        if (c884030YfO != null) {
            InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = this.LIZ;
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null) {
                bottomBarConfigLIZIZ = C898070Z4w.LIZIZ(c898510Z6oH);
            } else {
                bottomBarConfigLIZIZ = null;
            }
            c884030YfO.Zk1(bottomBarConfigLIZIZ);
        }
    }

    public final boolean LIZJ() {
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        Object next;
        Integer layoutType;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = this.LIZ;
        if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (flatList = c898510Z6oH.getFlatList()) != null) {
            Iterator<T> it = flatList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (C885760YiB.LIZIZ((FeedStructModel) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            FeedStructModel feedStructModel = (FeedStructModel) next;
            if (feedStructModel != null && (layoutType = feedStructModel.getLayoutType()) != null && layoutType.intValue() == 10) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final List<FeedStructModel> LIZLLL() {
        FeedStructModel struct;
        Object flatListHelper;
        C898510Z6o c898510Z6oH;
        C898510Z6o c898510Z6oH2;
        ArrayList arrayList = new ArrayList();
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = this.LIZ;
        TreeEditApi treeEditApi = null;
        if (interfaceC887880Ylb != null && (c898510Z6oH2 = interfaceC887880Ylb.h()) != null) {
            struct = c898510Z6oH2.getStruct();
        } else {
            struct = null;
        }
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb2 = this.LIZ;
        if (interfaceC887880Ylb2 != null && (c898510Z6oH = interfaceC887880Ylb2.h()) != null) {
            flatListHelper = c898510Z6oH.getFlatListHelper();
        } else {
            flatListHelper = null;
        }
        if (flatListHelper instanceof TreeEditApi) {
            treeEditApi = (TreeEditApi) flatListHelper;
        }
        LJFF(struct, treeEditApi, arrayList);
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    public final void LIZ(List<FeedStructModel> list) {
        FeedStructModel struct;
        Object flatListHelper;
        C898510Z6o c898510Z6oH;
        C898510Z6o c898510Z6oH2;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = this.LIZ;
        TreeEditApi treeEditApi = null;
        if (interfaceC887880Ylb != null && (c898510Z6oH2 = interfaceC887880Ylb.h()) != null) {
            struct = c898510Z6oH2.getStruct();
        } else {
            struct = null;
        }
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb2 = this.LIZ;
        if (interfaceC887880Ylb2 != null && (c898510Z6oH = interfaceC887880Ylb2.h()) != null) {
            flatListHelper = c898510Z6oH.getFlatListHelper();
        } else {
            flatListHelper = null;
        }
        if (flatListHelper instanceof TreeEditApi) {
            treeEditApi = (TreeEditApi) flatListHelper;
        }
        LJ(struct, treeEditApi, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    public HotSpotDynamicTabPageController(C0ZHL c0zhl) {
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0;
        C0ZCK c0zck;
        InterfaceC894620YwT interfaceC894620YwT;
        C874120YAt c874120YAt;
        ?? next;
        C874120YAt c874120YAt2;
        Object next2;
        C874120YAt c874120YAt3;
        Object next3;
        C874120YAt c874120YAt4;
        Object next4;
        C874120YAt c874120YAt5;
        Object next5;
        if (c0zhl != null && (c874120YAt5 = c0zhl.LIZLLL) != null) {
            Iterator it = c874120YAt5.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next5 = it.next();
                    if (next5 == null || (next5 instanceof InterfaceC887880Ylb)) {
                        break;
                    }
                } else {
                    next5 = null;
                    break;
                }
            }
            interfaceC887880Ylb = (InterfaceC887880Ylb) (next5 instanceof InterfaceC887880Ylb ? next5 : null);
        } else {
            interfaceC887880Ylb = null;
        }
        this.LIZ = interfaceC887880Ylb;
        if (c0zhl != null && (c874120YAt4 = c0zhl.LIZLLL) != null) {
            Iterator it2 = c874120YAt4.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next4 = it2.next();
                    if (next4 == null || (next4 instanceof InterfaceC891850Ys0)) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            interfaceC891850Ys0 = (InterfaceC891850Ys0) (next4 instanceof InterfaceC891850Ys0 ? next4 : null);
        } else {
            interfaceC891850Ys0 = null;
        }
        this.LIZIZ = interfaceC891850Ys0;
        if (c0zhl != null && (c874120YAt3 = c0zhl.LIZLLL) != null) {
            Iterator it3 = c874120YAt3.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (next3 == null || (next3 instanceof C0ZCK)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            c0zck = (C0ZCK) (next3 instanceof C0ZCK ? next3 : null);
        } else {
            c0zck = null;
        }
        this.LIZJ = c0zck;
        if (c0zhl != null && (c874120YAt2 = c0zhl.LIZLLL) != null) {
            Iterator it4 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it4.hasNext()) {
                    next2 = it4.next();
                    if (next2 == null || (next2 instanceof InterfaceC894620YwT)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            interfaceC894620YwT = (InterfaceC894620YwT) (next2 instanceof InterfaceC894620YwT ? next2 : null);
        } else {
            interfaceC894620YwT = null;
        }
        this.LIZLLL = interfaceC894620YwT;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator it5 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it5.hasNext()) {
                    next = it5.next();
                    if (next == 0 || (next instanceof InterfaceC878920YTf)) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            interfaceC878920YTf = next instanceof InterfaceC878920YTf ? next : null;
        }
        this.LJ = interfaceC878920YTf;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(c0zhl, 317));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(c0zhl, 316));
    }

    public static boolean LJ(FeedStructModel feedStructModel, TreeEditApi treeEditApi, List list) {
        CopyOnWriteArrayList<FeedStructModel> children;
        FeedStructModel feedStructModelM1036getParent;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2;
        Boolean boolValueOf;
        boolean zLJ = false;
        if (C885760YiB.LIZIZ(feedStructModel)) {
            if (feedStructModel == null || (feedStructModelM1036getParent = feedStructModel.m1036getParent()) == null) {
                return true;
            }
            if (treeEditApi != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApi.LIZ(feedStructModelM1036getParent);
            } else {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = null;
            }
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    FeedStructModel feedStructModel2 = (FeedStructModel) it.next();
                    if (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ != null) {
                        flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZIZ = false;
                        boolValueOf = Boolean.valueOf(flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LJ(feedStructModel2));
                    } else {
                        boolValueOf = null;
                    }
                    Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
                }
            }
            if (treeEditApi != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2 = treeEditApi.LIZ(feedStructModelM1036getParent)) != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2.commit();
            }
            return true;
        }
        if (feedStructModel != null && (children = feedStructModel.getChildren()) != null) {
            Iterator<FeedStructModel> it2 = children.iterator();
            while (it2.hasNext()) {
                zLJ = LJ(it2.next(), treeEditApi, list);
                if (zLJ) {
                    return true;
                }
            }
        }
        return zLJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(com.ss.ugc.android.cachalot.core.model.FeedStructModel r7, com.ss.ugc.android.cachalot.core.model.TreeEditApi r8, java.util.List r9) {
        /*
            boolean r0 = X.C885760YiB.LIZIZ(r7)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r6 = 0
            if (r7 == 0) goto L4f
            java.util.concurrent.CopyOnWriteArrayList r5 = r7.getChildren()
            if (r5 == 0) goto L4f
            r4 = 0
            r3 = 0
        L13:
            int r0 = r5.size()
            if (r4 >= r0) goto L4e
            java.lang.Object r2 = r5.get(r4)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r2 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r2
            if (r3 == 0) goto L47
            if (r8 == 0) goto L45
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1 r0 = r8.LIZ(r2)
            if (r0 == 0) goto L45
            r0.LIZJ = r6
            boolean r0 = r0.remove()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L36:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0 = r9
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r2)
            goto L13
        L45:
            r1 = 0
            goto L36
        L47:
            boolean r3 = LJFF(r2, r8, r9)
            int r4 = r4 + 1
            goto L13
        L4e:
            return r3
        L4f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabPageController.LJFF(com.ss.ugc.android.cachalot.core.model.FeedStructModel, com.ss.ugc.android.cachalot.core.model.TreeEditApi, java.util.List):boolean");
    }
}

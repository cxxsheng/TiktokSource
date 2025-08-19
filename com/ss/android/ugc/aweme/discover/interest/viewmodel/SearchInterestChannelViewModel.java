package com.ss.android.ugc.aweme.discover.interest.viewmodel;

import X.AbstractC1184630gp8;
import X.C0ZCK;
import X.C0ZHL;
import X.C1172030gUo;
import X.C1193540h3V;
import X.C1894850zIe;
import X.C1894860zIf;
import X.C511970Jvk;
import X.C874120YAt;
import X.C898510Z6o;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC894620YwT;
import Y.AContinuationS310S0200000_26;
import Y.AObjectS164S0100000_26;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchInterestChannelViewModel extends ViewModel {
    public static String p;
    public final C0ZHL a;
    public final AbstractC1184630gp8<C898510Z6o> b;
    public final InterfaceC887880Ylb<Object, C898510Z6o> c;
    public final InterfaceC891850Ys0<C898510Z6o> d;
    public final C0ZCK e;
    public final InterfaceC894620YwT f;
    public final NextLiveData<String> g;
    public final NextLiveData<Boolean> h;
    public final Set<Function0<Unit>> i;
    public final Set<Function2<Boolean, FeedModel, Unit>> j;
    public final Map<String, C1193540h3V> k;
    public FeedStructModel l;

    /* renamed from: m, reason: collision with root package name */
    public int f9404m;
    public boolean n;
    public String o;

    public final String Yk1() {
        return this.g.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.i.clear();
        this.j.clear();
    }

    public final void bl1() {
        InterfaceC894620YwT interfaceC894620YwT;
        if (Intrinsics.areEqual(Yk1(), "discuss") && ((!this.n || Intrinsics.areEqual(this.h.getValue(), Boolean.FALSE)) && (interfaceC894620YwT = this.f) != null)) {
            interfaceC894620YwT.showLoading();
        }
        if (this.n) {
            return;
        }
        this.h.setValue(Boolean.FALSE);
        this.n = true;
        AbstractC1184630gp8<C898510Z6o> abstractC1184630gp8 = this.b;
        C1894860zIf c1894860zIfLIZ = null;
        if (abstractC1184630gp8 != null) {
            RequestType requestType = RequestType.RAW_REQUEST;
            C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.RAW_REQUEST);
            c1172030gUo.LJII = NewRequestType.RAW_REQUEST;
            c1172030gUo.LJIIIIZZ = "/aweme/v2/search/discuss/";
            c1172030gUo.LJ("discuss_from_general");
            Pair<Task<?>, C1894850zIe> pairLLLZLZ = abstractC1184630gp8.LLLZLZ(requestType, new HashMap(), c1172030gUo.LIZIZ());
            if (pairLLLZLZ != null) {
                Task<?> first = pairLLLZLZ.getFirst();
                C1894850zIe second = pairLLLZLZ.getSecond();
                if (first != null) {
                    AContinuationS310S0200000_26 aContinuationS310S0200000_26 = new AContinuationS310S0200000_26(this, second, 1);
                    Executor executor = Task.UI_THREAD_EXECUTOR;
                    if (second != null) {
                        c1894860zIfLIZ = second.LIZ();
                    }
                    first.onSuccess(aContinuationS310S0200000_26, executor, c1894860zIfLIZ);
                }
            }
        }
    }

    public final boolean Zk1(FeedStructModel feedStructModel) {
        String asString;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonPrimitive asJsonPrimitive;
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (asJsonPrimitive = jsonObjectLIZ.getAsJsonPrimitive("type")) != null) {
            asString = asJsonPrimitive.getAsString();
        } else {
            asString = null;
        }
        if (Intrinsics.areEqual(asString, "798393")) {
            this.l = feedStructModel;
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(java.lang.String r8) {
        /*
            r7 = this;
            java.util.Map<java.lang.String, X.0h3V> r0 = r7.k
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r6 = r0.get(r8)
            X.0h3V r6 = (X.C1193540h3V) r6
            if (r6 != 0) goto Ld
            return
        Ld:
            X.0Ylb<java.lang.Object, X.0Z6o> r0 = r7.c
            r5 = 0
            if (r0 == 0) goto L8d
            X.0Z6o r4 = r0.h()
            if (r4 == 0) goto L8e
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r3 = r4.getStruct()
            X.0Z4x r2 = r4.getFlatListHelper()
        L20:
            boolean r0 = r2 instanceof com.ss.ugc.android.cachalot.core.model.TreeEditApi
            if (r0 == 0) goto L8b
            com.ss.ugc.android.cachalot.core.model.TreeEditApi r2 = (com.ss.ugc.android.cachalot.core.model.TreeEditApi) r2
        L26:
            java.util.List<com.ss.ugc.android.cachalot.core.model.FeedStructModel> r1 = r6.LIZIZ
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableList(r1)
            if (r0 == 0) goto L2f
            r5 = r1
        L2f:
            r7.cl1(r3, r2, r5)
            if (r4 == 0) goto L39
            com.google.gson.JsonObject r0 = r6.LIZJ
            r4.setBusinessConfigJson(r0)
        L39:
            kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Integer> r3 = r6.LIZ
            java.lang.Object r0 = r3.getThird()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != 0) goto L6d
            int r0 = r7.f9404m
            if (r0 != 0) goto L6d
            X.0Ys0<X.0Z6o> r0 = r7.d
            if (r0 == 0) goto L6c
            X.0YfX r2 = r0.LJJLIIIJJIZ()
            if (r2 == 0) goto L6c
            java.lang.Object r0 = r3.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r3.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2.scrollToPositionWithOffset(r1, r0)
        L6c:
            return
        L6d:
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r7.l
            if (r0 == 0) goto L6c
            java.lang.Integer r0 = r0.getIndexInFlatList()
            if (r0 == 0) goto L6c
            int r2 = r0.intValue()
            X.0Ys0<X.0Z6o> r0 = r7.d
            if (r0 == 0) goto L6c
            X.0YfX r1 = r0.LJJLIIIJJIZ()
            if (r1 == 0) goto L6c
            int r0 = r7.f9404m
            r1.scrollToPositionWithOffset(r2, r0)
            return
        L8b:
            r2 = r5
            goto L26
        L8d:
            r4 = r5
        L8e:
            r3 = r5
            r2 = r5
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.interest.viewmodel.SearchInterestChannelViewModel.al1(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchInterestChannelViewModel(C0ZHL c0zhl) {
        AbstractC1184630gp8<C898510Z6o> abstractC1184630gp8;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0;
        C0ZCK c0zck;
        InterfaceC894620YwT interfaceC894620YwT;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        Fragment fragment;
        Fragment fragment2;
        FragmentActivity fragmentActivity;
        Fragment fragment3;
        C874120YAt c874120YAt;
        Object next;
        C874120YAt c874120YAt2;
        Object next2;
        C874120YAt c874120YAt3;
        Object next3;
        C874120YAt c874120YAt4;
        Object next4;
        C874120YAt c874120YAt5;
        Object next5;
        this.a = c0zhl;
        FeedStructModel feedStructModel = null;
        if (c0zhl != null && (c874120YAt5 = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt5.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next5 = it.next();
                    if (next5 == null || (next5 instanceof AbstractC1184630gp8)) {
                        break;
                    }
                } else {
                    next5 = null;
                    break;
                }
            }
            abstractC1184630gp8 = (AbstractC1184630gp8) (next5 instanceof AbstractC1184630gp8 ? next5 : null);
        } else {
            abstractC1184630gp8 = null;
        }
        this.b = abstractC1184630gp8;
        C0ZHL c0zhl2 = this.a;
        if (c0zhl2 != null && (c874120YAt4 = c0zhl2.LIZLLL) != null) {
            Iterator<T> it2 = c874120YAt4.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next4 = it2.next();
                    if (next4 == null || (next4 instanceof InterfaceC887880Ylb)) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            interfaceC887880Ylb = (InterfaceC887880Ylb) (next4 instanceof InterfaceC887880Ylb ? next4 : null);
        } else {
            interfaceC887880Ylb = null;
        }
        this.c = interfaceC887880Ylb;
        C0ZHL c0zhl3 = this.a;
        if (c0zhl3 != null && (c874120YAt3 = c0zhl3.LIZLLL) != null) {
            Iterator<T> it3 = c874120YAt3.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (next3 == null || (next3 instanceof InterfaceC891850Ys0)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            interfaceC891850Ys0 = (InterfaceC891850Ys0) (next3 instanceof InterfaceC891850Ys0 ? next3 : null);
        } else {
            interfaceC891850Ys0 = null;
        }
        this.d = interfaceC891850Ys0;
        C0ZHL c0zhl4 = this.a;
        if (c0zhl4 != null && (c874120YAt2 = c0zhl4.LIZLLL) != null) {
            Iterator<T> it4 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it4.hasNext()) {
                    next2 = it4.next();
                    if (next2 == null || (next2 instanceof C0ZCK)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            c0zck = (C0ZCK) (next2 instanceof C0ZCK ? next2 : null);
        } else {
            c0zck = null;
        }
        this.e = c0zck;
        C0ZHL c0zhl5 = this.a;
        if (c0zhl5 != null && (c874120YAt = c0zhl5.LIZLLL) != null) {
            Iterator<T> it5 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it5.hasNext()) {
                    next = it5.next();
                    if (next == null || (next instanceof InterfaceC894620YwT)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            interfaceC894620YwT = (InterfaceC894620YwT) (next instanceof InterfaceC894620YwT ? next : null);
        } else {
            interfaceC894620YwT = null;
        }
        this.f = interfaceC894620YwT;
        NextLiveData<String> nextLiveData = new NextLiveData<>("general");
        this.g = nextLiveData;
        NextLiveData<Boolean> nextLiveData2 = new NextLiveData<>(Boolean.TRUE);
        this.h = nextLiveData2;
        this.i = new LinkedHashSet();
        this.j = new LinkedHashSet();
        this.k = new LinkedHashMap();
        C0ZHL c0zhl6 = this.a;
        if (c0zhl6 != null && (fragment3 = c0zhl6.LIZIZ) != null) {
            AbstractC1184630gp8<C898510Z6o> abstractC1184630gp82 = this.b;
            if (abstractC1184630gp82 != null) {
                abstractC1184630gp82.LJJIIZI(fragment3, new AObjectS164S0100000_26(this, 14));
            }
            AbstractC1184630gp8<C898510Z6o> abstractC1184630gp83 = this.b;
            if (abstractC1184630gp83 != null) {
                abstractC1184630gp83.LJJJJJ(fragment3, new AObjectS164S0100000_26(this, 15));
            }
        }
        C0ZHL c0zhl7 = this.a;
        if (c0zhl7 != null && (fragmentActivity = c0zhl7.LIZJ) != null) {
            SearchIntermediateViewModel.Companion.getClass();
            SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).yl1().observe(fragmentActivity, new C511970Jvk(AFLambdaS377S0000000_19.get$arr$(302)));
        }
        C0ZHL c0zhl8 = this.a;
        if (c0zhl8 != null && (fragment2 = c0zhl8.LIZIZ) != null) {
            nextLiveData.observe(fragment2, new C511970Jvk(new ALambdaS910S0100000_26(this, 58)));
        }
        C0ZHL c0zhl9 = this.a;
        if (c0zhl9 != null && (fragment = c0zhl9.LIZIZ) != null) {
            nextLiveData2.observe(fragment, new C511970Jvk(new ALambdaS910S0100000_26(this, 57)));
        }
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb2 = this.c;
        if (interfaceC887880Ylb2 != null) {
            c898510Z6oH = interfaceC887880Ylb2.h();
        } else {
            c898510Z6oH = null;
        }
        if (this.l == null) {
            if (c898510Z6oH != null && (flatList = c898510Z6oH.getFlatList()) != null) {
                Iterator<T> it6 = flatList.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    Object next6 = it6.next();
                    if (Zk1((FeedStructModel) next6)) {
                        feedStructModel = next6;
                        break;
                    }
                }
                feedStructModel = feedStructModel;
            }
            this.l = feedStructModel;
        }
    }

    public final boolean cl1(FeedStructModel feedStructModel, TreeEditApi treeEditApi, List<FeedStructModel> list) {
        CopyOnWriteArrayList<FeedStructModel> children;
        FeedStructModel feedStructModelM1036getParent;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2;
        Boolean boolValueOf;
        boolean zCl1 = false;
        if (Zk1(feedStructModel)) {
            if (feedStructModel == null || (feedStructModelM1036getParent = feedStructModel.m1036getParent()) == null) {
                return true;
            }
            if (treeEditApi != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApi.LIZ(feedStructModelM1036getParent);
            } else {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = null;
            }
            if (list != null) {
                for (FeedStructModel feedStructModel2 : list) {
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
            Iterator<FeedStructModel> it = children.iterator();
            while (it.hasNext()) {
                zCl1 = cl1(it.next(), treeEditApi, list);
                if (zCl1) {
                    return true;
                }
            }
        }
        return zCl1;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dl1(com.ss.ugc.android.cachalot.core.model.FeedStructModel r8, com.ss.ugc.android.cachalot.core.model.TreeEditApi r9, java.util.List<com.ss.ugc.android.cachalot.core.model.FeedStructModel> r10) {
        /*
            r7 = this;
            boolean r0 = r7.Zk1(r8)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r6 = 0
            if (r8 == 0) goto L4f
            java.util.concurrent.CopyOnWriteArrayList r5 = r8.getChildren()
            if (r5 == 0) goto L4f
            r4 = 0
            r3 = 0
        L13:
            int r0 = r5.size()
            if (r4 >= r0) goto L4e
            java.lang.Object r2 = r5.get(r4)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r2 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r2
            if (r3 == 0) goto L47
            if (r9 == 0) goto L45
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1 r0 = r9.LIZ(r2)
            if (r0 == 0) goto L45
            r0.LIZJ = r6
            boolean r0 = r0.remove()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L36:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0 = r10
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r2)
            goto L13
        L45:
            r1 = 0
            goto L36
        L47:
            boolean r3 = r7.dl1(r2, r9, r10)
            int r4 = r4 + 1
            goto L13
        L4e:
            return r3
        L4f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.interest.viewmodel.SearchInterestChannelViewModel.dl1(com.ss.ugc.android.cachalot.core.model.FeedStructModel, com.ss.ugc.android.cachalot.core.model.TreeEditApi, java.util.List):boolean");
    }
}

package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.AbstractC552260LeX;
import X.C083V;
import X.C0MEM;
import X.C1B8J;
import X.C1BBR;
import X.C1BN0;
import X.C2127808Fd;
import X.C569070MDm;
import X.C569140MDt;
import X.C788130Up6;
import X.C896303Vm;
import X.InterfaceC1021000cZD;
import X.InterfaceC1234520i7b;
import X.InterfaceC1665400tKZ;
import X.InterfaceC1682730tmW;
import Y.AComparatorS55S0000000_1;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.mob.Constants$PlaceholderFailedReason;
import com.ss.android.ugc.aweme.c2page.common.mob.Constants$PlaceholderSuccessReason;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CacheAction;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.viewmodel.InitFetchAction;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommonCacheComponent extends C1B8J {
    public boolean c;
    public long h;
    public boolean q;
    public final String b = "CommonCacheComponent";
    public boolean d = true;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 91));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 92));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS844S0100000_13(this, 96));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 94));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 101));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 93));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 99));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8812m = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 98));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 100));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 95));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 97));

    public final C2FeedCommonCacheManager LJJIIZI() {
        return (C2FeedCommonCacheManager) this.e.getValue();
    }

    public final AbstractC552260LeX<?> LJJIJ() {
        return (AbstractC552260LeX) this.f.getValue();
    }

    public final boolean LJJIJIIJI() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    public final boolean LJJIJIIJIL() {
        NextLiveData<Aweme> nextLiveData;
        C569070MDm c569070MDm = (C569070MDm) this.g.getValue();
        if (c569070MDm != null && (nextLiveData = c569070MDm.a) != null && nextLiveData.getValue() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        String eventType = LJIILIIL().getScene().getValue();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C2VariableStore.INSTANCE.getClass();
        C2VariableStore.LJIIIZ(eventType).LJFF = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0MDo] */
    public final void LJJIJL() {
        FragmentActivity activity;
        String aid;
        if (this.q) {
            this.q = false;
            Fragment fragment = LJIILIIL().getFragment();
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) C788130Up6.LJFF(InterfaceC1665400tKZ.class, activity);
                if (interfaceC1682730tmW != 0) {
                    C2127808Fd c2127808Fd = new C2127808Fd();
                    c2127808Fd.LIZ.LIZJ = interfaceC1682730tmW.getCurrentPosition();
                    Aweme currentItem = interfaceC1682730tmW.getCurrentItem();
                    Integer numValueOf = null;
                    if (currentItem == null || (aid = currentItem.getAid()) == null) {
                        aid = "";
                    }
                    c2127808Fd.LIZ.LIZLLL = aid;
                    HashSet<String> hashSetLIZIZ = C896303Vm.LIZIZ(LJIILIIL().getScene().getValue());
                    DeleteParams deleteParams = c2127808Fd.LIZ;
                    deleteParams.LJFF = hashSetLIZIZ;
                    deleteParams.LIZIZ = 4;
                    deleteParams.LIZ = 1;
                    DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
                    Intrinsics.checkNotNull(deleteParamsLIZ);
                    C083V c083vQ7 = interfaceC1682730tmW.Q7(deleteParamsLIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delete result status code: ");
                    if (c083vQ7 != null) {
                        numValueOf = Integer.valueOf(c083vQ7.LIZJ);
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    C896303Vm.LIZIZ(LJIILIIL().getScene().getValue()).clear();
                    interfaceC1682730tmW.Yr(new InterfaceC1021000cZD() { // from class: X.0MDo
                        @Override // X.InterfaceC1021000cZD
                        public final void LIZ(FeedItemList originData, FeedItemList newData) {
                            Intrinsics.checkNotNullParameter(originData, "originData");
                            Intrinsics.checkNotNullParameter(newData, "newData");
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJIL() {
        AbstractC552260LeX<?> abstractC552260LeXLJJIJ;
        AbstractC552260LeX<?> abstractC552260LeXLJJIJ2;
        if (LJJIJIIJI() && this.c && (abstractC552260LeXLJJIJ = LJJIJ()) != null) {
            List listLIZJ = C896303Vm.LIZJ(LJIILIIL().getScene().getValue(), false);
            if (listLIZJ.size() != 6) {
                MobEventsKt.LJIIL(C1BBR.LJII(this), Constants$PlaceholderFailedReason.FEED_NO_ENOUGH_COUNT);
                LJIILIIL().M70(new C569140MDt(this.h, C2CacheAction.LOAD_C1_CACHE_FAIL, null, null, null, null, 124), IDispatcher.EventType.NONE);
            }
            if (listLIZJ.size() == 6 && 1 != 0) {
                if (((Boolean) this.n.getValue()).booleanValue()) {
                    if (TextUtils.equals(LJIILIIL().getScene().getValue(), "homepage_square")) {
                        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                        if (mPFTabChangeAbility != null) {
                            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.0MDk
                                @Override // X.InterfaceC1234520i7b
                                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                                    if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                                        this.a.LJJIJL();
                                    } else {
                                        if (!Intrinsics.areEqual(tabId, "homepage_square")) {
                                            return;
                                        }
                                        Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot");
                                    }
                                }
                            }, "homepage_hot_container");
                        }
                    } else {
                        C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
                        if (mPFTabChangeAbility2 != null) {
                            mPFTabChangeAbility2.yV(new InterfaceC1234520i7b() { // from class: X.0MDl
                                @Override // X.InterfaceC1234520i7b
                                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                                    if (Intrinsics.areEqual(tabId, "homepage_hot")) {
                                        this.a.LJJIJL();
                                    }
                                }
                            }, "homepage_home");
                        }
                    }
                }
                if (((Boolean) this.l.getValue()).booleanValue()) {
                    AbstractC552260LeX<?> abstractC552260LeXLJJIJ3 = LJJIJ();
                    if (abstractC552260LeXLJJIJ3 != null) {
                        abstractC552260LeXLJJIJ3.Hl1(InitFetchAction.RefreshByCacheReq);
                    }
                } else if (((Boolean) this.f8812m.getValue()).booleanValue() && (abstractC552260LeXLJJIJ2 = LJJIJ()) != null) {
                    abstractC552260LeXLJJIJ2.Hl1(InitFetchAction.LoadMore);
                }
                MobEventsKt.LJIILIIL(C1BBR.LJII(this), Constants$PlaceholderSuccessReason.READ_FEED, null, null, null);
                LJIILIIL().M70(new C569140MDt(this.h, C2CacheAction.LOAD_C1_CACHE_SUCCESS, null, null, null, null, 124), IDispatcher.EventType.NONE);
                if (LJJIJIIJIL()) {
                    boolean zIsEmpty = listLIZJ.isEmpty();
                    List mutableList = listLIZJ;
                    if (!zIsEmpty) {
                        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(listLIZJ, new AComparatorS55S0000000_1(11)));
                    }
                    LJJIIJZLJL(mutableList);
                    abstractC552260LeXLJJIJ.pl1(mutableList, true, false);
                } else {
                    abstractC552260LeXLJJIJ.pl1(listLIZJ, true, false);
                }
                this.q = true;
            }
        }
    }

    public final void LJJIIJZLJL(List<Aweme> list) {
        C569070MDm c569070MDm;
        NextLiveData<Aweme> nextLiveData;
        Aweme value;
        InitFetchAction initFetchAction;
        if (LJJIJIIJIL() && list != null && (!list.isEmpty()) && (c569070MDm = (C569070MDm) this.g.getValue()) != null && (nextLiveData = c569070MDm.a) != null && (value = nextLiveData.getValue()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (TextUtils.equals(((Aweme) obj).getAid(), value.getAid())) {
                    arrayList.add(obj);
                }
            }
            list.removeAll(arrayList);
            list.add(0, value);
            AbstractC552260LeX<?> abstractC552260LeXLJJIJ = LJJIJ();
            if (abstractC552260LeXLJJIJ != null) {
                initFetchAction = abstractC552260LeXLJJIJ.z;
            } else {
                initFetchAction = null;
            }
            if (initFetchAction == InitFetchAction.RefreshByCacheReq) {
                C0MEM c0mem = LJIILIIL().getArguments().LIZ.LIZIZ.LIZ.LJ;
                if (c0mem != null && c0mem.LJI()) {
                    return;
                }
                value.putOtherParams("C2_REF_KEEP_COUNT", 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    @Override // X.C1B8J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(android.view.View r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent.LJJIII(android.view.View, android.os.Bundle):void");
    }
}

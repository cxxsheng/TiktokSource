package com.ss.android.ugc.aweme.bizmodule.common.tabnotice;

import X.C09I5;
import X.C09I9;
import X.C09IA;
import X.C1002590c5W;
import X.C1990207k9;
import X.C547560LSt;
import X.C5660022l;
import X.C972340bIj;
import X.C972350bIk;
import X.C972460bIv;
import X.C973590bKk;
import X.C973600bKl;
import X.C978420bSX;
import X.C978450bSa;
import X.C979750bUg;
import X.C989900bl3;
import X.C993790brK;
import X.InterfaceC972330bIi;
import X.InterfaceC972360bIl;
import X.InterfaceC972370bIm;
import X.InterfaceC973680bKt;
import X.InterfaceC978440bSZ;
import X.InterfaceC981130bWu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.TabNoticeApi;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.model.TabNoticeDataStruct;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TabNoticeComponent implements InterfaceC972370bIm<TabNoticeDataStruct, C1990207k9>, InterfaceC972360bIl<TabNoticeDataStruct, C1990207k9> {
    public final InterfaceC973680bKt a;
    public final InterfaceC981130bWu b;
    public final Lazy c;
    public C973600bKl d;

    public final List<InterfaceC978440bSZ> LIZIZ() {
        return (List) this.c.getValue();
    }

    public final void onDestroy() {
        List<InterfaceC978440bSZ> listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC978440bSZ) it.next()).onDestroy();
            }
        }
    }

    public static List LIZJ() {
        return CollectionsKt__CollectionsKt.arrayListOf(RefreshType.INIT, RefreshType.PULL_DOWN, RefreshType.CLICK_BOTTOM_NAV, RefreshType.REFRESH_FULL_AND_DUAL, RefreshType.UNDERTAKE_AUTO_REFRESH);
    }

    public final C972340bIj<TabNoticeDataStruct, C1990207k9> LIZ() {
        return new C972340bIj<>("tab_notice", this, AFLambdaS381S0000000_23.get$arr$(148), CollectionsKt__CollectionsKt.arrayListOf(RefreshScene.NOW), LIZJ());
    }

    @Override // X.InterfaceC972370bIm
    public final C972350bIk<TabNoticeDataStruct, C1990207k9> LLIZ() {
        return new C972350bIk<>("tab_notice", this, AFLambdaS381S0000000_23.get$arr$(149), CollectionsKt__CollectionsKt.arrayListOf(RefreshScene.NOW), LIZJ(), (Function1) null, 96);
    }

    @Override // X.InterfaceC972360bIl
    public final void LLIILII(InterfaceC972330bIi interfaceC972330bIi) {
        TabNoticeDataStruct data = (TabNoticeDataStruct) interfaceC972330bIi;
        Intrinsics.checkNotNullParameter(data, "data");
        LJLJL(data);
    }

    @Override // X.InterfaceC972370bIm
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void LJLJL(TabNoticeDataStruct data) {
        List<InterfaceC978440bSZ> listLIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        C973600bKl refreshEvent = data.getRefreshEvent();
        if ((refreshEvent != null || (refreshEvent = this.d) != null) && (listLIZIZ = LIZIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZIZ) {
                if (((InterfaceC978440bSZ) obj).LJIJ().contains(refreshEvent.LIZIZ)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC978440bSZ) it.next()).LJIJI(data);
            }
        }
    }

    public TabNoticeComponent(InterfaceC973680bKt nearbyContext, InterfaceC981130bWu c2Container) {
        Intrinsics.checkNotNullParameter(nearbyContext, "nearbyContext");
        Intrinsics.checkNotNullParameter(c2Container, "c2Container");
        this.a = nearbyContext;
        this.b = c2Container;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(327));
        List<InterfaceC978440bSZ> listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC978440bSZ) it.next()).LJIJJ(this.a, this.b);
            }
        }
    }

    @Override // X.InterfaceC972360bIl
    public final Object LLJIJIL(C973590bKk<C1990207k9> c973590bKk, C972460bIv c972460bIv, Continuation<? super TabNoticeDataStruct> continuation) {
        return LJJJJZI(c973590bKk, null, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC972370bIm
    public final Object LJJJJZI(C973590bKk<C1990207k9> c973590bKk, CoroutineContext coroutineContext, Continuation<? super TabNoticeDataStruct> continuation) {
        Integer numValueOf;
        C09I5 c09ia;
        String str;
        C973600bKl c973600bKl = c973590bKk.LIZ;
        this.d = c973600bKl;
        RefreshType refreshType = c973600bKl.LIZIZ;
        List<InterfaceC978440bSZ> listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZIZ) {
                if (((InterfaceC978440bSZ) obj).LJIJ().contains(refreshType)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC978440bSZ) it.next()).LIZJ();
            }
        }
        new HashMap();
        List<InterfaceC978440bSZ> listLIZIZ2 = LIZIZ();
        if (listLIZIZ2 != null) {
            Iterator<T> it2 = listLIZIZ2.iterator();
            while (it2.hasNext()) {
                ((InterfaceC978440bSZ) it2.next()).LJIILIIL();
            }
        }
        NearbyFeedStyle nearbyFeedStyleLJFF = C1002590c5W.LIZIZ(this.a.getPageType()).LJFF();
        if (nearbyFeedStyleLJFF != null) {
            numValueOf = Integer.valueOf(nearbyFeedStyleLJFF.ordinal());
        } else {
            numValueOf = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, numValueOf);
        new C978450bSa(3, iLIZIZ, null);
        List<Interceptor> list = TabNoticeApi.LIZ;
        try {
            TabNoticeApi.ITabNoticeRetrofitApi iTabNoticeRetrofitApiLIZ = C978420bSX.LIZ();
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(C979750bUg.LIZJ(Integer.valueOf(iLIZIZ)));
            if (c993790brKLJIIL == null || (str = c993790brKLJIIL.LIZLLL) == null) {
                str = null;
            }
            c09ia = ResultKt.LIZIZ(iTabNoticeRetrofitApiLIZ.requestTabNotice(3, 3, str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.tab16.tab23", "retabnot", "java/lang/Exception", ProfileManager.VERSION);
            c09ia = new C09IA(e);
        }
        TabNoticeDataStruct tabNoticeDataStruct = new TabNoticeDataStruct(false, null);
        if (c09ia instanceof C09I9) {
            tabNoticeDataStruct = new TabNoticeDataStruct(true, ((TabNoticeResponse) ((C09I9) c09ia).LIZIZ).getGroupon_feed_insert_cards());
            RefreshType refreshType2 = c973590bKk.LIZ.LIZIZ;
            List<InterfaceC978440bSZ> listLIZIZ3 = LIZIZ();
            if (listLIZIZ3 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listLIZIZ3) {
                    if (((InterfaceC978440bSZ) obj2).LJIJ().contains(refreshType2)) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    ((InterfaceC978440bSZ) it3.next()).LIZ();
                }
            }
            C5660022l.LIZ(null, null, true, "tab_notice");
        } else if (c09ia instanceof C09IA) {
            RefreshType refreshType3 = c973590bKk.LIZ.LIZIZ;
            String message = ((C09IA) c09ia).LIZIZ.getMessage();
            List<InterfaceC978440bSZ> listLIZIZ4 = LIZIZ();
            if (listLIZIZ4 != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listLIZIZ4) {
                    if (((InterfaceC978440bSZ) obj3).LJIJ().contains(refreshType3)) {
                        arrayList3.add(obj3);
                    }
                }
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    ((InterfaceC978440bSZ) it4.next()).onRequestFail();
                    C5660022l.LIZ(message, null, false, "tab_notice");
                }
            }
        }
        return tabNoticeDataStruct;
    }
}

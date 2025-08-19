package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C039G;
import X.C03VF;
import X.C03VG;
import X.C03VH;
import X.C03VI;
import X.C0O4K;
import X.C1AS6;
import X.C1BN0;
import X.C20166713ok;
import X.C788130Up6;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.dot.ab.TabDotCheckSwitchsKt;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.dotcheck.TabDotCheckFetcherManager;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFHomeRedDotMonitorComponent extends BaseComponent<ViewModel> implements C03VH {
    public static final /* synthetic */ Collection d;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    static {
        ArrayList arrayList = new ArrayList(3);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onViewDestroy"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFHomeRedDotMonitorComponent";
    }

    public MPFHomeRedDotMonitorComponent() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(565));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(566));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 293));
    }

    @Override // X.C03VH
    public final void LJZ() {
        if (!Intrinsics.areEqual(((Map) TabDotCheckSwitchsKt.LIZ.getValue()).get("homepage_notification"), Boolean.TRUE)) {
            C1AS6 c1as6 = C1AS6.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTabDotCheckManager ");
            sb.append("homepage_notification");
            sb.append(" not open dot check switch.");
            String strRelease = StringBuilderCache.release(sb);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1as6.getClass();
                PLog.LJFF("RedDotMonitorComponent", strRelease);
                return;
            }
            return;
        }
        C03VG c03vg = (C03VG) ((ConcurrentHashMap) this.a.getValue()).get("homepage_notification");
        if (c03vg == null) {
            C1AS6 c1as62 = C1AS6.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getTabDotCheckManager ");
            sb2.append("homepage_notification");
            sb2.append(" tabDotCheckManager null.");
            String strRelease2 = StringBuilderCache.release(sb2);
            if (HpHomeLogPerformanceOptExp.LIZ()) {
                return;
            }
            c1as62.getClass();
            PLog.LJFF("RedDotMonitorComponent", strRelease2);
            return;
        }
        c03vg.kg();
    }

    public final void LLFZ(String str, String str2, boolean z) {
        Object objPutIfAbsent;
        C1AS6 c1as6 = C1AS6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyEnterTab tabId:");
        sb.append(str);
        sb.append(" fromTabId:");
        sb.append(str2);
        sb.append(". isNewTabTop:");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1as6.getClass();
            PLog.LJFF("RedDotMonitorComponent", strRelease);
        }
        if (!Intrinsics.areEqual(((Map) TabDotCheckSwitchsKt.LIZ.getValue()).get(str), Boolean.TRUE)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notifyEnterTab ");
            sb2.append(str);
            sb2.append(" not open dot check switch.");
            String strRelease2 = StringBuilderCache.release(sb2);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1as6.getClass();
                PLog.LJFF("RedDotMonitorComponent", strRelease2);
                return;
            }
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a.getValue();
        Object c20166713ok = concurrentHashMap.get(str);
        if (c20166713ok == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (c20166713ok = new C20166713ok(str, z, (TabDotCheckFetcherManager) this.b.getValue())))) != null) {
            c20166713ok = objPutIfAbsent;
        }
        ((C03VG) c20166713ok).lg(str2);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1AS6.LIZIZ.LIZLLL("RedDotMonitorComponent", "onCreate");
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            C03VF c03vf = (C03VF) this.c.getValue();
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(C03VI.class, c03vf, activity);
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.03V9
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (tabId.length() == 0) {
                            return;
                        }
                        this.a.LLFZ(tabId, otherTabChangeInfo.LIZJ, true);
                    }
                }, "homepage_home");
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.yV(new InterfaceC1234520i7b() { // from class: X.03VA
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        String strCurrentShowTab;
                        String strCurrentShowTab2;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (tabId.length() == 0) {
                            return;
                        }
                        String str = otherTabChangeInfo.LIZJ;
                        if (Intrinsics.areEqual(str, "homepage_home")) {
                            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                            if (topTabAbility != null && (strCurrentShowTab2 = topTabAbility.currentShowTab(true)) != null) {
                                str = strCurrentShowTab2;
                            }
                            this.a.LLFZ(tabId, str, false);
                            return;
                        }
                        if (Intrinsics.areEqual(tabId, "homepage_home")) {
                            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                            if (topTabAbility2 != null && (strCurrentShowTab = topTabAbility2.currentShowTab(true)) != null) {
                                tabId = strCurrentShowTab;
                            }
                            this.a.LLFZ(tabId, str, true);
                            return;
                        }
                        this.a.LLFZ(tabId, str, false);
                    }
                }, "root");
                return;
            }
            return;
        }
        if (i == 102) {
            Collection collectionValues = ((ConcurrentHashMap) this.a.getValue()).values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((C03VG) it.next()).clear();
            }
            ((ConcurrentHashMap) this.a.getValue()).clear();
            TabDotCheckFetcherManager tabDotCheckFetcherManager = (TabDotCheckFetcherManager) this.b.getValue();
            ((ConcurrentHashMap) tabDotCheckFetcherManager.LIZIZ.getValue()).clear();
            tabDotCheckFetcherManager.LIZ.set(false);
            return;
        }
        if (i == 103) {
            C1AS6.LIZIZ.LIZLLL("RedDotMonitorComponent", "onDestroy");
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            C03VF c03vf2 = (C03VF) this.c.getValue();
            c788130Up62.getClass();
            C788130Up6.LJIIIIZZ(C03VI.class, c03vf2);
        }
    }
}

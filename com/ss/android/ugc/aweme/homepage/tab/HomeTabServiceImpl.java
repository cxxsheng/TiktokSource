package com.ss.android.ugc.aweme.homepage.tab;

import X.AbstractC21647719h2;
import X.C19512111Fk;
import X.C1B2O;
import X.C1BNJ;
import X.C1BNK;
import X.C1BNR;
import X.C1BNU;
import X.C1BNV;
import X.C1BTA;
import X.C1BTG;
import X.C21330318Ss;
import X.C21330418St;
import X.C2208231BNy;
import X.C2208461BOv;
import X.C2208631BPm;
import X.C2208691BPs;
import X.C2208711BPu;
import X.C2209671BTm;
import X.C2254751D6w;
import X.C2307651FEi;
import X.C565630M0g;
import X.C776602tt;
import X.C782350Ufm;
import X.C788130Up6;
import X.C806920VeJ;
import X.C853490XTk;
import X.InterfaceC1016603rV;
import X.InterfaceC1339640kr9;
import X.InterfaceC2208311BOg;
import X.InterfaceC2208901BQn;
import X.InterfaceC2209291BSa;
import Y.AObjectS163S0100000_25;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.PreloadHomepagePizzaConfigDelayExp;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotManager;
import com.ss.android.ugc.aweme.homepage.api.IHomeTabService;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabPerfOptConfig;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.pizza_api.PzDomainName;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class HomeTabServiceImpl implements IHomeTabService {
    public static volatile HomeTabServiceImpl LIZIZ;
    public final Map<Integer, String> LIZ = new LinkedHashMap();

    public static HomeTabServiceImpl LJJIIJZLJL() {
        if (LIZIZ == null) {
            synchronized (HomeTabServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HomeTabServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean A7() {
        return SnapShotManager.LIZ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LIZIZ() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        return C2208461BOv.LIZIZ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final List<String> LIZJ() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        return C2208461BOv.LIZIZ().LIZJ();
    }

    public static IHomeTabService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeTabService.class, false);
        if (serviceFromMap != null) {
            return (IHomeTabService) serviceFromMap;
        }
        return LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJIIL() {
        String strCurrentShowTab;
        if (Intrinsics.areEqual("homepage_home", "homepage_home")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (strCurrentShowTab = topTabAbility.currentShowTab()) != null) {
                return strCurrentShowTab;
            }
        } else {
            Intrinsics.areEqual("homepage_home", "homepage_bottom");
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJIL() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        if (interfaceC2208311BOgLIZIZ.LJIIJJI("homepage_nearby") != null && !interfaceC2208311BOgLIZIZ.LIZLLL().contains("homepage_nearby")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJJIII() {
        C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
        if (c2254751D6w.LIZIZ() && !((Boolean) PreloadHomepagePizzaConfigDelayExp.LIZ.getValue()).booleanValue()) {
            C2208631BPm.LIZIZ.LIZLLL("preloadHomePizza", "start");
            c2254751D6w.LJI(PzDomainName.HomePage.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJJI(String str) {
        return C2208711BPu.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJIIIIZZ(String str) {
        List<String> list = C776602tt.LIZ;
        if (CollectionsKt___CollectionsKt.contains(C776602tt.LIZ, str)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final int LJIJI(String str) {
        C2208691BPs.LIZ.getClass();
        return C2208691BPs.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJIJJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (getTabPosition(tabId) >= 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String getTabId(int i) {
        C2208691BPs.LIZ.getClass();
        return C2208691BPs.LIZJ(i);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJ(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIILIIL(task, "top_tab");
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJII(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (String) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(Reflection.getOrCreateKotlinClass(fragment.getClass()).hashCode()));
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJIILIIL(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIILIIL(task, "bottom_tab");
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJIILLIIL(String str) {
        String strLJFF;
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        C2208231BNy c2208231BNyLJIIJJI = C2208461BOv.LIZIZ().LJIIJJI(str);
        if (c2208231BNyLJIIJJI != null) {
            strLJFF = c2208231BNyLJIIJJI.LJFF();
        } else {
            strLJFF = null;
        }
        return LJIIIIZZ(strLJFF);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final C2307651FEi LIZLLL(String tabId) {
        C2307651FEi c2307651FEi;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C21330318Ss c21330318Ss = C21330418St.LIZ;
        Map<String, C2307651FEi> mapLIZIZ = c21330318Ss.LIZIZ();
        if (mapLIZIZ != null && (c2307651FEi = mapLIZIZ.get(tabId)) != null) {
            return c2307651FEi;
        }
        C2307651FEi c2307651FEiLIZ = c21330318Ss.LIZ();
        if (c2307651FEiLIZ != null) {
            return c2307651FEiLIZ;
        }
        return new C2307651FEi(0, 45, -1);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final int LJIJ(String containerTabId) {
        Intrinsics.checkNotNullParameter(containerTabId, "containerTabId");
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        if (Intrinsics.areEqual(containerTabId, "homepage_home")) {
            return interfaceC2208311BOgLIZIZ.LIZLLL().size();
        }
        if (Intrinsics.areEqual(containerTabId, "homepage_bottom")) {
            return interfaceC2208311BOgLIZIZ.LIZJ().size();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIJ(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobUnifyExp.LIZ
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobUnifyExp.LIZ
            boolean r0 = r0.contains(r4)
            r2 = 1
            if (r0 != 0) goto L30
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobUnifyExp.LIZJ
            java.lang.Object r0 = r1.getValue()
            X.0UUF r0 = (X.C0UUF) r0
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L30
            java.lang.Object r0 = r1.getValue()
            X.0UUF r0 = (X.C0UUF) r0
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L34
            boolean r0 = r0.contains(r4)
            if (r0 != r2) goto L34
        L30:
            r0 = 1
        L31:
            r0 = r0 ^ 1
            return r0
        L34:
            r0 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.HomeTabServiceImpl.LJJIIJ(java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJIJJLI(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        if (C2208461BOv.LIZIZ().LIZLLL().contains("homepage_hot_container")) {
            return (String) LJJIIZ(tabId).getFirst();
        }
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        if (interfaceC2208311BOgLIZIZ.LIZJ().contains(tabId)) {
            return "homepage_bottom";
        }
        if (interfaceC2208311BOgLIZIZ.LIZLLL().contains(tabId)) {
            return "homepage_home";
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x002d, code lost:
    
        continue;
     */
    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJII(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r5 = X.C2208461BOv.LIZIZ()
            java.util.List r0 = r5.LIZJ()
            int r0 = r0.indexOf(r7)
            if (r0 < 0) goto L18
            java.lang.String r0 = "root"
            return r0
        L18:
            java.util.List r0 = r5.LIZLLL()
            int r0 = r0.indexOf(r7)
            if (r0 < 0) goto L25
            java.lang.String r0 = "homepage_home"
            return r0
        L25:
            java.util.List r0 = r5.LIZLLL()
            java.util.Iterator r4 = r0.iterator()
        L2d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r3 = r4.next()
            java.lang.String r3 = (java.lang.String) r3
            X.1BNy r0 = r5.LJIIJJI(r3)
            if (r0 == 0) goto L2d
            X.1BNU r0 = r0.LJIILIIL()
            if (r0 == 0) goto L2d
            X.1BNV r0 = r0.LIZJ()
            if (r0 == 0) goto L2d
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L2d
            java.util.Iterator r2 = r0.iterator()
            r1 = 0
        L56:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r2.next()
            X.1BNK r0 = (X.C1BNK) r0
            java.lang.String r0 = r0.LIZLLL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L6f
            if (r1 < 0) goto L2d
            return r3
        L6f:
            int r1 = r1 + 1
            goto L56
        L72:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.HomeTabServiceImpl.LJJII(java.lang.String):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final int getTabPosition(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        if (C2208461BOv.LIZIZ().LIZLLL().contains("homepage_hot_container")) {
            return ((Number) LJJIIZ(tabId).getSecond()).intValue();
        }
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        String strLJIJJLI = LJIJJLI(tabId);
        int i = 0;
        if (Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
            Iterator<String> it = interfaceC2208311BOgLIZIZ.LIZLLL().iterator();
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(it.next(), tabId)) {
                    i++;
                } else {
                    return i;
                }
            }
        } else if (Intrinsics.areEqual(strLJIJJLI, "homepage_bottom")) {
            Iterator<String> it2 = interfaceC2208311BOgLIZIZ.LIZJ().iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.areEqual(it2.next(), tabId)) {
                    i++;
                } else {
                    return i;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x003a, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJJIIZ(java.lang.String r7) {
        /*
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r5 = X.C2208461BOv.LIZIZ()
            java.util.List r0 = r5.LIZJ()
            int r0 = r0.indexOf(r7)
            if (r0 < 0) goto L1c
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = "homepage_bottom"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            return r2
        L1c:
            java.util.List r0 = r5.LIZLLL()
            int r0 = r0.indexOf(r7)
            if (r0 < 0) goto L32
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = "homepage_home"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            return r2
        L32:
            java.util.List r0 = r5.LIZLLL()
            java.util.Iterator r6 = r0.iterator()
        L3a:
            boolean r1 = r6.hasNext()
            java.lang.String r3 = ""
            r0 = -1
            if (r1 == 0) goto L8e
            java.lang.Object r4 = r6.next()
            java.lang.String r4 = (java.lang.String) r4
            X.1BNy r0 = r5.LJIIJJI(r4)
            if (r0 == 0) goto L3a
            X.1BNU r0 = r0.LJIILIIL()
            if (r0 == 0) goto L3a
            X.1BNV r0 = r0.LIZJ()
            if (r0 == 0) goto L3a
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L3a
            java.util.Iterator r1 = r0.iterator()
            r2 = 0
        L66:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r1.next()
            X.1BNK r0 = (X.C1BNK) r0
            java.lang.String r0 = r0.LIZLLL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L8b
            if (r2 < 0) goto L3a
            kotlin.Pair r1 = new kotlin.Pair
            if (r4 == 0) goto L83
            r3 = r4
        L83:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.<init>(r3, r0)
            return r1
        L8b:
            int r2 = r2 + 1
            goto L66
        L8e:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.HomeTabServiceImpl.LJJIIZ(java.lang.String):kotlin.Pair");
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJJIFFI(String tabId) {
        C1BNV c1bnvLIZJ;
        List<C2208231BNy> listLIZ;
        C1BNJ c1bnjLJIIL;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        for (String str : interfaceC2208311BOgLIZIZ.LIZJ()) {
            if (Intrinsics.areEqual(str, tabId) && (c1bnjLJIIL = interfaceC2208311BOgLIZIZ.LJIIL(str)) != null) {
                return c1bnjLJIIL.LJFF();
            }
        }
        Iterator<T> it = interfaceC2208311BOgLIZIZ.LIZLLL().iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                return null;
            }
            String str2 = (String) it.next();
            C2208231BNy c2208231BNyLJIIJJI = interfaceC2208311BOgLIZIZ.LJIIJJI(str2);
            if (c2208231BNyLJIIJJI != null) {
                if (Intrinsics.areEqual(str2, tabId)) {
                    return c2208231BNyLJIIJJI.LJFF();
                }
                C1BNU c1bnuLJIILIIL = c2208231BNyLJIIJJI.LJIILIIL();
                if (c1bnuLJIILIIL != null && (c1bnvLIZJ = c1bnuLJIILIIL.LIZJ()) != null && (listLIZ = c1bnvLIZJ.LIZ()) != null) {
                    Iterator<T> it2 = listLIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), tabId)) {
                            obj = next;
                            break;
                        }
                    }
                    C1BNK c1bnk = (C1BNK) obj;
                    if (c1bnk != null) {
                        return c1bnk.LJFF();
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJI(Fragment owner, AObjectS163S0100000_25 observer) {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(owner, observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJIIJ(String tabId, String containerTabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(containerTabId, "containerTabId");
        return Intrinsics.areEqual(LJIJJLI(tabId), containerTabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJJ(LifecycleOwner owner, Observer<Boolean> observer) {
        C2209671BTm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.b) != null) {
            mutableLiveData.observe(owner, observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJIILL(Boolean bool, String tabId) {
        ITopTabAbility topTabAbility;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            if (Intrinsics.areEqual(bottomTabAbility.currentShowTab(), tabId)) {
                bottomTabAbility.e31();
            } else {
                if (!Intrinsics.areEqual(bottomTabAbility.currentShowTab(), "homepage_home") || (topTabAbility = EzHomePage.getTopTabAbility()) == null || !Intrinsics.areEqual(topTabAbility.currentShowTab(), tabId)) {
                    return;
                }
                topTabAbility.refreshTheme(bool);
                bottomTabAbility.e31();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final Class<?> LJIILJJIL(Context context, String tabId) {
        IHomeBottomTabAbility bottomTabAbility;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (context instanceof LifecycleOwner) {
            C788130Up6.LIZ.getClass();
            bottomTabAbility = (IHomeBottomTabAbility) C788130Up6.LJFF(IHomeBottomTabAbility.class, (LifecycleOwner) context);
        } else {
            bottomTabAbility = EzHomePage.getBottomTabAbility();
        }
        if (bottomTabAbility == null) {
            ALog.e("HomeTabService", "bottomAbility is null");
            EnsureManager.ensureNotReachHere(new RuntimeException("bottomAbility is null"));
            return HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getItemForMainPageFragment(tabId);
        }
        Class<?> clsBj0 = bottomTabAbility.bj0(tabId);
        if (clsBj0 == null) {
            if (!Intrinsics.areEqual(tabId, "homepage_publish")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HomeTabServiceImpl.getFragmentClazz() null, return Fragment, tabId: ");
                sb.append(tabId);
                String strRelease = StringBuilderCache.release(sb);
                ALog.e("HomeTabService", strRelease);
                EnsureManager.ensureNotReachHere(new RuntimeException(strRelease));
                return null;
            }
            return null;
        }
        this.LIZ.put(Integer.valueOf(clsBj0.hashCode()), tabId);
        return clsBj0;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJIIZILJ(String tabId, boolean z) {
        String title;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        String strLJIJJLI = LJIJJLI(tabId);
        if (Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                title = topTabAbility.getTitle(tabId);
                if (title == null || title.length() == 0) {
                }
            } else {
                title = null;
            }
            if (!z) {
                C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                C2208231BNy c2208231BNyLJIIJJI = C2208461BOv.LIZIZ().LJIIJJI(tabId);
                if (c2208231BNyLJIIJJI == null) {
                    return null;
                }
                return c2208231BNyLJIIJJI.LJ();
            }
        } else {
            if (!Intrinsics.areEqual(strLJIJJLI, "homepage_bottom")) {
                return null;
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                title = bottomTabAbility.getTitle(tabId);
                if (title == null || title.length() == 0) {
                }
            } else {
                title = null;
            }
            if (!z) {
                C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
                C1BNJ c1bnjLJIIL = C2208461BOv.LIZIZ().LJIIL(tabId);
                if (c1bnjLJIIL == null) {
                    return null;
                }
                return c1bnjLJIIL.LJ();
            }
        }
        return title;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJIIIZ(FragmentActivity activity, String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        AbstractC21647719h2.w.getClass();
        if (Intrinsics.areEqual(C565630M0g.LIZ(activity).getCurrentPagerName(), "page_feed")) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                if (Intrinsics.areEqual(bottomTabAbility.currentShowTab(), "homepage_home")) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        C853490XTk.LIZIZ(activity, activity.getWindow(), !topTabAbility.isCurrentDarkMode(false));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(businessId);
                        sb.append(" call refresh in ");
                        sb.append(topTabAbility.currentShowTab());
                        sb.append(", curIsDarkMode = ");
                        sb.append(topTabAbility.isCurrentDarkMode(false));
                        ALog.d("RefreshStatusBar", StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(bottomTabAbility.currentShowTab(), "homepage_profile")) {
                    C19512111Fk.LIZIZ.recoverCurStatusBarFontColor(activity);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(businessId);
                    sb2.append(" call refresh in homepage_profile");
                    ALog.d("RefreshStatusBar", StringBuilderCache.release(sb2));
                    return;
                }
                C853490XTk.LIZIZ(activity, activity.getWindow(), !bottomTabAbility.jg0());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(businessId);
                sb3.append(" call refresh in ");
                sb3.append(bottomTabAbility.currentShowTab());
                sb3.append(", curIsDarkMode = ");
                sb3.append(bottomTabAbility.jg0());
                ALog.d("RefreshStatusBar", StringBuilderCache.release(sb3));
                return;
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(businessId);
        sb4.append(" call refresh, but now is not in page_feed, abort!");
        ALog.d("RefreshStatusBar", StringBuilderCache.release(sb4));
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJIIJJI(Fragment fragment, boolean z) {
        Map<String, Fragment> mapKE;
        Fragment parentFragment;
        if (fragment == null) {
            C806920VeJ.LIZIZ.LIZ("HomeTabService", "onBindPageRenderDataFinish fragment is null!");
            return;
        }
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner == null) {
            return;
        }
        while (fragment.getParentFragment() != null && !(fragment.getParentFragment() instanceof InterfaceC2209291BSa) && !(fragment.getParentFragment() instanceof InterfaceC1339640kr9) && (parentFragment = fragment.getParentFragment()) != null) {
            fragment = parentFragment;
        }
        String strLJII = C1BTA.LIZIZ.LJII(fragment);
        LifecycleOwner mainActivityLifecycleOwner2 = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        String key = null;
        if (mainActivityLifecycleOwner2 != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, mainActivityLifecycleOwner2);
            if (interfaceC2208901BQn != null && (mapKE = interfaceC2208901BQn.KE()) != null) {
                for (Map.Entry<String, Fragment> entry : mapKE.entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue(), fragment)) {
                        key = entry.getKey();
                    }
                }
            }
        }
        if (strLJII == null && (strLJII = key) == null) {
            strLJII = "";
        }
        String strLJIJJLI = C1BTA.LIZIZ.LJIJJLI(strLJII);
        if (Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
            C788130Up6.LIZ.getClass();
            InterfaceC2208901BQn interfaceC2208901BQn2 = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, mainActivityLifecycleOwner);
            if (interfaceC2208901BQn2 != null) {
                interfaceC2208901BQn2.Rb(strLJII, false, z);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(strLJIJJLI, "homepage_bottom")) {
            return;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1016603rV interfaceC1016603rV = (InterfaceC1016603rV) C788130Up6.LJFF(InterfaceC1016603rV.class, mainActivityLifecycleOwner);
        if (interfaceC1016603rV == null) {
            return;
        }
        interfaceC1016603rV.Rb(strLJII, false, z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJFF(String businessId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner == null) {
            return;
        }
        String strLJIJJLI = C1BTA.LIZIZ.LJIJJLI(businessId);
        if (Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
            C788130Up6.LIZ.getClass();
            InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, mainActivityLifecycleOwner);
            if (interfaceC2208901BQn != null) {
                interfaceC2208901BQn.Rb(businessId, z, z2);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(strLJIJJLI, "homepage_bottom")) {
            return;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1016603rV interfaceC1016603rV = (InterfaceC1016603rV) C788130Up6.LJFF(InterfaceC1016603rV.class, mainActivityLifecycleOwner);
        if (interfaceC1016603rV == null) {
            return;
        }
        interfaceC1016603rV.Rb(businessId, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final Fragment getFragment(Context context, String tabId, String str) {
        ITopTabAbility topTabAbility;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (context instanceof LifecycleOwner) {
            C788130Up6.LIZ.getClass();
            topTabAbility = (ITopTabAbility) C788130Up6.LJFF(ITopTabAbility.class, (LifecycleOwner) context);
        } else {
            topTabAbility = EzHomePage.getTopTabAbility();
        }
        if (!HpTabPerfOptConfig.LIZ()) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFragment(), context: ");
            sb.append(context);
            sb.append(", tabId: ");
            sb.append(tabId);
            sb.append(", topAbility: ");
            sb.append(topTabAbility);
            sb.append(", mainActivityLifecycleOwner: ");
            sb.append(EzHomePage.INSTANCE.getMainActivityLifecycleOwner());
            c1btg.LIZLLL("HomeTabService", StringBuilderCache.release(sb));
        }
        if (topTabAbility == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("topAbility is null, context: ");
            sb2.append(context);
            sb2.append(", tabId: ");
            sb2.append(tabId);
            String strRelease = StringBuilderCache.release(sb2);
            C1BTG.LIZIZ.LIZ("HomeTabService", strRelease);
            EnsureManager.ensureNotReachHere(new RuntimeException(strRelease));
            HomePageUIFrameService homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false);
            int iLIZ = C1BNR.LIZ(tabId);
            if (str == null) {
                str = "";
            }
            return homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.getItemForPagerInMainFragment(iLIZ, str);
        }
        Fragment fragment = topTabAbility.getFragment(context, tabId, str);
        if (!HpTabPerfOptConfig.LIZ()) {
            C1BTG c1btg2 = C1BTG.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getFragment(), context: ");
            sb3.append(context);
            sb3.append(", tabId: ");
            sb3.append(tabId);
            sb3.append(", fragment: ");
            sb3.append(fragment);
            sb3.append(", mainActivityLifecycleOwner: ");
            sb3.append(EzHomePage.INSTANCE.getMainActivityLifecycleOwner());
            c1btg2.LIZLLL("HomeTabService", StringBuilderCache.release(sb3));
        }
        if (fragment == null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("HomeTabServiceImpl.getFragment() null, return Fragment, tabId: ");
            sb4.append(tabId);
            sb4.append(", eventType: ");
            sb4.append(str);
            sb4.append(" context: ");
            sb4.append(context);
            String strRelease2 = StringBuilderCache.release(sb4);
            C1BTG.LIZIZ.LIZ("HomeTabService", strRelease2);
            EnsureManager.ensureNotReachHere(new RuntimeException(strRelease2));
        } else if (!(fragment instanceof C1B2O)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("HomeTabServiceImpl.getFragment() invalid instance ");
            sb5.append(fragment);
            sb5.append(", tabId: ");
            sb5.append(tabId);
            sb5.append(", eventType: ");
            sb5.append(str);
            String strRelease3 = StringBuilderCache.release(sb5);
            C1BTG.LIZIZ.LIZ("HomeTabService", strRelease3);
            EnsureManager.ensureNotReachHere(new RuntimeException(strRelease3));
            return fragment;
        }
        return fragment;
    }
}

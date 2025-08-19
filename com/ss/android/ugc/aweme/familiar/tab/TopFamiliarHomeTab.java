package com.ss.android.ugc.aweme.familiar.tab;

import X.AbstractC21633419ej;
import X.C084400Df;
import X.C0G0D;
import X.C1025110cfq;
import X.C146F;
import X.C1758680vl1;
import X.C1BKW;
import X.C1BKX;
import X.C1BNM;
import X.C1BQV;
import X.C1BS0;
import X.C1BXO;
import X.C2178971A9k;
import X.C2253801D3f;
import X.C2253931D3s;
import X.C700290RSe;
import X.C788130Up6;
import X.C986103ma;
import X.InterfaceC1146810fq8;
import X.InterfaceC2209261BRx;
import X.InterfaceC2248271CsQ;
import X.InterfaceC2253761D3b;
import X.InterfaceC2253771D3c;
import X.InterfaceC2253951D3u;
import android.content.Context;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ElseTabPreloadExp;
import com.ss.android.ugc.aweme.familiar.dot.FTDHelper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService;
import com.ss.android.ugc.aweme.feed.preload.service.FamiliarCachePreloadServiceImpl;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class TopFamiliarHomeTab extends C1BQV implements C1BS0, IEnterTabPredict {
    public String c;
    public Integer d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    @Override // X.C1BQV, X.C1BN7
    public final String title() {
        return "朋友";
    }

    @Override // X.C1BS0
    public final String X60() {
        return this.c;
    }

    @Override // X.C1BQV
    public final void LJJJLZIJ() {
        super.LJJJLZIJ();
        LJJLIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        return new IEnterTabPredict.SCENE[]{IEnterTabPredict.SCENE.SCENE_KEY_DOWN, IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START, IEnterTabPredict.SCENE.SCENE_AFTER_FORMER_PAGE_STOP, IEnterTabPredict.SCENE.SCENE_BEFORE_FORMER_PAGE_STOP};
    }

    @Override // X.C1BQV
    public final void LJJJJZI() {
        C986103ma.LIZ("TopFamiliarHomeTab", "preclick");
        super.LJJJJZI();
        FamiliarTabService.INSTANCE.getFamiliarTabStatics().LJIILJJIL(1);
    }

    public final InterfaceC2253771D3c LJJLI() {
        LifecycleOwner lifecycleOwner;
        Object obj = this.a.LIZIZ;
        if (!(obj instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) obj) == null) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        return (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, lifecycleOwner);
    }

    public final boolean LJJLIIIIJ() {
        Boolean boolValueOf;
        InterfaceC2248271CsQ interfaceC2248271CsQLJFF = C1025110cfq.LJFF();
        if (interfaceC2248271CsQLJFF != null) {
            boolValueOf = Boolean.valueOf(((FTDHelper) interfaceC2248271CsQLJFF).LJIIIIZZ());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
        InterfaceC2253951D3u interfaceC2253951D3uLJIJJLI = FamiliarTabService.INSTANCE.dotService().LJIJJLI();
        if ((interfaceC2253951D3uLJIJJLI == null || !interfaceC2253951D3uLJIJJLI.ZU()) && !zLIZLLL) {
            return false;
        }
        return true;
    }

    public final void LJJLIIIJ() {
        IFamiliarCachePreloadService iFamiliarCachePreloadServiceLIZ;
        if (!this.g && ElseTabPreloadExp.LIZ()) {
            this.g = true;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarCachePreloadService.class, false);
            if (serviceFromMap != null) {
                iFamiliarCachePreloadServiceLIZ = (IFamiliarCachePreloadService) serviceFromMap;
            } else {
                iFamiliarCachePreloadServiceLIZ = FamiliarCachePreloadServiceImpl.LIZ();
            }
            iFamiliarCachePreloadServiceLIZ.LJI();
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        ActivityResultCaller activityResultCaller;
        if (TiktokSkinHelper.isNightMode()) {
            return true;
        }
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            activityResultCaller = (Fragment) weakReference.get();
        } else {
            activityResultCaller = null;
        }
        if (!(activityResultCaller instanceof C1BXO)) {
            return true;
        }
        return !((C1BXO) activityResultCaller).e();
    }

    @Override // X.C1BS0
    public final void KS(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.c = enterMethod;
    }

    @Override // X.C1BQV
    public final void LJJJJLL(float f) {
        super.LJJJJLL(f);
        LJJLIIIJ();
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        this.d = null;
        this.e = false;
        this.f = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopFamiliarHomeTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.c = "";
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(tabContext, 223));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(267));
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS573S0200000_48(this, tabContext, 13));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
        int i = C2178971A9k.LIZ[predictScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LJJJJLL(1.0f);
                        return;
                    }
                    return;
                }
                LJJLIIIJ();
                return;
            }
            LJJLIIIJ();
            return;
        }
        LJJJLZIJ();
    }

    @Override // X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        C146F iMFPageChangeStateAbility = EzHomePage.INSTANCE.getIMFPageChangeStateAbility();
        if (iMFPageChangeStateAbility != null) {
            iMFPageChangeStateAbility.vG0((InterfaceC2209261BRx) this.j.getValue());
        }
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(C1BS0.class, this);
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) this.h.getValue();
        if (abstractC21633419ej != null) {
            Observer<? super Integer> observer = (Observer) this.i.getValue();
            Intrinsics.checkNotNullParameter(observer, "observer");
            abstractC21633419ej.l.removeObserver(observer);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        boolean zIsAvatarShowing;
        SimpleUser currentUser;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        boolean z = false;
        if (topTabAbility != null) {
            zIsAvatarShowing = topTabAbility.isAvatarShowing(tabId());
        } else {
            zIsAvatarShowing = false;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        Integer numValueOf = null;
        if (topTabAbility2 != null) {
            currentUser = topTabAbility2.getCurrentUser(tabId());
        } else {
            currentUser = null;
        }
        if (zIsAvatarShowing && currentUser != null && !C084400Df.LIZ) {
            InterfaceC2253761D3b familiarTabStatics = FamiliarTabService.INSTANCE.getFamiliarTabStatics();
            String uid = currentUser.getUid();
            if (uid == null) {
                uid = "";
            }
            familiarTabStatics.LJIIJ(uid);
        }
        ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
        if (topTabAbility3 != null) {
            numValueOf = Integer.valueOf(topTabAbility3.getBadgeStyle(tabId()));
        }
        this.d = numValueOf;
        this.e = LJJLIIIIJ();
        if (zIsAvatarShowing && currentUser != null) {
            z = true;
        }
        this.f = z;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        ComponentActivity componentActivity;
        AbstractC21633419ej abstractC21633419ej;
        C986103ma.LIZ("TopFamiliarHomeTab", "onTabCreated: ");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Object obj = this.a.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up6.getClass();
        C788130Up6.LIZ(C1BS0.class, this, (LifecycleOwner) obj);
        C146F iMFPageChangeStateAbility = EzHomePage.INSTANCE.getIMFPageChangeStateAbility();
        if (iMFPageChangeStateAbility != null) {
            iMFPageChangeStateAbility.yh0((InterfaceC2209261BRx) this.j.getValue());
        }
        if (bundle != null && bundle.getInt("key_tab_change_from") == 1006) {
            C700290RSe.LIZIZ("top tab created");
            InterfaceC2253951D3u interfaceC2253951D3uLJIIZILJ = FamiliarTabService.INSTANCE.dotService().LJIIZILJ(Boolean.FALSE);
            if (interfaceC2253951D3uLJIIZILJ != null) {
                interfaceC2253951D3uLJIIZILJ.f4("familiar_new_update_number_dot", null, false);
                interfaceC2253951D3uLJIIZILJ.xM(0, 0, true, "familiar_new_update_number_dot", false, null);
                interfaceC2253951D3uLJIIZILJ.sO(false, null, "familiar_new_update_number_dot", null, true);
            }
            C700290RSe.LIZIZ("top tab hide bottom UI");
            InterfaceC2253771D3c interfaceC2253771D3cLJJLI = LJJLI();
            if (interfaceC2253771D3cLJJLI != null) {
                interfaceC2253771D3cLJJLI.ph0(true);
            }
        }
        Context context = this.a.LIZIZ;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (abstractC21633419ej = (AbstractC21633419ej) this.h.getValue()) != null) {
            abstractC21633419ej.Al1(componentActivity, (Observer) this.i.getValue());
        }
        C2253931D3s.LIZJ(1);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_familiar", (Map<String, String>) params, "com.ss.android.ugc.aweme.familiar.tab.TopFamiliarHomeTab", "com.ss.android.ugc.aweme.familiar.tab.TopFamiliarHomeTab", "onRefreshMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILIIL(String exitType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C1BKX.LIZJ(params, exitType);
        InterfaceC2253761D3b familiarTabStatics = FamiliarTabService.INSTANCE.getFamiliarTabStatics();
        String str = (String) params.get("enter_method");
        if (str == null) {
            str = "";
        }
        familiarTabStatics.LJIIL(str, "");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        Boolean boolValueOf;
        boolean z;
        ITopTabAbility topTabAbility;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C1BKX.LIZIZ(params, enterType);
        if (Intrinsics.areEqual(enterType, "landing")) {
            return;
        }
        String str = (String) params.get("enter_method");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        InterfaceC2248271CsQ interfaceC2248271CsQLJFF = C1025110cfq.LJFF();
        if (interfaceC2248271CsQLJFF != null) {
            boolValueOf = Boolean.valueOf(((FTDHelper) interfaceC2248271CsQLJFF).LJIIIIZZ());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
        boolean z2 = true;
        if (!Intrinsics.areEqual(str, "click_mate_bubble") && !zLIZLLL) {
            z = false;
        } else {
            z = true;
        }
        C2253801D3f c2253801D3f = new C2253801D3f();
        c2253801D3f.LIZ = str;
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if ((topTabAbility2 == null || topTabAbility2.getBadgeStyle(tabId()) <= 0) && (((topTabAbility = EzHomePage.getTopTabAbility()) == null || !topTabAbility.isAvatarShowing(tabId())) && !z)) {
            z2 = false;
        }
        c2253801D3f.LIZIZ = Boolean.valueOf(z2);
        String str3 = (String) params.get("enter_from");
        if (str3 != null) {
            str2 = str3;
        }
        c2253801D3f.LIZLLL = str2;
        c2253801D3f.LJFF = z;
        FamiliarTabService.INSTANCE.getFamiliarTabStatics().LJIIIZ(c2253801D3f);
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        boolean z;
        ITopTabAbility topTabAbility;
        boolean zIsAvatarShowing;
        SimpleUser currentUser;
        boolean z2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        if (!this.e) {
            this.e = LJJLIIIIJ();
        }
        Bundle routeParams = null;
        boolean z3 = true;
        if (!this.f) {
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                zIsAvatarShowing = topTabAbility2.isAvatarShowing(tabId());
            } else {
                zIsAvatarShowing = false;
            }
            ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
            if (topTabAbility3 != null) {
                currentUser = topTabAbility3.getCurrentUser(tabId());
            } else {
                currentUser = null;
            }
            if (zIsAvatarShowing && currentUser != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f = z2;
        }
        HashMap map = new HashMap();
        map.putAll(LegouBizServiceDefault.LJJIJLIJ().getExtraMobParams("homepage_familiar", event, publicMobParams));
        boolean zAreEqual = Intrinsics.areEqual(publicMobParams.LIZIZ, "click_mate_bubble");
        if (event == MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = publicMobParams.LIZLLL;
        InterfaceC2253761D3b familiarTabStatics = FamiliarTabService.INSTANCE.getFamiliarTabStatics();
        C2253801D3f c2253801D3f = new C2253801D3f();
        c2253801D3f.LJI = this.f;
        c2253801D3f.LJFF = zAreEqual;
        if (!this.e && !zAreEqual) {
            z3 = false;
        }
        c2253801D3f.LIZIZ = Boolean.valueOf(z3);
        c2253801D3f.LIZLLL = publicMobParams.LIZ;
        String str = publicMobParams.LIZIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c2253801D3f.LIZ = str;
        int iValueOf = this.d;
        if (iValueOf == null && ((topTabAbility = EzHomePage.getTopTabAbility()) == null || (iValueOf = Integer.valueOf(topTabAbility.getBadgeStyle(tabId()))) == null)) {
            iValueOf = 0;
        }
        c2253801D3f.LIZJ = iValueOf;
        InterfaceC1146810fq8 homeRouteAbility = EzHomePage.INSTANCE.getHomeRouteAbility();
        if (homeRouteAbility != null) {
            routeParams = homeRouteAbility.getRouteParams();
        }
        c2253801D3f.LJ = routeParams;
        c2253801D3f.LJII = z;
        c2253801D3f.LJIIIIZZ = z4;
        map.putAll(familiarTabStatics.LJIIIIZZ(c2253801D3f));
        return map;
    }

    @Override // X.C1BS0
    public final void f4(String componentId, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (z) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                String strTabId = tabId();
                topTabAbility.showRedPoint(strTabId, null, strTabId, componentId, function1, null, null, null);
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 == null) {
            return;
        }
        topTabAbility2.hideRedPointOrBadge(tabId(), 1, false);
    }

    @Override // X.C1BS0
    public final void YZ0(int i, String componentId, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (i > 0) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                String strTabId = tabId();
                topTabAbility.showRedPoint(strTabId, Integer.valueOf(i), strTabId, componentId, function1, null, new C1758680vl1(z), null);
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 == null) {
            return;
        }
        topTabAbility2.hideRedPointOrBadge(tabId(), 0, false);
    }
}

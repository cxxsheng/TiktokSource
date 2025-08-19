package com.ss.android.ugc.aweme.notmaintenance.bottomtab;

import X.AbstractC1004940c9J;
import X.C1000010c1M;
import X.C1002310c54;
import X.C1003860c7Z;
import X.C1003980c7l;
import X.C1004520c8d;
import X.C1006140cBF;
import X.C1383480lzr;
import X.C16EO;
import X.C1BKW;
import X.C1BNM;
import X.C1BQV;
import X.C1BTA;
import X.C1BXC;
import X.C1FJM;
import X.C20191813sn;
import X.C2208701BPt;
import X.C2401111IsM;
import X.C788130Up6;
import X.C972830bJW;
import X.C983220baH;
import X.C989900bl3;
import X.C993790brK;
import X.C995380btt;
import X.C998240byV;
import X.C998990bzi;
import X.InterfaceC1004530c8e;
import X.InterfaceC1004550c8g;
import X.InterfaceC1004980c9N;
import X.InterfaceC994470bsQ;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import bytekn.foundation.logger.Log;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITabVisibilityChangeService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.feed.constants.NearbyDotRemoveEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.ui.IStaggeredNearByFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.homepage.tab.top.impl.defaultimpl.TabVisibilityChangeServiceImpl;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class LifeCommonHomeTab extends C1BQV implements InterfaceC1004550c8g, InterfaceC1004530c8e, InterfaceC1004980c9N, C1FJM, C1BXC {
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public final NearbyPageType f;

    @Override // X.C1BQV, X.C1BN7
    public final Integer LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC2308071FFy
    public final void LJIIIZ(int i, Throwable th, String str, boolean z) {
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // X.C1FJM
    public final String LJJIII() {
        return "default";
    }

    @Override // X.C1FJM
    public final void j4() {
    }

    public NearbyPageType LJJLI() {
        return this.f;
    }

    @Override // X.C1BQV, X.C1BN7
    public void LJIIZILJ() {
        if (this.c) {
            C2401111IsM.LIZIZ.LJJLIIJ(LJJIJLIJ(), LJJLI());
            this.c = false;
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final int LJJIJ() {
        Fragment fragment;
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            fragment = weakReference.get();
        } else {
            fragment = null;
        }
        if (fragment instanceof IStaggeredNearByFragment) {
            return 1;
        }
        return 0;
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        Fragment fragment;
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            fragment = weakReference.get();
        } else {
            fragment = null;
        }
        return iNearbyServiceLIZIZ.LLJZ(fragment);
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean l3() {
        Fragment fragment;
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            fragment = weakReference.get();
        } else {
            fragment = null;
        }
        return iNearbyServiceLIZIZ.LJJLIIIJ(fragment);
    }

    @Override // X.C1BQV
    public final boolean LJJJIL() {
        int i;
        Fragment fragmentKe1;
        C20191813sn c20191813snLIZ = C2208701BPt.LIZ(tabId());
        if (c20191813snLIZ != null) {
            i = c20191813snLIZ.LIZIZ;
        } else {
            i = -1;
        }
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility == null || (fragmentKe1 = iMFPageAbility.Ke1(i)) == null) {
            return true;
        }
        return !C2401111IsM.LIZIZ.LLJJIJIIJIL(fragmentKe1);
    }

    @Override // X.InterfaceC1004980c9N
    public final void qM0(int i) {
        Vn(i);
    }

    @Override // X.InterfaceC1004980c9N
    public final void Hp0(NearbyTabDotInfo nearbyTabDotInfo) {
        ((NearbyDotManager) this.d.getValue()).LIZLLL(nearbyTabDotInfo);
    }

    @Override // X.C1BXC
    public final void LJIILJJIL(int i) {
        C2401111IsM.LIZIZ.LLF(i, LJJLI());
    }

    @Override // X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        NearbyDotManager nearbyDotManager = (NearbyDotManager) this.d.getValue();
        if (nearbyDotManager != null) {
            QmiHandler.removeCallbacksAndMessages2(nearbyDotManager.LIZLLL, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeCommonHomeTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.c = true;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 424));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 423));
        this.f = NearbyPageType.TAB_NEARBY;
    }

    @Override // X.InterfaceC1004530c8e
    public final void Vn(int i) {
        NearbyTabDotInfo nearbyTabDotInfo;
        int value;
        NearbyDotManager nearbyDotManager = (NearbyDotManager) this.d.getValue();
        if (nearbyDotManager != null && (nearbyTabDotInfo = nearbyDotManager.LIZJ) != null) {
            Intrinsics.checkNotNull(nearbyTabDotInfo);
            if (i == nearbyTabDotInfo.getDotScene()) {
                if (i != 5 && i != 7) {
                    value = NearbyDotRemoveEvent.UNKNOWN.getValue();
                } else {
                    value = NearbyDotRemoveEvent.LEAVE_MALL_SHOP.getValue();
                }
                nearbyDotManager.LIZJ(false, null, false, value);
            }
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        ITabVisibilityChangeService iTabVisibilityChangeServiceLIZJ;
        if (LJJLI() == NearbyPageType.TAB_GROUP_BUY) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            Object obj = this.a.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC1004980c9N.class, this, (LifecycleOwner) obj);
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITabVisibilityChangeService.class, false);
            if (serviceFromMap != null) {
                iTabVisibilityChangeServiceLIZJ = (ITabVisibilityChangeService) serviceFromMap;
            } else {
                iTabVisibilityChangeServiceLIZJ = TabVisibilityChangeServiceImpl.LIZJ();
            }
            iTabVisibilityChangeServiceLIZJ.LIZIZ(NearbyGeneralDotManager.a, tabId());
            return;
        }
        C788130Up6 c788130Up62 = C788130Up6.LIZ;
        Object obj2 = this.a.LIZIZ;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up62.getClass();
        C788130Up6.LIZ(InterfaceC1004550c8g.class, this, (LifecycleOwner) obj2);
        Object obj3 = this.a.LIZIZ;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up62.getClass();
        C788130Up6.LIZ(InterfaceC1004530c8e.class, this, (LifecycleOwner) obj3);
    }

    @Override // X.C1BQV, X.C1BN7
    public void LJIILL(Bundle bundle) {
        int iLJIJ;
        ITopTabAbility topTabAbility;
        View rightIcon;
        dk1(true, null, false, NearbyDotRemoveEvent.UNKNOWN.getValue());
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        if (c2401111IsM.LJJIJIIJIL()) {
            int[] iArr = BaseMainPageExperimentHelper.LIZ;
            if (iArr != null) {
                iLJIJ = iArr.length;
            } else {
                iLJIJ = C1BTA.LIZIZ.LJIJ("homepage_home");
            }
            if ((iLJIJ < 5 || (!c2401111IsM.LJJIL() && LJJLI() != NearbyPageType.TAB_GROUP_BUY)) && !c2401111IsM.LJJIL() && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (rightIcon = topTabAbility.getRightIcon(this.a.LJ)) != null) {
                rightIcon.animate().alpha(1.0f).setDuration(100L).setInterpolator(new C1383480lzr()).start();
            }
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public void LJIJ(Bundle bundle) {
        int iLJIJ;
        ITopTabAbility topTabAbility;
        View rightIcon;
        FragmentActivity fragmentActivity;
        String str;
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(LJJLI());
        if (nearbyOpenSubPageHandlerLJIIJ != null) {
            nearbyOpenSubPageHandlerLJIIJ.LIZ();
            Activity mainActivity = ActivityStack.getMainActivity();
            if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null && (str = nearbyOpenSubPageHandlerLJIIJ.LJFF) != null) {
                ((C998240byV) ViewModelProviders.of(fragmentActivity).get(C998240byV.class)).Zk1(str);
            }
        }
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        c2401111IsM.LLLLLILLIL().LJIIIZ();
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(LJJLI());
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            nearbyHalfScreenFmpManagerLIZ.LJI();
        }
        Log.INSTANCE.d("NearbyPageStateManager", "clearPageState");
        C1000010c1M.LIZ = null;
        if (c2401111IsM.LJJIJIIJIL()) {
            int[] iArr = BaseMainPageExperimentHelper.LIZ;
            if (iArr != null) {
                iLJIJ = iArr.length;
            } else {
                iLJIJ = C1BTA.LIZIZ.LJIJ("homepage_home");
            }
            if ((iLJIJ < 5 || !c2401111IsM.LJJIL()) && !c2401111IsM.LJJIL() && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (rightIcon = topTabAbility.getRightIcon(this.a.LJ)) != null) {
                rightIcon.animate().alpha(0.0f).setDuration(100L).setInterpolator(new C1383480lzr()).start();
            }
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        return NearbyServiceImpl.LIZIZ().LLILLIZIL(LJJLI(), event.toString());
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJI(Bundle bundle, String enterType) {
        ActivityResultCaller activityResultCaller;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            activityResultCaller = (Fragment) weakReference.get();
        } else {
            activityResultCaller = null;
        }
        if (activityResultCaller instanceof InterfaceC994470bsQ) {
            InterfaceC994470bsQ interfaceC994470bsQ = (InterfaceC994470bsQ) activityResultCaller;
            Object obj3 = "";
            if (bundle == null || (obj = bundle.get("enter_from")) == null) {
                obj = "";
            }
            String str = (String) obj;
            if (bundle != null && (obj2 = bundle.get("enter_method")) != null) {
                obj3 = obj2;
            }
            interfaceC994470bsQ.s(str, (String) obj3);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJ(Bundle bundle, String exitType) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C2401111IsM.LIZIZ.LLLLLILLIL().LJIIIZ();
        Log.INSTANCE.d("NearbyPageStateManager", "clearPageState");
        C1000010c1M.LIZ = null;
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(LJJLI());
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            nearbyHalfScreenFmpManagerLIZ.LJI();
        }
    }

    @Override // X.C1FJM
    public final String LJJIJIIJIL(int i, String str) {
        if (i == 2) {
            if (str == null || str.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 26377);
                sb.append(str);
                sb.append("条未读消息");
                return StringBuilderCache.release(sb);
            }
            return null;
        }
        if (i == 1) {
            return "有未读消息";
        }
        return null;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) params);
        eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
        C1003860c7Z c1003860c7ZLLLFF = NearbyServiceImpl.LIZIZ().LLLFF(LJJLI());
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", c1003860c7ZLLLFF.LIZ);
        eventMapBuilderNewBuilder.appendParam("tab_city", c1003860c7ZLLLFF.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("tab_name", c1003860c7ZLLLFF.LIZJ);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("refresh_homepage_fresh", mapBuilder);
    }

    @Override // X.InterfaceC1004550c8g
    public final void EU0(final String str, boolean z) {
        String title;
        KeyEvent.Callback tabContentView;
        final C1004520c8d c1004520c8d = (C1004520c8d) this.e.getValue();
        c1004520c8d.getClass();
        if (StringUtilsKt.isNonNullOrEmpty(str) && C995380btt.LIZ(str)) {
            Intrinsics.checkNotNull(str);
            c1004520c8d.LIZ(str);
            return;
        }
        if (!SimpleLocationHelper.Companion.isLocationEnabled() && !z) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11300c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1004520c8d.LIZ(string);
            return;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        final TextView textView = null;
        if (topTabAbility != null) {
            title = topTabAbility.getTitle(c1004520c8d.LIZ);
        } else {
            title = null;
        }
        if (!TextUtils.isEmpty(title) && TextUtils.equals(str, title)) {
            return;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            tabContentView = topTabAbility2.getTabContentView(c1004520c8d.LIZ);
        } else {
            tabContentView = null;
        }
        if ((tabContentView instanceof TextView) && (textView = (TextView) tabContentView) != null && !TextUtils.isEmpty(str)) {
            if (Intrinsics.areEqual(c1004520c8d.LIZ, "homepage_nearby")) {
                final float alpha = textView.getAlpha();
                textView.animate().alpha(0.1f).setDuration(400L).setInterpolator(new C1383480lzr()).withEndAction(new Runnable() { // from class: X.0c8c
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1004520c8d c1004520c8d2 = c1004520c8d;
                        String str2 = str;
                        Intrinsics.checkNotNull(str2);
                        c1004520c8d2.LIZ(str2);
                        textView.animate().alpha(alpha).setDuration(400L).setInterpolator(new C1383480lzr()).start();
                    }
                }).start();
            } else {
                Intrinsics.checkNotNull(str);
                c1004520c8d.LIZ(str);
            }
        } else {
            String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11300c);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c1004520c8d.LIZ(string2);
            if (textView == null) {
                return;
            }
        }
        textView.setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // X.InterfaceC1004550c8g
    public final void Jm0(String str, boolean z) {
        TextView textView;
        C1004520c8d c1004520c8d = (C1004520c8d) this.e.getValue();
        c1004520c8d.getClass();
        if (C2401111IsM.LIZIZ.LLLLLLLLLL()) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11300c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1004520c8d.LIZ(string);
        } else if (StringUtilsKt.isNonNullOrEmpty(str) && C995380btt.LIZ(str)) {
            Intrinsics.checkNotNull(str);
            c1004520c8d.LIZ(str);
        } else if (!SimpleLocationHelper.Companion.isLocationEnabled() && !z && C1006140cBF.LJIIIZ() == null) {
            String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11300c);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c1004520c8d.LIZ(string2);
        } else if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            c1004520c8d.LIZ(str);
        } else {
            String string3 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11300c);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            c1004520c8d.LIZ(string3);
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        View tabContentView = null;
        if (topTabAbility != null) {
            String str2 = this.a.LJ;
            Intrinsics.checkNotNull(str2);
            tabContentView = topTabAbility.getTabContentView(str2);
        }
        if ((tabContentView instanceof TextView) && (textView = (TextView) tabContentView) != null) {
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        ActivityResultCaller activityResultCaller;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        String str7 = null;
        if (weakReference != null) {
            activityResultCaller = (Fragment) weakReference.get();
        } else {
            activityResultCaller = null;
        }
        if (activityResultCaller instanceof InterfaceC994470bsQ) {
            InterfaceC994470bsQ interfaceC994470bsQ = (InterfaceC994470bsQ) activityResultCaller;
            String str8 = (String) params.get("enter_from");
            String str9 = "";
            if (str8 == null) {
                str8 = "";
            }
            String str10 = (String) params.get("enter_method");
            if (str10 != null) {
                str9 = str10;
            }
            interfaceC994470bsQ.s(str8, str9);
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) params);
        if (Intrinsics.areEqual(enterType, "switch_top_tab")) {
            eventMapBuilderNewBuilder.appendParam("display", C2401111IsM.LIZIZ.LLJILJILJ());
            Keva keva = C1003980c7l.LIZ;
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
            C1003980c7l.LIZ(eventMapBuilderNewBuilder, nearbyPageType);
            if (C989900bl3.LJIILJJIL(LJJLI())) {
                C993790brK c993790brKLJIIL = C989900bl3.LJIIL(LJJLI());
                if (c993790brKLJIIL != null) {
                    str = c993790brKLJIIL.LJJIJIL;
                } else {
                    str = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(str)) {
                    C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(LJJLI());
                    if (c993790brKLJIIL2 != null) {
                        str6 = c993790brKLJIIL2.LJJIJIL;
                    } else {
                        str6 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str6);
                }
                C993790brK c993790brKLJIIL3 = C989900bl3.LJIIL(LJJLI());
                if (c993790brKLJIIL3 != null) {
                    str2 = c993790brKLJIIL3.LJJIJL;
                } else {
                    str2 = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                    C993790brK c993790brKLJIIL4 = C989900bl3.LJIIL(LJJLI());
                    if (c993790brKLJIIL4 != null) {
                        str5 = c993790brKLJIIL4.LJJIJL;
                    } else {
                        str5 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_method", str5);
                }
                C993790brK c993790brKLJIIL5 = C989900bl3.LJIIL(LJJLI());
                if (c993790brKLJIIL5 != null) {
                    str3 = c993790brKLJIIL5.LIZIZ;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("from_group_id", str3);
                C993790brK c993790brKLJIIL6 = C989900bl3.LJIIL(LJJLI());
                if (c993790brKLJIIL6 != null) {
                    str4 = c993790brKLJIIL6.LIZJ;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("from_poi_id", str4);
                C993790brK c993790brKLJIIL7 = C989900bl3.LJIIL(LJJLI());
                if (c993790brKLJIIL7 != null) {
                    str7 = c993790brKLJIIL7.LIZ;
                }
                eventMapBuilderNewBuilder.appendParam("from_poi_backend_type", str7);
            }
            if (LJJLI() == nearbyPageType) {
                C998990bzi.LIZ(eventMapBuilderNewBuilder);
            }
        } else if (Intrinsics.areEqual(enterType, "click_bottom_tab")) {
            eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            int iLLIIIILZ = c2401111IsM.LLIIIILZ();
            if (iLLIIIILZ != 0) {
                eventMapBuilderNewBuilder.appendParam("offline_state", iLLIIIILZ);
                eventMapBuilderNewBuilder.appendParam("offline_state_expiration", c2401111IsM.LLFF());
            }
        }
        C1003860c7Z c1003860c7ZLLLFF = NearbyServiceImpl.LIZIZ().LLLFF(LJJLI());
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", c1003860c7ZLLLFF.LIZ);
        eventMapBuilderNewBuilder.appendParam("tab_city", c1003860c7ZLLLFF.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("tab_name", c1003860c7ZLLLFF.LIZJ);
        eventMapBuilderNewBuilder.appendParam("nearby_city_code", C1006140cBF.LJII(LJJLI()));
        eventMapBuilderNewBuilder.appendParam("tab_city_code_L2", C1006140cBF.LJII(LJJLI()));
        eventMapBuilderNewBuilder.appendParam("tab_city_code_L3", C1006140cBF.LJIILL(LJJLI()));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("enter_homepage_fresh", mapBuilder);
    }

    @Override // X.InterfaceC1004980c9N
    public final void WB0(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, boolean z, int i) {
        dk1(false, nearbyGeneralBubbleStruct, z, i);
    }

    @Override // X.InterfaceC1004980c9N
    public final Object x11(NearbyTabDotInfo nearbyTabDotInfo, AbstractC1004940c9J abstractC1004940c9J, Continuation<? super Integer> continuation) {
        return lP(nearbyTabDotInfo, abstractC1004940c9J, continuation);
    }

    @Override // X.InterfaceC1004530c8e
    public final Object lP(NearbyTabDotInfo nearbyTabDotInfo, AbstractC1004940c9J abstractC1004940c9J, Continuation<? super Integer> continuation) {
        if (!LJJJJI()) {
            CrashlyticsWrapper.log(5, "MainTabStrip", "setNearbyTabDot called when nearby not visible");
            return Boxing.boxInt(2);
        }
        return ((NearbyDotManager) this.d.getValue()).LJ(nearbyTabDotInfo, abstractC1004940c9J, continuation);
    }

    @Override // X.InterfaceC1004530c8e
    public final void dk1(boolean z, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, boolean z2, int i) {
        NearbyDotManager nearbyDotManager = (NearbyDotManager) this.d.getValue();
        if (nearbyDotManager != null) {
            nearbyDotManager.LIZJ(z, nearbyGeneralBubbleStruct, z2, i);
        }
    }
}

package com.ss.android.ugc.aweme.helper;

import X.AbstractC1176880gcd;
import X.AbstractC1177540gdh;
import X.C0Z8X;
import X.C0ZDS;
import X.C0ZIQ;
import X.C0ZIX;
import X.C1175330ga8;
import X.C1177420gdV;
import X.C1177440gdX;
import X.C1177450gdY;
import X.C1177500gdd;
import X.C1177600gdn;
import X.C1177790ge6;
import X.C1177870geE;
import X.C619920ODb;
import X.C619940ODd;
import X.C860140Xhx;
import X.C888870YnC;
import X.C899030Z8o;
import X.C938603ev;
import X.InterfaceC1177480gdb;
import X.InterfaceC1177720gdz;
import X.InterfaceC1177890geG;
import X.InterfaceC901590ZIk;
import X.ViewOnLayoutChangeListenerC1176540gc5;
import X.ViewTreeObserverOnScrollChangedListenerC1177830geA;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.absettings.AmbientFirstLaunchFixSettings;
import com.ss.android.ugc.aweme.discover.absettings.AmbientResultBackgroundImageScale;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettingsModal;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundGradientConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImageConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultAnimationBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.AmbientBackgroundLayer;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.SearchAmbientController;
import com.ss.android.ugc.aweme.helper.ambient.SearchBackgroundScrollViewModel;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientBindParams;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientClientConfig;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientInitConfig;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientLifeCycleParams;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.search.widget.SearchLinearGradientView;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS40S0001000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class AmbientBackgroundHelper extends AbstractC1177540gdh<C1177500gdd> {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f10347J = 0;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public int H;
    public int I;
    public SearchBackgroundConfig j;
    public InterfaceC1177480gdb k;
    public String l;
    public AmbientBackgroundLayer n;
    public AmbientBackgroundLayer o;
    public AmbientBackgroundLayer p;
    public AmbientBackgroundLayer q;
    public C1177600gdn u;
    public C1177790ge6 v;
    public int w;
    public boolean x;
    public C1177420gdV y;
    public int z;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10348m = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(374));
    public final AmbientBackgroundHelper$appBarLayoutOffsetListener$1 r = new AppBarLayout.OnOffsetChangedListener() { // from class: com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper$appBarLayoutOffsetListener$1
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            AmbientBackgroundLayer ambientBackgroundLayer = this.a.o;
            if (ambientBackgroundLayer != null) {
                ambientBackgroundLayer.LJIIJJI(new ALambdaS40S0001000_26(i, 0), false);
            }
        }
    };
    public final AmbientBackgroundHelper$appBarLayoutChangeListener$1 s = new View.OnLayoutChangeListener() { // from class: com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper$appBarLayoutChangeListener$1
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View appBarLayout, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Object tag;
            AppBarLayout appBarLayoutPa;
            Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
            if (i4 >= i2) {
                this.a.z = appBarLayout.getHeight();
                InterfaceC1177480gdb interfaceC1177480gdbZk1 = this.a.Zk1();
                if (interfaceC1177480gdbZk1 != null && (appBarLayoutPa = interfaceC1177480gdbZk1.Pa()) != null) {
                    tag = appBarLayoutPa.getTag();
                } else {
                    tag = null;
                }
                if (Intrinsics.areEqual(tag, "new_srp_arch")) {
                    this.a.z = 0;
                }
                AmbientBackgroundHelper ambientBackgroundHelper = this.a;
                AmbientBackgroundLayer ambientBackgroundLayer = ambientBackgroundHelper.o;
                if (ambientBackgroundLayer != null) {
                    ambientBackgroundLayer.LJIIJJI(new ALambdaS910S0100000_26(ambientBackgroundHelper, 207), true);
                }
                C1177790ge6 c1177790ge6 = this.a.v;
                if (c1177790ge6 != null) {
                    c1177790ge6.LJII = r0.z;
                    c1177790ge6.LIZ(c1177790ge6.LJIIIIZZ);
                }
            }
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final ViewTreeObserverOnScrollChangedListenerC1177830geA f10349t = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0geA
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            this.a.Al1(true);
            this.a.xl1(null);
        }
    };
    public int A = -1;
    public final C1177440gdX F = new InterfaceC1177890geG() { // from class: X.0gdX
        @Override // X.InterfaceC1177890geG
        public final C1177870geE LIZ(float f) {
            int iMQ0;
            boolean zIsAlwaysShowWhenScroll;
            boolean zIsShowOnTopWhenNoItem;
            boolean z;
            Boolean bool;
            AmbientBindParams ambientBindParams;
            TabInfo tabInfo;
            this.LIZ.Al1(true);
            this.LIZ.xl1(Integer.valueOf((int) f));
            AmbientBackgroundHelper ambientBackgroundHelper = this.LIZ;
            int i = ambientBackgroundHelper.C;
            int i2 = ambientBackgroundHelper.D;
            InterfaceC1177480gdb interfaceC1177480gdbZk1 = ambientBackgroundHelper.Zk1();
            if (interfaceC1177480gdbZk1 != null) {
                iMQ0 = interfaceC1177480gdbZk1.mQ0();
            } else {
                iMQ0 = 0;
            }
            AmbientClientConfig ambientClientConfigRl1 = this.LIZ.rl1();
            if (ambientClientConfigRl1 != null) {
                zIsAlwaysShowWhenScroll = ambientClientConfigRl1.isAlwaysShowWhenScroll();
            } else {
                zIsAlwaysShowWhenScroll = false;
            }
            SearchAmbientController searchAmbientControllerSl1 = this.LIZ.sl1();
            if (searchAmbientControllerSl1 != null && (ambientBindParams = searchAmbientControllerSl1.d) != null && (tabInfo = ambientBindParams.getTabInfo()) != null) {
                zIsShowOnTopWhenNoItem = tabInfo.isShowOnTopWhenNoItem();
            } else {
                zIsShowOnTopWhenNoItem = false;
            }
            Boolean bool2 = null;
            if (!zIsAlwaysShowWhenScroll) {
                if (i2 == 0 && !zIsShowOnTopWhenNoItem) {
                    if (AmbientFirstLaunchFixSettings.LIZ()) {
                        return null;
                    }
                } else {
                    if (!zIsShowOnTopWhenNoItem || f != 0.0f) {
                        AmbientBackgroundHelper ambientBackgroundHelper2 = this.LIZ;
                        if (((((i + ambientBackgroundHelper2.z) + iMQ0) - ambientBackgroundHelper2.vl1()) - ((int) InterfaceC885870YiM.LIZ)) - f >= 0.0f) {
                        }
                    }
                    z = true;
                }
                z = false;
            } else {
                z = true;
            }
            SearchAmbientController searchAmbientControllerSl12 = this.LIZ.sl1();
            if (searchAmbientControllerSl12 != null) {
                bool = searchAmbientControllerSl12.g;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.valueOf(z))) {
                AmbientBackgroundHelper ambientBackgroundHelper3 = this.LIZ;
                Boolean boolValueOf = Boolean.valueOf(z);
                SearchAmbientController searchAmbientControllerSl13 = ambientBackgroundHelper3.sl1();
                if (searchAmbientControllerSl13 != null) {
                    searchAmbientControllerSl13.g = boolValueOf;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("currentAmbientStatus : ");
                SearchAmbientController searchAmbientControllerSl14 = this.LIZ.sl1();
                if (searchAmbientControllerSl14 != null) {
                    bool2 = searchAmbientControllerSl14.g;
                }
                sb.append(bool2);
                C1177920geJ.LIZ(StringBuilderCache.release(sb));
            }
            if (z) {
                return new C1177870geE(true, 1.0f, 4);
            }
            return new C1177870geE(false, 0.0f, 6);
        }
    };
    public final ViewOnLayoutChangeListenerC1176540gc5 G = new View.OnLayoutChangeListener() { // from class: X.0gc5
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (i4 - i2 > 0) {
                View view2 = this.a.ul1().LJJIFFI;
                if (view2 != null && view2.getHeight() == 0) {
                    return;
                }
                this.a.jl1();
                DmtTabLayout dmtTabLayout = this.a.ul1().LJIIZILJ;
                if (dmtTabLayout == null) {
                    return;
                }
                dmtTabLayout.removeOnLayoutChangeListener(this);
            }
        }
    };

    @Override // X.C0ZDP
    public final boolean Gt() {
        return false;
    }

    @Override // X.C0ZDP
    public final boolean JR(C0ZDS c0zds) {
        return false;
    }

    @Override // X.C0ZDP
    public final C0ZDS o01(BackgroundInfo backgroundInfo, View... components) {
        Intrinsics.checkNotNullParameter(components, "components");
        return null;
    }

    @Override // X.AbstractC1177540gdh
    public final InterfaceC1177890geG Yk1() {
        return this.F;
    }

    @Override // X.AbstractC1177540gdh
    public final void il1() {
        Al1(true);
    }

    public final FragmentActivity ml1() {
        WeakReference<FragmentActivity> weakReference = this.g;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final AmbientClientConfig rl1() {
        SearchAmbientController searchAmbientControllerSl1 = sl1();
        if (searchAmbientControllerSl1 != null) {
            return searchAmbientControllerSl1.c;
        }
        return null;
    }

    public final SearchBoxHeaderAmbientHelper ul1() {
        return (SearchBoxHeaderAmbientHelper) this.f10348m.getValue();
    }

    @Override // X.AbstractC1177540gdh
    public final InterfaceC1177480gdb Zk1() {
        AmbientInitConfig ambientInitConfig;
        SearchAmbientController searchAmbientControllerSl1 = sl1();
        if (searchAmbientControllerSl1 != null && (ambientInitConfig = searchAmbientControllerSl1.e) != null) {
            return ambientInitConfig.getScrollViewController();
        }
        return null;
    }

    @Override // X.C0ZDP
    public final boolean G10() {
        Integer numValueOf;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig;
        SearchBackgroundConfig searchBackgroundConfig = this.j;
        if (searchBackgroundConfig != null && (searchHeaderBackgroundConfig = searchBackgroundConfig.getSearchHeaderBackgroundConfig()) != null) {
            numValueOf = Integer.valueOf(searchHeaderBackgroundConfig.getHeaderContentType());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return false;
        }
        if (numValueOf.intValue() == 1) {
            if (C0Z8X.LIZ(ml1())) {
                return false;
            }
            return true;
        }
        if (numValueOf.intValue() != 2) {
            return false;
        }
        return C0Z8X.LIZ(ml1());
    }

    @Override // X.AbstractC1177540gdh
    public final void dl1() {
        DmtTabLayout dmtTabLayout;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayoutRefreshLayout;
        ViewTreeObserver viewTreeObserver;
        super.dl1();
        this.H = 0;
        InterfaceC1177480gdb interfaceC1177480gdbZk1 = Zk1();
        if (interfaceC1177480gdbZk1 != null && (doubleBallSwipeRefreshLayoutRefreshLayout = interfaceC1177480gdbZk1.refreshLayout()) != null && (viewTreeObserver = doubleBallSwipeRefreshLayoutRefreshLayout.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, this.f10349t);
        }
        if (SearchAmbientOptimizeSettings.LJIIJ && (dmtTabLayout = ul1().LJIIZILJ) != null) {
            dmtTabLayout.removeOnLayoutChangeListener(this.G);
        }
    }

    public final SearchAmbientController sl1() {
        Context context;
        FragmentActivity fragmentActivity;
        String str;
        FrameLayout frameLayout = ul1().LIZ;
        if (frameLayout != null) {
            context = frameLayout.getContext();
        } else {
            context = null;
        }
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (str = this.l) == null) {
            return null;
        }
        InterfaceC901590ZIk interfaceC901590ZIkLIZ = C0ZIQ.LIZ(fragmentActivity, str);
        if (!(interfaceC901590ZIkLIZ instanceof SearchAmbientController)) {
            return null;
        }
        return (SearchAmbientController) interfaceC901590ZIkLIZ;
    }

    public final int tl1() {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayoutRefreshLayout;
        InterfaceC1177480gdb interfaceC1177480gdbZk1 = Zk1();
        int iLIZ = 0;
        if (interfaceC1177480gdbZk1 != null && (doubleBallSwipeRefreshLayoutRefreshLayout = interfaceC1177480gdbZk1.refreshLayout()) != null) {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(doubleBallSwipeRefreshLayoutRefreshLayout);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
        }
        int i = -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        int i2 = this.I;
        if (i2 != 0) {
            iLIZ = ((int) C938603ev.LIZ(18)) + i2 + ((int) C938603ev.LIZ(12));
        }
        return i + iLIZ;
    }

    public final int vl1() {
        Object tag;
        AmbientClientConfig ambientClientConfigRl1;
        Integer num;
        AppBarLayout appBarLayoutPa;
        InterfaceC1177480gdb interfaceC1177480gdbZk1 = Zk1();
        if (interfaceC1177480gdbZk1 != null && (appBarLayoutPa = interfaceC1177480gdbZk1.Pa()) != null) {
            tag = appBarLayoutPa.getTag();
        } else {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, "new_srp_arch") || (ambientClientConfigRl1 = rl1()) == null || (num = ambientClientConfigRl1.LIZ) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final void wl1() {
        ViewGroup viewGroup;
        if (!this.x && (viewGroup = ul1().LJJIIZ) != null && viewGroup.getVisibility() == 0) {
            this.w += DuxUnitExtensionKt.dp2px(31);
            this.x = true;
        }
    }

    public final void ol1() {
        FrameLayout frameLayout = ul1().LIZ;
        if (frameLayout != null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AmbientBackgroundLayer ambientBackgroundLayer = new AmbientBackgroundLayer(context, frameLayout);
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ambientBackgroundLayer.LIZJ = nl1(this, context2, 1, 2);
            Context context3 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ambientBackgroundLayer.LIZLLL = nl1(this, context3, 1, 2);
            Context context4 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            ambientBackgroundLayer.LJ = nl1(this, context4, 1, 2);
            this.n = ambientBackgroundLayer;
            ambientBackgroundLayer.LIZ();
        }
    }

    public final void ql1() {
        AmbientInitConfig ambientInitConfig;
        Function0<FrameLayout> expandAreaContainerProvider;
        FrameLayout frameLayoutInvoke;
        SearchAmbientController searchAmbientControllerSl1 = sl1();
        if (searchAmbientControllerSl1 != null && (ambientInitConfig = searchAmbientControllerSl1.e) != null && (expandAreaContainerProvider = ambientInitConfig.getExpandAreaContainerProvider()) != null && (frameLayoutInvoke = expandAreaContainerProvider.invoke()) != null) {
            Context context = frameLayoutInvoke.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AmbientBackgroundLayer ambientBackgroundLayer = new AmbientBackgroundLayer(context, frameLayoutInvoke);
            Context context2 = frameLayoutInvoke.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ambientBackgroundLayer.LIZJ = nl1(this, context2, 0, 6);
            Context context3 = frameLayoutInvoke.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ambientBackgroundLayer.LIZLLL = nl1(this, context3, 0, 6);
            Context context4 = frameLayoutInvoke.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            ambientBackgroundLayer.LJ = nl1(this, context4, 0, 6);
            this.o = ambientBackgroundLayer;
            ambientBackgroundLayer.LIZ();
        }
    }

    public final void zl1() {
        AmbientBackgroundLayer ambientBackgroundLayer = this.n;
        if (ambientBackgroundLayer != null) {
            this.w = ul1().LIZLLL();
            wl1();
            AmbientBackgroundLayer ambientBackgroundLayer2 = this.n;
            if (ambientBackgroundLayer2 != null) {
                ambientBackgroundLayer2.LJIIJJI(new ALambdaS905S0100000_21(this, 128), true);
                return;
            }
            C1177600gdn c1177600gdn = ambientBackgroundLayer.LIZJ;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.w);
            View viewLJIIJ = AmbientBackgroundLayer.LJIIJ(c1177600gdn);
            if (viewLJIIJ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIJ, layoutParams);
            }
            C1177600gdn c1177600gdn2 = ambientBackgroundLayer.LIZLLL;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, this.w);
            View viewLJIIJ2 = AmbientBackgroundLayer.LJIIJ(c1177600gdn2);
            if (viewLJIIJ2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIJ2, layoutParams2);
            }
            C1177600gdn c1177600gdn3 = ambientBackgroundLayer.LJ;
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, this.w);
            View viewLJIIJ3 = AmbientBackgroundLayer.LJIIJ(c1177600gdn3);
            if (viewLJIIJ3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIJ3, layoutParams3);
            }
        }
    }

    @Override // X.AbstractC1177540gdh
    public final void el1() {
        DmtTabLayout dmtTabLayout;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayoutRefreshLayout;
        ViewTreeObserver viewTreeObserver;
        AppBarLayout appBarLayoutPa;
        AppBarLayout appBarLayoutPa2;
        super.el1();
        this.f = true;
        Dl1(this.j, 0);
        this.A = 0;
        this.H = 0;
        Cl1(this.j, 0);
        this.B = 0;
        this.w = 0;
        this.x = false;
        this.z = 0;
        PropertyManager propertyManager = this.h;
        if (propertyManager != null) {
            propertyManager.fl1(this.y);
        }
        if (!C899030Z8o.LIZ()) {
            FrameLayout frameLayout = ul1().LIZIZ;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            FrameLayout frameLayout2 = ul1().LIZJ;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
            }
        }
        Boolean bool = Boolean.FALSE;
        SearchAmbientController searchAmbientControllerSl1 = sl1();
        if (searchAmbientControllerSl1 != null) {
            searchAmbientControllerSl1.g = bool;
        }
        SearchBackgroundScrollViewModel searchBackgroundScrollViewModel = this.d;
        if (searchBackgroundScrollViewModel != null) {
            C1177870geE c1177870geE = new C1177870geE(false, 0.0f, 6);
            if (!Intrinsics.areEqual(((LiveData) searchBackgroundScrollViewModel.a.getValue()).getValue(), c1177870geE)) {
                ((LiveData) searchBackgroundScrollViewModel.a.getValue()).setValue(c1177870geE);
            }
        }
        FrameLayout frameLayout3 = ul1().LJI;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
        }
        InterfaceC1177480gdb interfaceC1177480gdbZk1 = Zk1();
        if (interfaceC1177480gdbZk1 != null && (appBarLayoutPa2 = interfaceC1177480gdbZk1.Pa()) != null) {
            appBarLayoutPa2.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.r);
        }
        InterfaceC1177480gdb interfaceC1177480gdbZk12 = Zk1();
        if (interfaceC1177480gdbZk12 != null && (appBarLayoutPa = interfaceC1177480gdbZk12.Pa()) != null) {
            appBarLayoutPa.removeOnLayoutChangeListener(this.s);
        }
        InterfaceC1177480gdb interfaceC1177480gdbZk13 = Zk1();
        if (interfaceC1177480gdbZk13 != null && (doubleBallSwipeRefreshLayoutRefreshLayout = interfaceC1177480gdbZk13.refreshLayout()) != null && (viewTreeObserver = doubleBallSwipeRefreshLayoutRefreshLayout.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, this.f10349t);
        }
        if (SearchAmbientOptimizeSettings.LJIIJ && (dmtTabLayout = ul1().LJIIZILJ) != null) {
            dmtTabLayout.removeOnLayoutChangeListener(this.G);
        }
        SearchAmbientController searchAmbientControllerSl12 = sl1();
        if (searchAmbientControllerSl12 != null) {
            searchAmbientControllerSl12.sS0(new AmbientLifeCycleParams(ml1(), this.j));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void jl1() {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper.jl1():void");
    }

    @Override // X.AbstractC1177540gdh
    public final void hl1(InterfaceC1177480gdb interfaceC1177480gdb) {
        this.k = interfaceC1177480gdb;
    }

    public static void ll1(SearchLinearGradientView searchLinearGradientView) {
        ((ArrayList) searchLinearGradientView.d).clear();
        searchLinearGradientView.b = null;
        searchLinearGradientView.invalidate();
        searchLinearGradientView.setVisibility(4);
    }

    @Override // X.AbstractC1177540gdh
    public final void bl1(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.bl1(context);
        ((SearchTabStatusViewModel) ViewModelProviders.of(context).get(SearchTabStatusViewModel.class)).Zk1().observe(context, new AObjectS164S0100000_26(this, 81));
    }

    public final void xl1(Integer num) {
        int iZf;
        int iIntValue;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout;
        SearchBackgroundConfig searchBackgroundConfig = this.j;
        if (searchBackgroundConfig != null && searchBackgroundConfig.getSearchResultAnimationBackgroundConfig() != null) {
            InterfaceC1177480gdb interfaceC1177480gdbZk1 = Zk1();
            if (interfaceC1177480gdbZk1 != null) {
                iZf = interfaceC1177480gdbZk1.Zf();
            } else {
                iZf = 0;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = this.H;
            }
            LinearLayout linearLayout2 = ul1().LJFF;
            if (linearLayout2 != null && (layoutParams = linearLayout2.getLayoutParams()) != null && (linearLayout = ul1().LJFF) != null) {
                this.H = iIntValue;
                layoutParams.height = ((this.w + iZf) + this.B) - iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
            }
        }
    }

    public final void pl1(boolean z) {
        AmbientInitConfig ambientInitConfig;
        Function0<FrameLayout> contentAreaContainerProvider;
        FrameLayout frameLayoutInvoke;
        View searchLinearGradientView;
        SearchAmbientController searchAmbientControllerSl1 = sl1();
        C1177600gdn c1177600gdn = null;
        if (searchAmbientControllerSl1 != null && (ambientInitConfig = searchAmbientControllerSl1.e) != null && (contentAreaContainerProvider = ambientInitConfig.getContentAreaContainerProvider()) != null && (frameLayoutInvoke = contentAreaContainerProvider.invoke()) != null) {
            Context context = frameLayoutInvoke.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AmbientBackgroundLayer ambientBackgroundLayer = new AmbientBackgroundLayer(context, frameLayoutInvoke);
            ambientBackgroundLayer.LIZJ = new C1177600gdn(new SmartImageView(frameLayoutInvoke.getContext()));
            if (SearchAmbientOptimizeSettings.LJIIIZ) {
                Context context2 = frameLayoutInvoke.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                searchLinearGradientView = new SearchLinearGradientView(context2);
            } else {
                LinearLayout linearLayout = new LinearLayout(frameLayoutInvoke.getContext());
                linearLayout.setOrientation(1);
                searchLinearGradientView = linearLayout;
            }
            ambientBackgroundLayer.LIZLLL = new C1177600gdn(searchLinearGradientView);
            SmartImageView smartImageView = new SmartImageView(frameLayoutInvoke.getContext());
            if (AmbientResultBackgroundImageScale.LIZ()) {
                smartImageView.setId(R.id.xff);
                SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper.createResultBgImageViews()");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(-1, -2));
            }
            ambientBackgroundLayer.LJ = new C1177600gdn(smartImageView);
            if (z) {
                FrameLayout frameLayout = new FrameLayout(frameLayoutInvoke.getContext());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UnitUtils.dp2px(400.0d));
                layoutParams.gravity = 80;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                c1177600gdn = new C1177600gdn(frameLayout);
            }
            ambientBackgroundLayer.LJI = c1177600gdn;
            this.p = ambientBackgroundLayer;
            ambientBackgroundLayer.LIZ();
        }
    }

    public final void Al1(boolean z) {
        int iZf;
        int iRa;
        int iOh;
        int iCP;
        int iOh2;
        int paddingTop;
        Object tag;
        FrameLayout frameLayout;
        int iDp2px;
        SearchResultAnimationBackgroundConfig searchResultAnimationBackgroundConfig;
        SearchResultAnimationBackgroundConfig searchResultAnimationBackgroundConfig2;
        Integer imageHeight;
        AppBarLayout appBarLayoutPa;
        InterfaceC1177480gdb interfaceC1177480gdbZk1;
        View viewZW;
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        int iIntValue;
        SearchResultBackgroundConfig searchResultBackgroundConfig2;
        Integer displayHeight;
        Ref.IntRef intRef = new Ref.IntRef();
        InterfaceC1177480gdb interfaceC1177480gdbZk12 = Zk1();
        int iIntValue2 = 0;
        if (interfaceC1177480gdbZk12 != null) {
            iZf = interfaceC1177480gdbZk12.Zf();
        } else {
            iZf = 0;
        }
        intRef.element = iZf;
        InterfaceC1177480gdb interfaceC1177480gdbZk13 = Zk1();
        if (interfaceC1177480gdbZk13 != null) {
            iRa = interfaceC1177480gdbZk13.ra();
        } else {
            iRa = 0;
        }
        SearchBackgroundConfig searchBackgroundConfig = this.j;
        String name = null;
        if (searchBackgroundConfig != null && (searchResultBackgroundConfig = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null && searchResultBackgroundConfig.getDisplayHeight() != null) {
            SearchBackgroundConfig searchBackgroundConfig2 = this.j;
            if (searchBackgroundConfig2 != null && (searchResultBackgroundConfig2 = searchBackgroundConfig2.getSearchResultBackgroundConfig()) != null && (displayHeight = searchResultBackgroundConfig2.getDisplayHeight()) != null) {
                iIntValue = displayHeight.intValue();
            } else {
                iIntValue = 0;
            }
            iOh = DuxUnitExtensionKt.dp2px(iIntValue);
        } else if (SearchAmbientOptimizeSettings.LIZLLL) {
            InterfaceC1177480gdb interfaceC1177480gdbZk14 = Zk1();
            if (interfaceC1177480gdbZk14 != null) {
                iCP = interfaceC1177480gdbZk14.CP(iRa - 1);
            } else {
                iCP = 0;
            }
            InterfaceC1177480gdb interfaceC1177480gdbZk15 = Zk1();
            if (interfaceC1177480gdbZk15 != null) {
                iOh2 = interfaceC1177480gdbZk15.oh(0, iRa);
            } else {
                iOh2 = 0;
            }
            iOh = iOh2 - iCP;
        } else {
            InterfaceC1177480gdb interfaceC1177480gdbZk16 = Zk1();
            if (interfaceC1177480gdbZk16 != null) {
                iOh = interfaceC1177480gdbZk16.oh(0, iRa);
            } else {
                iOh = 0;
            }
        }
        Dl1(this.j, iOh);
        this.A = iOh;
        if (C860140Xhx.LIZ() && (interfaceC1177480gdbZk1 = Zk1()) != null && (viewZW = interfaceC1177480gdbZk1.zW()) != null) {
            paddingTop = viewZW.getPaddingTop();
        } else {
            paddingTop = 0;
        }
        int iVl1 = vl1() + iOh + paddingTop;
        if (z) {
            iVl1 += tl1();
        }
        InterfaceC1177480gdb interfaceC1177480gdbZk17 = Zk1();
        if (interfaceC1177480gdbZk17 != null && (appBarLayoutPa = interfaceC1177480gdbZk17.Pa()) != null) {
            tag = appBarLayoutPa.getTag();
        } else {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, "new_srp_arch")) {
            iVl1 = intRef.element;
            intRef.element = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollController : ");
        InterfaceC1177480gdb interfaceC1177480gdbZk18 = Zk1();
        if (interfaceC1177480gdbZk18 != null) {
            name = interfaceC1177480gdbZk18.getClass().getName();
        }
        sb.append(name);
        sb.append(" , cardHeight : ");
        sb.append(iOh);
        sb.append(" offsetDis:");
        sb.append(vl1());
        sb.append(" downrefershdis:");
        sb.append(tl1());
        sb.append("resultHeight:");
        sb.append(iVl1);
        sb.append("ambientHeight:");
        sb.append(this.B);
        StringBuilderCache.release(sb);
        if (this.B == iVl1) {
            return;
        }
        Cl1(this.j, iVl1);
        this.B = iVl1;
        AmbientBackgroundLayer ambientBackgroundLayer = this.o;
        if (ambientBackgroundLayer != null) {
            ambientBackgroundLayer.LJIIJJI(new ALambdaS885S0100000_1(intRef, 180), true);
        }
        AmbientBackgroundLayer ambientBackgroundLayer2 = this.p;
        if (ambientBackgroundLayer2 != null) {
            ambientBackgroundLayer2.LJIIJJI(new ALambdaS910S0100000_26(this, 209), true);
        }
        SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
        SearchAmbientOptimizeSettings.LIZIZ(new ALambdaS857S0100000_26(this, 301));
        SearchBackgroundConfig searchBackgroundConfig3 = this.j;
        if (searchBackgroundConfig3 != null && searchBackgroundConfig3.getSearchResultAnimationBackgroundConfig() != null && (frameLayout = ul1().LJI) != null && frameLayout.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            SearchBackgroundConfig searchBackgroundConfig4 = this.j;
            if (searchBackgroundConfig4 != null && (searchResultAnimationBackgroundConfig = searchBackgroundConfig4.getSearchResultAnimationBackgroundConfig()) != null && searchResultAnimationBackgroundConfig.getImageHeight() != null) {
                int i = this.w + intRef.element;
                SearchBackgroundConfig searchBackgroundConfig5 = this.j;
                if (searchBackgroundConfig5 != null && (searchResultAnimationBackgroundConfig2 = searchBackgroundConfig5.getSearchResultAnimationBackgroundConfig()) != null && (imageHeight = searchResultAnimationBackgroundConfig2.getImageHeight()) != null) {
                    iIntValue2 = imageHeight.intValue();
                }
                iDp2px = i + DuxUnitExtensionKt.dp2px(iIntValue2);
            } else {
                iDp2px = this.w + intRef.element + this.B;
            }
            layoutParams.height = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        }
    }

    public final void Bl1(SearchLinearGradientView searchLinearGradientView) {
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        BackgroundGradientConfig backgroundGradientConfigLJ;
        boolean z;
        boolean z2;
        SearchBackgroundConfig searchBackgroundConfig = this.j;
        if (searchBackgroundConfig != null && (searchResultBackgroundConfig = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null && (backgroundGradientConfigLJ = C1177450gdY.LJ(searchResultBackgroundConfig, searchLinearGradientView.getContext())) != null) {
            if (C1177450gdY.LJIIJJI(backgroundGradientConfigLJ)) {
                ArrayList arrayList = new ArrayList();
                String str = "#00000000";
                if (backgroundGradientConfigLJ.getCenterColorPxPosition() > 0) {
                    String startColor = backgroundGradientConfigLJ.getStartColor();
                    if (startColor == null) {
                        startColor = "#00000000";
                    }
                    arrayList.add(new C619920ODb(C888870YnC.LIZJ(startColor), false, 0.0f, 12));
                    String centerColor = backgroundGradientConfigLJ.getCenterColor();
                    if (centerColor == null) {
                        centerColor = "#00000000";
                    }
                    int iLIZJ = C888870YnC.LIZJ(centerColor);
                    float dp = ECDensityUtil.INSTANCE.getDp(Integer.valueOf(backgroundGradientConfigLJ.getCenterColorPxPosition()));
                    if (backgroundGradientConfigLJ.getGradientLayoutType() != SearchLinearGradientView.GradientDirection.BOTTOM_TO_TOP.ordinal()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new C619920ODb(dp, false, iLIZJ, z2));
                    String endColor = backgroundGradientConfigLJ.getEndColor();
                    if (endColor != null) {
                        str = endColor;
                    }
                    arrayList.add(new C619920ODb(C888870YnC.LIZJ(str), false, 1.0f, 12));
                } else {
                    String startColor2 = backgroundGradientConfigLJ.getStartColor();
                    if (startColor2 == null) {
                        startColor2 = "#00000000";
                    }
                    arrayList.add(new C619920ODb(C888870YnC.LIZJ(startColor2), false, 0.0f, 12));
                    String centerColor2 = backgroundGradientConfigLJ.getCenterColor();
                    if (centerColor2 == null) {
                        centerColor2 = "#00000000";
                    }
                    int iLIZJ2 = C888870YnC.LIZJ(centerColor2);
                    float centerColorPosition = (float) backgroundGradientConfigLJ.getCenterColorPosition();
                    if (backgroundGradientConfigLJ.getGradientLayoutType() != SearchLinearGradientView.GradientDirection.BOTTOM_TO_TOP.ordinal()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new C619920ODb(iLIZJ2, z, centerColorPosition, 4));
                    String endColor2 = backgroundGradientConfigLJ.getEndColor();
                    if (endColor2 != null) {
                        str = endColor2;
                    }
                    arrayList.add(new C619920ODb(C888870YnC.LIZJ(str), false, 1.0f, 12));
                }
                searchLinearGradientView.setGradientStops(arrayList);
                C619940ODd c619940ODd = SearchLinearGradientView.GradientDirection.Companion;
                int gradientLayoutType = backgroundGradientConfigLJ.getGradientLayoutType();
                c619940ODd.getClass();
                SearchLinearGradientView.GradientDirection[] gradientDirectionArrValues = SearchLinearGradientView.GradientDirection.values();
                int length = gradientDirectionArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    SearchLinearGradientView.GradientDirection gradientDirection = gradientDirectionArrValues[i];
                    if (gradientDirection.ordinal() == gradientLayoutType) {
                        searchLinearGradientView.setDirection(gradientDirection);
                        break;
                    }
                    i++;
                }
                searchLinearGradientView.setVisibility(0);
                return;
            }
            ll1(searchLinearGradientView);
            return;
        }
        ll1(searchLinearGradientView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void yl1(SearchBackgroundConfig config) {
        View targetView;
        LinearLayout linearLayout;
        BackgroundGradientConfig backgroundGradientConfigLJ;
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        C1177600gdn c1177600gdn;
        float f;
        SearchResultBackgroundConfig searchResultBackgroundConfig2;
        View targetView2;
        C1177600gdn c1177600gdn2;
        BackgroundColorConfig backgroundColorConfigLIZIZ;
        SearchResultBackgroundConfig searchResultBackgroundConfig3;
        BackgroundImageConfig backgroundImageConfigLJIIIIZZ;
        SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig;
        BackgroundGradientConfig backgroundGradientConfigLJFF;
        SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig2;
        BackgroundColorConfig backgroundColorConfigLIZJ;
        SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig3;
        BackgroundImageConfig backgroundImageConfigLJI;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig;
        BackgroundGradientConfig backgroundGradientConfigLIZLLL;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig2;
        BackgroundColorConfig backgroundColorConfigLIZ;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig3;
        Intrinsics.checkNotNullParameter(config, "config");
        SearchAmbientController searchAmbientControllerSl1 = sl1();
        if (searchAmbientControllerSl1 != null) {
            searchAmbientControllerSl1.b = config;
        }
        Dl1(config, this.A);
        Cl1(config, this.B);
        this.j = config;
        FragmentActivity fragmentActivityMl1 = ml1();
        if (fragmentActivityMl1 != null) {
            AmbientBackgroundLayer ambientBackgroundLayer = this.n;
            BackgroundImageConfig backgroundImageConfigLJII = null;
            if (ambientBackgroundLayer != null) {
                SearchBackgroundConfig searchBackgroundConfig = this.j;
                if (searchBackgroundConfig != null && (searchHeaderBackgroundConfig3 = searchBackgroundConfig.getSearchHeaderBackgroundConfig()) != null) {
                    backgroundColorConfigLIZ = C1177450gdY.LIZ(searchHeaderBackgroundConfig3, fragmentActivityMl1);
                } else {
                    backgroundColorConfigLIZ = null;
                }
                ambientBackgroundLayer.LIZLLL(backgroundColorConfigLIZ);
            }
            AmbientBackgroundLayer ambientBackgroundLayer2 = this.n;
            if (ambientBackgroundLayer2 != null) {
                SearchBackgroundConfig searchBackgroundConfig2 = this.j;
                if (searchBackgroundConfig2 != null && (searchHeaderBackgroundConfig2 = searchBackgroundConfig2.getSearchHeaderBackgroundConfig()) != null) {
                    backgroundGradientConfigLIZLLL = C1177450gdY.LIZLLL(searchHeaderBackgroundConfig2, fragmentActivityMl1);
                } else {
                    backgroundGradientConfigLIZLLL = null;
                }
                ambientBackgroundLayer2.LJFF(backgroundGradientConfigLIZLLL);
            }
            AmbientBackgroundLayer ambientBackgroundLayer3 = this.n;
            if (ambientBackgroundLayer3 != null) {
                SearchBackgroundConfig searchBackgroundConfig3 = this.j;
                if (searchBackgroundConfig3 != null && (searchHeaderBackgroundConfig = searchBackgroundConfig3.getSearchHeaderBackgroundConfig()) != null) {
                    backgroundImageConfigLJI = C1177450gdY.LJI(searchHeaderBackgroundConfig, fragmentActivityMl1);
                } else {
                    backgroundImageConfigLJI = null;
                }
                ambientBackgroundLayer3.LJII(backgroundImageConfigLJI, false);
            }
            AmbientBackgroundLayer ambientBackgroundLayer4 = this.o;
            if (ambientBackgroundLayer4 != null) {
                SearchBackgroundConfig searchBackgroundConfig4 = this.j;
                if (searchBackgroundConfig4 != null && (searchResultHeaderBackgroundConfig3 = searchBackgroundConfig4.getSearchResultHeaderBackgroundConfig()) != null) {
                    backgroundColorConfigLIZJ = C1177450gdY.LIZJ(searchResultHeaderBackgroundConfig3, fragmentActivityMl1);
                } else {
                    backgroundColorConfigLIZJ = null;
                }
                ambientBackgroundLayer4.LIZLLL(backgroundColorConfigLIZJ);
            }
            AmbientBackgroundLayer ambientBackgroundLayer5 = this.o;
            if (ambientBackgroundLayer5 != null) {
                SearchBackgroundConfig searchBackgroundConfig5 = this.j;
                if (searchBackgroundConfig5 != null && (searchResultHeaderBackgroundConfig2 = searchBackgroundConfig5.getSearchResultHeaderBackgroundConfig()) != null) {
                    backgroundGradientConfigLJFF = C1177450gdY.LJFF(searchResultHeaderBackgroundConfig2, fragmentActivityMl1);
                } else {
                    backgroundGradientConfigLJFF = null;
                }
                ambientBackgroundLayer5.LJFF(backgroundGradientConfigLJFF);
            }
            AmbientBackgroundLayer ambientBackgroundLayer6 = this.o;
            if (ambientBackgroundLayer6 != null) {
                SearchBackgroundConfig searchBackgroundConfig6 = this.j;
                if (searchBackgroundConfig6 != null && (searchResultHeaderBackgroundConfig = searchBackgroundConfig6.getSearchResultHeaderBackgroundConfig()) != null) {
                    backgroundImageConfigLJIIIIZZ = C1177450gdY.LJIIIIZZ(searchResultHeaderBackgroundConfig, fragmentActivityMl1);
                } else {
                    backgroundImageConfigLJIIIIZZ = null;
                }
                ambientBackgroundLayer6.LJII(backgroundImageConfigLJIIIIZZ, false);
            }
            AmbientBackgroundLayer ambientBackgroundLayer7 = this.p;
            if (ambientBackgroundLayer7 != null) {
                SearchBackgroundConfig searchBackgroundConfig7 = this.j;
                if (searchBackgroundConfig7 != null && (searchResultBackgroundConfig3 = searchBackgroundConfig7.getSearchResultBackgroundConfig()) != null) {
                    backgroundColorConfigLIZIZ = C1177450gdY.LIZIZ(searchResultBackgroundConfig3, fragmentActivityMl1);
                } else {
                    backgroundColorConfigLIZIZ = null;
                }
                ambientBackgroundLayer7.LIZLLL(backgroundColorConfigLIZIZ);
            }
            if (SearchAmbientOptimizeSettings.LJIIIZ) {
                AmbientBackgroundLayer ambientBackgroundLayer8 = this.p;
                if (ambientBackgroundLayer8 != null && (c1177600gdn2 = ambientBackgroundLayer8.LIZLLL) != null) {
                    targetView2 = c1177600gdn2.getTargetView();
                } else {
                    targetView2 = null;
                }
                if (targetView2 instanceof SearchLinearGradientView) {
                    Bl1((SearchLinearGradientView) targetView2);
                }
            } else {
                AmbientBackgroundLayer ambientBackgroundLayer9 = this.p;
                if (ambientBackgroundLayer9 != null && (c1177600gdn = ambientBackgroundLayer9.LIZLLL) != null) {
                    targetView = c1177600gdn.getTargetView();
                } else {
                    targetView = null;
                }
                if (targetView instanceof LinearLayout) {
                    linearLayout = (LinearLayout) targetView;
                } else {
                    linearLayout = null;
                }
                SearchBackgroundConfig searchBackgroundConfig8 = this.j;
                if (searchBackgroundConfig8 != null && (searchResultBackgroundConfig = searchBackgroundConfig8.getSearchResultBackgroundConfig()) != null) {
                    backgroundGradientConfigLJ = C1177450gdY.LJ(searchResultBackgroundConfig, fragmentActivityMl1);
                } else {
                    backgroundGradientConfigLJ = null;
                }
                C1175330ga8.LJFF(linearLayout, backgroundGradientConfigLJ);
            }
            AmbientBackgroundLayer ambientBackgroundLayer10 = this.p;
            if (ambientBackgroundLayer10 != null) {
                SearchBackgroundConfig searchBackgroundConfig9 = this.j;
                if (searchBackgroundConfig9 != null && (searchResultBackgroundConfig2 = searchBackgroundConfig9.getSearchResultBackgroundConfig()) != null) {
                    backgroundImageConfigLJII = C1177450gdY.LJII(searchResultBackgroundConfig2, fragmentActivityMl1);
                }
                ambientBackgroundLayer10.LJII(backgroundImageConfigLJII, false);
            }
            PropertyManager propertyManager = this.h;
            if (propertyManager != 0) {
                boolean zG10 = G10();
                ArrayList arrayList = new ArrayList();
                Iterator it = ((HashSet) propertyManager.d).iterator();
                while (it.hasNext()) {
                    InterfaceC1177720gdz interfaceC1177720gdz = (InterfaceC1177720gdz) it.next();
                    if (!(interfaceC1177720gdz instanceof AbstractC1176880gcd)) {
                        PropertyManager.hl1(zG10, interfaceC1177720gdz);
                        Intrinsics.checkNotNull(interfaceC1177720gdz, "null cannot be cast to non-null type com.ss.android.ugc.aweme.helper.ambient.PropertyHolder<*>");
                        arrayList.add(interfaceC1177720gdz);
                    }
                }
                if (zG10) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                propertyManager.jl1(f, 11, false, arrayList);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03d9  */
    /* JADX WARN: Type inference failed for: r0v107, types: [X.0gdV] */
    @Override // X.AbstractC1177540gdh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fl1(X.C0ZDS r16) {
        /*
            Method dump skipped, instructions count: 1633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper.fl1(X.0ZDS):void");
    }

    public final void Cl1(SearchBackgroundConfig searchBackgroundConfig, int i) {
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        Integer ambientColorSwitchDistance;
        if ((C860140Xhx.LIZ() || C0ZIX.LIZ(ml1())) && searchBackgroundConfig != null && (searchResultBackgroundConfig = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null && (ambientColorSwitchDistance = searchResultBackgroundConfig.getAmbientColorSwitchDistance()) != null) {
            i = ambientColorSwitchDistance.intValue();
        }
        this.C = i;
    }

    public final void Dl1(SearchBackgroundConfig searchBackgroundConfig, int i) {
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        Integer ambientColorSwitchDistance;
        if ((C860140Xhx.LIZ() || C0ZIX.LIZ(ml1())) && searchBackgroundConfig != null && (searchResultBackgroundConfig = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null && (ambientColorSwitchDistance = searchResultBackgroundConfig.getAmbientColorSwitchDistance()) != null) {
            i = ambientColorSwitchDistance.intValue();
        }
        this.D = i;
    }

    public final void kl1(ViewGroup viewGroup, boolean z) {
        View view;
        Integer contentFooterResId;
        C1177600gdn c1177600gdn = new C1177600gdn(new ImageView(viewGroup.getContext()));
        gl1(c1177600gdn, z);
        this.u = c1177600gdn;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        C1177600gdn c1177600gdn2 = this.u;
        View view2 = null;
        if (c1177600gdn2 != null) {
            view = c1177600gdn2.LIZ;
        } else {
            view = null;
        }
        if ((view instanceof ImageView) && view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            AmbientClientConfig ambientClientConfigRl1 = rl1();
            if (ambientClientConfigRl1 != null && (contentFooterResId = ambientClientConfigRl1.getContentFooterResId()) != null) {
                view.setBackgroundResource(contentFooterResId.intValue());
            }
            view2 = view;
        }
        InterfaceC1177480gdb interfaceC1177480gdbZk1 = Zk1();
        if (interfaceC1177480gdbZk1 != null && interfaceC1177480gdbZk1.z20()) {
            viewGroup.addView(view2);
        }
    }

    public static C1177600gdn nl1(AmbientBackgroundHelper ambientBackgroundHelper, Context context, int i, int i2) {
        boolean z;
        if ((i2 & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        ambientBackgroundHelper.getClass();
        C1177600gdn c1177600gdn = new C1177600gdn(new SmartImageView(context));
        c1177600gdn.LIZIZ = i;
        ambientBackgroundHelper.gl1(c1177600gdn, z);
        return c1177600gdn;
    }
}

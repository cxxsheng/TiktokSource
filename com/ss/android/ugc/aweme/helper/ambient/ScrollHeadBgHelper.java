package com.ss.android.ugc.aweme.helper.ambient;

import X.AbstractC1176880gcd;
import X.AbstractC1177540gdh;
import X.C0YDX;
import X.C0Z8X;
import X.C0ZDS;
import X.C0ZIX;
import X.C1170560gSR;
import X.C1175330ga8;
import X.C1176770gcS;
import X.C1177410gdU;
import X.C1177450gdY;
import X.C1177600gdn;
import X.C1177620gdp;
import X.C1177790ge6;
import X.C1211300hW9;
import X.C860140Xhx;
import X.C893080Ytz;
import X.C899030Z8o;
import X.C938603ev;
import X.InterfaceC1177480gdb;
import X.InterfaceC1177720gdz;
import X.InterfaceC1177850geC;
import X.InterfaceC1177890geG;
import X.ViewTreeObserverOnScrollChangedListenerC1177840geB;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.absettings.AmbientResultBackgroundImageScale;
import com.ss.android.ugc.aweme.discover.absettings.HideAmbientCornerAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettingsModal;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityGsExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SwitchAmbientSupportRevertColor;
import com.ss.android.ugc.aweme.discover.commodity.experiment.ECSearchAmbientOptAB;
import com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundGradientConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImageConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultAnimationBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper;
import com.ss.android.ugc.aweme.helper.ambient.listener.SearchAmbientListenerHelper;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.ui.SearchContainerConfigProvider;
import com.ss.android.ugc.aweme.settings.ECSearchResultBgOffsetSettings;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS40S0001000_26;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class ScrollHeadBgHelper extends AbstractC1177540gdh<C1177620gdp> {
    public static final int N = (int) C938603ev.LIZ(24);

    /* renamed from: O, reason: collision with root package name */
    public static final int f10356O = (int) C938603ev.LIZ(96);
    public boolean A;
    public C1176770gcS B;
    public int C;
    public int E;
    public int F;
    public int G;
    public boolean I;
    public final SearchAmbientListenerHelper K;
    public int L;
    public int M;
    public SearchBackgroundConfig j;
    public CorrectViewAmbientHelper l;

    /* renamed from: m, reason: collision with root package name */
    public CapsuleTextAmbientHelper f10358m;
    public AmbientViewLayer p;
    public AmbientViewLayer q;
    public AmbientViewLayer r;
    public AmbientViewLayer s;
    public WeakReference<InterfaceC1177850geC> w;
    public C1177790ge6 x;
    public int z;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(382));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 764));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 763));

    /* renamed from: t, reason: collision with root package name */
    public final ScrollHeadBgHelper$appBarLayoutOffsetListener$1 f10359t = new AppBarLayout.OnOffsetChangedListener() { // from class: com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper$appBarLayoutOffsetListener$1
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            AmbientViewLayer ambientViewLayer = this.a.q;
            if (ambientViewLayer != null) {
                ambientViewLayer.LJIIJ(new ALambdaS40S0001000_26(i, 1), false);
            }
        }
    };
    public final ScrollHeadBgHelper$appBarLayoutChangeListener$1 u = new View.OnLayoutChangeListener() { // from class: com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper$appBarLayoutChangeListener$1
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View appBarLayout, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Object tag;
            AppBarLayout appBarLayoutPa;
            Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
            if (i4 >= i2) {
                this.a.C = appBarLayout.getHeight();
                InterfaceC1177480gdb interfaceC1177480gdb = this.a.i;
                if (interfaceC1177480gdb != null && (appBarLayoutPa = interfaceC1177480gdb.Pa()) != null) {
                    tag = appBarLayoutPa.getTag();
                } else {
                    tag = null;
                }
                if (Intrinsics.areEqual(tag, "new_srp_arch")) {
                    this.a.C = 0;
                }
                ScrollHeadBgHelper scrollHeadBgHelper = this.a;
                AmbientViewLayer ambientViewLayer = scrollHeadBgHelper.q;
                if (ambientViewLayer != null) {
                    ambientViewLayer.LJIIJ(new ALambdaS910S0100000_26(scrollHeadBgHelper, 210), true);
                }
                C1177790ge6 c1177790ge6 = this.a.x;
                if (c1177790ge6 != null) {
                    c1177790ge6.LJII = r0.C;
                    c1177790ge6.LIZ(c1177790ge6.LJIIIIZZ);
                }
            }
        }
    };
    public final ViewTreeObserverOnScrollChangedListenerC1177840geB v = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0geB
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            this.a.Cl1(true);
            this.a.zl1(null);
        }
    };
    public final Set<InterfaceC1177850geC> y = new LinkedHashSet();
    public int D = -1;
    public boolean H = true;

    /* renamed from: J, reason: collision with root package name */
    public final C1177410gdU f10357J = new InterfaceC1177890geG() { // from class: X.0gdU
        /* JADX WARN: Code restructure failed: missing block: B:116:0x01c2, code lost:
        
            if (r10 != false) goto L117;
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0134  */
        @Override // X.InterfaceC1177890geG
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final X.C1177870geE LIZ(float r15) {
            /*
                Method dump skipped, instructions count: 478
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1177410gdU.LIZ(float):X.0geE");
        }
    };

    @Override // X.C0ZDP
    public final boolean JR(C0ZDS c0zds) {
        return false;
    }

    @Override // X.AbstractC1177540gdh
    public final void cl1(C1177600gdn scrollViewHolder, boolean z) {
        Intrinsics.checkNotNullParameter(scrollViewHolder, "scrollViewHolder");
    }

    @Override // X.AbstractC1177540gdh
    public final InterfaceC1177890geG Yk1() {
        return this.f10357J;
    }

    @Override // X.AbstractC1177540gdh
    public final void il1() {
        Cl1(true);
    }

    public final FragmentActivity ml1() {
        WeakReference<FragmentActivity> weakReference = this.g;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final SearchBoxHeaderAmbientHelper tl1() {
        return (SearchBoxHeaderAmbientHelper) this.k.getValue();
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

    @Override // X.C0ZDP
    public final boolean Gt() {
        SearchBackgroundConfig searchBackgroundConfig;
        SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig;
        SearchBackgroundConfig searchBackgroundConfig2 = this.j;
        if (searchBackgroundConfig2 != null && searchBackgroundConfig2.isECSearch() && ((searchBackgroundConfig = this.j) == null || (searchResultHeaderBackgroundConfig = searchBackgroundConfig.getSearchResultHeaderBackgroundConfig()) == null || (searchResultHeaderBackgroundConfig.getBackgroundAnimationConfigLight() == null && (searchResultHeaderBackgroundConfig == null || (searchResultHeaderBackgroundConfig.getBackgroundColorConfigLight() == null && (searchResultHeaderBackgroundConfig == null || (searchResultHeaderBackgroundConfig.getBackgroundImageConfigLight() == null && (searchResultHeaderBackgroundConfig == null || searchResultHeaderBackgroundConfig.getBackgroundGradientConfigLight() == null)))))))) {
            return false;
        }
        return G10();
    }

    @Override // X.AbstractC1177540gdh
    public final void dl1() {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayoutRefreshLayout;
        ViewTreeObserver viewTreeObserver;
        super.dl1();
        this.y.clear();
        this.L = 0;
        InterfaceC1177480gdb interfaceC1177480gdb = this.i;
        if (interfaceC1177480gdb != null && (doubleBallSwipeRefreshLayoutRefreshLayout = interfaceC1177480gdb.refreshLayout()) != null && (viewTreeObserver = doubleBallSwipeRefreshLayoutRefreshLayout.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, this.v);
        }
    }

    public final int sl1() {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayoutRefreshLayout;
        InterfaceC1177480gdb interfaceC1177480gdb = this.i;
        int iLIZ = 0;
        if (interfaceC1177480gdb != null && (doubleBallSwipeRefreshLayoutRefreshLayout = interfaceC1177480gdb.refreshLayout()) != null) {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(doubleBallSwipeRefreshLayoutRefreshLayout);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
        }
        int i = -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        int i2 = this.M;
        if (i2 != 0) {
            iLIZ = ((int) C938603ev.LIZ(18)) + i2 + ((int) C938603ev.LIZ(12));
        }
        return i + iLIZ;
    }

    public final void yl1() {
        ViewGroup viewGroup;
        if (!this.A && (viewGroup = tl1().LJJIIZ) != null && viewGroup.getVisibility() == 0) {
            this.z += DuxUnitExtensionKt.dp2px(31);
            this.A = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0geB] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0gdU] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper$appBarLayoutOffsetListener$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper$appBarLayoutChangeListener$1] */
    public ScrollHeadBgHelper() {
        SearchAmbientListenerHelper searchAmbientListenerHelper;
        if (C1170560gSR.LIZLLL()) {
            searchAmbientListenerHelper = new SearchAmbientListenerHelper();
        } else {
            searchAmbientListenerHelper = null;
        }
        this.K = searchAmbientListenerHelper;
    }

    public final void ol1() {
        FrameLayout frameLayout = tl1().LIZ;
        if (frameLayout != null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AmbientViewLayer ambientViewLayer = new AmbientViewLayer(context, frameLayout);
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ambientViewLayer.LIZJ = nl1(this, context2, 1, 6);
            Context context3 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ambientViewLayer.LIZLLL = nl1(this, context3, 1, 6);
            Context context4 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            ambientViewLayer.LJ = nl1(this, context4, 1, 6);
            this.p = ambientViewLayer;
            ambientViewLayer.LIZ();
        }
    }

    public final void ql1() {
        FrameLayout frameLayout = tl1().LIZIZ;
        if (frameLayout != null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AmbientViewLayer ambientViewLayer = new AmbientViewLayer(context, frameLayout);
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ambientViewLayer.LIZJ = nl1(this, context2, 0, 14);
            Context context3 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ambientViewLayer.LIZLLL = nl1(this, context3, 0, 14);
            Context context4 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            ambientViewLayer.LJ = nl1(this, context4, 0, 14);
            this.q = ambientViewLayer;
            ambientViewLayer.LIZ();
        }
    }

    @Override // X.AbstractC1177540gdh
    public final void el1() {
        PropertyManager propertyManager;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayoutRefreshLayout;
        ViewTreeObserver viewTreeObserver;
        AppBarLayout appBarLayoutPa;
        AppBarLayout appBarLayoutPa2;
        super.el1();
        El1(this.j, 0);
        this.D = 0;
        this.L = 0;
        Dl1(this.j, 0);
        this.E = 0;
        this.z = 0;
        this.A = false;
        this.C = 0;
        PropertyManager propertyManager2 = this.h;
        if (propertyManager2 != null) {
            propertyManager2.fl1(this.B);
        }
        FrameLayout frameLayout = tl1().LIZ;
        if (frameLayout != null) {
            frameLayout.setAlpha(1.0f);
        }
        FrameLayout frameLayout2 = tl1().LIZIZ;
        if (frameLayout2 != null) {
            frameLayout2.setAlpha(1.0f);
        }
        if (!C899030Z8o.LIZ()) {
            FrameLayout frameLayout3 = tl1().LIZIZ;
            if (frameLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
            }
            FrameLayout frameLayout4 = tl1().LIZJ;
            if (frameLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout4);
            }
        }
        FrameLayout frameLayout5 = tl1().LJI;
        if (frameLayout5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout5);
        }
        InterfaceC1177480gdb interfaceC1177480gdb = this.i;
        if (interfaceC1177480gdb != null && (appBarLayoutPa2 = interfaceC1177480gdb.Pa()) != null) {
            appBarLayoutPa2.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.f10359t);
        }
        InterfaceC1177480gdb interfaceC1177480gdb2 = this.i;
        if (interfaceC1177480gdb2 != null && (appBarLayoutPa = interfaceC1177480gdb2.Pa()) != null) {
            appBarLayoutPa.removeOnLayoutChangeListener(this.u);
        }
        InterfaceC1177480gdb interfaceC1177480gdb3 = this.i;
        if (interfaceC1177480gdb3 != null && (doubleBallSwipeRefreshLayoutRefreshLayout = interfaceC1177480gdb3.refreshLayout()) != null && (viewTreeObserver = doubleBallSwipeRefreshLayoutRefreshLayout.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, this.v);
        }
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl1 = tl1();
        ScrollHeadBgHelper scrollHeadBgHelper = searchBoxHeaderAmbientHelperTl1.LJJLIIIJJIZ;
        if (scrollHeadBgHelper != null && (propertyManager = scrollHeadBgHelper.h) != null) {
            propertyManager.fl1(searchBoxHeaderAmbientHelperTl1.LJJLIIIJL);
            propertyManager.fl1(searchBoxHeaderAmbientHelperTl1.LJJLIIIJLJLI);
            propertyManager.fl1(searchBoxHeaderAmbientHelperTl1.LJJLIIIJLLLLLLLZ);
            propertyManager.fl1(searchBoxHeaderAmbientHelperTl1.LJJLIIJ);
            propertyManager.fl1(searchBoxHeaderAmbientHelperTl1.LJJLIL);
            propertyManager.fl1(searchBoxHeaderAmbientHelperTl1.LJJLJ);
            propertyManager.fl1(searchBoxHeaderAmbientHelperTl1.LJJLJLI);
            propertyManager.fl1(searchBoxHeaderAmbientHelperTl1.LJJLL);
        }
        SearchAmbientListenerHelper searchAmbientListenerHelper = this.K;
        if (searchAmbientListenerHelper != null) {
            searchAmbientListenerHelper.LIZIZ();
        }
    }

    public final int ul1() {
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        SearchResultBackgroundConfig searchResultBackgroundConfig2;
        SearchResultBackgroundConfig searchResultBackgroundConfig3;
        AppBarLayout appBarLayoutPa;
        InterfaceC1177480gdb interfaceC1177480gdb = this.i;
        Object tag = null;
        if (interfaceC1177480gdb != null && (appBarLayoutPa = interfaceC1177480gdb.Pa()) != null) {
            tag = appBarLayoutPa.getTag();
        }
        if (Intrinsics.areEqual(tag, "new_srp_arch")) {
            return 0;
        }
        SearchBackgroundConfig searchBackgroundConfig = this.j;
        if (searchBackgroundConfig != null && searchBackgroundConfig.isECSearch()) {
            SearchBackgroundConfig searchBackgroundConfig2 = this.j;
            if (searchBackgroundConfig2 != null && (searchResultBackgroundConfig3 = searchBackgroundConfig2.getSearchResultBackgroundConfig()) != null && searchResultBackgroundConfig3.getDisplayHeight() != null) {
                return (int) C938603ev.LIZ(((Number) ECSearchResultBgOffsetSettings.LIZ.getValue()).intValue());
            }
            return N;
        }
        SearchBackgroundConfig searchBackgroundConfig3 = this.j;
        if ((searchBackgroundConfig3 != null && (searchResultBackgroundConfig2 = searchBackgroundConfig3.getSearchResultBackgroundConfig()) != null && searchResultBackgroundConfig2.getHideCorner() == 1) || (C1211300hW9.LIZIZ() && HideAmbientCornerAB.LIZ())) {
            SearchBackgroundConfig searchBackgroundConfig4 = this.j;
            if (searchBackgroundConfig4 == null || (searchResultBackgroundConfig = searchBackgroundConfig4.getSearchResultBackgroundConfig()) == null) {
                return 0;
            }
            return (int) C938603ev.LIZ(searchResultBackgroundConfig.getExtraHeight());
        }
        SearchContainerConfigProvider searchContainerConfigProvider = (SearchContainerConfigProvider) this.n.getValue();
        if (searchContainerConfigProvider != null) {
            return searchContainerConfigProvider.a.LIZ();
        }
        if (C860140Xhx.LIZ()) {
            return f10356O;
        }
        return N;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Bl1() {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper.Bl1():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void jl1() {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper.jl1():void");
    }

    public final void wl1(TabInfo tabInfo) {
        PropertyManager propertyManager;
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        if (!SearchAmbientRefactorAB.LIZ() && (propertyManager = this.h) != null) {
            propertyManager.f10352m = tabInfo;
        }
    }

    public final void zl1(Integer num) {
        int iZf;
        int iIntValue;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout;
        SearchBackgroundConfig searchBackgroundConfig = this.j;
        if (searchBackgroundConfig != null && searchBackgroundConfig.getSearchResultAnimationBackgroundConfig() != null) {
            InterfaceC1177480gdb interfaceC1177480gdb = this.i;
            if (interfaceC1177480gdb != null) {
                iZf = interfaceC1177480gdb.Zf();
            } else {
                iZf = 0;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = this.L;
            }
            LinearLayout linearLayout2 = tl1().LJFF;
            if (linearLayout2 != null && (layoutParams = linearLayout2.getLayoutParams()) != null && (linearLayout = tl1().LJFF) != null) {
                this.L = iIntValue;
                layoutParams.height = ((this.z + iZf) + this.E) - iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
            }
        }
    }

    public final void pl1(boolean z) {
        FrameLayout frameLayout = tl1().LIZJ;
        if (frameLayout != null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AmbientViewLayer ambientViewLayer = new AmbientViewLayer(context, frameLayout);
            C1177600gdn c1177600gdn = new C1177600gdn(new SmartImageView(frameLayout.getContext()));
            this.y.add(c1177600gdn);
            ambientViewLayer.LIZJ = new WeakReference<>(c1177600gdn);
            LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
            linearLayout.setOrientation(1);
            C1177600gdn c1177600gdn2 = new C1177600gdn(linearLayout);
            this.y.add(c1177600gdn2);
            ambientViewLayer.LIZLLL = new WeakReference<>(c1177600gdn2);
            SmartImageView smartImageView = new SmartImageView(frameLayout.getContext());
            if (AmbientResultBackgroundImageScale.LIZ()) {
                smartImageView.setId(R.id.xff);
                SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper.createResultBgImageViews()");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(-1, -2));
            }
            C1177600gdn c1177600gdn3 = new C1177600gdn(smartImageView);
            this.y.add(c1177600gdn3);
            ambientViewLayer.LJ = new WeakReference<>(c1177600gdn3);
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ambientViewLayer.LJI = ll1(context2, z);
            this.r = ambientViewLayer;
            ambientViewLayer.LIZ();
        }
    }

    public final void xl1(boolean z) {
        FragmentActivity fragmentActivityMl1;
        SearchBackgroundConfig searchBackgroundConfig = this.j;
        String lightColorEnd = null;
        if (searchBackgroundConfig != null && searchBackgroundConfig.getSearchResultAnimationBackgroundConfig() != null && (fragmentActivityMl1 = ml1()) != null) {
            if (z) {
                SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl1 = tl1();
                searchBoxHeaderAmbientHelperTl1.getClass();
                if (C860140Xhx.LIZ()) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityMl1, R.color.__res_0x7f06013d);
                    SearchUiQualityGsExperiment searchUiQualityGsExperiment = SearchUiQualityGsExperiment.INSTANCE;
                    if (searchUiQualityGsExperiment.getEnable()) {
                        try {
                            if (searchBoxHeaderAmbientHelperTl1.LJLIL) {
                                SearchUiQualityGsExperiment.Config value = searchUiQualityGsExperiment.getValue();
                                if (value != null) {
                                    lightColorEnd = value.getDarkColorEnd();
                                }
                            } else {
                                SearchUiQualityGsExperiment.Config value2 = searchUiQualityGsExperiment.getValue();
                                if (value2 != null) {
                                    lightColorEnd = value2.getLightColorEnd();
                                }
                            }
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lightColorEnd);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.h.amb.sea84.sea85", "useani1quaupgbg", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    View view = searchBoxHeaderAmbientHelperTl1.LIZLLL;
                    if (view != null) {
                        view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                    View view2 = searchBoxHeaderAmbientHelperTl1.LJ;
                    if (view2 != null) {
                        view2.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            }
            SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl12 = tl1();
            searchBoxHeaderAmbientHelperTl12.getClass();
            if (C860140Xhx.LIZ()) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityMl1, R.color.__res_0x7f06013d);
                SearchUiQualityGsExperiment searchUiQualityGsExperiment2 = SearchUiQualityGsExperiment.INSTANCE;
                if (searchUiQualityGsExperiment2.getEnable()) {
                    try {
                        if (searchBoxHeaderAmbientHelperTl12.LJLIL) {
                            SearchUiQualityGsExperiment.Config value3 = searchUiQualityGsExperiment2.getValue();
                            if (value3 != null) {
                                lightColorEnd = value3.getDarkColorEnd();
                            }
                        } else {
                            SearchUiQualityGsExperiment.Config value4 = searchUiQualityGsExperiment2.getValue();
                            if (value4 != null) {
                                lightColorEnd = value4.getLightColorEnd();
                            }
                        }
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lightColorEnd);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.h.amb.sea84.sea85", "usefrcon4bg", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                View view3 = searchBoxHeaderAmbientHelperTl12.LJ;
                if (view3 != null) {
                    view3.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                }
                View view4 = searchBoxHeaderAmbientHelperTl12.LIZLLL;
                if (view4 != null) {
                    view4.setBackgroundColor(0);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Al1(SearchBackgroundConfig config) {
        View targetView;
        LinearLayout linearLayout;
        BackgroundGradientConfig backgroundGradientConfigLJ;
        PropertyManager propertyManager;
        float f;
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        SearchResultBackgroundConfig searchResultBackgroundConfig2;
        WeakReference<C1177600gdn> weakReference;
        C1177600gdn c1177600gdn;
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
        El1(config, this.D);
        Dl1(config, this.E);
        this.j = config;
        FragmentActivity fragmentActivityMl1 = ml1();
        if (fragmentActivityMl1 != null) {
            AmbientViewLayer ambientViewLayer = this.p;
            BackgroundImageConfig backgroundImageConfigLJII = null;
            if (ambientViewLayer != null) {
                SearchBackgroundConfig searchBackgroundConfig = this.j;
                if (searchBackgroundConfig != null && (searchHeaderBackgroundConfig3 = searchBackgroundConfig.getSearchHeaderBackgroundConfig()) != null) {
                    backgroundColorConfigLIZ = C1177450gdY.LIZ(searchHeaderBackgroundConfig3, fragmentActivityMl1);
                } else {
                    backgroundColorConfigLIZ = null;
                }
                ambientViewLayer.LIZLLL(backgroundColorConfigLIZ);
            }
            AmbientViewLayer ambientViewLayer2 = this.p;
            if (ambientViewLayer2 != null) {
                SearchBackgroundConfig searchBackgroundConfig2 = this.j;
                if (searchBackgroundConfig2 != null && (searchHeaderBackgroundConfig2 = searchBackgroundConfig2.getSearchHeaderBackgroundConfig()) != null) {
                    backgroundGradientConfigLIZLLL = C1177450gdY.LIZLLL(searchHeaderBackgroundConfig2, fragmentActivityMl1);
                } else {
                    backgroundGradientConfigLIZLLL = null;
                }
                ambientViewLayer2.LJFF(backgroundGradientConfigLIZLLL);
            }
            AmbientViewLayer ambientViewLayer3 = this.p;
            if (ambientViewLayer3 != null) {
                SearchBackgroundConfig searchBackgroundConfig3 = this.j;
                if (searchBackgroundConfig3 != null && (searchHeaderBackgroundConfig = searchBackgroundConfig3.getSearchHeaderBackgroundConfig()) != null) {
                    backgroundImageConfigLJI = C1177450gdY.LJI(searchHeaderBackgroundConfig, fragmentActivityMl1);
                } else {
                    backgroundImageConfigLJI = null;
                }
                ambientViewLayer3.LJII(backgroundImageConfigLJI, false);
            }
            AmbientViewLayer ambientViewLayer4 = this.q;
            if (ambientViewLayer4 != null) {
                SearchBackgroundConfig searchBackgroundConfig4 = this.j;
                if (searchBackgroundConfig4 != null && (searchResultHeaderBackgroundConfig3 = searchBackgroundConfig4.getSearchResultHeaderBackgroundConfig()) != null) {
                    backgroundColorConfigLIZJ = C1177450gdY.LIZJ(searchResultHeaderBackgroundConfig3, fragmentActivityMl1);
                } else {
                    backgroundColorConfigLIZJ = null;
                }
                ambientViewLayer4.LIZLLL(backgroundColorConfigLIZJ);
            }
            AmbientViewLayer ambientViewLayer5 = this.q;
            if (ambientViewLayer5 != null) {
                SearchBackgroundConfig searchBackgroundConfig5 = this.j;
                if (searchBackgroundConfig5 != null && (searchResultHeaderBackgroundConfig2 = searchBackgroundConfig5.getSearchResultHeaderBackgroundConfig()) != null) {
                    backgroundGradientConfigLJFF = C1177450gdY.LJFF(searchResultHeaderBackgroundConfig2, fragmentActivityMl1);
                } else {
                    backgroundGradientConfigLJFF = null;
                }
                ambientViewLayer5.LJFF(backgroundGradientConfigLJFF);
            }
            AmbientViewLayer ambientViewLayer6 = this.q;
            if (ambientViewLayer6 != null) {
                SearchBackgroundConfig searchBackgroundConfig6 = this.j;
                if (searchBackgroundConfig6 != null && (searchResultHeaderBackgroundConfig = searchBackgroundConfig6.getSearchResultHeaderBackgroundConfig()) != null) {
                    backgroundImageConfigLJIIIIZZ = C1177450gdY.LJIIIIZZ(searchResultHeaderBackgroundConfig, fragmentActivityMl1);
                } else {
                    backgroundImageConfigLJIIIIZZ = null;
                }
                ambientViewLayer6.LJII(backgroundImageConfigLJIIIIZZ, false);
            }
            AmbientViewLayer ambientViewLayer7 = this.r;
            if (ambientViewLayer7 != null) {
                SearchBackgroundConfig searchBackgroundConfig7 = this.j;
                if (searchBackgroundConfig7 != null && (searchResultBackgroundConfig3 = searchBackgroundConfig7.getSearchResultBackgroundConfig()) != null) {
                    backgroundColorConfigLIZIZ = C1177450gdY.LIZIZ(searchResultBackgroundConfig3, fragmentActivityMl1);
                } else {
                    backgroundColorConfigLIZIZ = null;
                }
                ambientViewLayer7.LIZLLL(backgroundColorConfigLIZIZ);
            }
            AmbientViewLayer ambientViewLayer8 = this.r;
            if (ambientViewLayer8 != null && (weakReference = ambientViewLayer8.LIZLLL) != null && (c1177600gdn = weakReference.get()) != null) {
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
            if (searchBackgroundConfig8 != null && (searchResultBackgroundConfig2 = searchBackgroundConfig8.getSearchResultBackgroundConfig()) != null) {
                backgroundGradientConfigLJ = C1177450gdY.LJ(searchResultBackgroundConfig2, fragmentActivityMl1);
            } else {
                backgroundGradientConfigLJ = null;
            }
            C1175330ga8.LJFF(linearLayout, backgroundGradientConfigLJ);
            AmbientViewLayer ambientViewLayer9 = this.r;
            if (ambientViewLayer9 != null) {
                SearchBackgroundConfig searchBackgroundConfig9 = this.j;
                if (searchBackgroundConfig9 != null && (searchResultBackgroundConfig = searchBackgroundConfig9.getSearchResultBackgroundConfig()) != null) {
                    backgroundImageConfigLJII = C1177450gdY.LJII(searchResultBackgroundConfig, fragmentActivityMl1);
                }
                ambientViewLayer9.LJII(backgroundImageConfigLJII, false);
            }
            if (((Boolean) SwitchAmbientSupportRevertColor.LIZ.getValue()).booleanValue() && (propertyManager = this.h) != 0) {
                boolean zG10 = G10();
                tl1().LIZJ();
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
                if (!tl1().LJLJI) {
                    vl1(this, zG10, Integer.valueOf(R.color.__res_0x7f060156), 4);
                }
                if (zG10) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                propertyManager.jl1(f, 8, false, arrayList);
            }
        }
    }

    public final void Cl1(boolean z) {
        int iZf;
        int iRa;
        int iOh;
        int iCP;
        int iOh2;
        int paddingTop;
        Object tag;
        FrameLayout frameLayout;
        int iDp2px;
        int i;
        SearchResultAnimationBackgroundConfig searchResultAnimationBackgroundConfig;
        SearchResultAnimationBackgroundConfig searchResultAnimationBackgroundConfig2;
        Integer imageHeight;
        AppBarLayout appBarLayoutPa;
        InterfaceC1177480gdb interfaceC1177480gdb;
        View viewZW;
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        int iIntValue;
        SearchResultBackgroundConfig searchResultBackgroundConfig2;
        Integer displayHeight;
        Ref.IntRef intRef = new Ref.IntRef();
        InterfaceC1177480gdb interfaceC1177480gdb2 = this.i;
        int iIntValue2 = 0;
        if (interfaceC1177480gdb2 != null) {
            iZf = interfaceC1177480gdb2.Zf();
        } else {
            iZf = 0;
        }
        intRef.element = iZf;
        InterfaceC1177480gdb interfaceC1177480gdb3 = this.i;
        if (interfaceC1177480gdb3 != null) {
            iRa = interfaceC1177480gdb3.ra();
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
            InterfaceC1177480gdb interfaceC1177480gdb4 = this.i;
            if (interfaceC1177480gdb4 != null) {
                iCP = interfaceC1177480gdb4.CP(iRa - 1);
            } else {
                iCP = 0;
            }
            InterfaceC1177480gdb interfaceC1177480gdb5 = this.i;
            if (interfaceC1177480gdb5 != null) {
                iOh2 = interfaceC1177480gdb5.oh(0, iRa);
            } else {
                iOh2 = 0;
            }
            iOh = iOh2 - iCP;
        } else {
            InterfaceC1177480gdb interfaceC1177480gdb6 = this.i;
            if (interfaceC1177480gdb6 != null) {
                iOh = interfaceC1177480gdb6.oh(0, iRa);
            } else {
                iOh = 0;
            }
        }
        El1(this.j, iOh);
        this.D = iOh;
        if (C860140Xhx.LIZ() && (interfaceC1177480gdb = this.i) != null && (viewZW = interfaceC1177480gdb.zW()) != null) {
            paddingTop = viewZW.getPaddingTop();
        } else {
            paddingTop = 0;
        }
        int iUl1 = ul1() + iOh + paddingTop;
        if (z) {
            iUl1 += sl1();
        }
        InterfaceC1177480gdb interfaceC1177480gdb7 = this.i;
        if (interfaceC1177480gdb7 != null && (appBarLayoutPa = interfaceC1177480gdb7.Pa()) != null) {
            tag = appBarLayoutPa.getTag();
        } else {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, "new_srp_arch")) {
            iUl1 = intRef.element;
            intRef.element = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollController : ");
        InterfaceC1177480gdb interfaceC1177480gdb8 = this.i;
        if (interfaceC1177480gdb8 != null) {
            name = interfaceC1177480gdb8.getClass().getName();
        }
        sb.append(name);
        sb.append(" , cardHeight : ");
        sb.append(iOh);
        sb.append(" offsetDis:");
        sb.append(ul1());
        sb.append(" downrefershdis:");
        sb.append(sl1());
        sb.append("resultHeight:");
        sb.append(iUl1);
        sb.append("ambientHeight:");
        sb.append(this.E);
        StringBuilderCache.release(sb);
        if (this.E == iUl1) {
            return;
        }
        Dl1(this.j, iUl1);
        this.E = iUl1;
        AmbientViewLayer ambientViewLayer = this.q;
        if (ambientViewLayer != null) {
            ambientViewLayer.LJIIJ(new ALambdaS885S0100000_1(intRef, 181), true);
        }
        AmbientViewLayer ambientViewLayer2 = this.r;
        if (ambientViewLayer2 != null) {
            ambientViewLayer2.LJIIJ(new ALambdaS910S0100000_26(this, 212), true);
        }
        SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
        SearchAmbientOptimizeSettings.LIZIZ(new ALambdaS857S0100000_26(this, 322));
        SearchBackgroundConfig searchBackgroundConfig3 = this.j;
        if (searchBackgroundConfig3 != null && searchBackgroundConfig3.getSearchResultAnimationBackgroundConfig() != null && (frameLayout = tl1().LJI) != null && frameLayout.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            SearchBackgroundConfig searchBackgroundConfig4 = this.j;
            if (searchBackgroundConfig4 != null && (searchResultAnimationBackgroundConfig = searchBackgroundConfig4.getSearchResultAnimationBackgroundConfig()) != null && searchResultAnimationBackgroundConfig.getImageHeight() != null) {
                i = this.z + this.C;
                SearchBackgroundConfig searchBackgroundConfig5 = this.j;
                if (searchBackgroundConfig5 != null && (searchResultAnimationBackgroundConfig2 = searchBackgroundConfig5.getSearchResultAnimationBackgroundConfig()) != null && (imageHeight = searchResultAnimationBackgroundConfig2.getImageHeight()) != null) {
                    iIntValue2 = imageHeight.intValue();
                }
                iDp2px = DuxUnitExtensionKt.dp2px(iIntValue2);
            } else {
                iDp2px = this.z + intRef.element;
                i = this.E;
            }
            layoutParams.height = i + iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0343  */
    /* JADX WARN: Type inference failed for: r2v15, types: [X.0gcS] */
    @Override // X.AbstractC1177540gdh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fl1(X.C0ZDS r13) {
        /*
            Method dump skipped, instructions count: 1526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper.fl1(X.0ZDS):void");
    }

    public final void Dl1(SearchBackgroundConfig searchBackgroundConfig, int i) {
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        Integer ambientColorSwitchDistance;
        if ((C860140Xhx.LIZ() || C0ZIX.LIZ(ml1())) && searchBackgroundConfig != null && (searchResultBackgroundConfig = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null && (ambientColorSwitchDistance = searchResultBackgroundConfig.getAmbientColorSwitchDistance()) != null) {
            i = ambientColorSwitchDistance.intValue();
        }
        this.F = i;
    }

    public final void El1(SearchBackgroundConfig searchBackgroundConfig, int i) {
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        Integer ambientColorSwitchDistance;
        if ((C860140Xhx.LIZ() || C0ZIX.LIZ(ml1())) && searchBackgroundConfig != null && (searchResultBackgroundConfig = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null && (ambientColorSwitchDistance = searchResultBackgroundConfig.getAmbientColorSwitchDistance()) != null) {
            i = ambientColorSwitchDistance.intValue();
        }
        this.G = i;
    }

    public final WeakReference<C1177600gdn> ll1(Context context, boolean z) {
        if (z) {
            FrameLayout frameLayout = new FrameLayout(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UnitUtils.dp2px(400.0d));
            layoutParams.gravity = 80;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            C1177600gdn c1177600gdn = new C1177600gdn(frameLayout);
            this.y.add(c1177600gdn);
            return new WeakReference<>(c1177600gdn);
        }
        return null;
    }

    @Override // X.C0ZDP
    public final C0ZDS o01(BackgroundInfo backgroundInfo, View... components) {
        Intrinsics.checkNotNullParameter(components, "components");
        boolean zLIZ = false;
        if (SearchAmbientOptimizeSettings.LIZJ) {
            FrameLayout frameLayout = tl1().LIZ;
            if (frameLayout != null) {
                if (backgroundInfo != null) {
                    zLIZ = backgroundInfo.LIZ();
                }
                return new C1177620gdp(frameLayout, zLIZ);
            }
            return null;
        }
        FrameLayout frameLayout2 = tl1().LIZ;
        if (frameLayout2 != null) {
            return new C1177620gdp(frameLayout2, false);
        }
        return null;
    }

    public final void kl1(ViewGroup viewGroup, boolean z) {
        View targetView;
        int i;
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        SearchResultBackgroundConfig searchResultBackgroundConfig2;
        InterfaceC1177850geC interfaceC1177850geC;
        C1177600gdn c1177600gdn = new C1177600gdn(new ImageView(viewGroup.getContext()));
        gl1(c1177600gdn, z);
        this.w = new WeakReference<>(c1177600gdn);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        WeakReference<InterfaceC1177850geC> weakReference = this.w;
        View view = null;
        if (weakReference != null && (interfaceC1177850geC = weakReference.get()) != null) {
            targetView = interfaceC1177850geC.getTargetView();
        } else {
            targetView = null;
        }
        if ((targetView instanceof ImageView) && targetView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(targetView, layoutParams);
            if (C0Z8X.LIZ(viewGroup.getContext())) {
                if (DoubleColumnExperienceOptimize.LIZJ()) {
                    i = R.drawable.__res_0x7f0856a1;
                } else {
                    SearchBackgroundConfig searchBackgroundConfig = this.j;
                    if (searchBackgroundConfig != null && (searchResultBackgroundConfig2 = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null && searchResultBackgroundConfig2.getCornerType() == 1) {
                        if (C860140Xhx.LIZ()) {
                            i = R.drawable.__res_0x7f0856a0;
                        } else {
                            i = R.drawable.__res_0x7f08569f;
                        }
                    } else if (C860140Xhx.LIZ()) {
                        i = R.drawable.__res_0x7f08569c;
                    } else {
                        i = R.drawable.__res_0x7f08569b;
                    }
                }
            } else if (DoubleColumnExperienceOptimize.LIZJ()) {
                i = R.drawable.__res_0x7f0856a4;
            } else {
                SearchBackgroundConfig searchBackgroundConfig2 = this.j;
                if (searchBackgroundConfig2 != null && (searchResultBackgroundConfig = searchBackgroundConfig2.getSearchResultBackgroundConfig()) != null && searchResultBackgroundConfig.getCornerType() == 1) {
                    if (C860140Xhx.LIZ()) {
                        i = R.drawable.__res_0x7f0856a3;
                    } else {
                        i = R.drawable.__res_0x7f0856a2;
                    }
                } else if (C860140Xhx.LIZ()) {
                    i = R.drawable.__res_0x7f08569e;
                } else {
                    i = R.drawable.__res_0x7f08569d;
                }
            }
            targetView.setBackgroundResource(i);
            view = targetView;
        }
        InterfaceC1177480gdb interfaceC1177480gdb = this.i;
        if (interfaceC1177480gdb != null && interfaceC1177480gdb.z20()) {
            viewGroup.addView(view);
        }
    }

    public final void rl1(int i, boolean z) {
        int searchBarType;
        Context context;
        Drawable normalSearchBoxBg;
        int headerContentType;
        int searchBarType2;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig2;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig3;
        ECSearchAmbientOptAB eCSearchAmbientOptAB = ECSearchAmbientOptAB.LIZ;
        eCSearchAmbientOptAB.getClass();
        if (ECSearchAmbientOptAB.LIZIZ) {
            FragmentActivity fragmentActivityMl1 = ml1();
            if (fragmentActivityMl1 != null) {
                Integer value = ((SearchIntermediateViewModel) C893080Ytz.LIZIZ(fragmentActivityMl1, true).get(SearchIntermediateViewModel.class)).yl1().getValue();
                if (value != null && value.intValue() == 0) {
                    if (i == 8) {
                        z = true;
                    }
                } else {
                    z = false;
                }
            }
            SearchBackgroundConfig searchBackgroundConfig = this.j;
            if (searchBackgroundConfig != null && (searchHeaderBackgroundConfig3 = searchBackgroundConfig.getSearchHeaderBackgroundConfig()) != null) {
                searchBarType = searchHeaderBackgroundConfig3.getSearchBarType();
            } else {
                searchBarType = 0;
            }
            SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl1 = tl1();
            FrameLayout frameLayout = searchBoxHeaderAmbientHelperTl1.LIZ;
            if (frameLayout != null && (context = frameLayout.getContext()) != null) {
                boolean zLIZ = C0Z8X.LIZ(context);
                if (z) {
                    FrameLayout frameLayout2 = searchBoxHeaderAmbientHelperTl1.LIZ;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(0);
                    }
                    FrameLayout frameLayout3 = searchBoxHeaderAmbientHelperTl1.LIZIZ;
                    if (frameLayout3 != null) {
                        frameLayout3.setVisibility(0);
                    }
                    FrameLayout frameLayout4 = searchBoxHeaderAmbientHelperTl1.LIZJ;
                    if (frameLayout4 != null) {
                        frameLayout4.setVisibility(0);
                    }
                    if (G10()) {
                        TextView textView = searchBoxHeaderAmbientHelperTl1.LJIILJJIL;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
                        }
                        ImageView imageView = searchBoxHeaderAmbientHelperTl1.LJIJJ;
                        if (imageView != null) {
                            imageView.setImageDrawable(searchBoxHeaderAmbientHelperTl1.LJJLI);
                        }
                        searchBoxHeaderAmbientHelperTl1.LJII(new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{searchBoxHeaderAmbientHelperTl1.LJJJIL, searchBoxHeaderAmbientHelperTl1.LJJJJI}));
                        DmtTabLayout dmtTabLayout = searchBoxHeaderAmbientHelperTl1.LJIIZILJ;
                        if (dmtTabLayout != null) {
                            dmtTabLayout.setSelectedTabIndicatorColor(searchBoxHeaderAmbientHelperTl1.LJJJJJ);
                        }
                        if (context instanceof Activity) {
                            ImmersionBar immersionBarWith = ImmersionBar.with((Activity) context);
                            immersionBarWith.statusBarDarkFont(zLIZ);
                            immersionBarWith.init();
                        }
                    } else {
                        TextView textView2 = searchBoxHeaderAmbientHelperTl1.LJIILJJIL;
                        if (textView2 != null) {
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                        }
                        ImageView imageView2 = searchBoxHeaderAmbientHelperTl1.LJIJJ;
                        if (imageView2 != null) {
                            imageView2.setImageDrawable(searchBoxHeaderAmbientHelperTl1.LJJL);
                        }
                        searchBoxHeaderAmbientHelperTl1.LJII(new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{searchBoxHeaderAmbientHelperTl1.LJJJI, searchBoxHeaderAmbientHelperTl1.LJJJJ}));
                        DmtTabLayout dmtTabLayout2 = searchBoxHeaderAmbientHelperTl1.LJIIZILJ;
                        if (dmtTabLayout2 != null) {
                            dmtTabLayout2.setSelectedTabIndicatorColor(searchBoxHeaderAmbientHelperTl1.LJJJJIZL);
                        }
                        if (context instanceof Activity) {
                            ImmersionBar immersionBarWith2 = ImmersionBar.with((Activity) context);
                            immersionBarWith2.statusBarDarkFont(!zLIZ);
                            immersionBarWith2.init();
                        }
                    }
                    CapsuleTextAmbientHelper capsuleTextAmbientHelper = this.f10358m;
                    if (capsuleTextAmbientHelper != null) {
                        SearchBackgroundConfig searchBackgroundConfig2 = this.j;
                        if (searchBackgroundConfig2 != null && (searchHeaderBackgroundConfig2 = searchBackgroundConfig2.getSearchHeaderBackgroundConfig()) != null) {
                            headerContentType = searchHeaderBackgroundConfig2.getHeaderContentType();
                        } else {
                            headerContentType = 0;
                        }
                        SearchBackgroundConfig searchBackgroundConfig3 = this.j;
                        if (searchBackgroundConfig3 != null && (searchHeaderBackgroundConfig = searchBackgroundConfig3.getSearchHeaderBackgroundConfig()) != null) {
                            searchBarType2 = searchHeaderBackgroundConfig.getSearchBarType();
                        } else {
                            searchBarType2 = 0;
                        }
                        capsuleTextAmbientHelper.inAmbient(headerContentType, searchBarType2);
                    }
                    if (searchBarType == 1) {
                        View view = searchBoxHeaderAmbientHelperTl1.LJIILIIL;
                        if (view != null) {
                            view.setBackground(eCSearchAmbientOptAB.getSearchBoxBg(1, null, null));
                        }
                        ImageView imageView3 = searchBoxHeaderAmbientHelperTl1.LJIJI;
                        if (imageView3 != null) {
                            imageView3.setImageDrawable(ECSearchAmbientOptAB.LIZLLL(1, context));
                        }
                        ImageButton imageButton = searchBoxHeaderAmbientHelperTl1.LJIL;
                        if (imageButton != null) {
                            imageButton.setBackground(ECSearchAmbientOptAB.LJ(1, context));
                        }
                        EditText editText = searchBoxHeaderAmbientHelperTl1.LJIIL;
                        if (editText != null) {
                            editText.setTextColor(ECSearchAmbientOptAB.LIZJ(1, context));
                            return;
                        }
                        return;
                    }
                    if (G10()) {
                        View view2 = searchBoxHeaderAmbientHelperTl1.LJIILIIL;
                        if (view2 != null) {
                            view2.setBackground(eCSearchAmbientOptAB.getSearchBoxBg(0, null, null));
                        }
                        ImageView imageView4 = searchBoxHeaderAmbientHelperTl1.LJIJI;
                        if (imageView4 != null) {
                            imageView4.setImageDrawable(ECSearchAmbientOptAB.LIZLLL(0, context));
                        }
                        ImageButton imageButton2 = searchBoxHeaderAmbientHelperTl1.LJIL;
                        if (imageButton2 != null) {
                            imageButton2.setBackground(ECSearchAmbientOptAB.LJ(0, context));
                        }
                        EditText editText2 = searchBoxHeaderAmbientHelperTl1.LJIIL;
                        if (editText2 == null) {
                            return;
                        }
                        editText2.setTextColor(ECSearchAmbientOptAB.LIZJ(0, context));
                        return;
                    }
                    View view3 = searchBoxHeaderAmbientHelperTl1.LJIILIIL;
                    if (view3 != null) {
                        view3.setBackground(eCSearchAmbientOptAB.getNormalSearchBoxBg(null, null));
                    }
                    ImageView imageView5 = searchBoxHeaderAmbientHelperTl1.LJIJI;
                    if (imageView5 != null) {
                        imageView5.setImageDrawable(searchBoxHeaderAmbientHelperTl1.LJJJJLI);
                    }
                    ImageButton imageButton3 = searchBoxHeaderAmbientHelperTl1.LJIL;
                    if (imageButton3 != null) {
                        imageButton3.setBackground(searchBoxHeaderAmbientHelperTl1.LJJJLIIL);
                    }
                    EditText editText3 = searchBoxHeaderAmbientHelperTl1.LJIIL;
                    if (editText3 == null) {
                        return;
                    }
                    editText3.setTextColor(searchBoxHeaderAmbientHelperTl1.LJJIJIIJIL);
                    return;
                }
                if (!eCSearchAmbientOptAB.isSourceScroll(i)) {
                    FrameLayout frameLayout5 = searchBoxHeaderAmbientHelperTl1.LIZIZ;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(8);
                    }
                    FrameLayout frameLayout6 = searchBoxHeaderAmbientHelperTl1.LIZJ;
                    if (frameLayout6 != null) {
                        frameLayout6.setVisibility(8);
                    }
                }
                if (ECSearchAmbientOptAB.LJFF(i)) {
                    return;
                }
                ECSearchHybridService.LIZ.getClass();
                ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
                if (eCSearchHybridServiceLIZ != null) {
                    boolean zLJFF = eCSearchHybridServiceLIZ.LJFF(fragmentActivityMl1);
                    if (fragmentActivityMl1 != null) {
                        TextView textView3 = searchBoxHeaderAmbientHelperTl1.LJIILJJIL;
                        if (textView3 != null) {
                            textView3.setTextColor(eCSearchHybridServiceLIZ.LJIILJJIL(fragmentActivityMl1, zLJFF));
                        }
                        ImageView imageView6 = searchBoxHeaderAmbientHelperTl1.LJIJJ;
                        if (imageView6 != null) {
                            imageView6.setImageDrawable(eCSearchHybridServiceLIZ.LJIILLIIL(fragmentActivityMl1, zLJFF));
                        }
                        eCSearchHybridServiceLIZ.LJIJJ(fragmentActivityMl1, zLJFF);
                    }
                }
                FrameLayout frameLayout7 = searchBoxHeaderAmbientHelperTl1.LIZ;
                if (frameLayout7 != null) {
                    frameLayout7.setVisibility(8);
                }
                View view4 = searchBoxHeaderAmbientHelperTl1.LJIILIIL;
                if (view4 != null) {
                    if (SearchNewDesignEraAB.INSTANCE.enable()) {
                        normalSearchBoxBg = ECSearchAmbientOptAB.LIZIZ(searchBoxHeaderAmbientHelperTl1.LJJZ);
                    } else {
                        normalSearchBoxBg = eCSearchAmbientOptAB.getNormalSearchBoxBg(null, null);
                    }
                    view4.setBackground(normalSearchBoxBg);
                }
                ImageView imageView7 = searchBoxHeaderAmbientHelperTl1.LJIJI;
                if (imageView7 != null) {
                    imageView7.setImageDrawable(searchBoxHeaderAmbientHelperTl1.LJJJJLI);
                }
                ImageButton imageButton4 = searchBoxHeaderAmbientHelperTl1.LJIL;
                if (imageButton4 != null) {
                    imageButton4.setBackground(searchBoxHeaderAmbientHelperTl1.LJJJLIIL);
                }
                EditText editText4 = searchBoxHeaderAmbientHelperTl1.LJIIL;
                if (editText4 != null) {
                    editText4.setTextColor(searchBoxHeaderAmbientHelperTl1.LJJIJIIJIL);
                }
                searchBoxHeaderAmbientHelperTl1.LJII(new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{searchBoxHeaderAmbientHelperTl1.LJJJI, searchBoxHeaderAmbientHelperTl1.LJJJJ}));
                DmtTabLayout dmtTabLayout3 = searchBoxHeaderAmbientHelperTl1.LJIIZILJ;
                if (dmtTabLayout3 != null) {
                    dmtTabLayout3.setSelectedTabIndicatorColor(searchBoxHeaderAmbientHelperTl1.LJJJJIZL);
                }
                CapsuleTextAmbientHelper capsuleTextAmbientHelper2 = this.f10358m;
                if (capsuleTextAmbientHelper2 == null) {
                    return;
                }
                capsuleTextAmbientHelper2.LIZ();
            }
        }
    }

    public static WeakReference nl1(ScrollHeadBgHelper scrollHeadBgHelper, Context context, int i, int i2) {
        boolean z;
        boolean z2 = true;
        if ((i2 & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 4) == 0) {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        scrollHeadBgHelper.getClass();
        C1177600gdn c1177600gdn = new C1177600gdn(new SmartImageView(context));
        c1177600gdn.LIZIZ = i;
        if (z2) {
            scrollHeadBgHelper.gl1(c1177600gdn, z);
        }
        return new WeakReference(c1177600gdn);
    }

    public static void vl1(ScrollHeadBgHelper scrollHeadBgHelper, boolean z, Integer num, int i) {
        Drawable drawable;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iIntValue;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig;
        Integer numValueOf = null;
        if ((i & 2) != 0) {
            num = null;
        }
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl1 = scrollHeadBgHelper.tl1();
        TextView textView = searchBoxHeaderAmbientHelperTl1.LJIILJJIL;
        if (textView != null) {
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = searchBoxHeaderAmbientHelperTl1.LJJIL;
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = searchBoxHeaderAmbientHelperTl1.LJJIJLIJ;
                SearchBackgroundConfig searchBackgroundConfig = scrollHeadBgHelper.j;
                if (searchBackgroundConfig != null && (searchHeaderBackgroundConfig = searchBackgroundConfig.getSearchHeaderBackgroundConfig()) != null) {
                    numValueOf = Integer.valueOf(searchHeaderBackgroundConfig.getHeaderContentType());
                }
                FragmentActivity fragmentActivityMl1 = scrollHeadBgHelper.ml1();
                if (fragmentActivityMl1 != null && numValueOf != null) {
                    if (numValueOf.intValue() == 1) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityMl1, R.color.white);
                    } else if (numValueOf.intValue() == 2) {
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = R.color.__res_0x7f0603d9;
                        }
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityMl1, iIntValue);
                    }
                }
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        TextView textView2 = searchBoxHeaderAmbientHelperTl1.LJIILJJIL;
        if (textView2 != null) {
            if (z) {
                drawable = searchBoxHeaderAmbientHelperTl1.LJJLIIIJJI;
            } else {
                drawable = searchBoxHeaderAmbientHelperTl1.LJJLIIIJILLIZJL;
            }
            textView2.setBackground(drawable);
        }
    }
}

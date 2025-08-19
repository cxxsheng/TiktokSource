package com.ss.android.ugc.aweme.sidebar.component.more;

import X.C0XE7;
import X.C0XFV;
import X.C0XFX;
import X.C0XFY;
import X.C0XHP;
import X.C0XJU;
import X.C0XRZ;
import X.C1072340du1;
import X.C1BQX;
import X.C512260JwD;
import X.C827060WPt;
import X.C827070WPu;
import X.C827090WPw;
import X.C828990WXe;
import X.C829490WZc;
import X.C829660WZt;
import X.C849800XFf;
import X.C849830XFi;
import X.C849850XFk;
import X.C849860XFl;
import X.C849890XFo;
import X.C849930XFs;
import X.C852230XOo;
import X.InterfaceC828980WXd;
import X.InterfaceC829820Wa9;
import X.InterfaceC849650XEq;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.collection.RenamedArrayMap;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView;
import com.ss.android.ugc.aweme.sidebar.api.SideBarDataExecutor;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS89S1300000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class CombineCellComponent extends C827070WPu implements C0XRZ {
    public final Map<List<String>, InterfaceC849650XEq<C829490WZc>> A;
    public final Map<List<String>, List<InterfaceC849650XEq<C829490WZc>>> B;
    public final Map<List<String>, Boolean> C;
    public final List<Pair<InterfaceC849650XEq<C829490WZc>, ViewGroup>> D;
    public final Map<String, ViewGroup> E;
    public final Set<String> F;
    public final List<String> G;
    public final Set<String> H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12676J;
    public ViewGroup K;
    public ViewGroup L;
    public SideBarNestedScrollView M;
    public LinearLayout N;

    /* renamed from: O, reason: collision with root package name */
    public ViewGroup f12677O;
    public ViewGroup P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public String V;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final int f12678X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f12679Y;

    /* renamed from: t, reason: collision with root package name */
    public final Object f12680t;
    public final C0XFX u;
    public HomeSideBarContainerViewModel v;
    public final Map<List<String>, C0XFY> w;
    public final Map<C827090WPw, Boolean> x;
    public final Map<C827090WPw, Boolean> y;
    public final Map<String, List<String>> z;

    public static String LJJJJZI() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            return "homepage_home";
        }
        return strCurrentShowTab;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void onDestroy() {
        this.u.LJIIIZ();
        this.u.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
        this.U = false;
        C827090WPw c827090WPwLJJL = LJJL();
        if (c827090WPwLJJL != null) {
            this.u.LJI(c827090WPwLJJL);
        }
        this.S = false;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.v;
        if (homeSideBarContainerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            homeSideBarContainerViewModel = null;
        }
        homeSideBarContainerViewModel.u.observe(this, new C512260JwD(new ALambdaS904S0100000_20(this, 316)));
    }

    @Override // X.C0XRZ
    public final void LJIIL() {
        C0XFV c0xfv;
        BaseSideBarCellComponent baseSideBarCellComponentLJL;
        C849800XFf c849800XFf;
        C827090WPw c827090WPwLJJL = LJJL();
        if (c827090WPwLJJL != null) {
            LJJJJLL(c827090WPwLJJL);
        }
        if (this.V.length() > 0 && !this.f12676J) {
            InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
            if ((interfaceC829820Wa9LJJIII instanceof C0XFV) && (c0xfv = (C0XFV) interfaceC829820Wa9LJJIII) != null && (baseSideBarCellComponentLJL = c0xfv.LJL(this.V)) != null && (c849800XFf = baseSideBarCellComponentLJL.f) != null) {
                c849800XFf.LIZIZ();
            }
        }
    }

    @Override // X.C827070WPu, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        boolean z;
        Map<List<String>, Map<String, Object>> map = this.a.LJI;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        boolean z3 = !this.a.LJ.isEmpty();
        this.I = z2;
        if (!z2 && !z3) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        C827090WPw c827090WPwLJJL = LJJL();
        if (c827090WPwLJJL != null) {
            if (!this.T) {
                C1BQX.LIZIZ.LJIIIIZZ("CombineCellComponent", "onComponentShow, but sideBarOpening is false");
                LJJLIIIJILLIZJL(c827090WPwLJJL, new ALambdaS545S0200000_20(this, c827090WPwLJJL, 94));
            } else if (LJJLIIIJ(c827090WPwLJJL)) {
                this.U = false;
                this.u.LJIIIIZZ(c827090WPwLJJL);
            } else {
                this.U = true;
            }
        }
        this.S = true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        this.u.LJII();
        LinearLayout linearLayout = this.N;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        if (this.f12676J) {
            ViewGroup viewGroup = this.L;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.K;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
        }
        this.f12676J = false;
        ViewGroup viewGroup3 = this.P;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        this.T = false;
        List<String> list = (List) ((LinkedHashMap) this.z).get(LJJJJZI());
        if (list == null) {
            list = BaseSideBarCellComponent.o;
        }
        LJJJJL(new C827090WPw(list, false));
        SideBarNestedScrollView sideBarNestedScrollView = this.M;
        if (sideBarNestedScrollView != null) {
            sideBarNestedScrollView.scrollTo(0, 0);
        }
        this.u.LJIIJ(new C827090WPw(list, false));
        this.u.LJIIJ(new C827090WPw(list, true));
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        this.T = true;
        List<String> list = (List) ((LinkedHashMap) this.z).get(LJJJJZI());
        if (list == null) {
            list = BaseSideBarCellComponent.o;
        }
        if (this.f12676J) {
            C1BQX.LIZIZ.LIZ("CombineCellComponent", "onSideBarOpen, but currentInMorePage is true");
            LJJJJL(new C827090WPw(list, false));
        }
        LJJLIIIJILLIZJL(new C827090WPw(list, false), new ALambdaS545S0200000_20(this, (CombineCellComponent) list, (List<String>) 96));
    }

    public final List<String> LJJJLZIJ() {
        if (this.I) {
            List<String> list = (List) ((LinkedHashMap) this.z).get(LJJJJZI());
            if (list == null) {
                return (List) ((LinkedHashMap) this.z).get("homepage_home");
            }
            return list;
        }
        return BaseSideBarCellComponent.o;
    }

    public final C827090WPw LJJL() {
        if (this.I) {
            List list = (List) ((LinkedHashMap) this.z).get(LJJJJZI());
            if (list == null) {
                return null;
            }
            if (this.f12676J) {
                return new C827090WPw(list, true);
            }
            return new C827090WPw(list, false);
        }
        if (this.f12676J) {
            return new C827090WPw(BaseSideBarCellComponent.o, true);
        }
        return new C827090WPw(BaseSideBarCellComponent.o, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        Set<List<String>> setKeySet;
        if (this.I) {
            Map<List<String>, Map<String, Object>> map = this.a.LJI;
            if (map != null && (setKeySet = map.keySet()) != null) {
                Iterator<T> it = setKeySet.iterator();
                while (it.hasNext()) {
                    List list = (List) it.next();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        this.z.put(it2.next(), list);
                    }
                }
            }
        } else {
            Map<String, List<String>> map2 = this.z;
            List<String> list2 = BaseSideBarCellComponent.o;
            map2.put("all", list2);
            this.z.put("homepage_home", list2);
            this.z.put("homepage_notification", list2);
            this.z.put("homepage_profile", list2);
        }
        if (this.I) {
            Map<List<String>, Map<String, Object>> map3 = this.a.LJI;
            if (map3 != null) {
                for (final Map.Entry<List<String>, Map<String, Object>> entry : map3.entrySet()) {
                    if (((LinkedHashMap) this.w).get(entry.getKey()) == null) {
                        SideBarDataExecutor.LIZ(new Runnable() { // from class: X.0K3z
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJJLIIIJJIZ(entry.getKey());
                            }
                        });
                    }
                }
            }
        } else if (((LinkedHashMap) this.w).get(BaseSideBarCellComponent.o) == null) {
            SideBarDataExecutor.LIZ(new Runnable() { // from class: X.0XFb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CombineCellComponent combineCellComponent = this.a;
                    List<String> list3 = BaseSideBarCellComponent.o;
                    combineCellComponent.LJJLIIIJJIZ(BaseSideBarCellComponent.o);
                }
            });
        }
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            this.v = (HomeSideBarContainerViewModel) ViewModelProviders.of(activity).get(HomeSideBarContainerViewModel.class);
        }
    }

    public final void LJJLIIIIJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        ViewStub viewStub;
        ViewGroup viewGroup;
        if (this.Q) {
            return;
        }
        ConstraintLayout constraintLayout = null;
        if (this.P == null) {
            ViewGroup viewGroup2 = this.L;
            if (viewGroup2 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.av__res_0x7f0a0a11)) != null) {
                this.P = viewGroup;
            } else {
                ViewGroup viewGroup3 = this.L;
                if (viewGroup3 != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._4q3_res_0x7f0ac757)) != null) {
                    viewStub.setLayoutResource(R.layout.__res_0x7f0d15a9);
                    View viewInflate = viewStub.inflate();
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                    this.P = (ViewGroup) viewInflate;
                }
            }
        }
        ViewGroup viewGroup4 = this.P;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, new ConstraintLayout.LayoutParams(-1, -2));
        }
        ViewGroup viewGroup5 = this.P;
        if (viewGroup5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.j77);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (this.a.LIZIZ) {
            i = -15329770;
        } else {
            i = -460552;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{i, 0}));
        }
        ViewGroup viewGroup6 = this.P;
        if (viewGroup6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.bj3)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C849830XFi.LJI(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C849830XFi.LJI(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams);
            Context contextRequireContext = this.a.LIZ.requireContext();
            if (this.a.LIZIZ) {
                i2 = R.drawable.__res_0x7f0824bb;
            } else {
                i2 = R.drawable.__res_0x7f0824bc;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(ContextCompat.getDrawable(contextRequireContext, i2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS57S0100000_20(this, 166));
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.bj2);
        } else {
            textView = null;
        }
        C849930XFs.LIZ.LIZ(textView, C849930XFs.LJIIIZ().LIZ().LIZIZ());
        ViewGroup viewGroup7 = this.P;
        ViewGroup viewGroup8 = this.L;
        if (viewGroup8 instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) viewGroup8;
        }
        if (viewGroup7 != null && constraintLayout != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.connect(viewGroup7.getId(), 4, constraintLayout.getId(), 4);
            constraintSet.applyTo(constraintLayout);
        }
        this.Q = true;
    }

    @Override // X.C0XRZ
    public final BaseSideBarCellComponent LIZLLL(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return this.u.LIZIZ(businessId);
    }

    public final boolean LJJLIIIJ(C827090WPw c827090WPw) {
        Boolean bool = (Boolean) ((LinkedHashMap) this.y).get(c827090WPw);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.C0XRZ
    public final void LLLIZZ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        List<String> listLJJJLZIJ = LJJJLZIJ();
        if (listLJJJLZIJ != null) {
            LJJJLIIL(new C827090WPw(listLJJJLZIJ, false), new ALambdaS89S1300000_20(this, (CombineCellComponent) listLJJJLZIJ, listLJJJLZIJ, (List<String>) businessId, (String) 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(java.util.List<java.lang.String> r7) {
        /*
            r6 = this;
            java.util.List r5 = r6.LJJJZ(r7)
            java.util.Set<java.lang.String> r0 = r6.H
            java.util.Iterator r4 = r0.iterator()
        La:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r3 = r4.next()
            java.util.Iterator r2 = r5.iterator()
        L18:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r1 = r2.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L18
            if (r1 != 0) goto La
        L2a:
            r0 = 1
        L2b:
            r6.LJJLIIIJLLLLLLLZ(r7, r0)
            return
        L2f:
            r0 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent.LJJJJLI(java.util.List):void");
    }

    public final C829660WZt LJJJJZ(boolean z) {
        int i;
        C829660WZt c829660WZtLIZ = C0XE7.LIZ(this.a);
        c829660WZtLIZ.n = true;
        C1072340du1.LIZ(c829660WZtLIZ, 0);
        if (z) {
            Context contextRequireContext = this.a.LIZ.requireContext();
            if (this.a.LIZIZ) {
                i = R.drawable.__res_0x7f0824bb;
            } else {
                i = R.drawable.__res_0x7f0824bc;
            }
            c829660WZtLIZ.setBackground(ContextCompat.getDrawable(contextRequireContext, i));
        }
        return c829660WZtLIZ;
    }

    public final void LJJJJLL(C827090WPw position) {
        int iIntValue;
        C0XFX c0xfx = this.u;
        c0xfx.getClass();
        Intrinsics.checkNotNullParameter(position, "position");
        Integer num = (Integer) ((LinkedHashMap) c0xfx.f).get(position);
        if (num != null && (iIntValue = num.intValue()) >= 1 && iIntValue < 5) {
            c0xfx.b.lock();
            try {
                Set<BaseSideBarCellComponent> setLJFF = c0xfx.LJFF(position);
                if (setLJFF != null) {
                    Iterator<T> it = setLJFF.iterator();
                    while (it.hasNext()) {
                        C849800XFf c849800XFf = ((BaseSideBarCellComponent) it.next()).f;
                        if (c849800XFf != null) {
                            c849800XFf.LIZIZ();
                        }
                    }
                }
            } finally {
                c0xfx.b.unlock();
            }
        }
    }

    public final List<C849850XFk> LJJJLL(List<C849850XFk> list) {
        List mutableList;
        ArrayList arrayList = new ArrayList();
        for (C849850XFk c849850XFk : list) {
            List<C0XHP> listLIZJ = c849850XFk.LIZJ();
            if (listLIZJ != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listLIZJ) {
                    List<String> list2 = this.G;
                    String strLIZIZ = ((C0XHP) obj).LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    if (!((ArrayList) list2).contains(strLIZIZ)) {
                        arrayList2.add(obj);
                    }
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            } else {
                mutableList = null;
            }
            C849850XFk c849850XFkLIZ = C849850XFk.LIZ(c849850XFk, mutableList);
            List<C0XHP> listLIZJ2 = c849850XFkLIZ.LIZJ();
            if (listLIZJ2 != null && !listLIZJ2.isEmpty()) {
                arrayList.add(c849850XFkLIZ);
            }
        }
        return arrayList;
    }

    public final List<String> LJJJZ(List<String> list) {
        List<C849850XFk> listLIZJ;
        ArrayList arrayList = new ArrayList();
        C0XFY c0xfy = (C0XFY) ((LinkedHashMap) this.w).get(list);
        if (c0xfy != null && (listLIZJ = c0xfy.LIZJ()) != null) {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                List<C0XHP> listLIZJ2 = ((C849850XFk) it.next()).LIZJ();
                if (listLIZJ2 != null) {
                    Iterator<T> it2 = listLIZJ2.iterator();
                    while (it2.hasNext()) {
                        String strLIZIZ = ((C0XHP) it2.next()).LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        arrayList.add(strLIZIZ);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        r4.remove();
        r6.u.LIZIZ(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJI(java.util.List<java.lang.String> r7) {
        /*
            r6 = this;
            boolean r0 = r6.f12676J
            if (r0 != 0) goto L14
            X.0WPw r2 = new X.0WPw
            r0 = 1
            r2.<init>(r7, r0)
            kotlin.jvm.internal.ALambdaS545S0200000_20 r1 = new kotlin.jvm.internal.ALambdaS545S0200000_20
            r0 = 91
            r1.<init>(r6, r2, r0)
            r6.LJJLIIIJILLIZJL(r2, r1)
        L14:
            java.util.List r5 = r6.LJJJZ(r7)
            java.util.Set<java.lang.String> r0 = r6.H
            java.util.Iterator r4 = r0.iterator()
        L1e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r3 = r4.next()
            java.lang.String r3 = (java.lang.String) r3
            r0 = r5
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L31:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r1 = r2.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L31
            if (r1 != 0) goto L1e
        L43:
            r4.remove()
            X.0XFX r0 = r6.u
            r0.LIZIZ(r3)
            goto L1e
        L4c:
            r0 = 0
            r6.LJJLIIIJLLLLLLLZ(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent.LJJLIIIJJI(java.util.List):void");
    }

    public final void LJJLIIIJJIZ(List<String> list) {
        Map<String, Object> map;
        if (Intrinsics.areEqual(list, BaseSideBarCellComponent.o)) {
            map = this.a.LJ;
        } else {
            Map<List<String>, Map<String, Object>> map2 = this.a.LJI;
            if (map2 != null) {
                map = map2.get(list);
            } else {
                return;
            }
        }
        if (map != null) {
            try {
                C0XFY c0xfy = (C0XFY) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(map), C0XFY.class);
                if (c0xfy != null) {
                    if (c0xfy.LIZJ() != null) {
                        this.w.put(list, c0xfy);
                    } else if (c0xfy != null && c0xfy.LIZIZ() != null) {
                        this.w.put(list, C0XFY.LIZ(c0xfy, CollectionsKt__CollectionsJVMKt.listOf(c0xfy.LIZIZ())));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.mor.com188", "rea1pad", "java/lang/Exception", ProfileManager.VERSION);
                C1BQX.LIZIZ.LIZ("CombineCellComponent", "error: " + e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineCellComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.f12680t = new Object();
        this.u = new C0XFX();
        this.w = new LinkedHashMap();
        this.x = new LinkedHashMap();
        this.y = new LinkedHashMap();
        this.z = new LinkedHashMap();
        this.A = new LinkedHashMap();
        this.B = new LinkedHashMap();
        this.C = new LinkedHashMap();
        this.D = new ArrayList();
        this.E = new LinkedHashMap();
        this.F = new LinkedHashSet();
        this.G = new ArrayList();
        this.H = new LinkedHashSet();
        this.V = "";
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(sContext, 755));
        this.f12678X = 3;
        this.f12679Y = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 754));
    }

    public final void LJJJJL(final C827090WPw c827090WPw) {
        List<String> listLJJJLZIJ;
        List<String> listLJJJLZIJ2;
        boolean z = this.f12676J;
        boolean z2 = c827090WPw.LIZIZ;
        if (z == z2) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changePage, already in ");
            sb.append(c827090WPw.LIZIZ);
            c1bqx.LIZLLL("CombineCellComponent", StringBuilderCache.release(sb));
            return;
        }
        if (z2) {
            InterfaceC849650XEq interfaceC849650XEq = (InterfaceC849650XEq) ((LinkedHashMap) this.A).get(c827090WPw.LIZ);
            if (interfaceC849650XEq != null && interfaceC849650XEq.LJLLJ()) {
                LJJLIIIIJ();
                ViewGroup viewGroup = this.P;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = this.f12677O;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                SideBarNestedScrollView sideBarNestedScrollView = this.M;
                if (sideBarNestedScrollView != null) {
                    IMExtKt.setBottomMargin(sideBarNestedScrollView, DuxUnitExtensionKt.dp2px(65));
                }
            } else {
                ViewGroup viewGroup3 = this.P;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
                ViewGroup viewGroup4 = this.f12677O;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                }
                SideBarNestedScrollView sideBarNestedScrollView2 = this.M;
                if (sideBarNestedScrollView2 != null) {
                    IMExtKt.setBottomMargin(sideBarNestedScrollView2, (int) DuxUnitExtensionKt.dp2px(75.5f));
                }
            }
            ViewGroup viewGroup5 = this.L;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(0);
            }
            ViewGroup viewGroup6 = this.K;
            if (viewGroup6 != null) {
                viewGroup6.setVisibility(8);
            }
            this.f12676J = true;
            if (this.S && (listLJJJLZIJ2 = LJJJLZIJ()) != null) {
                this.u.LJI(new C827090WPw(listLJJJLZIJ2, false));
                this.u.LJIIIIZZ(new C827090WPw(listLJJJLZIJ2, true));
            }
            C1BQX.LIZIZ.LIZLLL("CombineCellComponent", "changePage success, to = more");
        } else {
            ViewGroup viewGroup7 = this.L;
            if (viewGroup7 != null) {
                viewGroup7.setVisibility(8);
            }
            ViewGroup viewGroup8 = this.K;
            if (viewGroup8 != null) {
                viewGroup8.setVisibility(0);
            }
            this.f12676J = false;
            if (this.S && (listLJJJLZIJ = LJJJLZIJ()) != null) {
                this.u.LJI(new C827090WPw(listLJJJLZIJ, true));
                this.u.LJIIIIZZ(new C827090WPw(listLJJJLZIJ, false));
            }
            C1BQX.LIZIZ.LIZLLL("CombineCellComponent", "changePage success, to = main");
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.v;
        if (homeSideBarContainerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            homeSideBarContainerViewModel = null;
        }
        homeSideBarContainerViewModel.f12686t.setValue(Boolean.valueOf(c827090WPw.LIZIZ));
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XFc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJJJLL(c827090WPw);
            }
        });
    }

    public final void LJJLIIIJILLIZJL(final C827090WPw c827090WPw, final Function0<Unit> function0) {
        if (LJJLIIIJ(c827090WPw)) {
            function0.invoke();
        } else {
            LJJJLIIL(c827090WPw, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent$loadView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:380:0x0904  */
                /* JADX WARN: Removed duplicated region for block: B:383:0x0909  */
                /* JADX WARN: Removed duplicated region for block: B:385:0x0923  */
                /* JADX WARN: Removed duplicated region for block: B:386:0x0925  */
                /* JADX WARN: Removed duplicated region for block: B:388:0x092a  */
                /* JADX WARN: Type inference failed for: r1v2, types: [com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent, com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object] */
                /* JADX WARN: Type inference failed for: r9v1 */
                /* JADX WARN: Type inference failed for: r9v10, types: [X.0WXd, X.0XEq, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object, java.util.ArrayList] */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 2445
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent$loadView$1.invoke():java.lang.Object");
                }
            });
        }
    }

    @Override // X.C827070WPu, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        View viewLJJJJZ;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.getInt("bottom_button_style", 0) == 1) {
            viewLJJJJZ = new C828990WXe(this.a);
        } else {
            viewLJJJJZ = LJJJJZ(false);
        }
        this.A.put(BaseSideBarCellComponent.o, viewLJJJJZ);
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        return viewLJJJJZ;
    }

    public final void LJJJLIIL(final C827090WPw position, Function0<Unit> function0) {
        C0XFX c0xfx = this.u;
        c0xfx.getClass();
        Intrinsics.checkNotNullParameter(position, "position");
        Integer num = (Integer) ((LinkedHashMap) c0xfx.f).get(position);
        if (num != null && num.intValue() >= 1) {
            function0.invoke();
        } else {
            final ALambdaS243S0300000_20 aLambdaS243S0300000_20 = new ALambdaS243S0300000_20(this, (CombineCellComponent) position, (C827090WPw) function0, (Function0<Unit>) 21);
            SideBarDataExecutor.LIZ(new Runnable() { // from class: X.0XFZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<C849850XFk> listLIZJ;
                    C0XPC c0xpcLIZLLL;
                    if (((LinkedHashMap) this.a.w).get(position.LIZ) == null) {
                        this.a.LJJLIIIJJIZ(position.LIZ);
                    }
                    C827090WPw c827090WPw = position;
                    if (c827090WPw.LIZIZ) {
                        C0XFY c0xfy = (C0XFY) ((LinkedHashMap) this.a.w).get(c827090WPw.LIZ);
                        if (c0xfy != null && (c0xpcLIZLLL = c0xfy.LIZLLL()) != null) {
                            listLIZJ = c0xpcLIZLLL.LJI();
                        } else {
                            return;
                        }
                    } else {
                        C0XFY c0xfy2 = (C0XFY) ((LinkedHashMap) this.a.w).get(c827090WPw.LIZ);
                        if (c0xfy2 == null) {
                            return;
                        } else {
                            listLIZJ = c0xfy2.LIZJ();
                        }
                    }
                    if (listLIZJ != null) {
                        CombineCellComponent combineCellComponent = this.a;
                        C827090WPw c827090WPw2 = position;
                        final Function1<Boolean, Unit> function1 = aLambdaS243S0300000_20;
                        Boolean bool = (Boolean) ((LinkedHashMap) combineCellComponent.x).get(c827090WPw2);
                        final boolean z = false;
                        if (bool == null || !bool.booleanValue()) {
                            synchronized (combineCellComponent.f12680t) {
                                Boolean bool2 = (Boolean) ((LinkedHashMap) combineCellComponent.x).get(c827090WPw2);
                                if (bool2 == null || !bool2.booleanValue()) {
                                    combineCellComponent.LJJLI(c827090WPw2, listLIZJ);
                                    combineCellComponent.x.put(c827090WPw2, Boolean.TRUE);
                                    z = true;
                                }
                            }
                        }
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.01UA
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function1<Boolean, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(Boolean.valueOf(z));
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJLIIIJLLLLLLLZ(List<String> list, boolean z) {
        int i;
        InterfaceC849650XEq interfaceC849650XEq = (InterfaceC849650XEq) ((LinkedHashMap) this.A).get(list);
        if (interfaceC849650XEq == null) {
            return;
        }
        View viewLJJLIIIJLJLI = interfaceC849650XEq.LJJLIIIJLJLI("key_button_more");
        if (viewLJJLIIIJLJLI instanceof InterfaceC828980WXd) {
            ((InterfaceC828980WXd) viewLJJLIIIJLJLI).updateDotTip(z);
            return;
        }
        if (viewLJJLIIIJLJLI != 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLIIIJLJLI, R.id.gax);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return;
            }
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
            return;
        }
        interfaceC849650XEq.updateDotTip(z);
    }

    public final void LJJLI(C827090WPw position, List<C849850XFk> list) {
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.v;
        if (homeSideBarContainerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            homeSideBarContainerViewModel = null;
        }
        boolean zKl1 = homeSideBarContainerViewModel.kl1();
        for (C849850XFk c849850XFk : list) {
            List<C0XHP> listLIZJ = c849850XFk.LIZJ();
            if (listLIZJ != null) {
                for (C0XHP c0xhp : listLIZJ) {
                    if (!CollectionsKt___CollectionsKt.contains(this.G, c0xhp.LIZIZ())) {
                        RenamedArrayMap<String, Class<? extends BaseSideBarEntranceComponent>> renamedArrayMap = C852230XOo.LIZ;
                        String strLIZJ = c0xhp.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        Class clsLIZ = C852230XOo.LIZ(strLIZJ);
                        if (clsLIZ == null) {
                            List<String> list2 = this.G;
                            String strLIZIZ = c0xhp.LIZIZ();
                            if (strLIZIZ == null) {
                                strLIZIZ = "";
                            }
                            ((ArrayList) list2).add(strLIZIZ);
                        } else {
                            C0XFX c0xfx = this.u;
                            String strLIZIZ2 = c0xhp.LIZIZ();
                            if (strLIZIZ2 == null) {
                                strLIZIZ2 = "";
                            }
                            BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = c0xfx.LIZIZ(strLIZIZ2);
                            if (baseSideBarCellComponentLIZIZ != null) {
                                C0XFX c0xfx2 = this.u;
                                c0xfx2.getClass();
                                Intrinsics.checkNotNullParameter(position, "position");
                                c0xfx2.c.lock();
                                try {
                                    if (((LinkedHashMap) c0xfx2.e).get(position.LIZ) == null) {
                                        c0xfx2.e.put(position.LIZ, new Pair<>(new LinkedHashSet(), new LinkedHashSet()));
                                    }
                                    Set<BaseSideBarCellComponent> setLJFF = c0xfx2.LJFF(position);
                                    if (setLJFF != null) {
                                        setLJFF.add(baseSideBarCellComponentLIZIZ);
                                    }
                                    c0xfx2.c.unlock();
                                    Map<List<String>, Map<String, Object>> map = baseSideBarCellComponentLIZIZ.a.LJI;
                                    if (map != null) {
                                        map.put(position.LIZ, c0xhp.LIZ());
                                    }
                                    Map<Pair<List<String>, String>, Pair<String, String>> map2 = C849890XFo.LIZ;
                                    String strLIZIZ3 = c0xhp.LIZIZ();
                                    if (strLIZIZ3 == null) {
                                        strLIZIZ3 = "";
                                    }
                                    List<String> list3 = position.LIZ;
                                    String strLIZLLL = c849850XFk.LIZLLL();
                                    if (strLIZLLL == null) {
                                        strLIZLLL = "";
                                    }
                                    String strLJ = c849850XFk.LJ();
                                    if (strLJ == null) {
                                        strLJ = "";
                                    }
                                    C849890XFo.LIZ(strLIZIZ3, strLIZLLL, strLJ, list3);
                                } catch (Throwable th) {
                                    c0xfx2.c.unlock();
                                    throw th;
                                }
                            } else {
                                Fragment fragment = this.a.LIZ;
                                String strLIZIZ4 = c0xhp.LIZIZ();
                                if (strLIZIZ4 == null) {
                                    strLIZIZ4 = "";
                                }
                                String strLIZJ2 = c0xhp.LIZJ();
                                if (strLIZJ2 == null) {
                                    strLIZJ2 = "";
                                }
                                Map<String, Object> mapLIZ = c0xhp.LIZ();
                                if (mapLIZ == null) {
                                    mapLIZ = new LinkedHashMap<>();
                                }
                                try {
                                    BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) clsLIZ.getConstructor(C849860XFl.class).newInstance(new C849860XFl(fragment, zKl1, strLIZIZ4, strLIZJ2, mapLIZ, true, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(position.LIZ, c0xhp.LIZ()))));
                                    baseSideBarCellComponent.getClass();
                                    baseSideBarCellComponent.n = c849850XFk;
                                    if (baseSideBarCellComponent.LJIJJ()) {
                                        C0XFX c0xfx3 = this.u;
                                        String strLIZIZ5 = c0xhp.LIZIZ();
                                        if (strLIZIZ5 == null) {
                                            strLIZIZ5 = "";
                                        }
                                        Intrinsics.checkNotNull(baseSideBarCellComponent);
                                        c0xfx3.LJ(strLIZIZ5, baseSideBarCellComponent, position);
                                        if (c0xhp.LJ()) {
                                            HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = this.v;
                                            if (homeSideBarContainerViewModel2 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                                                homeSideBarContainerViewModel2 = null;
                                            }
                                            CopyOnWriteArrayList<String> copyOnWriteArrayList = homeSideBarContainerViewModel2.h;
                                            String strLIZIZ6 = c0xhp.LIZIZ();
                                            if (strLIZIZ6 == null) {
                                                strLIZIZ6 = "";
                                            }
                                            copyOnWriteArrayList.add(strLIZIZ6);
                                        }
                                        if (Intrinsics.areEqual(position.LIZ, BaseSideBarCellComponent.o)) {
                                            Map<Pair<List<String>, String>, Pair<String, String>> map3 = C849890XFo.LIZ;
                                            String strLIZIZ7 = c0xhp.LIZIZ();
                                            if (strLIZIZ7 == null) {
                                                strLIZIZ7 = "";
                                            }
                                            String strLIZLLL2 = c849850XFk.LIZLLL();
                                            if (strLIZLLL2 == null) {
                                                strLIZLLL2 = "";
                                            }
                                            String strLJ2 = c849850XFk.LJ();
                                            if (strLJ2 == null) {
                                                strLJ2 = "";
                                            }
                                            C849890XFo.LIZIZ(strLIZIZ7, strLIZLLL2, strLJ2);
                                        } else {
                                            Map<Pair<List<String>, String>, Pair<String, String>> map4 = C849890XFo.LIZ;
                                            String strLIZIZ8 = c0xhp.LIZIZ();
                                            if (strLIZIZ8 == null) {
                                                strLIZIZ8 = "";
                                            }
                                            List<String> list4 = position.LIZ;
                                            String strLIZLLL3 = c849850XFk.LIZLLL();
                                            if (strLIZLLL3 == null) {
                                                strLIZLLL3 = "";
                                            }
                                            String strLJ3 = c849850XFk.LJ();
                                            if (strLJ3 == null) {
                                                strLJ3 = "";
                                            }
                                            C849890XFo.LIZ(strLIZIZ8, strLIZLLL3, strLJ3, list4);
                                        }
                                        Set<String> set = this.F;
                                        String strLIZIZ9 = c0xhp.LIZIZ();
                                        if (strLIZIZ9 == null) {
                                            strLIZIZ9 = "";
                                        }
                                        set.add(strLIZIZ9);
                                    } else {
                                        List<String> list5 = this.G;
                                        String strLIZIZ10 = c0xhp.LIZIZ();
                                        if (strLIZIZ10 == null) {
                                            strLIZIZ10 = "";
                                        }
                                        ((ArrayList) list5).add(strLIZIZ10);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.mor.com188", "inmod2com2", "java/lang/Exception", ProfileManager.VERSION);
                                    C1BQX c1bqx = C1BQX.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("initComponents() e: ");
                                    sb.append(e);
                                    c1bqx.LIZ("CombineCellComponent", StringBuilderCache.release(sb));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C827070WPu, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJ(ViewGroup viewGroup, Bundle bundle, Map<String, ? extends Object> map) {
        C829660WZt c829660WZtLJJJJZ;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        final List<String> stringArrayList = bundle.getStringArrayList("module_support_tabs");
        if (stringArrayList == null) {
            stringArrayList = CollectionsKt__CollectionsJVMKt.listOf("homepage_home");
        }
        String string = bundle.getString("module_ui_type", "");
        if (bundle.getInt("bottom_button_style", 0) == 1) {
            C828990WXe c828990WXe = new C828990WXe(this.a);
            c828990WXe.setScrollStateChangedListener(new C0XJU() { // from class: X.0XFa
                @Override // X.C0XJU
                public final void onStateChanged(int i) {
                    if (i == 2) {
                        this.LIZ.LJJJJLL(new C827090WPw(stringArrayList, false));
                    }
                }
            });
            c829660WZtLJJJJZ = c828990WXe;
        } else {
            c829660WZtLJJJJZ = LJJJJZ(false);
        }
        this.A.put(stringArrayList, c829660WZtLJJJJZ);
        if (this.p == null) {
            this.p = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(stringArrayList);
        List<C827060WPt<C829490WZc>> list = this.p;
        if (list != null) {
            list.add(new C827060WPt<>(arrayList, string, c829660WZtLJJJJZ, map, c829660WZtLJJJJZ));
        }
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        return c829660WZtLJJJJZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0111 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJL(X.C849850XFk r15, X.InterfaceC849650XEq<X.C829490WZc> r16, java.util.List<java.lang.String> r17) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent.LJJLIIIJL(X.0XFk, X.0XEq, java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00a6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJLJLI(X.C849850XFk r10, X.InterfaceC849650XEq<X.C829490WZc> r11, java.util.List<java.lang.String> r12) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent.LJJLIIIJLJLI(X.0XFk, X.0XEq, java.util.List):void");
    }
}

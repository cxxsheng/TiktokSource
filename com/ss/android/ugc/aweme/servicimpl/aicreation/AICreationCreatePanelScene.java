package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.AbstractC2260801DUd;
import X.C0GV2;
import X.C0GV9;
import X.C1426305bO;
import X.C2288981Ebt;
import X.C421100GWj;
import X.C421110GWk;
import X.C421170GWq;
import X.C421210GWu;
import X.C421380GXl;
import X.C706770RhA;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS22S0200000_9;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.layout.WrapLineFlowLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.bean.AICreationArtStyleKeywordType;
import com.ss.android.ugc.aweme.property.AICreationSingleCustomKeywordLengthLimitation;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene;
import com.ss.android.ugc.aweme.views.RoundShadowLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class AICreationCreatePanelScene extends UIScene<C0GV9, C0GV2> {
    public static final int q = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int r = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int s = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    /* renamed from: t, reason: collision with root package name */
    public static final int f12228t = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public ViewGroup a;
    public RecyclerView b;
    public C421380GXl c;
    public WrapLineFlowLayout d;
    public LinearLayoutManager e;
    public DmtStatusView f;
    public ViewGroup g;
    public RoundShadowLayout h;
    public ViewPagerBottomSheetBehavior<?> i;
    public ViewGroup j;
    public ImageView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12229m = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 406));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 103));
    public boolean o = true;
    public final boolean p = true;

    public final void LLJJIJIL() {
        C421100GWj c421100GWj;
        AICreationArtStyleKeywordType aICreationArtStyleKeywordType;
        boolean z;
        C421110GWk keyword;
        WrapLineFlowLayout wrapLineFlowLayout = this.d;
        if (wrapLineFlowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
            wrapLineFlowLayout = null;
        }
        Iterable c421210GWu = new C421210GWu(wrapLineFlowLayout);
        if ((c421210GWu instanceof Collection) && ((Collection) c421210GWu).isEmpty()) {
            z = false;
        } else {
            Iterator<View> it = c421210GWu.iterator();
            while (true) {
                C421170GWq c421170GWq = (C421170GWq) it;
                if (!c421170GWq.hasNext()) {
                    break;
                }
                View view = (View) c421170GWq.next();
                if (view instanceof C421100GWj) {
                    c421100GWj = (C421100GWj) view;
                    if (c421100GWj != null && (keyword = c421100GWj.getKeyword()) != null) {
                        aICreationArtStyleKeywordType = keyword.LIZ;
                    }
                    z = true;
                    if (aICreationArtStyleKeywordType != AICreationArtStyleKeywordType.CUSTOMIZED && c421100GWj.a) {
                        break;
                    }
                } else {
                    c421100GWj = null;
                }
                aICreationArtStyleKeywordType = null;
                z = true;
                if (aICreationArtStyleKeywordType != AICreationArtStyleKeywordType.CUSTOMIZED) {
                }
            }
            z = false;
        }
        if (getUiStates().getState().LJII.size() >= 200 && !z) {
            ViewGroup viewGroup = this.j;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.j;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(0);
    }

    public final void LLJJJ(boolean z) {
        ViewGroup viewGroup = null;
        if (z) {
            RoundShadowLayout roundShadowLayout = this.h;
            if (roundShadowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                roundShadowLayout = null;
            }
            roundShadowLayout.setVisibility(8);
            ViewGroup viewGroup2 = this.g;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorStatusView");
            } else {
                viewGroup = viewGroup2;
            }
            viewGroup.setVisibility(0);
            return;
        }
        ViewGroup viewGroup3 = this.g;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorStatusView");
        } else {
            viewGroup = viewGroup3;
        }
        viewGroup.setVisibility(8);
    }

    public final void LLJJJIL(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            DmtStatusView dmtStatusView2 = this.f;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                dmtStatusView2 = null;
            }
            dmtStatusView2.showLoading();
            RoundShadowLayout roundShadowLayout = this.h;
            if (roundShadowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                roundShadowLayout = null;
            }
            roundShadowLayout.setVisibility(8);
            DmtStatusView dmtStatusView3 = this.f;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.setVisibility(0);
            return;
        }
        DmtStatusView dmtStatusView4 = this.f;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            dmtStatusView4 = null;
        }
        dmtStatusView4.reset(true);
        DmtStatusView dmtStatusView5 = this.f;
        if (dmtStatusView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
        } else {
            dmtStatusView = dmtStatusView5;
        }
        dmtStatusView.setVisibility(8);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        ImageView imageView;
        TextView textView;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id._4d_res_0x7f0a0514);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.a = (ViewGroup) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.vqb);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = (RecyclerView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id._4_u_res_0x7f0acaf3);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.d = (WrapLineFlowLayout) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.wk3);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.h = (RoundShadowLayout) viewRequireViewById4;
        View viewFindViewById = findViewById(R.id.ilh);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 962));
        }
        View viewFindViewById2 = findViewById(R.id._4f_res_0x7f0a0516);
        if (viewFindViewById2 != null) {
            String str = getUiStates().getState().LJFF.LIZJ;
            if (!Intrinsics.areEqual(str, "create_page_card") && !Intrinsics.areEqual(str, "create_page_icon")) {
                viewFindViewById2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3000000"));
            } else {
                viewFindViewById2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6000000"));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(viewFindViewById2, this, 994));
        }
        C421380GXl c421380GXl = new C421380GXl();
        this.c = c421380GXl;
        c421380GXl.c = new ALambdaS946S0100000_9(this, 27);
        this.e = new LinearLayoutManager(requireSceneContext(), 0, false);
        RecyclerView recyclerView = this.b;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artStyleRecyclerView");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = this.e;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artStyleRecyclerView");
            recyclerView2 = null;
        }
        C421380GXl c421380GXl2 = this.c;
        if (c421380GXl2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewAdapter");
            c421380GXl2 = null;
        }
        recyclerView2.setAdapter(c421380GXl2);
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artStyleRecyclerView");
            recyclerView3 = null;
        }
        int i = r;
        int i2 = s;
        recyclerView3.addItemDecoration(new C1426305bO(i, i2, f12228t));
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artStyleRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setItemAnimator(null);
        int i3 = q + i;
        int iLJIIIZ = (C706770RhA.LJIIIZ(requireSceneContext()) - i2) / i3;
        C2288981Ebt c2288981Ebt = new C2288981Ebt(iLJIIIZ, i3 * iLJIIIZ);
        RecyclerView recyclerView5 = this.b;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artStyleRecyclerView");
            recyclerView5 = null;
        }
        c2288981Ebt.attachToRecyclerView(recyclerView5);
        View viewRequireViewById5 = requireViewById(R.id.mf2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewRequireViewById5;
        this.f = dmtStatusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(null);
        View viewRequireViewById6 = requireViewById(R.id.hv0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.g = (ViewGroup) viewRequireViewById6;
        View viewFindViewById3 = findViewById(R.id.cht);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS16S0200000_2(viewFindViewById3, this, 980));
        }
        RoundShadowLayout roundShadowLayout = this.h;
        if (roundShadowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            roundShadowLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundShadowLayout, new ACListenerS22S0200000_9(roundShadowLayout, this, 14));
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.pci);
        this.j = viewGroup;
        if (viewGroup != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mja);
        } else {
            imageView = null;
        }
        this.k = imageView;
        ViewGroup viewGroup2 = this.j;
        if (viewGroup2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._1mb_res_0x7f0ab3b2);
        } else {
            textView = null;
        }
        this.l = textView;
        ViewGroup viewGroup3 = this.j;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        ViewGroup viewGroup4 = this.j;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup4, new View.OnTouchListener() { // from class: X.03gi
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    Integer numValueOf;
                    if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                        if (numValueOf.intValue() == 0) {
                            view.setAlpha(0.75f);
                            return false;
                        }
                        if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                            return false;
                        }
                        view.setAlpha(1.0f);
                        return false;
                    }
                    return false;
                }
            });
        }
        ViewGroup viewGroup5 = this.j;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup5, new ACListenerS22S0200000_9(viewGroup5, this, 15));
        }
        ViewGroup viewGroup6 = this.a;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup6 = null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup6.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(new ViewPagerBottomSheetBehavior(requireActivity()));
        ViewGroup viewGroup7 = this.a;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup7 = null;
        }
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(viewGroup7);
        Intrinsics.checkNotNullExpressionValue(viewPagerBottomSheetBehaviorFrom, "from(...)");
        this.i = viewPagerBottomSheetBehaviorFrom;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = -1.0f;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior2 = this.i;
        if (viewPagerBottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
        } else {
            viewPagerBottomSheetBehavior = viewPagerBottomSheetBehavior2;
        }
        viewPagerBottomSheetBehavior.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0GVB
            @Override // X.AbstractC2260801DUd
            public final void LIZIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Ref.FloatRef floatRef2 = floatRef;
                if (floatRef2.element == -1.0f) {
                    floatRef2.element = f;
                    return;
                }
                ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior3 = this.LIZ.i;
                if (viewPagerBottomSheetBehavior3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                    viewPagerBottomSheetBehavior3 = null;
                }
                if (viewPagerBottomSheetBehavior3.getState() != 2 || f >= floatRef.element) {
                    return;
                }
                this.LIZ.getUiActions().LJII.invoke();
            }

            @Override // X.AbstractC2260801DUd
            public final void LIZJ(View bottomSheet, int i4) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i4 == 4) {
                    this.LIZ.getUiActions().LJII.invoke();
                } else {
                    if (i4 != 5) {
                        return;
                    }
                    AICreationCreatePanelScene aICreationCreatePanelScene = this.LIZ;
                    if (aICreationCreatePanelScene.p) {
                        return;
                    }
                    aICreationCreatePanelScene.getUiActions().LJII.invoke();
                }
            }
        });
        viewPagerBottomSheetBehavior.setHideable(true);
        viewPagerBottomSheetBehavior.setState(5);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GV9) obj).LIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 325), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0GV9) obj).LJ);
            }
        }, null, new ALambdaS893S0100000_9(this, 326), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0GV9) obj).LIZLLL);
            }
        }, null, new ALambdaS893S0100000_9(this, 327), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GV9) obj).LJII;
            }
        }, null, new ALambdaS893S0100000_9(this, 328), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GV9) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 323), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GV9) obj).LIZJ;
            }
        }, null, new ALambdaS893S0100000_9(this, 324), 2, null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = getView();
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.057Z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = this.a.i;
                    if (viewPagerBottomSheetBehavior == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                        viewPagerBottomSheetBehavior = null;
                    }
                    viewPagerBottomSheetBehavior.setState(3);
                }
            });
        }
        AIGCMobUtils.LJJJJLI(getUiStates().getState().LJFF.LIZIZ, getUiStates().getState().LJFF.LIZLLL, getUiStates().getState().LJFF.LIZJ, getUiStates().getState().LJFF.LJII, getUiStates().getState().LJFF.LJIIIIZZ, getUiStates().getState().LJFF.LJIIIZ, getUiStates().getState().LJFF.LJIIJ);
    }

    public final C421100GWj LLJJIJIIJIL(int i, C421110GWk c421110GWk) {
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        C421100GWj c421100GWj = new C421100GWj(contextRequireSceneContext);
        c421100GWj.setLengthLimitation(((Number) AICreationSingleCustomKeywordLengthLimitation.LIZ.getValue()).intValue());
        c421100GWj.setBackgroundResource(R.drawable.__res_0x7f0804fc);
        c421100GWj.setCheckedTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.__res_0x7f060327));
        c421100GWj.setCheckedBackgroundTintColor(((Number) ((List) this.f12229m.getValue()).get(i % ((List) this.f12229m.getValue()).size())).intValue());
        c421100GWj.setUncheckedTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.__res_0x7f06032f));
        c421100GWj.setUncheckedBackgroundTintColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.__res_0x7f06032c));
        c421100GWj.setKeyword(c421110GWk);
        c421100GWj.setTextSize(2, 15.0f);
        c421100GWj.setTypeface(Typeface.DEFAULT_BOLD);
        c421100GWj.setOnCheckedChangeListener(new ALambdaS585S0200000_9(this, c421110GWk, 7));
        c421100GWj.setBeforeCheckedInterceptor(new ALambdaS840S0100000_9(this, 102));
        float f = 12;
        float f2 = (float) 11.5d;
        c421100GWj.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (this.o && c421110GWk.LIZ == AICreationArtStyleKeywordType.SERVER && ((List) this.n.getValue()).contains(c421110GWk.LIZIZ)) {
            c421100GWj.setChecked(true);
        }
        return c421100GWj;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02c0, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C0GV2;
import X.C0GV9;
import X.C1426305bO;
import X.C2288981Ebt;
import X.C421100GWj;
import X.C421110GWk;
import X.C421130GWm;
import X.C421140GWn;
import X.C421380GXl;
import X.C706770RhA;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS22S0200000_9;
import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.layout.WrapLineFlowLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.bean.AICreationArtStyleKeywordType;
import com.ss.android.ugc.aweme.property.AICreationSingleCustomKeywordLengthLimitation;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.views.RoundShadowLayout;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes2.dex */
public final class AICreationCreatePanelCreateEffectHolder {
    public static final int LJIIZILJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final View LIZ;
    public final StateContainer<C0GV9> LIZIZ;
    public final C0GV2 LIZJ;
    public final LifecycleOwner LIZLLL;
    public RecyclerView LJ;
    public C421380GXl LJFF;
    public WrapLineFlowLayout LJI;
    public LinearLayoutManager LJII;
    public DmtStatusView LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public RoundShadowLayout LJIIJ;
    public ViewGroup LJIIJJI;
    public ImageView LJIIL;
    public TextView LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public boolean LJIILLIIL;

    public final Context LIZJ() {
        return this.LIZ.getContext();
    }

    public final void LIZIZ() {
        C421100GWj c421100GWj;
        AICreationArtStyleKeywordType aICreationArtStyleKeywordType;
        boolean z;
        C421110GWk keyword;
        WrapLineFlowLayout wrapLineFlowLayout = this.LJI;
        if (wrapLineFlowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
            wrapLineFlowLayout = null;
        }
        Iterable c421130GWm = new C421130GWm(wrapLineFlowLayout);
        if ((c421130GWm instanceof Collection) && ((Collection) c421130GWm).isEmpty()) {
            z = false;
        } else {
            Iterator<View> it = c421130GWm.iterator();
            while (true) {
                C421140GWn c421140GWn = (C421140GWn) it;
                if (!c421140GWn.hasNext()) {
                    break;
                }
                View view = (View) c421140GWn.next();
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
        if (this.LIZIZ.getState().LJII.size() >= 200 && !z) {
            ViewGroup viewGroup = this.LJIIJJI;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.LJIIJJI;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(0);
    }

    public final void LIZLLL(int i) {
        CreativeStyleToastFactory.LIZLLL(LIZJ(), LIZJ().getResources().getString(R.string.__res_0x7f11044d, Integer.valueOf(i)), CreativeStyleToastFactory.ToastScene.PUBLISH);
    }

    public final void LJ(boolean z) {
        ViewGroup viewGroup = null;
        if (z) {
            RoundShadowLayout roundShadowLayout = this.LJIIJ;
            if (roundShadowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                roundShadowLayout = null;
            }
            roundShadowLayout.setVisibility(8);
            ViewGroup viewGroup2 = this.LJIIIZ;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorStatusView");
            } else {
                viewGroup = viewGroup2;
            }
            viewGroup.setVisibility(0);
            return;
        }
        ViewGroup viewGroup3 = this.LJIIIZ;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorStatusView");
        } else {
            viewGroup = viewGroup3;
        }
        viewGroup.setVisibility(8);
    }

    public final void LJFF(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            DmtStatusView dmtStatusView2 = this.LJIIIIZZ;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                dmtStatusView2 = null;
            }
            dmtStatusView2.showLoading();
            RoundShadowLayout roundShadowLayout = this.LJIIJ;
            if (roundShadowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finishButton");
                roundShadowLayout = null;
            }
            roundShadowLayout.setVisibility(8);
            DmtStatusView dmtStatusView3 = this.LJIIIIZZ;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.setVisibility(0);
            return;
        }
        DmtStatusView dmtStatusView4 = this.LJIIIIZZ;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            dmtStatusView4 = null;
        }
        dmtStatusView4.reset(true);
        DmtStatusView dmtStatusView5 = this.LJIIIIZZ;
        if (dmtStatusView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
        } else {
            dmtStatusView = dmtStatusView5;
        }
        dmtStatusView.setVisibility(8);
    }

    public final C421100GWj LIZ(int i, C421110GWk c421110GWk) {
        Context contextLIZJ = LIZJ();
        Intrinsics.checkNotNullExpressionValue(contextLIZJ, "requireSceneContext(...)");
        C421100GWj c421100GWj = new C421100GWj(contextLIZJ);
        c421100GWj.setLengthLimitation(((Number) AICreationSingleCustomKeywordLengthLimitation.LIZ.getValue()).intValue());
        c421100GWj.setBackgroundResource(R.drawable.__res_0x7f0804fc);
        c421100GWj.setCheckedTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.__res_0x7f060327));
        c421100GWj.setCheckedBackgroundTintColor(((Number) ((List) this.LJIILJJIL.getValue()).get(i % ((List) this.LJIILJJIL.getValue()).size())).intValue());
        c421100GWj.setUncheckedTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.__res_0x7f06032f));
        c421100GWj.setUncheckedBackgroundTintColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.__res_0x7f06032c));
        c421100GWj.setKeyword(c421110GWk);
        c421100GWj.setTextSize(2, 15.0f);
        c421100GWj.setTypeface(Typeface.DEFAULT_BOLD);
        c421100GWj.setOnCheckedChangeListener(new ALambdaS585S0200000_9(this, c421110GWk, 6));
        c421100GWj.setBeforeCheckedInterceptor(new ALambdaS840S0100000_9(this, 98));
        float f = 12;
        float f2 = (float) 11.5d;
        c421100GWj.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (this.LJIILLIIL && c421110GWk.LIZ == AICreationArtStyleKeywordType.SERVER && ((List) this.LJIILL.getValue()).contains(c421110GWk.LIZIZ)) {
            c421100GWj.setChecked(true);
        }
        return c421100GWj;
    }

    public AICreationCreatePanelCreateEffectHolder(View pagerView, StateContainer<C0GV9> uiStates, C0GV2 uiActions, LifecycleOwner lifecycleOwner) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(pagerView, "pagerView");
        Intrinsics.checkNotNullParameter(uiStates, "uiStates");
        Intrinsics.checkNotNullParameter(uiActions, "uiActions");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = pagerView;
        this.LIZIZ = uiStates;
        this.LIZJ = uiActions;
        this.LIZLLL = lifecycleOwner;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 648));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 99));
        this.LJIILLIIL = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.vqb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id._4_u_res_0x7f0acaf3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJI = (WrapLineFlowLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.wk3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIJ = (RoundShadowLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C421380GXl c421380GXl = new C421380GXl();
        this.LJFF = c421380GXl;
        c421380GXl.c = new ALambdaS946S0100000_9(this, 26);
        this.LJII = new LinearLayoutManager(LIZJ(), 0, false);
        RecyclerView recyclerView = this.LJ;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artStyleRecyclerView");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = this.LJII;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView2 = this.LJ;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artStyleRecyclerView");
            recyclerView2 = null;
        }
        C421380GXl c421380GXl2 = this.LJFF;
        if (c421380GXl2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewAdapter");
            c421380GXl2 = null;
        }
        recyclerView2.setAdapter(c421380GXl2);
        RecyclerView recyclerView3 = this.LJ;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artStyleRecyclerView");
            recyclerView3 = null;
        }
        int i = LJIJ;
        int i2 = LJIJI;
        recyclerView3.addItemDecoration(new C1426305bO(i, i2, LJIJJ));
        RecyclerView recyclerView4 = this.LJ;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artStyleRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setItemAnimator(null);
        int i3 = LJIIZILJ + i;
        int iLJIIIZ = (C706770RhA.LJIIIZ(LIZJ()) - i2) / i3;
        C2288981Ebt c2288981Ebt = new C2288981Ebt(iLJIIIZ, i3 * iLJIIIZ);
        RecyclerView recyclerView5 = this.LJ;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("artStyleRecyclerView");
            recyclerView5 = null;
        }
        c2288981Ebt.attachToRecyclerView(recyclerView5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.mf2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJIIIIZZ = dmtStatusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.hv0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIIZ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.cht);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, this, 998));
        }
        RoundShadowLayout roundShadowLayout = this.LJIIJ;
        if (roundShadowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            roundShadowLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundShadowLayout, new ACListenerS22S0200000_9(roundShadowLayout, this, 16));
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.pci);
        this.LJIIJJI = viewGroup;
        if (viewGroup != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mja);
        } else {
            imageView = null;
        }
        this.LJIIL = imageView;
        ViewGroup viewGroup2 = this.LJIIJJI;
        this.LJIILIIL = viewGroup2 != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._1mb_res_0x7f0ab3b2) : null;
        ViewGroup viewGroup3 = this.LJIIJJI;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        ViewGroup viewGroup4 = this.LJIIJJI;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup4, new View.OnTouchListener() { // from class: X.03gj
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
        ViewGroup viewGroup5 = this.LJIIJJI;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup5, new ACListenerS22S0200000_9(viewGroup5, this, 17));
        }
        uiStates.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelCreateEffectHolder$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GV9) obj).LIZ;
            }
        }).observe(lifecycleOwner, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 318));
        uiStates.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelCreateEffectHolder$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0GV9) obj).LJ);
            }
        }).observe(lifecycleOwner, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 319));
        uiStates.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelCreateEffectHolder$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0GV9) obj).LIZLLL);
            }
        }).observe(lifecycleOwner, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 320));
        uiStates.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelCreateEffectHolder$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GV9) obj).LJII;
            }
        }).observe(lifecycleOwner, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 321));
        uiStates.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelCreateEffectHolder$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GV9) obj).LJIIIIZZ;
            }
        }).observe(lifecycleOwner, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 316));
        uiStates.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelCreateEffectHolder$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GV9) obj).LIZJ;
            }
        }).observe(lifecycleOwner, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 317));
    }
}

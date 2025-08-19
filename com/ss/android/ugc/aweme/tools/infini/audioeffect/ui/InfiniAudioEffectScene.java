package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.AbstractViewOnClickListenerC1395280mIt;
import X.C0SJ6;
import X.C0SJL;
import X.C0SK0;
import X.C0SKB;
import X.C1395270mIs;
import X.C1473905j4;
import X.C723390SJa;
import X.C723410SJc;
import X.C723440SJf;
import X.C723450SJg;
import X.C723560SJr;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.sticker.widget.CheckableImageView;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectScene;
import com.ss.android.ugc.aweme.transition.DefaultViewTransition;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS2S1220000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes10.dex */
public final class InfiniAudioEffectScene extends UIScene<C0SJL, C0SJ6> implements C0SK0 {
    public FrameLayout a;
    public View b;
    public View c;
    public View d;
    public ViewPager e;
    public TabLayout f;
    public StyleImageView g;
    public View h;
    public CheckableImageView i;
    public TextView j;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f13182m;
    public DmtTextView n;
    public TextView o;
    public GridLayoutManager p;
    public DefaultViewTransition q;
    public C723560SJr r;
    public final Keva k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("voice_conversion_last_effect", 1);
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 447));

    /* renamed from: t, reason: collision with root package name */
    public boolean f13183t = true;

    public final C723440SJf LLJJIJIL() {
        return (C723440SJf) this.s.getValue();
    }

    public final void LLJJIJIIJIL() {
        C723390SJa c723390SJa;
        C723410SJc c723410SJc;
        ViewPager viewPager = this.e;
        PagerAdapter adapter = null;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        }
        C723450SJg c723450SJg = (C723450SJg) adapter;
        if (c723450SJg != null && (c723390SJa = c723450SJg.f) != null && (c723410SJc = c723390SJa.h) != null) {
            c723410SJc.LLLLLIL();
            c723410SJc.LLLLLJIL(-1);
            c723410SJc.d.LJ.invoke();
            c723410SJc.j = -1;
        }
        View view = this.h;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.C0SK0
    public final void LLJJIII(Effect effect) {
        C723560SJr c723560SJr = this.r;
        if (c723560SJr != null) {
            c723560SJr.LIZ(effect);
        }
    }

    public final boolean LLJJJ(String str) {
        List<Effect> list = getUiStates().getState().LIZLLL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Effect) it.next()).getEffectId(), str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void LLJJL(String str) {
        if (str == null) {
            return;
        }
        View view = this.h;
        if (view != null) {
            view.setVisibility(0);
        }
        if (LLJJJ(str)) {
            CheckableImageView checkableImageView = this.i;
            if (checkableImageView != null) {
                checkableImageView.setImageResource(R.drawable.__res_0x7f082622);
            }
            TextView textView = this.j;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f1185f3);
                return;
            }
            return;
        }
        CheckableImageView checkableImageView2 = this.i;
        if (checkableImageView2 != null) {
            checkableImageView2.setImageResource(R.drawable.__res_0x7f082623);
        }
        TextView textView2 = this.j;
        if (textView2 == null) {
            return;
        }
        textView2.setText(R.string.__res_0x7f1185ee);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectScene$initObserve$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SJL) obj).LIZIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 404), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectScene$initObserve$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SJL) obj).LIZJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 405), 2, null);
        UIScene.observe$default(this, getUiStates(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectScene$initObserve$5
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0SJL) obj).LJI);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C0SJL) obj).LJI = ((Number) obj2).intValue();
            }
        }, null, new ALambdaS901S0100000_17(this, 406), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectScene$initObserve$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SJL) obj).LIZLLL;
            }
        }, null, new ALambdaS901S0100000_17(this, 407), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getUiStates().getState().LJII = false;
        if (this.b == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
            FrameLayout frameLayout2 = this.a;
            Interpolator interpolator = null;
            Object[] objArr = 0;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                frameLayout2 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0327, frameLayout2, false);
            this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._40u_res_0x7f0ac8e1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0SJE
                {
                    super(LivePhotoEditExperiments.DEFAULT, 2);
                }

                @Override // X.AbstractViewOnClickListenerC1395280mIt
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.f.getUiStates().getState().LJII = true;
                    InfiniAudioEffectScene infiniAudioEffectScene = this.f;
                    DefaultViewTransition defaultViewTransition = infiniAudioEffectScene.q;
                    if (defaultViewTransition != null) {
                        defaultViewTransition.endTransition(new C0SJF(infiniAudioEffectScene));
                    }
                }
            });
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setImportantForAccessibility(1);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext().getString(R.string.__res_0x7f110109));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C1473905j4.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View view2 = this.b;
            Intrinsics.checkNotNull(view2);
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4zx_res_0x7f0ac8bc);
            View view3 = this.b;
            Intrinsics.checkNotNull(view3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4z4_res_0x7f0ac8c3);
            View view4 = this.b;
            Intrinsics.checkNotNull(view4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._4z5_res_0x7f0ac8c4);
            View view5 = this.b;
            if (view5 != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ibt);
                this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    this.i = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.lkj);
                    View view6 = this.h;
                    if (view6 != null) {
                        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.y_1_res_0x7f0aa49e);
                        View view7 = this.b;
                        if (view7 != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._4zw_res_0x7f0ac8bb);
                            this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                this.g = (StyleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.i60);
                                View view8 = this.d;
                                if (view8 != null) {
                                    this.f = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.x_g_res_0x7f0a9eb0);
                                    View view9 = this.d;
                                    if (view9 != null) {
                                        this.e = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.c8e);
                                        View view10 = this.d;
                                        if (view10 != null) {
                                            DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.c8a);
                                            this.f13182m = dmtStatusView;
                                            if (dmtStatusView != null) {
                                                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
                                                builderCreateDefaultBuilder.setColorMode(1);
                                                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                                            }
                                            View view11 = this.d;
                                            if (view11 != null) {
                                                this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.c8b);
                                                View view12 = this.d;
                                                if (view12 != null) {
                                                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.pv4);
                                                    this.o = textView;
                                                    if (textView != null) {
                                                        textView.setText("网络不佳，请点击重试");
                                                    }
                                                    TextView textView2 = this.o;
                                                    if (textView2 != null) {
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new DebounceOnClickListener() { // from class: X.0SJX
                                                            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                                                            public final void doClick(View view13) {
                                                                this.a.getUiActions().LJIILIIL.invoke(null);
                                                                this.a.getUiActions().LJIIL.invoke();
                                                            }
                                                        });
                                                    }
                                                    View view13 = this.c;
                                                    if (view13 != null) {
                                                        view13.setVisibility(8);
                                                    }
                                                    this.p = new GridLayoutManager(getActivity(), 4);
                                                    View view14 = this.b;
                                                    if (view14 != null) {
                                                        frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.ofr);
                                                    } else {
                                                        frameLayout = null;
                                                    }
                                                    this.r = new C723560SJr(frameLayout);
                                                    C723440SJf c723440SJfLLJJIJIL = LLJJIJIL();
                                                    if (c723440SJfLLJJIJIL != null) {
                                                        c723440SJfLLJJIJIL.i = this;
                                                    }
                                                    FrameLayout frameLayout3 = this.a;
                                                    if (frameLayout3 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                                                        frameLayout3 = null;
                                                    }
                                                    View view15 = this.b;
                                                    Intrinsics.checkNotNull(view15);
                                                    View view16 = this.d;
                                                    if (view16 != null) {
                                                        long j = 0;
                                                        DefaultViewTransition defaultViewTransition = new DefaultViewTransition((ViewGroup) frameLayout3, view15, view16, j, j, interpolator, true, (Pair) (objArr == true ? 1 : 0), 376);
                                                        this.q = defaultViewTransition;
                                                        Intrinsics.checkNotNull(defaultViewTransition);
                                                        defaultViewTransition.LJIIIZ = new C0SKB() { // from class: X.0SJv
                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void LIZJ() {
                                                                this.LIZ.getClass();
                                                            }

                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void onShowEnd() {
                                                                this.LIZ.getClass();
                                                            }

                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void LIZ() {
                                                                this.LIZ.getClass();
                                                                this.LIZ.getClass();
                                                            }

                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void LIZIZ() {
                                                                this.LIZ.getClass();
                                                                this.LIZ.getClass();
                                                            }

                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void LIZLLL(float f, int i, int i2) {
                                                                this.LIZ.getClass();
                                                            }

                                                            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                                                            public final void LJ(float f, int i, int i2) {
                                                                this.LIZ.getClass();
                                                            }
                                                        };
                                                        return;
                                                    }
                                                    "Required value was null.".toString();
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                                "Required value was null.".toString();
                                                throw new IllegalArgumentException("Required value was null.");
                                            }
                                            "Required value was null.".toString();
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                        "Required value was null.".toString();
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    "Required value was null.".toString();
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                "Required value was null.".toString();
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            "Required value was null.".toString();
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        "Required value was null.".toString();
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e07, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            return null;
        }
        return frameLayout;
    }

    public final void LLJJJIL(String str, boolean z, boolean z2, List list) {
        getUiStates().getState().LJIIIIZZ = false;
        C1395270mIs.LIZJ(0L, new ALambdaS2S1220000_17(z, (boolean) this, (InfiniAudioEffectScene) z2, (boolean) list, (List<? extends EffectCategoryResponse>) str, (String) 1));
        C1395270mIs.LIZJ(0L, new ALambdaS848S0100000_17(this, 448));
    }
}

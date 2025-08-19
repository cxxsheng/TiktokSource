package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.C08PW;
import X.C0U20;
import X.C1369390ld8;
import X.C1369400ld9;
import X.C1373670lk2;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS0S0111000_29;
import Y.ATListenerS635S0100000_29;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class FilterUIScene extends UIScene<C1369390ld8, C1369400ld9> {
    public RecyclerView a;
    public RecyclerView b;
    public FrameLayout c;
    public LinearLayout d;
    public FilterBeautySeekBar e;
    public ImageView f;
    public View g;
    public ConstraintLayout h;
    public View i;
    public StyleTextView j;
    public StyleImageView k;
    public StyleImageView l;

    /* renamed from: m, reason: collision with root package name */
    public StyleTextView f13339m;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 976));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 981));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 975));

    public final FilterContentAdapter LLJJIJIIJIL() {
        return (FilterContentAdapter) this.p.getValue();
    }

    public static final void LLJJIJIL(final RecyclerView recyclerView, final int i) {
        if (recyclerView.getWidth() == 0) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0ldD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FilterUIScene.LLJJIJIL(recyclerView, i);
                }
            }, 100L);
        } else {
            recyclerView.scrollToPosition(i);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.a = (RecyclerView) findViewById(R.id.vp5);
        this.b = (RecyclerView) findViewById(R.id.vp4);
        this.h = (ConstraintLayout) findViewById(R.id.title_bar);
        View viewFindViewById = findViewById(R.id._0m2_res_0x7f0aad72);
        this.i = viewFindViewById;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 4262));
        }
        this.j = (StyleTextView) findViewById(R.id._7w_res_0x7f0a059f);
        ConstraintLayout constraintLayout = this.h;
        if (constraintLayout != null) {
            C0U20.LIZIZ(constraintLayout, true);
        }
        View view2 = this.i;
        if (view2 != null) {
            C0U20.LIZIZ(view2, true);
        }
        ConstraintLayout constraintLayout2 = this.h;
        if (constraintLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.iox)) != null) {
            C0U20.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true);
        }
        StyleTextView styleTextView = (StyleTextView) findViewById(R.id.in9);
        this.f13339m = styleTextView;
        if (styleTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView, new ACListenerS40S0100000_2(this, 4263));
        }
        this.k = (StyleImageView) findViewById(R.id.lkk);
        this.l = (StyleImageView) findViewById(R.id.lkl);
        StyleImageView styleImageView = this.k;
        if (styleImageView != null) {
            C1373670lk2.LIZLLL(styleImageView, new ALambdaS860S0100000_29(this, 977));
        }
        StyleImageView styleImageView2 = this.l;
        if (styleImageView2 != null) {
            C1373670lk2.LIZLLL(styleImageView2, new ALambdaS860S0100000_29(this, 978));
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.ztv);
        this.c = frameLayout;
        if (frameLayout != null) {
            C1373670lk2.LIZLLL(frameLayout, new ALambdaS860S0100000_29(this, 979));
        }
        this.d = (LinearLayout) findViewById(R.id.in4);
        FilterBeautySeekBar filterBeautySeekBar = (FilterBeautySeekBar) findViewById(R.id.iop);
        this.e = filterBeautySeekBar;
        if (filterBeautySeekBar != null) {
            filterBeautySeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0ldC
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar) {
                    this.a.getUiActions().LJIIL.invoke();
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                    if (z) {
                        this.a.getUiActions().LJIIJJI.invoke(Integer.valueOf(i));
                    }
                }
            });
        }
        ImageView imageView = (ImageView) findViewById(R.id.mzx);
        this.f = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, new ATListenerS635S0100000_29(this, 16));
        }
        View viewFindViewById2 = findViewById(R.id.ipo);
        this.g = viewFindViewById2;
        if (viewFindViewById2 != null) {
            C1373670lk2.LIZLLL(viewFindViewById2, new ALambdaS860S0100000_29(this, 980));
        }
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) this.o.getValue());
        }
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration((RecyclerView.ItemDecoration) ((C08PW) this.o.getValue()).c.getValue());
        }
        RecyclerView recyclerView3 = this.a;
        if (recyclerView3 != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView3.setLayoutManager(new ScrollCenterLayoutManager(context));
        }
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(LLJJIJIIJIL());
        }
        RecyclerView recyclerView5 = this.b;
        if (recyclerView5 != null) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            recyclerView5.setLayoutManager(new ScrollCenterLayoutManager(context2));
        }
        RecyclerView recyclerView6 = this.b;
        if (recyclerView6 != null) {
            recyclerView6.addItemDecoration((RecyclerView.ItemDecoration) LLJJIJIIJIL().c.getValue());
        }
        RecyclerView recyclerView7 = this.b;
        if (recyclerView7 != null) {
            recyclerView7.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0ldA
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewDetachedFromWindow(View view3) {
                    Intrinsics.checkNotNullParameter(view3, "view");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewAttachedToWindow(View view3) {
                    RecyclerView.LayoutManager layoutManager;
                    Intrinsics.checkNotNullParameter(view3, "view");
                    RecyclerView recyclerView8 = this.a.b;
                    if (recyclerView8 != null && (layoutManager = recyclerView8.getLayoutManager()) != null) {
                        this.a.getUiActions().LJFF.invoke(CollectionsKt___CollectionsKt.getOrNull(this.a.LLJJIJIIJIL().a, layoutManager.getPosition(view3)));
                    }
                }
            });
        }
        RecyclerView recyclerView8 = this.b;
        if (recyclerView8 != null) {
            recyclerView8.addOnScrollListener(new ASListenerS0S0111000_29(this, 1));
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 872), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LIZIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 876), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LIZJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 877), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LIZLLL;
            }
        }, null, new ALambdaS913S0100000_29(this, 878), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 862), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 863), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJII;
            }
        }, null, new ALambdaS913S0100000_29(this, 864), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 865), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 866), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJIIJJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 867), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 868), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJIILIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 869), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJIILJJIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 870), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJIIIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 871), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$29
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJIIJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 873), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$31
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJIILL;
            }
        }, null, new ALambdaS913S0100000_29(this, 874), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene$initObservers$33
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1369390ld8) obj).LJIILLIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 875), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e13, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams.topToTop = 0;
        viewGroup.addView((View) this.n.getValue(), layoutParams);
        return viewGroup;
    }
}

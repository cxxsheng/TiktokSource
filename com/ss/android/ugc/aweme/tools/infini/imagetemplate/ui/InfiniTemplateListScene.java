package com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0U95;
import X.C0U9G;
import X.C0XNL;
import X.C771820U9h;
import X.C771830U9i;
import X.C772210UAu;
import Y.ASListenerS10S0100000_18;
import Y.ATListenerS624S0100000_18;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.CenterLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.widget.ScrollCenterLayoutManager;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class InfiniTemplateListScene extends UIScene<C771820U9h, C0U95> implements View.OnClickListener {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 721));
    public ConstraintLayout b;
    public StyleTextView c;
    public StyleTextView d;
    public ViewGroup e;
    public StyleTabLayout f;
    public RecyclerView g;
    public View h;
    public View i;
    public View j;
    public StyleImageView k;
    public Button l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f13403m;
    public ConstraintLayout n;
    public View o;
    public ConstraintLayout p;
    public ImageView q;
    public TextView r;
    public DoubleColorBallAnimationView s;

    /* renamed from: t, reason: collision with root package name */
    public C772210UAu f13404t;
    public C771830U9i u;
    public boolean v;

    public final void showLoading() {
        View view = this.h;
        if (view != null) {
            view.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.s;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.LIZIZ();
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view2 = this.i;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public final void doTrace() {
        LinearLayoutManager linearLayoutManager;
        List<C0U9G> list;
        RecyclerView recyclerView = this.g;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition != -1 && iFindLastCompletelyVisibleItemPosition != -1) {
                int iMax = Math.max(iFindLastCompletelyVisibleItemPosition, iFindFirstCompletelyVisibleItemPosition);
                getUiActions().LJIIL.invoke(Integer.valueOf(iFindFirstCompletelyVisibleItemPosition), Integer.valueOf(iMax));
                if (iFindFirstCompletelyVisibleItemPosition > iMax) {
                    return;
                }
                while (true) {
                    C772210UAu c772210UAu = this.f13404t;
                    if (c772210UAu != null && (list = c772210UAu.b) != null) {
                        Intrinsics.checkNotNull(list);
                        if (iFindFirstCompletelyVisibleItemPosition < list.size() && iFindFirstCompletelyVisibleItemPosition >= 0) {
                            List<C0U9G> list2 = c772210UAu.b;
                            Intrinsics.checkNotNull(list2);
                            C0U9G c0u9g = list2.get(iFindFirstCompletelyVisibleItemPosition);
                            if (c0u9g != null) {
                                getUiActions().LJIIJJI.invoke(c0u9g);
                            }
                        }
                    }
                    if (iFindFirstCompletelyVisibleItemPosition != iMax) {
                        iFindFirstCompletelyVisibleItemPosition++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, InfiniTemplateListScene.class.getName());
            LLJJIJIIJIL(this, view);
        }
    }

    public final void LLJJIJIL(boolean z) {
        if (z) {
            ImageView imageView = this.q;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f085ec3);
            }
            TextView textView = this.r;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061d19));
            }
            ConstraintLayout constraintLayout = this.p;
            if (constraintLayout != null) {
                constraintLayout.setClickable(true);
                return;
            }
            return;
        }
        ImageView imageView2 = this.q;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f085ec2);
        }
        TextView textView2 = this.r;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624dc));
        }
        ConstraintLayout constraintLayout2 = this.p;
        if (constraintLayout2 == null) {
            return;
        }
        constraintLayout2.setClickable(false);
    }

    public final void postDelay(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TimonTransmit.android_view_View_postDelayed(getView(), runnable, j);
    }

    public static void LLJJIJIIJIL(InfiniTemplateListScene infiniTemplateListScene, View view) {
        String simpleName;
        if (Intrinsics.areEqual(view, infiniTemplateListScene.c)) {
            infiniTemplateListScene.getUiActions().LIZ.invoke();
        } else if (Intrinsics.areEqual(view, infiniTemplateListScene.k)) {
            infiniTemplateListScene.getUiActions().LJFF.invoke();
        } else if (Intrinsics.areEqual(view, infiniTemplateListScene.p)) {
            infiniTemplateListScene.getUiActions().LJI.invoke();
        } else if (Intrinsics.areEqual(view, infiniTemplateListScene.d)) {
            infiniTemplateListScene.getUiActions().LIZIZ.invoke();
        } else if (Intrinsics.areEqual(view, infiniTemplateListScene.l)) {
            infiniTemplateListScene.showLoading();
            infiniTemplateListScene.getUiActions().LJIIIIZZ.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(infiniTemplateListScene.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ima1.ui.InfiniTemplateListScene", "com_ss_android_ugc_aweme_tools_infini_imagetemplate_ui_InfiniTemplateListScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        SimpleItemAnimator simpleItemAnimator;
        RecyclerView.ItemAnimator itemAnimator;
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.b = (ConstraintLayout) requireViewById(R.id.zub);
        this.c = (StyleTextView) requireViewById(R.id.tv_cancel);
        this.d = (StyleTextView) requireViewById(R.id._4gq_res_0x7f0ac5b9);
        this.e = (ViewGroup) requireViewById(R.id.z_p_res_0x7f0aab2e);
        this.f = (StyleTabLayout) requireViewById(R.id.z_y_res_0x7f0aab37);
        this.g = (RecyclerView) requireViewById(R.id.z_v_res_0x7f0aab34);
        this.h = requireViewById(R.id.z_s_res_0x7f0aab31);
        this.i = requireViewById(R.id.z_r_res_0x7f0aab30);
        this.l = (Button) requireViewById(R.id.z_x_res_0x7f0aab36);
        requireViewById(R.id.c7__res_0x7f0a18ed);
        this.j = requireViewById(R.id.c7__res_0x7f0a18eb);
        this.k = (StyleImageView) requireViewById(R.id.z___res_0x7f0aab1d);
        this.f13403m = (RecyclerView) requireViewById(R.id.vf1);
        this.n = (ConstraintLayout) requireViewById(R.id.bottom_layout);
        this.o = requireViewById(R.id.zm5);
        this.p = (ConstraintLayout) requireViewById(R.id.exq);
        this.q = (ImageView) requireViewById(R.id.ns9);
        this.r = (TextView) requireViewById(R.id._3ig_res_0x7f0abfad);
        this.s = (DoubleColorBallAnimationView) requireViewById(R.id.bbj);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS624S0100000_18(this, 4));
        StyleTextView styleTextView = this.d;
        if (styleTextView != null) {
            styleTextView.setClickable(false);
        }
        Button button = this.l;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, (AbstractViewOnClickListenerC693200R0x) this.a.getValue());
        }
        StyleImageView styleImageView = this.k;
        if (styleImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView, (AbstractViewOnClickListenerC693200R0x) this.a.getValue());
        }
        StyleTextView styleTextView2 = this.c;
        if (styleTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView2, (AbstractViewOnClickListenerC693200R0x) this.a.getValue());
        }
        StyleTextView styleTextView3 = this.d;
        if (styleTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView3, (AbstractViewOnClickListenerC693200R0x) this.a.getValue());
        }
        ConstraintLayout constraintLayout2 = this.p;
        if (constraintLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, (AbstractViewOnClickListenerC693200R0x) this.a.getValue());
        }
        LLJJIJIL(false);
        RecyclerView.ItemAnimator itemAnimator2 = null;
        if (CameraUIUnifyV1.LIZ() && (constraintLayout = this.p) != null) {
            constraintLayout.setBackground(null);
        }
        this.u = new C771830U9i(new ALambdaS902S0100000_18(this, 691));
        ScrollCenterLayoutManager scrollCenterLayoutManager = new ScrollCenterLayoutManager(requireSceneContext());
        RecyclerView recyclerView = this.f13403m;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(scrollCenterLayoutManager);
        }
        RecyclerView recyclerView2 = this.f13403m;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.u);
        }
        RecyclerView recyclerView3 = this.f13403m;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
        }
        RecyclerView recyclerView4 = this.f13403m;
        if (recyclerView4 != null) {
            final double d = 8.0d;
            recyclerView4.addItemDecoration(new RecyclerView.ItemDecoration(d) { // from class: X.0BNY
                public final double a;

                {
                    this.a = d;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childLayoutPosition = parent.getChildLayoutPosition(view2);
                    Intrinsics.checkNotNull(parent.getAdapter());
                    if (childLayoutPosition == r0.getItemCount() - 1) {
                        outRect.left = 0;
                        outRect.right = 0;
                        return;
                    }
                    outRect.left = 0;
                    UIUtils uIUtils = UIUtils.INSTANCE;
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    outRect.right = uIUtils.dp2px(context, this.a);
                }
            });
        }
        RecyclerView recyclerView5 = this.f13403m;
        if (recyclerView5 != null && (itemAnimator = recyclerView5.getItemAnimator()) != null) {
            itemAnimator.setChangeDuration(0L);
        }
        RecyclerView recyclerView6 = this.f13403m;
        if (recyclerView6 != null) {
            itemAnimator2 = recyclerView6.getItemAnimator();
        }
        if ((itemAnimator2 instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator2) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView7 = this.f13403m;
        if (recyclerView7 != null) {
            recyclerView7.addOnScrollListener(new ASListenerS10S0100000_18(this, 2));
        }
        CenterLayoutManager centerLayoutManager = new CenterLayoutManager(requireSceneContext(), 0, false);
        RecyclerView recyclerView8 = this.g;
        if (recyclerView8 != null) {
            recyclerView8.setLayoutManager(centerLayoutManager);
            C772210UAu c772210UAu = new C772210UAu(getUiActions().LJ);
            this.f13404t = c772210UAu;
            recyclerView8.setAdapter(c772210UAu);
            recyclerView8.setHasFixedSize(true);
            final double d2 = 12.0d;
            recyclerView8.addItemDecoration(new RecyclerView.ItemDecoration(d2) { // from class: X.0BNY
                public final double a;

                {
                    this.a = d2;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childLayoutPosition = parent.getChildLayoutPosition(view2);
                    Intrinsics.checkNotNull(parent.getAdapter());
                    if (childLayoutPosition == r0.getItemCount() - 1) {
                        outRect.left = 0;
                        outRect.right = 0;
                        return;
                    }
                    outRect.left = 0;
                    UIUtils uIUtils = UIUtils.INSTANCE;
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    outRect.right = uIUtils.dp2px(context, this.a);
                }
            });
            RecyclerView.ItemAnimator itemAnimator3 = recyclerView8.getItemAnimator();
            if (itemAnimator3 != null) {
                itemAnimator3.setChangeDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator4 = recyclerView8.getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator4, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
            ((SimpleItemAnimator) itemAnimator4).setSupportsChangeAnimations(false);
            recyclerView8.addOnScrollListener(new ASListenerS10S0100000_18(this, 1));
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 701), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LIZIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 702), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LIZJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 703), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LIZLLL;
            }
        }, null, new ALambdaS902S0100000_18(this, 704), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 692), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJIIIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 693), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJFF;
            }
        }, null, new ALambdaS902S0100000_18(this, 694), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJI;
            }
        }, null, new ALambdaS902S0100000_18(this, 695), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 696), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJII;
            }
        }, null, new ALambdaS902S0100000_18(this, 697), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJIIJJI;
            }
        }, null, new ALambdaS902S0100000_18(this, 698), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJIIL;
            }
        }, null, new ALambdaS902S0100000_18(this, 699), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJIILIIL;
            }
        }, null, new ALambdaS900S0100000_16(this, 1064), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJIIJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 700), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene$initStatus$29
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C771820U9h) obj).LJIILJJIL;
            }
        }, null, new ALambdaS900S0100000_16(this, 1065), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1d37, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

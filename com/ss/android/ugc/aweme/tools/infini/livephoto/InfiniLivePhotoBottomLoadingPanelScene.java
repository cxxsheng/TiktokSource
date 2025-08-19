package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.AbstractC2260801DUd;
import X.C13352054h;
import X.C425440GfT;
import Y.ACListenerS16S0200000_2;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoBottomLoadingPanelScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class InfiniLivePhotoBottomLoadingPanelScene extends UIScene<C425440GfT, C13352054h> {
    public View a;
    public DmtTextView b;
    public View c;
    public View d;
    public View e;
    public SmartImageView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public View j;
    public ViewPagerBottomSheetBehavior<?> k;
    public float l = -1.0f;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13409m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 487));

    public final void LLJJIJIIJIL() {
        View view = this.c;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
            view = null;
        }
        view.setAlpha(0.0f);
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior2 = this.k;
        if (viewPagerBottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
        } else {
            viewPagerBottomSheetBehavior = viewPagerBottomSheetBehavior2;
        }
        viewPagerBottomSheetBehavior.setState(5);
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        if (getUiStates().getState().LIZLLL == 1) {
            ((ValueAnimator) this.f13409m.getValue()).end();
        }
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        if (getUiStates().getState().LIZLLL == 1) {
            ((ValueAnimator) this.f13409m.getValue()).start();
        }
    }

    @Override // com.bytedance.als.ui.UIScene
    public final void onShow() {
        super.onShow();
        this.l = -1.0f;
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
            view = null;
        }
        view.setAlpha(1.0f);
        View view2 = getView();
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0GfY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = this.a.k;
                    if (viewPagerBottomSheetBehavior == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                        viewPagerBottomSheetBehavior = null;
                    }
                    viewPagerBottomSheetBehavior.setState(3);
                }
            });
        }
    }

    public final String LLJJIJIL(int i) {
        int i2 = i / 60;
        int i3 = i % 60;
        if (i2 > 0) {
            if (i3 > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append(" 小时 ");
                sb.append(i3);
                sb.append(" 分钟");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i2);
            sb2.append(" 小时");
            return StringBuilderCache.release(sb2);
        }
        if (i3 > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i3);
            sb3.append(" 分钟");
            return StringBuilderCache.release(sb3);
        }
        return "0 分钟";
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.ilh);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.a = viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = (DmtTextView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id._l_res_0x7f0a065d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.c = viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id._k_res_0x7f0a065c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.d = viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.m9m);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.e = viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.ygh);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.f = (SmartImageView) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.xh6);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.g = (TextView) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.xwy);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.h = (TextView) viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id.w5s);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.i = (TextView) viewRequireViewById9;
        View viewRequireViewById10 = requireViewById(R.id.my1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.j = viewRequireViewById10;
        View view2 = this.d;
        View view3 = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(new ViewPagerBottomSheetBehavior(requireActivity()));
        View view4 = this.d;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            view4 = null;
        }
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(view4);
        Intrinsics.checkNotNullExpressionValue(viewPagerBottomSheetBehaviorFrom, "from(...)");
        this.k = viewPagerBottomSheetBehaviorFrom;
        viewPagerBottomSheetBehaviorFrom.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0GfX
            @Override // X.AbstractC2260801DUd
            public final void LIZIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                InfiniLivePhotoBottomLoadingPanelScene infiniLivePhotoBottomLoadingPanelScene = this.LIZ;
                if (infiniLivePhotoBottomLoadingPanelScene.l == -1.0f) {
                    infiniLivePhotoBottomLoadingPanelScene.l = f;
                    return;
                }
                ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = infiniLivePhotoBottomLoadingPanelScene.k;
                if (viewPagerBottomSheetBehavior == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                    viewPagerBottomSheetBehavior = null;
                }
                if (viewPagerBottomSheetBehavior.getState() != 2) {
                    return;
                }
                InfiniLivePhotoBottomLoadingPanelScene infiniLivePhotoBottomLoadingPanelScene2 = this.LIZ;
                if (f >= infiniLivePhotoBottomLoadingPanelScene2.l) {
                    return;
                }
                infiniLivePhotoBottomLoadingPanelScene2.getUiActions().LIZ.invoke();
            }

            @Override // X.AbstractC2260801DUd
            public final void LIZJ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 4) {
                    if (i == 5) {
                        this.LIZ.getUiActions().LIZ.invoke();
                        return;
                    }
                    return;
                }
                this.LIZ.getUiActions().LIZ.invoke();
            }
        });
        viewPagerBottomSheetBehaviorFrom.setHideable(true);
        viewPagerBottomSheetBehaviorFrom.setState(5);
        DmtTextView dmtTextView = this.b;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(dmtTextView, this, 1153));
        View view5 = this.c;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS16S0200000_2(view5, this, 1154));
        View view6 = this.a;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeButton");
        } else {
            view3 = view6;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0200000_2(view3, this, 1155));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoBottomLoadingPanelScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C425440GfT) obj).LIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 962), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoBottomLoadingPanelScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C425440GfT) obj).LIZIZ);
            }
        }, null, new ALambdaS893S0100000_9(this, 963), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoBottomLoadingPanelScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C425440GfT) obj).LIZJ);
            }
        }, null, new ALambdaS893S0100000_9(this, 964), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoBottomLoadingPanelScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C425440GfT) obj).LIZLLL);
            }
        }, null, new ALambdaS893S0100000_9(this, 965), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoBottomLoadingPanelScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C425440GfT) obj).LJFF;
            }
        }, null, new ALambdaS893S0100000_9(this, 961), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d71, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

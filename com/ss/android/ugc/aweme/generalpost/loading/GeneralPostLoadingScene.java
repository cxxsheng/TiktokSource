package com.ss.android.ugc.aweme.generalpost.loading;

import X.C1373670lk2;
import X.C729000Sbv;
import X.C729010Sbw;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class GeneralPostLoadingScene extends UIScene<C729010Sbw, C729000Sbv> {
    public final long a;
    public DuxImageView b;
    public ViewGroup c;
    public DuxTextView d;
    public ProgressBar e;
    public ViewGroup f;
    public DuxTextView g;
    public DuxTextView h;
    public ImageView i;
    public ValueAnimator j;
    public ValueAnimator k;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(225));

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LLJJIJIIJIL(this.j);
        LLJJIJIIJIL(this.k);
    }

    public static void LLJJIJIIJIL(ValueAnimator valueAnimator) {
        if (valueAnimator != null && valueAnimator.isStarted()) {
            valueAnimator.cancel();
        }
    }

    public GeneralPostLoadingScene(long j) {
        this.a = j;
    }

    public final void T1(final int i) {
        ProgressBar progressBar = this.e;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            progressBar = null;
        }
        TimonTransmit.android_view_View_post(progressBar, new Runnable() { // from class: X.0Sbx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar progressBar2 = this.a.e;
                DuxTextView duxTextView = null;
                if (progressBar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressView");
                    progressBar2 = null;
                }
                progressBar2.setProgress(i);
                DuxTextView duxTextView2 = this.a.d;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressText");
                } else {
                    duxTextView = duxTextView2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('%');
                duxTextView.setText(StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.i = (ImageView) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.u2s);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = (DuxImageView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.mub);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.c = (ViewGroup) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.pyk);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.d = (DuxTextView) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.progress);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.e = (ProgressBar) viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.hvq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.f = (ViewGroup) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.f3j);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.g = (DuxTextView) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.v6o);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.h = (DuxTextView) viewRequireViewById8;
        DuxTextView duxTextView = null;
        if (((Boolean) this.l.getValue()).booleanValue()) {
            ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
            View viewRequireViewById9 = requireViewById(R.id.phn);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
            ViewZoomUtils.LJ((TextView) viewRequireViewById9, 1.15f);
            DuxTextView duxTextView2 = this.d;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressText");
                duxTextView2 = null;
            }
            ViewZoomUtils.LJ(duxTextView2, 1.15f);
            ProgressBar progressBar = this.e;
            if (progressBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressView");
                progressBar = null;
            }
            ViewZoomUtils.LIZLLL(1.15f, progressBar);
            View viewRequireViewById10 = requireViewById(R.id.pxq);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
            ViewZoomUtils.LJ((TextView) viewRequireViewById10, 1.15f);
            DuxTextView duxTextView3 = this.g;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
                duxTextView3 = null;
            }
            ViewZoomUtils.LJ(duxTextView3, 1.15f);
            View viewRequireViewById11 = requireViewById(R.id.hvk);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
            ViewZoomUtils.LJ((TextView) viewRequireViewById11, 1.15f);
            DuxTextView duxTextView4 = this.h;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
                duxTextView4 = null;
            }
            ViewZoomUtils.LJ(duxTextView4, 1.15f);
        }
        ImageView imageView = this.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backView");
            imageView = null;
        }
        C1373670lk2.LIZLLL(imageView, new ALambdaS848S0100000_17(this, 110));
        DuxTextView duxTextView5 = this.h;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
        } else {
            duxTextView = duxTextView5;
        }
        C1373670lk2.LIZLLL(duxTextView, new ALambdaS848S0100000_17(this, 111));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C729010Sbw) obj).LIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 78), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C729010Sbw) obj).LIZIZ);
            }
        }, null, new ALambdaS893S0100000_9(this, 198), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C729010Sbw) obj).LIZJ);
            }
        }, null, new ALambdaS893S0100000_9(this, 199), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C729010Sbw) obj).LIZLLL;
            }
        }, null, new ALambdaS888S0100000_4(this, 249), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C729010Sbw) obj).LJFF;
            }
        }, null, new ALambdaS893S0100000_9(this, 197), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2df0, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

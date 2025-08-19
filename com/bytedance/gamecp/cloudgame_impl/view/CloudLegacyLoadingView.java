package com.bytedance.gamecp.cloudgame_impl.view;

import X.C0XNL;
import X.C122J;
import X.C1618880s7X;
import X.C19662011pX;
import X.C19756012Bf;
import X.C19756812Bn;
import X.C1EWE;
import X.C826900WPd;
import X.InterfaceC1830200xcN;
import X.InterfaceC1830210xcO;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.view.CloudLegacyLoadingView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class CloudLegacyLoadingView extends C19756012Bf {
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7550t;
    public final Lazy u;
    public final Lazy v;
    public final String w;
    public Function0<Unit> x;

    private final SimpleDraweeView getGameIcon() {
        return (SimpleDraweeView) this.o.getValue();
    }

    private final ConstraintLayout getGameIconContainer() {
        return (ConstraintLayout) this.v.getValue();
    }

    private final SimpleDraweeView getGameLoadingBg() {
        return (SimpleDraweeView) this.r.getValue();
    }

    private final View getGameLoadingMask() {
        return (View) this.s.getValue();
    }

    private final TextView getGameName() {
        return (TextView) this.p.getValue();
    }

    private final ProgressBar getGameProgress() {
        return (ProgressBar) this.n.getValue();
    }

    private final TextView getTvProgress() {
        return (TextView) this.q.getValue();
    }

    private final TextView getTvStartType() {
        return (TextView) this.f7550t.getValue();
    }

    @Override // X.C19756012Bf
    public final void D1() {
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.12Bk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CloudLegacyLoadingView cloudLegacyLoadingView = this.a;
                TimonTransmit.android_view_View_removeCallbacks(cloudLegacyLoadingView, cloudLegacyLoadingView.l);
                TimonTransmit.android_view_View_removeCallbacks(cloudLegacyLoadingView, cloudLegacyLoadingView.k);
                C1EWE.LIZIZ(4, this.a.w, "finishLoad");
                this.a.hideLoading();
            }
        }, 300L);
    }

    public final ViewFlipper getLoadingTipFlipper() {
        return (ViewFlipper) this.u.getValue();
    }

    @Override // X.C19756012Bf
    public final void E1() {
        C1EWE.LIZIZ(4, this.w, "loadFail");
        L1(0.0d);
        TimonTransmit.android_view_View_removeCallbacks(this, this.l);
        TimonTransmit.android_view_View_removeCallbacks(this, this.k);
    }

    @Override // X.C19756012Bf
    public final void H1() {
        C1EWE.LIZIZ(4, this.w, "startFakeLoad");
        this.a = 1.0d;
        this.b = 0.0d;
        this.c = 0.0d;
        TimonTransmit.android_view_View_post(this, this.l);
    }

    @Override // X.C19756012Bf
    public final void hideLoading() {
        C1EWE.LIZIZ(4, this.w, "hideLoading");
        ProgressBar gameProgress = getGameProgress();
        Intrinsics.checkNotNullExpressionValue(gameProgress, "<get-gameProgress>(...)");
        UtilityKotlinExtentionsKt.LJIIJJI(gameProgress, true);
        UtilityKotlinExtentionsKt.LJIIJJI(this, false);
        L1(0.0d);
    }

    @Override // X.C19756012Bf
    public final void showLoading() {
        C1EWE.LIZIZ(4, this.w, "showLoading");
        L1(0.0d);
        ProgressBar gameProgress = getGameProgress();
        Intrinsics.checkNotNullExpressionValue(gameProgress, "<get-gameProgress>(...)");
        UtilityKotlinExtentionsKt.LJIIL(gameProgress, true);
        UtilityKotlinExtentionsKt.LJIIJJI(this, true);
    }

    @Override // X.C19756012Bf
    public void setOnExitGameOnClick(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.x = onClick;
    }

    @Override // X.C19756012Bf
    public void setGameName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        getGameName().setText(name);
    }

    @Override // X.C19756012Bf
    public void setGameIcon(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ImageModel imageModel = new ImageModel();
        imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(url));
        C1618880s7X.LIZIZ(getGameIcon(), imageModel);
    }

    public final TextView P1(InterfaceC1830200xcN interfaceC1830200xcN) {
        TextView textView = new TextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        interfaceC1830200xcN.LIZIZ(textView);
        return textView;
    }

    @Override // X.C19756012Bf, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.g.cl.v.CloudLegacyLoadingView", "com_bytedance_gamecp_cloudgame_impl_view_CloudLegacyLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C19756012Bf
    public void setStartTypeTip(String startType) {
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(startType, "startType");
        if (Intrinsics.areEqual(startType, "teamplay")) {
            strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134a4);
        } else if (Intrinsics.areEqual(startType, "same_style")) {
            strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134a2);
        } else {
            strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134a0);
        }
        TextView tvStartType = getTvStartType();
        if (tvStartType != null) {
            tvStartType.setText(strLJIIJ);
        }
    }

    @Override // X.C19756012Bf
    public final void L1(double d) {
        String str = this.w;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateProcess process = ");
        sb.append(d);
        C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
        int iFloor = (int) Math.floor(100 * d);
        if (d == 0.0d) {
            getTvProgress().setText("");
            ProgressBar gameProgress = getGameProgress();
            if (gameProgress != null) {
                UtilityKotlinExtentionsKt.LJIIL(gameProgress, false);
            }
        } else {
            TextView tvProgress = getTvProgress();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iFloor);
            sb2.append('%');
            tvProgress.setText(StringBuilderCache.release(sb2));
            ProgressBar gameProgress2 = getGameProgress();
            if (gameProgress2 != null) {
                UtilityKotlinExtentionsKt.LJIIL(gameProgress2, true);
            }
        }
        getGameProgress().setProgress(iFloor);
    }

    @Override // X.C19756012Bf
    public void setLoadingTips(List<? extends InterfaceC1830200xcN> list) {
        ViewFlipper loadingTipFlipper = getLoadingTipFlipper();
        if (loadingTipFlipper != null) {
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((InterfaceC1830200xcN) obj).LIZ() == null) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    loadingTipFlipper.addView(P1((InterfaceC1830200xcN) it.next()));
                }
            }
            loadingTipFlipper.setDisplayedChild(0);
            loadingTipFlipper.startFlipping();
        }
        if (list != null) {
            for (final InterfaceC1830200xcN interfaceC1830200xcN : list) {
                InterfaceC1830210xcO interfaceC1830210xcOLIZ = interfaceC1830200xcN.LIZ();
                if (interfaceC1830210xcOLIZ != null) {
                    interfaceC1830210xcOLIZ.LIZIZ();
                    TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.12Bg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewFlipper loadingTipFlipper2;
                            InterfaceC1830200xcN interfaceC1830200xcN2 = interfaceC1830200xcN;
                            CloudLegacyLoadingView cloudLegacyLoadingView = this;
                            try {
                                InterfaceC1830210xcO interfaceC1830210xcOLIZ2 = interfaceC1830200xcN2.LIZ();
                                if (interfaceC1830210xcOLIZ2 != null && !interfaceC1830210xcOLIZ2.LIZ() && cloudLegacyLoadingView.isLoading() && cloudLegacyLoadingView.isAttachedToWindow() && (loadingTipFlipper2 = cloudLegacyLoadingView.getLoadingTipFlipper()) != null) {
                                    loadingTipFlipper2.addView(cloudLegacyLoadingView.P1(interfaceC1830200xcN2));
                                    loadingTipFlipper2.setDisplayedChild(loadingTipFlipper2.getChildCount() - 1);
                                    loadingTipFlipper2.stopFlipping();
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.g.cl.v.CloudLegacyLoadingView$setLoadingTips$2$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                }
            }
        }
    }

    @Override // X.C19756012Bf
    public void setLoadingBg(String str) {
        boolean z;
        Activity activity;
        String strLIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ImageModel imageModel = new ImageModel();
            imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(str));
            C1618880s7X.LIZIZ(getGameLoadingBg(), imageModel);
            View gameLoadingMask = getGameLoadingMask();
            if (gameLoadingMask != null) {
                UtilityKotlinExtentionsKt.LJIIL(gameLoadingMask, true);
            }
            ConstraintLayout gameIconContainer = getGameIconContainer();
            if (gameIconContainer != null) {
                UtilityKotlinExtentionsKt.LJIIL(gameIconContainer, false);
            }
            TextView gameName = getGameName();
            Intrinsics.checkNotNullExpressionValue(gameName, "<get-gameName>(...)");
            UtilityKotlinExtentionsKt.LJIIL(gameName, false);
            return;
        }
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (C122J.LIZ(activity)) {
            strLIZIZ = C19756812Bn.LIZ.getValue().LIZ();
        } else {
            strLIZIZ = C19756812Bn.LIZ.getValue().LIZIZ();
        }
        SimpleDraweeView gameLoadingBg = getGameLoadingBg();
        ImageModel imageModel2 = new ImageModel();
        imageModel2.setUrls(CollectionsKt__CollectionsKt.arrayListOf(strLIZIZ));
        C1618880s7X.LIZIZ(gameLoadingBg, imageModel2);
        View gameLoadingMask2 = getGameLoadingMask();
        if (gameLoadingMask2 != null) {
            UtilityKotlinExtentionsKt.LJIIL(gameLoadingMask2, false);
        }
        ConstraintLayout gameIconContainer2 = getGameIconContainer();
        if (gameIconContainer2 != null) {
            UtilityKotlinExtentionsKt.LJIIL(gameIconContainer2, true);
        }
        TextView gameName2 = getGameName();
        Intrinsics.checkNotNullExpressionValue(gameName2, "<get-gameName>(...)");
        UtilityKotlinExtentionsKt.LJIIL(gameName2, true);
    }

    @Override // X.C19756012Bf
    public final void I1(GameOrientation orientation, Boolean bool) {
        boolean z;
        double d;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        if (orientation == GameOrientation.LANDSCAPE) {
            z = true;
        } else {
            z = false;
        }
        View gameLoadingMask = getGameLoadingMask();
        if (gameLoadingMask != null) {
            ViewGroup.LayoutParams layoutParams = gameLoadingMask.getLayoutParams();
            if (z) {
                d = 0.6d;
            } else {
                d = 0.5d;
            }
            int iLJII = (int) (C826900WPd.LJII() * d);
            String str = this.w;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateOrientation isLandscape=");
            sb.append(z);
            sb.append(",height=");
            sb.append(iLJII);
            C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
            layoutParams.height = iLJII;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gameLoadingMask, layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudLegacyLoadingView(Context context, AttributeSet attributeSet, int i) {
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 368));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 363));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 367));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 370));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 365));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 366));
        this.f7550t = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 371));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 369));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 364));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudLegacyLoadingView ");
        sb.append(hashCode());
        this.w = StringBuilderCache.release(sb);
        ViewGroup.inflate(context, R.layout.__res_0x7f0d137c, this);
        setBackgroundColor(C826900WPd.LIZJ(R.color.__res_0x7f060c9e));
        ConstraintLayout gameIconContainer = getGameIconContainer();
        if (gameIconContainer != null) {
            layoutParams = gameIconContainer.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
            if (C19662011pX.LIZ()) {
                layoutParams2.verticalBias = 0.3f;
            } else {
                if (C122J.LIZ(context instanceof Activity ? (Activity) context : null)) {
                    layoutParams2.verticalBias = 0.2f;
                } else {
                    layoutParams2.verticalBias = 0.3f;
                }
            }
            ConstraintLayout gameIconContainer2 = getGameIconContainer();
            if (gameIconContainer2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gameIconContainer2, layoutParams2);
            }
        }
        View gameLoadingMask = getGameLoadingMask();
        if (gameLoadingMask != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(new int[]{C826900WPd.LIZJ(R.color.transparent), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5100F10")});
            gameLoadingMask.setBackground(gradientDrawable);
        }
    }
}

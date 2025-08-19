package com.bytedance.gamecp.cloudgame_impl.view;

import X.C0XNL;
import X.C122J;
import X.C19662011pX;
import X.C197347123a;
import X.C19756012Bf;
import X.C19756912Bo;
import X.C621990OLa;
import X.C826900WPd;
import X.C936210aMS;
import X.RunnableC19757112Bq;
import X.RunnableC19757212Br;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class CloudAnimationLoadingView extends C19756012Bf {
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public volatile AnimatedDrawable2 r;
    public volatile AnimatedDrawable2 s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f7549t;
    public volatile boolean u;
    public final RunnableC19757212Br v;
    public final long w;
    public final RunnableC19757112Bq x;
    public final long y;

    @Override // X.C19756012Bf
    public final void hideLoading() {
        UtilityKotlinExtentionsKt.LJIIJJI(this, false);
        P1();
    }

    @Override // X.C19756012Bf
    public final void showLoading() {
        P1();
        UtilityKotlinExtentionsKt.LJIIJJI(this, true);
    }

    private final FrameLayout getBottomContainer() {
        return (FrameLayout) this.o.getValue();
    }

    private final HSImageView getLoadingBg() {
        return (HSImageView) this.n.getValue();
    }

    public final HSImageView getLoadingProgress() {
        return (HSImageView) this.p.getValue();
    }

    public final TextView getTipView() {
        return (TextView) this.q.getValue();
    }

    @Override // X.C19756012Bf
    public final void E1() {
        if (isLoading()) {
            this.f7549t = false;
            AnimatedDrawable2 animatedDrawable2 = this.s;
            if (animatedDrawable2 != null) {
                if (animatedDrawable2.isRunning()) {
                    animatedDrawable2.stop();
                }
                animatedDrawable2.jumpToFrame(0);
            }
            TimonTransmit.android_view_View_removeCallbacks(this, this.x);
        }
    }

    @Override // X.C19756012Bf
    public final void H1() {
        AnimatedDrawable2 animatedDrawable2 = this.s;
        if (animatedDrawable2 != null) {
            animatedDrawable2.start();
        }
        this.f7549t = true;
        TimonTransmit.android_view_View_postDelayed(this, this.x, this.y);
    }

    @Override // X.C19756012Bf
    public final void D1() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.x);
        AnimatedDrawable2 animatedDrawable2 = this.s;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        if (this.r != null) {
            setBackgroundColor(0);
            HSImageView loadingProgress = getLoadingProgress();
            Intrinsics.checkNotNullExpressionValue(loadingProgress, "<get-loadingProgress>(...)");
            UtilityKotlinExtentionsKt.LJIIJJI(loadingProgress, false);
            TextView tipView = getTipView();
            Intrinsics.checkNotNullExpressionValue(tipView, "<get-tipView>(...)");
            UtilityKotlinExtentionsKt.LJIIJJI(tipView, false);
            this.u = true;
            AnimatedDrawable2 animatedDrawable22 = this.r;
            if (animatedDrawable22 != null) {
                animatedDrawable22.start();
            }
            TimonTransmit.android_view_View_postDelayed(this, this.v, this.w);
            return;
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.12Bs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.hideLoading();
            }
        }, 300L);
    }

    public final void P1() {
        this.u = false;
        this.f7549t = false;
        TimonTransmit.android_view_View_removeCallbacks(this, this.x);
        TimonTransmit.android_view_View_removeCallbacks(this, this.v);
        HSImageView loadingProgress = getLoadingProgress();
        Intrinsics.checkNotNullExpressionValue(loadingProgress, "<get-loadingProgress>(...)");
        UtilityKotlinExtentionsKt.LJIIJJI(loadingProgress, true);
        TextView tipView = getTipView();
        Intrinsics.checkNotNullExpressionValue(tipView, "<get-tipView>(...)");
        UtilityKotlinExtentionsKt.LJIIJJI(tipView, false);
        AnimatedDrawable2 animatedDrawable2 = this.r;
        if (animatedDrawable2 != null) {
            if (animatedDrawable2.isRunning()) {
                animatedDrawable2.stop();
            }
            animatedDrawable2.jumpToFrame(0);
        }
        AnimatedDrawable2 animatedDrawable22 = this.s;
        if (animatedDrawable22 != null) {
            if (animatedDrawable22.isRunning()) {
                animatedDrawable22.stop();
            }
            animatedDrawable22.jumpToFrame(0);
        }
        setBackgroundColor(C826900WPd.LIZJ(R.color.__res_0x7f060c9e));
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
                CatcherTrace.reportThrowable(e, "c.b.g.cl.v.CloudAnimationLoadingView", "com_bytedance_gamecp_cloudgame_impl_view_CloudAnimationLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C19756012Bf
    public final void I1(GameOrientation orientation, Boolean bool) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && this.u && isLoading()) {
            hideLoading();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.12Bq] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.12Br] */
    public CloudAnimationLoadingView(Context context, AttributeSet attributeSet, int i) {
        long jLongValue;
        long jLongValue2;
        Activity activity;
        int i2;
        int i3;
        Activity activity2;
        int i4;
        String strLJ;
        String packageName;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZJ;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 358));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 357));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 359));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 360));
        this.v = new Runnable() { // from class: X.12Br
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isLoading()) {
                    this.a.hideLoading();
                }
            }
        };
        C19756912Bo c19756912Bo = C19756912Bo.LIZ;
        Long lLIZIZ = c19756912Bo.getValue().LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = PageSessionHandleDelay.DEFAULT;
        }
        this.w = jLongValue;
        this.x = new Runnable() { // from class: X.12Bq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i5;
                if (this.a.isLoading() && !this.a.u) {
                    Function0<Boolean> onCheckArchive = this.a.getOnCheckArchive();
                    if (onCheckArchive != null && onCheckArchive.invoke().booleanValue()) {
                        i5 = R.string.__res_0x7f11346f;
                    } else {
                        i5 = R.string.__res_0x7f1134da;
                    }
                    HSImageView loadingProgress = this.a.getLoadingProgress();
                    Intrinsics.checkNotNullExpressionValue(loadingProgress, "access$getLoadingProgress(...)");
                    UtilityKotlinExtentionsKt.LJIIJJI(loadingProgress, false);
                    AnimatedDrawable2 animatedDrawable2 = this.a.s;
                    if (animatedDrawable2 != null) {
                        animatedDrawable2.stop();
                    }
                    this.a.getTipView().setText(C826900WPd.LJIIJ(i5));
                    TextView tipView = this.a.getTipView();
                    Intrinsics.checkNotNullExpressionValue(tipView, "access$getTipView(...)");
                    UtilityKotlinExtentionsKt.LJIIJJI(tipView, true);
                }
            }
        };
        Long lLJI = c19756912Bo.getValue().LJI();
        if (lLJI != null) {
            jLongValue2 = lLJI.longValue();
        } else {
            jLongValue2 = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        this.y = jLongValue2;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d136b, this);
        setBackgroundColor(C826900WPd.LIZJ(R.color.__res_0x7f060c9e));
        Context context2 = getContext();
        if (context2 instanceof Activity) {
            activity = (Activity) context2;
        } else {
            activity = null;
        }
        boolean zLIZ = C122J.LIZ(activity);
        ViewGroup.LayoutParams layoutParams = getBottomContainer().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (zLIZ) {
                if (C19662011pX.LIZ()) {
                    iLIZJ = UtilityKotlinExtentionsKt.LIZJ(40);
                } else {
                    iLIZJ = UtilityKotlinExtentionsKt.LIZJ(20);
                }
            } else if (C19662011pX.LIZ()) {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(60);
            } else {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(40);
            }
            marginLayoutParams.bottomMargin = iLIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getBottomContainer(), marginLayoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = getLoadingProgress().getLayoutParams();
        if (C19662011pX.LIZ()) {
            i2 = 189;
        } else {
            i2 = 126;
        }
        layoutParams2.width = UtilityKotlinExtentionsKt.LIZJ(i2);
        if (C19662011pX.LIZ()) {
            i3 = 12;
        } else {
            i3 = 8;
        }
        layoutParams2.height = UtilityKotlinExtentionsKt.LIZJ(i3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getLoadingProgress(), layoutParams2);
        Context context3 = getContext();
        if (context3 instanceof Activity) {
            activity2 = (Activity) context3;
        } else {
            activity2 = null;
        }
        boolean zLIZ2 = C122J.LIZ(activity2);
        this.r = null;
        getLoadingBg().setController(null);
        GenericDraweeHierarchy hierarchy = getLoadingBg().getHierarchy();
        if (hierarchy != null) {
            hierarchy.reset();
        }
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(getResources());
        if (zLIZ2) {
            i4 = R.drawable.__res_0x7f082295;
        } else {
            i4 = R.drawable.__res_0x7f082296;
        }
        if (C19662011pX.LIZ() && c19756912Bo.getValue().LIZ()) {
            genericDraweeHierarchyBuilder.setFailureImage(i4, ScalingUtils.ScaleType.CENTER_CROP);
        } else {
            genericDraweeHierarchyBuilder.setPlaceholderImage(i4, ScalingUtils.ScaleType.CENTER_CROP);
        }
        getLoadingBg().setHierarchy(genericDraweeHierarchyBuilder.build());
        String str = "";
        if (!c19756912Bo.getValue().LIZ()) {
            C197347123a.LIZJ("disable new loading animation");
        } else {
            if (zLIZ2) {
                if (C19662011pX.LIZ()) {
                    strLJ = c19756912Bo.getValue().LIZLLL();
                } else {
                    strLJ = c19756912Bo.getValue().LIZJ();
                }
            } else if (C19662011pX.LIZ()) {
                strLJ = c19756912Bo.getValue().LJFF();
            } else {
                strLJ = c19756912Bo.getValue().LJ();
            }
            strLJ = strLJ == null ? "" : strLJ;
            HSImageView loadingBg = getLoadingBg();
            Intrinsics.checkNotNullExpressionValue(loadingBg, "<get-loadingBg>(...)");
            C621990OLa.LIZ(strLJ, loadingBg, new BaseAnimationListener() { // from class: X.12Bt
                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                    if (this.a.u) {
                        this.a.u = false;
                        this.a.hideLoading();
                    }
                }
            }, new ALambdaS923S0100000_39(this, 430), AFLambdaS377S0000000_19.get$arr$(102));
        }
        Application application = C936210aMS.LIZ;
        if (application != null && (packageName = application.getPackageName()) != null) {
            str = packageName;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(str);
        sb.append('/');
        sb.append(R.drawable.__res_0x7f081068);
        String strRelease = StringBuilderCache.release(sb);
        HSImageView loadingProgress = getLoadingProgress();
        Intrinsics.checkNotNullExpressionValue(loadingProgress, "<get-loadingProgress>(...)");
        C621990OLa.LIZ(strRelease, loadingProgress, null, new ALambdaS923S0100000_39(this, 431), AFLambdaS377S0000000_19.get$arr$(103));
    }
}

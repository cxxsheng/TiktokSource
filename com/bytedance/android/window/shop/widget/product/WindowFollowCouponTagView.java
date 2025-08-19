package com.bytedance.android.window.shop.widget.product;

import X.C0XNL;
import X.C1957807ev;
import X.C357840Dtj;
import X.C504530Jjk;
import X.C608740NnR;
import X.C610130Npg;
import X.C611290NrY;
import X.C611460Nrp;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes7.dex */
public final class WindowFollowCouponTagView extends ConstraintLayout {
    public static final /* synthetic */ KProperty<Object>[] j;
    public static final C611290NrY k;
    public static final C611290NrY l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f7357m;
    public static final int n;
    public static final int o;
    public static final int p;
    public static final int q;
    public C611290NrY a;
    public final C611460Nrp b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final ECDraweeView f;
    public final ECDraweeView g;
    public final FrameLayout h;
    public C504530Jjk<C608740NnR> i;

    public final C504530Jjk<C608740NnR> getFansCouponSceneParam() {
        return this.i;
    }

    private final TextView getCouponActionDescView() {
        return (TextView) this.d.getValue();
    }

    private final TextView getCouponDescTagView() {
        return (TextView) this.c.getValue();
    }

    private final View getRecoverView() {
        return (View) this.e.getValue();
    }

    public final boolean getLargeMode() {
        return getValue(this, j[0]).booleanValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(WindowFollowCouponTagView.class, "largeMode", "getLargeMode()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        j = new KProperty[]{mutablePropertyReference1Impl};
        k = new C611290NrY(R.drawable.__res_0x7f081b44, 24, 11.0f, 234830674, 4);
        l = new C611290NrY(R.drawable.__res_0x7f081b45, 14, 10.0f, 536820562, 0);
        f7357m = ViewCompat.generateViewId();
        n = ViewCompat.generateViewId();
        o = ViewCompat.generateViewId();
        p = ViewCompat.generateViewId();
        q = ViewCompat.generateViewId();
    }

    public final void H1() {
        getCouponDescTagView().setBackgroundColor(this.a.LIZLLL);
        getCouponDescTagView().setTextSize(1, this.a.LIZJ);
        getCouponActionDescView().setBackgroundColor(this.a.LIZLLL);
        getCouponActionDescView().setTextSize(1, this.a.LIZJ);
        getRecoverView().setBackgroundColor(this.a.LIZLLL);
        E1(this.f);
        E1(this.g);
        this.h.setBackgroundColor(this.a.LIZLLL);
        View childAt = this.h.getChildAt(0);
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(this.a.LJ));
        marginLayoutParams.setMargins(0, iLIZIZ, 0, iLIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, marginLayoutParams);
    }

    public final void setLargeMode(boolean z) {
        setValue(this, j[0], Boolean.valueOf(z));
    }

    public final void E1(ECDraweeView eCDraweeView) {
        eCDraweeView.setAdjustMode(1);
        ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithResourceId(this.a.LIZ).build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        eCDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.pro14.WindowFollowCouponTagView", "com_bytedance_android_window_shop_widget_product_WindowFollowCouponTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Nrp] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.07eu, android.view.View] */
    public WindowFollowCouponTagView(final Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = l;
        final Boolean bool = Boolean.FALSE;
        this.b = new ObservableProperty<Boolean>(bool) { // from class: X.0Nrp
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                C611290NrY c611290NrY;
                Intrinsics.checkNotNullParameter(property, "property");
                boolean zBooleanValue = bool3.booleanValue();
                if (bool2.booleanValue() != zBooleanValue) {
                    WindowFollowCouponTagView windowFollowCouponTagView = this;
                    if (zBooleanValue) {
                        c611290NrY = WindowFollowCouponTagView.k;
                    } else {
                        c611290NrY = WindowFollowCouponTagView.l;
                    }
                    windowFollowCouponTagView.a = c611290NrY;
                    windowFollowCouponTagView.H1();
                }
            }
        };
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(context, this, 149));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(context, this, 148));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(context, this, 150));
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        eCDraweeView.setAdjustMode(1);
        eCDraweeView.setId(f7357m);
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView, "com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView.<init>()");
        this.f = eCDraweeView;
        ECDraweeView eCDraweeView2 = new ECDraweeView(context, null, 0);
        eCDraweeView2.setId(n);
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView2, "com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView.<init>()");
        eCDraweeView2.setAdjustMode(1);
        eCDraweeView2.setScaleX(-1.0f);
        this.g = eCDraweeView2;
        FrameLayout frameLayout = new FrameLayout(context, null);
        frameLayout.setBackgroundColor(this.a.LIZLLL);
        ?? r3 = new View(context) { // from class: X.07eu
            public C1957807ev a;
            public final Paint b;

            public final C1957807ev getConfig() {
                return this.a;
            }

            public final void setConfig(C1957807ev c1957807ev) {
                this.a = c1957807ev;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null);
                Intrinsics.checkNotNullParameter(context, "context");
                Paint paint = new Paint();
                paint.setColor(-20551);
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                this.b = paint;
            }

            @Override // android.view.View
            public final void onDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                super.onDraw(canvas);
                C1957807ev c1957807ev = this.a;
                if (c1957807ev == null) {
                    return;
                }
                for (float f = c1957807ev.LIZJ; f < getHeight(); f += c1957807ev.LIZ + c1957807ev.LIZIZ) {
                    canvas.drawRect(0.0f, f, getWidth(), f + c1957807ev.LIZ, this.b);
                }
            }

            @Override // android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.pro14.CouponVerticalDashView", "com_bytedance_android_window_shop_widget_product_CouponVerticalDashView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        r3.setConfig(new C1957807ev(DimensUtilKt.getDpFloat(2), DimensUtilKt.getDpFloat(2), DimensUtilKt.getDpFloat(Double.valueOf(-0.8d))));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(RangesKt___RangesKt.coerceAtLeast(C357840Dtj.LIZIZ(1), 1), -1);
        int iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(this.a.LJ));
        layoutParams.setMargins(0, iLIZIZ, 0, iLIZIZ);
        layoutParams.gravity = 17;
        frameLayout.addView((View) r3, layoutParams);
        frameLayout.setId(q);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView.<init>()");
        this.h = frameLayout;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageResource(R.drawable.__res_0x7f081b5e);
        E1(eCDraweeView);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -1);
        layoutParams2.leftToLeft = 0;
        layoutParams2.topToTop = 0;
        layoutParams2.bottomToBottom = 0;
        addView(eCDraweeView, layoutParams2);
        E1(eCDraweeView2);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -1);
        layoutParams3.rightToRight = 0;
        layoutParams3.topToTop = 0;
        layoutParams3.bottomToBottom = 0;
        addView(eCDraweeView2, layoutParams3);
        TextView couponDescTagView = getCouponDescTagView();
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, -1);
        layoutParams4.leftToRight = eCDraweeView.getId();
        layoutParams4.topToTop = 0;
        layoutParams4.bottomToBottom = 0;
        addView(couponDescTagView, layoutParams4);
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(C357840Dtj.LIZIZ(10), -1);
        layoutParams5.leftToRight = getCouponDescTagView().getId();
        layoutParams5.topToTop = 0;
        layoutParams5.bottomToBottom = 0;
        addView(frameLayout, layoutParams5);
        TextView couponActionDescView = getCouponActionDescView();
        ConstraintLayout.LayoutParams layoutParams6 = new ConstraintLayout.LayoutParams(-2, -1);
        layoutParams6.leftToRight = frameLayout.getId();
        layoutParams6.topToTop = 0;
        layoutParams6.bottomToBottom = 0;
        addView(couponActionDescView, layoutParams6);
        View recoverView = getRecoverView();
        ConstraintLayout.LayoutParams layoutParams7 = new ConstraintLayout.LayoutParams(0, -1);
        layoutParams7.leftToRight = getCouponActionDescView().getId();
        layoutParams7.rightToLeft = eCDraweeView2.getId();
        layoutParams7.topToTop = 0;
        layoutParams7.bottomToBottom = 0;
        addView(recoverView, layoutParams7);
        ConstraintLayout.LayoutParams layoutParams8 = new ConstraintLayout.LayoutParams(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12));
        layoutParams8.leftToRight = getCouponActionDescView().getId();
        layoutParams8.topToTop = 0;
        layoutParams8.bottomToBottom = 0;
        addView(imageView, layoutParams8);
    }

    public final void D1(String discountMsg, String actionMsg, String couponId, String promotionId) {
        Intrinsics.checkNotNullParameter(discountMsg, "discountMsg");
        Intrinsics.checkNotNullParameter(actionMsg, "actionMsg");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        getCouponDescTagView().setText(discountMsg);
        getCouponActionDescView().setText(actionMsg);
        this.i = new C504530Jjk<>(C610130Npg.LIZ, new C608740NnR(couponId, promotionId));
    }
}

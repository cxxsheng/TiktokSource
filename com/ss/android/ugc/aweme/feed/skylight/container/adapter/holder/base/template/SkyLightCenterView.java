package com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.template;

import X.C018A;
import X.C0XNL;
import X.C142C;
import X.C217600lv;
import X.C2397141Ilx;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.EasyReflectKt;
import com.bytedance.commerce.base.view.ILayoutParamsEnv;
import com.bytedance.commerce.base.view.MarginLayoutParamsEnv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxCircleImageView;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.settings.FollowSkylightAvatarSizeOptExp;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SkylightLiveCircleView;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import defpackage.v2;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes36.dex */
public final class SkyLightCenterView extends FrameLayout {
    public final View a;
    public final ViewGroup b;
    public final CircleImageView c;
    public final FrameLayout d;
    public final SkylightLiveCircleView e;
    public final CircleImageView f;
    public final View g;
    public final ImageView h;
    public final FrameLayout i;
    public final LottieAnimationView j;
    public final int k;
    public final DuxCircleImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtGradientDrawableTextView f10080m;
    public final CircleImageView n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SkyLightCenterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getPreviewContainerPaddingSum() {
        return 6;
    }

    public final SkylightLiveCircleView getBorderCircle() {
        return this.e;
    }

    public final FrameLayout getPrimaryCoverMask() {
        return this.d;
    }

    public final CircleImageView getPrimaryCoverView() {
        return this.c;
    }

    public final View getTopRightTagView() {
        return this.l;
    }

    public final RadiusLayout getPreviewContainer() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ml5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (RadiusLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final int getPreviewContainerWidth() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, FollowSkylightAvatarSizeOptExp.LIZLLL + 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final int getPrimaryCoverViewLeft() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final int getPrimaryCoverViewWidth() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, FollowSkylightAvatarSizeOptExp.LIZLLL + 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.ada.hol.ba.tem.sky2", "com_ss_android_ugc_aweme_feed_skylight_container_adapter_holder_base_template_SkyLightCenterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZIZ(int i) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iDp2px;
        if (FollowSkylightAvatarSizeOptExp.LJFF - getPreviewContainerPaddingSum() > 0) {
            int iDp2px2 = UnitUtils.dp2px(r1 / 2);
            this.b.setPadding(iDp2px2, 0, iDp2px2, 0);
        }
        double d = i;
        double d2 = 60.0d + d;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b3c).getMeasuredWidth() == UnitUtils.dp2px(d2)) {
            return false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b3c);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            try {
                Constructor constructor = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
                Object[] objArr = new Object[1];
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = EasyReflectKt.__generateDefaultLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                objArr[0] = layoutParams;
                Object objNewInstance = constructor.newInstance(objArr);
                Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "constructor.newInstance(…tLayoutParams()\n        )");
                ILayoutParamsEnv iLayoutParamsEnv = (ILayoutParamsEnv) objNewInstance;
                MarginLayoutParamsEnv marginLayoutParamsEnv = (MarginLayoutParamsEnv) iLayoutParamsEnv;
                marginLayoutParamsEnv.setWidth(UnitUtils.dp2px(d2));
                marginLayoutParamsEnv.setHeight(UnitUtils.dp2px(d2));
                marginLayoutParamsEnv.setMarginTop(UnitUtils.dp2px(3.0d));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iLayoutParamsEnv.getTarget());
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.ada.hol.ba.tem.sky2", "chandres6uisi", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        SkylightLiveCircleView skylightLiveCircleView = this.e;
        try {
            Constructor constructor2 = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
            Object[] objArr2 = new Object[1];
            ViewGroup.LayoutParams layoutParams2 = skylightLiveCircleView.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = EasyReflectKt.__generateDefaultLayoutParams(skylightLiveCircleView);
            }
            objArr2[0] = layoutParams2;
            Object objNewInstance2 = constructor2.newInstance(objArr2);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance2, "constructor.newInstance(…tLayoutParams()\n        )");
            ILayoutParamsEnv iLayoutParamsEnv2 = (ILayoutParamsEnv) objNewInstance2;
            MarginLayoutParamsEnv marginLayoutParamsEnv2 = (MarginLayoutParamsEnv) iLayoutParamsEnv2;
            double d3 = 70.0d + d;
            marginLayoutParamsEnv2.setWidth(UnitUtils.dp2px(d3));
            marginLayoutParamsEnv2.setHeight(UnitUtils.dp2px(d3));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(skylightLiveCircleView, iLayoutParamsEnv2.getTarget());
        } catch (NoSuchMethodException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.sky.con.ada.hol.ba.tem.sky2", "chandres6uisi", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        CircleImageView circleImageView = this.f;
        try {
            Constructor constructor3 = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
            Object[] objArr3 = new Object[1];
            ViewGroup.LayoutParams layoutParams3 = circleImageView.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = EasyReflectKt.__generateDefaultLayoutParams(circleImageView);
            }
            objArr3[0] = layoutParams3;
            Object objNewInstance3 = constructor3.newInstance(objArr3);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance3, "constructor.newInstance(…tLayoutParams()\n        )");
            ILayoutParamsEnv iLayoutParamsEnv3 = (ILayoutParamsEnv) objNewInstance3;
            MarginLayoutParamsEnv marginLayoutParamsEnv3 = (MarginLayoutParamsEnv) iLayoutParamsEnv3;
            double d4 = d + 54.0d;
            marginLayoutParamsEnv3.setWidth(UnitUtils.dp2px(d4));
            marginLayoutParamsEnv3.setHeight(UnitUtils.dp2px(d4));
            marginLayoutParamsEnv3.setMarginLeft(UnitUtils.dp2px(16.0d));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleImageView, iLayoutParamsEnv3.getTarget());
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.sky.con.ada.hol.ba.tem.sky2", "chandres6uisi", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        View view = this.g;
        try {
            Constructor constructor4 = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
            Object[] objArr4 = new Object[1];
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            if (layoutParams4 == null) {
                layoutParams4 = EasyReflectKt.__generateDefaultLayoutParams(view);
            }
            objArr4[0] = layoutParams4;
            Object objNewInstance4 = constructor4.newInstance(objArr4);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance4, "constructor.newInstance(…tLayoutParams()\n        )");
            ILayoutParamsEnv iLayoutParamsEnv4 = (ILayoutParamsEnv) objNewInstance4;
            MarginLayoutParamsEnv marginLayoutParamsEnv4 = (MarginLayoutParamsEnv) iLayoutParamsEnv4;
            double d5 = 54.0d + d;
            marginLayoutParamsEnv4.setWidth(UnitUtils.dp2px(d5));
            marginLayoutParamsEnv4.setHeight(UnitUtils.dp2px(d5));
            marginLayoutParamsEnv4.setMarginLeft(UnitUtils.dp2px(16.0d));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, iLayoutParamsEnv4.getTarget());
        } catch (NoSuchMethodException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.sky.con.ada.hol.ba.tem.sky2", "chandres6uisi", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        ImageView imageView = this.h;
        try {
            Constructor constructor5 = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
            Object[] objArr5 = new Object[1];
            ViewGroup.LayoutParams layoutParams5 = imageView.getLayoutParams();
            if (layoutParams5 == null) {
                layoutParams5 = EasyReflectKt.__generateDefaultLayoutParams(imageView);
            }
            objArr5[0] = layoutParams5;
            Object objNewInstance5 = constructor5.newInstance(objArr5);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance5, "constructor.newInstance(…tLayoutParams()\n        )");
            ILayoutParamsEnv iLayoutParamsEnv5 = (ILayoutParamsEnv) objNewInstance5;
            MarginLayoutParamsEnv marginLayoutParamsEnv5 = (MarginLayoutParamsEnv) iLayoutParamsEnv5;
            marginLayoutParamsEnv5.setWidth(UnitUtils.dp2px(16.0d));
            marginLayoutParamsEnv5.setHeight(UnitUtils.dp2px(16.0d));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, iLayoutParamsEnv5.getTarget());
        } catch (NoSuchMethodException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.f.sky.con.ada.hol.ba.tem.sky2", "chandres6uisi", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
        }
        DmtGradientDrawableTextView dmtGradientDrawableTextView = this.f10080m;
        try {
            Constructor constructor6 = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
            Object[] objArr6 = new Object[1];
            ViewGroup.LayoutParams layoutParams6 = dmtGradientDrawableTextView.getLayoutParams();
            if (layoutParams6 == null) {
                layoutParams6 = EasyReflectKt.__generateDefaultLayoutParams(dmtGradientDrawableTextView);
            }
            objArr6[0] = layoutParams6;
            Object objNewInstance6 = constructor6.newInstance(objArr6);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance6, "constructor.newInstance(…tLayoutParams()\n        )");
            ILayoutParamsEnv iLayoutParamsEnv6 = (ILayoutParamsEnv) objNewInstance6;
            MarginLayoutParamsEnv marginLayoutParamsEnv6 = (MarginLayoutParamsEnv) iLayoutParamsEnv6;
            if (FollowSkylightAvatarSizeOptExp.LIZLLL > 0) {
                iDp2px = UnitUtils.dp2px(20.0d);
            } else {
                iDp2px = UnitUtils.dp2px(16.0d);
            }
            marginLayoutParamsEnv6.setHeight(iDp2px);
            marginLayoutParamsEnv6.setMarginTop(UnitUtils.dp2px(d + 48.0d));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtGradientDrawableTextView, iLayoutParamsEnv6.getTarget());
            return true;
        } catch (NoSuchMethodException e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.f.sky.con.ada.hol.ba.tem.sky2", "chandres6uisi", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
            return true;
        }
    }

    public final void LIZ(DmtGradientDrawableTextView dmtGradientDrawableTextView, C142C c142c) {
        int i;
        if (c142c != null) {
            if (c142c.LIZ) {
                i = 0;
            } else {
                i = 4;
            }
            dmtGradientDrawableTextView.setVisibility(i);
            if (c142c.LIZIZ) {
                int i2 = c142c.LIZJ;
                int i3 = c142c.LIZLLL;
                if (i2 > 0 && i3 != 0) {
                    dmtGradientDrawableTextView.c = i2;
                    dmtGradientDrawableTextView.b = i3;
                    GradientDrawable gradientDrawable = dmtGradientDrawableTextView.h;
                    if (gradientDrawable != null) {
                        gradientDrawable.setStroke(i2, i3);
                    }
                }
            } else {
                dmtGradientDrawableTextView.c = 0;
                dmtGradientDrawableTextView.b = 0;
                GradientDrawable gradientDrawable2 = dmtGradientDrawableTextView.h;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setStroke(0, 0);
                }
            }
            dmtGradientDrawableTextView.setCornerRadius(c142c.LJ);
            Integer num = c142c.LJFF;
            Integer num2 = c142c.LJI;
            if (num != null && num2 != null) {
                dmtGradientDrawableTextView.LJIL(num.intValue(), num2.intValue(), c142c.LJII);
            }
            String str = c142c.LJIIIIZZ;
            if (str == null) {
                str = "";
            }
            dmtGradientDrawableTextView.setText(str);
            if (FollowSkylightAvatarSizeOptExp.LIZLLL > 0) {
                dmtGradientDrawableTextView.setTextSize(10.0f);
            }
            Integer num3 = c142c.LJIIIZ;
            if (num3 != null) {
                dmtGradientDrawableTextView.setTextColor(num3.intValue());
            }
            if (c142c.LJIIJ != null) {
                dmtGradientDrawableTextView.setTextSize(0, r0.intValue());
            }
            this.e.setDrawCircle(true);
            this.i.setVisibility(8);
            this.j.removeAllAnimatorListeners();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SkyLightCenterView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        View viewInflate = (!C018A.LIZ || (viewInflate = C2397141Ilx.LIZIZ.LJJLIIIJJIZ(R.layout.__res_0x7f0d11da, this, true)) == null) ? FrameLayout.inflate(context, R.layout.__res_0x7f0d11da, this) : viewInflate;
        Intrinsics.checkNotNullExpressionValue(viewInflate, "run(...)");
        this.a = viewInflate;
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jqf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jc2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        CircleImageView circleImageView = (CircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = circleImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mlz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mnv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (SkylightLiveCircleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ml2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        CircleImageView circleImageView2 = (CircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f = circleImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ml3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nri);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ivq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1sw_res_0x7f0ab4b9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.j = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.k = R.drawable.__res_0x7f081fe4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3gt_res_0x7f0abf69);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        DuxCircleImageView duxCircleImageView = (DuxCircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.l = duxCircleImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1s2_res_0x7f0ab4bf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.f10080m = (DmtGradientDrawableTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3gx_res_0x7f0abf6d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.n = (CircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        setClipChildren(false);
        setClipToPadding(false);
        circleImageView.setBackgroundResource(R.drawable.__res_0x7f081fe4);
        circleImageView2.setBackgroundResource(R.drawable.__res_0x7f081fe4);
        if (C217600lv.LIZ) {
            ViewGroup.LayoutParams layoutParams = duxCircleImageView.getLayoutParams();
            layoutParams.width = (int) UIUtils.sp2px(context, 7.0f);
            layoutParams.height = (int) UIUtils.sp2px(context, 7.0f);
        }
    }
}

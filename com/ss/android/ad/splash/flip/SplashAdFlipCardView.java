package com.ss.android.ad.splash.flip;

import X.AbstractC21360818br;
import X.C0X7D;
import X.C0XNL;
import X.C21331618Tf;
import X.C21342218Xh;
import X.C21346118Yu;
import X.C21348218Zp;
import X.C21359518be;
import X.C21366018ch;
import X.C21368718d8;
import X.HandlerC21367418cv;
import X.InterfaceC21372118dg;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.flip.SplashAdFlipCardView;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SplashAdFlipCardView extends C21366018ch {
    public final C21359518be d;
    public float e;
    public int f;
    public final PointF g;
    public final PointF h;
    public HandlerC21367418cv i;
    public final List<Animatable> j;
    public Animator k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8335m;
    public final List<C21368718d8> n;
    public final FrameLayout o;
    public final LinearLayout p;
    public FrameLayout q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8336t;
    public boolean u;
    public Animator v;

    @Override // X.C21366018ch, X.C18ZR
    public final boolean LIZIZ() {
        return this.u;
    }

    private final Typeface getMCustomTypeface() {
        return (Typeface) this.f8335m.getValue();
    }

    private final Drawable getBackgroundDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#59000000")});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        HandlerC21367418cv handlerC21367418cv = this.i;
        if (handlerC21367418cv != null) {
            QmiHandler.removeMessages2(handlerC21367418cv, 1);
        }
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            ((Animatable) it.next()).stop();
        }
        Animator animator = this.k;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void LJIILIIL() {
        FrameLayout frameLayout = this.q;
        if (frameLayout == null) {
            return;
        }
        for (int childCount = frameLayout.getChildCount() - 1; -1 < childCount; childCount--) {
            Iterator it = ((ArrayList) this.n).iterator();
            while (true) {
                if (it.hasNext()) {
                    C21368718d8 c21368718d8 = (C21368718d8) it.next();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, childCount);
                    if (Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(), c21368718d8.LJII) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof FrameLayout)) {
                        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        if (viewGroup.getChildCount() > 0) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                            break;
                        }
                    }
                }
            }
        }
    }

    public final void LJIIL() {
        FrameLayout frameLayout;
        if (this.u && !this.s) {
            Iterator it = ((ArrayList) this.n).iterator();
            while (it.hasNext()) {
                C21368718d8 c21368718d8 = (C21368718d8) it.next();
                C21342218Xh c21342218Xh = c21368718d8.LJ;
                if (c21342218Xh != null && (frameLayout = this.q) != null) {
                    int iLJIJ = LJIJ(c21342218Xh.LIZIZ);
                    int iLJIJ2 = LJIJ(c21342218Xh.LIZJ);
                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLJIJ, iLJIJ2);
                    layoutParams.leftMargin = (LJIJ(c21368718d8.LIZIZ) + this.f) - (iLJIJ / 2);
                    layoutParams.topMargin = (frameLayout.getTop() + (frameLayout.getHeight() / 2)) - (iLJIJ2 / 2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
                    this.o.addView(frameLayout2);
                    FrameLayout frameLayout3 = new FrameLayout(getContext());
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iLJIJ, iLJIJ2);
                    layoutParams2.gravity = 16;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams2);
                    frameLayout2.addView(frameLayout3);
                    if (c21368718d8.LIZ == 1) {
                        LJIIJJI(frameLayout3, c21368718d8);
                    } else {
                        LJIIJ(frameLayout3, c21368718d8);
                    }
                    frameLayout3.setAlpha(0.0f);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout3, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(330L);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.18dU
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            SplashAdFlipCardView splashAdFlipCardView = this.a;
                            if (splashAdFlipCardView.u && !splashAdFlipCardView.f8336t) {
                                splashAdFlipCardView.f8336t = true;
                                splashAdFlipCardView.LJIIZILJ(1, 1000L);
                            }
                            this.a.LJIILIIL();
                        }
                    });
                    LJIIZILJ(4, 100L);
                    this.k = objectAnimatorOfFloat;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    C21348218Zp c21348218Zp = new C21348218Zp(context);
                    final ImageView imageViewLIZ = c21348218Zp.LIZ(null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, new FrameLayout.LayoutParams(iLJIJ, iLJIJ2));
                    frameLayout2.addView(imageViewLIZ);
                    LJIILJJIL(c21348218Zp, true, 1, c21342218Xh, new InterfaceC21372118dg() { // from class: X.18a6
                        @Override // X.InterfaceC21372118dg
                        public final void LIZIZ() {
                        }

                        @Override // X.InterfaceC21372118dg
                        public final void LIZLLL() {
                        }

                        @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                        public final void onSuccess(AdImageInfo imageInfo) {
                            Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                        }

                        @Override // X.InterfaceC21372118dg
                        public final void LIZ() {
                            imageViewLIZ.setVisibility(4);
                        }

                        @Override // X.InterfaceC21372118dg
                        public final void LIZJ(InterfaceC21355618b1 animatable) {
                            Intrinsics.checkNotNullParameter(animatable, "animatable");
                        }

                        @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                        public final void onFailed(String str, Throwable th) {
                            imageViewLIZ.setVisibility(4);
                        }
                    });
                }
            }
            this.s = true;
        }
    }

    public final int LJIJ(int i) {
        return C0X7D.LIZLLL(i / 3, this);
    }

    @Override // X.C21366018ch, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        long j;
        boolean z = false;
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 3) {
                        PointF pointF = this.g;
                        LJIILLIIL(pointF.x, pointF.y, motionEvent.getRawX(), motionEvent.getRawY(), false);
                        this.h.x = motionEvent.getRawX();
                        this.h.y = motionEvent.getRawY();
                    }
                } else {
                    float rawY = motionEvent.getRawY();
                    PointF pointF2 = this.g;
                    float f = pointF2.y;
                    if (rawY < f) {
                        double d = 2;
                        if (((float) Math.pow(pointF2.x - motionEvent.getRawX(), d)) + ((float) Math.pow(this.g.y - motionEvent.getRawY(), d)) >= this.e) {
                            if (!this.u) {
                                Animator animator = this.v;
                                if (animator != null && animator.isRunning()) {
                                    this.r = 2;
                                } else if (!((ArrayList) this.j).isEmpty()) {
                                    long j2 = 1200;
                                    long jCurrentTimeMillis = j2 - ((System.currentTimeMillis() - this.l) % j2);
                                    LJIIZILJ(2, jCurrentTimeMillis);
                                    if (jCurrentTimeMillis >= 50) {
                                        j = jCurrentTimeMillis - 50;
                                    }
                                    LJIIZILJ(3, j);
                                    this.u = true;
                                }
                                j = 0;
                                LJIIZILJ(3, j);
                                this.u = true;
                            }
                        } else {
                            PointF pointF3 = this.g;
                            LJIILLIIL(pointF3.x, pointF3.y, motionEvent.getRawX(), motionEvent.getRawY(), false);
                        }
                    } else {
                        LJIILLIIL(pointF2.x, f, motionEvent.getRawX(), motionEvent.getRawY(), false);
                    }
                    this.h.x = motionEvent.getRawX();
                    this.h.y = motionEvent.getRawY();
                }
            } else {
                this.g.x = motionEvent.getX();
                this.g.y = motionEvent.getY();
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.flip.SplashAdFlipCardView", "com_ss_android_ad_splash_flip_SplashAdFlipCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LJIILL(C21348218Zp c21348218Zp, C21342218Xh c21342218Xh) {
        String strLIZ = C21346118Yu.LIZ(c21342218Xh);
        if (strLIZ != null && strLIZ.length() > 0) {
            AdImageParams adImageParams = new AdImageParams();
            adImageParams.LIZJ = new File(strLIZ);
            c21348218Zp.LIZJ(adImageParams, null);
        }
    }

    public final void LJIIZILJ(int i, long j) {
        if (this.i == null) {
            final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.18cv
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public final void LJI(Message msg) {
                    Animator animator;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    int i2 = msg.what;
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4 && (animator = this.r.k) != null) {
                                    animator.start();
                                    return;
                                }
                                return;
                            }
                            this.r.LJIIL();
                            return;
                        }
                        Iterator it = ((ArrayList) this.r.j).iterator();
                        while (it.hasNext()) {
                            ((Animatable) it.next()).stop();
                        }
                        ((ArrayList) this.r.j).clear();
                        return;
                    }
                    SplashAdFlipCardView splashAdFlipCardView = this.r;
                    splashAdFlipCardView.u = false;
                    PointF pointF = splashAdFlipCardView.g;
                    float f = pointF.x;
                    float f2 = pointF.y;
                    PointF pointF2 = splashAdFlipCardView.h;
                    splashAdFlipCardView.LJIILLIIL(f, f2, pointF2.x, pointF2.y, true);
                }
            };
            QmiHandler.setName2(transmitHandler, "SplashAdFlipCardView_sendDelayMessage");
            this.i = (HandlerC21367418cv) transmitHandler;
        }
        HandlerC21367418cv handlerC21367418cv = this.i;
        if (handlerC21367418cv != null) {
            handlerC21367418cv.sendEmptyMessageDelayed(i, j);
        }
    }

    public SplashAdFlipCardView(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.d = complianceStyleProviderWrapper;
        this.e = 14400.0f;
        this.g = new PointF();
        this.h = new PointF();
        this.j = new ArrayList();
        this.f8335m = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(context, 150));
        this.n = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        this.o = frameLayout;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackground(getBackgroundDrawable());
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        this.p = linearLayout;
        this.r = 1;
    }

    public final void LJIIJJI(FrameLayout frameLayout, C21368718d8 c21368718d8) {
        float f;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C21348218Zp c21348218Zp = new C21348218Zp(context);
        View viewLIZ = c21348218Zp.LIZ(null);
        C21342218Xh c21342218Xh = c21368718d8.LJFF;
        if (c21342218Xh != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(LJIJ(c21342218Xh.LIZIZ), LJIJ(c21342218Xh.LIZJ));
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
            frameLayout.addView(viewLIZ);
            LJIILL(c21348218Zp, c21368718d8.LJFF);
        }
        TextView textView = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        textView.setText(c21368718d8.LIZJ);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        if (c21368718d8.LIZJ.length() < 4) {
            f = 38.0f;
        } else {
            f = 27.0f;
        }
        textView.setTextSize(1, f);
        textView.setTextColor(-1);
        frameLayout.addView(textView);
    }

    public final void LJIIJ(FrameLayout frameLayout, C21368718d8 c21368718d8) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C21348218Zp c21348218Zp = new C21348218Zp(context);
        ImageView imageViewLIZ = c21348218Zp.LIZ(ImageView.ScaleType.CENTER_CROP);
        C21342218Xh c21342218Xh = c21368718d8.LJI;
        if (c21342218Xh != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(LJIJ(c21342218Xh.LIZIZ), LJIJ(c21342218Xh.LIZJ));
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams);
            frameLayout.addView(imageViewLIZ);
        }
        String strLIZ = C21346118Yu.LIZ(c21368718d8.LJI);
        boolean z = false;
        if (strLIZ != null && strLIZ.length() > 0) {
            z = true;
        }
        if (z) {
            AdImageParams adImageParams = new AdImageParams();
            adImageParams.LIZJ = new File(strLIZ);
            IAdImageView iAdImageView = c21348218Zp.LIZIZ;
            if (iAdImageView != null) {
                iAdImageView.setCornersRadius(C0X7D.LIZIZ(8.0f, this));
                IAdImageView iAdImageView2 = c21348218Zp.LIZIZ;
                if (iAdImageView2 != null) {
                    iAdImageView2.display(adImageParams, null);
                }
            }
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        C21348218Zp c21348218Zp2 = new C21348218Zp(context2);
        ImageView imageViewLIZ2 = c21348218Zp2.LIZ(null);
        C21342218Xh c21342218Xh2 = c21368718d8.LJFF;
        if (c21342218Xh2 != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(LJIJ(c21342218Xh2.LIZIZ), LJIJ(c21342218Xh2.LIZJ));
            layoutParams2.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ2, layoutParams2);
            frameLayout.addView(imageViewLIZ2);
            LJIILL(c21348218Zp2, c21368718d8.LJFF);
        }
    }

    public static void LJIILJJIL(C21348218Zp c21348218Zp, boolean z, int i, C21342218Xh c21342218Xh, InterfaceC21372118dg interfaceC21372118dg) {
        String strLIZ = C21346118Yu.LIZ(c21342218Xh);
        if (strLIZ == null) {
            return;
        }
        AdImageParams adImageParams = new AdImageParams();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(strLIZ);
        adImageParams.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
        adImageParams.LJI = i;
        adImageParams.LJII = z;
        c21348218Zp.LIZIZ(interfaceC21372118dg, adImageParams);
    }

    public final void LJIILLIIL(float f, float f2, float f3, float f4, boolean z) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "slide");
        HashMap<String, Object> map2 = new HashMap<>();
        if (z) {
            map2.put("trigger_method", "slide_up");
            map2.put("is_card", 1);
            AbstractC21360818br mEventCallBack = getMEventCallBack();
            if (mEventCallBack != null) {
                mEventCallBack.LJI(null, new PointF(f, f2), map, map2, 3);
            }
        } else {
            AbstractC21360818br mEventCallBack2 = getMEventCallBack();
            if (mEventCallBack2 != null) {
                mEventCallBack2.LJFF(new PointF(f, f2), null, null);
            }
        }
        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
        C21331618Tf.LIZ().getClass();
        SplashMonitorEventManager.LJFF((int) (f3 - f), (int) (f4 - f2), 2, z);
    }
}

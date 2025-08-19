package com.ss.android.ad.splash.parallax;

import X.AbstractC21360818br;
import X.AbstractViewOnTouchListenerC21355118aw;
import X.C0X7D;
import X.C0XNL;
import X.C18WZ;
import X.C21342318Xi;
import X.C21346118Yu;
import X.C21348218Zp;
import X.C21349118Zy;
import X.C21353718ai;
import X.C21354418ap;
import X.C21354918au;
import X.C21355218ax;
import X.C21355518b0;
import X.C21359518be;
import X.C21366018ch;
import X.C21369918dK;
import X.C2198208cb;
import X.C2222208gT;
import X.C847520X6l;
import X.InterfaceC21349318a0;
import X.InterfaceC21354118am;
import X.InterfaceC21372118dg;
import Y.ACListenerS81S0100000_44;
import Y.ARunnableS356S0100000_20;
import Y.ARunnableS380S0100000_44;
import Y.AUListenerS0S0100001_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ad.splash.parallax.SplashParallaxStyleView;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SplashParallaxStyleView extends C21366018ch implements SensorEventListener {
    public static final /* synthetic */ int w = 0;
    public final Lazy d;
    public MediaPlayer e;
    public ImageView f;
    public ImageView g;
    public RelativeLayout h;
    public TextView i;
    public final Lazy j;
    public final Lazy k;
    public C21355218ax l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f8338m;
    public ImageView n;
    public final Lazy o;
    public C21354918au p;
    public final Lazy q;
    public final int[] r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f8339t;
    public long u;
    public long v;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    private final InterfaceC21349318a0 getSensorCallback() {
        return new InterfaceC21349318a0() { // from class: X.18at
            @Override // X.InterfaceC21349318a0
            public final void LIZIZ() {
                SplashParallaxStyleView splashParallaxStyleView = this.LIZ;
                splashParallaxStyleView.s = true;
                splashParallaxStyleView.LJIIL();
            }

            @Override // X.InterfaceC21349318a0
            public final void LIZ(float f, float f2) {
                SplashParallaxStyleView splashParallaxStyleView = this.LIZ;
                ImageView imageView = splashParallaxStyleView.f;
                if (imageView != null) {
                    float translationX = imageView.getTranslationX();
                    float f3 = CameraPositionSearchWaitTime.DEFAULT;
                    imageView.scrollTo((int) (translationX - (f3 * f2)), (int) (imageView.getTranslationY() - (f3 * f)));
                }
                ImageView imageView2 = splashParallaxStyleView.g;
                if (imageView2 != null) {
                    float translationX2 = imageView2.getTranslationX();
                    float f4 = CameraPositionSearchWaitTime.DEFAULT;
                    imageView2.scrollTo((int) (translationX2 + (f2 * f4)), (int) (imageView2.getTranslationY() + (f4 * f)));
                }
            }
        };
    }

    @Override // X.C21366018ch, X.C18ZR
    public final void LJII() {
        getMParallaxStrategy().LJFF(this);
    }

    private final Handler getMHandler() {
        return (Handler) this.q.getValue();
    }

    private final InterfaceC21354118am getMParallaxStrategy() {
        return (InterfaceC21354118am) this.o.getValue();
    }

    private final float getMStyleViewHeight() {
        return ((Number) this.k.getValue()).floatValue();
    }

    private final float getMStyleViewWidth() {
        return ((Number) this.j.getValue()).floatValue();
    }

    private final Vibrator getMVibrator() {
        return (Vibrator) this.d.getValue();
    }

    @Override // X.C21366018ch, X.C18ZR
    public final boolean LIZIZ() {
        C21355218ax c21355218ax = this.l;
        if (c21355218ax != null && c21355218ax.isRunning()) {
            return true;
        }
        return false;
    }

    @Override // X.C21366018ch, X.C18ZR
    public final void LIZJ() {
        getMParallaxStrategy().LJFF(this);
        if (this.s) {
            this.v = System.currentTimeMillis();
            getMHandler().sendEmptyMessageDelayed(1, this.f8339t - this.u);
        }
    }

    public final void LJIILL() {
        this.v = 0L;
        this.u = 0L;
        this.s = false;
        getMParallaxStrategy().LIZLLL();
    }

    private final Pair<C21348218Zp, ImageView> getParallaxImageView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C21348218Zp c21348218Zp = new C21348218Zp(context);
        ImageView imageViewLIZ = c21348218Zp.LIZ(ImageView.ScaleType.CENTER_CROP);
        float f = 400;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (getMStyleViewWidth() + f), (int) (getMStyleViewHeight() + f));
        layoutParams.setMargins(-200, -200, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams);
        addView(imageViewLIZ);
        return new Pair<>(c21348218Zp, imageViewLIZ);
    }

    @Override // X.C21366018ch, X.C18ZR
    public final void LJ() {
        if (this.s) {
            this.u += System.currentTimeMillis() - this.v;
            QmiHandler.removeMessages2(getMHandler(), 1);
        } else {
            LJIILL();
        }
        getMParallaxStrategy().LJII(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C21369918dK c21369918dK;
        super.onDetachedFromWindow();
        getMParallaxStrategy().LJII(this);
        C21354918au c21354918au = this.p;
        if (c21354918au != null && (c21369918dK = (C21369918dK) c21354918au.f.getValue()) != null) {
            c21369918dK.LIZJ();
        }
        ImageView imageView = this.n;
        if (imageView != null) {
            Object drawable = imageView.getDrawable();
            if (drawable != null && (drawable instanceof Animatable)) {
                Animatable animatable = (Animatable) drawable;
                if (animatable.isRunning()) {
                    animatable.stop();
                }
            }
            imageView.setImageDrawable(null);
        }
    }

    public final void LJIIL() {
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJ("twist", null, null);
        }
        C21355218ax c21355218ax = this.l;
        if (c21355218ax != null) {
            c21355218ax.start();
        }
        C18WZ.LIZIZ().execute(new ARunnableS380S0100000_44(this, 17));
        if (getMVibrator().hasVibrator()) {
            if (Build.VERSION.SDK_INT >= 26) {
                getMVibrator().vibrate(VibrationEffect.createOneShot(300L, 250));
            } else {
                getMVibrator().vibrate(300L);
            }
        }
        this.v = System.currentTimeMillis();
        getMHandler().sendEmptyMessageDelayed(1, this.f8339t - this.u);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getMParallaxStrategy().LJI(event, this.s, this.r);
    }

    @Override // X.C21366018ch, X.C18ZR
    public final void LJFF(int i) {
        getMParallaxStrategy().LJII(this);
        getMParallaxStrategy().LJ();
        getMVibrator().cancel();
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        QmiHandler.removeMessages2(getMHandler(), 1);
    }

    public final void LJIIJJI(boolean z) {
        HashMap<String, Object> map;
        if (z) {
            map = new HashMap<>();
            map.put("trigger_method", "twist");
        } else {
            map = null;
        }
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJI(null, new PointF(0.0f, 0.0f), new HashMap<>(), map, 0);
        }
    }

    @Override // X.C21366018ch, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.parallax.SplashParallaxStyleView", "com_ss_android_ad_splash_parallax_SplashParallaxStyleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v29, types: [X.18ap] */
    /* JADX WARN: Type inference failed for: r2v9, types: [X.049H, android.view.View] */
    public final boolean LJIIJ(final C21353718ai parallaxAreaData) throws Throwable {
        Typeface typefaceCreate;
        boolean z;
        float f;
        ImageView.ScaleType scaleType;
        Intrinsics.checkNotNullParameter(parallaxAreaData, "parallaxAreaData");
        this.f8339t = parallaxAreaData.LJIILJJIL;
        int[] iArr = this.r;
        iArr[0] = parallaxAreaData.LJ;
        iArr[1] = parallaxAreaData.LJFF;
        iArr[2] = parallaxAreaData.LJI;
        int i = parallaxAreaData.LIZ;
        if (i != 0) {
            if (i == 1) {
                String strLIZ = C21346118Yu.LIZ(parallaxAreaData.LIZLLL);
                if (C21342318Xi.LJ(strLIZ)) {
                    Pair<C21348218Zp, ImageView> parallaxImageView = getParallaxImageView();
                    this.f = parallaxImageView.getSecond();
                    C21348218Zp first = parallaxImageView.getFirst();
                    parallaxImageView.getSecond();
                    LJIILJJIL(first, strLIZ, new IAdImageDisplayListener() { // from class: X.18aq
                        @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                        public final void onSuccess(AdImageInfo imageInfo) {
                            Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                        }

                        @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                        public final void onFailed(String str, Throwable th) {
                            SplashParallaxStyleView splashParallaxStyleView = this.LIZ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(splashParallaxStyleView, splashParallaxStyleView.f);
                            this.LIZ.f = null;
                        }
                    });
                    HashMap<String, Object> map = new HashMap<>();
                    map.put("refer", "twist_fancy_material");
                    AbstractC21360818br mEventCallBack = getMEventCallBack();
                    if (mEventCallBack != null) {
                        mEventCallBack.LJ("othershow", map, null);
                    }
                }
            }
        } else {
            String strLIZ2 = C21346118Yu.LIZ(parallaxAreaData.LIZLLL);
            String strLIZ3 = C21346118Yu.LIZ(parallaxAreaData.LIZJ);
            String strLIZ4 = C21346118Yu.LIZ(parallaxAreaData.LIZIZ);
            if (C21342318Xi.LJ(strLIZ2) && C21342318Xi.LJ(strLIZ3) && C21342318Xi.LJ(strLIZ4)) {
                Pair<C21348218Zp, ImageView> parallaxImageView2 = getParallaxImageView();
                this.g = parallaxImageView2.getSecond();
                C21348218Zp first2 = parallaxImageView2.getFirst();
                parallaxImageView2.getSecond();
                LJIILJJIL(first2, strLIZ4, new IAdImageDisplayListener() { // from class: X.18ar
                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onSuccess(AdImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onFailed(String str, Throwable th) {
                        SplashParallaxStyleView splashParallaxStyleView = this.LIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(splashParallaxStyleView, splashParallaxStyleView.g);
                        this.LIZ.g = null;
                    }
                });
                final Pair<C21348218Zp, ImageView> parallaxImageView3 = getParallaxImageView();
                C21348218Zp first3 = parallaxImageView3.getFirst();
                parallaxImageView3.getSecond();
                LJIILJJIL(first3, strLIZ3, new IAdImageDisplayListener() { // from class: X.18a2
                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onSuccess(AdImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onFailed(String str, Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, parallaxImageView3.getSecond());
                    }
                });
                Pair<C21348218Zp, ImageView> parallaxImageView4 = getParallaxImageView();
                this.f = parallaxImageView4.getSecond();
                C21348218Zp first4 = parallaxImageView4.getFirst();
                parallaxImageView4.getSecond();
                LJIILJJIL(first4, strLIZ2, new IAdImageDisplayListener() { // from class: X.18as
                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onSuccess(AdImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onFailed(String str, Throwable th) {
                        SplashParallaxStyleView splashParallaxStyleView = this.LIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(splashParallaxStyleView, splashParallaxStyleView.f);
                        this.LIZ.f = null;
                    }
                });
                HashMap<String, Object> map2 = new HashMap<>();
                map2.put("refer", "twist_fancy_material");
                AbstractC21360818br mEventCallBack2 = getMEventCallBack();
                if (mEventCallBack2 != null) {
                    mEventCallBack2.LJ("othershow", map2, null);
                }
            }
        }
        int i2 = parallaxAreaData.LJIILLIIL;
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                String strLIZ5 = C21346118Yu.LIZ(parallaxAreaData.LJIIIIZZ);
                String strLIZ6 = C21346118Yu.LIZ(parallaxAreaData.LJIIJ);
                float fLIZIZ = C2198208cb.LIZIZ(getContext(), 20.0f);
                float mStyleViewWidth = getMStyleViewWidth() * parallaxAreaData.LJIIJJI.x;
                float mStyleViewHeight = getMStyleViewHeight() * parallaxAreaData.LJIIJJI.y;
                Context context = getContext();
                if (z) {
                    f = 132.0f;
                } else {
                    f = 120.0f;
                }
                int iLIZIZ = (int) C2198208cb.LIZIZ(context, f);
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                relativeLayout.setAlpha(0.0f);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZIZ, iLIZIZ);
                float f2 = iLIZIZ / 2;
                layoutParams.setMargins((int) (mStyleViewWidth - f2), (int) ((mStyleViewHeight - f2) + fLIZIZ), 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(C21342318Xi.LJIILIIL(parallaxAreaData.LJIIL, "#BF161823"));
                relativeLayout.setBackground(gradientDrawable);
                this.h = relativeLayout;
                if (z) {
                    relativeLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.18an
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                            SplashParallaxStyleView this$0 = this.a;
                            C21353718ai parallaxAreaData2 = parallaxAreaData;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            Intrinsics.checkNotNullParameter(parallaxAreaData2, "$parallaxAreaData");
                            this$0.p = new C21354918au(new Region(i3, i4, i5, i6), this$0, this$0.getContext(), parallaxAreaData2.LJJ);
                        }
                    });
                    LJIILLIIL(relativeLayout, parallaxAreaData.LJJ);
                }
                addView(relativeLayout);
                ALambdaS267S0300000_44 aLambdaS267S0300000_44 = new ALambdaS267S0300000_44(this, parallaxAreaData, relativeLayout, 2);
                if (C18WZ.LIZLLL().LJJIJIL && Build.VERSION.SDK_INT >= 28) {
                    ImageView imageView = new ImageView(getContext());
                    aLambdaS267S0300000_44.invoke(imageView);
                    this.n = imageView;
                    if (strLIZ5 != null) {
                        ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(getContext().getContentResolver(), Uri.fromFile(new File(strLIZ5)));
                        Intrinsics.checkNotNullExpressionValue(sourceCreateSource, "createSource(context.con…fromFile(File(filePath)))");
                        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceCreateSource);
                        Intrinsics.checkNotNullExpressionValue(drawableDecodeDrawable, "decodeDrawable(source)");
                        imageView.setImageDrawable(drawableDecodeDrawable);
                        if (drawableDecodeDrawable instanceof Animatable) {
                            ((Animatable) drawableDecodeDrawable).start();
                        }
                    }
                    scaleType = null;
                } else {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    C21348218Zp c21348218Zp = new C21348218Zp(context2);
                    scaleType = null;
                    aLambdaS267S0300000_44.invoke(c21348218Zp.LIZ(null));
                    LJIILIIL(c21348218Zp, strLIZ5, true, null);
                }
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                C21348218Zp c21348218Zp2 = new C21348218Zp(context3);
                ImageView imageViewLIZ = c21348218Zp2.LIZ(scaleType);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) C2198208cb.LIZIZ(imageViewLIZ.getContext(), 58.0f), (int) C2198208cb.LIZIZ(imageViewLIZ.getContext(), 14.0f));
                layoutParams2.addRule(14);
                layoutParams2.topMargin = (int) C2198208cb.LIZIZ(imageViewLIZ.getContext(), 64.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams2);
                imageViewLIZ.setAlpha(parallaxAreaData.LJIILL);
                imageViewLIZ.setId(R.id.ytf);
                SceneContextHookUtil.setViewInvokePoint(imageViewLIZ, "com.ss.android.ad.splash.parallax.SplashParallaxStyleView.attachGuideIconView()");
                relativeLayout.addView(imageViewLIZ);
                LJIILIIL(c21348218Zp2, strLIZ6, false, new InterfaceC21372118dg() { // from class: X.18ap
                    @Override // X.InterfaceC21372118dg
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC21372118dg
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC21372118dg
                    public final void LIZLLL() {
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onFailed(String str, Throwable th) {
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onSuccess(AdImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                    }

                    @Override // X.InterfaceC21372118dg
                    public final void LIZJ(InterfaceC21355618b1 animatable) {
                        Intrinsics.checkNotNullParameter(animatable, "animatable");
                        SplashParallaxStyleView splashParallaxStyleView = this.LIZ;
                        C21355218ax c21355218ax = new C21355218ax(animatable);
                        splashParallaxStyleView.l = c21355218ax;
                        if (splashParallaxStyleView.s) {
                            c21355218ax.start();
                        }
                    }
                });
                TextView textView = new TextView(getContext());
                int i3 = parallaxAreaData.LJIIZILJ;
                String str = parallaxAreaData.LJII;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                if (1 <= i3 && i3 < length) {
                    String strSubstring = str.substring(0, i3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb.append(strSubstring);
                    sb.append("\n");
                    String strSubstring2 = str.substring(i3, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb.append(strSubstring2);
                } else {
                    sb.append(str);
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "sv.toString()");
                textView.setText(string);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061a95));
                textView.setTextSize(1, 12.0f);
                textView.setShadowLayer(3.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DA000000"));
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams3.addRule(14);
                layoutParams3.addRule(3, R.id.ytf);
                layoutParams3.topMargin = (int) C2198208cb.LIZIZ(getContext(), 11.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
                if (z) {
                    textView.setGravity(17);
                }
                relativeLayout.addView(textView);
                TextView textView2 = new TextView(getContext());
                textView2.setSingleLine(true);
                textView2.setText(parallaxAreaData.LJIILIIL);
                textView.setTextSize(1, 12.0f);
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getContext().getResources(), R.color.__res_0x7f061a95));
                textView2.setShadowLayer(3.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DA000000"));
                this.i = textView2;
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                textView2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                layoutParams4.topMargin = (int) (mStyleViewHeight + f2 + C2198208cb.LIZIZ(getContext(), 12.0f));
                layoutParams4.leftMargin = (int) (mStyleViewWidth - (textView2.getMeasuredWidth() / 2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams4);
                addView(textView2);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(fLIZIZ, relativeLayout, 9));
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.start();
                this.f8338m = valueAnimatorOfFloat;
            } else {
                String strLIZ7 = C21346118Yu.LIZ(parallaxAreaData.LJIIIIZZ);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams5.gravity = 81;
                layoutParams5.setMargins(C0X7D.LIZLLL(18, this), 0, C0X7D.LIZLLL(18, this), 0);
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "context");
                final C847520X6l c847520X6l = new C847520X6l(context4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c847520X6l, layoutParams5);
                String boldTip = parallaxAreaData.LJII;
                String tips = parallaxAreaData.LJIILIIL;
                Intrinsics.checkNotNullParameter(boldTip, "boldTip");
                Intrinsics.checkNotNullParameter(tips, "tips");
                TextView textView3 = new TextView(c847520X6l.getContext());
                RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams6.addRule(14);
                layoutParams6.addRule(2, R.id.ytg);
                layoutParams6.setMargins(0, 0, 0, C0X7D.LIZLLL(4, textView3));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams6);
                textView3.setTextSize(1, 19.0f);
                textView3.setTextColor(-1);
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 28) {
                    typefaceCreate = Typeface.create(Typeface.DEFAULT, LivePhotoEditExperiments.DEFAULT, false);
                } else {
                    typefaceCreate = Typeface.DEFAULT_BOLD;
                }
                textView3.setTypeface(typefaceCreate);
                textView3.setSingleLine(true);
                textView3.setText(boldTip);
                textView3.setId(R.id.yti);
                SceneContextHookUtil.setViewInvokePoint(textView3, "com.ss.android.ad.splash.parallax.ParallaxRippleCircleButton.bindData()");
                c847520X6l.addView(textView3);
                View view = new View(c847520X6l.getContext());
                RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(0, 0);
                layoutParams7.addRule(13);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams7);
                view.setId(R.id.ytg);
                SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ad.splash.parallax.ParallaxRippleCircleButton.bindData()");
                c847520X6l.addView(view);
                TextView textView4 = new TextView(c847520X6l.getContext());
                textView4.setTextSize(1, 13.0f);
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams8.addRule(14);
                layoutParams8.addRule(3, R.id.ytg);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, layoutParams8);
                textView4.setText(tips);
                textView4.setSingleLine(true);
                if (i4 >= 28) {
                    Typeface.create(Typeface.DEFAULT, LivePhotoEditExperiments.DEFAULT, false);
                }
                textView4.setId(R.id.yth);
                SceneContextHookUtil.setViewInvokePoint(textView4, "com.ss.android.ad.splash.parallax.ParallaxRippleCircleButton.bindData()");
                c847520X6l.addView(textView4);
                c847520X6l.addView(c847520X6l.x);
                TimonTransmit.android_view_View_post(c847520X6l, new ARunnableS356S0100000_20(c847520X6l, 7));
                final Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "context");
                final ?? r2 = new View(context5) { // from class: X.049H
                    public final Paint a;
                    public final int b;
                    public final int c;

                    @Override // android.view.View
                    public final void onDraw(Canvas canvas) {
                        if (canvas != null) {
                            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(context5, "context");
                        new LinkedHashMap();
                        super(context5, null, 0);
                        this.a = new Paint(1);
                        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000");
                        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000");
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
                                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.parallax.MaskGradientView", "com_ss_android_ad_splash_parallax_MaskGradientView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // android.view.View
                    public final void onSizeChanged(int i5, int i6, int i7, int i8) {
                        super.onSizeChanged(i5, i6, i7, i8);
                        this.a.setShader(new LinearGradient(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, getHeight(), this.b, this.c, Shader.TileMode.CLAMP));
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, new FrameLayout.LayoutParams(-1, 0));
                c847520X6l.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.18ak
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                        FrameLayout.LayoutParams layoutParams9;
                        C847520X6l buttonView = c847520X6l;
                        C049H maskGradientView = r2;
                        SplashParallaxStyleView this$0 = this;
                        C21353718ai parallaxAreaData2 = parallaxAreaData;
                        Intrinsics.checkNotNullParameter(buttonView, "$buttonView");
                        Intrinsics.checkNotNullParameter(maskGradientView, "$maskGradientView");
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(parallaxAreaData2, "$parallaxAreaData");
                        float translationY = i6 + buttonView.getTranslationY();
                        ViewGroup.LayoutParams layoutParams10 = maskGradientView.getLayoutParams();
                        if (layoutParams10 instanceof FrameLayout.LayoutParams) {
                            layoutParams9 = (FrameLayout.LayoutParams) layoutParams10;
                            if (layoutParams9 != null) {
                                layoutParams9.topMargin = (int) translationY;
                                layoutParams9.height = i8 - i6;
                            }
                        } else {
                            layoutParams9 = null;
                        }
                        Region region = new Region(buttonView.getTouchRegionInView());
                        region.translate(i5, (int) translationY);
                        this$0.p = new C21354918au(region, this$0, this$0.getContext(), parallaxAreaData2.LJJ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(maskGradientView, layoutParams9);
                    }
                });
                C21348218Zp imageViewWrapper = c847520X6l.getImageViewWrapper();
                c847520X6l.getImageView();
                LJIILIIL(imageViewWrapper, strLIZ7, true, null);
                addView(r2);
                addView(c847520X6l);
                LJIILLIIL(c847520X6l, parallaxAreaData.LJJ);
            }
        } else {
            String strLIZ8 = C21346118Yu.LIZ(parallaxAreaData.LJIIIZ);
            FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams9.setMargins(0, 0, 0, (int) (getMStyleViewHeight() * 0.12f));
            layoutParams9.gravity = 81;
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "context");
            C2222208gT c2222208gT = new C2222208gT(context6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2222208gT, layoutParams9);
            c2222208gT.LIZ(parallaxAreaData.LJII, parallaxAreaData.LJIILIIL);
            c2222208gT.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.18ao
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                    SplashParallaxStyleView this$0 = this.a;
                    C21353718ai parallaxAreaData2 = parallaxAreaData;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(parallaxAreaData2, "$parallaxAreaData");
                    this$0.p = new C21354918au(new Region(i5, i6, i7, i8), this$0, this$0.getContext(), parallaxAreaData2.LJJ);
                }
            });
            C21348218Zp optimizedImageViewWrapper = c2222208gT.getOptimizedImageViewWrapper();
            c2222208gT.getOptimizedImageView();
            LJIILIIL(optimizedImageViewWrapper, strLIZ8, true, null);
            addView(c2222208gT);
            LJIILLIIL(c2222208gT, parallaxAreaData.LJJ);
        }
        boolean zLIZ = getMParallaxStrategy().LIZ(new C21349118Zy(parallaxAreaData.LJIJ, parallaxAreaData.LJIJI, parallaxAreaData.LJIJJ, parallaxAreaData.LJIL, parallaxAreaData.LJIJJLI, parallaxAreaData.LJJI), this, this);
        getMParallaxStrategy().LIZIZ(getSensorCallback());
        getMParallaxStrategy().LIZJ(this);
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bind parallax style view, register sensor result = ");
        sb2.append(zLIZ);
        splashAdLogger.aLogI("BDASplashParallaxStrategy", StringBuilderCache.release(sb2), 0L);
        return zLIZ;
    }

    public final void LJIILLIIL(View view, C21355518b0 c21355518b0) {
        if (c21355518b0 != null && c21355518b0.LIZ) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS81S0100000_44(this, 5));
    }

    public SplashParallaxStyleView(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(107));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 62));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 61));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 60));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new AbstractViewOnTouchListenerC21355118aw() { // from class: X.18av
            @Override // X.AbstractViewOnTouchListenerC21355118aw
            public final boolean LIZ(MotionEvent event, View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(event, "event");
                C21354918au c21354918au = this.b.p;
                if (c21354918au != null) {
                    return c21354918au.onTouch(v, event);
                }
                return false;
            }
        });
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 59));
        this.r = new int[]{-1, -1, -1};
    }

    public static void LJIILJJIL(C21348218Zp c21348218Zp, String str, IAdImageDisplayListener iAdImageDisplayListener) throws Throwable {
        if (str == null) {
            return;
        }
        AdImageParams adImageParams = new AdImageParams();
        adImageParams.LIZJ = new File(str);
        if (c21348218Zp != null) {
            c21348218Zp.LIZJ(adImageParams, iAdImageDisplayListener);
        }
    }

    public static void LJIILIIL(C21348218Zp c21348218Zp, String str, boolean z, C21354418ap c21354418ap) {
        if (str == null) {
            return;
        }
        AdImageParams adImageParams = new AdImageParams();
        adImageParams.LJI = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        adImageParams.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
        adImageParams.LJII = z;
        if (c21348218Zp != null) {
            c21348218Zp.LIZIZ(c21354418ap, adImageParams);
        }
    }
}

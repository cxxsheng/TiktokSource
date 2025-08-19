package com.ss.android.ad.splash.creative;

import X.C0XNL;
import X.C18YK;
import X.C21342218Xh;
import X.C21342318Xi;
import X.C21375918eI;
import X.InterfaceC21376018eJ;
import Y.AUListenerS232S0200000_44;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CreativeElementContainerView extends View {
    public final C18YK a;
    public AnimatorSet b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final ArrayList<C21375918eI> g;
    public InterfaceC21376018eJ h;

    private final Matrix getMBitmapMatrix() {
        return (Matrix) this.f.getValue();
    }

    private final int getMScreenHeight() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final int getMScreenWidth() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final float getXSideMargin() {
        return ((Number) this.e.getValue()).floatValue();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null && !animatorSet.isRunning()) {
            animatorSet.start();
        }
    }

    public final void setOnElementClickListener(InterfaceC21376018eJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Iterator<C21375918eI> it = this.g.iterator();
        while (it.hasNext()) {
            C21375918eI next = it.next();
            Bitmap bitmap = next.LJFF;
            if (bitmap != null) {
                if (next.LJI == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    getMBitmapMatrix().reset();
                    getMBitmapMatrix().setTranslate(next.LIZ, next.LIZIZ);
                    getMBitmapMatrix().preRotate(next.LJI, next.LIZJ / 2, next.LIZLLL / 2);
                    canvas.drawBitmap(bitmap, getMBitmapMatrix(), null);
                } else {
                    canvas.drawBitmap(bitmap, next.LIZ, next.LIZIZ, (Paint) null);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        boolean zOnTouchEvent = true;
        if (action != 0) {
            if (action != 1) {
                zOnTouchEvent = super.onTouchEvent(event);
            } else {
                float x = event.getX();
                float y = event.getY();
                Iterator<C21375918eI> it = this.g.iterator();
                while (true) {
                    if (it.hasNext()) {
                        C21375918eI next = it.next();
                        float f = next.LIZ;
                        if (x >= f && x <= f + next.LIZJ) {
                            float f2 = next.LIZIZ;
                            if (y >= f2 && y <= f2 + next.LIZLLL) {
                                InterfaceC21376018eJ interfaceC21376018eJ = this.h;
                                if (interfaceC21376018eJ != null) {
                                    interfaceC21376018eJ.LIZ(new PointF(x, y));
                                }
                            }
                        }
                    } else {
                        InterfaceC21376018eJ interfaceC21376018eJ2 = this.h;
                        if (interfaceC21376018eJ2 != null) {
                            interfaceC21376018eJ2.LIZIZ(new PointF(x, y));
                        }
                        zOnTouchEvent = false;
                    }
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.creative.CreativeElementContainerView", "com_ss_android_ad_splash_creative_CreativeElementContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CreativeElementContainerView(Context context, C18YK mCreativeInfo, C21342218Xh mDefaultCreativeImage) {
        String strLJIILJJIL;
        int i;
        int i2;
        int i3;
        String strLJIILJJIL2;
        int i4;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        int i5;
        float f;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mCreativeInfo, "mCreativeInfo");
        Intrinsics.checkNotNullParameter(mDefaultCreativeImage, "mDefaultCreativeImage");
        new LinkedHashMap();
        super(context);
        this.a = mCreativeInfo;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 249));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 248));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(this, context, 3));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(106));
        this.g = CollectionsKt__CollectionsKt.arrayListOf(new C21375918eI(), new C21375918eI(), new C21375918eI(), new C21375918eI(), new C21375918eI(), new C21375918eI());
        int i6 = mCreativeInfo.LJIIIIZZ;
        if (i6 != 1) {
            if (i6 != 2) {
                strLJIILJJIL = C21342318Xi.LJIILJJIL(mDefaultCreativeImage.LIZLLL);
                i = mDefaultCreativeImage.LIZIZ;
                i2 = mDefaultCreativeImage.LIZJ;
            } else {
                C21342218Xh c21342218Xh = mCreativeInfo.LJFF;
                if (c21342218Xh != null) {
                    strLJIILJJIL = C21342318Xi.LJIILJJIL(c21342218Xh.LIZLLL);
                    i = c21342218Xh.LIZIZ;
                    i2 = c21342218Xh.LIZJ;
                } else {
                    return;
                }
            }
            i3 = 0;
            i4 = 0;
            strLJIILJJIL2 = null;
        } else {
            strLJIILJJIL = C21342318Xi.LJIILJJIL(mDefaultCreativeImage.LIZLLL);
            i = mDefaultCreativeImage.LIZIZ;
            i2 = mDefaultCreativeImage.LIZJ;
            C21342218Xh c21342218Xh2 = mCreativeInfo.LJFF;
            if (c21342218Xh2 != null) {
                strLJIILJJIL2 = C21342318Xi.LJIILJJIL(c21342218Xh2.LIZLLL);
                i4 = c21342218Xh2.LIZIZ;
                i3 = c21342218Xh2.LIZJ;
            } else {
                i3 = 0;
                strLJIILJJIL2 = null;
                i4 = 0;
            }
        }
        if (strLJIILJJIL != null) {
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLJIILJJIL);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2 != null) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2, i, i2, true);
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.creative.CreativeElementContainerView", "<i", "java/lang/Exception", ProfileManager.VERSION);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = null;
            }
            int size = this.g.size();
            for (int i7 = 0; i7 < size; i7++) {
                C18YK c18yk = this.a;
                if (c18yk.LJIIIIZZ == 1 && i7 == c18yk.LJI && strLJIILJJIL2 != null) {
                    this.g.get(i7).LIZJ = i4;
                    this.g.get(i7).LIZLLL = i3;
                    C21375918eI c21375918eI = this.g.get(i7);
                    try {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLJIILJJIL2);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.ad.spl.creative.CreativeElementContainerView", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, i4, i3, true);
                    } else {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 = null;
                    }
                    c21375918eI.LJFF = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2;
                } else {
                    this.g.get(i7).LIZJ = i;
                    this.g.get(i7).LIZLLL = i2;
                    this.g.get(i7).LJFF = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                }
            }
            int size2 = this.g.size();
            Iterator<C21375918eI> it = this.g.iterator();
            int i8 = 0;
            while (it.hasNext()) {
                i8 += it.next().LIZJ;
            }
            float mScreenWidth = ((getMScreenWidth() - (2 * getXSideMargin())) - i8) / (size2 - 1);
            for (int i9 = 0; i9 < size2; i9++) {
                C21375918eI c21375918eI2 = this.g.get(i9);
                Intrinsics.checkNotNullExpressionValue(c21375918eI2, "mElementList[i]");
                C21375918eI c21375918eI3 = c21375918eI2;
                if (i9 == 0) {
                    c21375918eI3.LIZ = getXSideMargin();
                    i5 = 0;
                } else {
                    C21375918eI c21375918eI4 = this.g.get(i9 - 1);
                    Intrinsics.checkNotNullExpressionValue(c21375918eI4, "mElementList[i - 1]");
                    c21375918eI3.LIZ = c21375918eI4.LIZ + r2.LIZJ + mScreenWidth;
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 != 4) {
                                    i5 = 2360;
                                } else {
                                    i5 = 680;
                                }
                            } else {
                                i5 = 3840;
                            }
                        } else {
                            i5 = 2880;
                        }
                    } else {
                        i5 = 1600;
                    }
                }
                c21375918eI3.LJ = i5;
                int i10 = this.a.LJII;
                if (i10 == 1) {
                    f = 0.0f;
                } else if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 != 4) {
                                    f = 23.0f;
                                } else {
                                    f = 15.0f;
                                }
                            } else {
                                f = 37.0f;
                            }
                        } else {
                            f = -20.0f;
                        }
                    } else {
                        f = -5.0f;
                    }
                } else {
                    f = -35.0f;
                }
                c21375918eI3.LJI = f;
                if (i10 == 1) {
                    c21375918eI3.LIZIZ = getMScreenHeight() + c21375918eI3.LIZLLL;
                } else {
                    c21375918eI3.LIZIZ = -((c21375918eI3.LIZLLL * 3) / 2);
                }
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setInterpolator(new LinearInterpolator());
            this.b = animatorSet;
            animatorSet.setDuration(4000L);
            Iterator<C21375918eI> it2 = this.g.iterator();
            while (it2.hasNext()) {
                C21375918eI ele = it2.next();
                Intrinsics.checkNotNullExpressionValue(ele, "ele");
                int mScreenHeight = ele.LIZLLL + getMScreenHeight();
                int i11 = ele.LIZLLL;
                int mScreenHeight2 = -i11;
                if (this.a.LJII == 2) {
                    int i12 = (i11 * 3) / 2;
                    mScreenHeight = -i12;
                    mScreenHeight2 = getMScreenHeight() + i12;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(mScreenHeight, mScreenHeight2);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.setRepeatMode(1);
                valueAnimatorOfFloat.setStartDelay(ele.LJ);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0200000_44(ele, this, 0));
                animatorSet.playTogether(valueAnimatorOfFloat);
            }
            animatorSet.start();
        }
    }
}

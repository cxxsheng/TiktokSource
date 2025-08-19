package com.bytedance.dux.drawable;

import X.C0XNL;
import X.C1111104Gc;
import X.C2231791CGo;
import Y.ARunnableS169S0000000_47;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.drawable.doubleballV2.DoubleV2Scene;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;

/* loaded from: classes43.dex */
public class DoubleColorBallAnimationView extends FrameLayout implements IDoubleColorBall {
    public static final int f = getColorRes().getFirst().intValue();
    public static final int g = getColorRes().getSecond().intValue();
    public static boolean h = false;
    public static final AtomicInteger i = new AtomicInteger(0);
    public static String[] j = null;
    public static final AtomicInteger k = new AtomicInteger(0);
    public boolean a;
    public IDoubleColorBall b;
    public String c;
    public boolean d;
    public final boolean e;

    public DoubleColorBallAnimationView() {
        throw null;
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public final void LIZIZ() {
        IDoubleColorBall iDoubleColorBall = this.b;
        if (iDoubleColorBall != null) {
            iDoubleColorBall.LIZIZ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimate();
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public void startAnimate() {
        IDoubleColorBall iDoubleColorBall = this.b;
        if (iDoubleColorBall != null) {
            iDoubleColorBall.startAnimate();
        }
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public void stopAnimate() {
        IDoubleColorBall iDoubleColorBall = this.b;
        if (iDoubleColorBall != null) {
            iDoubleColorBall.stopAnimate();
        }
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public final boolean isAnimating() {
        IDoubleColorBall iDoubleColorBall = this.b;
        if (iDoubleColorBall != null && iDoubleColorBall.isAnimating()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        AtomicInteger atomicInteger = i;
        if (atomicInteger.get() < 2) {
            LIZ(atomicInteger, new ARunnableS169S0000000_47(2));
        }
        return h;
    }

    public static Pair<Integer, Integer> getColorRes() {
        Pair<Integer, Integer> pairLJ = C2231791CGo.LIZIZ.LJ();
        if (pairLJ == null) {
            return new Pair<>(Integer.valueOf(R.color.__res_0x7f061241), Integer.valueOf(R.color.__res_0x7f061242));
        }
        return pairLJ;
    }

    public static String[] getSupportSceneList() {
        AtomicInteger atomicInteger = k;
        if (atomicInteger.get() < 2 && j == null) {
            LIZ(atomicInteger, new ARunnableS169S0000000_47(1));
        }
        return j;
    }

    public final boolean LIZJ() {
        IDoubleColorBall iDoubleColorBall;
        if (LIZLLL() && (iDoubleColorBall = this.b) != null && (iDoubleColorBall instanceof DoubleColorBallAnimationViewNewV2)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b instanceof DoubleColorBallAnimationViewNewV2) {
            if (getParent() != null && (getParent() instanceof ViewGroup) && ((ViewGroup) getParent()).getChildCount() == 1) {
                ((ViewGroup) getParent()).setClipChildren(false);
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null && !this.c.equals("dux_internal")) {
                if (this.d) {
                    if (this.e) {
                        layoutParams.width = C1111104Gc.LIZIZ(32);
                        layoutParams.height = C1111104Gc.LIZIZ(32);
                    } else {
                        layoutParams.width = DuxUnitExtensionKt.LJ(32);
                        layoutParams.height = DuxUnitExtensionKt.LJ(32);
                    }
                } else {
                    layoutParams.width = DuxUnitExtensionKt.dp2px(32);
                    layoutParams.height = DuxUnitExtensionKt.dp2px(32);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            }
        }
        if (LIZJ()) {
            return;
        }
        boolean z = DuxConfig.LIZ;
        Lazy<Boolean> lazy = DuxConfig.LJIIIIZZ;
        if ((lazy == null || !lazy.getValue().booleanValue()) && this.a && isShown()) {
            startAnimate();
        }
    }

    public void setStartAnimationAfterAttach(boolean z) {
        this.a = z;
    }

    public static void setSupportSceneList(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            j = strArr;
        }
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public void setProgress(float f2) {
        IDoubleColorBall iDoubleColorBall = this.b;
        if (iDoubleColorBall != null) {
            iDoubleColorBall.setProgress(f2);
        }
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public void setProgressBarInfo(int i2) {
        IDoubleColorBall iDoubleColorBall = this.b;
        if (iDoubleColorBall != null) {
            iDoubleColorBall.setProgressBarInfo(i2);
        }
    }

    private void setAdaptLargeFontInternal(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.d = DuxLargeFontHelper.LIZ(DuxComponent.PROGRESS_INDICATOR, bool);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 == 0) {
            startAnimate();
        } else {
            stopAnimate();
        }
    }

    public static void setUseNewAnimation(Boolean bool) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUseNewAnimation = ");
        sb.append(bool);
        StringBuilderCache.release(sb);
        i.compareAndSet(0, 2);
        h = bool.booleanValue();
    }

    public void setCycleBias(int i2) {
        if (!LIZLLL()) {
            IDoubleColorBall iDoubleColorBall = this.b;
            if (iDoubleColorBall instanceof DoubleColorBallAnimationViewOld) {
                ((DoubleColorBallAnimationViewOld) iDoubleColorBall).setCycleBias(i2);
            }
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
                CatcherTrace.reportThrowable(e, "c.b.du.dra12.DoubleColorBallAnimationView", "com_bytedance_dux_drawable_DoubleColorBallAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, DoubleV2Scene.defaultscene.name(), LIZLLL());
    }

    public static void LIZ(AtomicInteger atomicInteger, Runnable runnable) {
        while (atomicInteger.get() < 2) {
            if (atomicInteger.compareAndSet(0, 1)) {
                runnable.run();
                atomicInteger.compareAndSet(1, 2);
                return;
            } else if (atomicInteger.get() > 1) {
                return;
            }
        }
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet, String str) {
        this(context, attributeSet, str, LIZLLL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet, String str, boolean z) {
        String string;
        super(context, attributeSet, 0);
        boolean z2 = false;
        this.a = !LIZLLL();
        this.b = null;
        this.c = null;
        setAdaptLargeFontInternal(null);
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f04054f, R.attr.__res_0x7f04085e});
            if (z) {
                try {
                    try {
                        if (str.equals(DoubleV2Scene.defaultscene.name()) && (string = typedArrayObtainStyledAttributes.getString(1)) != null && !string.isEmpty()) {
                            str = string;
                        }
                    } catch (RuntimeException e) {
                        CatcherTrace.reportThrowable(e, "c.b.du.dra12.DoubleColorBallAnimationView", "<i", "java/lang/RuntimeException", ProfileManager.VERSION);
                    }
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                setAdaptLargeFontInternal(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false)));
            }
            this.e = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.dra12.DoubleColorBallAnimationView", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.c = str;
        if (getSupportSceneList() != null && getSupportSceneList().length != 0) {
            for (String str2 : getSupportSceneList()) {
                if (str2.equals(str)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = true;
            break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSceneSupport = ");
        sb.append(z2);
        sb.append(", scene = ");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (z && z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("use new double color ball animation view, scene = ");
            sb2.append(str);
            StringBuilderCache.release(sb2);
            this.b = new DoubleColorBallAnimationViewNewV2(context, str);
        } else {
            this.b = new DoubleColorBallAnimationViewOld(context);
        }
        addView((View) this.b);
        this.a = !LIZJ();
    }
}

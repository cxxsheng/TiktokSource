package com.bytedance.ies.xelement.bytedlottie;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.LinkedHashMap;

/* loaded from: classes32.dex */
public final class LynxBytedLottieAnimationView extends LottieAnimationView {
    public boolean a;
    public boolean b;
    public String c;
    public boolean d;
    public boolean e;

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final boolean getDestroyed() {
        return this.b;
    }

    public final boolean getIgnoreAttachStatus() {
        return this.d;
    }

    public final boolean getMAutoPlay() {
        return this.a;
    }

    public final String getSrcUrl() {
        return this.c;
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        if (this.d) {
            return;
        }
        super.onAttachedToWindow();
        if (this.a && this.e && !isAnimating()) {
            playAnimation();
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        if (!this.d) {
            if (isAnimating()) {
                this.e = true;
            }
            super.onDetachedFromWindow();
            cancelAnimation();
        }
        ImageStopLossLanect.clearImage(this);
    }

    public final void setDestroyed(boolean z) {
        this.b = z;
    }

    public final void setIgnoreAttachStatus(boolean z) {
        this.d = z;
    }

    public final void setMAutoPlay(boolean z) {
        this.a = z;
    }

    public final void setSrcUrl(String str) {
        this.c = str;
    }

    public LynxBytedLottieAnimationView(Context context) {
        new LinkedHashMap();
        super(context);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("draw lottie-view after destroyed with src ");
            sb.append(this.c);
            LLog.d("byted-lottie", StringBuilderCache.release(sb));
            return;
        }
        super.onDraw(canvas);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.byt7.LynxBytedLottieAnimationView", "com_bytedance_ies_xelement_bytedlottie_LynxBytedLottieAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}

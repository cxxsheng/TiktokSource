package com.bytedance.ies.ugc.aweme.evil.view;

import X.AbstractC1870930yg4;
import X.C0XNL;
import X.C1872900yjF;
import X.C1874040yl5;
import X.C1874060yl7;
import X.C1874560ylv;
import X.C438710H2c;
import X.InterfaceC1872570yii;
import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoLottieView extends LottieAnimationView implements InterfaceC1872570yii {
    public Function0<Unit> a;
    public Function0<Unit> b;
    public Function0<Unit> c;
    public Function0<Unit> d;
    public String e;
    public String f;
    public double g;
    public boolean h;
    public boolean i;
    public int j;
    public double k;
    public double l;

    public final boolean getAutoReverse() {
        return this.i;
    }

    public final boolean getAutoplay() {
        return this.h;
    }

    public final double getEndProgress() {
        return this.l;
    }

    public final String getLastLoadUrl() {
        return this.e;
    }

    public final int getLoopCount() {
        return this.j;
    }

    public final double getSpeed() {
        return this.g;
    }

    public final String getSrc() {
        return this.f;
    }

    public final double getStartProgress() {
        return this.k;
    }

    @Override // X.InterfaceC1872570yii
    public boolean getClipsToBounds() {
        return C1872900yjF.LIZ(this);
    }

    @Override // X.InterfaceC1872570yii
    public DrawDecorator getDrawDecorator() {
        return C1872900yjF.LIZIZ(this);
    }

    @Override // X.InterfaceC1872570yii
    public C1874560ylv getLinearGradientDrawer() {
        return C1872900yjF.LIZJ(this);
    }

    @Override // X.InterfaceC1872570yii
    public EvilStretchNode getNodeData() {
        return C1872900yjF.LIZLLL(this);
    }

    public String getSlot() {
        return C1872900yjF.LJ(this);
    }

    @Override // X.InterfaceC1872570yii
    public AbstractC1870930yg4 getViewHolder() {
        return C1872900yjF.LJFF(this);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // android.view.View
    public final void requestLayout() {
        C1872900yjF.LJIIIIZZ(this);
        super.requestLayout();
    }

    public final void LJIIIIZZ() {
        TransmitHandler transmitHandler = C438710H2c.LIZ;
        C438710H2c.LIZ(new ALambdaS868S0100000_37(this, 133));
    }

    public final void pause() {
        TransmitHandler transmitHandler = C438710H2c.LIZ;
        C438710H2c.LIZ(new ALambdaS868S0100000_37(this, 132));
    }

    public final void resume() {
        TransmitHandler transmitHandler = C438710H2c.LIZ;
        C438710H2c.LIZ(new ALambdaS868S0100000_37(this, 134));
    }

    public final void stop() {
        TransmitHandler transmitHandler = C438710H2c.LIZ;
        C438710H2c.LIZ(new ALambdaS868S0100000_37(this, 135));
    }

    public final double getAnimDuration() {
        double duration;
        LottieComposition composition = getComposition();
        if (composition != null) {
            duration = composition.getDuration();
        } else {
            duration = 0.0d;
        }
        return duration / 1000;
    }

    @Override // X.InterfaceC1872570yii
    public void setClipsToBounds(boolean z) {
        C1872900yjF.LJIIIZ(this, z);
    }

    @Override // X.InterfaceC1872570yii
    public void setLinearGradientDrawer(C1874560ylv c1874560ylv) {
        C1872900yjF.LJIIJ(this, c1874560ylv);
    }

    @Override // X.InterfaceC1872570yii
    public void setNodeData(EvilStretchNode evilStretchNode) {
        C1872900yjF.LJIIJJI(this, evilStretchNode);
    }

    public final void setOnCompletion(Function0<Unit> function0) {
        this.b = function0;
    }

    public final void setOnFail(Function0<Unit> function0) {
        this.c = function0;
    }

    public final void setOnLoadSuccessCallback(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setOnStart(Function0<Unit> function0) {
        this.a = function0;
    }

    @Override // X.InterfaceC1872570yii
    public void setSlot(String str) {
        C1872900yjF.LJIIL(this, str);
    }

    @Override // X.InterfaceC1872570yii
    public void setViewHolder(AbstractC1870930yg4 abstractC1870930yg4) {
        C1872900yjF.LJIILIIL(this, abstractC1870930yg4);
    }

    public final void setSpeed(double d) {
        this.g = d;
        setSpeed((float) d);
    }

    @Override // android.view.View
    public final void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        C1872900yjF.LJI(this, c, new ALambdaS921S0100000_37(this, 211));
    }

    public final void setAutoReverse(boolean z) {
        int i;
        this.i = z;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        setRepeatMode(i);
    }

    public final void setEndProgress(double d) {
        this.l = d;
        setMinAndMaxProgress((float) this.k, (float) d);
    }

    public final void setLoopCount(int i) {
        this.j = i;
        if (i == 0) {
            i = UserPublishActiveness.INVALID_VALUE;
        }
        setRepeatCount(i);
    }

    public final void setStartProgress(double d) {
        this.k = d;
        setMinAndMaxProgress((float) d, (float) this.l);
    }

    public final void setAutoplay(boolean z) {
        this.h = z;
        if (z) {
            TransmitHandler transmitHandler = C438710H2c.LIZ;
            C438710H2c.LIZ(new ALambdaS868S0100000_37(this, 128));
        } else {
            TransmitHandler transmitHandler2 = C438710H2c.LIZ;
            C438710H2c.LIZ(new ALambdaS868S0100000_37(this, 129));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.v.TempoLottieView", "com_bytedance_ies_ugc_aweme_evil_view_TempoLottieView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSrc(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f = value;
        this.e = value;
        LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(getContext(), Uri.parse(this.f).toString());
        lottieTaskFromUrl.addListener(new C1874040yl5(this));
        lottieTaskFromUrl.addFailureListener(new C1874060yl7(this));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        C1872900yjF.LJII(i, i2, new ALambdaS974S0100000_37(this, 10));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoLottieView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.e = "";
        this.f = "";
        this.g = 1.0d;
        this.h = true;
        this.j = 1;
        this.l = 1.0d;
    }
}

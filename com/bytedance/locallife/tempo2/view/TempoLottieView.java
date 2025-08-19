package com.bytedance.locallife.tempo2.view;

import X.C0XNL;
import X.C1872930yjI;
import X.C438730H2e;
import X.InterfaceC1871030ygE;
import X.InterfaceC1872950yjK;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.ExtKt;
import com.bytedance.locallife.tempo2.view.TempoLottieView;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class TempoLottieView extends LottieAnimationView implements InterfaceC1871030ygE {
    public Function0<Unit> a;
    public Function0<Unit> b;
    public Function0<Unit> c;
    public Function0<Unit> d;
    public String e;
    public String f;
    public String g;
    public String h;
    public double i;
    public boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public double f8069m;
    public double n;

    public final boolean getAutoReverse() {
        return this.k;
    }

    public final boolean getAutoplay() {
        return this.j;
    }

    public final double getEndProgress() {
        return this.n;
    }

    public final String getJsonString() {
        return this.h;
    }

    public final String getLastJsonString() {
        return this.f;
    }

    public final String getLastLoadUrl() {
        return this.e;
    }

    public final int getLoopCount() {
        return this.l;
    }

    public final double getSpeed() {
        return this.i;
    }

    public final String getSrc() {
        return this.g;
    }

    public final double getStartProgress() {
        return this.f8069m;
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getClipsToBounds() {
        return C1872930yjI.LIZIZ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public DrawDecorator getDrawDecorator() {
        return C1872930yjI.LIZJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getEnableInterceptRequestLayoutFlag() {
        return C1872930yjI.LIZLLL(this);
    }

    @Override // X.InterfaceC1871030ygE
    public StretchNode getNodeData() {
        return C1872930yjI.LJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public InterfaceC1872950yjK getShaderIDrawer() {
        return C1872930yjI.LJFF(this);
    }

    public String getSlot() {
        return C1872930yjI.LJI(this);
    }

    @Override // X.InterfaceC1871030ygE
    public NodeViewHolder getViewHolder() {
        return C1872930yjI.LJII(this);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // android.view.View
    public final void requestLayout() {
        LJIIJ(false);
        super.requestLayout();
    }

    public final void LJIIJJI() {
        TransmitHandler transmitHandler = C438730H2e.LIZ;
        C438730H2e.LIZ(new ALambdaS868S0100000_37(this, 256));
    }

    public final void pause() {
        TransmitHandler transmitHandler = C438730H2e.LIZ;
        C438730H2e.LIZ(new ALambdaS868S0100000_37(this, 255));
    }

    public final void resume() {
        TransmitHandler transmitHandler = C438730H2e.LIZ;
        C438730H2e.LIZ(new ALambdaS868S0100000_37(this, 257));
    }

    public final void stop() {
        TransmitHandler transmitHandler = C438730H2e.LIZ;
        C438730H2e.LIZ(new ALambdaS868S0100000_37(this, 258));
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

    public final void LJIIIIZZ() {
        LottieTask<LottieComposition> lottieTaskFromJsonString;
        if (this.g.length() == 0 && this.h.length() == 0) {
            ExtKt.LIZ(this, new ALambdaS868S0100000_37(this, 252));
            return;
        }
        if (this.g.length() > 0) {
            lottieTaskFromJsonString = LottieCompositionFactory.fromUrl(getContext(), Uri.parse(this.g).toString());
        } else {
            lottieTaskFromJsonString = LottieCompositionFactory.fromJsonString(this.h, null);
        }
        lottieTaskFromJsonString.addListener(new LottieListener() { // from class: X.0yl6
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                LottieComposition lottieComposition = (LottieComposition) obj;
                if (lottieComposition != null) {
                    final TempoLottieView tempoLottieView = this.LIZ;
                    ExtKt.LIZ(tempoLottieView, new ALambdaS868S0100000_37(tempoLottieView, 253));
                    tempoLottieView.setComposition(lottieComposition);
                    tempoLottieView.setSpeed(tempoLottieView.i);
                    tempoLottieView.setAutoplay(tempoLottieView.j);
                    tempoLottieView.setAutoReverse(tempoLottieView.k);
                    tempoLottieView.setLoopCount(tempoLottieView.l);
                    tempoLottieView.setStartProgress(tempoLottieView.f8069m);
                    tempoLottieView.setEndProgress(tempoLottieView.n);
                    tempoLottieView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0ylA
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Function0<Unit> function0 = tempoLottieView.b;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Function0<Unit> function0 = tempoLottieView.a;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    });
                }
            }
        });
        lottieTaskFromJsonString.addFailureListener(new LottieListener() { // from class: X.0yl9
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                TempoLottieView tempoLottieView = this.LIZ;
                ExtKt.LIZ(tempoLottieView, new ALambdaS868S0100000_37(tempoLottieView, 254));
            }
        });
    }

    public final void LJIIJ(boolean z) {
        C1872930yjI.LJIIJ(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setClipsToBounds(boolean z) {
        C1872930yjI.LJIIJJI(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setEnableInterceptRequestLayoutFlag(boolean z) {
        C1872930yjI.LJIIL(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setNodeData(StretchNode stretchNode) {
        C1872930yjI.LJIILIIL(this, stretchNode);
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

    @Override // X.InterfaceC1871030ygE
    public void setShaderIDrawer(InterfaceC1872950yjK interfaceC1872950yjK) {
        C1872930yjI.LJIILJJIL(this, interfaceC1872950yjK);
    }

    @Override // X.InterfaceC1871030ygE
    public void setSlot(String str) {
        C1872930yjI.LJIILL(this, str);
    }

    @Override // X.InterfaceC1871030ygE
    public void setViewHolder(NodeViewHolder nodeViewHolder) {
        C1872930yjI.LJIILLIIL(this, nodeViewHolder);
    }

    public final void setSpeed(double d) {
        this.i = d;
        setSpeed((float) d);
    }

    @Override // android.view.View
    public final void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        C1872930yjI.LJIIIIZZ(this, c, new ALambdaS921S0100000_37(this, 285));
    }

    public final void setAutoReverse(boolean z) {
        int i;
        this.k = z;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        setRepeatMode(i);
    }

    public final void setEndProgress(double d) {
        this.n = d;
        setMinAndMaxProgress((float) this.f8069m, (float) d);
    }

    public final void setLoopCount(int i) {
        this.l = i;
        if (i == 0) {
            i = UserPublishActiveness.INVALID_VALUE;
        }
        setRepeatCount(i);
    }

    public final void setStartProgress(double d) {
        this.f8069m = d;
        setMinAndMaxProgress((float) d, (float) this.n);
    }

    public final void setAutoplay(boolean z) {
        this.j = z;
        if (z) {
            TransmitHandler transmitHandler = C438730H2e.LIZ;
            C438730H2e.LIZ(new ALambdaS868S0100000_37(this, 250));
        } else {
            TransmitHandler transmitHandler2 = C438730H2e.LIZ;
            C438730H2e.LIZ(new ALambdaS868S0100000_37(this, 251));
        }
    }

    public final void setJsonString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setSrc("");
        this.h = value;
        this.f = value;
        if ((!StringsKt__StringsKt.isBlank(value)) && value.length() > 0) {
            LJIIIIZZ();
        }
    }

    public final void setSrc(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.g = value;
        this.e = value;
        this.f = "";
        if ((!StringsKt__StringsKt.isBlank(value)) && value.length() > 0) {
            LJIIIIZZ();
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
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.TempoLottieView", "com_bytedance_locallife_tempo2_view_TempoLottieView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        C1872930yjI.LJIIIZ(this, i, i2, new ALambdaS974S0100000_37(this, 20));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoLottieView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = 1.0d;
        this.j = true;
        this.l = 1;
        this.n = 1.0d;
    }
}

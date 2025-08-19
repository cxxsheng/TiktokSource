package com.bytedance.ies.ugc.aweme.evil.view;

import X.C1890170zB6;
import android.graphics.drawable.Animatable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class EvilImageView$loadFromURL$controllerListener$1 extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ EvilImageView LIZ;
    public final /* synthetic */ boolean LIZIZ;

    public EvilImageView$loadFromURL$controllerListener$1(EvilImageView evilImageView, boolean z) {
        this.LIZ = evilImageView;
        this.LIZIZ = z;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        super.onFailure(str, th);
        ExtKt.LIZ(this.LIZ, new ALambdaS868S0100000_37(this, 126));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        Object objCreateFailure;
        Animatable animatable2;
        super.onFinalImageSet(str, obj, animatable);
        try {
            ExtKt.LIZ(this.LIZ, new ALambdaS562S0200000_37(this, animatable, 50));
            if (!(animatable instanceof AnimatedDrawable2)) {
                animatable2 = null;
            } else {
                animatable2 = animatable;
            }
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable2;
            if (animatedDrawable2 != null) {
                animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                if (this.LIZIZ) {
                    animatedDrawable2.start();
                } else {
                    animatedDrawable2.stop();
                }
                this.LIZ.e = animatedDrawable2;
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 0;
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = false;
                animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0ylT
                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        if (i == 0 && !booleanRef.element) {
                            Function1<AnimatedDrawable2, Unit> animationStartListener = this.LIZ.getAnimationStartListener();
                            if (animationStartListener != null) {
                                animationStartListener.invoke(drawable);
                            }
                            booleanRef.element = true;
                        }
                        if (drawable.getFrameCount() - 1 == i) {
                            Ref.IntRef intRef2 = intRef;
                            int i2 = intRef2.element + 1;
                            intRef2.element = i2;
                            if (i2 >= this.LIZ.getMLoopCount()) {
                                drawable.stop();
                                Function1<AnimatedDrawable2, Unit> animationStopListener = this.LIZ.getAnimationStopListener();
                                if (animationStopListener != null) {
                                    animationStopListener.invoke(drawable);
                                }
                            }
                        }
                    }
                });
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.evi.v.EvilImageView$loadFromURL$controllerListener$1", "onFinalImageSet", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ExtKt.LIZ(this.LIZ, new ALambdaS868S0100000_37(this, NitaOptAB.OPEN_ALL));
        }
    }
}

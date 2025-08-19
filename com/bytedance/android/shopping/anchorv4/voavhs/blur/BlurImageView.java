package com.bytedance.android.shopping.anchorv4.voavhs.blur;

import X.C0XNL;
import X.C325090Ci0;
import X.C328270Cn8;
import X.C336620D1l;
import X.InterfaceC325100Ci1;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import Y.AOSubscribeS30S1000000_7;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BlurImageView extends ImageView implements InterfaceC325100Ci1 {
    public final /* synthetic */ C328270Cn8 a;
    public final Function1<Bitmap, Unit> b;
    public boolean c;
    public boolean d;
    public Function0<Unit> e;
    public final Lazy f;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final boolean getHasBlurred() {
        return this.c;
    }

    public final Function0<Unit> getOnSizeChangedCallback() {
        return this.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final C336620D1l getBlurManager() {
        return (C336620D1l) this.f.getValue();
    }

    public final void setOnSizeChangedCallback(Function0<Unit> function0) {
        this.e = function0;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.blu2.BlurImageView", "com_bytedance_android_shopping_anchorv4_voavhs_blur_BlurImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setImageAndBlur(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.d = true;
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS30S1000000_7(url, 1)).subscribeOn(Schedulers.io()).observeOn(Schedulers.computation()).map(new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(this, 228), 11)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 229), 42));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZ(disposableSubscribe, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BlurImageView(Context context, Function1<? super Bitmap, Unit> onBitmapLoad) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onBitmapLoad, "onBitmapLoad");
        this.a = new C328270Cn8();
        this.b = onBitmapLoad;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(context, 425));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
        this.e = null;
    }
}

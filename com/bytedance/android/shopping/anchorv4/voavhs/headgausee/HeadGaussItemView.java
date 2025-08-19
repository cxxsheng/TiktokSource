package com.bytedance.android.shopping.anchorv4.voavhs.headgausee;

import X.C0XNL;
import X.C325090Ci0;
import X.C328270Cn8;
import X.C332600Cu7;
import X.C334350Cww;
import X.C336620D1l;
import X.InterfaceC325100Ci1;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeadGaussItemView extends ImageView implements InterfaceC325100Ci1 {
    public final /* synthetic */ C328270Cn8 a;
    public final Lazy b;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    private final C336620D1l getBlurManager() {
        return (C336620D1l) this.b.getValue();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.LIZ();
        ImageStopLossLanect.clearImage(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadGaussItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C328270Cn8();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(context, 458));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, C332600Cu7.LIZ()));
        setScaleType(ImageView.ScaleType.CENTER_CROP);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.headgausee.HeadGaussItemView", "com_bytedance_android_shopping_anchorv4_voavhs_headgausee_HeadGaussItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static Bitmap LIZ(HeadGaussItemView headGaussItemView, Bitmap bitmap) {
        return headGaussItemView.getBlurManager().LIZ(bitmap, ScreenUtils.getScreenWidth(headGaussItemView.getContext()), ScreenUtils.getStatusBarHeight(), 1.0f, Integer.valueOf(ViewCompat.MEASURED_SIZE_MASK), new C334350Cww(0, 0, 0, bitmap.getHeight() - ScreenUtils.getStatusBarHeight()));
    }

    public static void LIZIZ(HeadGaussItemView headGaussItemView, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Disposable disposableSubscribe = Single.just(bitmap).observeOn(Schedulers.computation()).map(new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(headGaussItemView, 239), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(headGaussItemView, (HeadGaussItemView) null, (Function1<? super Bitmap, Unit>) 78), 48), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(119), 48));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZ(disposableSubscribe, headGaussItemView);
    }
}

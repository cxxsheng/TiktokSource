package com.ss.android.ad.splash.goods.card;

import X.C0XNL;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SplashGoodsCardStyleView extends FrameLayout {
    public final List<View> a;
    public final Lazy b;
    public final List<View> c;

    public final List<View> getMGoodsCardsViewList() {
        return this.a;
    }

    public final ValueAnimator getOriginAnimation() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-originAnimation>(...)");
        return (ValueAnimator) value;
    }

    public SplashGoodsCardStyleView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.a = new ArrayList();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 114));
        this.c = new ArrayList();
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.goo.car.SplashGoodsCardStyleView", "com_ss_android_ad_splash_goods_card_SplashGoodsCardStyleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}

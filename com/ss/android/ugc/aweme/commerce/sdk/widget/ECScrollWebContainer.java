package com.ss.android.ugc.aweme.commerce.sdk.widget;

import X.C0XNL;
import X.C1223830hqM;
import X.C1223840hqN;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECScrollWebContainer extends FrameLayout {
    public SSWebView a;
    public boolean b;
    public final Lazy c;
    public final Lazy d;

    private final C1223830hqM getWebViewEventDelegate() {
        return (C1223830hqM) this.d.getValue();
    }

    private final C1223840hqN getWebViewScrollDelegate() {
        return (C1223840hqN) this.c.getValue();
    }

    public final void setWeiView(SSWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.a = webView;
        webView.setWebViewScrollDelegate(getWebViewScrollDelegate());
        webView.setWebViewEventDelegate(getWebViewEventDelegate());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.ECScrollWebContainer", "com_ss_android_ugc_aweme_commerce_sdk_widget_ECScrollWebContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECScrollWebContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 39));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 38));
    }
}

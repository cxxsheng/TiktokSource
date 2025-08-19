package com.ss.android.ugc.aweme.feed.desc.ui;

import X.C0XNL;
import X.C19TW;
import X.HandlerC21587319To;
import X.InterfaceC21587519Tq;
import X.InterfaceC21587719Ts;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedDescFrameLayout extends FrameLayout {
    public float a;
    public float b;
    public float c;
    public float d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public InterfaceC21587519Tq i;
    public C19TW j;
    public HandlerC21587319To k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f9838m;
    public final Lazy n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedDescFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final InterfaceC21587519Tq getLongPressListener() {
        return this.i;
    }

    public final int getLongPressTriggerDuration() {
        return this.f;
    }

    public final String getUniqueIdentifier() {
        return this.l;
    }

    public final InterfaceC21587719Ts getViewPagerTouchEventListener() {
        return (InterfaceC21587719Ts) this.n.getValue();
    }

    public final void LIZ() {
        HandlerC21587319To handlerC21587319To = this.k;
        if (handlerC21587319To != null) {
            QmiHandler.removeMessages2(handlerC21587319To, 95277259);
        }
        HandlerC21587319To handlerC21587319To2 = this.k;
        if (handlerC21587319To2 != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC21587319To2, null);
        }
    }

    public final void setDispatchTouchEventListener(C19TW c19tw) {
        this.j = c19tw;
    }

    public final void setEnableDefaultLongPressVibration(boolean z) {
        this.g = z;
    }

    public final void setLongPressListener(InterfaceC21587519Tq interfaceC21587519Tq) {
        this.i = interfaceC21587519Tq;
    }

    public final void setLongPressTriggerDuration(int i) {
        this.f = i;
    }

    public final void setUniqueIdentifier(String str) {
        this.l = str;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.des2.ui.FeedDescFrameLayout", "com_ss_android_ugc_aweme_feed_desc_ui_FeedDescFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.desc.ui.FeedDescFrameLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FeedDescFrameLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.e = -1;
        this.f = LivePhotoEditExperiments.DEFAULT;
        this.n = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 305));
    }
}

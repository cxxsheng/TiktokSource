package com.ss.android.ugc.aweme.hamlet.impl.view;

import X.C0XNL;
import X.C12QL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class GameShellView extends FrameLayout {
    public final String a;
    public float b;
    public float c;
    public long d;
    public final int e;
    public final int f;
    public boolean g;

    public final void setClickEventCapture(boolean z) {
        this.g = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.v.GameShellView", "com_ss_android_ugc_aweme_hamlet_impl_view_GameShellView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.g) {
            int action = event.getAction();
            if (action != 0) {
                if (action == 1) {
                    float x = event.getX();
                    float y = event.getY();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (Math.abs(x - this.b) < this.e && Math.abs(y - this.c) < this.e && jCurrentTimeMillis - this.d < this.f) {
                        Lazy lazy = LogUtil.LIZ;
                        LogUtil.LIZ(this.a, "clickEventCapture");
                        C12QL.LIZ("handleClickEventCaptured", null, null);
                    }
                }
            } else {
                this.b = event.getX();
                this.c = event.getY();
                this.d = System.currentTimeMillis();
            }
        }
        return super.dispatchTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameShellView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = "GameShellView";
        this.e = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f = ViewConfiguration.getLongPressTimeout();
    }
}

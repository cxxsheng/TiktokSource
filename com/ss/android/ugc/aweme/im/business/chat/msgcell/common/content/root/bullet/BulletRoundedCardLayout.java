package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet;

import X.C0XNL;
import X.C558860LpB;
import X.HandlerC835170Wim;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.util.Pair;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletRoundedCardLayout;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BulletRoundedCardLayout extends RoundedFrameLayout {
    public final int c;
    public final int d;
    public final int e;
    public MotionEvent f;
    public MotionEvent g;
    public float h;
    public float i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10491m;
    public Function1<? super MotionEvent, Unit> n;
    public final HandlerC835170Wim o;

    public final Function1<MotionEvent, Unit> getOnDoubleTapListener() {
        return this.n;
    }

    public final void setOnDoubleTapListener(Function1<? super MotionEvent, Unit> function1) {
        this.n = function1;
    }

    @Override // com.ss.android.ugc.aweme.views.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.bul.BulletRoundedCardLayout", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_bullet_BulletRoundedCardLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && QmiHandler.hasMessages2(this.o, 2)) {
                        QmiHandler.removeMessages2(this.o, 2);
                    }
                } else {
                    int x = (int) (event.getX() - this.h);
                    int y = (int) (event.getY() - this.i);
                    int i = (x * x) + (y * y);
                    if (i > this.d || Math.abs(x) >= this.c) {
                        this.k = false;
                        QmiHandler.removeMessages2(this.o, 3);
                    }
                    if (i > this.e) {
                        this.j = false;
                    }
                }
            } else {
                if (QmiHandler.hasMessages2(this.o, 2)) {
                    QmiHandler.removeMessages2(this.o, 2);
                }
                if (this.k) {
                    if (!this.l && this.f != null && !this.f10491m) {
                        HandlerC835170Wim handlerC835170Wim = this.o;
                        Message messageObtainMessage = handlerC835170Wim.obtainMessage(3, new Pair(Float.valueOf(this.h), Float.valueOf(this.i)));
                        long eventTime = CameraPositionSearchWaitTime.DEFAULT - event.getEventTime();
                        MotionEvent motionEvent = this.f;
                        Intrinsics.checkNotNull(motionEvent);
                        handlerC835170Wim.sendMessageDelayed(messageObtainMessage, eventTime + motionEvent.getEventTime());
                    }
                    MotionEvent motionEvent2 = this.g;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.g = MotionEvent.obtain(event);
                }
            }
        } else {
            if (QmiHandler.hasMessages2(this.o, 3)) {
                QmiHandler.removeMessages2(this.o, 3);
            }
            this.l = false;
            this.f10491m = false;
            MotionEvent motionEvent3 = this.f;
            MotionEvent motionEvent4 = this.g;
            if (motionEvent3 != null && motionEvent4 != null && this.j) {
                long eventTime2 = event.getEventTime() - motionEvent4.getEventTime();
                if (eventTime2 <= CameraPositionSearchWaitTime.DEFAULT && eventTime2 >= 40) {
                    int x2 = ((int) motionEvent3.getX()) - ((int) event.getX());
                    int y2 = ((int) motionEvent3.getY()) - ((int) event.getY());
                    if ((x2 * x2) + (y2 * y2) < this.e) {
                        this.l = true;
                        Function1<? super MotionEvent, Unit> function1 = this.n;
                        if (function1 != null) {
                            MotionEvent motionEvent5 = this.f;
                            Intrinsics.checkNotNull(motionEvent5);
                            function1.invoke(motionEvent5);
                        }
                    }
                }
            }
            MotionEvent motionEvent6 = this.f;
            if (motionEvent6 != null) {
                motionEvent6.recycle();
            }
            this.f = MotionEvent.obtain(event);
            this.k = true;
            this.j = true;
            this.h = event.getX();
            this.i = event.getY();
            sendEmptyMessageDelayed(2, 500L);
        }
        return super.dispatchTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletRoundedCardLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop() * 3;
        this.c = scaledTouchSlop;
        this.d = scaledTouchSlop * scaledTouchSlop;
        this.e = scaledDoubleTapSlop * scaledDoubleTapSlop;
        final Looper looperLIZ = C558860LpB.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZ) { // from class: X.0Wim
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    int i = msg.what;
                    if (i != 2) {
                        if (i == 3) {
                            this.r.performClick();
                        }
                    } else {
                        BulletRoundedCardLayout bulletRoundedCardLayout = this.r;
                        bulletRoundedCardLayout.f10491m = true;
                        bulletRoundedCardLayout.performLongClick();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BulletRoundedCardLayout_<init>_handler");
        this.o = (HandlerC835170Wim) transmitHandler;
    }
}

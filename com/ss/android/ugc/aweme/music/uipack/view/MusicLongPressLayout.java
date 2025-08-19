package com.ss.android.ugc.aweme.music.uipack.view;

import X.C0XNL;
import X.InterfaceC1365860lXR;
import X.RunnableC1365850lXQ;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.uipack.view.MusicLongPressLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class MusicLongPressLayout extends RelativeLayout {
    public boolean a;
    public boolean b;
    public boolean c;
    public InterfaceC1365860lXR d;
    public int e;
    public int f;
    public final RunnableC1365850lXQ g;

    public final void setEnableLongClick(boolean z) {
        this.c = z;
    }

    public final void setLongClickListener(InterfaceC1365860lXR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.MusicLongPressLayout", "com_ss_android_ugc_aweme_music_uipack_view_MusicLongPressLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.c) {
            return super.dispatchTouchEvent(event);
        }
        int action = event.getAction();
        if (action != 0) {
            if (action == 1 || action == 3 || action == 4) {
                this.b = true;
                if (this.c) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                if (this.a) {
                    return true;
                }
            }
        } else {
            this.b = false;
            this.a = false;
            this.e = (int) event.getX();
            this.f = (int) event.getY();
            TimonTransmit.android_view_View_postDelayed(this, this.g, 500L);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(event);
        if (event.getActionMasked() == 0 && !zDispatchTouchEvent) {
            return true;
        }
        return zDispatchTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0lXQ] */
    public MusicLongPressLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new Runnable() { // from class: X.0lXQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final MusicLongPressLayout musicLongPressLayout = this.a;
                musicLongPressLayout.a = true;
                if (musicLongPressLayout.b) {
                    return;
                }
                TimonTransmit.android_view_View_post(musicLongPressLayout, new Runnable() { // from class: X.0lXP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (musicLongPressLayout.getParent() != null) {
                            musicLongPressLayout.performLongClick();
                            MusicLongPressLayout musicLongPressLayout2 = musicLongPressLayout;
                            InterfaceC1365860lXR interfaceC1365860lXR = musicLongPressLayout2.d;
                            if (interfaceC1365860lXR != null) {
                                interfaceC1365860lXR.LIZ(musicLongPressLayout2.e, musicLongPressLayout2.f);
                            }
                            MusicLongPressLayout musicLongPressLayout3 = musicLongPressLayout;
                            if (musicLongPressLayout3.c) {
                                musicLongPressLayout3.getParent().requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                });
            }
        };
    }
}

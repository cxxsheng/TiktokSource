package com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view;

import X.C0BE5;
import X.C0XNL;
import X.C1309390k4M;
import X.InterfaceC1309380k4L;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.view.GestureDetectorCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenLandscapeGestureSeekContainer extends FrameLayout {
    public final C1309390k4M a;
    public InterfaceC1309380k4L b;
    public final GestureDetectorCompat c;

    public final InterfaceC1309380k4L getOnGestureContainerTouchListener() {
        return this.b;
    }

    public final void setOnGestureContainerTouchListener(InterfaceC1309380k4L interfaceC1309380k4L) {
        this.b = interfaceC1309380k4L;
        this.a.c = interfaceC1309380k4L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        boolean zOnTouchEvent = true;
        if (actionMasked == 1 || actionMasked == 3) {
            C1309390k4M c1309390k4M = this.a;
            if (c1309390k4M.a) {
                Iterator<C0BE5> it = c1309390k4M.b.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ();
                }
            }
            C1309390k4M c1309390k4M2 = this.a;
            c1309390k4M2.a = false;
            InterfaceC1309380k4L interfaceC1309380k4L = c1309390k4M2.c;
            if (interfaceC1309380k4L != null) {
                interfaceC1309380k4L.LIZ();
            }
        }
        if (!this.c.onTouchEvent(event)) {
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.v.TeenLandscapeGestureSeekContainer", "com_ss_android_ugc_aweme_teen_commonfeed_feedwidget_view_TeenLandscapeGestureSeekContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenLandscapeGestureSeekContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C1309390k4M c1309390k4M = new C1309390k4M(context);
        this.a = c1309390k4M;
        this.c = new GestureDetectorCompat(context, c1309390k4M);
    }
}

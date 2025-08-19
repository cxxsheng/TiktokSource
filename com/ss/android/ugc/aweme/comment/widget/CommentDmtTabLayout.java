package com.ss.android.ugc.aweme.comment.widget;

import X.C0XNL;
import X.InterfaceC1059170dYm;
import X.InterfaceC851430XLm;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommentDmtTabLayout extends DmtTabLayout implements InterfaceC1059170dYm {
    public InterfaceC851430XLm U;

    @Override // X.InterfaceC1059170dYm
    public final void LIZ() {
    }

    @Override // X.InterfaceC1059170dYm
    public final boolean LIZIZ(float f) {
        if (f > 0.0f) {
            return canScrollHorizontally(1);
        }
        return canScrollHorizontally(-1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        InterfaceC851430XLm interfaceC851430XLm;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0 && this.U == null) {
            ViewParent parent = getParent();
            while (true) {
                if (parent == null) {
                    break;
                }
                if (parent instanceof InterfaceC851430XLm) {
                    ((InterfaceC851430XLm) parent).LIZIZ();
                    break;
                }
                parent = parent.getParent();
            }
            if (parent instanceof InterfaceC851430XLm) {
                interfaceC851430XLm = (InterfaceC851430XLm) parent;
            } else {
                interfaceC851430XLm = null;
            }
            this.U = interfaceC851430XLm;
            if (interfaceC851430XLm != null) {
                interfaceC851430XLm.LIZJ(this);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout, android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.w.CommentDmtTabLayout", "com_ss_android_ugc_aweme_comment_widget_CommentDmtTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentDmtTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

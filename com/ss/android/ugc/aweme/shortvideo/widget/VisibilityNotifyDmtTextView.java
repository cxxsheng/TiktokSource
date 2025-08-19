package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C0XNL;
import X.C1G59;
import X.C759560Tk7;
import X.InterfaceC951920aln;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VisibilityNotifyDmtTextView extends DmtTextView {
    public final HashSet<InterfaceC951920aln> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisibilityNotifyDmtTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new HashSet<>();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.vis22", "com_ss_android_ugc_aweme_shortvideo_widget_VisibilityNotifyDmtTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisibilityNotifyDmtTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new HashSet<>();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        try {
            if (Intrinsics.areEqual(changedView, this)) {
                Iterator<InterfaceC951920aln> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.vis22", "ovis1cha1", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C759560Tk7.LIZIZ, e);
        }
    }
}

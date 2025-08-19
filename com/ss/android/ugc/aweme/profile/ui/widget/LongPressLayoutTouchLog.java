package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C0XNL;
import X.C10RI;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LongPressLayoutTouchLog extends LongPressLayout {
    public final int A;
    public float B;
    public float C;

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongPressLayoutTouchLog setEnabled:");
        sb.append(z);
        ALog.d("PANDA_AwemeHolderClick", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LongPressLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean zPush = SceneContextTracker.push(this, "onTouchEvent", "view");
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getActionMasked());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.B = motionEvent.getX();
                this.C = motionEvent.getY();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LongPressLayoutTouchLog onTouchEvent:");
                sb.append(C10RI.LIZ(motionEvent.getAction()));
                sb.append(" result:");
                sb.append(zOnTouchEvent);
                sb.append(" enabled:");
                sb.append(isEnabled());
                ALog.d("PANDA_AwemeHolderClick", StringBuilderCache.release(sb));
            } else if (numValueOf.intValue() == 3 || numValueOf.intValue() == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float fAbs = Math.abs(x - this.B);
                float fAbs2 = Math.abs(y - this.C);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LongPressLayoutTouchLog onTouchEvent:");
                sb2.append(C10RI.LIZ(motionEvent.getAction()));
                sb2.append(" xDiff:");
                sb2.append(fAbs);
                sb2.append(" yDiff :");
                sb2.append(fAbs2);
                sb2.append(" touchSlop:");
                sb2.append(this.A);
                sb2.append(" result:");
                sb2.append(zOnTouchEvent);
                sb2.append(" enabled:");
                sb2.append(isEnabled());
                ALog.d("PANDA_AwemeHolderClick", StringBuilderCache.release(sb2));
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.LongPressLayoutTouchLog", "com_ss_android_ugc_aweme_profile_ui_widget_LongPressLayoutTouchLog_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            SceneContextTracker.pop(zPush);
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressLayoutTouchLog(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.A = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}

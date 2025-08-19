package com.ss.android.ugc.aweme.tools.infini.slotedit;

import X.C0XNL;
import X.C1098904Bk;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarAnimateState;
import defpackage.v2;

/* loaded from: classes9.dex */
public final class SlotEditToolsCustomizedUISeekBar extends ToolsCustomizedUISeekBar {
    @Override // com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar
    public ToolsSeekBarAnimateState getDefaultAnimState() {
        return new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(14), 255, 872415231, 0, C1098904Bk.LIZIZ(0), C1098904Bk.LIZIZ(0), 0.0f, 0.0f, false, 123983);
    }

    @Override // com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar
    public ToolsSeekBarAnimateState getDraggingAnimState() {
        return new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(14), 204, ToolsSeekBarAnimateState.LJIJ, 0, C1098904Bk.LIZIZ(0), C1098904Bk.LIZIZ(0), 0.0f, C1098904Bk.LIZIZ(0), false, 74831);
    }

    @Override // com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar
    public ToolsSeekBarAnimateState getPauseAnimState() {
        return new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(14), 255, 872415231, 0, C1098904Bk.LIZIZ(0), C1098904Bk.LIZIZ(0), 0.0f, 0.0f, false, 123983);
    }

    @Override // com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar, X.C0X0J, androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.slotedit.SlotEditToolsCustomizedUISeekBar", "com_ss_android_ugc_aweme_tools_infini_slotedit_SlotEditToolsCustomizedUISeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SlotEditToolsCustomizedUISeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

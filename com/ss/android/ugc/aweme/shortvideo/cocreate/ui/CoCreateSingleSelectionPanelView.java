package com.ss.android.ugc.aweme.shortvideo.cocreate.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "仅用于共创需求")
/* loaded from: classes45.dex */
public final class CoCreateSingleSelectionPanelView extends DuxSingleSelectionPanelView {
    @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView, com.bytedance.dux.selection.DuxSelectionPanelView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.ui.CoCreateSingleSelectionPanelView", "com_ss_android_ugc_aweme_shortvideo_cocreate_ui_CoCreateSingleSelectionPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreateSingleSelectionPanelView(Context context, AttributeSet attributeSet) {
        super(R.style.__res_0x7f1203c1, 56, context, attributeSet, null, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

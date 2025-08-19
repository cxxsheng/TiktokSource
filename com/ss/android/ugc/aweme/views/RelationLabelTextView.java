package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import defpackage.v2;

/* loaded from: classes12.dex */
public class RelationLabelTextView extends DmtTextView {
    public RelationDynamicLabel a;

    public final void LJIL(RelationDynamicLabel relationDynamicLabel) {
        this.a = relationDynamicLabel;
        if (relationDynamicLabel != null && !TextUtils.isEmpty(relationDynamicLabel.getLabelInfo())) {
            setText(this.a.getLabelInfo());
            setVisibility(0);
        } else {
            setVisibility(8);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.RelationLabelTextView", "com_ss_android_ugc_aweme_views_RelationLabelTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public RelationLabelTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

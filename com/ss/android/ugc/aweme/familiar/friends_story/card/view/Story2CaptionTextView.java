package com.ss.android.ugc.aweme.familiar.friends_story.card.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryFlowCaptionFix;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public final class Story2CaptionTextView extends MaxLinesEllipsizeEndTextView {
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public Function1<? super Boolean, Unit> f9741J;

    public final void setOnMeasureCallBack(Function1<? super Boolean, Unit> function1) {
        this.f9741J = function1;
    }

    public final void setOptLine(float f) {
        setOptLineBreak(true);
        Lazy lazy = StoryFlowCaptionFix.LIZ;
        setFixLastLineSpanPos(((Boolean) StoryFlowCaptionFix.LIZ.getValue()).booleanValue());
        setTextViewWidth(f);
    }

    @Override // com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView, com.ss.android.ugc.aweme.views.MentionTextView, X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.car.v.Story2CaptionTextView", "com_ss_android_ugc_aweme_familiar_friends_story_card_view_Story2CaptionTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public Story2CaptionTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.I = "";
    }

    @Override // com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView, com.ss.android.ugc.aweme.views.MentionTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Function1<? super Boolean, Unit> function1 = this.f9741J;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(getMisLongDesc()));
        }
    }
}

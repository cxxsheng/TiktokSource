package com.ss.android.ugc.aweme.tools.draftui.draftbox.widget.mention;

import X.C0XNL;
import X.C2298021EqT;
import X.InterfaceC838320Wnr;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ExpandableMentionTextView extends C2298021EqT implements InterfaceC838320Wnr {
    public int h;

    @Override // X.InterfaceC838320Wnr
    public int getHookAtMaxWidth() {
        return this.h;
    }

    @Override // X.C2298021EqT, X.C1217440hg3, com.ss.android.ugc.tools.view.style.StyleTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.w.men2.ExpandableMentionTextView", "com_ss_android_ugc_aweme_tools_draftui_draftbox_widget_mention_ExpandableMentionTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableMentionTextView(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // X.C2298021EqT, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.h = View.MeasureSpec.getSize(i);
        super.onMeasure(i, i2);
    }
}

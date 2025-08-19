package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import X.C05IA;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DraftTransLoadingLayout extends AbstractLoadingLayout {
    public C05IA f;
    public String g;

    public final String getPromptText() {
        return this.g;
    }

    public final void setPromptText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.g = value;
        C05IA c05ia = this.f;
        if (c05ia != null) {
            c05ia.setPromptText(value);
        }
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final void LIZLLL(int i) {
        int i2;
        View view = this.a;
        int i3 = 0;
        if (view != null) {
            if (i == 0) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            view.setVisibility(i2);
        }
        View view2 = this.b;
        if (i != 1) {
            i3 = 8;
        }
        view2.setVisibility(i3);
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ui.DraftTransLoadingLayout", "com_ss_android_ugc_aweme_tools_draftui_drafttrans_ui_DraftTransLoadingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransLoadingLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = "";
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final View LIZJ(Context context, int i, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        C05IA c05ia = new C05IA(context, attributeSet, i);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c05ia, layoutParams);
        this.f = c05ia;
        return c05ia;
    }
}

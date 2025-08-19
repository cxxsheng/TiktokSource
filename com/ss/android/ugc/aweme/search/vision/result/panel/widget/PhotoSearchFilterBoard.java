package com.ss.android.ugc.aweme.search.vision.result.panel.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PhotoSearchFilterBoard extends FilterBoard {

    /* renamed from: m, reason: collision with root package name */
    public boolean f12177m;

    @Override // com.ss.android.ugc.aweme.search.components.filter.FilterBoard
    public final boolean LIZIZ() {
        return this.f12177m;
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.FilterBoard
    public final void LIZLLL(float f) {
        super.LIZLLL(f);
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.FilterBoard
    public void setFromPhoto(boolean z) {
        this.f12177m = z;
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.FilterBoard, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pa.w.PhotoSearchFilterBoard", "com_ss_android_ugc_aweme_search_vision_result_panel_widget_PhotoSearchFilterBoard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSearchFilterBoard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12177m = true;
    }
}

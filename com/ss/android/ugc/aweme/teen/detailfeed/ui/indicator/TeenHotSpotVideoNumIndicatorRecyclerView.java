package com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator;

import X.C0XNL;
import X.InterfaceC292040BPz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class TeenHotSpotVideoNumIndicatorRecyclerView extends RecyclerView implements InterfaceC292040BPz {
    @Override // X.InterfaceC292040BPz
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.det2.ui.ind1.TeenHotSpotVideoNumIndicatorRecyclerView", "com_ss_android_ugc_aweme_teen_detailfeed_ui_indicator_TeenHotSpotVideoNumIndicatorRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TeenHotSpotVideoNumIndicatorRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TeenHotSpotVideoNumIndicatorRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        setHasFixedSize(true);
        setClipToPadding(false);
    }
}

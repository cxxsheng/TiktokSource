package com.ss.android.ugc.aweme.story.shootvideo.brushsticker.view;

import X.C0S1H;
import X.C0SXL;
import X.C0SXM;
import X.C0XNL;
import X.InterfaceC727150SXm;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEGestureType;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class IMBrushView extends View {
    public float a;
    public float b;
    public InterfaceC727150SXm c;

    public void setStoryBrushListener(InterfaceC727150SXm interfaceC727150SXm) {
        this.c = interfaceC727150SXm;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0SXL c0sxl;
        C0S1H c0s1h;
        C0SXM c0sxm;
        C0SXL c0sxl2;
        C0S1H c0s1h2;
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    InterfaceC727150SXm interfaceC727150SXm = this.c;
                    if (interfaceC727150SXm != null) {
                        float f = x - this.a;
                        float f2 = y - this.b;
                        C0SXL c0sxl3 = ((C0SXM) interfaceC727150SXm).LIZ;
                        C0S1H c0s1h3 = c0sxl3.LIZIZ;
                        if (c0s1h3 != null) {
                            float f3 = c0sxl3.LIZJ;
                            float f4 = c0sxl3.LIZLLL;
                            c0s1h3.LJLLL(x / f3, y / f4, f / f3, f2 / f4);
                        }
                    }
                    this.a = x;
                    this.b = y;
                }
            } else {
                InterfaceC727150SXm interfaceC727150SXm2 = this.c;
                if (interfaceC727150SXm2 != null && (c0s1h2 = (c0sxl2 = (c0sxm = (C0SXM) interfaceC727150SXm2).LIZ).LIZIZ) != null) {
                    c0s1h2.LLJ(x / c0sxl2.LIZJ, y / c0sxl2.LIZLLL, VEGestureType.Pan);
                    if (c0sxm.LIZ.LIZ.getCancelView().getVisibility() == 8) {
                        c0sxm.LIZ.LIZ.getCancelView().setVisibility(0);
                    }
                }
            }
        } else {
            this.a = x;
            this.b = y;
            InterfaceC727150SXm interfaceC727150SXm3 = this.c;
            if (interfaceC727150SXm3 != null && (c0s1h = (c0sxl = ((C0SXM) interfaceC727150SXm3).LIZ).LIZIZ) != null) {
                c0s1h.LJJZ(x / c0sxl.LIZJ, y / c0sxl.LIZLLL, VEGestureType.Pan);
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.brushsticker.v.IMBrushView", "com_ss_android_ugc_aweme_story_shootvideo_brushsticker_view_IMBrushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public IMBrushView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

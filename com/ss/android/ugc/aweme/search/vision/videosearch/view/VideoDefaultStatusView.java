package com.ss.android.ugc.aweme.search.vision.videosearch.view;

import X.C0XNL;
import X.C1197940hAb;
import X.C1198020hAj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes20.dex */
public class VideoDefaultStatusView extends FrameLayout {
    public final List<View> a;
    public C1198020hAj b;
    public int c;
    public boolean d;

    public void setPanelViewModel(C1198020hAj c1198020hAj) {
        this.b = c1198020hAj;
    }

    public final View LIZ(int i) {
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            return (View) ((ArrayList) this.a).get(i);
        }
        return null;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vid33.v.VideoDefaultStatusView", "com_ss_android_ugc_aweme_search_vision_videosearch_view_VideoDefaultStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setStatus(int i) {
        View viewLIZ;
        int i2 = this.c;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0 && (viewLIZ = LIZ(i2)) != null) {
            viewLIZ.setVisibility(4);
        }
        if (i >= 0) {
            setVisibility(0);
            View viewLIZ2 = LIZ(i);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(0);
            }
        } else {
            setVisibility(4);
        }
        this.c = i;
    }

    public final void LIZIZ(C1197940hAb c1197940hAb) {
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).add(c1197940hAb.LIZ);
        ((ArrayList) this.a).add(c1197940hAb.LIZIZ);
        ((ArrayList) this.a).add(c1197940hAb.LIZJ);
        ((ArrayList) this.a).add(c1197940hAb.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (int i = 0; i < ((ArrayList) this.a).size(); i++) {
            View view = (View) ((ArrayList) this.a).get(i);
            if (view != null) {
                view.setVisibility(4);
                addView(view);
            }
        }
    }

    public VideoDefaultStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList(5);
        this.b = null;
        this.c = -1;
        this.d = false;
    }
}

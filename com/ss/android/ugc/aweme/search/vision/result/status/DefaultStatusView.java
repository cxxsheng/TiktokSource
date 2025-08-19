package com.ss.android.ugc.aweme.search.vision.result.status;

import X.C0WS8;
import X.C0XNL;
import X.C1199050hCO;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class DefaultStatusView extends FrameLayout {
    public final List<View> a;
    public int b;
    public boolean c;

    public void setPanelViewModel(C1199050hCO c1199050hCO) {
    }

    public final void LIZJ() {
        int i = this.b;
        if (i == -1) {
            return;
        }
        View viewLIZ = LIZ(i);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(4);
        }
        setVisibility(4);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        this.b = -1;
    }

    public final View LIZ(int i) {
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            return (View) ((ArrayList) this.a).get(i);
        }
        return null;
    }

    public final void LIZLLL(View view) {
        if (!this.c) {
            ((ArrayList) this.a).remove(0);
            ((ArrayList) this.a).add(0, view);
            view.setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, 0);
            addView(view, 0);
            this.c = true;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.sta12.DefaultStatusView", "com_ss_android_ugc_aweme_search_vision_result_status_DefaultStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setStatus(int i) {
        View viewLIZ;
        int i2 = this.b;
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
        this.b = i;
    }

    public final void LIZIZ(C0WS8 c0ws8) {
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).add(c0ws8.LIZ);
        ((ArrayList) this.a).add(c0ws8.LIZIZ);
        ((ArrayList) this.a).add(c0ws8.LIZJ);
        ((ArrayList) this.a).add(c0ws8.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (int i = 0; i < ((ArrayList) this.a).size(); i++) {
            View view = (View) ((ArrayList) this.a).get(i);
            if (view != null) {
                view.setVisibility(4);
                addView(view);
            }
        }
    }

    public DefaultStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList(5);
        this.b = -1;
        this.c = false;
    }
}

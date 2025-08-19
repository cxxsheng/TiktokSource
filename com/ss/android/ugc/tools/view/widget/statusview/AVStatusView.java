package com.ss.android.ugc.tools.view.widget.statusview;

import X.C0XNL;
import X.C1327910kYE;
import X.C1327960kYJ;
import X.InterfaceC1327940kYH;
import X.InterfaceC1327950kYI;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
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

/* loaded from: classes22.dex */
public class AVStatusView extends FrameLayout implements InterfaceC1327940kYH, InterfaceC1327950kYI {
    public final List<View> a;
    public int b;
    public int c;

    public final void LIZIZ() {
        int i = this.b;
        if (i == -1) {
            return;
        }
        View viewLIZ = LIZ(i);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(4);
        }
        setVisibility(4);
        this.b = -1;
    }

    @Override // X.InterfaceC1327940kYH
    public final void onColorModeChange(int i) {
        LIZLLL(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.sta92.AVStatusView", "com_ss_android_ugc_tools_view_widget_statusview_AVStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    public final void LIZLLL(int i) {
        if (i >= 0 && this.c != i) {
            this.c = i;
            View view = (View) ((ArrayList) this.a).get(0);
            if (view instanceof AVLoadingLayout) {
                ((AVLoadingLayout) view).onColorModeChange(this.c);
            }
            KeyEvent.Callback callback = (View) ((ArrayList) this.a).get(1);
            if (callback instanceof InterfaceC1327940kYH) {
                ((InterfaceC1327940kYH) callback).onColorModeChange(this.c);
            }
            View view2 = (View) ((ArrayList) this.a).get(2);
            if (view2 instanceof C1327910kYE) {
                ((C1327910kYE) view2).onColorModeChange(this.c);
            }
            View view3 = (View) ((ArrayList) this.a).get(3);
            if (view3 instanceof C1327910kYE) {
                ((C1327910kYE) view3).onColorModeChange(this.c);
            }
            View view4 = (View) ((ArrayList) this.a).get(4);
            if (view4 instanceof C1327910kYE) {
                ((C1327910kYE) view4).onColorModeChange(this.c);
            }
        }
    }

    @Override // X.InterfaceC1327950kYI
    public void setUseScreenHeight(int i) {
        KeyEvent.Callback callback = (View) ((ArrayList) this.a).get(0);
        if (callback instanceof InterfaceC1327950kYI) {
            ((InterfaceC1327950kYI) callback).setUseScreenHeight(i);
        }
        KeyEvent.Callback callback2 = (View) ((ArrayList) this.a).get(1);
        if (callback2 instanceof InterfaceC1327950kYI) {
            ((InterfaceC1327950kYI) callback2).setUseScreenHeight(i);
        }
        KeyEvent.Callback callback3 = (View) ((ArrayList) this.a).get(2);
        if (callback3 instanceof InterfaceC1327950kYI) {
            ((InterfaceC1327950kYI) callback3).setUseScreenHeight(i);
        }
        KeyEvent.Callback callback4 = (View) ((ArrayList) this.a).get(3);
        if (callback4 instanceof InterfaceC1327950kYI) {
            ((InterfaceC1327950kYI) callback4).setUseScreenHeight(i);
        }
        KeyEvent.Callback callback5 = (View) ((ArrayList) this.a).get(4);
        if (callback5 instanceof InterfaceC1327950kYI) {
            ((InterfaceC1327950kYI) callback5).setUseScreenHeight(i);
        }
    }

    public AVStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new ArrayList(5);
        this.b = -1;
        this.c = 1;
    }

    public final void LIZJ(C1327960kYJ c1327960kYJ, int i) {
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).add(c1327960kYJ.LIZIZ);
        ((ArrayList) this.a).add(c1327960kYJ.LIZJ);
        ((ArrayList) this.a).add(c1327960kYJ.LIZLLL);
        ((ArrayList) this.a).add(null);
        ((ArrayList) this.a).add(null);
        if (c1327960kYJ.LJ < 0) {
            c1327960kYJ.LJ = i;
        }
        LIZLLL(c1327960kYJ.LJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (int i2 = 0; i2 < ((ArrayList) this.a).size(); i2++) {
            View view = (View) ((ArrayList) this.a).get(i2);
            if (view != null) {
                view.setVisibility(4);
                addView(view);
            }
        }
    }
}

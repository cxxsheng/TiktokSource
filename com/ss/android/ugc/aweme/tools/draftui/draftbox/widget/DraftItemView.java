package com.ss.android.ugc.aweme.tools.draftui.draftbox.widget;

import X.C0RKJ;
import X.C0XNL;
import X.C1773990w9i;
import X.InterfaceC426630GhO;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes2.dex */
public class DraftItemView extends LinearLayout {
    public final Scroller a;
    public View b;
    public int c;
    public boolean d;
    public InterfaceC426630GhO e;

    @Override // android.view.View
    public final void computeScroll() {
        if (this.a.computeScrollOffset()) {
            scrollTo(this.a.getCurrX(), this.a.getCurrY());
            InterfaceC426630GhO interfaceC426630GhO = this.e;
            if (interfaceC426630GhO != null) {
                this.a.getCurrX();
                this.a.getCurrY();
                interfaceC426630GhO.getClass();
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        this.c = (int) (((LinearLayout.LayoutParams) r0.getLayoutParams()).width + UIUtils.dip2Px(getContext(), 16.0f));
        if (C0RKJ.LIZ(getContext())) {
            this.c = -this.c;
        }
    }

    public void setOnScrollListener(InterfaceC426630GhO interfaceC426630GhO) {
        this.e = interfaceC426630GhO;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.w.DraftItemView", "com_ss_android_ugc_aweme_tools_draftui_draftbox_widget_DraftItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DraftItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Scroller(context, new C1773990w9i());
    }
}

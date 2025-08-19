package com.ss.android.ugc.aweme.views;

import O.O;
import X.C0XNL;
import X.InterfaceC986380bfN;
import X.InterfaceC991420bnV;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes17.dex */
public class FpsRecyclerView extends RecyclerView {
    public final List<InterfaceC991420bnV> a;
    public List<InterfaceC986380bfN> b;

    public void setLabel(String str) {
    }

    public final void LJIJJLI(InterfaceC991420bnV interfaceC991420bnV) {
        if (!this.a.contains(interfaceC991420bnV)) {
            this.a.add(interfaceC991420bnV);
        }
    }

    public FpsRecyclerView(Context context) {
        super(context);
        this.a = new CopyOnWriteArrayList();
        this.b = null;
    }

    public final void LJJ(InterfaceC986380bfN interfaceC986380bfN) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        ((ArrayList) this.b).add(interfaceC986380bfN);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        try {
            Iterator it = ((CopyOnWriteArrayList) this.a).iterator();
            while (it.hasNext()) {
                ((InterfaceC991420bnV) it.next()).LJJJJLI();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.fps1", "dis2dra", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "FpsRecyclerView", O.C("dispatchDraw err:", e.getMessage()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            List<InterfaceC986380bfN> list = this.b;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((InterfaceC986380bfN) it.next()).onTouch(motionEvent);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vie3.fps1", "dis2toe", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.fps1", "com_ss_android_ugc_aweme_views_FpsRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FpsRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new CopyOnWriteArrayList();
        this.b = null;
    }

    public FpsRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new CopyOnWriteArrayList();
        this.b = null;
    }
}

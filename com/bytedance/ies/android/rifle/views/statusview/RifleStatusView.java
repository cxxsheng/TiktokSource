package com.bytedance.ies.android.rifle.views.statusview;

import X.C0XNL;
import X.C1368805Hf;
import X.C1368905Hg;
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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RifleStatusView extends FrameLayout {
    public final Map<Integer, View> a;
    public int b;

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
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.vie3.sta92.RifleStatusView", "com_bytedance_ies_android_rifle_views_statusview_RifleStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setStatus(int i) {
        int i2 = this.b;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            View view = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i2));
            if (view != null) {
                view.setVisibility(4);
            }
        }
        if (i >= 0) {
            setVisibility(0);
            View view2 = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i));
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            setVisibility(4);
        }
        this.b = i;
    }

    public final void setBuilder(C1368805Hf c1368805Hf) {
        if (c1368805Hf == null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            c1368805Hf = C1368905Hg.LIZ(context);
        }
        ((LinkedHashMap) this.a).clear();
        View view = c1368805Hf.LIZ;
        if (view != null) {
            this.a.put(0, view);
        }
        View view2 = c1368805Hf.LIZIZ;
        if (view2 != null) {
            this.a.put(2, view2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (View view3 : ((LinkedHashMap) this.a).values()) {
            view3.setVisibility(4);
            addView(view3);
        }
    }

    public RifleStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new LinkedHashMap();
        this.b = -1;
    }
}

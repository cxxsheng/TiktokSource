package com.bytedance.ies.dmt.ui.common.rebranding;

import X.C08WA;
import X.C08WB;
import X.C08WC;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;

/* loaded from: classes45.dex */
public class NiceWidthTextView extends DmtTextView {
    public C08WC a;

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.com.rebranding.NiceWidthTextView", "com_bytedance_ies_dmt_ui_common_rebranding_NiceWidthTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NiceWidthTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        C08WB c08wb;
        int iLIZ;
        C08WC c08wc = this.a;
        if (c08wc != null) {
            Class<?> cls = c08wc.getClass();
            HashMap<Class, C08WB> map = C08WA.LIZ;
            synchronized (map) {
                c08wb = map.get(cls);
            }
            if (c08wb != null) {
                iLIZ = c08wb.LIZ;
            } else {
                iLIZ = this.a.LIZ(this);
                C08WA.LIZ(this.a.getClass(), new C08WB(iLIZ));
            }
            i = View.MeasureSpec.makeMeasureSpec(iLIZ, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}

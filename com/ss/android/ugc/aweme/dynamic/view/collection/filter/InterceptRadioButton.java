package com.ss.android.ugc.aweme.dynamic.view.collection.filter;

import X.C0XNL;
import X.InterfaceC282460AvR;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InterceptRadioButton extends DuxRadio {
    public final List<InterfaceC282460AvR> l;

    @Override // android.widget.RadioButton, android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        Iterator it = ((ArrayList) this.l).iterator();
        while (it.hasNext()) {
            if (!((InterfaceC282460AvR) it.next()).LIZ()) {
                return;
            }
        }
        super.toggle();
    }

    @Override // com.bytedance.dux.radio.DuxRadio, androidx.appcompat.widget.AppCompatRadioButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dy.v.col1.fi.InterceptRadioButton", "com_ss_android_ugc_aweme_dynamic_view_collection_filter_InterceptRadioButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterceptRadioButton(Context context, AttributeSet attributeSet) {
        super(0, 48, context, attributeSet, true);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new ArrayList();
    }
}

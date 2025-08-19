package com.ss.android.ugc.aweme.teen.profile.editprofile.view;

import X.C0X4H;
import X.C0X4M;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker;
import defpackage.v2;

/* loaded from: classes14.dex */
public class NonRecurrNumberPicker extends NumberPicker {
    public int L0;

    @Override // com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker
    public final void LIZLLL() {
        this.L0 = 3;
        int i = 0;
        while (true) {
            C0X4H[] c0x4hArr = this.h;
            if (i < c0x4hArr.length) {
                c0x4hArr[i] = new C0X4H((this.x - 3) + i, this.i + (this.L * i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.v.NonRecurrNumberPicker", "com_ss_android_ugc_aweme_teen_profile_editprofile_view_NonRecurrNumberPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker
    public final void LIZIZ(int i) {
        C0X4M c0x4m;
        int i2 = this.h[this.L0].LIZIZ;
        int i3 = i2 + i;
        int i4 = this.b;
        int i5 = this.x;
        int i6 = this.L;
        if (i3 > (i4 / 2) + (i5 * i6) || i2 + i < (i4 / 2) - (((this.w.length - 1) - i5) * i6)) {
            i = (i4 / 2) - i2;
        }
        int i7 = 0;
        while (true) {
            C0X4H[] c0x4hArr = this.h;
            if (i7 < c0x4hArr.length) {
                C0X4H c0x4h = c0x4hArr[i7];
                int i8 = c0x4h.LIZIZ + i;
                c0x4h.LIZIZ = i8;
                int i9 = this.j;
                int i10 = this.L;
                if (i8 >= i9 + i10) {
                    int i11 = this.R;
                    c0x4h.LIZIZ = i8 - ((i11 + 2) * i10);
                    c0x4h.LIZ -= i11 + 2;
                }
                int i12 = c0x4h.LIZIZ;
                if (i12 <= this.i - i10) {
                    int i13 = this.R;
                    c0x4h.LIZIZ = i12 + ((i13 + 2) * i10);
                    c0x4h.LIZ += i13 + 2;
                }
                if (Math.abs(c0x4h.LIZIZ - (this.b / 2)) < this.L / 4) {
                    int i14 = this.p;
                    int i15 = this.h[i7].LIZ;
                    if (i15 >= 0) {
                        int[] iArr = this.w;
                        if (i15 < iArr.length) {
                            this.L0 = i7;
                            this.x = i15;
                            this.p = iArr[i15];
                        }
                    }
                    int i16 = this.p;
                    if (i14 != i16 && (c0x4m = this.P) != null) {
                        c0x4m.LIZ(this, i14, i16);
                    }
                }
                i7++;
            } else {
                return;
            }
        }
    }

    public NonRecurrNumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

package com.ss.android.ugc.aweme.following.ui.view;

import X.C0XL1;
import X.C0XNL;
import X.C0XO8;
import X.C0XOB;
import X.C0XOC;
import X.C0XOD;
import X.C0XOG;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FollowingCategoryEntrance extends LinearLayout implements C0XOG {
    public C0XOD a;
    public C0XOB b;
    public C0XOC c;
    public C0XO8 d;
    public String e;

    @Override // X.C0XOG
    public final void LIZJ(int i) {
        C0XO8 c0xo8 = this.d;
        if (c0xo8 != null) {
            c0xo8.setCount(i);
        }
    }

    @Override // X.C0XOG
    public final void LIZ(C0XL1 model) {
        int count;
        Intrinsics.checkNotNullParameter(model, "model");
        C0XO8 c0xo8 = this.d;
        if (c0xo8 != null && (count = c0xo8.getCount()) > 0) {
            int i = model.LIZ;
            if (i != 0) {
                if (i == 2) {
                    count--;
                }
            } else {
                count++;
            }
            LIZJ(count);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.FollowingCategoryEntrance", "com_ss_android_ugc_aweme_following_ui_view_FollowingCategoryEntrance_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x012a  */
    @Override // X.C0XOG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.view.FollowingCategoryEntrance.LIZIZ(java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowingCategoryEntrance(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = "";
        setOrientation(0);
    }

    @Override // X.C0XOG
    public final void LIZLLL(int i, int i2, int i3) {
        C0XOD c0xod = this.a;
        if (c0xod != null) {
            c0xod.setCount(i);
        }
        C0XOB c0xob = this.b;
        if (c0xob != null) {
            c0xob.setCount(i2);
        }
        C0XOC c0xoc = this.c;
        if (c0xoc != null) {
            c0xoc.setCount(i3);
        }
    }
}

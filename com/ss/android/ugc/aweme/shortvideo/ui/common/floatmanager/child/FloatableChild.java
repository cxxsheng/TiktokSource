package com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child;

import X.C046T;
import X.C0XNL;
import X.C2335081GLv;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.FloatableFloatGroup;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class FloatableChild extends ViewGroup {
    public final int[] a;
    public C046T b;

    public final void LIZ() {
        FloatableFloatGroup floatableFloatGroup;
        C046T c046t = this.b;
        if (c046t != null && (floatableFloatGroup = c046t.a.get(this)) != null) {
            floatableFloatGroup.LIZLLL();
        }
    }

    public final boolean LIZIZ() {
        FloatableFloatGroup floatableFloatGroup;
        C046T c046t = this.b;
        if (c046t == null || (floatableFloatGroup = c046t.a.get(this)) == null || floatableFloatGroup.LJ == null) {
            return false;
        }
        return true;
    }

    public final void LIZJ(C2335081GLv floatArea) {
        FloatableFloatGroup floatableFloatGroup;
        Intrinsics.checkNotNullParameter(floatArea, "floatArea");
        C046T c046t = this.b;
        if (c046t != null && (floatableFloatGroup = c046t.a.get(this)) != null) {
            floatableFloatGroup.LJFF(floatArea);
        }
    }

    public final void LIZLLL(C2335081GLv floatArea) {
        FloatableFloatGroup floatableFloatGroup;
        Intrinsics.checkNotNullParameter(floatArea, "floatArea");
        C046T c046t = this.b;
        if (c046t != null && (floatableFloatGroup = c046t.a.get(this)) != null) {
            floatableFloatGroup.LJI(floatArea);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (getChildCount() <= 1) {
        } else {
            throw new IllegalStateException("不能有多个子控件");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.floatmanager.chi.FloatableChild", "com_ss_android_ugc_aweme_shortvideo_ui_common_floatmanager_child_FloatableChild_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatableChild(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        int[] iArr = new int[2];
        int i = 0;
        do {
            iArr[i] = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
            i++;
        } while (i < 2);
        this.a = iArr;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (getChildCount() == 0) {
            if (LIZIZ()) {
                int[] iArr = this.a;
                super.onMeasure(iArr[0], iArr[1]);
                return;
            } else {
                super.onMeasure(i, i2);
                return;
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(i, i2);
        this.a[0] = View.MeasureSpec.makeMeasureSpec(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth(), 1073741824);
        this.a[1] = View.MeasureSpec.makeMeasureSpec(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight(), 1073741824);
        int[] iArr2 = this.a;
        super.onMeasure(iArr2[0], iArr2[1]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getChildCount() == 0) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
    }
}

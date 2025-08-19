package com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive;

import X.C0XNL;
import X.C2145108Lu;
import X.C2145408Lx;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class CloneLayout extends ViewGroup {
    public final int[] a;

    public static C2145108Lu LIZIZ(View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        C2145108Lu c2145108Lu = new C2145108Lu(view.getWidth(), view.getHeight());
        c2145108Lu.LIZ = iArr[0];
        c2145108Lu.LIZIZ = iArr[1];
        return c2145108Lu;
    }

    public final void LIZ(C2145408Lx view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof C2145408Lx) {
            WeakReference<View> cloneRef = view.getCloneRef();
            if (cloneRef != null && (view2 = cloneRef.get()) != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (!(layoutParams instanceof C2145108Lu)) {
                    layoutParams = LIZIZ(view2);
                }
                addView(view, layoutParams);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParamsLIZIZ = LIZIZ(view);
        C2145408Lx c2145408Lx = new C2145408Lx(view.getContext());
        c2145408Lx.LIZ(view);
        addView(c2145408Lx, layoutParamsLIZIZ);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.CloneLayout", "com_ss_android_ugc_aweme_im_sdk_chat_skylightinteractive_CloneLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloneLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new int[2];
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3).measure(i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C2145108Lu c2145108Lu;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, this.a);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            if ((layoutParams instanceof C2145108Lu) && (c2145108Lu = (C2145108Lu) layoutParams) != null) {
                int i6 = c2145108Lu.LIZ;
                int[] iArr = this.a;
                int i7 = i6 - iArr[0];
                int i8 = c2145108Lu.LIZIZ - iArr[1];
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i7, i8, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + i7, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + i8);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i, i2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + i2);
            }
        }
    }
}

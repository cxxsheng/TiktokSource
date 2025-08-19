package com.ss.android.ugc.aweme.commerce.sdk.feed.video.product;

import X.C047R;
import X.C047S;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECDotLayout extends LinearLayout {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vi.pro14.ECDotLayout", "com_ss_android_ugc_aweme_commerce_sdk_feed_video_product_ECDotLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDotSelected(int i) {
        C047R c047r;
        C047R c047r2;
        if (i >= 0 && i < getChildCount()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i == i2) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C047R) && (c047r2 = (C047R) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                        c047r2.setColor(-1);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof C047R) && (c047r = (C047R) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                        c047r.setColor(1476395007);
                    }
                }
            }
        }
    }

    public final void setDotNum(int i) {
        if (i <= 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            return;
        }
        if (i == getChildCount()) {
            return;
        }
        while (getChildCount() > i) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, getChildCount() - 1);
        }
        int childCount = i - getChildCount();
        if (childCount > 0) {
            int i2 = 0;
            do {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View c047r = new C047R(context);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C047S.LIZ(6), C047S.LIZ(6));
                if (getChildCount() > 0) {
                    layoutParams.setMargins(C047S.LIZ(6), 0, 0, 0);
                }
                addView(c047r, layoutParams);
                i2++;
            } while (i2 < childCount);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECDotLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
    }
}

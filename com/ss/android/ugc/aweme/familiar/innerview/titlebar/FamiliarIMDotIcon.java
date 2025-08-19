package com.ss.android.ugc.aweme.familiar.innerview.titlebar;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FamiliarIMDotIcon extends FrameLayout {
    public static int b;
    public final DuxBadgeView a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FamiliarIMDotIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final int getImCount() {
        return b;
    }

    public static final void setImCount(int i) {
        b = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.tit.FamiliarIMDotIcon", "com_ss_android_ugc_aweme_familiar_innerview_titlebar_FamiliarIMDotIcon_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCount(int i) {
        b = i;
        if (i <= 0) {
            setContentDescription("新消息，按钮");
            DuxBadgeView duxBadgeView = this.a;
            if (duxBadgeView != null) {
                duxBadgeView.hide();
                return;
            }
            return;
        }
        int iMin = Math.min(i, 99);
        String str = String.format("有 %s 条新消息，按钮", Arrays.copyOf(new Object[]{Integer.valueOf(iMin)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        setContentDescription(str);
        DuxBadgeView duxBadgeView2 = this.a;
        if (duxBadgeView2 == null) {
            return;
        }
        duxBadgeView2.LJJIFFI(iMin);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FamiliarIMDotIcon(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d108e, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h_7);
        DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h_y);
        duxBadgeView.LJJ(12.0f, 16);
        this.a = duxBadgeView;
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS888S0100000_4(context, 192));
    }
}

package com.ss.android.ugc.aweme.discover.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RelatedUserLayout extends FrameLayout {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RelatedUserLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.RelatedUserLayout", "com_ss_android_ugc_aweme_discover_ui_RelatedUserLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RelatedUserLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        int iDp2px = UnitUtils.dp2px(16.0d);
        this.a = iDp2px;
        int iDp2px2 = UnitUtils.dp2px(2.0d);
        this.b = iDp2px2;
        int iDp2px3 = UnitUtils.dp2px(12.0d);
        this.c = iDp2px3;
        this.d = R.color.__res_0x7f0623fc;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040164, R.attr.__res_0x7f04016e, R.attr.__res_0x7f040170, R.attr.__res_0x7f040172, R.attr.__res_0x7f040173});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, iDp2px);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, iDp2px2);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, iDp2px3);
        this.d = typedArrayObtainStyledAttributes.getResourceId(2, R.color.__res_0x7f0623fc);
        typedArrayObtainStyledAttributes.recycle();
    }
}

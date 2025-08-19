package com.bytedance.android.shopping.anchorv4.voavhs.detailhead;

import X.C0XNL;
import X.C326420Ck9;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4DetailTextTabView extends AppCompatTextView {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    private final int getMaxViewWidth() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final int getMinViewWidth() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final int getViewHeight() {
        return ((Number) this.a.getValue()).intValue();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = getViewHeight();
        setMaxWidth(getMaxViewWidth());
        setMinWidth(getMinViewWidth());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.det20.AnchorV4DetailTextTabView", "com_bytedance_android_shopping_anchorv4_voavhs_detailhead_AnchorV4DetailTextTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4DetailTextTabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(329));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(context, 435));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(328));
        C326420Ck9.LIZ(12.0d);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setGravity(17);
    }
}

package com.ss.android.ugc.aweme.editSticker.text.view;

import X.C0XNL;
import X.C835370Wj6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ConstrainedHeightStickerEditText extends TextStickerEditText {
    public boolean A;
    public final Lazy B;

    public final boolean getConstrainHeight() {
        return this.A;
    }

    private final C835370Wj6 getHeightConstrainHelper() {
        if (this.A) {
            return get_heightConstrainHelper();
        }
        return null;
    }

    private final C835370Wj6 get_heightConstrainHelper() {
        return (C835370Wj6) this.B.getValue();
    }

    public final void setConstrainHeight(boolean z) {
        this.A = z;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText, X.C764090TrQ, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.ConstrainedHeightStickerEditText", "com_ss_android_ugc_aweme_editSticker_text_view_ConstrainedHeightStickerEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstrainedHeightStickerEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.A = true;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 317));
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C835370Wj6 heightConstrainHelper = getHeightConstrainHelper();
        if (heightConstrainHelper != null) {
            heightConstrainHelper.LIZIZ(i2, new ALambdaS957S0100000_20(this, 15));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C835370Wj6 heightConstrainHelper = getHeightConstrainHelper();
        if (heightConstrainHelper != null) {
            heightConstrainHelper.LIZ();
        }
    }
}

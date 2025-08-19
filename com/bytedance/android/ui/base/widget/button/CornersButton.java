package com.bytedance.android.ui.base.widget.button;

import X.C0XNL;
import X.C839550Wpq;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class CornersButton extends C839550Wpq {
    public boolean i;
    public boolean j;

    public final boolean getAlwaysClickable() {
        return this.j;
    }

    public final void setAlwaysClickable(boolean z) {
        this.j = z;
    }

    public final void setBgColor(int i) {
        if (getBackground() instanceof BackgroundDrawable) {
            Drawable background = getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type com.bytedance.android.ui.base.widget.round.BackgroundDrawable");
            BackgroundDrawable backgroundDrawable = (BackgroundDrawable) background;
            backgroundDrawable.setBgColor(i);
            backgroundDrawable.invalidate();
        }
    }

    @Override // X.C839550Wpq, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled() && this.j) {
            zOnTouchEvent = true;
            if (event.getActionMasked() == 1) {
                performClick();
            }
            super.onTouchEvent(event);
        } else {
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ui.ba.w.but.CornersButton", "com_bytedance_android_ui_base_widget_button_CornersButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CornersButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CornersButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.checked, com.ss.android.ugc.aweme.R.attr.__res_0x7f04009a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040166, com.ss.android.ugc.aweme.R.attr.__res_0x7f040167, com.ss.android.ugc.aweme.R.attr.__res_0x7f040168, com.ss.android.ugc.aweme.R.attr.__res_0x7f04016f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040175, com.ss.android.ugc.aweme.R.attr.__res_0x7f040177, com.ss.android.ugc.aweme.R.attr.__res_0x7f040179, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401f8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401f9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401fa, com.ss.android.ugc.aweme.R.attr.__res_0x7f040209, com.ss.android.ugc.aweme.R.attr.__res_0x7f040568, com.ss.android.ugc.aweme.R.attr.__res_0x7f040569, com.ss.android.ugc.aweme.R.attr.__res_0x7f040699, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069a, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a2, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a6});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.j = typedArrayObtainStyledAttributes.getBoolean(1, this.j);
            typedArrayObtainStyledAttributes.recycle();
        }
        setBackground(new BackgroundDrawable(context, attributeSet, false));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.i && (getBackground() instanceof BackgroundDrawable) && getHeight() > 0) {
            this.i = true;
            Drawable background = getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type com.bytedance.android.ui.base.widget.round.BackgroundDrawable");
            BackgroundDrawable backgroundDrawable = (BackgroundDrawable) background;
            if (backgroundDrawable.r <= 0.0f && backgroundDrawable.s <= 0.0f && backgroundDrawable.f7310t <= 0.0f && backgroundDrawable.u <= 0.0f) {
                backgroundDrawable.setCornerRadius(getHeight() / 2);
                backgroundDrawable.invalidate();
            } else {
                backgroundDrawable.invalidate();
            }
        }
    }
}

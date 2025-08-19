package com.ss.android.ugc.aweme.setting.theme.views;

import X.C0XNL;
import X.C1112704Gs;
import X.InterfaceC511610JvA;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ThemedCheckbox extends DuxCheckBox implements InterfaceC511610JvA {

    /* renamed from: t, reason: collision with root package name */
    public C1112704Gs f12280t;

    public final C1112704Gs getThemedDrawables() {
        return this.f12280t;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setThemedDrawables(C1112704Gs c1112704Gs) {
        this.f12280t = c1112704Gs;
    }

    @Override // X.InterfaceC511610JvA
    public final void onThemeChanged(int i) {
        Drawable drawable;
        C1112704Gs c1112704Gs = this.f12280t;
        if (c1112704Gs != null) {
            if (i == 0) {
                drawable = c1112704Gs.LIZIZ;
            } else {
                drawable = c1112704Gs.LIZ;
            }
            setButtonDrawable(drawable);
        }
    }

    @Override // com.bytedance.dux.widget.DuxCheckBox, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.vie3.ThemedCheckbox", "com_ss_android_ugc_aweme_setting_theme_views_ThemedCheckbox_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemedCheckbox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedCheckbox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 24);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404b7, R.attr.__res_0x7f040950});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(1);
        if (drawable != null && drawable2 != null) {
            this.f12280t = new C1112704Gs(drawable, drawable2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

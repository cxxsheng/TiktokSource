package com.ss.android.ugc.aweme.setting.theme.views;

import X.C0XNL;
import X.C1112604Gr;
import X.C1112704Gs;
import X.InterfaceC511610JvA;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.ImageViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.RoundedCornersDrawable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ThemedImageView extends AppCompatImageView implements InterfaceC511610JvA {
    public final C1112604Gr a;
    public final C1112704Gs b;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // X.InterfaceC511610JvA
    public final void onThemeChanged(int i) {
        Drawable drawable;
        int i2;
        C1112604Gr c1112604Gr = this.a;
        if (c1112604Gr != null) {
            if (i == 0) {
                i2 = c1112604Gr.LIZIZ;
            } else {
                i2 = c1112604Gr.LIZ;
            }
            ImageViewCompat.setImageTintList(this, ColorStateList.valueOf(i2));
        }
        C1112704Gs c1112704Gs = this.b;
        if (c1112704Gs != null) {
            if (i == 0) {
                drawable = c1112704Gs.LIZIZ;
            } else {
                drawable = c1112704Gs.LIZ;
            }
            setImageDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.vie3.ThemedImageView", "com_ss_android_ugc_aweme_setting_theme_views_ThemedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedImageView(Context context, AttributeSet attributeSet, int i) {
        Drawable drawable;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404b9, R.attr.__res_0x7f0404bc, R.attr.__res_0x7f040952, R.attr.__res_0x7f040955, R.attr.__res_0x7f040b43});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(0);
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(2);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(3, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
        if (drawable2 != null && drawable3 != null) {
            this.b = new C1112704Gs(drawable2, drawable3);
        } else {
            Drawable drawable4 = getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable4, "getDrawable(...)");
            Drawable drawableMutate = getDrawable().mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            this.b = new C1112704Gs(drawable4, drawableMutate);
        }
        if (color != 0 && color2 != 0) {
            this.a = new C1112604Gr(color, color2);
        }
        if (dimensionPixelOffset > 0) {
            C1112704Gs c1112704Gs = this.b;
            if (c1112704Gs != null) {
                drawable = c1112704Gs.LIZ;
            } else {
                drawable = null;
            }
            RoundedCornersDrawable roundedCornersDrawable = new RoundedCornersDrawable(drawable);
            float f = dimensionPixelOffset;
            roundedCornersDrawable.setRadius(f);
            C1112704Gs c1112704Gs2 = this.b;
            RoundedCornersDrawable roundedCornersDrawable2 = new RoundedCornersDrawable(c1112704Gs2 != null ? c1112704Gs2.LIZIZ : null);
            roundedCornersDrawable2.setRadius(f);
            this.b = new C1112704Gs(roundedCornersDrawable, roundedCornersDrawable2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

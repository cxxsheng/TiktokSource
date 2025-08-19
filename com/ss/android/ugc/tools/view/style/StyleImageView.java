package com.ss.android.ugc.tools.view.style;

import X.C0X0R;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class StyleImageView extends AppCompatImageView {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setDefaultTintColor(int i) {
        this.c = i;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        LIZJ(drawable);
    }

    public final void setSelectTintColor(int i) {
        this.d = i;
    }

    public final void setUnSelectTintColor(int i) {
        this.e = i;
    }

    public final void setEnableSelectionTint(boolean z) {
        this.b = z;
        if (!z) {
            this.f = this.c;
        }
    }

    public final void setEnableTint(boolean z) {
        boolean z2 = this.a;
        this.a = z;
        if (!z2 && z) {
            LIZJ(getDrawable());
        }
    }

    public final void LIZJ(Drawable drawable) {
        if (this.a) {
            super.setImageDrawable(C0X0R.LJ(drawable, this.f));
        } else {
            super.setImageDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setSelected(boolean z) {
        int i;
        super.setSelected(z);
        if (this.b) {
            if (z) {
                i = this.d;
            } else {
                i = this.e;
            }
            this.f = i;
            LIZJ(getDrawable());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.StyleImageView", "com_ss_android_ugc_tools_view_style_StyleImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e24, R.attr.__res_0x7f040e25, R.attr.__res_0x7f040e26, R.attr.__res_0x7f040e27, R.attr.__res_0x7f040e28, R.attr.__res_0x7f040e29, R.attr.__res_0x7f040e2a, R.attr.__res_0x7f040e2b, R.attr.__res_0x7f040e2c, R.attr.__res_0x7f040e2d, R.attr.__res_0x7f040e2e, R.attr.__res_0x7f040e2f, R.attr.__res_0x7f040e30, R.attr.__res_0x7f040e31, R.attr.__res_0x7f040e32, R.attr.__res_0x7f040e33, R.attr.__res_0x7f040e34, R.attr.__res_0x7f040e35, R.attr.__res_0x7f040e36, R.attr.__res_0x7f040e37, R.attr.__res_0x7f040e38, R.attr.__res_0x7f040e39, R.attr.__res_0x7f040e3a, R.attr.__res_0x7f040e3b, R.attr.__res_0x7f040e3c, R.attr.__res_0x7f040e3d, R.attr.__res_0x7f040e3e, R.attr.__res_0x7f040e3f});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.a = typedArrayObtainStyledAttributes.getBoolean(5, true);
            this.b = typedArrayObtainStyledAttributes.getBoolean(3, true);
            this.c = typedArrayObtainStyledAttributes.getColor(24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c27));
            this.d = typedArrayObtainStyledAttributes.getColor(25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c27));
            this.e = typedArrayObtainStyledAttributes.getColor(26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c28));
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.a = true;
            this.b = true;
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c27);
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c27);
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c28);
        }
        this.f = this.c;
        if (this.a) {
            LIZJ(getDrawable());
        }
    }
}

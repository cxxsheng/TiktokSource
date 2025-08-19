package com.ss.android.ugc.aweme.face2face.v2;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class F2FFunctionView extends LinearLayout {
    private final ImageView getImageView() {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.image);
    }

    private final TextView getTextView() {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text);
    }

    public final void setImageDrawable(Drawable drawable) {
        if (drawable != null) {
            getImageView().setImageDrawable(drawable);
        }
    }

    public final void setImageResource(int i) {
        if (i != 0) {
            getImageView().setImageResource(i);
        }
    }

    public final void setText(CharSequence charSequence) {
        if (charSequence != null) {
            getTextView().setText(charSequence);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.v2.F2FFunctionView", "com_ss_android_ugc_aweme_face2face_v2_F2FFunctionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FFunctionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setMinimumWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 65, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4479, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0406f6, R.attr.__res_0x7f040d82}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        if (numValueOf.intValue() != 0) {
            getImageView().setImageResource(numValueOf.intValue());
        }
        String string = typedArrayObtainStyledAttributes.getString(1);
        if (string != null) {
            getTextView().setText(string);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

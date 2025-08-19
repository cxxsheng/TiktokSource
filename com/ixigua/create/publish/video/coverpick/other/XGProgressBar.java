package com.ixigua.create.publish.video.coverpick.other;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ProgressBar;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class XGProgressBar extends ProgressBar {
    public int a;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public XGProgressBar(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        Drawable drawableMutate;
        super(context, attributeSet);
        if (context != null) {
            setIndeterminateDrawable(null);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040f46});
            if (typedArrayObtainStyledAttributes != null) {
                this.a = typedArrayObtainStyledAttributes.getResourceId(0, R.color.__res_0x7f060907);
                typedArrayObtainStyledAttributes.recycle();
            }
            int i = this.a;
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(android.R.style.Widget.Material.Light.ProgressBar.Large, new int[]{android.R.attr.indeterminateDrawable});
            if (typedArrayObtainStyledAttributes2 != null) {
                Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(0);
                typedArrayObtainStyledAttributes2.recycle();
                if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i));
                    setIndeterminateDrawable(drawableMutate);
                    setProgressDrawable(drawableMutate);
                }
            }
        }
    }
}

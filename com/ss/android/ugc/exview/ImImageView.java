package com.ss.android.ugc.exview;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImImageViewExperiment;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ImImageView extends AppCompatImageView {
    public int a;
    public boolean b;
    public String c;
    public int d;
    public boolean e;
    public boolean f;

    public final boolean getAttach() {
        return this.f;
    }

    public final int getBitmapByteCount() {
        return this.d;
    }

    public final String getFrom2() {
        return this.c;
    }

    public final boolean getHasRecord() {
        return this.e;
    }

    public final boolean getHasResIdChange() {
        return this.b;
    }

    public final int getResId() {
        return this.a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = false;
        ImageStopLossLanect.clearImage(this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        if (ABImImageViewExperiment.LIZ()) {
            this.f = true;
            if (getVisibility() != 8 && this.f && this.b && (i = this.a) > 0) {
                super.setImageResource(i);
                this.b = false;
            }
        }
    }

    public final void setAttach(boolean z) {
        this.f = z;
    }

    public final void setBitmapByteCount(int i) {
        this.d = i;
    }

    public final void setFrom2(String str) {
        this.c = str;
    }

    public final void setHasRecord(boolean z) {
        this.e = z;
    }

    public final void setHasResIdChange(boolean z) {
        this.b = z;
    }

    public final void setResId(int i) {
        this.a = i;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setPendingResId(0);
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        setPendingResId(0);
        super.setImageDrawable(drawable);
    }

    private final void setPendingResId(int i) {
        if (this.a != i) {
            this.b = true;
            this.a = i;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImImageView(Context c) {
        this(c, null);
        Intrinsics.checkNotNullParameter(c, "c");
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        int i2;
        super.setVisibility(i);
        if (ABImImageViewExperiment.LIZ() && i != 8 && this.f && this.b && (i2 = this.a) > 0) {
            super.setImageResource(i2);
            this.b = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.exv.ImImageView", "com_ss_android_ugc_exview_ImImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        if (ABImImageViewExperiment.LIZ()) {
            setPendingResId(i);
            if (getVisibility() != 8 && this.f) {
                super.setImageResource(i);
                this.b = false;
                return;
            }
            return;
        }
        super.setImageResource(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImImageView(Context c, AttributeSet attributeSet) {
        this(c, attributeSet, 0);
        Intrinsics.checkNotNullParameter(c, "c");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImImageView(Context c, AttributeSet attributeSet, int i) {
        super(c, attributeSet, 0);
        Intrinsics.checkNotNullParameter(c, "c");
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040614, R.attr.__res_0x7f040c82}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.c = typedArrayObtainStyledAttributes.getString(0);
        if (ABImImageViewExperiment.LIZ()) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId != 0) {
                setPendingResId(resourceId);
            }
        } else {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
            if (drawable != null) {
                setImageDrawable(drawable);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

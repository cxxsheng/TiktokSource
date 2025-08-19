package com.ss.android.ugc.aweme.profile.cardentry;

import X.C0XNL;
import X.C2214708fG;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CardEntriesScrollBar extends View {
    public final int a;
    public final int b;
    public float c;
    public C2214708fG d;

    private final Drawable getDefaultThumbDrawable() {
        return ContextCompat.getDrawable(getContext(), this.a);
    }

    private final Drawable getDefaultTrackDrawable() {
        return ContextCompat.getDrawable(getContext(), this.b);
    }

    public final void setupScrollBar(C2214708fG config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = config;
    }

    public final void setProgress(float f) {
        if (!Float.isInfinite(f) && !Float.isNaN(f) && f >= 0.0f && f <= 1.0f) {
            this.c = f;
            invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.CardEntriesScrollBar", "com_ss_android_ugc_aweme_profile_cardentry_CardEntriesScrollBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.d.getClass();
        Drawable defaultTrackDrawable = getDefaultTrackDrawable();
        if (defaultTrackDrawable != null) {
            defaultTrackDrawable.setBounds(0, 0, this.d.LIZIZ, getMeasuredHeight());
            defaultTrackDrawable.draw(canvas);
        }
        int i = this.d.LIZ;
        int measuredWidth = (int) ((getMeasuredWidth() - i) * this.c);
        this.d.getClass();
        Drawable defaultThumbDrawable = getDefaultThumbDrawable();
        if (defaultThumbDrawable != null) {
            defaultThumbDrawable.setBounds(measuredWidth, 0, i + measuredWidth, getMeasuredHeight());
            defaultThumbDrawable.draw(canvas);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardEntriesScrollBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = R.drawable.__res_0x7f084f53;
        this.b = R.drawable.__res_0x7f084f54;
        this.d = new C2214708fG();
    }
}

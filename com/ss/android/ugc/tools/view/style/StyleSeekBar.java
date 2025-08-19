package com.ss.android.ugc.tools.view.style;

import X.C0QZ3;
import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class StyleSeekBar extends FilterBeautySeekBar {
    public ClipDrawable p;

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        super.setProgress(i);
        ClipDrawable clipDrawable = this.p;
        if (clipDrawable != null) {
            clipDrawable.setLevel((i * 10000) / getMax());
        }
    }

    @Override // com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar, androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.StyleSeekBar", "com_ss_android_ugc_tools_view_style_StyleSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarStyle);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleSeekBar(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        int dimension;
        int dimension2;
        int dimension3;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f061c03);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040e24, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e25, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e26, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e27, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e28, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e29, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e2a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e2b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e2c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e2d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e2e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e2f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e30, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e31, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e32, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e33, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e34, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e35, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e36, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e37, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e38, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e39, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e3a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e3b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e3c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e3d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e3e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e3f});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            dimension = (int) typedArrayObtainStyledAttributes.getDimension(17, 0.0f);
            dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(23, 0.0f);
            dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(22, 0.0f);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = typedArrayObtainStyledAttributes.getColor(16, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            dimension = 0;
            dimension2 = 0;
            dimension3 = 0;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
        C0QZ3 c0qz3 = new C0QZ3();
        c0qz3.LIZLLL(1);
        c0qz3.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        c0qz3.LJ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 0);
        c0qz3.LJFF = Integer.valueOf(dimension3);
        c0qz3.LJI = Integer.valueOf(dimension2);
        setThumb(c0qz3.LIZ());
        setSplitTrack(true);
        C0QZ3 c0qz32 = new C0QZ3();
        c0qz32.LIZLLL(0);
        c0qz32.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        c0qz32.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0);
        float f = dimension;
        c0qz32.LIZJ(f);
        ClipDrawable clipDrawable = new ClipDrawable(c0qz32.LIZ(), 8388611, 1);
        this.p = clipDrawable;
        clipDrawable.setLevel((getProgress() * 10000) / getMax());
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f061bed);
        C0QZ3 c0qz33 = new C0QZ3();
        c0qz33.LIZLLL(0);
        c0qz33.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        c0qz33.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 0);
        c0qz33.LIZJ(f);
        setProgressDrawable(new LayerDrawable(new Drawable[]{c0qz33.LIZ(), clipDrawable}));
    }
}

package com.ss.android.ugc.aweme.music.uipack.view;

import X.C04DG;
import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MusicUIPackRelativeLayout extends RelativeLayout {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.MusicUIPackRelativeLayout", "com_ss_android_ugc_aweme_music_uipack_view_MusicUIPackRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicUIPackRelativeLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        boolean z;
        float dimension;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c24);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04019f, R.attr.__res_0x7f0401f0, R.attr.__res_0x7f0402ac, R.attr.__res_0x7f0403ab, R.attr.__res_0x7f04057c, R.attr.__res_0x7f0405cf, R.attr.__res_0x7f040615, R.attr.__res_0x7f040759, R.attr.__res_0x7f04075a, R.attr.__res_0x7f04075b, R.attr.__res_0x7f04075c, R.attr.__res_0x7f04076a, R.attr.__res_0x7f04076b, R.attr.__res_0x7f04076c, R.attr.__res_0x7f04076d, R.attr.__res_0x7f04076e, R.attr.__res_0x7f040770, R.attr.__res_0x7f040771, R.attr.__res_0x7f040772, R.attr.__res_0x7f040783, R.attr.__res_0x7f040784, R.attr.__res_0x7f040785, R.attr.__res_0x7f040787, R.attr.__res_0x7f0407c5, R.attr.__res_0x7f040865, R.attr.__res_0x7f04088e, R.attr.__res_0x7f040926, R.attr.__res_0x7f04094c, R.attr.__res_0x7f040970, R.attr.__res_0x7f040984, R.attr.__res_0x7f0409ad, R.attr.__res_0x7f0409ae, R.attr.__res_0x7f040b36, R.attr.__res_0x7f040bf7, R.attr.__res_0x7f040bfe, R.attr.__res_0x7f040c34, R.attr.__res_0x7f040c35, R.attr.__res_0x7f040d21, R.attr.__res_0x7f040d98, R.attr.__res_0x7f040d9f, R.attr.__res_0x7f040da6, R.attr.__res_0x7f040dbb, R.attr.__res_0x7f040dbc, R.attr.__res_0x7f040dc0, R.attr.__res_0x7f040dc1, R.attr.__res_0x7f040dda, R.attr.__res_0x7f040e09, R.attr.__res_0x7f040eca, R.attr.__res_0x7f040ed9, R.attr.__res_0x7f040eda});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            dimension = typedArrayObtainStyledAttributes.getDimension(32, 0.0f);
            z = typedArrayObtainStyledAttributes.getBoolean(46, false);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = typedArrayObtainStyledAttributes.getColor(1, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            z = false;
            dimension = 0.0f;
        }
        C04DG c04dg = new C04DG();
        c04dg.LIZIZ = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        c04dg.LIZJ = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        c04dg.LIZLLL = 0;
        c04dg.LIZ = 0;
        if (z) {
            c04dg.LJFF = new float[]{dimension, dimension, dimension, dimension, 0.0f, 0.0f, 0.0f, 0.0f};
        } else {
            c04dg.LJ = Float.valueOf(dimension);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        Integer num = c04dg.LIZ;
        if (num != null) {
            gradientDrawable.setShape(num.intValue());
        }
        Integer num2 = c04dg.LIZIZ;
        if (num2 != null) {
            gradientDrawable.setColor(num2.intValue());
        }
        Integer num3 = c04dg.LIZJ;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            Integer num4 = c04dg.LIZLLL;
            Intrinsics.checkNotNull(num4);
            gradientDrawable.setStroke(num4.intValue(), iIntValue);
        }
        Float f = c04dg.LJ;
        if (f != null) {
            gradientDrawable.setCornerRadius(f.floatValue());
        }
        float[] fArr = c04dg.LJFF;
        if (fArr != C04DG.LJI) {
            gradientDrawable.setCornerRadii(fArr);
        }
        setBackground(gradientDrawable);
    }
}

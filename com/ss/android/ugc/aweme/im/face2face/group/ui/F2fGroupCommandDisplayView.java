package com.ss.android.ugc.aweme.im.face2face.group.ui;

import X.AnonymousClass0423;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class F2fGroupCommandDisplayView extends LinearLayout {
    public Integer a;
    public Drawable b;

    public final Drawable getDotBg() {
        return this.b;
    }

    public final Integer getNumberColor() {
        return this.a;
    }

    public final void setDotBg(Drawable drawable) {
        this.b = drawable;
    }

    public final void setNumberColor(Integer num) {
        this.a = num;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.ui.F2fGroupCommandDisplayView", "com_ss_android_ugc_aweme_im_face2face_group_ui_F2fGroupCommandDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AnonymousClass0423 anonymousClass0423 = new AnonymousClass0423(context);
            Drawable drawable = this.b;
            if (drawable != null) {
                anonymousClass0423.LIZ(R.id._394_res_0x7f0ac40b).setBackground(drawable);
            }
            Integer num = this.a;
            if (num != null) {
                int iIntValue = num.intValue();
                Integer num2 = this.a;
                if (num2 == null || num2.intValue() != 0) {
                    ((TextView) anonymousClass0423.LIZ(R.id._22i_res_0x7f0abc8a)).setTextColor(iIntValue);
                }
            }
            double d = 48;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0423, new LinearLayout.LayoutParams(UnitUtils.dp2px(d), UnitUtils.dp2px(d)));
            addView(anonymousClass0423);
        }
        Lazy lazy = ViewZoomApiKt.LIZ;
        ViewZoomApiKt.LIZIZ(this, NoZoomStrategy.NO_VIEW_ZOOM);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2fGroupCommandDisplayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040510, R.attr.__res_0x7f040960});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(1, 0));
        this.b = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void LIZIZ(int i, String number) {
        AnonymousClass0423 anonymousClass0423;
        Intrinsics.checkNotNullParameter(number, "number");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof AnonymousClass0423) && (anonymousClass0423 = (AnonymousClass0423) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            anonymousClass0423.LIZIZ(true);
            TextView textView = (TextView) anonymousClass0423.LIZ(R.id._22i_res_0x7f0abc8a);
            if (textView != null) {
                textView.setText(number);
            }
        }
    }
}

package com.ss.android.ugc.aweme.social.relation.privatetab;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ProfileTabBottomFloatBtn extends FrameLayout {
    public final Lazy a;
    public final Lazy b;

    private final ImageView getIvIcon() {
        return (ImageView) this.a.getValue();
    }

    private final TextView getTvBtn() {
        return (TextView) this.b.getValue();
    }

    public final void setText(String str) {
        ImageView ivIcon = getIvIcon();
        if (ivIcon != null) {
            ivIcon.setContentDescription(str);
        }
        TextView tvBtn = getTvBtn();
        if (tvBtn != null) {
            tvBtn.setText(str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.rel1.pri34.pro156", "com_ss_android_ugc_aweme_social_relation_privatetab_ProfileTabBottomFloatBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileTabBottomFloatBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 410));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 411));
        View.inflate(context, R.layout.__res_0x7f0d2bb8, this);
        TextView tvBtn = getTvBtn();
        if (tvBtn != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            tvBtn.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        ImageView ivIcon = getIvIcon();
        if (ivIcon != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            ViewExtensionFunctionsKt.updateLayoutSize(ProfileLargeFontModeUtil.LJIILL(24), ProfileLargeFontModeUtil.LJIILL(24), ivIcon);
        }
    }
}

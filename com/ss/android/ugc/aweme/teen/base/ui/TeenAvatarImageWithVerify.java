package com.ss.android.ugc.aweme.teen.base.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TeenAvatarImageWithVerify extends AvatarImageWithVerify {
    public int n;

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ui.TeenAvatarImageWithVerify", "com_ss_android_ugc_aweme_teen_base_ui_TeenAvatarImageWithVerify_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTeenOverstepSize(int i) {
        this.n = i;
        ImageView imageView = this.b;
        if (imageView != null) {
            int verifyIconSize = getVerifyIconSize();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(verifyIconSize, verifyIconSize);
            layoutParams.gravity = 8388693;
            layoutParams.setMarginEnd(this.n);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            int verifyIconSize2 = getVerifyIconSize();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(verifyIconSize2, verifyIconSize2);
            layoutParams2.gravity = 8388693;
            layoutParams2.setMarginEnd(this.n);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
        }
        ImageView imageView3 = this.g;
        if (imageView3 != null) {
            int verifyIconSize3 = getVerifyIconSize();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(verifyIconSize3, verifyIconSize3);
            layoutParams3.gravity = 8388693;
            layoutParams3.setMarginEnd(this.n);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenAvatarImageWithVerify(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (TiktokSkinHelper.isNightMode()) {
            i = R.drawable.__res_0x7f085d4f;
        } else {
            i = R.drawable.__res_0x7f085d50;
        }
        setPlaceHolder(i);
    }
}

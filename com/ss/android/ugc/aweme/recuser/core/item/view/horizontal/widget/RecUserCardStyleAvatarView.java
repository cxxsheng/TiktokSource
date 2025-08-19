package com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.widget;

import X.C0XNL;
import X.InterfaceC19372810jz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecUserCardStyleAvatarView extends RelativeLayout implements InterfaceC19372810jz {
    public final AvatarImageWithVerify a;
    public final DuxImageView b;
    public final LiveCircleView c;
    public final DuxImageView d;

    @Override // X.InterfaceC19371610jn
    public final View asView() {
        return this;
    }

    @Override // X.InterfaceC19372810jz
    public DuxImageView getActiveImageView() {
        return this.b;
    }

    @Override // X.InterfaceC19372810jz
    public AvatarImageWithVerify getAvatarImageWithVerify() {
        return this.a;
    }

    @Override // X.InterfaceC19372810jz
    public LiveCircleView getLiveBorder() {
        return this.c;
    }

    @Override // X.InterfaceC19372810jz
    public DuxImageView getLiveTag() {
        return this.d;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.hor1.w.RecUserCardStyleAvatarView", "com_ss_android_ugc_aweme_recuser_core_item_view_horizontal_widget_RecUserCardStyleAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecUserCardStyleAvatarView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cc9, this, true);
        this.a = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bgh);
        this.b = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ns__res_0x7f0a5c7f);
        this.c = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o2c);
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o_o_res_0x7f0a6602);
    }
}

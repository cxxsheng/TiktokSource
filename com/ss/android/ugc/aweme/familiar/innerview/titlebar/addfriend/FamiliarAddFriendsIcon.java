package com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend;

import X.C0XNL;
import X.C19394610nV;
import X.C20637015iP;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarAddFriendsIcon extends FrameLayout {
    public DuxImageView a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FamiliarAddFriendsIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getMobCount() {
        return 0;
    }

    public final DuxImageView getIcon() {
        return this.a;
    }

    public final void LIZ() {
        if (!C20637015iP.LIZ()) {
            return;
        }
        C19394610nV.LIZ(getMobCount(), "show");
    }

    public final void setIcon(DuxImageView duxImageView) {
        this.a = duxImageView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.tit.addfriend.FamiliarAddFriendsIcon", "com_ss_android_ugc_aweme_familiar_innerview_titlebar_addfriend_FamiliarAddFriendsIcon_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FamiliarAddFriendsIcon(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1085, this, true);
        this.a = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h7h);
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS511S0200000_38(this, context, 29));
    }
}

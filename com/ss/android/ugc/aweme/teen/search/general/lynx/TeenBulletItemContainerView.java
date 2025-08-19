package com.ss.android.ugc.aweme.teen.search.general.lynx;

import X.C0XNL;
import X.InterfaceC1310170k5c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenBulletItemContainerView extends FrameLayout implements InterfaceC1310170k5c {
    public final BulletContainerView a;
    public AbsTeenBulletItemHelper<?> b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeenBulletItemContainerView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 4);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // X.InterfaceC1310170k5c
    public List<View> getMobShowDetectViews() {
        return null;
    }

    public final BulletContainerView getBulletContainerView() {
        return this.a;
    }

    @Override // X.InterfaceC1310170k5c
    public final void a0() {
        AbsTeenBulletItemHelper<?> absTeenBulletItemHelper = this.b;
        if (absTeenBulletItemHelper != null) {
            absTeenBulletItemHelper.a0();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.gen.ly.TeenBulletItemContainerView", "com_ss_android_ugc_aweme_teen_search_general_lynx_TeenBulletItemContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TeenBulletItemContainerView(Context ctx, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        super(ctx, attributeSet, 0);
        BulletContainerView bulletContainerView = new BulletContainerView(ctx, null, 0);
        this.a = bulletContainerView;
        addView(bulletContainerView, new FrameLayout.LayoutParams(-1, -1));
    }
}

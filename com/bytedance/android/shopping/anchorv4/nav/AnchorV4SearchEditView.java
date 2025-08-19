package com.bytedance.android.shopping.anchorv4.nav;

import X.C0XNL;
import X.C323260Cf3;
import X.C327540Clx;
import X.InterfaceC323240Cf1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4SearchEditView extends C323260Cf3 {
    @Override // X.C323260Cf3
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0cdc;
    }

    public final void LIZIZ() {
        String str;
        InterfaceC323240Cf1 logAction = getLogAction();
        if (logAction != null) {
            C327540Clx searchParams = getSearchParams();
            if (searchParams != null) {
                str = searchParams.LIZJ;
            } else {
                str = null;
            }
            logAction.LIZIZ(str, getSearchInfo());
        }
    }

    @Override // X.C323260Cf3, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.nav2.AnchorV4SearchEditView", "com_bytedance_android_shopping_anchorv4_nav_AnchorV4SearchEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4SearchEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

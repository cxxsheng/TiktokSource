package com.bytedance.android.shopping.inflow.widget;

import X.AnonymousClass0400;
import X.AnonymousClass0401;
import X.C0XNL;
import X.InterfaceC1069203zz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AnchorV3SearchEditView extends FrameLayout {
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0d85;
    }

    public final InterfaceC1069203zz getLogAction() {
        return null;
    }

    public final AnonymousClass0401 getSearchInfo() {
        return null;
    }

    public final AnonymousClass0400 getSearchParams() {
        return null;
    }

    public final void setLogAction(InterfaceC1069203zz interfaceC1069203zz) {
    }

    public final void setSearchInfo(AnonymousClass0401 anonymousClass0401) {
    }

    public final void setSearchParams(AnonymousClass0400 anonymousClass0400) {
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LayoutInflater.from(getContext()).inflate(getLayoutId(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arc);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.w.AnchorV3SearchEditView", "com_bytedance_android_shopping_inflow_widget_AnchorV3SearchEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV3SearchEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

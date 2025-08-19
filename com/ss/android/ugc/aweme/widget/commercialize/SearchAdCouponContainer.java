package com.ss.android.ugc.aweme.widget.commercialize;

import X.C0XNL;
import X.C0YGA;
import X.C0YN2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.CommodityAdLabel;
import com.ss.android.ugc.aweme.widget.SearchCouponContainer;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdCouponContainer extends SearchCouponContainer {
    public C0YGA l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f13716m;
    public boolean n;
    public CommodityAdLabel o;
    public Integer p;

    @Override // com.ss.android.ugc.aweme.widget.SearchCouponContainer
    public final void LIZIZ() {
        DmtTextView dmtTextView = this.f13716m;
        if (dmtTextView != null) {
            setMRemainWidth(getMRemainWidth() - (C0YN2.LJI(dmtTextView).LIZ + ((int) getMGap())));
        }
    }

    @Override // com.ss.android.ugc.aweme.widget.SearchCouponContainer
    public final void LIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.f13716m;
        if (view != null) {
            int mGap = 0;
            try {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, getChildCount() - 1);
                ViewGroup.LayoutParams layoutParams = null;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && marginLayoutParams.rightMargin == 0) {
                    mGap = (int) getMGap();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.com1.sea277", "afav", "java/lang/Exception", ProfileManager.VERSION);
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
            layoutParams2.gravity = 16;
            layoutParams2.leftMargin = mGap;
            addView(view, layoutParams2);
        }
    }

    public final void setCouponsVerPadding(int i) {
        this.p = Integer.valueOf(i);
    }

    public final void setAdClickListener(Function0<Unit> adContainerClick) {
        Intrinsics.checkNotNullParameter(adContainerClick, "adContainerClick");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(adContainerClick, 4399));
    }

    @Override // com.ss.android.ugc.aweme.widget.SearchCouponContainer, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.com1.sea277", "com_ss_android_ugc_aweme_widget_commercialize_SearchAdCouponContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd A[Catch: Exception -> 0x00e9, TRY_ENTER, TryCatch #0 {Exception -> 0x00e9, blocks: (B:56:0x00cd, B:58:0x00d3, B:63:0x00e4, B:60:0x00da, B:62:0x00e0), top: B:74:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00da A[Catch: Exception -> 0x00e9, TryCatch #0 {Exception -> 0x00e9, blocks: (B:56:0x00cd, B:58:0x00d3, B:63:0x00e4, B:60:0x00da, B:62:0x00e0), top: B:74:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012d  */
    @Override // com.ss.android.ugc.aweme.widget.SearchCouponContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCoupons(java.util.List<com.ss.android.ugc.aweme.discover.model.Coupon> r18) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.widget.commercialize.SearchAdCouponContainer.setCoupons(java.util.List):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdCouponContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

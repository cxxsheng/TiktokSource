package com.ss.android.ugc.aweme.poi.ui.coupon;

import X.AnonymousClass1662;
import X.C0XNL;
import X.C160P;
import X.C167J;
import X.C20745815zx;
import X.C20745915zy;
import X.InterfaceC20745315zs;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponCodeStatus;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiExpCouponLayout extends RoundedLinearLayout implements AccountProxyService.OnLoginCallback {
    public final LinearLayout b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public boolean f;
    public CouponInfo g;
    public PoiBundle h;
    public InterfaceC20745315zs i;

    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
    public final void onResultCancelled(Bundle data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
    public final void onResultOK() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void LIZLLL() {
        InterfaceC20745315zs interfaceC20745315zs = this.i;
        if (interfaceC20745315zs != null) {
            Intrinsics.checkNotNull(interfaceC20745315zs);
            PoiBundle poiBundle = this.h;
            Intrinsics.checkNotNull(poiBundle);
            String str = poiBundle.poiId;
            Intrinsics.checkNotNull(str);
            CouponInfo couponInfo = this.g;
            Intrinsics.checkNotNull(couponInfo);
            interfaceC20745315zs.LIZ(couponInfo.getActivityId(), str);
        }
        CouponInfo couponInfo2 = this.g;
        Intrinsics.checkNotNull(couponInfo2);
        LIZJ(couponInfo2);
    }

    public final void LJ(CouponInfo couponInfo) {
        if (couponInfo.getStatus() == CouponCodeStatus.StatusRedeemed.value) {
            this.e.setText(getContext().getString(R.string.__res_0x7f111f83));
        } else {
            this.e.setText(getContext().getString(R.string.__res_0x7f111f94));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS18S0200000_4(this, couponInfo, 300));
    }

    @Override // com.ss.android.ugc.aweme.views.RoundedLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.cou.poi228", "com_ss_android_ugc_aweme_poi_ui_coupon_PoiExpCouponLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(CouponInfo couponInfo) {
        T t2;
        String str;
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        PoiBundle poiBundle = this.h;
        Intrinsics.checkNotNull(poiBundle);
        Aweme awemeLJI = iAwemeServiceLJIJI.LJI(poiBundle.awemeid);
        C167J c167j = C167J.LIZ;
        Context context = getContext();
        PoiBundle poiBundle2 = this.h;
        Intrinsics.checkNotNull(poiBundle2);
        String str2 = poiBundle2.poiId;
        c167j.getClass();
        AnonymousClass1662.LIZIZ().LJ(context, awemeLJI, str2);
        C20745815zx c20745815zx = new C20745815zx();
        PoiBundle poiBundle3 = this.h;
        Intrinsics.checkNotNull(poiBundle3);
        c20745815zx.LJI = poiBundle3.poiId;
        c20745815zx.LIZLLL = "poi_page";
        PoiBundle poiBundle4 = this.h;
        Intrinsics.checkNotNull(poiBundle4);
        c20745815zx.LJIILJJIL = poiBundle4.previousPageExtra;
        c20745815zx.LJIILLIIL = String.valueOf(couponInfo.getCouponId());
        c20745815zx.LJIILL = "click_button";
        c20745815zx.LJIIZILJ = C160P.LIZIZ(couponInfo.getStatus(), getContext(), true);
        c20745815zx.LJJI = C160P.LIZ(couponInfo);
        PoiBundle poiBundle5 = this.h;
        Intrinsics.checkNotNull(poiBundle5);
        c20745815zx.LJIIIZ = poiBundle5.awemeid;
        PoiBundle poiBundle6 = this.h;
        Intrinsics.checkNotNull(poiBundle6);
        c20745815zx.LJIJ = poiBundle6.authorId;
        PoiBundle poiBundle7 = this.h;
        Intrinsics.checkNotNull(poiBundle7);
        c20745815zx.LIZ(poiBundle7.backendType);
        PoiBundle poiBundle8 = this.h;
        Intrinsics.checkNotNull(poiBundle8);
        c20745815zx.LJJIJ = poiBundle8.cityCode;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            PoiBundle poiBundle9 = this.h;
            if (poiBundle9 != null && (str = poiBundle9.searchParams) != null) {
                c20745815zx.LJJIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_params", str));
                t2 = c20745815zx;
            } else {
                t2 = 0;
            }
            callResult.value = t2;
        }
        callScope.getCallResult();
        PoiMobUtils.LJJII(new C20745915zy(c20745815zx));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiExpCouponLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2960, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.txe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_j_res_0x7f0a2678);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.txk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.txj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}

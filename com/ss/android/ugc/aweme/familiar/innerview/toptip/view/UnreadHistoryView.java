package com.ss.android.ugc.aweme.familiar.innerview.toptip.view;

import X.C0XNL;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.update.UnreadTipsManager;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class UnreadHistoryView extends LinearLayout {
    public LinearLayout a;
    public DuxTextView b;
    public DuxTextView c;
    public DuxImageView d;
    public DuxImageView e;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.toptip.v.UnreadHistoryView", "com_ss_android_ugc_aweme_familiar_innerview_toptip_view_UnreadHistoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnreadHistoryView(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10cb, this, true);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0ss_res_0x7f0aae6b);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bkz);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bk3);
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bk1);
        this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bk0);
    }

    public final void LIZ(Aweme aweme, Function0<Unit> clickCallback) {
        boolean z;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        DuxTextView duxTextView = this.b;
        if (duxTextView != null) {
            duxTextView.setText(UnreadTipsManager.LIZJ);
        }
        if (ABManager.getInstance().getIntValue(true, "familiar_tab_read_all_unread_aweme", 31744, 0) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LinearLayout linearLayout2 = this.a;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
        } else if (ABManager.getInstance().getIntValue(true, "familiar_tab_read_all_unread_aweme", 31744, 0) == 1 && (linearLayout = this.a) != null) {
            linearLayout.setVisibility(8);
        }
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        if (familiarTabService.baseService().LLJ()) {
            DuxImageView duxImageView = this.d;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            DuxImageView duxImageView2 = this.e;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(8);
            }
            DuxImageView duxImageView3 = this.d;
            if (duxImageView3 != null) {
                duxImageView3.setImageResource(R.drawable.__res_0x7f081e8b);
            }
            String strLIZ = UnreadTipsManager.LIZ();
            if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() && StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "推荐", false, 2, (Object) null)) {
                strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "推荐", "探索", false, 4, (Object) null);
            }
            DuxTextView duxTextView2 = this.c;
            if (duxTextView2 != null) {
                duxTextView2.setText(strLIZ);
            }
        } else if (familiarTabService.baseService().LLILZIL()) {
            DuxImageView duxImageView4 = this.d;
            if (duxImageView4 != null) {
                duxImageView4.setVisibility(8);
            }
            DuxImageView duxImageView5 = this.e;
            if (duxImageView5 != null) {
                duxImageView5.setVisibility(0);
            }
            DuxImageView duxImageView6 = this.e;
            if (duxImageView6 != null) {
                duxImageView6.setImageResource(R.drawable.__res_0x7f081e8a);
            }
            DuxTextView duxTextView3 = this.c;
            if (duxTextView3 != null) {
                duxTextView3.setText(UnreadTipsManager.LIZ());
            }
        }
        LinearLayout linearLayout3 = this.a;
        if (linearLayout3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, linearLayout3, new ALambdaS246S0300000_23(this, (UnreadHistoryView) aweme, (Aweme) clickCallback, (Function0<Unit>) 25));
        }
    }
}

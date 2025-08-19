package com.bytedance.android.livesdk.livecommerce.iron.ui.top;

import X.C0OJ6;
import X.C0XNL;
import X.C622090OLk;
import X.C624150OTi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.entry.IronListHeaderEntryLayout;
import com.bytedance.android.livesdk.livecommerce.iron.ui.top.info.ECPromotionListShopInfoLayout;
import com.bytedance.android.livesdk.livecommerce.iron.ui.top.search.ECPromotionListSearchBarView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionListHeaderLayout extends ConstraintLayout {
    public final IronListHeaderEntryLayout a;
    public final ECPromotionListShopInfoLayout b;
    public final ECPromotionListSearchBarView c;
    public final C624150OTi d;

    public static boolean E1(C0OJ6 c0oj6) {
        Function0<Boolean> function0;
        C622090OLk c622090OLk = c0oj6.f;
        if (c622090OLk != null && (function0 = c622090OLk.g) != null) {
            Boolean boolValueOf = Boolean.valueOf(function0.invoke().booleanValue());
            if (boolValueOf.booleanValue()) {
                return boolValueOf.booleanValue();
            }
            return false;
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.top5.ECPromotionListHeaderLayout", "com_bytedance_android_livesdk_livecommerce_iron_ui_top_ECPromotionListHeaderLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECPromotionListHeaderLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(X.C0OJ7 r15, X.C0OJ6 r16) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.top.ECPromotionListHeaderLayout.D1(X.0OJ7, X.0OJ6):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECPromotionListHeaderLayout(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0e04, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oya);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (IronListHeaderEntryLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a3y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ECPromotionListShopInfoLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sv9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ECPromotionListSearchBarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = new C624150OTi();
    }
}

package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component;

import X.C0XNL;
import X.C333070Cus;
import X.InterfaceC622650ONo;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.livecommerce.view.CustomBlockTagsTextWidget;
import com.bytedance.android.livesdk.livecommerce.view.ectag.ECTagLiveOptTextWidget;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionCardTitleComponent extends FrameLayout {
    public Disposable a;
    public LivePromotionCardArgsV2 b;
    public final TextView c;
    public final CustomBlockTagsTextWidget d;
    public final ViewStub e;
    public ECTagLiveOptTextWidget f;

    public final void setAbility(InterfaceC622650ONo ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
    }

    private final ECTagLiveOptTextWidget getOrInflateOptECTag() {
        ECTagLiveOptTextWidget eCTagLiveOptTextWidget = null;
        if (!ECLiveABUtils.INSTANCE.getEC_LIVE_OPT_EC_TAG_PERF()) {
            return null;
        }
        if (this.f == null) {
            View viewInflate = this.e.inflate();
            if (viewInflate instanceof ECTagLiveOptTextWidget) {
                eCTagLiveOptTextWidget = (ECTagLiveOptTextWidget) viewInflate;
            }
            this.f = eCTagLiveOptTextWidget;
        }
        return this.f;
    }

    public final void setArgument(LivePromotionCardArgsV2 arg) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.b = arg;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.PromotionCardTitleComponent", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_component_PromotionCardTitleComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C622870OOk r27) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardTitleComponent.LIZ(X.0OOk):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionCardTitleComponent(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3496, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sai);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fj8);
        CustomBlockTagsTextWidget customBlockTagsTextWidget = (CustomBlockTagsTextWidget) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        customBlockTagsTextWidget.a.setEllipsize(TextUtils.TruncateAt.END);
        customBlockTagsTextWidget.a.setMaxLines(2);
        customBlockTagsTextWidget.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(customBlockTagsTextWidget.getContext(), R.color.__res_0x7f060a71));
        customBlockTagsTextWidget.a.setTextSize(1, 14.0f);
        customBlockTagsTextWidget.a.setLineSpacing(UtilityKotlinExtentionsKt.LIZIZ(2), 1.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customBlockTagsTextWidget, R.id.fit);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            C333070Cus.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, UtilityKotlinExtentionsKt.LIZJ(Double.valueOf(2.5d)));
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "also(...)");
        this.d = customBlockTagsTextWidget;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g_j_res_0x7f0a3330);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}

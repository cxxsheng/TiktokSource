package com.bytedance.android.shopping.feed.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatButton;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InflowBottomCommonButton extends AppCompatButton {
    public PromotionProductStruct a;
    public PromotionProductButtonStruct b;

    public PromotionProductStruct getPromotion() {
        return this.a;
    }

    public String getJumpUrl() {
        PromotionProductButtonStruct promotionProductButtonStruct = this.b;
        if (promotionProductButtonStruct != null) {
            return promotionProductButtonStruct.getOrderUrl();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.InflowBottomCommonButton", "com_bytedance_android_shopping_feed_widget_InflowBottomCommonButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowBottomCommonButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setText(ResUtilKt.getString(R.string.__res_0x7f111738));
        setGravity(17);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white));
        setBackgroundResource(R.drawable.__res_0x7f0819f6);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r4, com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct r5, android.view.View.OnClickListener r6, X.C0DE8 r7) {
        /*
            r3 = this;
            java.lang.String r0 = "promotion"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.a = r4
            r3.b = r5
            if (r5 == 0) goto L2b
            java.lang.String r0 = r5.getText()
            if (r0 == 0) goto L2b
        L11:
            r3.setText(r0)
            if (r5 == 0) goto L29
            boolean r1 = r5.getGrayButton()
            r0 = 1
            if (r1 != r0) goto L29
        L1d:
            r2 = 0
            if (r0 == 0) goto L33
            r0 = 1056964608(0x3f000000, float:0.5)
            r3.setAlpha(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r2)
            return
        L29:
            r0 = 0
            goto L1d
        L2b:
            r0 = 2131826488(0x7f111738, float:1.9285862E38)
            java.lang.String r0 = com.bytedance.commerce.base.res.ResUtilKt.getString(r0)
            goto L11
        L33:
            kotlin.jvm.internal.ALambdaS891S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r0 = 375(0x177, float:5.25E-43)
            r1.<init>(r6, r0)
            X.C321390Cc2.LIZIZ(r3, r2, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.widget.InflowBottomCommonButton.LIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct, android.view.View$OnClickListener, X.0DE8):void");
    }
}

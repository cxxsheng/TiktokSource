package com.bytedance.android.shopping.inflow.cardui.product.abilitybar;

import X.C0XNL;
import X.C333640Cvn;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductCardAbilityBuy extends AppCompatButton {
    public Contants$InflowType a;

    public final void LIZIZ() {
        setText(C333640Cvn.LIZJ(R.string.__res_0x7f111738));
        setTextColor(-1);
        Contants$InflowType contants$InflowType = this.a;
        if (contants$InflowType == Contants$InflowType.MIXED_INFLOW_PRODUCT) {
            setBackgroundResource(R.drawable.__res_0x7f085a81);
        } else if (contants$InflowType == Contants$InflowType.INFEED_PRODUCT) {
            setBackgroundResource(R.drawable.__res_0x7f085b50);
        } else {
            setBackgroundResource(R.drawable.__res_0x7f085a86);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.abilitybar.ProductCardAbilityBuy", "com_bytedance_android_shopping_inflow_cardui_product_abilitybar_ProductCardAbilityBuy_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDepositPresaleAppointmentButtonText(ActivityVO activityVO) {
        if (activityVO != null) {
            if (activityVO.isAppoint()) {
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LIZ(3, companion.getString(context, R.string.__res_0x7f113020, new Object[0]));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
                if (this.a == Contants$InflowType.MIXED_INFLOW_PRODUCT) {
                    setAlpha(0.34f);
                    return;
                } else {
                    setAlpha(0.5f);
                    return;
                }
            }
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LIZ(4, companion2.getString(context2, R.string.__res_0x7f113022, new Object[0]));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityBuy(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(int i, String str) {
        SpannableString spannableString = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(getContext(), R.style.__res_0x7f120b4e), 0, i, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(getContext(), R.style.__res_0x7f120b4f), i, str.length(), 33);
        setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityBuy(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setGravity(17);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        this.a = Contants$InflowType.ORIGIN;
    }
}

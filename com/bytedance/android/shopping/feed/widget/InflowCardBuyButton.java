package com.bytedance.android.shopping.feed.widget;

import X.C02YH;
import X.C0D55;
import X.C0DCA;
import X.C0DE8;
import X.C0XNL;
import X.C321390Cc2;
import X.C338740D9p;
import X.C338750D9q;
import X.C339470DCk;
import X.InterfaceC339460DCj;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.api.common.IBuyButtonProxy;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InflowCardBuyButton extends AppCompatButton implements IBuyButtonProxy {
    public String a;
    public int b;
    public ActivityVO c;
    public PromotionProductStruct d;
    public PromotionProductButtonStruct e;

    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public Button getView() {
        return this;
    }

    public final ActivityVO getActivity() {
        return this.c;
    }

    public final int getButtonType() {
        return this.b;
    }

    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public int getBuyButtonActivityType() {
        return this.b;
    }

    public final String getDefaultButtonText() {
        return this.a;
    }

    public PromotionProductStruct getPromotion() {
        return this.d;
    }

    public String getJumpUrl() {
        PromotionProductButtonStruct promotionProductButtonStruct = this.e;
        if (promotionProductButtonStruct != null) {
            return promotionProductButtonStruct.getOrderUrl();
        }
        return null;
    }

    public final void setActivity(ActivityVO activityVO) {
        this.c = activityVO;
    }

    public final void setButtonType(int i) {
        this.b = i;
    }

    public final void setDefaultButtonText(String str) {
        this.a = str;
    }

    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public void setRadius(float f) {
        Drawable drawableMutate = getBackground().mutate();
        Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) drawableMutate).setCornerRadius(f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.InflowCardBuyButton", "com_bytedance_android_shopping_feed_widget_InflowCardBuyButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                LIZIZ(3, companion.getString(context, R.string.__res_0x7f113020, new Object[0]));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
                setAlpha(0.5f);
                return;
            }
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LIZIZ(4, companion2.getString(context2, R.string.__res_0x7f113022, new Object[0]));
        }
    }

    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public final void bind(final PromotionProductStruct promotion) {
        String string;
        PromotionProductButtonStruct promotionProductButtonStruct;
        PromotionProductButtonStruct promotionProductButtonStruct2;
        PromotionProductStruct promotionProductStructLIZ;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        InterfaceC339460DCj interfaceC339460DCj = new InterfaceC339460DCj() { // from class: X.0DCh
            @Override // X.InterfaceC339460DCj
            public final PromotionProductStruct LIZ() {
                return promotion;
            }
        };
        PromotionProductStruct promotionProductStructLIZ2 = interfaceC339460DCj.LIZ();
        if (promotionProductStructLIZ2 != null) {
            C338750D9q c338750D9qLIZ = C338740D9p.LIZ(promotionProductStructLIZ2);
            ActivityVO activityVO = this.c;
            if (activityVO == null && ((promotionProductStructLIZ = interfaceC339460DCj.LIZ()) == null || (activityVO = C339470DCk.LIZJ(promotionProductStructLIZ)) == null)) {
                activityVO = new ActivityVO("", 0L, 0L, 0L, null, null, new PromotionDiscountPrice(null, null, "", ""), null, false, 0, null, 0, false, null, null, null, null, new PromotionDiscountPrice(null, null, "", ""), null, null, 0, null, null, null, null, null);
            }
            this.b = 0;
            String string2 = this.a;
            if (string2 == null && ((promotionProductButtonStruct2 = this.e) == null || (string2 = promotionProductButtonStruct2.getText()) == null)) {
                string2 = ResUtilKt.getString(R.string.__res_0x7f111738);
            }
            setText(string2);
            if (activityVO.isOnActivity() || (activityVO.getActivityType() == 1 && activityVO.getCurTime() < activityVO.getStartTime())) {
                this.b = activityVO.getActivityType();
            }
            int i = this.b;
            if (i != 3) {
                if (i != 8) {
                    if (i == 13) {
                        setBackgroundResource(R.drawable.__res_0x7f080417);
                        setDepositPresaleAppointmentButtonText(activityVO);
                    }
                } else {
                    LIZJ(activityVO, true);
                }
            } else {
                if (activityVO.isAppoint()) {
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    string = companion.getString(context, R.string.__res_0x7f11172e, new Object[0]);
                } else {
                    ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    string = companion2.getString(context2, R.string.__res_0x7f1118f2, new Object[0]);
                }
                setText(string);
            }
            if (c338750D9qLIZ.LIZJ || activityVO.getActivityType() == 4 || ((promotionProductButtonStruct = this.e) != null && promotionProductButtonStruct.getGrayButton())) {
                setAlpha(0.5f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
                return;
            }
            if ((c338750D9qLIZ.LIZ || activityVO.getActivityType() == 5) && activityVO.getActivityType() != 13) {
                setAlpha(0.5f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            } else if (activityVO.getActivityType() == 13 && activityVO.isAppoint()) {
                setAlpha(0.5f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            } else {
                setAlpha(1.0f);
            }
        }
    }

    public final void LIZIZ(int i, String str) {
        SpannableString spannableString = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(getContext(), R.style.__res_0x7f120b4e), 0, i, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(getContext(), R.style.__res_0x7f120b4f), i, str.length(), 33);
        setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    public final void LIZJ(ActivityVO activityVO, boolean z) {
        PromotionDepositPresaleActivity depositPresaleActivity;
        Long lValueOf;
        if (getBuyButtonActivityType() != 8) {
            return;
        }
        if (C02YH.LIZ() == 1) {
            if (activityVO != null && (depositPresaleActivity = activityVO.getDepositPresaleActivity()) != null && (lValueOf = Long.valueOf(depositPresaleActivity.getDepositPrice() / 100)) != null && z) {
                StringBuilder sb = StringBuilderCache.get();
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                sb.append(companion.getString(context, R.string.__res_0x7f1182ef, new Object[0]));
                sb.append("\n ¥");
                sb.append(lValueOf);
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(12, true);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(companion.getColor(context2, R.color.__res_0x7f061d19));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, absoluteSizeSpan, 5, spannableString.length(), 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 5, spannableString.length(), 33);
                setText(spannableString);
            } else {
                ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                setText(companion2.getString(context3, R.string.__res_0x7f1182ef, new Object[0]));
            }
            setBackgroundResource(R.drawable.__res_0x7f080418);
            return;
        }
        ResourceHelper.Companion companion3 = ResourceHelper.Companion;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        setText(companion3.getString(context4, R.string.__res_0x7f1182ef, new Object[0]));
        setBackgroundResource(R.drawable.__res_0x7f080417);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowCardBuyButton(Context context, ActivityVO activityVO, int i) {
        super(context, null, 0);
        activityVO = (i & 8) != 0 ? null : activityVO;
        Intrinsics.checkNotNullParameter(context, "context");
        setText(ResUtilKt.getString(R.string.__res_0x7f111738));
        setGravity(17);
        this.c = activityVO;
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white));
        setBackgroundResource(R.drawable.__res_0x7f0819f6);
        if (C0DCA.LJIJ()) {
            setMaxLines(1);
        }
        C0D55.LIZJ(this, 2, 14.0f);
    }

    public final void LIZ(PromotionProductStruct promotion, PromotionProductButtonStruct promotionProductButtonStruct, View.OnClickListener onClickListener, C0DE8 c0de8) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        this.d = promotion;
        this.e = promotionProductButtonStruct;
        bind(promotion);
        C321390Cc2.LIZIZ(this, null, "bind_product_flow_card", new ALambdaS891S0100000_7(onClickListener, 377));
    }
}

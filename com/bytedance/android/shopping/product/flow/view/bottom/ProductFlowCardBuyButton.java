package com.bytedance.android.shopping.product.flow.view.bottom;

import X.C02YH;
import X.C0XNL;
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
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class ProductFlowCardBuyButton extends AppCompatButton implements IBuyButtonProxy {
    public int a;
    public String b;

    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public Button getView() {
        return this;
    }

    public final int getButtonType() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public int getBuyButtonActivityType() {
        return this.a;
    }

    public final String getDefaultButtonText() {
        return this.b;
    }

    public final void setButtonType(int i) {
        this.a = i;
    }

    public final void setDefaultButtonText(String str) {
        this.b = str;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.pro14.flo.v.bot.ProductFlowCardBuyButton", "com_bytedance_android_shopping_product_flow_view_bottom_ProductFlowCardBuyButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                setAlpha(0.5f);
                return;
            }
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LIZ(4, companion2.getString(context2, R.string.__res_0x7f113022, new Object[0]));
        }
    }

    @Override // com.bytedance.android.shopping.api.common.IBuyButtonProxy
    public final void bind(final PromotionProductStruct promotion) {
        CharSequence string;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        InterfaceC339460DCj interfaceC339460DCj = new InterfaceC339460DCj() { // from class: X.0DCi
            @Override // X.InterfaceC339460DCj
            public final PromotionProductStruct LIZ() {
                return promotion;
            }
        };
        PromotionProductStruct promotionProductStructLIZ = interfaceC339460DCj.LIZ();
        if (promotionProductStructLIZ != null) {
            C338750D9q c338750D9qLIZ = C338740D9p.LIZ(promotionProductStructLIZ);
            PromotionProductStruct promotionProductStructLIZ2 = interfaceC339460DCj.LIZ();
            if (promotionProductStructLIZ2 != null) {
                ActivityVO activityVOLIZJ = C339470DCk.LIZJ(promotionProductStructLIZ2);
                this.a = 0;
                CharSequence string2 = this.b;
                if (string2 == null && (string2 = c338750D9qLIZ.LJIILL) == null) {
                    string2 = ResUtilKt.getString(R.string.__res_0x7f111738);
                }
                setText(string2);
                setBackgroundResource(R.drawable.__res_0x7f085a86);
                if (activityVOLIZJ.isOnActivity() || (activityVOLIZJ.getActivityType() == 1 && activityVOLIZJ.getCurTime() < activityVOLIZJ.getStartTime())) {
                    this.a = activityVOLIZJ.getActivityType();
                }
                int i = this.a;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 8) {
                            if (i != 9) {
                                if (i == 13) {
                                    setBackgroundResource(R.drawable.__res_0x7f080417);
                                    setDepositPresaleAppointmentButtonText(activityVOLIZJ);
                                }
                            } else {
                                setBackgroundResource(R.drawable.__res_0x7f085a85);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
                            }
                        } else if (C02YH.LIZ() == 1) {
                            PromotionDepositPresaleActivity depositPresaleActivity = activityVOLIZJ.getDepositPresaleActivity();
                            if (depositPresaleActivity != null && (lValueOf = Long.valueOf(depositPresaleActivity.getDepositPrice() / 100)) != null) {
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
                        } else {
                            ResourceHelper.Companion companion3 = ResourceHelper.Companion;
                            Context context4 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            setText(companion3.getString(context4, R.string.__res_0x7f1182ef, new Object[0]));
                            setBackgroundResource(R.drawable.__res_0x7f080417);
                        }
                    } else {
                        if (activityVOLIZJ.isAppoint()) {
                            ResourceHelper.Companion companion4 = ResourceHelper.Companion;
                            Context context5 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                            string = companion4.getString(context5, R.string.__res_0x7f11172e, new Object[0]);
                        } else {
                            ResourceHelper.Companion companion5 = ResourceHelper.Companion;
                            Context context6 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                            string = companion5.getString(context6, R.string.__res_0x7f1118f2, new Object[0]);
                        }
                        setText(string);
                        setBackgroundResource(R.drawable.__res_0x7f0818fa);
                    }
                } else {
                    setBackgroundResource(R.drawable.__res_0x7f0818fc);
                }
                if (!c338750D9qLIZ.LIZJ && activityVOLIZJ.getActivityType() != 4) {
                    if ((c338750D9qLIZ.LIZ || activityVOLIZJ.getActivityType() == 5) && activityVOLIZJ.getActivityType() != 13) {
                        setBackgroundResource(R.drawable.__res_0x7f085a85);
                        setAlpha(0.5f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
                        return;
                    } else if (activityVOLIZJ.getActivityType() == 13 && activityVOLIZJ.isAppoint()) {
                        setAlpha(0.5f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
                        return;
                    } else {
                        setAlpha(1.0f);
                        return;
                    }
                }
                setBackgroundResource(R.drawable.__res_0x7f085a85);
                setAlpha(0.5f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductFlowCardBuyButton(Context context, AttributeSet attributeSet) {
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
    public ProductFlowCardBuyButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setTextColor(-1);
        setText(ResUtilKt.getString(R.string.__res_0x7f111738));
        setGravity(17);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white));
        setBackgroundResource(R.drawable.__res_0x7f085a86);
    }
}

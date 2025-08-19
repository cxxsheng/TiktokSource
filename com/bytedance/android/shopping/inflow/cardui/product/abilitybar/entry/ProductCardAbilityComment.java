package com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry;

import X.C0BPK;
import X.C0BPL;
import X.C0BPT;
import X.C0BPV;
import X.C0XNL;
import X.C333640Cvn;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.anchorv3.PromotionCustomButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class ProductCardAbilityComment extends C0BPK {
    public final C0BPV c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityComment(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static String LIZJ(long j) {
        if (j < 1000) {
            return String.valueOf(j);
        }
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j / 1000);
            sb.append("千+");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(j / 10000);
        sb2.append("万+");
        return StringBuilderCache.release(sb2);
    }

    public final void LIZLLL(PromotionProductStruct product) {
        Long totalCount;
        PromotionCustomButtonStruct customButton;
        Integer style;
        Intrinsics.checkNotNullParameter(product, "product");
        PromotionProductCommentsStruct commentInfo = product.getCommentInfo();
        if (commentInfo != null && (totalCount = commentInfo.getTotalCount()) != null) {
            long jLongValue = totalCount.longValue();
            if (jLongValue > 10 && (customButton = product.getCustomButton()) != null && (style = customButton.getStyle()) != null && style.intValue() == 1) {
                C0BPV c0bpv = this.c;
                c0bpv.a = jLongValue;
                TimonTransmit.android_view_View_postDelayed(this, c0bpv, 2000L);
            }
        }
    }

    @Override // X.C0BPK, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.abilitybar.ent53.ProductCardAbilityComment", "com_bytedance_android_shopping_inflow_cardui_product_abilitybar_entry_ProductCardAbilityComment_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Contants$InflowType contants$InflowType) {
        int i = C0BPT.LIZ[contants$InflowType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f085b72);
                String strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f1182e9);
                if (numValueOf != null) {
                    this.a.setImageResource(numValueOf.intValue());
                }
                this.b.setCurrentText(strLIZJ);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getTvSwitcher());
            getTvSwitcher().setFactory(new ViewSwitcher.ViewFactory() { // from class: X.0BPU
                @Override // android.widget.ViewSwitcher.ViewFactory
                public final View makeView() {
                    TextView textView = new TextView(this.LIZ.getContext());
                    textView.setTextSize(1, 11.0f);
                    textView.setIncludeFontPadding(false);
                    textView.setGravity(17);
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(companion.getColor(context, R.color.__res_0x7f061977));
                    return textView;
                }
            });
            Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f085b44);
            String strLIZJ2 = C333640Cvn.LIZJ(R.string.__res_0x7f1182e9);
            if (numValueOf2 != null) {
                this.a.setImageResource(numValueOf2.intValue());
            }
            this.b.setCurrentText(strLIZJ2);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.width = (int) C0BPL.LIZ(38, context);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams.height = (int) C0BPL.LIZ(40, context2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            LIZ();
            return;
        }
        Integer numValueOf3 = Integer.valueOf(R.drawable.__res_0x7f085b49);
        String strLIZJ3 = C333640Cvn.LIZJ(R.string.__res_0x7f1182e9);
        if (numValueOf3 != null) {
            this.a.setImageResource(numValueOf3.intValue());
        }
        this.b.setCurrentText(strLIZJ3);
        if (contants$InflowType == Contants$InflowType.MIXED_INFLOW_PRODUCT) {
            setGravity(17);
            ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
            layoutParams2.width = C357840Dtj.LIZIZ(20);
            layoutParams2.height = C357840Dtj.LIZIZ(20);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams2);
            LIZ();
        }
        ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        layoutParams3.width = (int) C0BPL.LIZ(41, context3);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        layoutParams3.height = (int) C0BPL.LIZ(36, context4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityComment(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityComment(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new C0BPV(this);
    }
}

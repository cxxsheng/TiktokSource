package com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry;

import X.C0BPL;
import X.C0BPQ;
import X.C0BPR;
import X.C0XNL;
import X.C333640Cvn;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ProductCardAbilityCollect extends C0BPQ {
    public static final /* synthetic */ int g = 0;
    public final List<Integer> c;
    public final List<Integer> d;
    public final List<Integer> e;
    public final List<String> f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityCollect(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0BPQ, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.abilitybar.ent53.ProductCardAbilityCollect", "com_bytedance_android_shopping_inflow_cardui_product_abilitybar_entry_ProductCardAbilityCollect_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityCollect(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(PromotionProductStruct product, Contants$InflowType inflowType) {
        int iAreEqual;
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(inflowType, "inflowType");
        PromotionProductExtraStruct extraInfo = product.getExtraInfo();
        if (extraInfo != null) {
            iAreEqual = Intrinsics.areEqual(extraInfo.getFavorited(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        LJ(inflowType, iAreEqual ^ 1, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityCollect(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.__res_0x7f085b71), Integer.valueOf(R.drawable.__res_0x7f085b74)});
        this.d = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.__res_0x7f085b48), Integer.valueOf(R.drawable.__res_0x7f085b4c)});
        this.e = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.__res_0x7f085b43), Integer.valueOf(R.drawable.__res_0x7f085b45)});
        this.f = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C333640Cvn.LIZJ(R.string.__res_0x7f1182e8), C333640Cvn.LIZJ(R.string.__res_0x7f1182f5)});
    }

    public final void LJ(Contants$InflowType contants$InflowType, int i, boolean z) {
        float fLIZ;
        int i2 = C0BPR.LIZ[contants$InflowType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                LIZIZ(this.c.get(i), this.f.get(i));
                return;
            }
            LIZIZ(this.e.get(i), this.f.get(i));
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (z) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                fLIZ = C0BPL.LIZ(34, context);
            } else {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                fLIZ = C0BPL.LIZ(38, context2);
            }
            layoutParams.width = (int) fLIZ;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            layoutParams.height = (int) C0BPL.LIZ(40, context3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            LIZ();
            TextView tvDesc = getTvDesc();
            tvDesc.setTextSize(1, 11.0f);
            tvDesc.setIncludeFontPadding(false);
            tvDesc.setGravity(17);
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context4 = tvDesc.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            tvDesc.setTextColor(companion.getColor(context4, R.color.__res_0x7f061977));
            return;
        }
        LIZIZ(this.d.get(i), this.f.get(i));
        LIZJ(contants$InflowType);
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        layoutParams2.width = (int) C0BPL.LIZ(41, context5);
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        layoutParams2.height = (int) C0BPL.LIZ(36, context6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
    }
}

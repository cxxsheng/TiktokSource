package com.bytedance.android.shopping.inflow.cardui.product.abilitybar;

import X.C0BPS;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProductCardAbilityAddCart extends FrameLayout {
    public final ImageView a;
    public final List<Integer> b;
    public final List<Integer> c;
    public final List<Integer> d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.abilitybar.ProductCardAbilityAddCart", "com_bytedance_android_shopping_inflow_cardui_product_abilitybar_ProductCardAbilityAddCart_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityAddCart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.__res_0x7f081218), Integer.valueOf(R.drawable.__res_0x7f081219)});
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f085b47);
        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{numValueOf, numValueOf});
        Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f085b42);
        this.d = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{numValueOf2, numValueOf2});
        FrameLayout.inflate(context, R.layout.__res_0x7f0d34da, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mo__res_0x7f0a5590);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZ(boolean z, Contants$InflowType contants$InflowType) {
        int i = C0BPS.LIZ[contants$InflowType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                this.a.setImageResource(this.b.get(!z ? 1 : 0).intValue());
                return;
            }
            this.a.setImageResource(this.d.get(!z ? 1 : 0).intValue());
            if (!z) {
                this.a.setAlpha(0.34f);
                return;
            } else {
                this.a.setAlpha(1.0f);
                return;
            }
        }
        this.a.setImageResource(this.c.get(!z ? 1 : 0).intValue());
        if (!z) {
            this.a.setAlpha(0.34f);
        } else {
            this.a.setAlpha(1.0f);
        }
    }
}

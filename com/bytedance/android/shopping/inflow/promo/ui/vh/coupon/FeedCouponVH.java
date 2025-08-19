package com.bytedance.android.shopping.inflow.promo.ui.vh.coupon;

import X.C333640Cvn;
import X.C337620D5h;
import X.C342200DMx;
import X.C342290DNg;
import X.C343110DQk;
import Y.ACListenerS44S0100000_7;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.promo.viewmodel.PromoCardViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public class FeedCouponVH extends JediSimpleViewHolder<FeedCard> {
    public static final /* synthetic */ int i = 0;
    public final View a;
    public final Lazy b;
    public FeedCard c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final DecimalFormat g;
    public BtmItemBuilder h;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCouponVH(View couponUI) {
        super(couponUI);
        Intrinsics.checkNotNullParameter(couponUI, "couponUI");
        this.a = couponUI;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PromoCardViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 40));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(couponUI, R.id._11v_res_0x7f0ab622);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(couponUI, R.id._11m_res_0x7f0ab619);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(couponUI, R.id.wu7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = textView;
        this.g = new DecimalFormat("##.##");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS44S0100000_7(this, 49));
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /* renamed from: h2, reason: merged with bridge method [inline-methods] */
    public void onBind(FeedCard item) {
        boolean z;
        int iIntValue;
        String strLIZJ;
        String strLIZJ2;
        String strLIZIZ;
        C342200DMx c342200DMxAl1;
        C343110DQk coupon;
        Intrinsics.checkNotNullParameter(item, "item");
        this.c = item;
        Integer numZk1 = ((PromoCardViewModel) this.b.getValue()).Zk1(item);
        if (numZk1 != null) {
            int iIntValue2 = numZk1.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c5971.d07449_i");
            sb.append(iIntValue2);
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.FALSE);
            btmItemBuilder.withView(this.a);
            this.h = btmItemBuilder;
        }
        C342200DMx c342200DMxAl12 = ((PromoCardViewModel) this.b.getValue()).al1();
        if (c342200DMxAl12 != null && c342200DMxAl12.LJ(this.c)) {
            z = true;
        } else {
            z = false;
        }
        int iIntValue3 = -1;
        if (z && (c342200DMxAl1 = ((PromoCardViewModel) this.b.getValue()).al1()) != null) {
            FeedCard feedCard = this.c;
            BtmItemBuilder btmItemBuilder2 = this.h;
            if (feedCard != null && (coupon = feedCard.getCoupon()) != null) {
                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("coupon_id", coupon.LJI()), TuplesKt.to("inflow_order", -1));
                C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder2);
                c342200DMxAl1.LIZIZ("show_ecom_coupon", mapMutableMapOf);
            }
        }
        C343110DQk coupon2 = item.getCoupon();
        if (coupon2 == null) {
            return;
        }
        Integer numLIZ = coupon2.LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue > 0) {
            this.d.setVisibility(0);
            this.d.setText(this.g.format(Float.valueOf(iIntValue / 100.0f)));
        } else {
            this.d.setVisibility(8);
        }
        Integer numLJII = coupon2.LJII();
        if (numLJII != null) {
            iIntValue3 = numLJII.intValue();
        }
        TextView textView = this.e;
        if (iIntValue3 > 0) {
            strLIZJ = String.format(C333640Cvn.LIZJ(R.string.__res_0x7f118273), Arrays.copyOf(new Object[]{this.g.format(Float.valueOf(iIntValue3 / 100.0f))}, 1));
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "format(...)");
        } else {
            strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f118274);
        }
        textView.setText(strLIZJ);
        if (coupon2.LJIIJ()) {
            strLIZJ2 = C333640Cvn.LIZJ(R.string.__res_0x7f11826f);
        } else if (coupon2.LJIIIZ() && C337620D5h.LIZJ(coupon2.LIZIZ())) {
            strLIZJ2 = C333640Cvn.LIZJ(R.string.__res_0x7f118275);
        } else if (coupon2.LJIIIZ() && ((strLIZIZ = coupon2.LIZIZ()) == null || strLIZIZ.length() == 0)) {
            strLIZJ2 = C333640Cvn.LIZJ(R.string.__res_0x7f11826e);
        } else {
            strLIZJ2 = "";
        }
        this.f.setText(strLIZJ2);
    }
}

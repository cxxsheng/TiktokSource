package com.bytedance.android.shopping.inflow.promo.ui.vh.store;

import X.C342200DMx;
import X.C342290DNg;
import X.C343070DQg;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.promo.viewmodel.PromoCardViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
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
public class FeedStoreVH extends JediSimpleViewHolder<FeedCard> {
    public static final /* synthetic */ int j = 0;
    public final View a;
    public final Lazy b;
    public FeedCard c;
    public final SimpleDraweeView d;
    public final TextView e;
    public final SimpleDraweeView f;
    public final TextView g;
    public final TextView h;
    public BtmItemBuilder i;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedStoreVH(View storeUI) {
        super(storeUI);
        Intrinsics.checkNotNullParameter(storeUI, "storeUI");
        this.a = storeUI;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PromoCardViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 42));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(storeUI, R.id.gpo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(storeUI, R.id._3a__res_0x7f0abe8a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(storeUI, R.id.gpn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(storeUI, R.id._3a__res_0x7f0abe8b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(storeUI, R.id._3a9_res_0x7f0abe89);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(storeUI, new ACListenerS40S0100000_2(this, 887));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r16) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.inflow.promo.ui.vh.store.FeedStoreVH.h2(int):void");
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /* renamed from: i2, reason: merged with bridge method [inline-methods] */
    public void onBind(FeedCard item) {
        C342200DMx c342200DMxAl1;
        C343070DQg store;
        Intrinsics.checkNotNullParameter(item, "item");
        this.c = item;
        Integer numZk1 = ((PromoCardViewModel) this.b.getValue()).Zk1(this.c);
        if (numZk1 != null) {
            int iIntValue = numZk1.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c4954.d7539_i");
            sb.append(iIntValue);
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.FALSE);
            btmItemBuilder.withView(this.a);
            this.i = btmItemBuilder;
        }
        C342200DMx c342200DMxAl12 = ((PromoCardViewModel) this.b.getValue()).al1();
        if (c342200DMxAl12 != null && c342200DMxAl12.LJ(this.c) && (c342200DMxAl1 = ((PromoCardViewModel) this.b.getValue()).al1()) != null) {
            FeedCard feedCard = this.c;
            BtmItemBuilder btmItemBuilder2 = this.i;
            if (feedCard != null && (store = feedCard.getStore()) != null) {
                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("shop_id", store.LIZIZ()), TuplesKt.to("shop_name", store.LJ()), TuplesKt.to("inflow_order", -1));
                C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder2);
                c342200DMxAl1.LIZIZ("show_store_entrance", mapMutableMapOf);
            }
        }
        C343070DQg store2 = item.getStore();
        if (store2 == null) {
            return;
        }
        ECFrescoHelper.bindImage(this.d, store2.LIZLLL());
        TextView textView = this.e;
        String strLJ = store2.LJ();
        String str = "";
        if (strLJ == null) {
            strLJ = "";
        }
        textView.setText(strLJ);
        if (store2.LIZ() != null) {
            this.f.setVisibility(0);
            ECFrescoHelper.bindImage(this.f, store2.LIZ());
        } else {
            this.f.setVisibility(8);
        }
        TextView textView2 = this.g;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("店铺评分");
        sb2.append(store2.LJII());
        textView2.setText(StringBuilderCache.release(sb2));
        String strLJFF = store2.LJFF();
        if (strLJFF != null && strLJFF.length() != 0) {
            this.h.setVisibility(0);
            TextView textView3 = this.h;
            String strLJFF2 = store2.LJFF();
            if (strLJFF2 != null) {
                str = strLJFF2;
            }
            textView3.setText(str);
            return;
        }
        this.h.setVisibility(8);
    }
}

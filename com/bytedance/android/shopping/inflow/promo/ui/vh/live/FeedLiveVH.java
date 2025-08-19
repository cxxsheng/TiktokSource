package com.bytedance.android.shopping.inflow.promo.ui.vh.live;

import X.C337620D5h;
import X.C343160DQp;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.utils.ECUrlBuilderV3;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedCardViewModel;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.model.FeedCardUser;
import com.bytedance.android.shopping.inflow.promo.viewmodel.PromoCardViewModel;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public class FeedLiveVH extends JediSimpleViewHolder<FeedCard> {
    public static final /* synthetic */ int d = 0;
    public final View a;
    public final Lazy b;
    public BtmItemBuilder c;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final PromoCardViewModel i2() {
        return (PromoCardViewModel) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLiveVH(View liveUI) {
        super(liveUI);
        Intrinsics.checkNotNullParameter(liveUI, "liveUI");
        this.a = liveUI;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PromoCardViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 41));
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
    public void onBind(FeedCard item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Integer numZk1 = i2().Zk1(item);
        if (numZk1 != null) {
            int iIntValue = numZk1.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c78066.d501265_i");
            sb.append(iIntValue);
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.FALSE);
            btmItemBuilder.withView(this.a);
            this.c = btmItemBuilder;
        }
    }

    public final void h2(FeedCard feedCard) {
        InFeedCardActionHelper inFeedCardActionHelper;
        C343160DQp live;
        String strLIZ;
        Integer outflowRank;
        String originLogExtra;
        String id;
        String pageName;
        PromoCardViewModel promoCardViewModelI2 = i2();
        BtmItemBuilder btmItemBuilder = this.c;
        Integer numZk1 = promoCardViewModelI2.Zk1(feedCard);
        if (numZk1 != null) {
            numZk1.intValue();
            InFeedCardViewModel inFeedCardViewModel = promoCardViewModelI2.c;
            String id2 = null;
            if (inFeedCardViewModel != null && (inFeedCardActionHelper = inFeedCardViewModel.c) != null) {
                InFeedParams inFeedParamsBl1 = promoCardViewModelI2.bl1();
                if (feedCard != null) {
                    if ((feedCard.getUser() == null && (feedCard == null || feedCard.getLive() == null)) || (live = feedCard.getLive()) == null || (strLIZ = live.LIZ()) == null) {
                        return;
                    }
                    JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[3];
                    if (inFeedParamsBl1 != null) {
                        outflowRank = inFeedParamsBl1.getOutflowRank();
                    } else {
                        outflowRank = null;
                    }
                    jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("outflow_order", C337620D5h.LJI(outflowRank));
                    jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("inflow_order", -1);
                    if (inFeedParamsBl1 != null) {
                        originLogExtra = inFeedParamsBl1.getOriginLogExtra();
                    } else {
                        originLogExtra = null;
                    }
                    String str = "";
                    if (originLogExtra == null) {
                        originLogExtra = "";
                    }
                    jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("label_info", originLogExtra);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("pass_through_log_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                    ECUrlBuilderV3 eCUrlBuilderV3 = new ECUrlBuilderV3(strLIZ);
                    if (C337620D5h.LIZJ(feedCard.getLive().LIZIZ())) {
                        eCUrlBuilderV3.addWeakParam("room_id", feedCard.getLive().LIZIZ());
                    }
                    FeedCardUser user = feedCard.getUser();
                    if (user != null) {
                        id = user.getId();
                    } else {
                        id = null;
                    }
                    if (C337620D5h.LIZJ(id)) {
                        FeedCardUser user2 = feedCard.getUser();
                        if (user2 != null) {
                            id2 = user2.getId();
                        }
                        eCUrlBuilderV3.addWeakParam("user_id", id2);
                    }
                    eCUrlBuilderV3.addWeakParam("enter_method", "inflow");
                    if (inFeedParamsBl1 != null && (pageName = inFeedParamsBl1.getPageName()) != null) {
                        str = pageName;
                    }
                    eCUrlBuilderV3.addWeakParam("enter_from", str);
                    eCUrlBuilderV3.addWeakParam("enter_from_merge", "order_center");
                    eCUrlBuilderV3.addWeakParam("ecom_live_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    if (btmItemBuilder != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        BtmItemBuilder btmItemBuilderCopy = btmItemBuilder.copy();
                        btmItemBuilderCopy.setEnterPage(true);
                        btmSDK.createBtmId(btmItemBuilderCopy.build());
                    }
                    ECRouterService.INSTANCE.openSchema(inFeedCardActionHelper.b, eCUrlBuilderV3.build());
                }
            }
        }
    }
}

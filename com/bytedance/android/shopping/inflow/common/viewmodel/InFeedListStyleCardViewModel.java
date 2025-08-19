package com.bytedance.android.shopping.inflow.common.viewmodel;

import X.C0DQ6;
import X.C0DQC;
import X.C0DQF;
import X.C0DQM;
import X.C342290DNg;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardListStyleRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InFeedListStyleCardViewModel extends UselessJediViewModel {
    public InFeedParams b;
    public C0DQF c;
    public C0DQ6 d;
    public InFeedCardListStyleRepository e;
    public final AConsumerS95S0100000_7 f = new AConsumerS95S0100000_7(this, 76);

    public final void Zk1() {
        InFeedCardListStyleRepository inFeedCardListStyleRepository = this.e;
        if (inFeedCardListStyleRepository != null) {
            inFeedCardListStyleRepository.LJJ(null);
        }
    }

    public final void Yk1(BtmItemBuilder btmItemBuilder) {
        String str;
        Activity activity;
        InFeedCardListStyleRepository inFeedCardListStyleRepository = this.e;
        if (inFeedCardListStyleRepository != null && (str = inFeedCardListStyleRepository.k) != null) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Uri uriLJ = C342290DNg.LJ(uri, btmItemBuilder);
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            C0DQF c0dqf = this.c;
            if (c0dqf != null) {
                activity = c0dqf.LIZ;
            } else {
                activity = null;
            }
            eCRouterService.openSchema(activity, uriLJ.toString());
        }
        C0DQ6 c0dq6 = this.d;
        if (c0dq6 != null) {
            Map<String, ? extends Object> params = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("inflow_order", 0), TuplesKt.to("list_type", "list_card"));
            C342290DNg.LIZIZ(params, btmItemBuilder);
            Intrinsics.checkNotNullParameter(params, "params");
            c0dq6.a.LIZJ("click_cart_entrance", params);
        }
    }

    public final void al1(InFeedParams params, C0DQF actionHelper) {
        String originLogExtra;
        Consumer<C0DQC> consumer;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(actionHelper, "actionHelper");
        this.b = params;
        this.c = actionHelper;
        C0DQ6 c0dq6 = new C0DQ6();
        Map<String, ? extends Object> paramsMap = params.getTracker();
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        c0dq6.a.LJ(paramsMap);
        c0dq6.initEventContext(TuplesKt.to("ecom_type", "product"), TuplesKt.to("module_label", "guess_you_like_product"), TuplesKt.to("ecom_entrance_form", "guess_you_like"));
        this.d = c0dq6;
        Pair<String, ? extends Object>[] pairArr = new Pair[1];
        InFeedParams inFeedParams = this.b;
        if (inFeedParams == null || (originLogExtra = inFeedParams.getOriginLogExtra()) == null) {
            originLogExtra = "";
        }
        pairArr[0] = TuplesKt.to("label_info", originLogExtra);
        c0dq6.a.LIZIZ(pairArr);
        InFeedCardListStyleRepository inFeedCardListStyleRepositoryLIZIZ = C0DQM.LIZIZ(params);
        this.e = inFeedCardListStyleRepositoryLIZIZ;
        inFeedCardListStyleRepositoryLIZIZ.l = this.f;
        if ((!((ArrayList) inFeedCardListStyleRepositoryLIZIZ.g).isEmpty()) && (consumer = inFeedCardListStyleRepositoryLIZIZ.l) != null) {
            consumer.accept(new C0DQC((List) inFeedCardListStyleRepositoryLIZIZ.j.getValue()));
        }
        C0DQ6 c0dq62 = this.d;
        if (c0dq62 != null) {
            c0dq62.doEventAction("show_cart_entrance", TuplesKt.to("inflow_order", 0), TuplesKt.to("list_type", "list_card"));
        }
    }
}

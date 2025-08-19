package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.viewmore.presenter;

import X.C1207240hPb;
import X.C1207430hPu;
import X.C882050YcC;
import X.C897670Z3i;
import X.C957403hx;
import X.InterfaceC1207410hPs;
import X.InterfaceC1207420hPt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.model.AiChatCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonShowEvent;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiViewMoreMobPresenter extends C882050YcC<C1207240hPb<C957403hx>> implements InterfaceC1207420hPt {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 649));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        FeedStructModel feedStructModel;
        String id;
        C1207240hPb c1207240hPb;
        InterfaceC1207410hPs interfaceC1207410hPs;
        super.onUnBind();
        C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
        if (c1207240hPb2 != null && (feedStructModel = c1207240hPb2.d) != null && (id = feedStructModel.getId()) != null && (c1207240hPb = (C1207240hPb) this.b) != null && (interfaceC1207410hPs = c1207240hPb.i) != null) {
            interfaceC1207410hPs.LIZLLL(id, this);
        }
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<C957403hx> c1207240hPb) {
        String id;
        InterfaceC1207410hPs interfaceC1207410hPs;
        C1207240hPb<C957403hx> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        FeedStructModel feedStructModel = model.d;
        if (feedStructModel != null && (id = feedStructModel.getId()) != null && (interfaceC1207410hPs = model.i) != null) {
            interfaceC1207410hPs.LIZJ(id, this);
        }
    }

    @Override // X.InterfaceC1207420hPt
    public final void LLLLZ(AiChatCardState oldState, AiChatCardState newState, C1207430hPu model) {
        C1207240hPb c1207240hPb;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Intrinsics.checkNotNullParameter(model, "model");
        if (newState == AiChatCardState.ATTACH && (c1207240hPb = (C1207240hPb) this.b) != null) {
            JSONObject jSONObject = c1207240hPb.p;
            SearchAiViewMoreButtonShowEvent searchAiViewMoreButtonShowEvent = new SearchAiViewMoreButtonShowEvent();
            searchAiViewMoreButtonShowEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c18461", (SearchAiViewModel) this.c.getValue()));
            String strOptString6 = null;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("enter_from");
            } else {
                strOptString = null;
            }
            searchAiViewMoreButtonShowEvent.LJJIJIIJI(strOptString);
            if (jSONObject != null) {
                strOptString2 = jSONObject.optString("log_pb");
            } else {
                strOptString2 = null;
            }
            searchAiViewMoreButtonShowEvent.LJJLIIIJL(strOptString2);
            if (jSONObject != null) {
                strOptString3 = jSONObject.optString("search_id");
            } else {
                strOptString3 = null;
            }
            searchAiViewMoreButtonShowEvent.LJJLL(strOptString3);
            if (jSONObject != null) {
                strOptString4 = jSONObject.optString("search_keyword");
            } else {
                strOptString4 = null;
            }
            searchAiViewMoreButtonShowEvent.LJJZ(strOptString4);
            if (jSONObject != null) {
                strOptString5 = jSONObject.optString("search_result_id");
            } else {
                strOptString5 = null;
            }
            searchAiViewMoreButtonShowEvent.LJLI(strOptString5);
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("sub_result")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                searchAiViewMoreButtonShowEvent.LJJI("list_item_id", jSONObjectOptJSONObject.optString("list_item_id"));
                Intrinsics.checkNotNull(searchAiViewMoreButtonShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
                searchAiViewMoreButtonShowEvent.LJJI("list_result_type", jSONObjectOptJSONObject.optString("list_result_type"));
                Intrinsics.checkNotNull(searchAiViewMoreButtonShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
            }
            if (jSONObject != null) {
                strOptString6 = jSONObject.optString("token_type");
            }
            searchAiViewMoreButtonShowEvent.LJJI("token_type", strOptString6);
            Intrinsics.checkNotNull(searchAiViewMoreButtonShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
            searchAiViewMoreButtonShowEvent.post();
        }
    }
}

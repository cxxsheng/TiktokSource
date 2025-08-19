package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter;

import X.C1207240hPb;
import X.C1207430hPu;
import X.C1208790hS6;
import X.C1208800hS7;
import X.C873703Mu;
import X.C882050YcC;
import X.InterfaceC1207410hPs;
import X.InterfaceC1207420hPt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.model.AiChatCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonShowEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiDoubleFeedLoadMoreMobPresenter extends C882050YcC<C1207240hPb<C1208790hS6>> implements InterfaceC1207420hPt {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 634));
    public final Function1<Unit, Unit> d = new ALambdaS910S0100000_26(this, 333);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        NextLiveData<Unit> nextLiveData;
        FeedStructModel feedStructModel;
        String id;
        C1207240hPb c1207240hPb;
        InterfaceC1207410hPs interfaceC1207410hPs;
        super.onUnBind();
        C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
        if (c1207240hPb2 != null && (feedStructModel = c1207240hPb2.d) != null && (id = feedStructModel.getId()) != null && (c1207240hPb = (C1207240hPb) this.b) != null && (interfaceC1207410hPs = c1207240hPb.i) != null) {
            interfaceC1207410hPs.LIZLLL(id, this);
        }
        C1208800hS7 c1208800hS7 = (C1208800hS7) this.c.getValue();
        if (c1208800hS7 != null && (nextLiveData = c1208800hS7.b) != null) {
            nextLiveData.removeObserver(new C873703Mu(this.d));
        }
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<C1208790hS6> c1207240hPb) {
        NextLiveData<Unit> nextLiveData;
        String id;
        InterfaceC1207410hPs interfaceC1207410hPs;
        C1207240hPb<C1208790hS6> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        FeedStructModel feedStructModel = model.d;
        if (feedStructModel != null && (id = feedStructModel.getId()) != null && (interfaceC1207410hPs = model.i) != null) {
            interfaceC1207410hPs.LIZJ(id, this);
        }
        C1208800hS7 c1208800hS7 = (C1208800hS7) this.c.getValue();
        if (c1208800hS7 != null && (nextLiveData = c1208800hS7.b) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C873703Mu(this.d));
        }
    }

    public static void U(JSONObject jSONObject, boolean z) {
        BaseSearchMobEvent searchAiViewMoreButtonClickEvent;
        String strOptString;
        String strOptString2;
        String strOptString3;
        Integer numValueOf;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        JSONObject jSONObjectOptJSONObject;
        if (z) {
            searchAiViewMoreButtonClickEvent = new SearchAiViewMoreButtonShowEvent();
        } else {
            searchAiViewMoreButtonClickEvent = new SearchAiViewMoreButtonClickEvent();
        }
        searchAiViewMoreButtonClickEvent.LJJI("button_type", "click_view_more");
        Intrinsics.checkNotNull(searchAiViewMoreButtonClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
        String strOptString7 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("enter_from");
        } else {
            strOptString = null;
        }
        searchAiViewMoreButtonClickEvent.LJJIJIIJI(strOptString);
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("impr_id");
        } else {
            strOptString2 = null;
        }
        searchAiViewMoreButtonClickEvent.LJJLIIIJ(strOptString2);
        searchAiViewMoreButtonClickEvent.LJJI("is_aladdin", ProfileManager.VERSION);
        Intrinsics.checkNotNull(searchAiViewMoreButtonClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
        if (jSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sub_result");
            if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                searchAiViewMoreButtonClickEvent.LJJI("list_item_id", jSONObjectOptJSONObject.optString("list_item_id"));
                Intrinsics.checkNotNull(searchAiViewMoreButtonClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
                searchAiViewMoreButtonClickEvent.LJJI("list_result_type", jSONObjectOptJSONObject.optString("list_result_type"));
                Intrinsics.checkNotNull(searchAiViewMoreButtonClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
            }
            strOptString3 = jSONObject.optString("log_pb");
        } else {
            strOptString3 = null;
        }
        searchAiViewMoreButtonClickEvent.LJJLIIIJL(strOptString3);
        if (jSONObject != null) {
            numValueOf = Integer.valueOf(jSONObject.optInt("rank"));
        } else {
            numValueOf = null;
        }
        searchAiViewMoreButtonClickEvent.LJJLIIJ(numValueOf);
        if (jSONObject != null) {
            strOptString4 = jSONObject.optString("search_id");
        } else {
            strOptString4 = null;
        }
        searchAiViewMoreButtonClickEvent.LJJLL(strOptString4);
        if (jSONObject != null) {
            strOptString5 = jSONObject.optString("search_keyword");
        } else {
            strOptString5 = null;
        }
        searchAiViewMoreButtonClickEvent.LJJZ(strOptString5);
        if (jSONObject != null) {
            strOptString6 = jSONObject.optString("search_result_id");
        } else {
            strOptString6 = null;
        }
        searchAiViewMoreButtonClickEvent.LJLI(strOptString6);
        if (jSONObject != null) {
            strOptString7 = jSONObject.optString("token_type");
        }
        searchAiViewMoreButtonClickEvent.LJJI("token_type", strOptString7);
        Intrinsics.checkNotNull(searchAiViewMoreButtonClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
        searchAiViewMoreButtonClickEvent.post();
    }

    @Override // X.InterfaceC1207420hPt
    public final void LLLLZ(AiChatCardState oldState, AiChatCardState newState, C1207430hPu model) {
        C1207240hPb c1207240hPb;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Intrinsics.checkNotNullParameter(model, "model");
        if (newState == AiChatCardState.ATTACH && (c1207240hPb = (C1207240hPb) this.b) != null) {
            U(c1207240hPb.p, true);
        }
    }
}

package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability;

import X.AbstractC892640YtH;
import X.C1200910hFO;
import X.C889660YoT;
import X.C893960YvP;
import android.view.View;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBoundingBox;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiVisionQuestionAbility extends AbstractC892640YtH {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 851));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 668));
    public final C1200910hFO e = new JsEventSubscriber() { // from class: X.0hFO
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            XReadableMap params;
            XReadableMap params2;
            String string;
            String imprId;
            XReadableMap params3;
            AiCardClientDataHolder aiCardClientDataHolderCl1;
            FeedStructModel feedStructModel;
            Object data;
            C1205140hMD c1205140hMD;
            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
            SearchAiQueryData searchAiQueryData;
            AiQueryBubbleInfo bubbleInfo;
            AiQueryBoundingBox boundingBox;
            DynamicCardData dynamicCardDataLIZ;
            AiConversationSearchInfo conversationInfo;
            LogPbBean logPbBean;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "ai_switch_question") && (params = jsEvent.getParams()) != null && (params2 = jsEvent.getParams()) != null && (string = params2.getString("search_id")) != null) {
                C893960YvP c893960YvP = this.a.b;
                ICachalotCard iCachalotCardLJJIII = null;
                if (c893960YvP == null || (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) == null || (((conversationInfo = dynamicCardDataLIZ.getConversationInfo()) == null || (imprId = conversationInfo.getSearchId()) == null) && ((logPbBean = dynamicCardDataLIZ.getLogPbBean()) == null || (imprId = logPbBean.getImprId()) == null))) {
                    imprId = "";
                }
                if (Intrinsics.areEqual(string, imprId) && (params3 = jsEvent.getParams()) != null) {
                    int i = params3.getInt("question_index");
                    AiDataHolderViewModel aiDataHolderViewModel = (AiDataHolderViewModel) this.a.d.getValue();
                    if (aiDataHolderViewModel != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModel.cl1(string, true)) != null && (feedStructModel = aiCardClientDataHolderCl1.f) != null) {
                        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                        if (businessDataItem != null) {
                            data = businessDataItem.getData();
                        } else {
                            data = null;
                        }
                        if ((data instanceof SearchAiQueryData) && (searchAiQueryData = (SearchAiQueryData) data) != null && (bubbleInfo = searchAiQueryData.getBubbleInfo()) != null && (boundingBox = bubbleInfo.getBoundingBox()) != null) {
                            boundingBox.setSelectedIndex(i);
                        }
                        C0Z4V c0z4v = (C0Z4V) this.a.c.getValue();
                        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null) {
                            iCachalotCardLJJIII = interfaceC891850Ys0LJIILIIL.LJJIII(feedStructModel);
                        }
                        if (iCachalotCardLJJIII instanceof InterfaceC1200920hFP) {
                            ((InterfaceC1200920hFP) iCachalotCardLJJIII).LJJIJ(params);
                        }
                    }
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "AiVisionQuestionAbility";
    }

    public final boolean LJIILL() {
        DynamicCardData dynamicCardDataLIZ;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) != null && Intrinsics.areEqual(dynamicCardDataLIZ.getCardTypeName(), "ai_vision_question")) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        EventCenter.unregisterJsEventSubscriber("ai_switch_question", this.e);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (LJIILL()) {
            EventCenter.registerJsEventSubscriber("ai_switch_question", this.e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C893960YvP r6) {
        /*
            r5 = this;
            java.lang.String r0 = "cardData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.b = r6
            com.bytedance.android.anniex.model.AnnieXLynxModel r0 = r6.LIZ
            if (r0 == 0) goto L76
            com.lynx.tasm.TemplateData r3 = r0.getTemplateData()
            if (r3 == 0) goto L76
            com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r2 = X.C889660YoT.LIZ(r6)
            r1 = 0
            if (r2 == 0) goto L77
            com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo r0 = r2.getConversationInfo()
            if (r0 == 0) goto L24
            java.lang.String r4 = r0.getSearchId()
            if (r4 != 0) goto L2e
        L24:
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r2.getLogPbBean()
            if (r0 == 0) goto L77
            java.lang.String r4 = r0.getImprId()
        L2e:
            boolean r0 = r5.LJIILL()
            if (r0 == 0) goto L76
            if (r4 == 0) goto L76
            kotlin.Lazy r0 = r5.d
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel r2 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel) r2
            if (r2 == 0) goto L76
            r0 = 1
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r0 = r2.cl1(r4, r0)
            if (r0 == 0) goto L76
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r0.f
            if (r0 == 0) goto L76
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r0.getBusinessDataItem()
            if (r0 == 0) goto L55
            java.lang.Object r1 = r0.getData()
        L55:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData r1 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData) r1
            if (r1 == 0) goto L76
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo r0 = r1.getBubbleInfo()
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBoundingBox r0 = r0.getBoundingBox()
            if (r0 == 0) goto L76
            int r0 = r0.getSelectedIndex()
            java.lang.String r1 = "question_index"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.put(r1, r0)
        L76:
            return
        L77:
            r4 = r1
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability.AiVisionQuestionAbility.LJ(X.0YvP):void");
    }
}

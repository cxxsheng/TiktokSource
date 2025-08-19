package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability;

import X.AbstractC892640YtH;
import X.C1205550hMs;
import X.C1205560hMt;
import X.C1205590hMw;
import X.C889660YoT;
import X.C893960YvP;
import X.C894160Yvj;
import X.InterfaceC889820Yoj;
import X.InterfaceC894070Yva;
import android.view.View;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.render.loader.ReuseRenderLoader;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiPerfMonitorAbility extends AbstractC892640YtH {
    public static final /* synthetic */ int f = 0;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 651));
    public final List<String> d = CollectionsKt__CollectionsJVMKt.listOf("search_ai_card_render_monitor");
    public final C1205560hMt e = new JsEventSubscriber() { // from class: X.0hMt
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            String string2;
            String string3;
            String sessionId;
            String sessionId2;
            InterfaceC889010YnQ interfaceC889010YnQ;
            AnnieXLynxView annieXLynxViewLIZLLL;
            AiCardClientDataHolder aiCardClientDataHolderCl1;
            C1205590hMw c1205590hMwLIZIZ;
            AiCardRenderInfo aiCardRenderInfoLIZIZ;
            Map<String, Object> mapEmptyMap;
            Number number;
            XReadableMap map;
            InterfaceC889010YnQ interfaceC889010YnQ2;
            AnnieXLynxView annieXLynxViewLIZLLL2;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "search_ai_card_render_monitor")) {
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("containerID");
                } else {
                    string = null;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    string2 = params2.getString("search_id");
                } else {
                    string2 = null;
                }
                XReadableMap params3 = jsEvent.getParams();
                if (params3 != null) {
                    string3 = params3.getString("card_id");
                } else {
                    string3 = null;
                }
                DynamicCardContext dynamicCardContextLJIIJJI = this.a.LJIIJJI();
                if (dynamicCardContextLJIIJJI != null && (interfaceC889010YnQ2 = dynamicCardContextLJIIJJI.o) != null && (annieXLynxViewLIZLLL2 = interfaceC889010YnQ2.LIZLLL()) != null) {
                    sessionId = annieXLynxViewLIZLLL2.getSessionId();
                } else {
                    sessionId = null;
                }
                if (Intrinsics.areEqual(string, sessionId) && Intrinsics.areEqual(string2, this.a.LJIILLIIL())) {
                    AiDataHolderViewModel aiDataHolderViewModel = (AiDataHolderViewModel) this.a.c.getValue();
                    if (aiDataHolderViewModel != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModel.cl1(string2, false)) != null && (c1205590hMwLIZIZ = aiCardClientDataHolderCl1.LIZIZ()) != null && (aiCardRenderInfoLIZIZ = c1205590hMwLIZIZ.LIZIZ(string3)) != null) {
                        XReadableMap params4 = jsEvent.getParams();
                        if (params4 == null || (map = params4.getMap("monitor_extra")) == null || (mapEmptyMap = map.toMap()) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        aiCardRenderInfoLIZIZ.getExtraMap().putAll(mapEmptyMap);
                        Object obj = mapEmptyMap.get("ts_card_render_done");
                        if ((obj instanceof Number) && (number = (Number) obj) != null) {
                            Long lValueOf = Long.valueOf(number.longValue());
                            if (lValueOf.longValue() > 0) {
                                aiCardRenderInfoLIZIZ.setTs_card_render_done(Long.valueOf(lValueOf.longValue()));
                                C1205550hMs.LJII(aiCardClientDataHolderCl1.LIZIZ(), aiCardClientDataHolderCl1, null, aiCardRenderInfoLIZIZ, 2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveJsEvent EVENT_AI_CARD_RENDER_MONITOR_UPDATE skip cardId ");
                sb.append(string3);
                sb.append("containerID: ");
                sb.append(string);
                sb.append(", contextContainerID ");
                DynamicCardContext dynamicCardContextLJIIJJI2 = this.a.LJIIJJI();
                if (dynamicCardContextLJIIJJI2 != null && (interfaceC889010YnQ = dynamicCardContextLJIIJJI2.o) != null && (annieXLynxViewLIZLLL = interfaceC889010YnQ.LIZLLL()) != null) {
                    sessionId2 = annieXLynxViewLIZLLL.getSessionId();
                } else {
                    sessionId2 = null;
                }
                sb.append(sessionId2);
                sb.append(" searchId: ");
                sb.append(string2);
                sb.append(", contextSearchId ");
                sb.append(this.a.LJIILLIIL());
                C1200500hEj.LJ("AiPerfMonitorAbility", StringBuilderCache.release(sb), null);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "AiPerfMonitorAbility";
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this.e);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewRecycled() {
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this.e);
        }
    }

    public final AiCardRenderInfo LJIILL() {
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        C1205590hMw c1205590hMwLIZIZ;
        String str;
        Map<String, ? extends Object> map;
        AiDataHolderViewModel aiDataHolderViewModel = (AiDataHolderViewModel) this.c.getValue();
        Object obj = null;
        if (aiDataHolderViewModel == null || (aiCardClientDataHolderCl1 = aiDataHolderViewModel.cl1(LJIILLIIL(), false)) == null || (c1205590hMwLIZIZ = aiCardClientDataHolderCl1.LIZIZ()) == null) {
            return null;
        }
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (map = c893960YvP.LJ) != null) {
            obj = map.get("struct_id");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        return c1205590hMwLIZIZ.LIZIZ(str);
    }

    public final String LJIILLIIL() {
        DynamicCardData dynamicCardDataLIZ;
        String imprId;
        String searchId;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) != null) {
            AiConversationSearchInfo conversationInfo = dynamicCardDataLIZ.getConversationInfo();
            if (conversationInfo == null || (searchId = conversationInfo.getSearchId()) == null) {
                LogPbBean logPbBean = dynamicCardDataLIZ.getLogPbBean();
                if (logPbBean != null && (imprId = logPbBean.getImprId()) != null) {
                    return imprId;
                }
            } else {
                return searchId;
            }
        }
        return "";
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJII() {
        C894160Yvj c894160YvjLJFF;
        Long ts_card_bind_done;
        AiCardRenderInfo aiCardRenderInfoLJIILL = LJIILL();
        InterfaceC894070Yva interfaceC894070Yva = null;
        if (aiCardRenderInfoLJIILL != null) {
            AiCardRenderInfo aiCardRenderInfoLJIILL2 = LJIILL();
            if (aiCardRenderInfoLJIILL2 != null) {
                ts_card_bind_done = aiCardRenderInfoLJIILL2.getTs_card_bind_done();
            } else {
                ts_card_bind_done = null;
            }
            aiCardRenderInfoLJIILL.setTs_card_bind_done(Long.valueOf(C1205550hMs.LJI(ts_card_bind_done)));
        }
        AiCardRenderInfo aiCardRenderInfoLJIILL3 = LJIILL();
        if (aiCardRenderInfoLJIILL3 != null) {
            if (C1205550hMs.LIZJ(aiCardRenderInfoLJIILL3.getTs_card_receive_loading_data())) {
                aiCardRenderInfoLJIILL3.setTs_card_show_loading_time(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfoLJIILL3.getTs_card_show_loading_time())));
            }
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            if (interfaceC889820YojLJIIJ != null && (c894160YvjLJFF = interfaceC889820YojLJIIJ.LJFF()) != null) {
                interfaceC894070Yva = c894160YvjLJFF.i;
            }
            aiCardRenderInfoLJIILL3.setCard_is_reuse(interfaceC894070Yva instanceof ReuseRenderLoader);
            aiCardRenderInfoLJIILL3.setTs_card_attach_to_window_start(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfoLJIILL3.getTs_card_attach_to_window_start())));
            aiCardRenderInfoLJIILL3.setTs_card_attach_to_window_done(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfoLJIILL3.getTs_card_attach_to_window_done())));
            aiCardRenderInfoLJIILL3.setTs_card_render_start(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfoLJIILL3.getTs_card_render_start())));
            if (aiCardRenderInfoLJIILL3.getHasReplace() && !aiCardRenderInfoLJIILL3.getTsRenderStartReplace()) {
                aiCardRenderInfoLJIILL3.setTsRenderStartReplace(true);
                aiCardRenderInfoLJIILL3.setTs_card_render_start(Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        AiCardRenderInfo aiCardRenderInfoLJIILL = LJIILL();
        if (aiCardRenderInfoLJIILL != null) {
            aiCardRenderInfoLJIILL.setTs_card_bind_start(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfoLJIILL.getTs_card_bind_start())));
        }
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.e);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJFF(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        AiCardRenderInfo aiCardRenderInfoLJIILL = LJIILL();
        if (aiCardRenderInfoLJIILL != null) {
            aiCardRenderInfoLJIILL.setTs_card_bind_start(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfoLJIILL.getTs_card_bind_start())));
        }
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.e);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        AiCardRenderInfo aiCardRenderInfoLJIILL = LJIILL();
        if (aiCardRenderInfoLJIILL != null) {
            aiCardRenderInfoLJIILL.setTs_card_render_done(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfoLJIILL.getTs_card_render_done())));
            aiCardRenderInfoLJIILL.setTs_card_render_first_data(Long.valueOf(C1205550hMs.LJI(aiCardRenderInfoLJIILL.getTs_card_render_first_data())));
            if (aiCardRenderInfoLJIILL.getHasReplace() && !aiCardRenderInfoLJIILL.getTsRenderDoneReplace()) {
                aiCardRenderInfoLJIILL.setTsRenderDoneReplace(true);
                aiCardRenderInfoLJIILL.setTs_card_render_done(Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        AiCardRenderInfo aiCardRenderInfoLJIILL = LJIILL();
        if (aiCardRenderInfoLJIILL != null) {
            aiCardRenderInfoLJIILL.setCard_render_status(5);
            if (str != null) {
                aiCardRenderInfoLJIILL.setCard_render_status_info(str);
            }
        }
    }
}

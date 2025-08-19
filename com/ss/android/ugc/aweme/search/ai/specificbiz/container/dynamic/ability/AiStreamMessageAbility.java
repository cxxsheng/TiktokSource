package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability;

import X.AbstractC892640YtH;
import X.C1200500hEj;
import X.C1205520hMp;
import X.C1205670hN4;
import X.C1501705nY;
import X.C177500fS;
import X.C889660YoT;
import X.C890430Ypi;
import X.C893570Yum;
import X.C893960YvP;
import X.C894450YwC;
import X.InterfaceC889010YnQ;
import X.InterfaceC889820Yoj;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiStreamMessageAbility extends AbstractC892640YtH {
    public boolean i;
    public C1501705nY j;
    public boolean k;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 849));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 659));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 660));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 658));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 656));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 848));
    public final List<String> l = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"card_render_finish", "ai_card_render_first_word", "ai_card_stuck_sync", "ai_card_render_reference", "ai_sub_request", "ai_chat_node_text_click"});

    /* renamed from: m, reason: collision with root package name */
    public final C1205520hMp f12025m = new JsEventSubscriber() { // from class: X.0hMp
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:119:0x0206  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x021b  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x0239  */
        /* JADX WARN: Removed duplicated region for block: B:275:0x0477  */
        /* JADX WARN: Removed duplicated region for block: B:276:0x0479  */
        /* JADX WARN: Removed duplicated region for block: B:332:0x055c  */
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r12) {
            /*
                Method dump skipped, instructions count: 1504
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1205520hMp.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
        }
    };

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "AiStreamMessageAbility";
    }

    public final AiDataHolderViewModel LJIJ() {
        return (AiDataHolderViewModel) this.f.getValue();
    }

    public final FragmentActivity LJIILL() {
        Context context;
        Lazy lazy = SearchTool.LIZ;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null) {
            context = dynamicCardContextLJIIJJI.a;
        } else {
            context = null;
        }
        return SearchTool.LJFF(context);
    }

    public final String LJIILLIIL() {
        InterfaceC889010YnQ interfaceC889010YnQ;
        AnnieXLynxView annieXLynxViewLIZLLL;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && (interfaceC889010YnQ = dynamicCardContextLJIIJJI.o) != null && (annieXLynxViewLIZLLL = interfaceC889010YnQ.LIZLLL()) != null) {
            return annieXLynxViewLIZLLL.getSessionId();
        }
        return null;
    }

    public final String LJIJJ() {
        String str;
        Map<String, ? extends Object> map;
        C893960YvP c893960YvP = this.b;
        Object obj = null;
        if (c893960YvP != null && (map = c893960YvP.LJ) != null) {
            obj = map.get("struct_id");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        EventBusWrapper.unregister(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiStreamMessageAbility onDestroy unregisterJsEventSubscriber ");
        sb.append(LJIJJ());
        sb.append(' ');
        sb.append(LJIILLIIL());
        C1200500hEj.LIZ(StringBuilderCache.release(sb));
        if (C177500fS.LIZ) {
            this.k = false;
            LJJIFFI(this.l);
        } else {
            LJJIFFI(CollectionsKt__CollectionsJVMKt.listOf("ai_sub_request"));
        }
    }

    public final String LJIJI() {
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

    public final boolean LJIJJLI() {
        DynamicCardData dynamicCardDataLIZ;
        AiDataHolderViewModel aiDataHolderViewModelLJIJ;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) != null && AnswerUtilsKt.LJIIL(dynamicCardDataLIZ) && (aiDataHolderViewModelLJIJ = LJIJ()) != null && AiDataHolderViewModel.gl1(aiDataHolderViewModelLJIJ, LJIJI())) {
            return true;
        }
        return false;
    }

    public final void LJJI() {
        DynamicCardContext dynamicCardContextLJIIJJI;
        InterfaceC889010YnQ interfaceC889010YnQ;
        AnnieXLynxView annieXLynxViewLIZLLL;
        if (Build.VERSION.SDK_INT >= 29 && (dynamicCardContextLJIIJJI = LJIIJJI()) != null && (interfaceC889010YnQ = dynamicCardContextLJIIJJI.o) != null && (annieXLynxViewLIZLLL = interfaceC889010YnQ.LIZLLL()) != null && annieXLynxViewLIZLLL.isLayoutSuppressed()) {
            annieXLynxViewLIZLLL.suppressLayout(false);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewRecycled() {
        LJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiStreamMessageAbility onViewRecycled unregisterJsEventSubscriber ");
        sb.append(LJIJJ());
        sb.append(' ');
        sb.append(LJIILLIIL());
        C1200500hEj.LIZ(StringBuilderCache.release(sb));
        if (C177500fS.LIZ) {
            this.k = false;
            LJJIFFI(this.l);
        } else {
            LJJIFFI(CollectionsKt__CollectionsJVMKt.listOf("ai_sub_request"));
        }
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILJJIL(SearchAbilityDispatcher owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LJIILJJIL(owner);
        EventBusWrapper.register(this);
    }

    public final void LJIL(List<String> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.f12025m);
        }
    }

    public final void LJJIFFI(List<String> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this.f12025m);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJFF(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        if (!C177500fS.LIZ || !LJIJJLI()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiStreamMessageAbility onSkipBind registerJsEventSubscriber ");
        sb.append(LJIJJ());
        sb.append(' ');
        sb.append(LJIILLIIL());
        C1200500hEj.LIZ(StringBuilderCache.release(sb));
        if (!this.k) {
            LJIL(this.l);
            this.k = true;
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        AiDataHolderViewModel aiDataHolderViewModelLJIJ;
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        AiStatusRecordInfo aiStatusRecordInfoLJII;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.i && (aiDataHolderViewModelLJIJ = LJIJ()) != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModelLJIJ.cl1(LJIJI(), true)) != null && (aiStatusRecordInfoLJII = aiCardClientDataHolderCl1.LJII()) != null) {
            aiStatusRecordInfoLJII.setPaused(true);
        }
        if (!C177500fS.LIZ) {
            LJJIFFI(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"card_render_finish", "ai_card_render_first_word", "ai_card_stuck_sync", "ai_card_render_reference", "ai_chat_node_text_click"}));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1205670hN4 event) {
        DynamicCardContext dynamicCardContextLJIIJJI;
        Context context;
        String string;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ;
        AiCardClientDataHolder aiCardClientDataHolderBl1;
        Intrinsics.checkNotNullParameter(event, "event");
        AiDataHolderViewModel aiDataHolderViewModelLJIJ = LJIJ();
        String str = null;
        if (aiDataHolderViewModelLJIJ != null && (aiCardClientDataHolderBl1 = aiDataHolderViewModelLJIJ.bl1(event.LIZIZ)) != null) {
            str = aiCardClientDataHolderBl1.c;
        }
        if (!Intrinsics.areEqual(str, LJIJI()) && (dynamicCardContextLJIIJJI = LJIIJJI()) != null && (context = dynamicCardContextLJIIJJI.a) != null && (string = Integer.valueOf(context.hashCode()).toString()) != null && Intrinsics.areEqual(event.LIZJ, string) && (interfaceC889820YojLJIIJ = LJIIJ()) != null) {
            interfaceC889820YojLJIIJ.sendEvent("aiChatNewRound", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("timestamp", Long.valueOf(event.LIZ)))));
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        Intrinsics.checkNotNullParameter(v, "v");
        LJJI();
        if (LJIJJLI()) {
            AiDataHolderViewModel aiDataHolderViewModelLJIJ = LJIJ();
            if (aiDataHolderViewModelLJIJ != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModelLJIJ.cl1(LJIJI(), false)) != null) {
                Long ts_answer_render_done = aiCardClientDataHolderCl1.LJII().getTs_answer_render_done();
                if (ts_answer_render_done != null && ts_answer_render_done.longValue() == 0) {
                    aiCardClientDataHolderCl1.LJII().setTs_answer_render_done(Long.valueOf(System.currentTimeMillis()));
                }
                Long ts_card_render_first_word_prepared = aiCardClientDataHolderCl1.LJII().getTs_card_render_first_word_prepared();
                if (ts_card_render_first_word_prepared == null || ts_card_render_first_word_prepared.longValue() <= 0) {
                    aiCardClientDataHolderCl1.LJII().setTs_card_render_first_word_prepared(Long.valueOf(System.currentTimeMillis()));
                }
            }
            if (!C177500fS.LIZ) {
                LJIL(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"card_render_finish", "ai_card_render_first_word", "ai_card_stuck_sync", "ai_card_render_reference", "ai_chat_node_text_click"}));
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        TemplateData templateData;
        Long lValueOf;
        Long lValueOf2;
        String conversationId;
        AiConversationSearchInfo conversationInfo;
        String str;
        String str2;
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        InterfaceC889010YnQ interfaceC889010YnQ;
        C890430Ypi c890430YpiLIZ;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        C1501705nY c1501705nY = this.j;
        if (c1501705nY != null) {
            c1501705nY.hideError();
            DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
            if (dynamicCardContextLJIIJJI != null && (interfaceC889010YnQ = dynamicCardContextLJIIJJI.o) != null && (c890430YpiLIZ = interfaceC889010YnQ.LIZ()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c890430YpiLIZ, c1501705nY);
            }
        }
        if (!LJIJJLI()) {
            return;
        }
        AiDataHolderViewModel aiDataHolderViewModelLJIJ = LJIJ();
        if (aiDataHolderViewModelLJIJ != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModelLJIJ.cl1(LJIJI(), false)) != null) {
            aiCardClientDataHolderCl1.LJII().setAnswer_render_type("lynx");
        }
        AnnieXLynxModel annieXLynxModel = cardData.LIZ;
        if (annieXLynxModel != null && (templateData = annieXLynxModel.getTemplateData()) != null) {
            Pair[] pairArr = new Pair[2];
            DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
            Integer conversationRank = null;
            if (dynamicCardContextLJIIJJI2 != null && (str2 = dynamicCardContextLJIIJJI2.d) != null) {
                lValueOf = Long.valueOf(C894450YwC.LIZIZ(str2));
            } else {
                lValueOf = null;
            }
            pairArr[0] = TuplesKt.to("searchStartTime", lValueOf);
            DynamicCardContext dynamicCardContextLJIIJJI3 = LJIIJJI();
            if (dynamicCardContextLJIIJJI3 != null && (str = dynamicCardContextLJIIJJI3.d) != null) {
                lValueOf2 = Long.valueOf(C894450YwC.LIZ(str));
            } else {
                lValueOf2 = null;
            }
            pairArr[1] = TuplesKt.to("requestStartTime", lValueOf2);
            templateData.put("performance", MapsKt__MapsKt.mapOf(pairArr));
            DynamicCardData dynamicCardDataLIZ = C889660YoT.LIZ(cardData);
            if (dynamicCardDataLIZ != null) {
                conversationId = dynamicCardDataLIZ.getConversationId();
            } else {
                conversationId = null;
            }
            templateData.put("conversation_id", conversationId);
            DynamicCardData dynamicCardDataLIZ2 = C889660YoT.LIZ(cardData);
            if (dynamicCardDataLIZ2 != null && (conversationInfo = dynamicCardDataLIZ2.getConversationInfo()) != null) {
                conversationRank = conversationInfo.getConversationRank();
            }
            templateData.put("conversation_rank", conversationRank);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiStreamMessageAbility onBindStart registerJsEventSubscriber ");
        sb.append(LJIJJ());
        sb.append(' ');
        sb.append(LJIILLIIL());
        C1200500hEj.LIZ(StringBuilderCache.release(sb));
        if (C177500fS.LIZ) {
            if (!this.k) {
                LJIL(this.l);
                this.k = true;
                return;
            }
            return;
        }
        LJIL(CollectionsKt__CollectionsJVMKt.listOf("ai_sub_request"));
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        InterfaceC889010YnQ interfaceC889010YnQ;
        C890430Ypi c890430YpiLIZ;
        C893570Yum c893570Yum;
        if (!LJIJJLI()) {
            return;
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) this.e.getValue();
        if (searchAiStreamControlManageVM != null) {
            searchAiStreamControlManageVM.gl1(LJIJI());
        }
        LJIIJJI();
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && (c893570Yum = dynamicCardContextLJIIJJI.j) != null) {
            c893570Yum.LJIILIIL = false;
        }
        if (this.j == null) {
            DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
            Intrinsics.checkNotNull(dynamicCardContextLJIIJJI2);
            C1501705nY c1501705nY = new C1501705nY(dynamicCardContextLJIIJJI2.a);
            c1501705nY.setOnRetryClickListener(new ALambdaS857S0100000_26(this, 657));
            this.j = c1501705nY;
        }
        C1501705nY c1501705nY2 = this.j;
        if (c1501705nY2 != null) {
            c1501705nY2.showError();
        }
        DynamicCardContext dynamicCardContextLJIIJJI3 = LJIIJJI();
        if (dynamicCardContextLJIIJJI3 != null && (interfaceC889010YnQ = dynamicCardContextLJIIJJI3.o) != null && (c890430YpiLIZ = interfaceC889010YnQ.LIZ()) != null) {
            c890430YpiLIZ.addView(this.j);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) throws Exception {
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        if (!LJIJJLI()) {
            return;
        }
        try {
            SearchAiStreamControlManageVM searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) this.e.getValue();
            if (searchAiStreamControlManageVM != null) {
                searchAiStreamControlManageVM.gl1(LJIJI());
            }
            AiDataHolderViewModel aiDataHolderViewModelLJIJ = LJIJ();
            if (aiDataHolderViewModelLJIJ != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModelLJIJ.cl1(LJIJI(), false)) != null && aiCardClientDataHolderCl1.LJII().getTs_answer_attach_to_window() == null) {
                aiCardClientDataHolderCl1.LJII().setTs_answer_attach_to_window(Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.dy.abi.AiStreamMessageAbility", "olourisu", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
            SearchTool.LIZLLL(e);
            throw e;
        }
    }
}

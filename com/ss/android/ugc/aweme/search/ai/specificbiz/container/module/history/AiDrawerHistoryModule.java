package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import X.C03BU;
import X.C0Z4V;
import X.C0ZHL;
import X.C1197370h9g;
import X.C1200360hEV;
import X.C1205020hM1;
import X.C1205140hMD;
import X.C874120YAt;
import X.C898510Z6o;
import X.InterfaceC1203780hK1;
import X.InterfaceC1204950hLu;
import X.InterfaceC1205040hM3;
import X.InterfaceC1205450hMi;
import X.InterfaceC891850Ys0;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiDrawerHistoryModule extends BaseModule implements InterfaceC1204950hLu, InterfaceC1205040hM3 {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 715));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 716));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        InterfaceC1205450hMi interfaceC1205450hMi;
        super.onDetach();
        C0Z4V c0z4v = (C0Z4V) this.d.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null && (interfaceC1205450hMi = (InterfaceC1205450hMi) interfaceC891850Ys0LJIILIIL.LLZLI(InterfaceC1205450hMi.class)) != null) {
            interfaceC1205450hMi.LIZJ(this);
        }
        C1205020hM1 c1205020hM1 = (C1205020hM1) this.e.getValue();
        if (c1205020hM1 != null) {
            c1205020hM1.a = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b9 A[PHI: r1
      0x00b9: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v6 java.lang.String) binds: [B:53:0x00b7, B:51:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1205040hM3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1205010hM0 LJJJLZIJ() {
        /*
            r6 = this;
            kotlin.Lazy r0 = r6.d
            java.lang.Object r0 = r0.getValue()
            X.0Z4V r0 = (X.C0Z4V) r0
            r4 = 0
            if (r0 == 0) goto Ld0
            X.0hMD r0 = r0.b
            if (r0 == 0) goto Ld0
            X.0Ys0 r0 = r0.LJIILIIL()
            if (r0 == 0) goto Ld0
            java.util.List r0 = r0.LLZZZZ()
            if (r0 == 0) goto Ld0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard r0 = (com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard) r0
            if (r0 == 0) goto Ld0
            int r1 = r0.getBindPosition()
            kotlin.Lazy r0 = r6.d
            java.lang.Object r0 = r0.getValue()
            X.0Z4V r0 = (X.C0Z4V) r0
            if (r0 == 0) goto Ld0
            X.0hMD r0 = r0.b
            if (r0 == 0) goto Ld0
            X.0Ys0 r0 = r0.LJIILIIL()
            if (r0 == 0) goto Ld0
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r0.LLZLL(r1)
            if (r0 == 0) goto Ld0
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r0.getFeedModel()
            if (r0 == 0) goto Ld0
            java.util.List r5 = r0.getFlatList()
            if (r5 == 0) goto Ld0
            r0 = 0
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.downTo(r1, r0)
            java.util.Iterator r3 = r0.iterator()
        L56:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r2 = r3.next()
            r0 = r2
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            int r0 = r5.size()
            if (r1 >= r0) goto L56
            java.lang.Object r0 = r5.get(r1)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r0
            if (r0 == 0) goto Lcc
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r0.getBusinessDataItem()
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r0.getData()
        L7f:
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData
            if (r0 == 0) goto L56
        L83:
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto Lca
            int r0 = r2.intValue()
            java.lang.Object r0 = r5.get(r0)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r0
            if (r0 == 0) goto Lca
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r0.getBusinessDataItem()
            if (r0 == 0) goto Lca
            java.lang.Object r1 = r0.getData()
        L9d:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData
            if (r0 == 0) goto La4
            r4 = r1
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData r4 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData) r4
        La4:
            X.0hM0 r3 = new X.0hM0
            java.lang.String r2 = ""
            if (r4 == 0) goto Lb6
            com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo r0 = r4.getConversationInfo()
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r0.getConversationId()
            if (r1 != 0) goto Lb9
        Lb6:
            r1 = r2
            if (r4 == 0) goto Lc6
        Lb9:
            com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo r0 = r4.getConversationInfo()
            if (r0 == 0) goto Lc6
            java.lang.String r0 = r0.getSearchId()
            if (r0 == 0) goto Lc6
            r2 = r0
        Lc6:
            r3.<init>(r1, r2)
            return r3
        Lca:
            r1 = r4
            goto L9d
        Lcc:
            r0 = r4
            goto L7f
        Lce:
            r2 = r4
            goto L83
        Ld0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.AiDrawerHistoryModule.LJJJLZIJ():X.0hM0");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        InterfaceC1205450hMi interfaceC1205450hMi;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4V c0z4v = (C0Z4V) this.d.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null && (interfaceC1205450hMi = (InterfaceC1205450hMi) interfaceC891850Ys0LJIILIIL.LLZLI(InterfaceC1205450hMi.class)) != null) {
            interfaceC1205450hMi.LJ(this);
        }
        C1205020hM1 c1205020hM1 = (C1205020hM1) this.e.getValue();
        if (c1205020hM1 != null) {
            c1205020hM1.a = this;
        }
    }

    public final LinkedHashMap<String, Object> I0(String str) {
        C874120YAt c874120YAt;
        List<String> urlList;
        Object next;
        AiCardClientDataHolder aiCardClientDataHolderLLLLLJIL;
        String conversationId;
        UrlModel urlModel;
        UrlModel urlModel2;
        List<String> urlList2;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                urlList = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1203780hK1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC1203780hK1)) {
                next = null;
            }
            InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) next;
            if (interfaceC1203780hK1 != null && (aiCardClientDataHolderLLLLLJIL = interfaceC1203780hK1.LLLLLJIL(str, true)) != null) {
                AiConversationInfo aiConversationInfo = aiCardClientDataHolderLLLLLJIL.q;
                if (aiConversationInfo != null) {
                    conversationId = aiConversationInfo.getConversationId();
                } else {
                    conversationId = null;
                }
                LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
                linkedHashMap.put("conversation_id", conversationId);
                linkedHashMap.put("search_id", str);
                linkedHashMap.put("query", aiCardClientDataHolderLLLLLJIL.b.LJIILJJIL);
                C1200360hEV c1200360hEV = aiCardClientDataHolderLLLLLJIL.b.LJ;
                if (c1200360hEV != null && (urlModel2 = c1200360hEV.LIZIZ) != null && (urlList2 = urlModel2.getUrlList()) != null) {
                    urlList = urlList2;
                } else {
                    C1197370h9g c1197370h9g = aiCardClientDataHolderLLLLLJIL.b.LJFF;
                    if (c1197370h9g != null && (urlModel = c1197370h9g.LIZIZ) != null) {
                        urlList = urlModel.getUrlList();
                    }
                }
                linkedHashMap.put("image_urls", urlList);
                linkedHashMap.put("reanswer_search_id", aiCardClientDataHolderLLLLLJIL.d);
                return linkedHashMap;
            }
        }
        return new LinkedHashMap<>();
    }

    @Override // X.InterfaceC1204950hLu
    public final void LJLJJI(String str, AiStreamState aiStreamState) {
        C1205020hM1 c1205020hM1;
        if (str == null) {
            return;
        }
        if (aiStreamState == AiStreamState.TOKEN_ANALYZE) {
            C1205020hM1 c1205020hM12 = (C1205020hM1) this.e.getValue();
            if (c1205020hM12 != null) {
                c1205020hM12.b.setValue(new C03BU("search_ai_did_receive_sse_data", I0(str)));
                return;
            }
            return;
        }
        if (aiStreamState == null) {
            return;
        }
        if ((aiStreamState != AiStreamState.PAUSE_FINISHED && aiStreamState != AiStreamState.GENERATE_FINISHED && aiStreamState != AiStreamState.TIMEOUT && aiStreamState != AiStreamState.NETWORK_ERROR) || (c1205020hM1 = (C1205020hM1) this.e.getValue()) == null) {
            return;
        }
        c1205020hM1.b.setValue(new C03BU("search_ai_did_receive_all_data", I0(str)));
    }
}

package com.ss.android.ugc.aweme.search.ai.specificbiz.service;

import X.C0ZHL;
import X.InterfaceC1203780hK1;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAIGenerateHolderService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAIGenerateHolderService implements ISearchAIGenerateHolderService {
    public static volatile SearchAIGenerateHolderService LIZIZ;

    public static SearchAIGenerateHolderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAIGenerateHolderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAIGenerateHolderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAIGenerateHolderService
    public final void LIZ(FeedModel feedModel, C0ZHL c0zhl) {
        Object next;
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        Object obj = null;
        if ((c0zhl instanceof C0ZHL) && c0zhl != null) {
            LinkedHashMap<Integer, AiCardClientDataHolder> linkedHashMap = new LinkedHashMap<>();
            FeedStructModel struct = feedModel.getStruct();
            if (struct != null) {
                struct.traverseNew(new ALambdaS494S0200000_21((LinkedHashMap) linkedHashMap, (LinkedHashMap<Integer, AiCardClientDataHolder>) c0zhl, (C0ZHL) 51));
            }
            if (!linkedHashMap.isEmpty()) {
                Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
                while (true) {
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
                if (next instanceof InterfaceC1203780hK1) {
                    obj = next;
                }
                InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) obj;
                if (interfaceC1203780hK1 != null) {
                    interfaceC1203780hK1.LLILII(linkedHashMap);
                }
            }
        }
    }
}

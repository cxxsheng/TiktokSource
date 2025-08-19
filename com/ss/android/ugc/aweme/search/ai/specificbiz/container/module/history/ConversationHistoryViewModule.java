package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import X.C0ZHL;
import X.C1203750hJy;
import X.C857503Go;
import X.C874120YAt;
import X.C898510Z6o;
import X.C899440ZAd;
import X.InterfaceC1203780hK1;
import X.InterfaceC1204300hKr;
import X.InterfaceC884120YfX;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ConversationHistoryViewModule extends BaseModule implements InterfaceC1204300hKr {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 721));

    public final C1203750hJy I0() {
        return (C1203750hJy) this.d.getValue();
    }

    public final C898510Z6o J0() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
        if (interfaceC887880Ylb == null) {
            return null;
        }
        return interfaceC887880Ylb.h();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        NextLiveData<C899440ZAd> nextLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        C1203750hJy c1203750hJyI0 = I0();
        if (c1203750hJyI0 != null && (nextLiveData = c1203750hJyI0.c) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C857503Go(new ALambdaS499S0200000_26(this, moduleContext, 58)));
        }
    }

    @Override // X.InterfaceC1204300hKr
    public final void J(String searchId) {
        C874120YAt c874120YAt;
        Object next;
        AiCardClientDataHolder aiCardClientDataHolderLLLLLJIL;
        List<FeedStructModel> flatList;
        FeedStructModel feedStructModel;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C898510Z6o c898510Z6oJ0;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        C898510Z6o c898510Z6oJ02;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ2;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ3;
        List<FeedStructModel> flatList2;
        int iIntValue;
        RenderInfoItem renderInfoItem2;
        JsonObject jsonObjectLIZ2;
        JsonElement jsonElement2;
        C898510Z6o c898510Z6oJ03;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ4;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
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
            if (!(next instanceof InterfaceC1203780hK1)) {
                next = null;
            }
            InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) next;
            if (interfaceC1203780hK1 != null && (aiCardClientDataHolderLLLLLJIL = interfaceC1203780hK1.LLLLLJIL(searchId, true)) != null) {
                FeedStructModel feedStructModel2 = aiCardClientDataHolderLLLLLJIL.f;
                if (feedStructModel2 != null) {
                    C898510Z6o c898510Z6oJ04 = J0();
                    if (c898510Z6oJ04 != null && (flatList2 = c898510Z6oJ04.getFlatList()) != null) {
                        Integer indexInFlatList = feedStructModel2.getIndexInFlatList();
                        if (indexInFlatList != null) {
                            iIntValue = indexInFlatList.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        FeedStructModel feedStructModel3 = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList2, iIntValue - 1);
                        if (feedStructModel3 != null && (renderInfoItem2 = feedStructModel3.getRenderInfoItem()) != null && (jsonObjectLIZ2 = renderInfoItem2.LIZ()) != null && (jsonElement2 = jsonObjectLIZ2.get("type")) != null && jsonElement2.getAsInt() == 999663 && (c898510Z6oJ03 = J0()) != null && (flatFeedModelToListHelperLJIIIIZZ4 = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oJ03)) != null) {
                            flatFeedModelToListHelperLJIIIIZZ4.LIZ(feedStructModel3).remove();
                        }
                    }
                    C898510Z6o c898510Z6oJ05 = J0();
                    if (c898510Z6oJ05 != null && (flatFeedModelToListHelperLJIIIIZZ3 = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oJ05)) != null) {
                        flatFeedModelToListHelperLJIIIIZZ3.LIZ(feedStructModel2).remove();
                    }
                }
                FeedStructModel feedStructModel4 = aiCardClientDataHolderLLLLLJIL.h;
                if (feedStructModel4 != null && (c898510Z6oJ02 = J0()) != null && (flatFeedModelToListHelperLJIIIIZZ2 = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oJ02)) != null) {
                    flatFeedModelToListHelperLJIIIIZZ2.LIZ(feedStructModel4).remove();
                }
                C898510Z6o c898510Z6oJ06 = J0();
                if (c898510Z6oJ06 != null && (flatList = c898510Z6oJ06.getFlatList()) != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) flatList)) != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == 999663 && (c898510Z6oJ0 = J0()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oJ0)) != null) {
                    flatFeedModelToListHelperLJIIIIZZ.LIZ(feedStructModel).remove();
                }
            }
        }
    }

    @Override // X.InterfaceC1204300hKr
    public final boolean n0(String searchId) {
        List<FeedStructModel> flatList;
        Object next;
        C874120YAt c874120YAt;
        Object next2;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        Integer type;
        Object data;
        String str;
        SearchAiQueryData searchAiQueryData;
        AiCardClientDataHolder localData;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        C898510Z6o c898510Z6oJ0 = J0();
        Object obj = null;
        if (c898510Z6oJ0 != null && (flatList = c898510Z6oJ0.getFlatList()) != null) {
            Iterator<T> it = flatList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    FeedStructModel feedStructModel = (FeedStructModel) next;
                    BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                    if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 666779) {
                        BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                        if (businessDataItem2 != null) {
                            data = businessDataItem2.getData();
                        } else {
                            data = null;
                        }
                        if ((data instanceof SearchAiQueryData) && (searchAiQueryData = (SearchAiQueryData) data) != null && (localData = searchAiQueryData.getLocalData()) != null) {
                            str = localData.c;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(str, searchId)) {
                            break;
                        }
                    }
                } else {
                    next = null;
                    break;
                }
            }
            FeedStructModel feedStructModel2 = (FeedStructModel) next;
            if (feedStructModel2 != null) {
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                    Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (next2 instanceof InterfaceC891850Ys0) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (next2 instanceof InterfaceC891850Ys0) {
                        obj = next2;
                    }
                    InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
                    if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                        interfaceC884120YfXLJJLIIIJJIZ.LLZLI(feedStructModel2, 0);
                    }
                }
                return true;
            }
        }
        return false;
    }
}

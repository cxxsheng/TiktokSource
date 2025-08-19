package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module;

import X.C0Z4H;
import X.C0Z4L;
import X.C0ZHL;
import X.C1200500hEj;
import X.C1209970hU0;
import X.C874120YAt;
import X.C898510Z6o;
import X.InterfaceC887880Ylb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module.SearchAiEntityDataHandlerModule;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiEntityDataHandlerModule extends BaseModule {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(630));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(629));
    public int f;
    public int g;
    public int h;
    public int i;
    public Boolean j;

    public final List<FeedStructModel> J0() {
        return (List) this.e.getValue();
    }

    public final List<FeedStructModel> K0() {
        return (List) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(final C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.E(new C1209970hU0(this, moduleContext));
            c0z4h.LJLJJL(new C0Z4L(this, moduleContext) { // from class: X.0hTz
                public final C0ZHL a;
                public final /* synthetic */ SearchAiEntityDataHandlerModule b;

                {
                    Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                    this.b = this;
                    this.a = moduleContext;
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
                @Override // X.C0Z4L
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LLLLLZL(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r9, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType r10, java.util.Map<java.lang.String, java.lang.Object> r11) {
                    /*
                        Method dump skipped, instructions count: 279
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1209960hTz.LLLLLZL(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType, java.util.Map):void");
                }
            });
        } else {
            C1200500hEj.LJII("SearchAiEntityDataHM", "networkModule, INetworkModule ins get null!");
        }
    }

    public final void I0(int i) {
        List<FeedStructModel> listJ0;
        List<FeedStructModel> listK0;
        int i2;
        C874120YAt c874120YAt;
        Object next;
        if (i == 1) {
            listK0 = J0();
            listJ0 = K0();
            i2 = 2;
        } else {
            listJ0 = J0();
            listK0 = K0();
            i2 = 1;
        }
        C0ZHL c0zhlB0 = B0();
        C874120YAt c874120YAt2 = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next == null || (next instanceof InterfaceC887880Ylb)) {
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
            if (interfaceC887880Ylb != null) {
                C898510Z6o c898510Z6oH = interfaceC887880Ylb.h();
                if (c898510Z6oH == null) {
                    C1200500hEj.LJIIIIZZ("SearchAiEntityDataHM", "checkTabData, repoFeedModel get null!");
                    return;
                }
                FeedStructModel struct = c898510Z6oH.getStruct();
                if (struct == null) {
                    C1200500hEj.LJIIIIZZ("SearchAiEntityDataHM", "checkTabData, structModel get null!");
                    return;
                }
                FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oH);
                listK0.clear();
                CopyOnWriteArrayList<FeedStructModel> children = struct.getChildren();
                if (children != null) {
                    Iterator<FeedStructModel> it2 = children.iterator();
                    while (it2.hasNext()) {
                        FeedStructModel next2 = it2.next();
                        Intrinsics.checkNotNull(next2);
                        if (L0(this, next2) == i2) {
                            listK0.add(next2);
                            FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = flatFeedModelToListHelperLJIIIIZZ.LIZ(next2);
                            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZJ = false;
                            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
                        }
                    }
                }
                for (FeedStructModel feedStructModel : listJ0) {
                    FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2 = flatFeedModelToListHelperLJIIIIZZ.LIZ(struct);
                    flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2.LIZIZ = false;
                    flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2.LJ(feedStructModel);
                }
                flatFeedModelToListHelperLJIIIIZZ.LIZ(struct).commit();
                C1200500hEj.LIZIZ("SearchAiEntityDataHM", "checkTabData, check " + i2 + " -> " + i);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkTabData, dataRepoModule get null! dataRepoModule: ");
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            c874120YAt2 = c0zhlB02.LIZLLL;
        }
        sb.append(c874120YAt2);
        C1200500hEj.LJIIIIZZ("SearchAiEntityDataHM", StringBuilderCache.release(sb));
    }

    public static int L0(SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule, FeedStructModel feedStructModel) {
        Object data;
        SearchMixFeed searchMixFeed;
        SearchDynamicPatch dynamicPatch;
        Integer num;
        searchAiEntityDataHandlerModule.getClass();
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        Object data2 = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data) != null && (dynamicPatch = searchMixFeed.getDynamicPatch()) != null && (num = dynamicPatch.selectedTab) != null) {
            return num.intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parseTabIdFromStruct, selectedTab parse failed! mixFeed: ");
        BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
        if (businessDataItem2 != null) {
            data2 = businessDataItem2.getData();
        }
        sb.append(data2);
        sb.append(", def: ");
        sb.append(-1);
        C1200500hEj.LJII("SearchAiEntityDataHM", StringBuilderCache.release(sb));
        return -1;
    }
}

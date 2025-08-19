package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.playet;

import X.C0YD0;
import X.C0Z4H;
import X.C0ZHL;
import X.C874120YAt;
import X.C889670YoU;
import X.C893960YvP;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC887880Ylb;
import Y.AContinuationS661S0100000_9;
import Y.AObjectS159S0100000_21;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.ALambdaS72S1000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPlayletRecommendModule extends BaseModule {
    public boolean d;

    public final InterfaceC887880Ylb<Object, FeedModel> J0() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        Object obj = null;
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
        if (next instanceof InterfaceC887880Ylb) {
            obj = next;
        }
        return (InterfaceC887880Ylb) obj;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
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
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 293));
        }
    }

    public static FeedStructModel I0(FeedStructModel feedStructModel, Function1 function1) {
        CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
        int i = 0;
        if (children != null) {
            Iterator<FeedStructModel> it = children.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                FeedStructModel next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                FeedStructModel feedStructModel2 = next;
                Intrinsics.checkNotNull(feedStructModel2);
                if (((Boolean) function1.invoke(feedStructModel2)).booleanValue()) {
                    return feedStructModel2;
                }
                i2 = i3;
            }
            Iterator<FeedStructModel> it2 = children.iterator();
            while (it2.hasNext()) {
                FeedStructModel next2 = it2.next();
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                FeedStructModel feedStructModel3 = next2;
                Intrinsics.checkNotNull(feedStructModel3);
                FeedStructModel feedStructModelI0 = I0(feedStructModel3, function1);
                if (feedStructModelI0 != null) {
                    return feedStructModelI0;
                }
                i = i4;
            }
            return null;
        }
        return null;
    }

    public final void K0(String str, DynamicCardContext cardContext) {
        InterfaceC887880Ylb<Object, FeedModel> interfaceC887880YlbJ0;
        C898510Z6o c898510Z6oH;
        FeedStructModel struct;
        FeedStructModel feedStructModelI0;
        C893960YvP c893960YvP;
        DynamicCardData dynamicCardData;
        String strLJIIIIZZ;
        SearchResultParam searchResultParamLJIIIZ;
        String keyword;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        if (!this.d && str != null && str.length() != 0 && (interfaceC887880YlbJ0 = J0()) != null && (c898510Z6oH = interfaceC887880YlbJ0.h()) != null && (struct = c898510Z6oH.getStruct()) != null) {
            C0YD0 c0yd0LIZ = cardContext.l.LIZ();
            if ((c0yd0LIZ instanceof C0YD0) && c0yd0LIZ != null && (feedStructModelI0 = I0(struct, new ALambdaS72S1000000_21(c0yd0LIZ.LIZ.getCardTypeName(), 5))) != null && (c893960YvP = (C893960YvP) cardContext.LIZ("extra_dynamic_data")) != null && (dynamicCardData = (DynamicCardData) C889670YoU.LIZ(c893960YvP)) != null) {
                String providerDocIdStr = dynamicCardData.getProviderDocIdStr();
                String str2 = "";
                if (providerDocIdStr == null) {
                    providerDocIdStr = "";
                }
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 == null || (strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB0)) == null) {
                    strLJIIIIZZ = "";
                }
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB02)) != null && (keyword = searchResultParamLJIIIZ.getKeyword()) != null) {
                    str2 = keyword;
                }
                ALambdaS244S0300000_21 aLambdaS244S0300000_21 = new ALambdaS244S0300000_21(this, feedStructModelI0, cardContext, 5);
                this.d = true;
                SearchApi.LIZ().getPlayletRecommend(str, providerDocIdStr, strLJIIIIZZ, str2).continueWith(new AContinuationS661S0100000_9(aLambdaS244S0300000_21, 4), Task.UI_THREAD_EXECUTOR);
            }
        }
    }
}

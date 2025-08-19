package com.ss.android.ugc.aweme.feed.model.common;

import X.C1020750cYo;
import X.C1023330ccy;
import X.C1024040ce7;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import com.ss.android.ugc.aweme.feed.preload.exp.FamiliarPreloadV2Experiment;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedCacheProcessor", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarPreloadV2Handler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        BaseFlowFeed baseFlowFeed;
        FamiliarFeedList familiarFeedList;
        List<FamiliarFeed> items;
        String aid;
        if (FamiliarPreloadV2Experiment.LIZ()) {
            FamiliarRefactor.LIZ(FamiliarRefactor.INSTANCE, this, "start filter");
            List<FamiliarFeed> items2 = interfaceC1020340cY9.LIZIZ().getItems();
            if (items2 != null && items2.size() == 1) {
                List<FamiliarFeed> items3 = interfaceC1020340cY9.LIZIZ().getItems();
                if (items3 != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items3)) != null) {
                    Set<String> set = C1024040ce7.LIZ;
                    Aweme aweme = baseFlowFeed.getAweme();
                    if (aweme != null && aweme.isFromFamiliarCache() == 2 && (familiarFeedList = interfaceC1020340cY9.request().LIZ) != null && (items = familiarFeedList.getItems()) != null && (!(items instanceof Collection) || !items.isEmpty())) {
                        Iterator<T> it = items.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            BaseFlowFeed baseFlowFeed2 = (BaseFlowFeed) it.next();
                            if (baseFlowFeed2.getFeedType() == baseFlowFeed.getFeedType()) {
                                FamiliarFeedModelUtils familiarFeedModelUtils = FamiliarFeedModelUtils.INSTANCE;
                                Aweme aweme2 = baseFlowFeed2.getAweme();
                                Aweme aweme3 = baseFlowFeed.getAweme();
                                List<FamiliarFeed> items4 = interfaceC1020340cY9.LIZIZ().getItems();
                                familiarFeedModelUtils.getClass();
                                if (FamiliarFeedModelUtils.LJIIIIZZ(aweme2, aweme3, items4)) {
                                    Aweme aweme4 = baseFlowFeed.getAweme();
                                    if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                                        aid = "";
                                    }
                                    C1023330ccy.LIZLLL(aid);
                                }
                            }
                        }
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}

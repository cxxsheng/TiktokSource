package com.ss.android.ugc.aweme.feed.model.biz;

import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import java.util.Comparator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "瀑布流逻辑,暂不迁移", imports = {}))
/* loaded from: classes17.dex */
public final class StoryFlowSortHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return StoryExpService.INSTANCE.isNewStoryListEnable();
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<FamiliarFeed> items;
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null && !items.isEmpty()) {
            List<? extends FamiliarFeed> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(items, new Comparator() { // from class: com.ss.android.ugc.aweme.feed.model.biz.StoryFlowSortHandler$handle$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((FamiliarFeed) t2).l), Integer.valueOf(((FamiliarFeed) t3).l));
                }
            });
            FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
            if (familiarFeedList2 != null) {
                familiarFeedList2.setItems(listSortedWith);
            }
            Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZ;
            }
            return Unit.INSTANCE;
        }
        Object objLIZ2 = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ2;
        }
        return Unit.INSTANCE;
    }
}

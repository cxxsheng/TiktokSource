package com.ss.android.ugc.aweme.feed.model.coordinator.handler;

import X.C1020750cYo;
import X.C1023310ccw;
import X.C1023340ccz;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import X.InterfaceC1023320ccx;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedFilterMobber;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FTFeedFilterResponseBeforeDataUpdateHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    public final FTFeedFlowCoordinator feedFlowCoordinator;

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    private final void commonFilterFirst(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        filterInvalidFeed(interfaceC1020340cY9);
        filterLoadMore(interfaceC1020340cY9);
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    public FTFeedFilterResponseBeforeDataUpdateHandler(FTFeedFlowCoordinator feedFlowCoordinator) {
        Intrinsics.checkNotNullParameter(feedFlowCoordinator, "feedFlowCoordinator");
        this.feedFlowCoordinator = feedFlowCoordinator;
    }

    private final void filterInvalidFeed(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        List<FamiliarFeed> items;
        String aid;
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (true) {
                String aid2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                arrayList.add(aid2);
            }
            int size = arrayList.size();
            FamiliarFeedModelUtils.INSTANCE.getClass();
            FamiliarFeedModelUtils.LIZIZ(familiarFeedList);
            FamiliarFeedFilterMobber.INSTANCE.getClass();
            FamiliarFeedFilterMobber.LJFF(arrayList, items);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it2 = items.iterator();
            while (it2.hasNext()) {
                Aweme aweme2 = ((BaseFlowFeed) it2.next()).getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                arrayList2.add(aid);
            }
            int size2 = arrayList2.size();
            if (size2 != size) {
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
                String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("idsBeforeFilter: ");
                sb.append(strJoinToString$default);
                sb.append(", countBeforeFilter: ");
                sb.append(size);
                C1023340ccz.LJ(this, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("idsAfterFilter: ");
                sb2.append(strJoinToString$default2);
                sb2.append(", countAfterFilter: ");
                sb2.append(size2);
                C1023340ccz.LJ(this, StringBuilderCache.release(sb2));
            }
        }
    }

    private final void filterLoadMore(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        FamiliarFeedList familiarFeedList;
        List<FamiliarFeed> items;
        String aid;
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 4 && (familiarFeedList = interfaceC1020340cY9.request().LIZ) != null && (items = familiarFeedList.getItems()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (true) {
                String aid2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                arrayList.add(aid2);
            }
            int size = arrayList.size();
            FamiliarFeedModelUtils familiarFeedModelUtils = FamiliarFeedModelUtils.INSTANCE;
            BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModelLIZIZ = interfaceC1020340cY9.LIZIZ();
            ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(interfaceC1020340cY9, (InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>) 374);
            familiarFeedModelUtils.getClass();
            FamiliarFeedModelUtils.LIZ(baseFamiliarModelLIZIZ, items, aLambdaS907S0100000_23);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it2 = items.iterator();
            while (it2.hasNext()) {
                Aweme aweme2 = ((BaseFlowFeed) it2.next()).getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                arrayList2.add(aid);
            }
            int size2 = arrayList2.size();
            if (size2 != size) {
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
                String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("idsBeforeFilter: ");
                sb.append(strJoinToString$default);
                sb.append(", countBeforeFilter: ");
                sb.append(size);
                C1023340ccz.LJ(this, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("idsAfterFilter: ");
                sb2.append(strJoinToString$default2);
                sb2.append(", countAfterFilter: ");
                sb2.append(size2);
                C1023340ccz.LJ(this, StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List mutableList;
        int size;
        ?? EmptyList;
        ?? EmptyList2;
        List<FamiliarFeed> items;
        String aid;
        String aid2;
        List<FamiliarFeed> items2;
        List<FamiliarFeed> items3;
        C1023340ccz.LJFF(this, "handle filter before data update");
        commonFilterFirst(interfaceC1020340cY9);
        FTFeedFlowCoordinator fTFeedFlowCoordinator = this.feedFlowCoordinator;
        int listQueryType = interfaceC1020340cY9.LIZIZ().getListQueryType();
        C1023310ccw c1023310ccw = new C1023310ccw(listQueryType, true, interfaceC1020340cY9.LIZIZ().LJJJJJ(), interfaceC1020340cY9.LIZIZ().getData(), interfaceC1020340cY9.request().LIZ);
        fTFeedFlowCoordinator.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filterResponseBeforeDataUpdate, listQueryType: ");
        sb.append(listQueryType);
        C1023340ccz.LJ(fTFeedFlowCoordinator, StringBuilderCache.release(sb));
        Set<IFTFeedProcessor> setLJ = fTFeedFlowCoordinator.LJ();
        if (setLJ != null) {
            for (IFTFeedProcessor iFTFeedProcessor : setLJ) {
                if (iFTFeedProcessor instanceof InterfaceC1023320ccx) {
                    FamiliarFeedList familiarFeedList = c1023310ccw.LJ;
                    if (familiarFeedList != null && (items3 = familiarFeedList.getItems()) != null) {
                        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items3);
                    } else {
                        mutableList = null;
                    }
                    int size2 = 0;
                    if (mutableList != null) {
                        size = mutableList.size();
                    } else {
                        size = 0;
                    }
                    ((InterfaceC1023320ccx) iFTFeedProcessor).LIZIZ(c1023310ccw);
                    FamiliarFeedList familiarFeedList2 = c1023310ccw.LJ;
                    if (familiarFeedList2 != null && (items2 = familiarFeedList2.getItems()) != null) {
                        size2 = items2.size();
                    }
                    if (size2 != size) {
                        if (mutableList != null) {
                            EmptyList = new ArrayList();
                            Iterator it = mutableList.iterator();
                            while (it.hasNext()) {
                                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                                if (aweme != null && (aid2 = aweme.getAid()) != null) {
                                    EmptyList.add(aid2);
                                }
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(EmptyList, null, null, null, 0, null, null, 63, null);
                        FamiliarFeedList familiarFeedList3 = c1023310ccw.LJ;
                        if (familiarFeedList3 != null && (items = familiarFeedList3.getItems()) != null) {
                            EmptyList2 = new ArrayList();
                            Iterator it2 = items.iterator();
                            while (it2.hasNext()) {
                                Aweme aweme2 = ((BaseFlowFeed) it2.next()).getAweme();
                                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                                    EmptyList2.add(aid);
                                }
                            }
                        } else {
                            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(EmptyList2, null, null, null, 0, null, null, 63, null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("idsBeforeFilter: ");
                        sb2.append(strJoinToString$default);
                        sb2.append(", countBeforeFilter: ");
                        sb2.append(size);
                        C1023340ccz.LJI(iFTFeedProcessor, StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("idsAfterFilter: ");
                        sb3.append(strJoinToString$default2);
                        sb3.append(", countAfterFilter: ");
                        sb3.append(size2);
                        C1023340ccz.LJI(iFTFeedProcessor, StringBuilderCache.release(sb3));
                    } else {
                        C1023340ccz.LJI(iFTFeedProcessor, "no filter");
                    }
                }
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}

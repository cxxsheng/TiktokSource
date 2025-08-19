package com.ss.android.ugc.aweme.feed.model.coordinator.handler;

import X.C1020750cYo;
import X.C1023340ccz;
import X.C1023360cd1;
import X.C3207016c;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FTFeedInsertCustomDataHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    public final FTFeedFlowCoordinator feedFlowCoordinator;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler", f = "FTFeedInsertCustomDataHandler.kt", i = {0, 0}, l = {29, 53}, m = "handle", n = {"this", "chain"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FTFeedInsertCustomDataHandler.this.handle(null, this);
        }
    }

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    public FTFeedInsertCustomDataHandler(FTFeedFlowCoordinator feedFlowCoordinator) {
        Intrinsics.checkNotNullParameter(feedFlowCoordinator, "feedFlowCoordinator");
        this.feedFlowCoordinator = feedFlowCoordinator;
    }

    private final boolean checkCommonCondition(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        boolean z = C3207016c.LIZ;
        if (!C3207016c.LIZ) {
            C1023340ccz.LJ(this, "non video card switch close");
            return false;
        }
        return true;
    }

    private final List<C1023360cd1> filterByPriority(List<C1023360cd1> list) {
        if (list.isEmpty()) {
            return list;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1023360cd1 c1023360cd1 : list) {
            int i = c1023360cd1.LIZIZ;
            C1023360cd1 c1023360cd12 = (C1023360cd1) linkedHashMap.get(Integer.valueOf(i));
            if (c1023360cd12 != null) {
                linkedHashMap.put(Integer.valueOf(i), chooseHighPriorityData(i, c1023360cd12, c1023360cd1));
            } else {
                linkedHashMap.put(Integer.valueOf(i), c1023360cd1);
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.values(), new Comparator() { // from class: com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler$filterByPriority$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1023360cd1) t2).LIZIZ), Integer.valueOf(((C1023360cd1) t3).LIZIZ));
            }
        });
    }

    private final boolean isNonVideo(List<? extends Function1<? super Aweme, Boolean>> list, FamiliarFeed... familiarFeedArr) {
        Aweme aweme;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Function1 function1 = (Function1) it.next();
                if (function1 != null) {
                    for (FamiliarFeed familiarFeed : familiarFeedArr) {
                        if (familiarFeed != null) {
                            aweme = familiarFeed.getAweme();
                        } else {
                            aweme = null;
                        }
                        if (((Boolean) function1.invoke(aweme)).booleanValue()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e0  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList>, com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel<X.InterfaceC1020390cYE>> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler.AnonymousClass1
            if (r0 == 0) goto Le0
            r3 = r14
            com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler$handle$1 r3 = (com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler.AnonymousClass1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Le0
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r7 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 2
            r8 = 1
            if (r0 == 0) goto L34
            if (r0 == r8) goto L28
            if (r0 != r4) goto Le7
            kotlin.ResultKt.throwOnFailure(r7)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r13 = r3.L$1
            X.0cY9 r13 = (X.InterfaceC1020340cY9) r13
            java.lang.Object r6 = r3.L$0
            com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler r6 = (com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L81
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r0 = "handle custom data insert"
            X.C1023340ccz.LJFF(r12, r0)
            boolean r0 = r12.checkCommonCondition(r13)
            if (r0 == 0) goto Lce
            com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator r1 = r12.feedFlowCoordinator
            X.0ccw r6 = new X.0ccw
            java.lang.Object r0 = r13.LIZIZ()
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            int r7 = r0.getListQueryType()
            java.lang.Object r0 = r13.LIZIZ()
            com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel r0 = (com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel) r0
            java.util.List r9 = r0.LJJJJJ()
            java.lang.Object r0 = r13.LIZIZ()
            X.0G80 r0 = (X.C0G80) r0
            java.lang.Object r10 = r0.getData()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r10 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r10
            java.lang.Object r0 = r13.request()
            X.0cYo r0 = (X.C1020750cYo) r0
            DATA r11 = r0.LIZ
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r11 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r11
            r6.<init>(r7, r8, r9, r10, r11)
            r3.L$0 = r12
            r3.L$1 = r13
            r3.label = r8
            java.lang.Object r7 = r1.LJFF(r6, r3)
            if (r7 != r2) goto L80
            return r2
        L80:
            r6 = r12
        L81:
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r0 = r7.getFirst()
            java.util.List r0 = (java.util.List) r0
            java.util.List r5 = r6.filterByPriority(r0)
            int r8 = X.C087700Em.LIZ
            int r0 = r5.size()
            if (r0 <= r8) goto Lb9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "insert data fail:size = "
            r1.append(r0)
            int r0 = r5.size()
            r1.append(r0)
            java.lang.String r0 = ", maxNumberShowNonVideo = "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1023340ccz.LJ(r6, r0)
            r0 = 0
            java.util.List r5 = r5.subList(r0, r8)
        Lb9:
            java.lang.Object r0 = r13.LIZIZ()
            X.0G80 r0 = (X.C0G80) r0
            java.lang.Object r1 = r0.getData()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r1 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r1
            java.lang.Object r0 = r7.getSecond()
            java.util.List r0 = (java.util.List) r0
            r6.insertData(r1, r5, r0)
        Lce:
            java.lang.Object r1 = r13.request()
            r0 = 0
            r3.L$0 = r0
            r3.L$1 = r0
            r3.label = r4
            java.lang.Object r0 = r13.LIZ(r1, r3)
            if (r0 != r2) goto L25
            return r2
        Le0:
            com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler$handle$1 r3 = new com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler$handle$1
            r3.<init>(r14)
            goto L12
        Le7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedInsertCustomDataHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isContinuousInsert(List<FamiliarFeed> list, int i, List<? extends Function1<? super Aweme, Boolean>> list2) {
        return isNonVideo(list2, CollectionsKt___CollectionsKt.getOrNull(list, i - 1), CollectionsKt___CollectionsKt.getOrNull(list, i), CollectionsKt___CollectionsKt.getOrNull(list, i + 1));
    }

    private final C1023360cd1 chooseHighPriorityData(int i, C1023360cd1 c1023360cd1, C1023360cd1 c1023360cd12) {
        C1023360cd1 c1023360cd13;
        if (c1023360cd1.LIZ.getValue() < c1023360cd12.LIZ.getValue()) {
            c1023360cd13 = c1023360cd1;
        } else {
            c1023360cd13 = c1023360cd12;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insert data fail: two insert data has same index, index = ");
        sb.append(i);
        sb.append(", fristData: ");
        sb.append(c1023360cd1.LIZ);
        sb.append(", secondData: ");
        sb.append(c1023360cd12.LIZ);
        sb.append(", choose: ");
        sb.append(c1023360cd13.LIZ);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        return c1023360cd13;
    }

    private final void insertData(FamiliarFeedList familiarFeedList, List<C1023360cd1> list, List<? extends Function1<? super Aweme, Boolean>> list2) {
        if (familiarFeedList != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List<FamiliarFeed> items = familiarFeedList.getItems();
            if (items == null) {
                items = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(items);
            for (C1023360cd1 c1023360cd1 : list) {
                int i = c1023360cd1.LIZIZ;
                boolean zIsContinuousInsert = isContinuousInsert(arrayList, i, list2);
                if (i >= 0 && !zIsContinuousInsert) {
                    arrayList.add(RangesKt___RangesKt.coerceAtMost(i, arrayList.size()), c1023360cd1.LIZJ);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("insert data fail: ContinuousInsert, index = ");
                    sb.append(i);
                    sb.append(", data = ");
                    sb.append(c1023360cd1.LIZ);
                    C1023340ccz.LJ(this, StringBuilderCache.release(sb));
                }
            }
            familiarFeedList.setItems(arrayList);
        }
    }
}

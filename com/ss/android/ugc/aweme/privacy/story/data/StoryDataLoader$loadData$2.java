package com.ss.android.ugc.aweme.privacy.story.data;

import X.C097Q;
import X.C097R;
import Y.AComparatorS791S0100000_4;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.privacy.model.DataSource;
import com.ss.android.ugc.aweme.privacy.model.SortSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.story.data.StoryDataLoader$loadData$2", f = "StoryDataLoader.kt", i = {0, 0, 0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "invokeSuspend", n = {"users", "topUsers", "bottomUsers", "selectUsers", "unSelectUsers"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes45.dex */
public final class StoryDataLoader$loadData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<C097Q>, ? extends Map<String, Boolean>>>, Object> {
    public final /* synthetic */ List<DataSource> $dataSources;
    public final /* synthetic */ boolean $defaultSelectState;
    public final /* synthetic */ List<String> $filterUserIds;
    public final /* synthetic */ List<C097Q> $friendsItems;
    public final /* synthetic */ Map<String, Boolean> $mSelectInfo;
    public final /* synthetic */ Function0<Unit> $onDataLoadFinished;
    public final /* synthetic */ List<SortSource> $sortSources;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ C097R this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StoryDataLoader$loadData$2(C097R c097r, List<? extends SortSource> list, Function0<Unit> function0, List<C097Q> list2, Map<String, Boolean> map, List<? extends DataSource> list3, List<String> list4, boolean z, Continuation<? super StoryDataLoader$loadData$2> continuation) {
        super(2, continuation);
        this.this$0 = c097r;
        this.$sortSources = list;
        this.$onDataLoadFinished = function0;
        this.$friendsItems = list2;
        this.$mSelectInfo = map;
        this.$dataSources = list3;
        this.$filterUserIds = list4;
        this.$defaultSelectState = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StoryDataLoader$loadData$2 storyDataLoader$loadData$2 = new StoryDataLoader$loadData$2(this.this$0, this.$sortSources, this.$onDataLoadFinished, this.$friendsItems, this.$mSelectInfo, this.$dataSources, this.$filterUserIds, this.$defaultSelectState, continuation);
        storyDataLoader$loadData$2.L$0 = obj;
        return storyDataLoader$loadData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<C097Q>, ? extends Map<String, Boolean>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List arrayList;
        List arrayList2;
        List arrayList3;
        List arrayList4;
        List arrayList5;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                arrayList5 = (List) this.L$4;
                arrayList4 = (List) this.L$3;
                arrayList3 = (List) this.L$2;
                arrayList2 = (List) this.L$1;
                arrayList = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            arrayList = new ArrayList();
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new StoryDataLoader$loadData$2$getFriends$1(this.$dataSources, arrayList, this.$filterUserIds, null), 2, null);
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            arrayList4 = new ArrayList();
            arrayList5 = new ArrayList();
            C097R c097r = this.this$0;
            List<SortSource> list = this.$sortSources;
            c097r.getClass();
            Deferred[] deferredArr = {deferredAsync$default, BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new StoryDataLoader$handleSortInfo$1(list, c097r, arrayList2, arrayList3, arrayList4, arrayList5, null), 2, null)};
            this.L$0 = arrayList;
            this.L$1 = arrayList2;
            this.L$2 = arrayList3;
            this.L$3 = arrayList4;
            this.L$4 = arrayList5;
            this.label = 1;
            if (AwaitKt.awaitAll(deferredArr, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Function0<Unit> function0 = this.$onDataLoadFinished;
        if (function0 != null) {
            function0.invoke();
        }
        List<C097Q> list2 = this.$friendsItems;
        this.this$0.getClass();
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = 0;
        for (Object obj2 : arrayList) {
            int i2 = size + 1;
            if (size < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            IMUser iMUser = (IMUser) obj2;
            if (CollectionsKt___CollectionsKt.contains(arrayList2, iMUser.getUid())) {
                size = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) arrayList2, iMUser.getUid()) - arrayList2.size();
            } else if (CollectionsKt___CollectionsKt.contains(arrayList3, iMUser.getUid())) {
                size = arrayList.size() + arrayList3.size() + CollectionsKt___CollectionsKt.indexOf((List<? extends String>) arrayList3, iMUser.getUid()) + 1;
            }
            arrayList6.add(TuplesKt.to(iMUser, Integer.valueOf(size)));
            size = i2;
        }
        final Map map = MapsKt__MapsKt.toMap(arrayList6);
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS791S0100000_4(new Function2<IMUser, IMUser, Integer>() { // from class: com.ss.android.ugc.aweme.privacy.story.data.StoryDataLoader$sortInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Integer invoke(IMUser iMUser2, IMUser iMUser3) {
                int iIntValue;
                IMUser iMUser4 = iMUser3;
                Integer num = map.get(iMUser2);
                int iIntValue2 = 0;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num2 = map.get(iMUser4);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                return Integer.valueOf(Intrinsics.compare(iIntValue, iIntValue2));
            }
        }, 4));
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList7.add(new C097Q((IMUser) it.next()));
        }
        list2.addAll(arrayList7);
        List<C097Q> list3 = this.$friendsItems;
        Map<String, Boolean> map2 = this.$mSelectInfo;
        boolean z = this.$defaultSelectState;
        for (C097Q c097q : list3) {
            String uid = c097q.LIZ.getUid();
            if (uid != null) {
                if (CollectionsKt___CollectionsKt.contains(arrayList4, c097q.LIZ.getUid())) {
                    map2.put(uid, Boxing.boxBoolean(true));
                } else if (CollectionsKt___CollectionsKt.contains(arrayList5, c097q.LIZ.getUid())) {
                    map2.put(uid, Boxing.boxBoolean(false));
                } else {
                    map2.put(uid, Boxing.boxBoolean(z));
                }
            }
        }
        return TuplesKt.to(this.$friendsItems, this.$mSelectInfo);
    }
}

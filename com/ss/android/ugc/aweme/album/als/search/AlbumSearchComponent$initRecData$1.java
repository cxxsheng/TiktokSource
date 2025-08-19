package com.ss.android.ugc.aweme.album.als.search;

import X.C0QUG;
import X.C505060Jkb;
import X.C526060KdN;
import X.C526220Kdd;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ilasdk.jni.Face;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.property.AlbumSearchConfig;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$initRecData$1", f = "AlbumSearchComponent.kt", i = {}, l = {456, 549}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class AlbumSearchComponent$initRecData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AlbumSearchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchComponent$initRecData$1(AlbumSearchComponent albumSearchComponent, Continuation<? super AlbumSearchComponent$initRecData$1> continuation) {
        super(2, continuation);
        this.this$0 = albumSearchComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AlbumSearchComponent$initRecData$1 albumSearchComponent$initRecData$1 = new AlbumSearchComponent$initRecData$1(this.this$0, continuation);
        albumSearchComponent$initRecData$1.L$0 = obj;
        return albumSearchComponent$initRecData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$initRecData$1$6", f = "AlbumSearchComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$initRecData$1$6, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ArrayList<C0QUG> $finalResult;
        public final /* synthetic */ HashMap<String, List<MyMediaModel>> $resultMap;
        public int label;
        public final /* synthetic */ AlbumSearchComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(AlbumSearchComponent albumSearchComponent, ArrayList<C0QUG> arrayList, HashMap<String, List<MyMediaModel>> map, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.this$0 = albumSearchComponent;
            this.$finalResult = arrayList;
            this.$resultMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.this$0, this.$finalResult, this.$resultMap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.D0();
                this.this$0.setState(new ALambdaS489S0200000_16((ArrayList) this.$finalResult, (ArrayList<C0QUG>) this.$resultMap, (HashMap<String, List<MyMediaModel>>) 20));
                if (!this.this$0.v) {
                    this.this$0.postState(new ALambdaS489S0200000_16((ArrayList) this.$finalResult, (ArrayList<C0QUG>) this.$resultMap, (HashMap<String, List<MyMediaModel>>) 21));
                    this.this$0.v = true;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData<C526060KdN> mutableLiveData;
        C526060KdN value;
        Map<String, C526220Kdd> map;
        String searchPageShowTagTitle;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objAwaitAll);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitAll);
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Deferred[] deferredArr = {BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AlbumSearchComponent$initRecData$1$face$1(this.this$0, null), 2, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AlbumSearchComponent$initRecData$1$time$1(this.this$0, null), 2, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AlbumSearchComponent$initRecData$1$location$1(this.this$0, null), 2, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AlbumSearchComponent$initRecData$1$tag$1(this.this$0, null), 2, null)};
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(deferredArr, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) objAwaitAll;
        int iLIZIZ = AlbumSearchConfig.LIZ().LIZIZ();
        int iLIZ = AlbumSearchConfig.LIZ().LIZ();
        Iterable iterable = (Iterable) list.get(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it.next()).LIZIZ);
            if (objFirstOrNull != null) {
                arrayList.add(objFirstOrNull);
            }
        }
        C0QUG c0qug = new C0QUG("人物", CollectionsKt___CollectionsKt.take(arrayList, iLIZ), 1);
        ArrayList<String> arrayList2 = c0qug.LJ;
        Iterable iterable2 = (Iterable) list.get(0);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable2, 10));
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            Object objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it2.next()).LJ);
            if (objFirstOrNull2 == null) {
                objFirstOrNull2 = "";
            }
            arrayList3.add(objFirstOrNull2);
        }
        arrayList2.addAll(CollectionsKt___CollectionsKt.take(arrayList3, iLIZ));
        ArrayList<Face> arrayList4 = c0qug.LIZLLL;
        Iterable iterable3 = (Iterable) list.get(0);
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable3, 10));
        Iterator it3 = iterable3.iterator();
        while (it3.hasNext()) {
            Object objFirstOrNull3 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it3.next()).LIZLLL);
            if (objFirstOrNull3 == null) {
                objFirstOrNull3 = new Face();
            }
            arrayList5.add(objFirstOrNull3);
        }
        arrayList4.addAll(CollectionsKt___CollectionsKt.take(arrayList5, iLIZ));
        Iterable iterable4 = (Iterable) list.get(1);
        ArrayList arrayList6 = new ArrayList();
        Iterator it4 = iterable4.iterator();
        while (it4.hasNext()) {
            Object objFirstOrNull4 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it4.next()).LIZIZ);
            if (objFirstOrNull4 != null) {
                arrayList6.add(objFirstOrNull4);
            }
        }
        C0QUG c0qug2 = new C0QUG("时间", CollectionsKt___CollectionsKt.take(arrayList6, iLIZ), 0);
        AlbumSearchComponent albumSearchComponent = this.this$0;
        ArrayList<String> arrayList7 = c0qug2.LJ;
        Iterable iterable5 = (Iterable) list.get(1);
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable5, 10));
        Iterator it5 = iterable5.iterator();
        while (it5.hasNext()) {
            Object objFirstOrNull5 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it5.next()).LJ);
            if (objFirstOrNull5 == null) {
                objFirstOrNull5 = "";
            }
            arrayList8.add(objFirstOrNull5);
        }
        arrayList7.addAll(CollectionsKt___CollectionsKt.take(arrayList8, iLIZ));
        ArrayList<MyMediaModel> arrayList9 = c0qug2.LJFF;
        Iterable iterable6 = (Iterable) list.get(1);
        ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable6, 10));
        Iterator it6 = iterable6.iterator();
        while (it6.hasNext()) {
            Object objFirstOrNull6 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it6.next()).LJFF);
            if (objFirstOrNull6 == null) {
                objFirstOrNull6 = albumSearchComponent.C;
            }
            arrayList10.add(objFirstOrNull6);
        }
        arrayList9.addAll(CollectionsKt___CollectionsKt.take(arrayList10, iLIZ));
        Iterable iterable7 = (Iterable) list.get(2);
        ArrayList arrayList11 = new ArrayList();
        Iterator it7 = iterable7.iterator();
        while (it7.hasNext()) {
            Object objFirstOrNull7 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it7.next()).LIZIZ);
            if (objFirstOrNull7 != null) {
                arrayList11.add(objFirstOrNull7);
            }
        }
        C0QUG c0qug3 = new C0QUG("地点", CollectionsKt___CollectionsKt.take(arrayList11, iLIZ), 0);
        AlbumSearchComponent albumSearchComponent2 = this.this$0;
        ArrayList<String> arrayList12 = c0qug3.LJ;
        Iterable iterable8 = (Iterable) list.get(2);
        ArrayList arrayList13 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable8, 10));
        Iterator it8 = iterable8.iterator();
        while (it8.hasNext()) {
            Object objFirstOrNull8 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it8.next()).LJ);
            if (objFirstOrNull8 == null) {
                objFirstOrNull8 = "";
            }
            arrayList13.add(objFirstOrNull8);
        }
        arrayList12.addAll(CollectionsKt___CollectionsKt.take(arrayList13, iLIZ));
        ArrayList<MyMediaModel> arrayList14 = c0qug3.LJFF;
        Iterable iterable9 = (Iterable) list.get(2);
        ArrayList arrayList15 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable9, 10));
        Iterator it9 = iterable9.iterator();
        while (it9.hasNext()) {
            Object objFirstOrNull9 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it9.next()).LJFF);
            if (objFirstOrNull9 == null) {
                objFirstOrNull9 = albumSearchComponent2.C;
            }
            arrayList15.add(objFirstOrNull9);
        }
        arrayList14.addAll(CollectionsKt___CollectionsKt.take(arrayList15, iLIZ));
        Iterable iterable10 = (Iterable) list.get(3);
        ArrayList arrayList16 = new ArrayList();
        Iterator it10 = iterable10.iterator();
        while (it10.hasNext()) {
            Object objFirstOrNull10 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it10.next()).LIZIZ);
            if (objFirstOrNull10 != null) {
                arrayList16.add(objFirstOrNull10);
            }
        }
        C0QUG c0qug4 = new C0QUG("分类", CollectionsKt___CollectionsKt.take(arrayList16, iLIZ), 0);
        AlbumSearchComponent albumSearchComponent3 = this.this$0;
        ArrayList<String> arrayList17 = c0qug4.LJ;
        Iterable iterable11 = (Iterable) list.get(3);
        ArrayList arrayList18 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable11, 10));
        Iterator it11 = iterable11.iterator();
        while (it11.hasNext()) {
            Object objFirstOrNull11 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it11.next()).LJ);
            if (objFirstOrNull11 == null) {
                objFirstOrNull11 = "";
            }
            arrayList18.add(objFirstOrNull11);
        }
        arrayList17.addAll(CollectionsKt___CollectionsKt.take(arrayList18, iLIZ));
        ArrayList<MyMediaModel> arrayList19 = c0qug4.LJFF;
        Iterable iterable12 = (Iterable) list.get(3);
        ArrayList arrayList20 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable12, 10));
        Iterator it12 = iterable12.iterator();
        while (it12.hasNext()) {
            Object objFirstOrNull12 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C0QUG) it12.next()).LJFF);
            if (objFirstOrNull12 == null) {
                objFirstOrNull12 = albumSearchComponent3.C;
            }
            arrayList20.add(objFirstOrNull12);
        }
        arrayList19.addAll(CollectionsKt___CollectionsKt.take(arrayList20, iLIZ));
        HashMap map2 = new HashMap(5);
        HashMap map3 = new HashMap(5);
        ALambdaS31S0001000_16 aLambdaS31S0001000_16 = new ALambdaS31S0001000_16(iLIZIZ, 5);
        AlbumSearchTagModel albumSearchTagModel = this.this$0.z0().g5;
        ChooseMediaViewModel chooseMediaViewModelA0 = this.this$0.A0();
        if (chooseMediaViewModelA0 != null && (mutableLiveData = chooseMediaViewModelA0.p) != null && (value = mutableLiveData.getValue()) != null && (map = value.LIZLLL) != null && !map.isEmpty() && AlbumSearchTagModelKt.LIZ(albumSearchTagModel) && albumSearchTagModel != null && Intrinsics.areEqual(albumSearchTagModel.getSearchPageShowTag(), Boxing.boxBoolean(true)) && C505060Jkb.LIZ(map)) {
            AlbumSearchTagModel albumSearchTagModel2 = this.this$0.z0().g5;
            if (albumSearchTagModel2 == null || (searchPageShowTagTitle = albumSearchTagModel2.getSearchPageShowTagTitle()) == null) {
                searchPageShowTagTitle = "相关搜索";
            }
            Set<Map.Entry<String, C526220Kdd>> setEntrySet = map.entrySet();
            ArrayList arrayList21 = new ArrayList();
            for (Object obj2 : setEntrySet) {
                if (!Intrinsics.areEqual(((Map.Entry) obj2).getKey(), "全部")) {
                    arrayList21.add(obj2);
                }
            }
            ArrayList arrayList22 = new ArrayList();
            Iterator it13 = arrayList21.iterator();
            while (it13.hasNext()) {
                Map.Entry entry = (Map.Entry) it13.next();
                Object objFirstOrNull13 = ((C526220Kdd) entry.getValue()).LIZIZ;
                if (objFirstOrNull13 != null || (objFirstOrNull13 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C526220Kdd) entry.getValue()).LIZJ)) != null) {
                    arrayList22.add(objFirstOrNull13);
                }
            }
            C0QUG c0qug5 = new C0QUG(searchPageShowTagTitle, CollectionsKt___CollectionsKt.take(arrayList22, iLIZ), 2);
            ArrayList<String> arrayList23 = c0qug5.LJ;
            Set<String> setKeySet = map.keySet();
            ArrayList arrayList24 = new ArrayList();
            for (Object obj3 : setKeySet) {
                if (!Intrinsics.areEqual(obj3, "全部")) {
                    arrayList24.add(obj3);
                }
            }
            arrayList23.addAll(arrayList24);
            ArrayList<MyMediaModel> arrayList25 = c0qug5.LJFF;
            Set<Map.Entry<String, C526220Kdd>> setEntrySet2 = map.entrySet();
            ArrayList arrayList26 = new ArrayList();
            for (Object obj4 : setEntrySet2) {
                if (!Intrinsics.areEqual(((Map.Entry) obj4).getKey(), "全部")) {
                    arrayList26.add(obj4);
                }
            }
            ArrayList arrayList27 = new ArrayList();
            Iterator it14 = arrayList26.iterator();
            while (it14.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it14.next();
                Object objFirstOrNull14 = ((C526220Kdd) entry2.getValue()).LIZIZ;
                if (objFirstOrNull14 != null || (objFirstOrNull14 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C526220Kdd) entry2.getValue()).LIZJ)) != null) {
                    arrayList27.add(objFirstOrNull14);
                }
            }
            arrayList25.addAll(arrayList27);
            if (((Boolean) aLambdaS31S0001000_16.invoke(c0qug5)).booleanValue()) {
                map3.put("outer_tag", c0qug5);
            }
        }
        if (((Boolean) aLambdaS31S0001000_16.invoke(c0qug)).booleanValue()) {
            map3.put("people", c0qug);
            for (C0QUG c0qug6 : (Iterable) list.get(0)) {
                map2.put(c0qug6.LIZ, c0qug6.LIZIZ);
            }
        }
        if (((Boolean) aLambdaS31S0001000_16.invoke(c0qug4)).booleanValue()) {
            map3.put("category", c0qug4);
            for (C0QUG c0qug7 : (Iterable) list.get(3)) {
                map2.put(c0qug7.LIZ, c0qug7.LIZIZ);
            }
        }
        if (((Boolean) aLambdaS31S0001000_16.invoke(c0qug3)).booleanValue()) {
            map3.put("location", c0qug3);
            for (C0QUG c0qug8 : (Iterable) list.get(2)) {
                map2.put(c0qug8.LIZ, c0qug8.LIZIZ);
            }
        }
        if (((Boolean) aLambdaS31S0001000_16.invoke(c0qug2)).booleanValue()) {
            map3.put("time", c0qug2);
            for (C0QUG c0qug9 : (Iterable) list.get(1)) {
                map2.put(c0qug9.LIZ, c0qug9.LIZIZ);
            }
        }
        ArrayList arrayList28 = new ArrayList(5);
        String[] strArrLJII = AlbumSearchConfig.LIZ().LJII();
        if (strArrLJII == null) {
            strArrLJII = AlbumSearchConfig.LIZJ;
        }
        for (String str : strArrLJII) {
            Object obj5 = map3.get(str);
            if (obj5 != null) {
                arrayList28.add(obj5);
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.this$0, arrayList28, map2, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass6, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}

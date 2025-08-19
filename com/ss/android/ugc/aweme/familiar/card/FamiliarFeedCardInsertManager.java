package com.ss.android.ugc.aweme.familiar.card;

import X.C087R;
import X.C1023830cdm;
import X.C1682310tlq;
import X.C1682330tls;
import X.C1682350tlu;
import X.C1682370tlw;
import X.C1682380tlx;
import X.C1682400tlz;
import X.C1682410tm0;
import X.C1682420tm1;
import X.InterfaceC1659530tB6;
import X.InterfaceC1682360tlv;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sticker.IStickerService;
import com.ss.android.ugc.aweme.sticker.StickerServiceImpl;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FamiliarFeedCardInsertManager {
    public static final FamiliarFeedCardInsertManager LIZ = new FamiliarFeedCardInsertManager();
    public static final Map<String, InterfaceC1682360tlv> LIZIZ;
    public static final Map<Integer, String> LIZJ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZIZ = linkedHashMap;
        LIZJ = new LinkedHashMap();
        linkedHashMap.put(BusinessIdModel.CONTACTS_BIG_CARD.getBusinessId(), new C1682420tm1());
        linkedHashMap.put(BusinessIdModel.RECOMMEND_USER_BIG_CARD_V2.getBusinessId(), new C1682370tlw());
        linkedHashMap.put(BusinessIdModel.IM_GREET_MIX_CARD.getBusinessId(), new C1682380tlx());
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog.i("FamiliarFeedCardInsertManager", msg);
    }

    public static int LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<Integer, String> map = LIZJ;
        int i = 0;
        if (!map.isEmpty()) {
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Map.Entry) it.next()).getValue(), key)) {
                    i++;
                }
            }
        }
        return i;
    }

    public static void LIZJ(final List awemeList, final boolean z, final InterfaceC1659530tB6 feedContext) {
        final int iLIZ;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList, 10));
        Iterator it = awemeList.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            FamiliarFeed familiarFeed = new FamiliarFeed();
            familiarFeed.setAweme(aweme);
            arrayList.add(familiarFeed);
        }
        if (!C1682400tlz.LIZ.LJIIIIZZ(arrayList)) {
            LIZIZ("FamiliarFeedNonVideoContentControlManager.getInsertPair: 不满足朋友页非视频插入条件，return");
            return;
        }
        IStickerService iStickerServiceLJFF = StickerServiceImpl.LJFF();
        if (iStickerServiceLJFF.LIZLLL() && iStickerServiceLJFF.LIZIZ() && iStickerServiceLJFF.LIZ()) {
            LIZIZ("FamiliarFeedNonVideoContentControlManager.getInsertPair: 插入高优先级促投稿卡片，return");
            return;
        }
        if (C1023830cdm.LIZ()) {
            iLIZ = C1682410tm0.LIZ() + LIZJ.size();
            if (iLIZ < 1) {
                LIZIZ("not need insert");
                return;
            }
        } else {
            iLIZ = 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarFeedNonVideoContentControlManager.getInsertPair: 插入开始前, maxShowCount=");
        sb.append(iLIZ);
        LIZIZ(StringBuilderCache.release(sb));
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final C1682350tlu c1682350tlu = new C1682350tlu(iLIZ, linkedHashMap);
        Map<String, InterfaceC1682360tlv> map = LIZIZ;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((InterfaceC1682360tlv) entry.getValue()).LIZIZ()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
        Iterator it2 = linkedHashMap2.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(((InterfaceC1682360tlv) ((Map.Entry) it2.next()).getValue()).LIZ(c1682350tlu, feedContext));
        }
        List list = CollectionsKt___CollectionsKt.toList(arrayList2);
        Map<String, InterfaceC1682360tlv> map2 = LIZIZ;
        final LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : ((LinkedHashMap) map2).entrySet()) {
            if (!((InterfaceC1682360tlv) entry2.getValue()).LIZIZ()) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager$getPkObserver$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<C1682330tls> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C1682350tlu c1682350tlu2 = c1682350tlu;
                int i = c1682350tlu2.LIZIZ - c1682350tlu2.LIZ;
                if (i <= 0) {
                    IMLog.i("无需插入，已满");
                    emitter.onComplete();
                    return;
                }
                Map<String, InterfaceC1682360tlv> map3 = linkedHashMap3;
                InterfaceC1659530tB6 interfaceC1659530tB6 = feedContext;
                ArrayList arrayList3 = new ArrayList(map3.size());
                Iterator<Map.Entry<String, InterfaceC1682360tlv>> it3 = map3.entrySet().iterator();
                while (it3.hasNext()) {
                    arrayList3.add(it3.next().getValue().LIZ(c1682350tlu2, interfaceC1659530tB6));
                }
                final List list2 = CollectionsKt___CollectionsKt.toList(arrayList3);
                Observable.zip(list2, new AFunctionS465S0100000_33(new Function1<Object[], List<? extends C1682330tls>>() { // from class: com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager$getPkObserver$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<? extends C1682330tls> invoke(Object[] objArr) {
                        Object[] list3 = objArr;
                        Intrinsics.checkNotNullParameter(list3, "list");
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj : list3) {
                            if (obj instanceof C1682330tls) {
                                arrayList4.add(obj);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it4 = arrayList4.iterator();
                        while (it4.hasNext()) {
                            Object next = it4.next();
                            if (!((C1682330tls) next).LIZ.isEmpty()) {
                                arrayList5.add(next);
                            }
                        }
                        List<? extends C1682330tls> list4 = CollectionsKt___CollectionsKt.toList(arrayList5);
                        IMLog.i("有效数据：" + list4.size() + ", 传入数据: " + list2.size());
                        return list4;
                    }
                }, 10)).doFinally(new Action() { // from class: X.0tm8
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        IMLog.i("low pipe do Finally");
                    }
                }).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS133S0101000_33(emitter, (ObservableEmitter<C1682330tls>) i, 11), 33), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(emitter, (ObservableEmitter<C1682330tls>) 211), 33), new Action() { // from class: X.024w
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        IMLog.i("insert onComplete");
                        emitter.onComplete();
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        IMLog.i("try insert start");
        Observable observableConcatWith = Observable.concat(list).concatWith(observableCreate);
        final ALambdaS133S0101000_33 aLambdaS133S0101000_33 = new ALambdaS133S0101000_33(linkedHashMap, (Map<Integer, C1682310tlq>) iLIZ, 12);
        observableConcatWith.takeUntil(new Predicate(aLambdaS133S0101000_33) { // from class: X.0tm4
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS133S0101000_33, "function");
                this.a = aLambdaS133S0101000_33;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS465S0100000_33(new Function1<C1682330tls, List<? extends Pair<? extends Integer, ? extends C1682310tlq>>>() { // from class: com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager$tryInsertFamiliarCard$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends Pair<? extends Integer, ? extends C1682310tlq>> invoke(C1682330tls c1682330tls) {
                boolean z2;
                boolean z3;
                boolean z4;
                Pair pair;
                C1682330tls it3 = c1682330tls;
                Intrinsics.checkNotNullParameter(it3, "it");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("try insert, businessId: ");
                sb2.append(it3.LIZIZ);
                sb2.append(", size: ");
                sb2.append(it3.LIZ.size());
                sb2.append(", hasInsert: ");
                sb2.append(linkedHashMap.size());
                sb2.append(", needInsert: ");
                sb2.append(iLIZ);
                IMLog.i(StringBuilderCache.release(sb2));
                FamiliarFeedCardInsertManager familiarFeedCardInsertManager = FamiliarFeedCardInsertManager.LIZ;
                List<Aweme> list2 = awemeList;
                boolean z5 = z;
                Map<Integer, C1682310tlq> map3 = linkedHashMap;
                C1682350tlu c1682350tlu2 = c1682350tlu;
                ArrayList arrayList3 = new ArrayList();
                for (C1682310tlq c1682310tlq : it3.LIZ) {
                    int size = 0;
                    if (c1682350tlu2.LIZ >= c1682350tlu2.LIZIZ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        break;
                    }
                    synchronized (FamiliarFeedCardInsertManager.LIZ) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("calculation card is ");
                        sb3.append(c1682310tlq.LIZJ);
                        IMLog.i(StringBuilderCache.release(sb3));
                        if (c1682350tlu2.LIZ >= c1682350tlu2.LIZIZ) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!z3) {
                            InterfaceC1682360tlv interfaceC1682360tlv = (InterfaceC1682360tlv) ((LinkedHashMap) FamiliarFeedCardInsertManager.LIZIZ).get(c1682310tlq.LIZJ);
                            int size2 = map3.size();
                            if (interfaceC1682360tlv == null || !interfaceC1682360tlv.LIZJ()) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (z4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj : list2) {
                                    C1682400tlz.LIZ.getClass();
                                    if (!C1682400tlz.LJIIJ((Aweme) obj)) {
                                        arrayList4.add(obj);
                                    }
                                }
                                int iLJFF = interfaceC1682360tlv.LJFF(size2 + 1, arrayList4, z5);
                                if (iLJFF < 0) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("insertPosition=");
                                    sb4.append(iLJFF);
                                    sb4.append(", 结束循环");
                                    FamiliarFeedCardInsertManager.LIZIZ(StringBuilderCache.release(sb4));
                                } else {
                                    Integer numValueOf = Integer.valueOf(iLJFF);
                                    if (FamiliarFeedCardInsertManager.LIZJ.containsKey(numValueOf)) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("mInsertIndexMap contains insertIndex=");
                                        sb5.append(iLJFF);
                                        sb5.append(", continue");
                                        FamiliarFeedCardInsertManager.LIZIZ(StringBuilderCache.release(sb5));
                                    } else {
                                        if (!r1.isEmpty()) {
                                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                for (Aweme aweme2 : list2) {
                                                    C1682400tlz.LIZ.getClass();
                                                    if (C1682400tlz.LJIIJ(aweme2) && (size = size + 1) < 0) {
                                                        CollectionsKt__CollectionsKt.throwCountOverflow();
                                                    }
                                                }
                                            }
                                            size += map3.size();
                                        }
                                        int i = size + iLJFF;
                                        map3.put(Integer.valueOf(i), c1682310tlq);
                                        FamiliarFeedCardInsertManager.LIZJ.put(Integer.valueOf(iLJFF), interfaceC1682360tlv.getBusinessId());
                                        C1682400tlz c1682400tlz = C1682400tlz.LIZ;
                                        Aweme aweme3 = c1682310tlq.LIZ;
                                        c1682400tlz.getClass();
                                        Intrinsics.checkNotNullParameter(aweme3, "aweme");
                                        Integer numValueOf2 = Integer.valueOf(iLJFF);
                                        Map<Integer, String> map4 = C1682400tlz.LIZIZ;
                                        String strLIZ = C087R.LIZ(aweme3);
                                        if (strLIZ == null) {
                                            strLIZ = "";
                                        }
                                        map4.put(numValueOf2, strLIZ);
                                        c1682350tlu2.LIZ++;
                                        InterfaceC1682360tlv interfaceC1682360tlv2 = (InterfaceC1682360tlv) ((LinkedHashMap) FamiliarFeedCardInsertManager.LIZIZ).get(c1682310tlq.LIZJ);
                                        if (interfaceC1682360tlv2 != null) {
                                            interfaceC1682360tlv2.LJ();
                                        }
                                        pair = new Pair(Integer.valueOf(i), c1682310tlq);
                                    }
                                }
                            }
                        }
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList3.add(pair);
                    }
                }
                return arrayList3;
            }
        }, 10)).doFinally(new Action() { // from class: X.0tm7
            @Override // io.reactivex.functions.Action
            public final void run() {
                IMLog.i("整体流程执行完毕");
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(feedContext, 212), 33), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(271), 33));
    }
}

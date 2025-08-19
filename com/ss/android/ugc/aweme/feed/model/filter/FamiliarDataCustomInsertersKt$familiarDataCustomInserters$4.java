package com.ss.android.ugc.aweme.feed.model.filter;

import X.C087R;
import X.C0G0D;
import X.C1020750cYo;
import X.C1023800cdj;
import X.C1023830cdm;
import X.C1682400tlz;
import X.C1682410tm0;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedCustomInsertDataPriority;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMGreetCardMigrateNewExperiment;
import com.ss.android.ugc.aweme.sticker.IStickerService;
import com.ss.android.ugc.aweme.sticker.StickerServiceImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public /* synthetic */ class FamiliarDataCustomInsertersKt$familiarDataCustomInserters$4 extends FunctionReferenceImpl implements Function2<InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>, Continuation<? super Boolean>, Object>, SuspendFunction {
    public static final FamiliarDataCustomInsertersKt$familiarDataCustomInserters$4 INSTANCE = new FamiliarDataCustomInsertersKt$familiarDataCustomInserters$4();

    public FamiliarDataCustomInsertersKt$familiarDataCustomInserters$4() {
        super(2, FamiliarDataCustomInsertersKt.class, "tryInsertNonVideoCardIntoFamiliarFeed", "tryInsertNonVideoCardIntoFamiliarFeed(Lcom/ss/android/ugc/aweme/handler/TetrisHandler$Chain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Boolean> continuation) {
        Boolean boolBoxBoolean;
        boolean z;
        Integer numValueOf;
        List listEmptyList;
        int iLIZ;
        FamiliarFeed second;
        int size;
        int i;
        int i2 = FamiliarDataCustomInsertersKt.LIZ;
        C1682400tlz c1682400tlz = C1682400tlz.LIZ;
        FamiliarFeedList data = interfaceC1020340cY9.LIZIZ().getData();
        FamiliarFeedList data2 = interfaceC1020340cY9.LIZIZ().getData();
        if (data2 != null) {
            boolBoxBoolean = Boxing.boxBoolean(data2.isHasMore());
        } else {
            boolBoxBoolean = null;
        }
        boolean zLIZLLL = C0G0D.LIZLLL(boolBoxBoolean);
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 1) {
            z = true;
        } else {
            z = false;
        }
        c1682400tlz.getClass();
        if (data != null) {
            if (z) {
                ((LinkedHashMap) C1682400tlz.LIZIZ).clear();
            }
            if (!IMGreetCardMigrateNewExperiment.LIZ()) {
                List<FamiliarFeed> items = data.getItems();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FamiliarFeedNonVideoContentControlManager.getInsertPair: size=");
                if (items != null) {
                    numValueOf = Integer.valueOf(items.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", isHasMore=");
                sb.append(zLIZLLL);
                sb.append(", isRefresh=");
                sb.append(z);
                C1023800cdj.LIZ(StringBuilderCache.release(sb));
                if (items != null && !items.isEmpty()) {
                    if (!c1682400tlz.LJIIIIZZ(items)) {
                        C1023800cdj.LIZ("FamiliarFeedNonVideoContentControlManager.getInsertPair: 不满足朋友页非视频插入条件，return");
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        IStickerService iStickerServiceLJFF = StickerServiceImpl.LJFF();
                        if (iStickerServiceLJFF.LIZLLL() && iStickerServiceLJFF.LIZIZ() && iStickerServiceLJFF.LIZ()) {
                            C1023800cdj.LIZ("FamiliarFeedNonVideoContentControlManager.getInsertPair: 插入高优先级促投稿卡片，return");
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            ArrayList arrayList = new ArrayList();
                            if (C1023830cdm.LIZ()) {
                                iLIZ = C1682410tm0.LIZ() + C1682400tlz.LIZIZ.size();
                            } else {
                                iLIZ = 1;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("FamiliarFeedNonVideoContentControlManager.getInsertPair: 插入开始前，mInsertIndexSet=");
                            sb2.append(C1682400tlz.LIZIZ);
                            sb2.append(", maxShowCount=");
                            sb2.append(iLIZ);
                            C1023800cdj.LIZ(StringBuilderCache.release(sb2));
                            int i3 = 0;
                            while (i3 < iLIZ) {
                                Pair<FTFeedCustomInsertDataPriority, FamiliarFeed> pairLIZLLL = c1682400tlz.LIZLLL(i3);
                                if (pairLIZLLL != null) {
                                    second = pairLIZLLL.getSecond();
                                } else {
                                    second = null;
                                }
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj : items) {
                                    C1682400tlz.LIZ.getClass();
                                    if (!C1682400tlz.LJIIIZ((FamiliarFeed) obj)) {
                                        arrayList2.add(obj);
                                    }
                                }
                                i3++;
                                int iLJI = C1682400tlz.LJI(i3, arrayList2, zLIZLLL);
                                if (second != null && iLJI != -1) {
                                    Integer numValueOf2 = Integer.valueOf(iLJI);
                                    if (C1682400tlz.LIZIZ.containsKey(numValueOf2)) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("FamiliarFeedNonVideoContentControlManager.getInsertPair: mInsertIndexMap contains insertIndex=");
                                        sb3.append(iLJI);
                                        sb3.append(", continue");
                                        C1023800cdj.LIZ(StringBuilderCache.release(sb3));
                                    } else {
                                        if (!r1.isEmpty()) {
                                            if ((items instanceof Collection) && items.isEmpty()) {
                                                i = 0;
                                            } else {
                                                i = 0;
                                                for (FamiliarFeed familiarFeed : items) {
                                                    C1682400tlz.LIZ.getClass();
                                                    if (C1682400tlz.LJIIIZ(familiarFeed) && (i = i + 1) < 0) {
                                                        CollectionsKt__CollectionsKt.throwCountOverflow();
                                                    }
                                                }
                                            }
                                            size = i + arrayList.size();
                                        } else {
                                            size = 0;
                                        }
                                        arrayList.add(new Pair(Integer.valueOf(size + iLJI), second));
                                        Integer numValueOf3 = Integer.valueOf(iLJI);
                                        Map<Integer, String> map = C1682400tlz.LIZIZ;
                                        String strLIZ = C087R.LIZ(second.getAweme());
                                        if (strLIZ == null) {
                                            strLIZ = "";
                                        }
                                        map.put(numValueOf3, strLIZ);
                                    }
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("FamiliarFeedNonVideoContentControlManager.getInsertPair: recommendCardFamiliarFeed=");
                                    sb4.append(second);
                                    sb4.append(", insertIndex=");
                                    sb4.append(iLJI);
                                    sb4.append(", 结束循环");
                                    C1023800cdj.LIZ(StringBuilderCache.release(sb4));
                                    break;
                                }
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("FamiliarFeedNonVideoContentControlManager.getInsertPair: 插入完成，mInsertIndexSet=");
                            sb5.append(C1682400tlz.LIZIZ);
                            C1023800cdj.LIZ(StringBuilderCache.release(sb5));
                            listEmptyList = arrayList;
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList3 = new ArrayList();
                List<FamiliarFeed> items2 = data.getItems();
                if (items2 == null) {
                    items2 = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList3.addAll(items2);
                for (Pair pair : listEmptyList.subList(0, RangesKt___RangesKt.coerceAtMost(listEmptyList.size(), C1682400tlz.LIZJ))) {
                    if (((Number) pair.getFirst()).intValue() >= 0) {
                        C1682400tlz.LIZ.getClass();
                        if (!C1682400tlz.LJIIIZ((FamiliarFeed) CollectionsKt___CollectionsKt.getOrNull(arrayList3, ((Number) pair.getFirst()).intValue() - 1)) && !C1682400tlz.LJIIIZ((FamiliarFeed) CollectionsKt___CollectionsKt.getOrNull(arrayList3, ((Number) pair.getFirst()).intValue())) && !C1682400tlz.LJIIIZ((FamiliarFeed) CollectionsKt___CollectionsKt.getOrNull(arrayList3, ((Number) pair.getFirst()).intValue() + 1))) {
                            arrayList3.add(RangesKt___RangesKt.coerceAtMost(((Number) pair.getFirst()).intValue(), arrayList3.size()), pair.getSecond());
                        }
                    }
                }
                data.setItems(arrayList3);
            }
        }
        return Boxing.boxBoolean(true);
    }
}

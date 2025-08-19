package com.bytedance.android.shopping.mall.feed;

import X.C5643021u;
import X.C588580Mw1;
import android.content.Context;
import android.util.LruCache;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedDataReuseConfig;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeedDataReuseHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class ECMallFeedDataReuseHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(233));
    public static final HashMap<String, LruCache<ECHybridListItemDTO, ECHybridListItemVO>> LIZIZ = new HashMap<>();

    public static ECMallFeedDataReuseConfig LIZ() {
        return (ECMallFeedDataReuseConfig) LIZ.getValue();
    }

    public static void LIZIZ(final String str, final String str2) {
        Integer maxSize;
        List<String> enabledPages;
        if (str != null && str.length() > 0 && 1 != 0 && (maxSize = LIZ().getMaxSize()) != null && maxSize.intValue() > 0) {
            final int iIntValue = maxSize.intValue();
            if (LIZ().getEnabledPages() == null || !(!r0.isEmpty()) || ((enabledPages = LIZ().getEnabledPages()) != null && enabledPages.contains(str))) {
                C5643021u.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.feed.ECMallFeedDataReuseHelper$writeUnexposedDataToDiskCache$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.List] */
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        LruCache<ECHybridListItemDTO, ECHybridListItemVO> lruCacheRemove = ECMallFeedDataReuseHelper.LIZIZ.remove(str);
                        if (lruCacheRemove != null && lruCacheRemove.size() > 0) {
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            Map<ECHybridListItemDTO, ECHybridListItemVO> mapSnapshot = lruCacheRemove.snapshot();
                            Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<ECHybridListItemDTO, ECHybridListItemVO> entry : mapSnapshot.entrySet()) {
                                if (!entry.getValue().G) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashMap.keySet());
                            Lazy lazy = ECMallLogUtil.LIZ;
                            C588580Mw1 c588580Mw1 = C588580Mw1.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ECMallFeedDataReuseHelper#writeUnexposedDataToDiskCache, start, timestamp = ");
                            sb.append(System.currentTimeMillis());
                            sb.append(", size = ");
                            sb.append(((List) objectRef.element).size());
                            ECMallLogUtil.LIZLLL(c588580Mw1, StringBuilderCache.release(sb));
                            if (((List) objectRef.element).size() > 0) {
                                final String str3 = str2;
                                final int i = iIntValue;
                                Single.fromCallable(new Callable() { // from class: X.0Mu1
                                    /* JADX WARN: Type inference failed for: r0v44, types: [T, java.util.List] */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        HomePageDTO homePageDTO;
                                        HomePageBffDTO bff;
                                        ECHybridListDTO feed;
                                        List<ECHybridListSectionDTO> sections;
                                        Object next;
                                        ArrayList<ECHybridListItemDTO> items;
                                        ECHybridListItemDTO next2;
                                        Lazy lazy2 = ECMallFeedDataReuseHelper.LIZ;
                                        String str4 = str3;
                                        Ref.ObjectRef<List<ECHybridListItemDTO>> objectRef2 = objectRef;
                                        int i2 = i;
                                        try {
                                            Context applicationContext = HybridAppInfoService.INSTANCE.getApplicationContext();
                                            if (applicationContext != null) {
                                                String strLIZ = C583750MoE.LIZ(applicationContext, str4);
                                                if (strLIZ.length() != 0 && (homePageDTO = (HomePageDTO) new Gson().fromJson(strLIZ, HomePageDTO.class)) != null && (bff = homePageDTO.getBff()) != null && (feed = bff.getFeed()) != null && (sections = feed.getSections()) != null) {
                                                    Iterator<T> it = sections.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            next = it.next();
                                                            if (Intrinsics.areEqual(((ECHybridListSectionDTO) next).getSectionId(), "favorite_section")) {
                                                                break;
                                                            }
                                                        } else {
                                                            next = null;
                                                            break;
                                                        }
                                                    }
                                                    ECHybridListSectionDTO eCHybridListSectionDTO = (ECHybridListSectionDTO) next;
                                                    if (eCHybridListSectionDTO != null) {
                                                        ArrayList<ECHybridListItemDTO> items2 = eCHybridListSectionDTO.getItems();
                                                        if (items2 != null) {
                                                            Iterator<ECHybridListItemDTO> it2 = items2.iterator();
                                                            while (true) {
                                                                if (it2.hasNext()) {
                                                                    next2 = it2.next();
                                                                    Integer itemType = next2.getItemType();
                                                                    int combinedItemType = ECMallFeedDataReuseHelper.LIZ().getCombinedItemType();
                                                                    if (itemType != null && itemType.intValue() == combinedItemType) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    next2 = null;
                                                                    break;
                                                                }
                                                            }
                                                            ECHybridListItemDTO eCHybridListItemDTO = next2;
                                                            if (eCHybridListItemDTO != null) {
                                                                objectRef2.element.add(1, eCHybridListItemDTO);
                                                            }
                                                        }
                                                        if (objectRef2.element.size() > i2) {
                                                            objectRef2.element = objectRef2.element.subList(0, i2);
                                                        } else if (objectRef2.element.size() < i2 && (items = eCHybridListSectionDTO.getItems()) != null && items.size() > 0) {
                                                            Iterator<ECHybridListItemDTO> it3 = items.iterator();
                                                            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                                                            while (it3.hasNext()) {
                                                                ECHybridListItemDTO next3 = it3.next();
                                                                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                                                ECHybridListItemDTO eCHybridListItemDTO2 = next3;
                                                                if (objectRef2.element.size() >= i2) {
                                                                    break;
                                                                }
                                                                objectRef2.element.add(eCHybridListItemDTO2);
                                                            }
                                                        }
                                                        eCHybridListSectionDTO.setItems(new ArrayList<>(objectRef2.element));
                                                        homePageDTO.setDataReuseStatus(2);
                                                        C583750MoE.LJFF(applicationContext, TuplesKt.to(null, homePageDTO), str4, ECMallFeedDataReuseHelper.LIZ().getSkipTrim());
                                                        Lazy lazy3 = ECMallLogUtil.LIZ;
                                                        ECMallLogUtil.LIZLLL(C588580Mw1.LIZIZ, "ECMallFeedDataReuseHelper#writeUnexposedDataToDiskCache, finished, timestamp = " + System.currentTimeMillis() + ", size = " + objectRef2.element.size());
                                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ECMallFeedDataReuseHelper$writeUnexposedDataToDiskCache$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }
}

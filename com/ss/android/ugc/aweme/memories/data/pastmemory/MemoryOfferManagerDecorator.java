package com.ss.android.ugc.aweme.memories.data.pastmemory;

import X.AbstractC1387470m6I;
import X.C1387700m6f;
import X.C1776050wD2;
import X.C677000QaF;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.ilasdk.jni.StringAssetMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.album.settings.ILAReverseExp;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryVideoMinSlotCount;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoryOfferManagerDecorator extends AbstractC1387470m6I {
    public final AbstractC1387470m6I LIZIZ;
    public final LaunchConfig LIZJ;
    public volatile boolean LIZLLL;
    public final ConcurrentHashMap<MemoryType, Unit> LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public final Lazy LJII;

    @Override // X.AbstractC1387470m6I
    public final boolean LIZIZ() {
        if (this.LIZIZ.LIZIZ()) {
            return true;
        }
        if ((this.LJ.containsKey(MemoryType.LOCAL) && !this.LIZLLL) || !this.LJFF) {
            return true;
        }
        return false;
    }

    public final List<Memory> LJII() {
        if (this.LIZLLL) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        this.LIZLLL = true;
        if (ILAReverseExp.LIZ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ILASDKInitializer.LIZ.LIZIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        List<MemoriesThemeVideoServerInfo> themeVideoInfo = this.LIZJ.getThemeVideoInfo();
        if (themeVideoInfo == null) {
            themeVideoInfo = CollectionsKt__CollectionsKt.emptyList();
        }
        for (MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo : themeVideoInfo) {
            List<String> assetIDs = memoriesThemeVideoServerInfo.getAssetIDs();
            if (assetIDs != null && !assetIDs.isEmpty()) {
                ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                iLASDKImpl.getClass();
                StringVector stringVector = new StringVector();
                stringVector.addAll(assetIDs);
                StringVector stringVectorLJFF = iLASDKImpl.LJFF(stringVector, PastMemoryThemeVideoConfig.LIZ().LJIIIIZZ());
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                StringAssetMap stringAssetMapLJIIIIZZ = iLASDKImpl.LJIIIIZZ(stringVectorLJFF);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = assetIDs.iterator();
                while (it.hasNext()) {
                    Object obj = stringAssetMapLJIIIIZZ.get(it.next());
                    if (obj != null) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Asset asset = (Asset) next;
                    if (asset.getMedia_type_() != AssetMediaType.kAssetTypeVideo || (asset.getDuration_ms_() >= PastMemoryThemeVideoConfig.LIZ().LJIJ() && asset.getDuration_ms_() <= PastMemoryThemeVideoConfig.LIZ().LJIIZILJ())) {
                        ILAAlbumAggregateRepo.LIZ.getClass();
                        if (ILAAlbumAggregateRepo.LIZ(asset)) {
                            arrayList3.add(next);
                        }
                    }
                }
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                StringBuilder sb = new StringBuilder("[buildThemeVideoList] source size:");
                sb.append(assetIDs.size());
                sb.append(" filter similarity size:");
                sb.append(stringVectorLJFF.size());
                sb.append(" final size:");
                sb.append(arrayList3.size());
                sb.append(" similarity filter cost:");
                long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
                sb.append(j);
                sb.append(" checkValid cost:");
                long j2 = jCurrentTimeMillis4 - jCurrentTimeMillis3;
                sb.append(j2);
                C1387700m6f.LJII("MemoryOfferManagerDecorator", sb.toString());
                MemoriesPlayerMob.LJJIIJZLJL(j, arrayList3, memoriesThemeVideoServerInfo, assetIDs.size(), j2);
                if (arrayList3.size() >= ((Number) PastMemoryVideoMinSlotCount.LIZ.getValue()).intValue()) {
                    IMemoriesThemeVideoService iMemoriesThemeVideoServiceThemeVideoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().themeVideoService();
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(C677000QaF.LJ((Asset) it3.next(), 0.0d));
                    }
                    Memory.ThemeVideoMemory themeVideoMemory = new Memory.ThemeVideoMemory(memoriesThemeVideoServerInfo, arrayList4);
                    LocalData localDataQueryExistedThemeVideo = iMemoriesThemeVideoServiceThemeVideoService.queryExistedThemeVideo(memoriesThemeVideoServerInfo);
                    if (localDataQueryExistedThemeVideo != null) {
                        themeVideoMemory.updateCompileResult(localDataQueryExistedThemeVideo);
                    }
                    arrayList.add(themeVideoMemory);
                }
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC1387470m6I
    public final boolean LIZJ(MemoryType memoryType) {
        Intrinsics.checkNotNullParameter(memoryType, "memoryType");
        return this.LIZIZ.LIZJ(memoryType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1387470m6I
    public final void LIZ(List<? extends MemoryType> memoryTypes) {
        Intrinsics.checkNotNullParameter(memoryTypes, "memoryTypes");
        this.LIZIZ.LIZ(memoryTypes);
        Iterator<T> it = memoryTypes.iterator();
        while (it.hasNext()) {
            this.LJ.put(it.next(), Unit.INSTANCE);
        }
    }

    @Override // X.AbstractC1387470m6I
    public final void LJ(List<? extends MemoryType> memoryTypes) {
        Intrinsics.checkNotNullParameter(memoryTypes, "memoryTypes");
        this.LIZIZ.LJ(memoryTypes);
        Iterator<T> it = memoryTypes.iterator();
        while (it.hasNext()) {
            this.LJ.remove(it.next());
        }
        this.LIZLLL = false;
        LaunchConfig launchConfig = this.LIZJ;
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        if (launchConfig.isFromAnchor()) {
            this.LJFF = false;
        }
    }

    @Override // X.AbstractC1387470m6I
    public final Long LJI(MemoryType memoryType) {
        long jLongValue;
        int size;
        Intrinsics.checkNotNullParameter(memoryType, "memoryType");
        Long lLJI = this.LIZIZ.LJI(memoryType);
        if (lLJI != null) {
            jLongValue = lLJI.longValue();
        } else {
            jLongValue = 0;
        }
        MemoryType memoryType2 = MemoryType.LOCAL;
        if (memoryType == memoryType2 && this.LJ.containsKey(memoryType2)) {
            List<MemoriesThemeVideoServerInfo> themeVideoInfo = this.LIZJ.getThemeVideoInfo();
            if (themeVideoInfo != null) {
                size = themeVideoInfo.size();
            } else {
                size = 0;
            }
            jLongValue += size;
        }
        return Long.valueOf(jLongValue);
    }

    public MemoryOfferManagerDecorator(AbstractC1387470m6I impl, LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        this.LIZIZ = impl;
        this.LIZJ = launchConfig;
        ConcurrentHashMap<MemoryType, Unit> concurrentHashMap = new ConcurrentHashMap<>(4);
        this.LJ = concurrentHashMap;
        MemoryType memoryType = MemoryType.LOCAL;
        Unit unit = Unit.INSTANCE;
        concurrentHashMap.put(memoryType, unit);
        concurrentHashMap.put(MemoryType.AWEME, unit);
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(310));
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x01f4  */
    @Override // X.AbstractC1387470m6I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r12, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, ? extends java.util.List<? extends com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory>>> r13) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.MemoryOfferManagerDecorator.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

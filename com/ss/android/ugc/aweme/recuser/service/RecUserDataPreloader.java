package com.ss.android.ugc.aweme.recuser.service;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class RecUserDataPreloader {
    public static final Map<String, RecUserVMWrapper> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Map<String, ? extends IRecUserDataPreloadScene>>() { // from class: com.ss.android.ugc.aweme.recuser.service.RecUserDataPreloader$preloadSceneMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends IRecUserDataPreloadScene> invoke() {
            Set services = ServiceManager.get().getServices(IRecUserDataPreloadScene.class);
            Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(services, 10)), 16));
            for (Object obj : services) {
                linkedHashMap.put(((IRecUserDataPreloadScene) obj).getSceneName(), obj);
            }
            return linkedHashMap;
        }
    });

    public static RecUserVMWrapper LIZ() {
        IRecUserDataPreloadScene iRecUserDataPreloadScene = (IRecUserDataPreloadScene) ((Map) LIZIZ.getValue()).get("story_waterfall_insert_rec_uer_horizontal_list");
        if (iRecUserDataPreloadScene == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload: scene is NULL，sceneName=");
            sb.append("story_waterfall_insert_rec_uer_horizontal_list");
            RelationLog.i("RecUserDataPreloader", StringBuilderCache.release(sb));
            return null;
        }
        Map<String, RecUserVMWrapper> map = LIZ;
        RecUserVMWrapper recUserVMWrapper = (RecUserVMWrapper) ((LinkedHashMap) map).get("story_waterfall_insert_rec_uer_horizontal_list");
        if (recUserVMWrapper == null) {
            recUserVMWrapper = new RecUserVMWrapper(iRecUserDataPreloadScene);
        }
        map.put("story_waterfall_insert_rec_uer_horizontal_list", recUserVMWrapper);
        return recUserVMWrapper;
    }
}

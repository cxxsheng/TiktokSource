package com.ss.android.ugc.aweme.cache;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.bean.CacheDeleteReason;
import com.ss.android.ugc.aweme.video.experiment.PublishImagesCacheSettingsOptSwitch;
import com.ss.android.ugc.aweme.video.util.DeletedCacheRecordManager;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS141S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes47.dex */
public final class LocalImageCache extends AbsLocalCache {
    public static final LocalImageCache LJIIIIZZ = new LocalImageCache();
    public static final long LJIIIZ;
    public static final long LJIIJ;
    public static final Lazy LJIIJJI;

    @Override // com.ss.android.ugc.aweme.cache.AbsLocalCache
    public final long LIZLLL() {
        return LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.cache.AbsLocalCache
    public final long LJ() {
        return LJIIJ;
    }

    static {
        long intValue;
        long intValue2;
        PublishImagesCacheSettingsOptSwitch publishImagesCacheSettingsOptSwitch = PublishImagesCacheSettingsOptSwitch.INSTANCE;
        if (publishImagesCacheSettingsOptSwitch.isOpen()) {
            intValue = TimeUnit.MINUTES.toMillis(ABManager.getInstance().getIntValue(true, "local_image_cache_max_age", 31744, 4320));
        } else {
            intValue = ABManager.getInstance().getIntValue(true, "local_image_cache_max_age", 31744, 4320);
        }
        LJIIIZ = intValue;
        if (publishImagesCacheSettingsOptSwitch.isOpen()) {
            intValue2 = ABManager.getInstance().getIntValue(true, "local_image_cache_max_length", 31744, 150) * 1024 * 1024;
        } else {
            intValue2 = ABManager.getInstance().getIntValue(true, "local_image_cache_max_length", 31744, 150);
        }
        LJIIJ = intValue2;
        LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(73));
    }

    public final void LJIJ(String clearScene) {
        Intrinsics.checkNotNullParameter(clearScene, "clearScene");
        LIZIZ();
        List<String> list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.LIZIZ), AFLambdaS410S0000000_50.get$arr$(53)), AFLambdaS410S0000000_50.get$arr$(54))));
        DeletedCacheRecordManager deletedCacheRecordManager = (DeletedCacheRecordManager) this.LJI.getValue();
        if (deletedCacheRecordManager != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(CacheDeleteReason.OUTER_DELETE_CACHE.getUniqueName());
            sb.append('_');
            sb.append(clearScene);
            deletedCacheRecordManager.putRecords(list, StringBuilderCache.release(sb));
        }
    }

    public final void LJIJI(String prefix, List localPaths, Function0 onFinish) {
        Intrinsics.checkNotNullParameter(localPaths, "localPaths");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        if (localPaths.isEmpty()) {
            return;
        }
        LJIILIIL(new ALambdaS141S1200000_12(localPaths, (List<Pair<String, String>>) onFinish, (Function0<Unit>) prefix, (String) 4), false, false);
    }
}

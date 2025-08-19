package com.bytedance.iesgurd.meta;

import X.C1559740qa9;
import X.C1560060qaf;
import X.C1560330qb6;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.IESGurdUpdatePriority;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS30S2000000_31;

/* loaded from: classes26.dex */
public final class PrepareMetaManager {
    public static final Map<String, ConcurrentHashMap<String, PrepareMeta>> LIZ = new ConcurrentHashMap();

    public static Map LIZ(String str) {
        return (Map) ((ConcurrentHashMap) LIZ).get(str);
    }

    public static PrepareMeta LIZIZ(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) LIZ).get(str);
        if (concurrentHashMap != null) {
            return (PrepareMeta) concurrentHashMap.get(str2);
        }
        return null;
    }

    public static void LIZLLL(String str, String str2) {
        PrepareMeta prepareMeta;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) LIZ).get(str);
        if (concurrentHashMap != null && (prepareMeta = (PrepareMeta) concurrentHashMap.get(str2)) != null) {
            if (prepareMeta.getInQueue()) {
                return;
            }
            prepareMeta.setInQueue(true);
            prepareMeta.ignoreBlocks();
            prepareMeta.setReqType(ReqType.UPDATE_BY_ACCESS);
            C1560060qaf.LIZ(CollectionsKt__CollectionsJVMKt.listOf(prepareMeta), new C1559740qa9("", null, null, null, false, IESGurdUpdatePriority.HIGH, new ALambdaS30S2000000_31(str, str2, 1), false, 926));
            return;
        }
        C1560330qb6.LJII(str, str2);
    }

    public static void LIZJ(Long l, String str, String str2) {
        PrepareMeta prepareMeta;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) LIZ).get(str);
        if (concurrentHashMap != null && (prepareMeta = (PrepareMeta) concurrentHashMap.get(str2)) != null) {
            if (l == null || prepareMeta.getVersion() == l.longValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove update meta:");
                sb.append(str);
                sb.append(',');
                sb.append(str2);
                sb.append(",version:");
                sb.append(prepareMeta.getVersion());
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
                concurrentHashMap.remove(str2);
            }
        }
    }
}

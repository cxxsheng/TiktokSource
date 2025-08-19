package com.bytedance.ruler.bridge_checker;

import X.C1249870iWM;
import X.C722302l8;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.bridge_checker.model.BridgeCallContext;
import com.bytedance.ruler.strategy.StrategyCenter;
import com.ss.android.agilelogger.ALog;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class BridgeChecker {
    public static boolean LIZJ;
    public static final BridgeChecker LJFF = new BridgeChecker();
    public static final ConcurrentHashMap<BridgeCallContext.ContainerType, Boolean> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<BridgeCallContext.ContainerType, Boolean> LIZIZ = new ConcurrentHashMap<>();
    public static final HashMap<BridgeCallContext.ContainerType, LruCache<String, C722302l8>> LIZLLL = new HashMap<>();
    public static String LJ = "";

    @JvmStatic
    public static final List<String> getFreeBridgeList(BridgeCallContext.ContainerType containerType) {
        List<String> list = C1249870iWM.LIZIZ.get(containerType);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @JvmStatic
    public static final List<String> getValidateBridgeList(BridgeCallContext.ContainerType containerType) {
        List<String> list = C1249870iWM.LIZ.get(containerType);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c5  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean checkBridgeCallable(com.bytedance.ruler.bridge_checker.model.BridgeCallContext r17) {
        /*
            Method dump skipped, instructions count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ruler.bridge_checker.BridgeChecker.checkBridgeCallable(com.bytedance.ruler.bridge_checker.model.BridgeCallContext):boolean");
    }

    public static C722302l8 LIZ(String str, BridgeCallContext.ContainerType containerType) {
        HashMap<BridgeCallContext.ContainerType, LruCache<String, C722302l8>> map = LIZLLL;
        if (map.get(containerType) == null) {
            map.put(containerType, new LruCache<>(10));
        }
        LruCache<String, C722302l8> lruCache = map.get(containerType);
        if (lruCache != null) {
            if (lruCache.get(str) != null) {
                return lruCache.get(str);
            }
            HashMap map2 = new HashMap();
            map2.put("appID", str);
            C722302l8 c722302l8LIZ = StrategyCenter.LIZ(containerType.getStr(), false, map2, MapsKt__MapsKt.emptyMap());
            lruCache.put(str, c722302l8LIZ);
            return c722302l8LIZ;
        }
        return null;
    }

    @JvmStatic
    public static final void preMatchByAppId(String str, String str2, BridgeCallContext.ContainerType containerType) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("host = ");
        sb.append(LJ);
        sb.append(" preMatchByAppID appId = ");
        sb.append(str);
        sb.append(" type = ");
        sb.append(containerType);
        sb.append("  parth ");
        sb.append(str2);
        sb.append(' ');
        ALog.d("BridgeChecker", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            LJFF.getClass();
            LIZ(str, containerType);
        }
    }
}

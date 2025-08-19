package com.ss.ugc.effectplatform.cache;

import X.C2314401Fbn;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.ckresource.cache.CKCacheManager;
import com.ss.ugc.android.davinciresource.jni.CKCacheInfo;
import com.ss.ugc.android.davinciresource.jni.CacheBizSpace;
import com.ss.ugc.android.davinciresource.jni.CacheSource;
import com.ss.ugc.android.davinciresource.jni.CacheType;
import java.math.BigInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class KNCKCacheManager {
    public static final Object LIZIZ = new Object();
    public static KNCKCacheManager LIZJ;
    public final Lazy LIZ;

    public final CKCacheManager LIZIZ() {
        return (CKCacheManager) this.LIZ.getValue();
    }

    public KNCKCacheManager(Object context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(context, 459));
    }

    public final void LIZ(C2314401Fbn cacheInfo) {
        Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
        CKCacheManager cKCacheManagerLIZIZ = LIZIZ();
        if (cKCacheManagerLIZIZ != null) {
            cKCacheManagerLIZIZ.addOrUpdateCache(LJ(cacheInfo));
        }
    }

    public final C2314401Fbn LIZLLL(C2314401Fbn cacheInfo) {
        CKCacheInfo cKCacheInfoQueryCache;
        Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
        CKCacheManager cKCacheManagerLIZIZ = LIZIZ();
        if (cKCacheManagerLIZIZ == null) {
            cKCacheInfoQueryCache = null;
        } else {
            cKCacheInfoQueryCache = cKCacheManagerLIZIZ.queryCache(LJ(cacheInfo));
        }
        return LJFF(cKCacheInfoQueryCache);
    }

    public static CKCacheInfo LJ(C2314401Fbn c2314401Fbn) {
        CKCacheInfo cKCacheInfo = new CKCacheInfo();
        cKCacheInfo.setPrimaryKey(c2314401Fbn.LIZ);
        cKCacheInfo.setType(CacheType.swigToEnum(c2314401Fbn.LIZIZ));
        cKCacheInfo.setEffectId(c2314401Fbn.LIZJ);
        cKCacheInfo.setPanel(c2314401Fbn.LIZLLL);
        cKCacheInfo.setResourceId(c2314401Fbn.LJ);
        cKCacheInfo.setUri(c2314401Fbn.LJFF);
        cKCacheInfo.setBizSpace(CacheBizSpace.swigToEnum(c2314401Fbn.LJI));
        cKCacheInfo.setLastAccessTime(new BigInteger(String.valueOf(c2314401Fbn.LJII)));
        cKCacheInfo.setUseCount(c2314401Fbn.LJIIIIZZ);
        cKCacheInfo.setSize(new BigInteger(String.valueOf(c2314401Fbn.LJIIIIZZ)));
        cKCacheInfo.setSource(CacheSource.swigToEnum(c2314401Fbn.LJIIJ));
        cKCacheInfo.setModelName(c2314401Fbn.LJIIJJI);
        cKCacheInfo.setResourceName(c2314401Fbn.LJIIL);
        cKCacheInfo.setMd5(c2314401Fbn.LJIILIIL);
        cKCacheInfo.setResourceType(c2314401Fbn.LJIILJJIL);
        cKCacheInfo.setVersion(c2314401Fbn.LJIILL);
        return cKCacheInfo;
    }

    public static C2314401Fbn LJFF(CKCacheInfo cKCacheInfo) {
        if (cKCacheInfo == null) {
            return null;
        }
        C2314401Fbn c2314401Fbn = new C2314401Fbn();
        String primaryKey = cKCacheInfo.getPrimaryKey();
        Intrinsics.checkNotNullExpressionValue(primaryKey, "cacheInfo.primaryKey");
        c2314401Fbn.LIZ = primaryKey;
        c2314401Fbn.LIZIZ = cKCacheInfo.getType().swigValue();
        String effectId = cKCacheInfo.getEffectId();
        Intrinsics.checkNotNullExpressionValue(effectId, "cacheInfo.effectId");
        c2314401Fbn.LIZJ = effectId;
        String panel = cKCacheInfo.getPanel();
        Intrinsics.checkNotNullExpressionValue(panel, "cacheInfo.panel");
        c2314401Fbn.LIZLLL = panel;
        String resourceId = cKCacheInfo.getResourceId();
        Intrinsics.checkNotNullExpressionValue(resourceId, "cacheInfo.resourceId");
        c2314401Fbn.LJ = resourceId;
        String uri = cKCacheInfo.getUri();
        Intrinsics.checkNotNullExpressionValue(uri, "cacheInfo.uri");
        c2314401Fbn.LJFF = uri;
        c2314401Fbn.LJI = cKCacheInfo.getBizSpace().swigValue();
        c2314401Fbn.LJII = cKCacheInfo.getLastAccessTime().longValue();
        c2314401Fbn.LJIIIIZZ = (int) cKCacheInfo.getUseCount();
        c2314401Fbn.LJIIIZ = cKCacheInfo.getSize().longValue();
        c2314401Fbn.LJIIJ = cKCacheInfo.getSource().swigValue();
        String modelName = cKCacheInfo.getModelName();
        Intrinsics.checkNotNullExpressionValue(modelName, "cacheInfo.modelName");
        c2314401Fbn.LJIIJJI = modelName;
        return c2314401Fbn;
    }

    public static void LIZJ(KNCKCacheManager kNCKCacheManager, C2314401Fbn cacheInfo) {
        Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
        final CKCacheManager cKCacheManagerLIZIZ = kNCKCacheManager.LIZIZ();
        if (cKCacheManagerLIZIZ != null) {
            final CKCacheInfo cKCacheInfoLJ = LJ(cacheInfo);
            String strLIZJ = CKCacheManager.LIZJ(cKCacheInfoLJ);
            if (!cKCacheManagerLIZIZ.LIZJ.contains(strLIZJ)) {
                cKCacheManagerLIZIZ.LIZIZ.execute(new Runnable() { // from class: X.1Fbj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        cKCacheManagerLIZIZ.markUsed(cKCacheInfoLJ);
                    }
                });
                cKCacheManagerLIZIZ.LIZJ.add(strLIZJ);
            }
        }
    }
}

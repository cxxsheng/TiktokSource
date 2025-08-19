package com.ss.ugc.android.ckresource.cache;

import X.C2314131FbM;
import X.C2314141FbN;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.ugc.android.ckresource.CkABConfig;
import com.ss.ugc.android.ckresource.cache.CKCacheDBManager;
import com.ss.ugc.android.davinciresource.jni.CKCacheInfo;
import com.ss.ugc.android.davinciresource.jni.CKConfigCenter;
import com.ss.ugc.android.davinciresource.jni.CKDownloadInfo;
import com.ss.ugc.android.davinciresource.jni.CKGlobalABConfig;
import com.ss.ugc.android.davinciresource.jni.CKLogger;
import com.ss.ugc.android.davinciresource.jni.CacheSource;
import com.ss.ugc.android.davinciresource.jni.CacheType;
import com.ss.ugc.android.davinciresource.jni.ICKCacheManager;
import com.ss.ugc.android.davinciresource.jni.VecCKCacheInfo;
import com.ss.ugc.android.davinciresource.jni.VecCKDownloadInfo;
import java.io.File;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CKCacheManager extends ICKCacheManager {
    public static CKCacheManager LJI;
    public static final C2314141FbN LJII = new C2314141FbN();
    public final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public final TransmitThreadPoolExecutor LIZIZ;
    public final Set<String> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Context LJFF;

    public final CKCacheDBManager LIZIZ() {
        return (CKCacheDBManager) this.LIZLLL.getValue();
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final VecCKDownloadInfo getDownloadInfoFromMemory() {
        CKCacheMemoryManager cKCacheMemoryManager = (CKCacheMemoryManager) this.LJ.getValue();
        cKCacheMemoryManager.getClass();
        VecCKDownloadInfo vecCKDownloadInfo = new VecCKDownloadInfo();
        vecCKDownloadInfo.addAll(cKCacheMemoryManager.LIZ());
        return vecCKDownloadInfo;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final VecCKCacheInfo queryAllCache() {
        VecCKCacheInfo vecCKCacheInfo = new VecCKCacheInfo();
        CKCacheDBManager cKCacheDBManagerLIZIZ = LIZIZ();
        cKCacheDBManagerLIZIZ.getClass();
        CKLogger.obtain().d("[CKDB][查询]queryAllCache");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(cKCacheDBManagerLIZIZ.LJJ(CacheType.Effect, null));
        arrayList.addAll(cKCacheDBManagerLIZIZ.LJJ(CacheType.Algorithm, null));
        arrayList.addAll(cKCacheDBManagerLIZIZ.LJJ(CacheType.Zip, null));
        arrayList.addAll(cKCacheDBManagerLIZIZ.LJJ(CacheType.CommonResource, null));
        vecCKCacheInfo.addAll(arrayList);
        return vecCKCacheInfo;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final void saveDownloadInfoToMemory(CKDownloadInfo cKDownloadInfo) {
        CKCacheMemoryManager cKCacheMemoryManager = (CKCacheMemoryManager) this.LJ.getValue();
        if (cKDownloadInfo != null) {
            cKCacheMemoryManager.LIZ().add(cKDownloadInfo);
        } else {
            cKCacheMemoryManager.getClass();
        }
    }

    public static String LIZJ(CKCacheInfo cKCacheInfo) {
        CacheType type = cKCacheInfo.getType();
        if (type != null) {
            int i = C2314131FbM.LIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    String effectId = cKCacheInfo.getEffectId();
                    Intrinsics.checkExpressionValueIsNotNull(effectId, "cacheInfo.effectId");
                    return effectId;
                }
            } else {
                String modelName = cKCacheInfo.getModelName();
                Intrinsics.checkExpressionValueIsNotNull(modelName, "cacheInfo.modelName");
                return modelName;
            }
        }
        String primaryKey = cKCacheInfo.getPrimaryKey();
        if (primaryKey != null) {
            return primaryKey;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(java.lang.String r6) {
        /*
            int r0 = r6.length()
            char[] r5 = new char[r0]
            int r4 = r6.length()
            r3 = 0
        Lb:
            if (r3 >= r4) goto L31
            char r2 = r6.charAt(r3)
            r5[r3] = r2
            r1 = 95
            if (r2 == r1) goto L25
            r0 = 45
            if (r2 == r0) goto L25
            r0 = 97
            if (r2 < r0) goto L28
            r0 = 122(0x7a, float:1.71E-43)
            if (r2 <= r0) goto L25
        L23:
            r5[r3] = r1
        L25:
            int r3 = r3 + 1
            goto Lb
        L28:
            r0 = 48
            if (r2 < r0) goto L23
            r0 = 57
            if (r2 <= r0) goto L25
            goto L23
        L31:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.ckresource.cache.CKCacheManager.LJ(java.lang.String):java.lang.String");
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final boolean addOrUpdateCache(CKCacheInfo cKCacheInfo) {
        if (cKCacheInfo != null) {
            if (cKCacheInfo.getType() == CacheType.Algorithm) {
                String primaryKey = cKCacheInfo.getPrimaryKey();
                Intrinsics.checkExpressionValueIsNotNull(primaryKey, "cacheInfo.primaryKey");
                cKCacheInfo.setPrimaryKey(LJ(primaryKey));
            }
            return CKCacheDBManager.LJIILLIIL(LIZIZ(), cKCacheInfo);
        }
        return false;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final boolean deleteCache(CKCacheInfo cKCacheInfo) {
        if (cKCacheInfo != null) {
            if (cKCacheInfo.getType() == CacheType.Algorithm) {
                String primaryKey = cKCacheInfo.getPrimaryKey();
                Intrinsics.checkExpressionValueIsNotNull(primaryKey, "cacheInfo.primaryKey");
                cKCacheInfo.setPrimaryKey(LJ(primaryKey));
            }
            CKCacheDBManager cKCacheDBManagerLIZIZ = LIZIZ();
            String primaryKey2 = cKCacheInfo.getPrimaryKey();
            Intrinsics.checkExpressionValueIsNotNull(primaryKey2, "cacheInfo.primaryKey");
            CacheType type = cKCacheInfo.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "cacheInfo.type");
            return cKCacheDBManagerLIZIZ.LJFF(type, primaryKey2);
        }
        return false;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final boolean markUsed(final CKCacheInfo cKCacheInfo) {
        CkABConfig.INSTANCE.getClass();
        if (!CkABConfig.LIZLLL) {
            return CKCacheDBManager.LJIJ(LIZIZ(), cKCacheInfo);
        }
        String strLIZJ = LIZJ(cKCacheInfo);
        if (this.LIZJ.contains(strLIZJ)) {
            return false;
        }
        this.LIZJ.add(strLIZJ);
        this.LIZIZ.execute(new Runnable() { // from class: X.1FbL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CKCacheDBManager.LJIJ(this.a.LIZIZ(), cKCacheInfo);
            }
        });
        return true;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final CKCacheInfo queryCache(CKCacheInfo cKCacheInfo) {
        if (cKCacheInfo != null) {
            if (cKCacheInfo.getType() == CacheType.Algorithm) {
                String primaryKey = cKCacheInfo.getPrimaryKey();
                Intrinsics.checkExpressionValueIsNotNull(primaryKey, "cacheInfo.primaryKey");
                cKCacheInfo.setPrimaryKey(LJ(primaryKey));
            }
            return LIZIZ().LJJIFFI(cKCacheInfo);
        }
        return null;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final void saveDownloadInfoToMemory(VecCKDownloadInfo vecCKDownloadInfo) {
        CKCacheMemoryManager cKCacheMemoryManager = (CKCacheMemoryManager) this.LJ.getValue();
        if (vecCKDownloadInfo != null) {
            cKCacheMemoryManager.LIZ().addAll(vecCKDownloadInfo);
        } else {
            cKCacheMemoryManager.getClass();
        }
    }

    public CKCacheManager(Context context) {
        this.LJFF = context;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, 1, 30000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        this.LIZIZ = transmitThreadPoolExecutor;
        this.LIZJ = new LinkedHashSet();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 453));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(713));
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final CKDownloadInfo getDownloadInfoFromMemoryWithMd5(String str) {
        CKDownloadInfo next;
        CKCacheMemoryManager cKCacheMemoryManager = (CKCacheMemoryManager) this.LJ.getValue();
        Iterator<CKDownloadInfo> it = cKCacheMemoryManager.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                CKDownloadInfo it2 = next;
                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                if (Intrinsics.areEqual(it2.getMd5(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CKDownloadInfo cKDownloadInfo = next;
        if (cKDownloadInfo == null) {
            CKLogger cKLoggerObtain = CKLogger.obtain();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[CKCacheMemoryManager] getDownloadInfoFromMemoryWithMd5: downloadInfo not found, md5: ");
            sb.append(str);
            cKLoggerObtain.e(StringBuilderCache.release(sb));
            CKGlobalABConfig globalABConfig = CKConfigCenter.getGlobalABConfig();
            Intrinsics.checkExpressionValueIsNotNull(globalABConfig, "CKConfigCenter.getGlobalABConfig()");
            if (globalABConfig.isDebugEnvironment()) {
                CKLogger cKLoggerObtain2 = CKLogger.obtain();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[CKCacheMemoryManager] currentCacheList: \n");
                sb2.append(cKCacheMemoryManager.LIZ());
                cKLoggerObtain2.i(StringBuilderCache.release(sb2));
            }
        }
        return cKDownloadInfo;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final CKDownloadInfo getDownloadInfoFromMemoryWithUrs(String str) {
        CKDownloadInfo next;
        CKCacheMemoryManager cKCacheMemoryManager = (CKCacheMemoryManager) this.LJ.getValue();
        Iterator<CKDownloadInfo> it = cKCacheMemoryManager.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                CKDownloadInfo it2 = next;
                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                if (Intrinsics.areEqual(it2.getExtraMap().get((Object) "urs"), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CKDownloadInfo cKDownloadInfo = next;
        if (cKDownloadInfo == null) {
            CKLogger cKLoggerObtain = CKLogger.obtain();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[CKCacheMemoryManager] getDownloadInfoFromMemoryWithUrs: downloadInfo not found, urs: ");
            sb.append(str);
            cKLoggerObtain.e(StringBuilderCache.release(sb));
            CKGlobalABConfig globalABConfig = CKConfigCenter.getGlobalABConfig();
            Intrinsics.checkExpressionValueIsNotNull(globalABConfig, "CKConfigCenter.getGlobalABConfig()");
            if (globalABConfig.isDebugEnvironment()) {
                CKLogger cKLoggerObtain2 = CKLogger.obtain();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[CKCacheMemoryManager] currentCacheList: \n");
                sb2.append(cKCacheMemoryManager.LIZ());
                cKLoggerObtain2.i(StringBuilderCache.release(sb2));
            }
        }
        return cKDownloadInfo;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKCacheManager
    public final void deleteUnusedCache(CacheType cacheType, BigInteger bigInteger) {
        deleteUnusedCache(cacheType, bigInteger.longValue());
    }

    public final void LIZLLL(String str, boolean z) {
        try {
            LIZIZ().LJIJI(str, z);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.ckr3.ca.CKCacheManager", "mobCacheInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void deleteUnusedCache(CacheType cacheType, long j) {
        try {
            Iterator it = ((ArrayList) CKCacheDBManager.LJJII(LIZIZ(), cacheType, j)).iterator();
            while (it.hasNext()) {
                CKCacheInfo cKCacheInfo = (CKCacheInfo) it.next();
                if (cKCacheInfo.getSource() != CacheSource.DAV) {
                    CKLogger cKLoggerObtain = CKLogger.obtain();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[CKDB][EP数据不删]");
                    sb.append("[Path: ");
                    sb.append(cKCacheInfo.getUri());
                    sb.append(']');
                    cKLoggerObtain.d(StringBuilderCache.release(sb));
                } else {
                    CKLogger cKLoggerObtain2 = CKLogger.obtain();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[CKDB][过期数据]");
                    sb2.append("[更新时间: ");
                    sb2.append(this.LIZ.format(cKCacheInfo.getLastAccessTime()));
                    sb2.append("][当前时间: ");
                    sb2.append(this.LIZ.format(Long.valueOf(System.currentTimeMillis())));
                    sb2.append(']');
                    sb2.append("[Path: ");
                    sb2.append(cKCacheInfo.getUri());
                    sb2.append(']');
                    cKLoggerObtain2.w(StringBuilderCache.release(sb2));
                    FilesKt__UtilsKt.deleteRecursively(new File(cKCacheInfo.getUri()));
                    CKCacheDBManager cKCacheDBManagerLIZIZ = LIZIZ();
                    String primaryKey = cKCacheInfo.getPrimaryKey();
                    Intrinsics.checkExpressionValueIsNotNull(primaryKey, "cacheInfo.primaryKey");
                    CacheType type = cKCacheInfo.getType();
                    Intrinsics.checkExpressionValueIsNotNull(type, "cacheInfo.type");
                    cKCacheDBManagerLIZIZ.LJFF(type, primaryKey);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.ca.CKCacheManager", "deleteUnusedCache", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZ(CKCacheInfo cKCacheInfo, ModelCleanStrategy modelCleanStrategy) {
        if (modelCleanStrategy.getExpDuration() < 0) {
            CKLogger cKLoggerObtain = CKLogger.obtain();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[CKDB][过期清理][模式: ");
            sb.append(modelCleanStrategy.name());
            sb.append("][未配置过期时间, 跳过该模式]");
            cKLoggerObtain.w(StringBuilderCache.release(sb));
            return;
        }
        if (cKCacheInfo.getLastAccessTime().longValue() < System.currentTimeMillis() - modelCleanStrategy.getExpDuration()) {
            CKLogger cKLoggerObtain2 = CKLogger.obtain();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[CKDB][过期清理][模式: ");
            sb2.append(modelCleanStrategy.name());
            sb2.append("][已过期数据]");
            sb2.append("[更新时间: ");
            sb2.append(this.LIZ.format(cKCacheInfo.getLastAccessTime()));
            sb2.append("][当前时间: ");
            sb2.append(this.LIZ.format(Long.valueOf(System.currentTimeMillis())));
            sb2.append(']');
            sb2.append("[Path: ");
            sb2.append(cKCacheInfo.getUri());
            sb2.append(']');
            cKLoggerObtain2.w(StringBuilderCache.release(sb2));
            FilesKt__UtilsKt.deleteRecursively(new File(cKCacheInfo.getUri()));
            CKCacheDBManager cKCacheDBManagerLIZIZ = LIZIZ();
            String primaryKey = cKCacheInfo.getPrimaryKey();
            Intrinsics.checkExpressionValueIsNotNull(primaryKey, "cacheInfo.primaryKey");
            CacheType type = cKCacheInfo.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "cacheInfo.type");
            cKCacheDBManagerLIZIZ.LJFF(type, primaryKey);
            return;
        }
        CKLogger cKLoggerObtain3 = CKLogger.obtain();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[CKDB][过期清理][模式: ");
        sb3.append(modelCleanStrategy.name());
        sb3.append("][未过期]");
        sb3.append("[更新时间: ");
        sb3.append(this.LIZ.format(cKCacheInfo.getLastAccessTime()));
        sb3.append("][当前时间: ");
        sb3.append(this.LIZ.format(Long.valueOf(System.currentTimeMillis())));
        sb3.append(']');
        sb3.append("[Path: ");
        sb3.append(cKCacheInfo.getUri());
        sb3.append(']');
        cKLoggerObtain3.d(StringBuilderCache.release(sb3));
    }
}

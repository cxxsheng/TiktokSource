package com.bytedance.imc.resource.utils;

import X.C19919812q1;
import X.C19920112q4;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.imc.resource.db.IMCResourceDataBaseHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DynamicUtils {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(85));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(84));

    public static void LIZ(C19919812q1 dynamicResource) {
        Intrinsics.checkNotNullParameter(dynamicResource, "dynamicResource");
        if (dynamicResource.LJII == 1) {
            long j = dynamicResource.LJIIIIZZ;
            if (j != 0) {
                long j2 = 86400000;
                if (System.currentTimeMillis() / j2 != j / j2) {
                    dynamicResource.LJI.clear();
                    List<Integer> mutableList = CollectionsKt___CollectionsKt.toMutableList(CollectionsKt__CollectionsKt.getIndices(dynamicResource.LJFF));
                    Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
                    dynamicResource.LJ = mutableList;
                    dynamicResource.LJIIIIZZ = System.currentTimeMillis();
                    LIZLLL(dynamicResource, true);
                    LIZIZ(dynamicResource);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002b, code lost:
    
        r0 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C19919812q1 r4) {
        /*
            java.lang.String r0 = "dynamicResource"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.List<java.lang.String> r0 = r4.LJFF
            java.util.Iterator r4 = r0.iterator()
        Lb:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r3 = r4.next()
            java.lang.String r0 = "assetId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.Lazy r1 = com.bytedance.imc.resource.utils.DynamicUtils.LIZJ
            java.lang.Object r0 = r1.getValue()
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r0 = r0.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r2 = 0
            if (r0 != 0) goto L60
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            if (r0 != 0) goto L60
        L31:
            java.lang.Object r1 = r1.getValue()
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.put(r3, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = com.bytedance.imc.resource.utils.UpdateCacheUtils.LIZ
            java.util.concurrent.ConcurrentHashMap r1 = com.bytedance.imc.resource.utils.UpdateCacheUtils.LIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.put(r3, r0)
            java.util.concurrent.atomic.AtomicBoolean r1 = com.bytedance.imc.resource.utils.UpdateCacheUtils.LIZIZ
            r0 = 1
            boolean r0 = r1.compareAndSet(r2, r0)
            if (r0 == 0) goto Lb
            r0 = 87
            kotlin.jvm.internal.AFLambdaS338S0000000_40 r0 = kotlin.jvm.internal.AFLambdaS338S0000000_40.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS338S0000000_40 r0 = (kotlin.jvm.internal.AFLambdaS338S0000000_40) r0
            com.bytedance.imc.resource.utils.ThreadUtilsKt.LIZ(r0)
            goto Lb
        L60:
            int r0 = r0.intValue()
            if (r0 != 0) goto L31
            goto Lb
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.imc.resource.utils.DynamicUtils.LIZIZ(X.12q1):void");
    }

    public static C19919812q1 LIZJ(String resourceId) {
        Cursor cursorRawQuery;
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        C19919812q1 c19919812q1 = (C19919812q1) ((ConcurrentHashMap) LIZIZ.getValue()).get(resourceId);
        if (c19919812q1 != null) {
            return c19919812q1;
        }
        C19919812q1 c19919812q1LIZIZ = null;
        if (LIZ.get()) {
            return null;
        }
        SQLiteDatabase sQLiteDatabase = IMCResourceDataBaseHelper.LIZ;
        SQLiteDatabase sQLiteDatabase2 = IMCResourceDataBaseHelper.LIZ;
        if (sQLiteDatabase2 != null) {
            try {
                cursorRawQuery = sQLiteDatabase2.rawQuery("select * from DynamicResource where resourceId = ?", new String[]{resourceId});
                try {
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            c19919812q1LIZIZ = IMCResourceDataBaseHelper.LIZIZ(cursorRawQuery);
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.imc.res2.db.IMCResourceDataBaseHelper", "searchDynamicResource", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("拉取资源位元信息异常: ");
                        sb.append(e.getMessage());
                        C19920112q4.LIZ(StringBuilderCache.release(sb));
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return c19919812q1LIZIZ;
                    }
                } finally {
                }
            } catch (Exception e2) {
                e = e2;
                cursorRawQuery = null;
            } catch (Throwable th) {
                throw th;
            }
            cursorRawQuery.close();
        }
        return c19919812q1LIZIZ;
    }

    public static void LIZLLL(C19919812q1 dynamicResource, boolean z) {
        Intrinsics.checkNotNullParameter(dynamicResource, "dynamicResource");
        ((ConcurrentHashMap) LIZIZ.getValue()).put(dynamicResource.LIZ, dynamicResource);
        if (z) {
            AtomicBoolean atomicBoolean = UpdateCacheUtils.LIZ;
            UpdateCacheUtils.LIZIZ().put(dynamicResource.LIZ, dynamicResource);
            if (UpdateCacheUtils.LIZ.compareAndSet(false, true)) {
                ThreadUtilsKt.LIZ(AFLambdaS338S0000000_40.get$arr$(88));
            }
        }
    }
}

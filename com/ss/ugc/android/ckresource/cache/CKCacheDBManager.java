package com.ss.ugc.android.ckresource.cache;

import X.C2314341Fbh;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.ckresource.CkABConfig;
import com.ss.ugc.android.davinciresource.jni.CKCacheInfo;
import com.ss.ugc.android.davinciresource.jni.CKLogger;
import com.ss.ugc.android.davinciresource.jni.CKMonitor;
import com.ss.ugc.android.davinciresource.jni.CKMonitorParams;
import com.ss.ugc.android.davinciresource.jni.CacheBizSpace;
import com.ss.ugc.android.davinciresource.jni.CacheSource;
import com.ss.ugc.android.davinciresource.jni.CacheType;
import java.io.File;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class CKCacheDBManager extends SQLiteOpenHelper {
    public static final Companion Companion = new Companion();
    public static boolean d;
    public final SimpleDateFormat a;
    public final long b;
    public final Set<String> c;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
    }

    public static final class Companion {
        public final void setMobMarkUsed(boolean z) {
            CKCacheDBManager.d = z;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        CKLogger.obtain().d("[CKDB][onCreate]");
        if (sQLiteDatabase != null) {
            LIZJ(sQLiteDatabase);
            LIZ(sQLiteDatabase);
            LJ(sQLiteDatabase);
            LIZIZ(sQLiteDatabase);
        }
    }

    public CKCacheDBManager(Context context) {
        super(context.getApplicationContext(), "effect_platform_effect_db", (SQLiteDatabase.CursorFactory) null, 4);
        this.a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.b = 86400000L;
        this.c = new LinkedHashSet();
    }

    public static String LJI(CacheType cacheType) {
        switch (C2314341Fbh.LIZLLL[cacheType.ordinal()]) {
            case 1:
                return "Unknown";
            case 2:
                return "Effect";
            case 3:
                return "Model";
            case 4:
                return "Music";
            case 5:
                return "Artist";
            case 6:
                return "Media";
            case 7:
                return "Zip";
            case 8:
                return "CommonResource";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static String LJIILJJIL(String str) {
        int iLastIndexOf$default;
        int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "_v", 0, false, 6, (Object) null);
        if (iLastIndexOf$default2 == -1 || (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "_size", 0, false, 6, (Object) null)) == -1) {
            return "1.0";
        }
        int i = iLastIndexOf$default2 + 2;
        if (str != null) {
            String strSubstring = str.substring(i, iLastIndexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return StringsKt__StringsJVMKt.replace$default(strSubstring, '_', '.', false, 4, (Object) null);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    public static String LJIILL(CacheType cacheType) {
        int i = C2314341Fbh.LJFF[cacheType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        CKLogger cKLoggerObtain = CKLogger.obtain();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[CKDB]getTableName failed! invalid type: ");
                        sb.append(cacheType.name());
                        cKLoggerObtain.e(StringBuilderCache.release(sb));
                        return null;
                    }
                    return "common_resource_table";
                }
                return "zip_table";
            }
            return "algorithm_model_table";
        }
        return "effect_table";
    }

    public static void LJ(SQLiteDatabase sQLiteDatabase) throws SQLException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE TABLE IF NOT EXISTS `zip_table` (\n\t`");
        sb.append(CKCacheInfo.PRIMARY_KEY());
        sb.append("`\tTEXT NOT NULL PRIMARY KEY UNIQUE,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_ACCESS_TIME());
        sb.append("`\tLONG,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_USE_COUNT());
        sb.append("`\tINTEGER DEFAULT 0,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_URI());
        sb.append("`\tTEXT NOT NULL,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_SIZE());
        sb.append("`\tLONG NOT NULL,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_BIZ_SPACE());
        sb.append("`\tINTEGER DEFAULT -1,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_SOURCE());
        sb.append("`\tINTEGER DEFAULT -1\n");
        sb.append(");");
        sQLiteDatabase.execSQL(StringBuilderCache.release(sb));
    }

    public final void LIZLLL(CacheType cacheType) {
        int i = C2314341Fbh.LJI[cacheType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        SQLiteDatabase writableDatabase = getWritableDatabase();
                        Intrinsics.checkExpressionValueIsNotNull(writableDatabase, "writableDatabase");
                        LIZIZ(writableDatabase);
                        return;
                    }
                    return;
                }
                SQLiteDatabase writableDatabase2 = getWritableDatabase();
                Intrinsics.checkExpressionValueIsNotNull(writableDatabase2, "writableDatabase");
                LJ(writableDatabase2);
                return;
            }
            SQLiteDatabase writableDatabase3 = getWritableDatabase();
            Intrinsics.checkExpressionValueIsNotNull(writableDatabase3, "writableDatabase");
            LIZ(writableDatabase3);
            return;
        }
        SQLiteDatabase writableDatabase4 = getWritableDatabase();
        Intrinsics.checkExpressionValueIsNotNull(writableDatabase4, "writableDatabase");
        LIZJ(writableDatabase4);
    }

    public static void LIZ(SQLiteDatabase sQLiteDatabase) throws SQLException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE TABLE IF NOT EXISTS `algorithm_model_table` (\n\t`");
        sb.append(CKCacheInfo.PRIMARY_KEY());
        sb.append("`\tTEXT NOT NULL PRIMARY KEY UNIQUE,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_MODEL_NAME());
        sb.append("`\tTEXT,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_ACCESS_TIME());
        sb.append("`\tLONG,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_USE_COUNT());
        sb.append("`\tINTEGER DEFAULT 0,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_URI());
        sb.append("`\tTEXT NOT NULL,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_SIZE());
        sb.append("`\tLONG NOT NULL,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_BIZ_SPACE());
        sb.append("`\tINTEGER DEFAULT -1,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_SOURCE());
        sb.append("`\tINTEGER DEFAULT -1\n");
        sb.append(");");
        sQLiteDatabase.execSQL(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(SQLiteDatabase sQLiteDatabase) throws SQLException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE TABLE IF NOT EXISTS `common_resource_table` (\n\t`");
        sb.append(CKCacheInfo.PRIMARY_KEY());
        sb.append("`\tTEXT NOT NULL PRIMARY KEY UNIQUE,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_RESOURCE_ID());
        sb.append("`\tTEXT,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_MD5());
        sb.append("`\tTEXT,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_RESOURCE_NAME());
        sb.append("`\tTEXT,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_RESOURCE_TYPE());
        sb.append("`\tTEXT,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_VERSION());
        sb.append("`\tTEXT,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_ACCESS_TIME());
        sb.append("`\tLONG,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_USE_COUNT());
        sb.append("`\tINTEGER DEFAULT 0,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_URI());
        sb.append("`\tTEXT NOT NULL,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_SIZE());
        sb.append("`\tLONG NOT NULL,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_BIZ_SPACE());
        sb.append("`\tINTEGER DEFAULT -1,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_SOURCE());
        sb.append("`\tINTEGER DEFAULT -1\n");
        sb.append(");");
        sQLiteDatabase.execSQL(StringBuilderCache.release(sb));
    }

    public static void LIZJ(SQLiteDatabase sQLiteDatabase) throws SQLException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE TABLE IF NOT EXISTS `effect_table` (\n\t`");
        sb.append(CKCacheInfo.PRIMARY_KEY());
        sb.append("`\tTEXT NOT NULL PRIMARY KEY UNIQUE,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_EFFECT_ID());
        sb.append("`\tTEXT NOT NULL,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_PANEL());
        sb.append("`\tTEXT,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_ACCESS_TIME());
        sb.append("`\tLONG,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_USE_COUNT());
        sb.append("`\tINTEGER DEFAULT 0,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_URI());
        sb.append("`\tTEXT NOT NULL,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_SIZE());
        sb.append("`\tLONG NOT NULL,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_RESOURCE_ID());
        sb.append("`\tTEXT,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_BIZ_SPACE());
        sb.append("`\tINTEGER DEFAULT -1,\n");
        sb.append("\t`");
        sb.append(CKCacheInfo.COLUMN_SOURCE());
        sb.append("`\tINTEGER DEFAULT -1\n");
        sb.append(");");
        sQLiteDatabase.execSQL(StringBuilderCache.release(sb));
    }

    public static Pair LJIIL(CKCacheInfo cKCacheInfo) {
        ArrayList arrayList = new ArrayList();
        String strRelease = "";
        if (cKCacheInfo.getBizSpace() != CacheBizSpace.Unknown) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(CKCacheInfo.COLUMN_BIZ_SPACE());
            sb.append("=? and ");
            strRelease = StringBuilderCache.release(sb);
            arrayList.add(String.valueOf(cKCacheInfo.getBizSpace().swigValue()));
        }
        String primaryKey = cKCacheInfo.getPrimaryKey();
        Intrinsics.checkExpressionValueIsNotNull(primaryKey, "cacheInfo.primaryKey");
        if (primaryKey.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(CKCacheInfo.PRIMARY_KEY());
            sb2.append("=? and ");
            strRelease = StringBuilderCache.release(sb2);
            arrayList.add(cKCacheInfo.getPrimaryKey());
        }
        CacheType type = cKCacheInfo.getType();
        if (type != null) {
            int i = C2314341Fbh.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String resourceId = cKCacheInfo.getResourceId();
                        Intrinsics.checkExpressionValueIsNotNull(resourceId, "cacheInfo.resourceId");
                        if (resourceId.length() > 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append(CKCacheInfo.COLUMN_RESOURCE_ID());
                            sb3.append("=? and ");
                            strRelease = StringBuilderCache.release(sb3);
                            arrayList.add(cKCacheInfo.getResourceId());
                        }
                        String md5 = cKCacheInfo.getMd5();
                        Intrinsics.checkExpressionValueIsNotNull(md5, "cacheInfo.md5");
                        if (md5.length() > 0) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strRelease);
                            sb4.append(CKCacheInfo.COLUMN_MD5());
                            sb4.append("=? and ");
                            strRelease = StringBuilderCache.release(sb4);
                            arrayList.add(cKCacheInfo.getMd5());
                        }
                    }
                } else {
                    String modelName = cKCacheInfo.getModelName();
                    Intrinsics.checkExpressionValueIsNotNull(modelName, "cacheInfo.modelName");
                    if (modelName.length() > 0) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        sb5.append(CKCacheInfo.COLUMN_MODEL_NAME());
                        sb5.append("=? and ");
                        strRelease = StringBuilderCache.release(sb5);
                        arrayList.add(cKCacheInfo.getModelName());
                    }
                }
            } else {
                String effectId = cKCacheInfo.getEffectId();
                Intrinsics.checkExpressionValueIsNotNull(effectId, "cacheInfo.effectId");
                if (effectId.length() > 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease);
                    sb6.append(CKCacheInfo.COLUMN_EFFECT_ID());
                    sb6.append("=? and ");
                    strRelease = StringBuilderCache.release(sb6);
                    arrayList.add(cKCacheInfo.getEffectId());
                }
                String panel = cKCacheInfo.getPanel();
                Intrinsics.checkExpressionValueIsNotNull(panel, "cacheInfo.panel");
                if (panel.length() > 0) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(strRelease);
                    sb7.append(CKCacheInfo.COLUMN_PANEL());
                    sb7.append("=? and ");
                    strRelease = StringBuilderCache.release(sb7);
                    arrayList.add(cKCacheInfo.getPanel());
                }
                String resourceId2 = cKCacheInfo.getResourceId();
                Intrinsics.checkExpressionValueIsNotNull(resourceId2, "cacheInfo.resourceId");
                if (resourceId2.length() > 0) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(strRelease);
                    sb8.append(CKCacheInfo.COLUMN_RESOURCE_ID());
                    sb8.append("=? and ");
                    strRelease = StringBuilderCache.release(sb8);
                    arrayList.add(cKCacheInfo.getResourceId());
                }
            }
        }
        if (strRelease.length() > 0) {
            String strSubstring = strRelease.substring(0, strRelease.length() - 4);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return new Pair(strSubstring, arrayList);
        }
        CKLogger.obtain().e("[CKDB][查询失败][selections is empty]");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.android.davinciresource.jni.CKCacheInfo LJJIFFI(com.ss.ugc.android.davinciresource.jni.CKCacheInfo r21) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.ckresource.cache.CKCacheDBManager.LJJIFFI(com.ss.ugc.android.davinciresource.jni.CKCacheInfo):com.ss.ugc.android.davinciresource.jni.CKCacheInfo");
    }

    public final void LJIJI(String str, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CacheType cacheType = CacheType.Effect;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        Intrinsics.checkExpressionValueIsNotNull(writableDatabase, "writableDatabase");
        LJIJJ(cacheType, writableDatabase, z, str);
        CacheType cacheType2 = CacheType.Algorithm;
        SQLiteDatabase writableDatabase2 = getWritableDatabase();
        Intrinsics.checkExpressionValueIsNotNull(writableDatabase2, "writableDatabase");
        LJIJJ(cacheType2, writableDatabase2, z, str);
        CacheType cacheType3 = CacheType.Zip;
        SQLiteDatabase writableDatabase3 = getWritableDatabase();
        Intrinsics.checkExpressionValueIsNotNull(writableDatabase3, "writableDatabase");
        LJIJJ(cacheType3, writableDatabase3, z, str);
        CacheType cacheType4 = CacheType.CommonResource;
        SQLiteDatabase writableDatabase4 = getWritableDatabase();
        Intrinsics.checkExpressionValueIsNotNull(writableDatabase4, "writableDatabase");
        LJIJJ(cacheType4, writableDatabase4, z, str);
        CKLogger cKLoggerObtain = CKLogger.obtain();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CKDB][磁盘统计][Time cost: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(']');
        cKLoggerObtain.e(StringBuilderCache.release(sb));
    }

    public final boolean LJFF(CacheType cacheType, String str) {
        Object objCreateFailure;
        String strLJIILL = LJIILL(cacheType);
        if (strLJIILL == null) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(CKCacheInfo.PRIMARY_KEY());
            sb.append(" = ?");
            objCreateFailure = Integer.valueOf(writableDatabase.delete(strLJIILL, StringBuilderCache.release(sb), new String[]{str}));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.ckr3.ca.CKCacheDBManager", "deleteByPrimaryKey", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            CKLogger cKLoggerObtain = CKLogger.obtain();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[CKDB][删除失败][");
            sb2.append(str);
            sb2.append(']');
            cKLoggerObtain.e(StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            ((Number) objCreateFailure).intValue();
            CKLogger cKLoggerObtain2 = CKLogger.obtain();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[CKDB][删除成功][");
            sb3.append(str);
            sb3.append(']');
            cKLoggerObtain2.e(StringBuilderCache.release(sb3));
        }
        return Result.m1873isSuccessimpl(objCreateFailure);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.ugc.android.davinciresource.jni.CKCacheInfo> LJJ(com.ss.ugc.android.davinciresource.jni.CacheType r18, android.database.sqlite.SQLiteDatabase r19) {
        /*
            r17 = this;
            r9 = r19
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r6 = "queryAllCacheOfType"
            java.lang.String r3 = "c.s.u.a.ckr3.ca.CKCacheDBManager"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r18
            java.lang.String r10 = LJIILL(r5)
            if (r10 == 0) goto L91
            if (r9 != 0) goto L1d
            android.database.sqlite.SQLiteDatabase r9 = r17.getWritableDatabase()
        L1d:
            if (r9 == 0) goto L91
            r11 = 0
            r1 = 0
            r12 = r11
            r13 = r11
            r14 = r11
            r15 = r11
            r16 = r11
            android.database.Cursor r9 = r9.query(r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L62
            r2 = 0
            if (r9 == 0) goto L5c
            boolean r0 = r9.moveToFirst()     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L47
        L34:
            boolean r0 = r9.isAfterLast()     // Catch: java.lang.Throwable -> L4c
            if (r0 != 0) goto L47
            com.ss.ugc.android.davinciresource.jni.CKCacheInfo r0 = LJIIJ(r9, r5)     // Catch: java.lang.Throwable -> L4a
            if (r0 == 0) goto L43
            r4.add(r0)     // Catch: java.lang.Throwable -> L4a
        L43:
            r9.moveToNext()     // Catch: java.lang.Throwable -> L4a
            goto L34
        L47:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4a
            goto L59
        L4a:
            r1 = move-exception
            goto L4d
        L4c:
            r1 = move-exception
        L4d:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)     // Catch: java.lang.Throwable -> L54
            throw r1     // Catch: java.lang.Throwable -> L51
        L51:
            r0 = move-exception
            r2 = r1
            goto L55
        L54:
            r0 = move-exception
        L55:
            kotlin.io.CloseableKt.closeFinally(r9, r2)     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L59:
            kotlin.io.CloseableKt.closeFinally(r9, r1)     // Catch: java.lang.Throwable -> L60
        L5c:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L60
            goto L6d
        L60:
            r0 = move-exception
            goto L63
        L62:
            r0 = move-exception
        L63:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r6, r7, r8)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r2)
        L6d:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r3 == 0) goto L91
            com.ss.ugc.android.davinciresource.jni.CKLogger r2 = com.ss.ugc.android.davinciresource.jni.CKLogger.obtain()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[CKDB][查询失败]queryAllCacheOfType: "
            r1.append(r0)
            java.lang.String r0 = r5.name()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
        L91:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.ckresource.cache.CKCacheDBManager.LJJ(com.ss.ugc.android.davinciresource.jni.CacheType, android.database.sqlite.SQLiteDatabase):java.util.List");
    }

    public static CKCacheInfo LJIIJ(Cursor cursor, CacheType cacheType) {
        int i = C2314341Fbh.LJ[cacheType.ordinal()];
        String str = "";
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    CKCacheInfo cKCacheInfo = new CKCacheInfo();
                    String string = cursor.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    cKCacheInfo.setPrimaryKey(string);
                    String string2 = cursor.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    cKCacheInfo.setResourceId(string2);
                    String string3 = cursor.getString(2);
                    if (string3 == null) {
                        string3 = "";
                    }
                    cKCacheInfo.setMd5(string3);
                    String string4 = cursor.getString(3);
                    if (string4 == null) {
                        string4 = "";
                    }
                    cKCacheInfo.setResourceName(string4);
                    String string5 = cursor.getString(4);
                    if (string5 == null) {
                        string5 = "";
                    }
                    cKCacheInfo.setResourceType(string5);
                    String string6 = cursor.getString(5);
                    if (string6 == null) {
                        string6 = "";
                    }
                    cKCacheInfo.setVersion(string6);
                    cKCacheInfo.setLastAccessTime(BigInteger.valueOf(cursor.getLong(6)));
                    cKCacheInfo.setUseCount(cursor.getLong(7));
                    String string7 = cursor.getString(8);
                    if (string7 != null) {
                        str = string7;
                    }
                    cKCacheInfo.setUri(str);
                    cKCacheInfo.setSize(BigInteger.valueOf(cursor.getLong(9)));
                    cKCacheInfo.setBizSpace(CacheBizSpace.swigToEnum(cursor.getInt(10)));
                    cKCacheInfo.setSource(CacheSource.swigToEnum(cursor.getInt(11)));
                    cKCacheInfo.setType(cacheType);
                    return cKCacheInfo;
                }
                CKCacheInfo cKCacheInfo2 = new CKCacheInfo();
                String string8 = cursor.getString(0);
                if (string8 == null) {
                    string8 = "";
                }
                cKCacheInfo2.setPrimaryKey(string8);
                cKCacheInfo2.setLastAccessTime(BigInteger.valueOf(cursor.getLong(1)));
                cKCacheInfo2.setUseCount(cursor.getLong(2));
                String string9 = cursor.getString(3);
                if (string9 != null) {
                    str = string9;
                }
                cKCacheInfo2.setUri(str);
                cKCacheInfo2.setSize(BigInteger.valueOf(cursor.getLong(4)));
                cKCacheInfo2.setBizSpace(CacheBizSpace.swigToEnum(cursor.getInt(5)));
                cKCacheInfo2.setSource(CacheSource.swigToEnum(cursor.getInt(6)));
                cKCacheInfo2.setType(cacheType);
                return cKCacheInfo2;
            }
            CKCacheInfo cKCacheInfo3 = new CKCacheInfo();
            String string10 = cursor.getString(0);
            if (string10 == null) {
                string10 = "";
            }
            cKCacheInfo3.setPrimaryKey(string10);
            String string11 = cursor.getString(1);
            if (string11 == null) {
                string11 = "";
            }
            cKCacheInfo3.setModelName(string11);
            cKCacheInfo3.setLastAccessTime(BigInteger.valueOf(cursor.getLong(2)));
            cKCacheInfo3.setUseCount(cursor.getLong(3));
            String string12 = cursor.getString(4);
            if (string12 != null) {
                str = string12;
            }
            cKCacheInfo3.setUri(str);
            cKCacheInfo3.setSize(BigInteger.valueOf(cursor.getLong(5)));
            cKCacheInfo3.setBizSpace(CacheBizSpace.swigToEnum(cursor.getInt(6)));
            cKCacheInfo3.setSource(CacheSource.swigToEnum(cursor.getInt(7)));
            cKCacheInfo3.setType(cacheType);
            return cKCacheInfo3;
        }
        CKCacheInfo cKCacheInfo4 = new CKCacheInfo();
        String string13 = cursor.getString(0);
        if (string13 == null) {
            string13 = "";
        }
        cKCacheInfo4.setPrimaryKey(string13);
        String string14 = cursor.getString(1);
        if (string14 == null) {
            string14 = "";
        }
        cKCacheInfo4.setEffectId(string14);
        String string15 = cursor.getString(2);
        if (string15 == null) {
            string15 = "";
        }
        cKCacheInfo4.setPanel(string15);
        cKCacheInfo4.setLastAccessTime(BigInteger.valueOf(cursor.getLong(3)));
        cKCacheInfo4.setUseCount(cursor.getLong(4));
        String string16 = cursor.getString(5);
        if (string16 == null) {
            string16 = "";
        }
        cKCacheInfo4.setUri(string16);
        cKCacheInfo4.setSize(BigInteger.valueOf(cursor.getLong(6)));
        String string17 = cursor.getString(7);
        if (string17 != null) {
            str = string17;
        }
        cKCacheInfo4.setResourceId(str);
        cKCacheInfo4.setBizSpace(CacheBizSpace.swigToEnum(cursor.getInt(8)));
        cKCacheInfo4.setSource(CacheSource.swigToEnum(cursor.getInt(9)));
        cKCacheInfo4.setType(cacheType);
        return cKCacheInfo4;
    }

    public static boolean LJIILLIIL(CKCacheDBManager cKCacheDBManager, CKCacheInfo cKCacheInfo) {
        Object objCreateFailure;
        long jLongValue;
        SQLiteDatabase writableDatabase = cKCacheDBManager.getWritableDatabase();
        CacheType type = cKCacheInfo.getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "cacheInfo.type");
        cKCacheDBManager.getClass();
        String strLJIILL = LJIILL(type);
        if (strLJIILL == null) {
            return false;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(CKCacheInfo.PRIMARY_KEY(), cKCacheInfo.getPrimaryKey());
            contentValues.put(CKCacheInfo.COLUMN_URI(), cKCacheInfo.getUri());
            contentValues.put(CKCacheInfo.COLUMN_BIZ_SPACE(), Integer.valueOf(cKCacheInfo.getBizSpace().swigValue()));
            contentValues.put(CKCacheInfo.COLUMN_ACCESS_TIME(), Long.valueOf(System.currentTimeMillis()));
            contentValues.put(CKCacheInfo.COLUMN_SOURCE(), Integer.valueOf(cKCacheInfo.getSource().swigValue()));
            if (cKCacheInfo.getType() == CacheType.Effect) {
                contentValues.put(CKCacheInfo.COLUMN_EFFECT_ID(), cKCacheInfo.getEffectId());
                contentValues.put(CKCacheInfo.COLUMN_PANEL(), cKCacheInfo.getPanel());
                contentValues.put(CKCacheInfo.COLUMN_RESOURCE_ID(), cKCacheInfo.getResourceId());
            } else if (cKCacheInfo.getType() == CacheType.Algorithm) {
                contentValues.put(CKCacheInfo.COLUMN_MODEL_NAME(), cKCacheInfo.getModelName());
            } else if (cKCacheInfo.getType() == CacheType.CommonResource) {
                contentValues.put(CKCacheInfo.COLUMN_RESOURCE_ID(), cKCacheInfo.getResourceId());
                contentValues.put(CKCacheInfo.COLUMN_RESOURCE_NAME(), cKCacheInfo.getResourceName());
                contentValues.put(CKCacheInfo.COLUMN_RESOURCE_TYPE(), cKCacheInfo.getResourceType());
                contentValues.put(CKCacheInfo.COLUMN_VERSION(), cKCacheInfo.getVersion());
                contentValues.put(CKCacheInfo.COLUMN_MD5(), cKCacheInfo.getMd5());
            }
            if (cKCacheDBManager.LJJIFFI(cKCacheInfo) != null) {
                CKLogger cKLoggerObtain = CKLogger.obtain();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[CKDB][更新语句][");
                sb.append(contentValues);
                sb.append(']');
                cKLoggerObtain.d(StringBuilderCache.release(sb));
                if (writableDatabase != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(CKCacheInfo.PRIMARY_KEY());
                    sb2.append("=?");
                    writableDatabase.update(strLJIILL, contentValues, StringBuilderCache.release(sb2), new String[]{cKCacheInfo.getPrimaryKey()});
                }
            } else {
                File file = new File(cKCacheInfo.getUri());
                if (cKCacheInfo.getSize().longValue() <= 0 && file.exists()) {
                    if (file.isFile()) {
                        jLongValue = file.length();
                    } else {
                        jLongValue = SequencesKt___SequencesKt.sumOfLong(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(FilesKt__FileTreeWalkKt.walkTopDown(file), AFLambdaS365S0000000_12.get$arr$(929)), AFLambdaS363S0000000_10.get$arr$(45)));
                    }
                } else {
                    jLongValue = cKCacheInfo.getSize().longValue();
                }
                contentValues.put(CKCacheInfo.COLUMN_SIZE(), Long.valueOf(jLongValue));
                CKLogger cKLoggerObtain2 = CKLogger.obtain();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[CKDB][写入语句][");
                sb3.append(contentValues);
                sb3.append(']');
                cKLoggerObtain2.d(StringBuilderCache.release(sb3));
                if (writableDatabase != null) {
                    writableDatabase.insertWithOnConflict(strLJIILL, null, contentValues, 5);
                }
            }
            CKLogger cKLoggerObtain3 = CKLogger.obtain();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[CKDB][插入or更新成功][");
            sb4.append(cKCacheInfo);
            sb4.append(']');
            cKLoggerObtain3.d(StringBuilderCache.release(sb4));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.ckr3.ca.CKCacheDBManager", "insoru", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            CKLogger cKLoggerObtain4 = CKLogger.obtain();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[CKDB][插入or更新失败] ");
            sb5.append(thM1869exceptionOrNullimpl.getMessage());
            sb5.append(", cacheInfo: ");
            sb5.append(cKCacheInfo);
            sb5.append(']');
            cKLoggerObtain4.e(StringBuilderCache.release(sb5));
        }
        return Result.m1873isSuccessimpl(objCreateFailure);
    }

    public static boolean LJIJ(CKCacheDBManager cKCacheDBManager, CKCacheInfo cKCacheInfo) {
        Object objCreateFailure;
        String primaryKey;
        String primaryKey2;
        cKCacheDBManager.getClass();
        CKLogger cKLoggerObtain = CKLogger.obtain();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CKDB][MarkUsed: ");
        sb.append(cKCacheInfo);
        sb.append(']');
        cKLoggerObtain.d(StringBuilderCache.release(sb));
        if (cKCacheInfo.getPrimaryKey() != null) {
            CKCacheInfo cKCacheInfoLJJIFFI = cKCacheDBManager.LJJIFFI(cKCacheInfo);
            CkABConfig.INSTANCE.getClass();
            if (CkABConfig.LIZJ) {
                if (cKCacheInfoLJJIFFI != null) {
                    primaryKey2 = cKCacheInfoLJJIFFI.getPrimaryKey();
                } else {
                    primaryKey2 = null;
                }
                cKCacheInfo.setPrimaryKey(primaryKey2);
            }
            if (cKCacheInfoLJJIFFI == null) {
                LJIILLIIL(cKCacheDBManager, cKCacheInfo);
            }
            CacheType type = cKCacheInfo.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "cacheInfo.type");
            String strLJIILL = LJIILL(type);
            if (strLJIILL != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UPDATE ");
                sb2.append(strLJIILL);
                sb2.append(' ');
                sb2.append("SET ");
                sb2.append(CKCacheInfo.COLUMN_USE_COUNT());
                sb2.append(" = ");
                sb2.append(CKCacheInfo.COLUMN_USE_COUNT());
                sb2.append(" + ");
                sb2.append(1);
                sb2.append(", ");
                sb2.append(CKCacheInfo.COLUMN_ACCESS_TIME());
                sb2.append(" = ");
                sb2.append(jCurrentTimeMillis);
                sb2.append(' ');
                sb2.append("WHERE ");
                sb2.append(CKCacheInfo.PRIMARY_KEY());
                sb2.append(" = '");
                sb2.append(cKCacheInfo.getPrimaryKey());
                sb2.append('\'');
                String strRelease = StringBuilderCache.release(sb2);
                try {
                    cKCacheDBManager.getWritableDatabase().execSQL(strRelease);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.u.a.ckr3.ca.CKCacheDBManager", "markUsed", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    CKLogger cKLoggerObtain2 = CKLogger.obtain();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[CKDB][更新失败][MarkUsed][");
                    sb3.append(cKCacheDBManager.a.format(Long.valueOf(jCurrentTimeMillis)));
                    sb3.append("][");
                    sb3.append(strRelease);
                    sb3.append(']');
                    cKLoggerObtain2.e(StringBuilderCache.release(sb3));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                }
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    if (d && !cKCacheDBManager.c.contains(cKCacheInfo.getPrimaryKey())) {
                        Set<String> set = cKCacheDBManager.c;
                        String primaryKey3 = cKCacheInfo.getPrimaryKey();
                        Intrinsics.checkExpressionValueIsNotNull(primaryKey3, "updateInfo.primaryKey");
                        set.add(primaryKey3);
                        CacheType type2 = cKCacheInfo.getType();
                        Intrinsics.checkExpressionValueIsNotNull(type2, "type");
                        String strLJI = LJI(type2);
                        int i = C2314341Fbh.LIZJ[type2.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        primaryKey = "none";
                                    } else {
                                        primaryKey = cKCacheInfo.getResourceId();
                                    }
                                } else {
                                    primaryKey = cKCacheInfo.getModelName();
                                }
                            } else {
                                primaryKey = cKCacheInfo.getEffectId();
                            }
                        } else {
                            primaryKey = cKCacheInfo.getPrimaryKey();
                        }
                        CKMonitorParams cKMonitorParams = new CKMonitorParams();
                        cKMonitorParams.putString("resource_type", strLJI);
                        long j = 0;
                        if (cKCacheInfoLJJIFFI != null) {
                            long jCurrentTimeMillis2 = (System.currentTimeMillis() - cKCacheInfoLJJIFFI.getLastAccessTime().longValue()) / cKCacheDBManager.b;
                            if (jCurrentTimeMillis2 >= 0) {
                                j = jCurrentTimeMillis2;
                            }
                        }
                        cKMonitorParams.putString("resource_type", strLJI);
                        cKMonitorParams.putString("resource_info", primaryKey);
                        cKMonitorParams.putInt64("last_used_day", j);
                        CKLogger cKLoggerObtain3 = CKLogger.obtain();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[CKDB][统计上报][Type: ");
                        sb4.append(strLJI);
                        sb4.append("][Info: ");
                        sb4.append(primaryKey);
                        sb4.append("][LastUseDay: ");
                        sb4.append(j);
                        sb4.append(']');
                        cKLoggerObtain3.w(StringBuilderCache.release(sb4));
                        CKMonitor.onEvent("ckresource_mark_used", 0, "", cKMonitorParams);
                    }
                    CKLogger cKLoggerObtain4 = CKLogger.obtain();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[CKDB][更新成功][MarkUsed][");
                    sb5.append(cKCacheDBManager.a.format(Long.valueOf(jCurrentTimeMillis)));
                    sb5.append("][");
                    sb5.append(strRelease);
                    sb5.append("][");
                    sb5.append(cKCacheInfoLJJIFFI);
                    sb5.append(']');
                    cKLoggerObtain4.w(StringBuilderCache.release(sb5));
                }
                return Result.m1873isSuccessimpl(objCreateFailure);
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ef, code lost:
    
        if (r5 != null) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0214  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.android.davinciresource.jni.CKCacheInfo LJIILIIL(android.database.Cursor r13, com.ss.ugc.android.davinciresource.jni.CKCacheInfo r14) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.ckresource.cache.CKCacheDBManager.LJIILIIL(android.database.Cursor, com.ss.ugc.android.davinciresource.jni.CKCacheInfo):com.ss.ugc.android.davinciresource.jni.CKCacheInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJJII(com.ss.ugc.android.ckresource.cache.CKCacheDBManager r21, com.ss.ugc.android.davinciresource.jni.CacheType r22, long r23) {
        /*
            r8 = r21
            r8.getClass()
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r3 = "queryUnusedCache"
            java.lang.String r2 = "c.s.u.a.ckr3.ca.CKCacheDBManager"
            long r15 = java.lang.System.currentTimeMillis()
            long r15 = r15 - r23
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r22
            java.lang.String r18 = LJIILL(r5)
            if (r18 == 0) goto Lfa
            android.database.sqlite.SQLiteDatabase r17 = r8.getWritableDatabase()
            if (r17 == 0) goto Lfa
            r19 = 0
            r20 = r19
            r21 = r19
            r22 = r19
            r23 = r19
            r24 = r19
            android.database.Cursor r10 = r17.query(r18, r19, r20, r21, r22, r23, r24)     // Catch: java.lang.Throwable -> Lcb
            r9 = 0
            if (r10 == 0) goto Lc5
            boolean r0 = r10.moveToFirst()     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto Laf
        L3f:
            boolean r0 = r10.isAfterLast()     // Catch: java.lang.Throwable -> Lb8
            if (r0 != 0) goto Laf
            com.ss.ugc.android.davinciresource.jni.CKCacheInfo r13 = LJIIJ(r10, r5)     // Catch: java.lang.Throwable -> Lb6
            if (r13 == 0) goto L5a
            java.math.BigInteger r0 = r13.getLastAccessTime()     // Catch: java.lang.Throwable -> Lb6
            long r11 = r0.longValue()     // Catch: java.lang.Throwable -> Lb6
            int r0 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r0 >= 0) goto L5e
            r4.add(r13)     // Catch: java.lang.Throwable -> Lb6
        L5a:
            r10.moveToNext()     // Catch: java.lang.Throwable -> Lb6
            goto L3f
        L5e:
            com.ss.ugc.android.davinciresource.jni.CKLogger r11 = com.ss.ugc.android.davinciresource.jni.CKLogger.obtain()     // Catch: java.lang.Throwable -> Lb6
            java.lang.StringBuilder r12 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = "[CKDB][未过期]"
            r12.append(r0)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = "[更新时间: "
            r12.append(r0)     // Catch: java.lang.Throwable -> Lb6
            java.text.SimpleDateFormat r1 = r8.a     // Catch: java.lang.Throwable -> Lb6
            java.math.BigInteger r0 = r13.getLastAccessTime()     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = r1.format(r0)     // Catch: java.lang.Throwable -> Lb6
            r12.append(r0)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = "][当前时间: "
            r12.append(r0)     // Catch: java.lang.Throwable -> Lb6
            java.text.SimpleDateFormat r14 = r8.a     // Catch: java.lang.Throwable -> Lb6
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb6
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = r14.format(r0)     // Catch: java.lang.Throwable -> Lb6
            r12.append(r0)     // Catch: java.lang.Throwable -> Lb6
            r1 = 93
            r12.append(r1)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = "[Path: "
            r12.append(r0)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = r13.getUri()     // Catch: java.lang.Throwable -> Lb6
            r12.append(r0)     // Catch: java.lang.Throwable -> Lb6
            r12.append(r1)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r12)     // Catch: java.lang.Throwable -> Lb6
            r11.d(r0)     // Catch: java.lang.Throwable -> Lb6
            goto L5a
        Laf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb6
            kotlin.io.CloseableKt.closeFinally(r10, r9)     // Catch: java.lang.Throwable -> Lc9
            r9 = r0
            goto Lc5
        Lb6:
            r1 = move-exception
            goto Lb9
        Lb8:
            r1 = move-exception
        Lb9:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r6, r7)     // Catch: java.lang.Throwable -> Lc0
            throw r1     // Catch: java.lang.Throwable -> Lbd
        Lbd:
            r0 = move-exception
            r9 = r1
            goto Lc1
        Lc0:
            r0 = move-exception
        Lc1:
            kotlin.io.CloseableKt.closeFinally(r10, r9)     // Catch: java.lang.Throwable -> Lc9
            throw r0     // Catch: java.lang.Throwable -> Lc9
        Lc5:
            kotlin.Result.m1866constructorimpl(r9)     // Catch: java.lang.Throwable -> Lc9
            goto Ld6
        Lc9:
            r0 = move-exception
            goto Lcc
        Lcb:
            r0 = move-exception
        Lcc:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r6, r7)
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r9)
        Ld6:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r9)
            if (r3 == 0) goto Lfa
            com.ss.ugc.android.davinciresource.jni.CKLogger r2 = com.ss.ugc.android.davinciresource.jni.CKLogger.obtain()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[CKDB][查询失败]queryAllCacheOfType: "
            r1.append(r0)
            java.lang.String r0 = r5.name()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
        Lfa:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.ckresource.cache.CKCacheDBManager.LJJII(com.ss.ugc.android.ckresource.cache.CKCacheDBManager, com.ss.ugc.android.davinciresource.jni.CacheType, long):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r6, int r7, int r8) throws android.database.SQLException {
        /*
            r5 = this;
            if (r6 == 0) goto Ldd
            r0 = 2
            if (r7 >= r0) goto Ld2
            if (r7 == r8) goto Lfd
            java.lang.String r2 = " INTEGER DEFAULT -1"
            java.lang.String r3 = "ALTER TABLE effect_table ADD COLUMN "
            r6.beginTransaction()     // Catch: java.lang.Throwable -> Lde
            LIZ(r6)     // Catch: java.lang.Throwable -> Lde
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = "ALTER TABLE effect_table RENAME COLUMN md5 to "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.ss.ugc.android.davinciresource.jni.CKCacheInfo.PRIMARY_KEY()     // Catch: java.lang.Throwable -> Lde
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lde
            r6.execSQL(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = "ALTER TABLE effect_table RENAME COLUMN file_path to "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.ss.ugc.android.davinciresource.jni.CKCacheInfo.COLUMN_URI()     // Catch: java.lang.Throwable -> Lde
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lde
            r6.execSQL(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lde
            r1.append(r3)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.ss.ugc.android.davinciresource.jni.CKCacheInfo.COLUMN_RESOURCE_ID()     // Catch: java.lang.Throwable -> Lde
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = " TEXT"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lde
            r6.execSQL(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lde
            r1.append(r3)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.ss.ugc.android.davinciresource.jni.CKCacheInfo.COLUMN_BIZ_SPACE()     // Catch: java.lang.Throwable -> Lde
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            r1.append(r2)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lde
            r6.execSQL(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lde
            r1.append(r3)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.ss.ugc.android.davinciresource.jni.CKCacheInfo.COLUMN_SOURCE()     // Catch: java.lang.Throwable -> Lde
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            r1.append(r2)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lde
            r6.execSQL(r0)     // Catch: java.lang.Throwable -> Lde
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Throwable -> Lde
            r2.<init>()     // Catch: java.lang.Throwable -> Lde
            java.lang.String r1 = com.ss.ugc.android.davinciresource.jni.CKCacheInfo.COLUMN_SOURCE()     // Catch: java.lang.Throwable -> Lde
            com.ss.ugc.android.davinciresource.jni.CacheSource r4 = com.ss.ugc.android.davinciresource.jni.CacheSource.EP     // Catch: java.lang.Throwable -> Lde
            int r0 = r4.swigValue()     // Catch: java.lang.Throwable -> Lde
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lde
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r1 = "effect_table"
            r0 = 0
            int r3 = r6.update(r1, r2, r0, r0)     // Catch: java.lang.Throwable -> Lde
            com.ss.ugc.android.davinciresource.jni.CKLogger r2 = com.ss.ugc.android.davinciresource.jni.CKLogger.obtain()     // Catch: java.lang.Throwable -> Lde
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = "[CKDB][升级]"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            r1.append(r3)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = " old rows are updated, set source to "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            int r0 = r4.swigValue()     // Catch: java.lang.Throwable -> Lde
            r1.append(r0)     // Catch: java.lang.Throwable -> Lde
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lde
            r2.d(r0)     // Catch: java.lang.Throwable -> Lde
            r6.setTransactionSuccessful()     // Catch: java.lang.Throwable -> Lde
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lde
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lde
            goto Lf1
        Ld2:
            r0 = 3
            if (r7 < r0) goto Lfd
            r0 = 4
            if (r7 >= r0) goto Ldd
        Ld8:
            if (r7 == r8) goto Ldd
            LIZIZ(r6)
        Ldd:
            return
        Lde:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.u.a.ckr3.ca.CKCacheDBManager"
            java.lang.String r0 = "upgradeToVersion2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lf1:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto Lfa
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lfa:
            r6.endTransaction()
        Lfd:
            if (r7 == r8) goto Ld8
            LJ(r6)
            goto Ld8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.ckresource.cache.CKCacheDBManager.onUpgrade(android.database.sqlite.SQLiteDatabase, int, int):void");
    }

    public final void LJIJJ(CacheType cacheType, SQLiteDatabase sQLiteDatabase, boolean z, String str) {
        long j;
        Iterator it = ((ArrayList) LJJ(cacheType, sQLiteDatabase)).iterator();
        long j2 = 0;
        long jLongValue = 0;
        long j3 = 0;
        long jLongValue2 = 0;
        while (true) {
            j = 1;
            if (!it.hasNext()) {
                break;
            }
            CKCacheInfo cKCacheInfo = (CKCacheInfo) it.next();
            if (z && !new File(cKCacheInfo.getUri()).getAbsoluteFile().exists()) {
                String primaryKey = cKCacheInfo.getPrimaryKey();
                Intrinsics.checkExpressionValueIsNotNull(primaryKey, "it.primaryKey");
                CacheType type = cKCacheInfo.getType();
                Intrinsics.checkExpressionValueIsNotNull(type, "it.type");
                LJFF(type, primaryKey);
                CKLogger cKLoggerObtain = CKLogger.obtain();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[CKDB][MobDB][文件不存在][CacheInfo: ");
                sb.append(cKCacheInfo);
                sb.append(']');
                cKLoggerObtain.e(StringBuilderCache.release(sb));
            } else if (cKCacheInfo.getSource() == CacheSource.EP) {
                j2++;
                jLongValue += cKCacheInfo.getSize().longValue();
            } else if (cKCacheInfo.getSource() == CacheSource.DAV) {
                j3++;
                jLongValue2 += cKCacheInfo.getSize().longValue();
            }
        }
        String strLJI = LJI(cacheType);
        CKMonitorParams cKMonitorParams = new CKMonitorParams();
        if (z) {
            j = 0;
        }
        cKMonitorParams.putInt64("before_clean", j);
        cKMonitorParams.putInt64("ep_count", j2);
        cKMonitorParams.putInt64("ep_size", jLongValue);
        cKMonitorParams.putInt64("dav_count", j3);
        cKMonitorParams.putInt64("dav_size", jLongValue2);
        cKMonitorParams.putString("resource_type", strLJI);
        cKMonitorParams.putString("clean_source", str);
        CKMonitor.onEvent("ckresource_cache_clean_result", 0, "", cKMonitorParams);
    }
}

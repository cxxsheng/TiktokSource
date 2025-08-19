package com.bytedance.im.core.internal.utils;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class VacuumUtils {
    public static final VacuumUtils LIZ = new VacuumUtils();

    public static Triple LIZIZ(IMSdkContext iMSdkContext, ISQLiteDatabase iSQLiteDatabase) {
        long length;
        long freeSpace;
        long j;
        Context context;
        File databasePath;
        long length2 = 0;
        try {
            context = iMSdkContext.LJIIIZ.getContext();
        } catch (Exception e) {
            e = e;
            length = 0;
            freeSpace = 0;
        }
        if (context != null && (databasePath = context.getDatabasePath(iSQLiteDatabase.getDatabaseName())) != null && databasePath.exists() && databasePath.isFile()) {
            long j2 = 1024;
            length = databasePath.length() / j2;
            try {
                freeSpace = databasePath.getFreeSpace() / j2;
                try {
                    File file = new File(databasePath.getParent(), "-wal");
                    if (file.exists() && file.isFile()) {
                        length2 = file.length() / j2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.VacuumUtils", "gdbfisi", "java/lang/Exception", ProfileManager.VERSION);
                    IMMonitor.LIZLLL(iMSdkContext, e);
                    j = length2;
                    length2 = length;
                    return new Triple(Long.valueOf(length2), Long.valueOf(j), Long.valueOf(freeSpace));
                }
            } catch (Exception e3) {
                e = e3;
                freeSpace = 0;
            }
            j = length2;
            length2 = length;
            return new Triple(Long.valueOf(length2), Long.valueOf(j), Long.valueOf(freeSpace));
        }
        j = 0;
        freeSpace = 0;
        return new Triple(Long.valueOf(length2), Long.valueOf(j), Long.valueOf(freeSpace));
    }

    public static boolean LIZ(IMSdkContext context, ISQLiteDatabase iSQLiteDatabase, String from) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        if (iSQLiteDatabase == null || !iSQLiteDatabase.isOpen() || iSQLiteDatabase.inTransaction()) {
            return false;
        }
        Triple tripleLIZIZ = LIZIZ(context, iSQLiteDatabase);
        if (((Number) tripleLIZIZ.getThird()).longValue() <= 3 * (((Number) tripleLIZIZ.getFirst()).longValue() + ((Number) tripleLIZIZ.getSecond()).longValue())) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            iSQLiteDatabase.execSQL("vacuum;");
            z = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.ut.VacuumUtils", "doVacuum", "java/lang/Throwable", ProfileManager.VERSION);
            IMMonitor.LIZ.monitorException2(context, th);
            z = false;
        }
        String databaseName = iSQLiteDatabase.getDatabaseName();
        IMLogInternal iMLogInternal = context.getIMLogInternal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doVacuum start,");
        sb.append(databaseName);
        iMLogInternal.i(StringBuilderCache.release(sb));
        Object objP3 = context.LJIJJLI().P3("im_sdk_vacuum_count", 0);
        Intrinsics.checkNotNullExpressionValue(objP3, "getValue(...)");
        int iIntValue = ((Number) objP3).intValue() + 1;
        context.LJIJJLI().W4(Integer.valueOf(iIntValue), "im_sdk_vacuum_count");
        Triple tripleLIZIZ2 = LIZIZ(context, iSQLiteDatabase);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jLongValue = ((Number) tripleLIZIZ.getFirst()).longValue();
        long jLongValue2 = ((Number) tripleLIZIZ2.getFirst()).longValue();
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(context);
        teaEventMonitorBuilder.LIZ = "im_sdk_vacuum_metric";
        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue), "db_size_before");
        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue2), "db_size_after");
        teaEventMonitorBuilder.LIZ(tripleLIZIZ.getThird(), "space_remain_before");
        teaEventMonitorBuilder.LIZ(tripleLIZIZ2.getThird(), "space_remain_after");
        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue - jLongValue2), "db_size_reduced");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(iIntValue), "vacuum_count");
        teaEventMonitorBuilder.LIZ(Long.valueOf(jCurrentTimeMillis2), "vacuum_cost_time");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "vacuum_result");
        teaEventMonitorBuilder.LIZ(from, "from");
        teaEventMonitorBuilder.LJFF();
        context.LJIJJLI().W4(Long.valueOf(jCurrentTimeMillis2), "im_sdk_vacuum_cost_time");
        IMLogInternal iMLogInternal2 = context.getIMLogInternal();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doVacuum end,result=");
        sb2.append(z);
        sb2.append(",costTime=");
        sb2.append(jCurrentTimeMillis2);
        sb2.append(',');
        sb2.append(databaseName);
        iMLogInternal2.i(StringBuilderCache.release(sb2));
        return z;
    }
}

package com.bytedance.im.core.internal.db.schema;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.abtest.DbSchemaCheckAndFixConfig;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DbSchemaChecker extends MultiInstanceBaseObject implements IHandle {
    public final Lazy a;
    public volatile boolean b;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final IImHandler k3() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IImHandler) value;
    }

    public final boolean l3() {
        if (this.b || k3().hasMessages(1)) {
            return true;
        }
        return false;
    }

    public final DbSchemaCheckAndFixConfig i3() {
        DbSchemaCheckAndFixConfig dbSchemaCheckAndFixConfig;
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            dbSchemaCheckAndFixConfig = new DbSchemaCheckAndFixConfig(0, Long.MAX_VALUE, Long.MAX_VALUE, 0);
        } else {
            dbSchemaCheckAndFixConfig = new DbSchemaCheckAndFixConfig(0, 86400000L, 15000L, 5);
        }
        int iLJ = dbSchemaCheckAndFixConfig.LJ();
        SPUtils sPUtils = getSPUtils();
        if (iLJ > sPUtils.a.getInt(sPUtils.f4("db_schema_check_and_fix_config_version"), 0)) {
            SPUtils sPUtils2 = getSPUtils();
            sPUtils2.a.putLong(sPUtils2.f4("db_schema_check_time"), 0L);
            SPUtils sPUtils3 = getSPUtils();
            sPUtils3.a.putInt(sPUtils3.f4("db_schema_repair_count"), 0);
            SPUtils sPUtils4 = getSPUtils();
            sPUtils4.a.putInt(sPUtils4.f4("db_schema_check_and_fix_config_version"), dbSchemaCheckAndFixConfig.LJ());
        }
        return dbSchemaCheckAndFixConfig;
    }

    public final List<BaseDbSchemaProvider> j3() {
        if (getIMDBManager().o3()) {
            List<BaseDbSchemaProvider> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new SplitConvDbSchemaProvider(this.imSdkContext), new SplitInfoDbSchemaProvider(this.imSdkContext));
            Iterator<Integer> it = getIMDBManager().n3().iterator();
            while (it.hasNext()) {
                listMutableListOf.add(new SplitMsgDbSchemaProvider(it.next().intValue(), this.imSdkContext));
            }
            return listMutableListOf;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new ImDbSchemaProvider(this.imSdkContext));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DbSchemaChecker(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS872S0100000_41(this, 63));
    }

    @Override // com.bytedance.im.core.utils.IHandle
    public final void handleMsg(final Message message) {
        Integer numValueOf;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 1) {
            executeWrite("checkAndRepairInner", DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.schema.DbSchemaChecker.handleMsg.1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    String string;
                    boolean z;
                    DbSchemaChecker dbSchemaChecker = DbSchemaChecker.this;
                    Object obj = message.obj;
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    dbSchemaChecker.getClass();
                    try {
                        dbSchemaChecker.logi("DbSchemaChecker", "checkAndRepair start from=".concat(string));
                        SPUtils sPUtils = dbSchemaChecker.getSPUtils();
                        long j = sPUtils.a.getLong(sPUtils.f4("db_schema_check_time"), 0L);
                        SPUtils sPUtils2 = dbSchemaChecker.getSPUtils();
                        sPUtils2.a.putLong(sPUtils2.f4("db_schema_check_time"), Long.valueOf(System.currentTimeMillis()));
                        Iterator<T> it = dbSchemaChecker.j3().iterator();
                        loop0: while (true) {
                            z = false;
                            while (it.hasNext()) {
                                if (dbSchemaChecker.h3((BaseDbSchemaProvider) it.next(), string) || z) {
                                    z = true;
                                }
                            }
                        }
                        if (!z) {
                            SPUtils sPUtils3 = dbSchemaChecker.getSPUtils();
                            sPUtils3.a.putLong(sPUtils3.f4("db_schema_check_time"), Long.valueOf(j));
                        }
                    } finally {
                        try {
                            dbSchemaChecker.b = false;
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                        }
                    }
                    dbSchemaChecker.b = false;
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final boolean g3(String str, boolean z) {
        if (z) {
            return false;
        }
        if (Intrinsics.areEqual(str, "onDbRepaired")) {
            return true;
        }
        int iLIZJ = i3().LIZJ();
        SPUtils sPUtils = getSPUtils();
        if (sPUtils.a.getInt(sPUtils.f4("db_schema_repair_count"), 0) >= iLIZJ) {
            return false;
        }
        return true;
    }

    public static Pair n3(ISQLiteDatabase iSQLiteDatabase, Runnable runnable) {
        try {
            iSQLiteDatabase.beginTransactionNonExclusive();
            runnable.run();
            iSQLiteDatabase.setTransactionSuccessful();
            try {
                iSQLiteDatabase.endTransaction();
            } catch (Throwable th) {
            }
            return new Pair(Boolean.TRUE, null);
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.i.co.in.db.sc.dbs", "runInTransaction", "java/lang/Throwable", ProfileManager.VERSION);
                Pair pair = new Pair(Boolean.FALSE, th2);
                try {
                    iSQLiteDatabase.endTransaction();
                    return pair;
                } catch (Throwable th3) {
                    return pair;
                }
            } catch (Throwable th4) {
                try {
                    iSQLiteDatabase.endTransaction();
                    throw th4;
                } finally {
                    CatcherTrace.reportThrowable(th3, "c.b.i.co.in.db.sc.dbs", "runInTransaction", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0265, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.i.co.in.db.sc.bas36", "gdatsc", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r42.loge("getDatabaseSchema", r4);
        r3 = new com.bytedance.im.core.db.model.DbSchema("", kotlin.collections.MapsKt__MapsKt.emptyMap());
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0186, code lost:
    
        r12 = r14.length() - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x018c, code lost:
    
        if (r12 < 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x018e, code lost:
    
        r19 = r12 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0196, code lost:
    
        if (r14.charAt(r12) != ')') goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0199, code lost:
    
        if (r19 < 0) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x019b, code lost:
    
        r12 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019e, code lost:
    
        r20 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01a0, code lost:
    
        r11 = r20 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a2, code lost:
    
        if (r13 < 0) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a8, code lost:
    
        if (r11 > r14.length()) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01aa, code lost:
    
        r2 = r14.substring(r13, r11);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "substring(...)");
        r3.put(r7, new com.bytedance.im.core.db.model.IndexSchema(r7, r21, kotlin.text.StringsKt__StringsKt.split$default((java.lang.CharSequence) r2, new java.lang.String[]{com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (java.lang.Object) null)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01cf, code lost:
    
        r5.put(r21, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01fc, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x038a A[LOOP:5: B:134:0x0384->B:136:0x038a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03ab A[LOOP:6: B:138:0x03a5->B:140:0x03ab, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042e A[LOOP:8: B:157:0x0428->B:159:0x042e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x044f A[LOOP:9: B:162:0x0449->B:164:0x044f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x046e A[LOOP:10: B:166:0x0468->B:168:0x046e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x048d A[LOOP:11: B:170:0x0487->B:172:0x048d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x054a  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h3(com.bytedance.im.core.internal.db.schema.BaseDbSchemaProvider r42, java.lang.String r43) {
        /*
            Method dump skipped, instructions count: 1792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.schema.DbSchemaChecker.h3(com.bytedance.im.core.internal.db.schema.BaseDbSchemaProvider, java.lang.String):boolean");
    }

    public final void m3(int i, String str, String str2, Throwable th, boolean z) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorDbSchemaFix from=");
        sb.append(str);
        sb.append(", isSuccess=");
        sb.append(z);
        sb.append(", db=");
        sb.append(str2);
        sb.append(", version=");
        sb.append(i);
        sb.append(", errorMsg=");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        logi("DbSchemaChecker", StringBuilderCache.release(sb));
        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_db_schema_repair";
        teaEventMonitorBuilder.LIZ(str, "from");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "is_success");
        teaEventMonitorBuilder.LIZ(str2, "db_name");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "version");
        teaEventMonitorBuilder.LIZIZ(iMPerfMonitor.h3());
        if (th != null) {
            teaEventMonitorBuilder.LIZ(th.getMessage(), "error_msg");
            teaEventMonitorBuilder.LIZ(iMPerfMonitor.j3(th), "error_stack");
        }
        teaEventMonitorBuilder.LJFF();
    }
}

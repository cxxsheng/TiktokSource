package com.ss.android.ugc.aweme.im.sdk.storage.base;

import O.O;
import X.C0FQE;
import X.C1729860v0X;
import X.C1729950v0g;
import X.C1729960v0h;
import X.C1729970v0i;
import X.C1740710vI2;
import X.C1748920vVH;
import X.C1754050vdY;
import X.C1754190vdm;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1849540y7Z;
import X.C1856370yIa;
import X.C1866710yZG;
import X.C1866930yZc;
import X.C194974119t;
import X.C20433614qh;
import X.C20444814sV;
import X.C20446014sh;
import X.C20446914sq;
import X.C20447714sy;
import X.C454390Hl4;
import X.C470940ISb;
import X.C568800MCl;
import X.InterfaceC20447914t0;
import X.InterfaceC559030LpS;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.exp.ImDbEncryptedSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMTabPercentTailOptExp;
import com.ss.android.ugc.aweme.im.abtest.ImDbNullUidFixSettings;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes37.dex */
public final class DBHelper {
    public static String LIZJ;
    public static int LIZLLL;
    public static C20444814sV LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;
    public static final DBHelper LIZ = new DBHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(421));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(420));

    public static String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_biz_");
        sb.append(C0FQE.LIZ());
        sb.append(".db");
        return StringBuilderCache.release(sb);
    }

    public static String LJI() {
        String strLIZ = C0FQE.LIZ();
        if (TextUtils.isEmpty(strLIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[IMDBLog]|[IMUserDb][DBHelper]getPassword, uid invalid: ");
            sb.append(strLIZ);
            IMLog.i(StringBuilderCache.release(sb));
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("byte");
        sb2.append(strLIZ);
        sb2.append("imwcdb");
        sb2.append(strLIZ);
        sb2.append("dance");
        return StringBuilderCache.release(sb2);
    }

    public static void LJIILIIL() {
        C1754050vdY.LJ().LIZ.storeLong("last_relation_full_fetch_time", 0L);
        C1754050vdY.LJ().LJLJJLL(0L);
        C1754270vdu.LJFF().LJJIJIIJIL();
        C1754050vdY.LJ().LIZ.storeLong("key_gif_search_key_pull_ts", 0L);
        C1754050vdY.LJ().LIZ.storeString("key_gif_search_key_pull_version", "");
        C1754050vdY.LJ().LIZIZ.storeLong("fans_group_active_setting_ts", 0L);
    }

    @JvmStatic
    public static final synchronized InterfaceC20447914t0 LJFF() {
        Long longOrNull;
        try {
            C20447714sy.LIZ.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sto1.ba.dbh", "gophel", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.e("[IMDBLog]|[IMUserDb][DBHelper]getOpenHelper", th);
        }
        if (IMTabPercentTailOptExp.LIZ() && ((Boolean) LJII.getValue()).booleanValue() && C470940ISb.LIZ()) {
            StringBuilder sb = new StringBuilder(100);
            StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
            for (int i = 1; i < stackTrace.length; i++) {
                sb.append(stackTrace[i].getClassName());
                sb.append(".");
                sb.append(stackTrace[i].getMethodName());
                sb.append("  lines = ");
                sb.append(stackTrace[i].getLineNumber());
                sb.append("\n");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can not be call in main thread! trace = \n");
            sb2.append(sb.toString());
            IMLog.LIZJ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("can not be call in main thread! trace = ");
            sb3.append(sb.toString());
            throw new Error(StringBuilderCache.release(sb3));
        }
        if (((Boolean) ImDbNullUidFixSettings.LIZ.getValue()).booleanValue() && ((longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(C0FQE.LIZ())) == null || longOrNull.longValue() <= 0)) {
            IMLog2.LIZJ(IMModuleTag.BIZ_DB, "getOpenHelper uid null, uid=" + C0FQE.LIZ());
            return null;
        }
        String strLJ = LJ();
        if (LJ == null) {
            IMLog.i("[IMDBLog]|[IMUserDb][DBHelper]getOpenHelper, create OpenHelper, dbName:" + strLJ);
            LJ = LIZJ(strLJ);
        } else if (!Intrinsics.areEqual(strLJ, LIZJ)) {
            IMLog.i("[IMDBLog]|[IMUserDb][DBHelper]close previous: " + LIZJ + ", create new: " + strLJ + ' ');
            C20444814sV c20444814sV = LJ;
            Intrinsics.checkNotNull(c20444814sV);
            c20444814sV.close();
            LJ = LIZJ(strLJ);
        }
        LIZJ = strLJ;
        return LJ;
    }

    @JvmStatic
    public static final synchronized void LJIILJJIL() {
        File databasePath;
        String strLJ;
        IllegalStateException illegalStateException;
        if (!LJI && C568800MCl.LJ()) {
            boolean z = true;
            LJI = true;
            try {
                databasePath = C1740710vI2.LIZJ().getDatabasePath("db_im_xx");
                strLJ = LJ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sto1.ba.dbh", "trmig1", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e("[IMDBLog]|[IMUserDb][DBHelper]migrate error", th);
                LJIIIZ(th);
            }
            if (databasePath != null && databasePath.exists() && databasePath.isFile()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[IMDBLog]|[IMUserDb][DBHelper]migrate start, oldFile:");
                sb.append(databasePath.getAbsolutePath());
                sb.append(" , newDbName:");
                sb.append(strLJ);
                IMLog.i(StringBuilderCache.release(sb));
                File parentFile = databasePath.getParentFile();
                Intrinsics.checkNotNull(parentFile);
                if (!new File(parentFile, strLJ).exists()) {
                    File[] fileArrListFiles = parentFile.listFiles();
                    Intrinsics.checkNotNull(fileArrListFiles);
                    int length = fileArrListFiles.length;
                    int i = 0;
                    while (true) {
                        illegalStateException = null;
                        if (i >= length) {
                            break;
                        }
                        File file = fileArrListFiles[i];
                        String name = file.getName();
                        Intrinsics.checkNotNull(name);
                        if (StringsKt__StringsJVMKt.startsWith$default(name, "db_im_xx", false, 2, null)) {
                            String strReplace$default = StringsKt__StringsJVMKt.replace$default(name, "db_im_xx", strLJ, false, 4, (Object) null);
                            boolean zRenameTo = file.renameTo(new File(parentFile, strReplace$default));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[IMDBLog]|[IMUserDb][DBHelper]migrate:");
                            sb2.append(name);
                            sb2.append(" -> ");
                            sb2.append(strReplace$default);
                            sb2.append(", result:");
                            sb2.append(zRenameTo);
                            IMLog.i(StringBuilderCache.release(sb2));
                            if (!zRenameTo) {
                                z = false;
                            }
                        }
                        i++;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[IMDBLog]|[IMUserDb][DBHelper]migrate end, isSuccess:");
                    sb3.append(z);
                    IMLog.i(StringBuilderCache.release(sb3));
                    if (!z) {
                        illegalStateException = new IllegalStateException("rename failed");
                    }
                    LJIIIZ(illegalStateException);
                    return;
                }
                "double db exist".toString();
                throw new IllegalStateException("double db exist");
            }
            IMLog.i("[IMDBLog]|[IMUserDb][DBHelper]migrate end, oldFile not exist");
        }
    }

    public static void LIZLLL(C20446014sh c20446014sh) {
        if (c20446014sh != null) {
            c20446014sh.execSQL(C194974119t.LJIIIIZZ());
            c20446014sh.execSQL(C1856370yIa.LIZIZ());
            c20446014sh.execSQL(C20446914sq.LIZ());
            c20446014sh.execSQL(C1729970v0i.LIZIZ());
            c20446014sh.execSQL(C1729860v0X.LJ());
            c20446014sh.execSQL(C1729960v0h.LIZ());
            c20446014sh.execSQL(C1729950v0g.LIZ());
            c20446014sh.execSQL(C1748920vVH.LIZJ());
        }
    }

    public static void LJIIIZ(Throwable th) {
        String str;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        String str2 = ProfileManager.VERSION;
        if (th != null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("is_success", str);
        if (!C568800MCl.LJFF()) {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_main", str2);
        if (th != null) {
            c1849320y7D.LJJIFFI("error_msg", th.getMessage());
        }
        C1866710yZG.LJFF("im_biz_db_migrate", c1849320y7D.builder());
    }

    public static void LJIIJ(C20446014sh c20446014sh) {
        LIZLLL(c20446014sh);
        SearchUtils.LJIIIZ("onCreate");
        Iterator it = ((ArrayList) C1849540y7Z.LIZJ()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (c20446014sh != null) {
                c20446014sh.execSQL(str);
            }
        }
        Iterator it2 = new ArrayList().iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (c20446014sh != null) {
                c20446014sh.execSQL(str2);
            }
        }
        if (c20446014sh != null) {
            try {
                c20446014sh.execSQL("CREATE TABLE IF NOT EXISTS " + ("create_time_" + System.currentTimeMillis()) + "(id INTEGER PRIMARY KEY)");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sto1.ba.dbh", "recdbcti", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.BIZ_DB, "recordDbCreateTime", th);
            }
        }
    }

    public static C20444814sV LIZJ(String str) throws JSONException {
        boolean z;
        C20444814sV c20444814sV;
        String str2;
        File databasePath;
        File databasePath2;
        C1754190vdm.LIZ.LIZ();
        LJIILJJIL();
        LIZJ = str;
        boolean zIsOpen = false;
        if (TextUtils.isEmpty(LJI())) {
            IMLog.i("[IMDBLog]|[IMUserDb][DBHelper]password is empty");
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[IMDBLog]|[IMUserDb][DBHelper]createOpenHelper isUseEncryptedDb=");
        sb.append(z);
        sb.append(",dbName=");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        if (z) {
            LJFF = true;
            Context context = (Context) LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(context, "<get-mContext>(...)");
            c20444814sV = new C20444814sV(context, str, LJI());
            if (!C1754050vdY.LJ().LJJLIIIJ()) {
                C1754050vdY.LJ().LJJLL(true);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[IMDBLog]|[IMUserDb][DBHelper]createOpenHelper forceFullFetch, isEncrypted:");
                sb2.append(LJFF);
                IMLog.i(StringBuilderCache.release(sb2));
                LJIILIIL();
            }
            if (ImDbEncryptedSetting.isAllowDeleteOldMsgDb()) {
                C1866930yZc.LIZ().getClass();
                if (C20433614qh.LIZJ() != null) {
                    C1866930yZc.LIZ().getClass();
                    Context contextLIZJ = C20433614qh.LIZJ();
                    if (contextLIZJ != null && (databasePath = contextLIZJ.getDatabasePath(str)) != null && databasePath.exists()) {
                        C1866930yZc.LIZ().getClass();
                        if (C20433614qh.LIZJ() != null) {
                            C1866930yZc.LIZ().getClass();
                            Context contextLIZJ2 = C20433614qh.LIZJ();
                            if (contextLIZJ2 != null && (databasePath2 = contextLIZJ2.getDatabasePath(str)) != null && databasePath2.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(databasePath2);
                            }
                        }
                    }
                }
            }
        } else {
            LJFF = false;
            Context context2 = (Context) LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(context2, "<get-mContext>(...)");
            c20444814sV = new C20444814sV(context2, str);
            if (C1754050vdY.LJ().LJJLIIIJ()) {
                C1754050vdY.LJ().LJJLL(false);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[IMDBLog]|[IMUserDb][DBHelper]createOpenHelper forceFullFetch, isEncrypted:");
                sb3.append(LJFF);
                IMLog.i(StringBuilderCache.release(sb3));
                LJIILIIL();
            }
        }
        C20446014sh c20446014shLIZ = c20444814sV.LIZ();
        if (c20446014shLIZ != null) {
            zIsOpen = c20446014shLIZ.isOpen();
        }
        C1754050vdY.LJ().LIZ.storeBoolean("con_db_encrypt_statue", LJFF);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[IMDBLog]|[IMUserDb][DBHelper]createOpenHelper, isDbCanOpen:");
        sb4.append(zIsOpen);
        sb4.append(" isEncrypted:");
        sb4.append(LJFF);
        IMLog.i(StringBuilderCache.release(sb4));
        if (zIsOpen) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        C454390Hl4.LIZ("im_db_create_helper", str2, null, "wcdb", z);
        return c20444814sV;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000a A[PHI: r5
      0x000a: PHI (r5v6 com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl) = 
      (r5v0 com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl)
      (r5v1 com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl)
      (r5v1 com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl)
     binds: [B:3:0x0007, B:7:0x0012, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(X.C20446014sh r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "columnName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6 = 1
            r5 = 0
            if (r7 == 0) goto La
            goto Lc
        La:
            r6 = 0
            goto L21
        Lc:
            java.lang.String r0 = "SELECT * FROM SIMPLE_USER LIMIT 0"
            com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl r5 = r7.LIZ(r0)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L68
            if (r5 == 0) goto La
            java.lang.Integer r0 = r5.getColumnIndex(r8)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L68
            if (r0 == 0) goto L21
            int r1 = r0.intValue()     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L68
            r0 = -1
            if (r1 == r0) goto La
        L21:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L68
            r1.<init>()     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L68
            r1.append(r8)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L68
            java.lang.String r0 = " isColumnExist... result="
            r1.append(r0)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L68
            r1.append(r6)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L68
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L68
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L68
            if (r5 == 0) goto L67
            goto L64
        L3b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.sto1.ba.dbh"
            java.lang.String r2 = "iscol4exi1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L68
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68
            r1.<init>()     // Catch: java.lang.Throwable -> L68
            r1.append(r8)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = " isColumnExist... e="
            r1.append(r0)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> L68
            r1.append(r0)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L68
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)     // Catch: java.lang.Throwable -> L68
            if (r5 == 0) goto L67
        L64:
            r5.close()
        L67:
            return r6
        L68:
            r0 = move-exception
            if (r5 == 0) goto L6e
            r5.close()
        L6e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.storage.base.DBHelper.LJII(X.14sh, java.lang.String):boolean");
    }

    public static void LJIIIIZZ(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[IMDBLog]|[IMUserDb][DBHelper]onDowngrade: ");
        sb.append(LIZJ);
        sb.append(", [");
        sb.append(i);
        sb.append(" -> ");
        sb.append(i2);
        sb.append("], ");
        sb.append(LIZLLL);
        sb.append(", ");
        sb.append(i3);
        IMLog.i(StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(i);
        sb2.append(',');
        sb2.append(i2);
        sb2.append(']');
        map.put("error_stack", StringBuilderCache.release(sb2));
        map.put("count", Integer.valueOf(LIZLLL));
        map.put("status", Integer.valueOf(i3));
        C568800MCl.LJIIIZ("im_db_downgrade_error", null, "im_event", map);
    }

    public static void LJIIJJI(C20446014sh c20446014sh, int i, int i2) {
        String str;
        LIZLLL++;
        Lazy lazy = LIZIZ;
        if (lazy.getValue() != null && (str = LIZJ) != null && str.length() != 0) {
            try {
                Context context = (Context) lazy.getValue();
                if (context != null) {
                    context.deleteDatabase(LIZJ);
                }
                LIZLLL(c20446014sh);
                if (LIZLLL <= 1) {
                    C1754270vdu.LJFF().LJJIJIIJIL();
                }
                LJIIIIZZ(i, i2, 1);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbh", "odow2", "java/lang/Exception", ProfileManager.VERSION);
                LJIIIIZZ(i, i2, 0);
                throw new RuntimeException("SQLiteException, Can't downgrade database from version " + i + " to " + i2 + " and recover failed", e);
            }
        }
        LJIIIIZZ(i, i2, 0);
        throw new RuntimeException("SQLiteException, Can't downgrade database from version " + i + " to " + i2 + " and recover failed");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x030d A[Catch: all -> 0x05d4, TRY_ENTER, TryCatch #0 {all -> 0x05d4, blocks: (B:5:0x0027, B:45:0x019e, B:46:0x01c6, B:48:0x01dc, B:49:0x01e3, B:51:0x0200, B:52:0x0207, B:67:0x02b1, B:142:0x05ba, B:141:0x05a6, B:138:0x0598, B:140:0x059f, B:137:0x057f, B:136:0x051b, B:135:0x0502, B:134:0x04e9, B:133:0x049e, B:132:0x0489, B:130:0x045a, B:129:0x0441, B:128:0x0428, B:127:0x040f, B:126:0x03f6, B:125:0x03dd, B:122:0x03b9, B:124:0x03c6, B:118:0x0397, B:120:0x039e, B:121:0x03a5, B:117:0x037c, B:114:0x0358, B:116:0x0365, B:113:0x0335, B:112:0x030d, B:66:0x0284, B:65:0x025c, B:64:0x0248, B:63:0x0234, B:44:0x0190, B:43:0x0184, B:41:0x016e, B:40:0x0132, B:39:0x011e, B:38:0x010a, B:37:0x00a6, B:36:0x007e), top: B:147:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0365 A[Catch: all -> 0x05d4, TryCatch #0 {all -> 0x05d4, blocks: (B:5:0x0027, B:45:0x019e, B:46:0x01c6, B:48:0x01dc, B:49:0x01e3, B:51:0x0200, B:52:0x0207, B:67:0x02b1, B:142:0x05ba, B:141:0x05a6, B:138:0x0598, B:140:0x059f, B:137:0x057f, B:136:0x051b, B:135:0x0502, B:134:0x04e9, B:133:0x049e, B:132:0x0489, B:130:0x045a, B:129:0x0441, B:128:0x0428, B:127:0x040f, B:126:0x03f6, B:125:0x03dd, B:122:0x03b9, B:124:0x03c6, B:118:0x0397, B:120:0x039e, B:121:0x03a5, B:117:0x037c, B:114:0x0358, B:116:0x0365, B:113:0x0335, B:112:0x030d, B:66:0x0284, B:65:0x025c, B:64:0x0248, B:63:0x0234, B:44:0x0190, B:43:0x0184, B:41:0x016e, B:40:0x0132, B:39:0x011e, B:38:0x010a, B:37:0x00a6, B:36:0x007e), top: B:147:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x039e A[Catch: all -> 0x05d4, TryCatch #0 {all -> 0x05d4, blocks: (B:5:0x0027, B:45:0x019e, B:46:0x01c6, B:48:0x01dc, B:49:0x01e3, B:51:0x0200, B:52:0x0207, B:67:0x02b1, B:142:0x05ba, B:141:0x05a6, B:138:0x0598, B:140:0x059f, B:137:0x057f, B:136:0x051b, B:135:0x0502, B:134:0x04e9, B:133:0x049e, B:132:0x0489, B:130:0x045a, B:129:0x0441, B:128:0x0428, B:127:0x040f, B:126:0x03f6, B:125:0x03dd, B:122:0x03b9, B:124:0x03c6, B:118:0x0397, B:120:0x039e, B:121:0x03a5, B:117:0x037c, B:114:0x0358, B:116:0x0365, B:113:0x0335, B:112:0x030d, B:66:0x0284, B:65:0x025c, B:64:0x0248, B:63:0x0234, B:44:0x0190, B:43:0x0184, B:41:0x016e, B:40:0x0132, B:39:0x011e, B:38:0x010a, B:37:0x00a6, B:36:0x007e), top: B:147:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03c6 A[Catch: all -> 0x05d4, TryCatch #0 {all -> 0x05d4, blocks: (B:5:0x0027, B:45:0x019e, B:46:0x01c6, B:48:0x01dc, B:49:0x01e3, B:51:0x0200, B:52:0x0207, B:67:0x02b1, B:142:0x05ba, B:141:0x05a6, B:138:0x0598, B:140:0x059f, B:137:0x057f, B:136:0x051b, B:135:0x0502, B:134:0x04e9, B:133:0x049e, B:132:0x0489, B:130:0x045a, B:129:0x0441, B:128:0x0428, B:127:0x040f, B:126:0x03f6, B:125:0x03dd, B:122:0x03b9, B:124:0x03c6, B:118:0x0397, B:120:0x039e, B:121:0x03a5, B:117:0x037c, B:114:0x0358, B:116:0x0365, B:113:0x0335, B:112:0x030d, B:66:0x0284, B:65:0x025c, B:64:0x0248, B:63:0x0234, B:44:0x0190, B:43:0x0184, B:41:0x016e, B:40:0x0132, B:39:0x011e, B:38:0x010a, B:37:0x00a6, B:36:0x007e), top: B:147:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0489 A[Catch: all -> 0x05d4, TryCatch #0 {all -> 0x05d4, blocks: (B:5:0x0027, B:45:0x019e, B:46:0x01c6, B:48:0x01dc, B:49:0x01e3, B:51:0x0200, B:52:0x0207, B:67:0x02b1, B:142:0x05ba, B:141:0x05a6, B:138:0x0598, B:140:0x059f, B:137:0x057f, B:136:0x051b, B:135:0x0502, B:134:0x04e9, B:133:0x049e, B:132:0x0489, B:130:0x045a, B:129:0x0441, B:128:0x0428, B:127:0x040f, B:126:0x03f6, B:125:0x03dd, B:122:0x03b9, B:124:0x03c6, B:118:0x0397, B:120:0x039e, B:121:0x03a5, B:117:0x037c, B:114:0x0358, B:116:0x0365, B:113:0x0335, B:112:0x030d, B:66:0x0284, B:65:0x025c, B:64:0x0248, B:63:0x0234, B:44:0x0190, B:43:0x0184, B:41:0x016e, B:40:0x0132, B:39:0x011e, B:38:0x010a, B:37:0x00a6, B:36:0x007e), top: B:147:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x059f A[Catch: all -> 0x05d4, TryCatch #0 {all -> 0x05d4, blocks: (B:5:0x0027, B:45:0x019e, B:46:0x01c6, B:48:0x01dc, B:49:0x01e3, B:51:0x0200, B:52:0x0207, B:67:0x02b1, B:142:0x05ba, B:141:0x05a6, B:138:0x0598, B:140:0x059f, B:137:0x057f, B:136:0x051b, B:135:0x0502, B:134:0x04e9, B:133:0x049e, B:132:0x0489, B:130:0x045a, B:129:0x0441, B:128:0x0428, B:127:0x040f, B:126:0x03f6, B:125:0x03dd, B:122:0x03b9, B:124:0x03c6, B:118:0x0397, B:120:0x039e, B:121:0x03a5, B:117:0x037c, B:114:0x0358, B:116:0x0365, B:113:0x0335, B:112:0x030d, B:66:0x0284, B:65:0x025c, B:64:0x0248, B:63:0x0234, B:44:0x0190, B:43:0x0184, B:41:0x016e, B:40:0x0132, B:39:0x011e, B:38:0x010a, B:37:0x00a6, B:36:0x007e), top: B:147:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0184 A[Catch: all -> 0x05d4, TryCatch #0 {all -> 0x05d4, blocks: (B:5:0x0027, B:45:0x019e, B:46:0x01c6, B:48:0x01dc, B:49:0x01e3, B:51:0x0200, B:52:0x0207, B:67:0x02b1, B:142:0x05ba, B:141:0x05a6, B:138:0x0598, B:140:0x059f, B:137:0x057f, B:136:0x051b, B:135:0x0502, B:134:0x04e9, B:133:0x049e, B:132:0x0489, B:130:0x045a, B:129:0x0441, B:128:0x0428, B:127:0x040f, B:126:0x03f6, B:125:0x03dd, B:122:0x03b9, B:124:0x03c6, B:118:0x0397, B:120:0x039e, B:121:0x03a5, B:117:0x037c, B:114:0x0358, B:116:0x0365, B:113:0x0335, B:112:0x030d, B:66:0x0284, B:65:0x025c, B:64:0x0248, B:63:0x0234, B:44:0x0190, B:43:0x0184, B:41:0x016e, B:40:0x0132, B:39:0x011e, B:38:0x010a, B:37:0x00a6, B:36:0x007e), top: B:147:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01dc A[Catch: all -> 0x05d4, TryCatch #0 {all -> 0x05d4, blocks: (B:5:0x0027, B:45:0x019e, B:46:0x01c6, B:48:0x01dc, B:49:0x01e3, B:51:0x0200, B:52:0x0207, B:67:0x02b1, B:142:0x05ba, B:141:0x05a6, B:138:0x0598, B:140:0x059f, B:137:0x057f, B:136:0x051b, B:135:0x0502, B:134:0x04e9, B:133:0x049e, B:132:0x0489, B:130:0x045a, B:129:0x0441, B:128:0x0428, B:127:0x040f, B:126:0x03f6, B:125:0x03dd, B:122:0x03b9, B:124:0x03c6, B:118:0x0397, B:120:0x039e, B:121:0x03a5, B:117:0x037c, B:114:0x0358, B:116:0x0365, B:113:0x0335, B:112:0x030d, B:66:0x0284, B:65:0x025c, B:64:0x0248, B:63:0x0234, B:44:0x0190, B:43:0x0184, B:41:0x016e, B:40:0x0132, B:39:0x011e, B:38:0x010a, B:37:0x00a6, B:36:0x007e), top: B:147:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0200 A[Catch: all -> 0x05d4, TryCatch #0 {all -> 0x05d4, blocks: (B:5:0x0027, B:45:0x019e, B:46:0x01c6, B:48:0x01dc, B:49:0x01e3, B:51:0x0200, B:52:0x0207, B:67:0x02b1, B:142:0x05ba, B:141:0x05a6, B:138:0x0598, B:140:0x059f, B:137:0x057f, B:136:0x051b, B:135:0x0502, B:134:0x04e9, B:133:0x049e, B:132:0x0489, B:130:0x045a, B:129:0x0441, B:128:0x0428, B:127:0x040f, B:126:0x03f6, B:125:0x03dd, B:122:0x03b9, B:124:0x03c6, B:118:0x0397, B:120:0x039e, B:121:0x03a5, B:117:0x037c, B:114:0x0358, B:116:0x0365, B:113:0x0335, B:112:0x030d, B:66:0x0284, B:65:0x025c, B:64:0x0248, B:63:0x0234, B:44:0x0190, B:43:0x0184, B:41:0x016e, B:40:0x0132, B:39:0x011e, B:38:0x010a, B:37:0x00a6, B:36:0x007e), top: B:147:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0234 A[Catch: all -> 0x05d4, TRY_ENTER, TryCatch #0 {all -> 0x05d4, blocks: (B:5:0x0027, B:45:0x019e, B:46:0x01c6, B:48:0x01dc, B:49:0x01e3, B:51:0x0200, B:52:0x0207, B:67:0x02b1, B:142:0x05ba, B:141:0x05a6, B:138:0x0598, B:140:0x059f, B:137:0x057f, B:136:0x051b, B:135:0x0502, B:134:0x04e9, B:133:0x049e, B:132:0x0489, B:130:0x045a, B:129:0x0441, B:128:0x0428, B:127:0x040f, B:126:0x03f6, B:125:0x03dd, B:122:0x03b9, B:124:0x03c6, B:118:0x0397, B:120:0x039e, B:121:0x03a5, B:117:0x037c, B:114:0x0358, B:116:0x0365, B:113:0x0335, B:112:0x030d, B:66:0x0284, B:65:0x025c, B:64:0x0248, B:63:0x0234, B:44:0x0190, B:43:0x0184, B:41:0x016e, B:40:0x0132, B:39:0x011e, B:38:0x010a, B:37:0x00a6, B:36:0x007e), top: B:147:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C20446014sh r11, int r12, int r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.storage.base.DBHelper.LJIIL(X.14sh, int, int):void");
    }

    public static void LIZ(C20446014sh c20446014sh, String tableName, String key, String type, String defaultValue) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        try {
            String strC = O.C("alter table ", tableName, " add column ", key, ' ', type);
            if (defaultValue.length() > 0) {
                new StringBuilder();
                strC = O.C(strC, " default ", defaultValue);
            }
            if (c20446014sh != null) {
                c20446014sh.execSQL(strC);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.ba.dbh", "altsaf2", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("DBHelper", e);
        }
    }
}

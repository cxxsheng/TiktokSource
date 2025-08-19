package com.bytedance.im.core.internal.db.base;

import O.O;
import X.C20443714sK;
import X.C20443814sL;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.IMMsgEncryptedDBConfig;
import com.bytedance.im.core.client.callback.OnImDbMigrateListener;
import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.model.TriggerSchema;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.bytedance.im.core.exp.ImDbSettings;
import com.bytedance.im.core.exp.ImSdkCloseDBAndCleanOpenHelperExp;
import com.bytedance.im.core.exp.ImSdkDbUpgradeOptSettings;
import com.bytedance.im.core.exp.ImSdkEnableAutoVacuumExp;
import com.bytedance.im.core.internal.db.kv.KVDBMigration;
import com.bytedance.im.core.internal.db.migrate.AbsDBMigration;
import com.bytedance.im.core.internal.db.wcdb.LocalWcdb2OpenHelper;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.internal.utils.VacuumUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.search.split.FtsSplitExpHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class IMDBHelper extends SingleDaoProvider implements IIMSdkDBHelper {
    public final DbType p;
    public volatile boolean q;
    public volatile boolean r;
    public final List<OnImDbMigrateListener> s;

    /* renamed from: t, reason: collision with root package name */
    public String f7841t;
    public volatile IOpenHelper u;

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final int getDBVersion() {
        return 71;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getDbName() {
        return this.f7841t;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final boolean isDbMigrating() {
        return this.r;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final boolean isEncrypt() {
        return this.q;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final synchronized void closeDatabaseConnection() {
        if (this.u != null) {
            this.u.close();
        }
    }

    public final boolean F3() {
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        IMMsgEncryptedDBConfig iMMsgEncryptedDBConfig = new IMMsgEncryptedDBConfig(false);
        aBSettingsManager.getClass();
        ((IMMsgEncryptedDBConfig) ABSettingsManager.LIZLLL(context, "im_db_encrypted", iMMsgEncryptedDBConfig, false)).getEncryptedEnable();
        return false;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getDBNameMayEncrypted() {
        if (this.q) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encrypted_");
            sb.append(this.f7841t);
            return StringBuilderCache.release(sb);
        }
        return this.f7841t;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getOldDBNameMayEncrypted() {
        if (this.q) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encrypted_");
            sb.append(A3());
            return StringBuilderCache.release(sb);
        }
        return A3();
    }

    public final String E3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create_time_");
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE TABLE IF NOT EXISTS ");
        sb2.append(strRelease);
        sb2.append("(id INTEGER)");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final synchronized ISQLiteDatabase getDatabase() {
        IOpenHelper iOpenHelperC3 = C3();
        if (iOpenHelperC3 == null) {
            return null;
        }
        ISQLiteDatabase iWritableDatabase = iOpenHelperC3.getIWritableDatabase();
        ((AbsDBMigration) getInstance(KVDBMigration.class)).v3(new C20443814sL(iWritableDatabase), new C20443714sK(this), enableKVSplit());
        return iWritableDatabase;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void onMigrateStart() {
        this.r = true;
        synchronized (this.s) {
            if (!((ArrayList) this.s).isEmpty()) {
                Iterator it = ((ArrayList) this.s).iterator();
                while (it.hasNext()) {
                    ((OnImDbMigrateListener) it.next()).onMigrateStart();
                }
            }
        }
    }

    public final String A3() {
        String str = this.f7841t;
        if (str != null) {
            return str;
        }
        long uid = getUid();
        if (getDebugConfigUtils().isDebug() && getSPUtils().r3() > 0) {
            uid = getSPUtils().r3();
        }
        if (uid <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[IMDBLog]|[IMMsgDb][IMDBHelper]uid invalid: ");
            sb.append(uid);
            logi(StringBuilderCache.release(sb));
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(uid);
        sb2.append("_im.db");
        String strRelease = StringBuilderCache.release(sb2);
        if (!getIMClient().getBridge().isMainProcess()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sub_");
            sb3.append(strRelease);
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final Long getFreeSpaceMayEncrypted() {
        File fileB3;
        String dBNameMayEncrypted = getDBNameMayEncrypted();
        try {
            if (getIMClient().getContext() != null && (fileB3 = B3(dBNameMayEncrypted)) != null) {
                return Long.valueOf(getCommonUtil().convertToKB(fileB3.getFreeSpace()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.imd", "gfre3spa2may1enc4", "java/lang/Exception", ProfileManager.VERSION);
            loge("getFreeSpaceMayEncrypted", e.getMessage());
        }
        return 0L;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getPassword() {
        long uid = getUid();
        if (getDebugConfigUtils().isDebug() && getSPUtils().r3() > 0) {
            uid = getSPUtils().r3();
        }
        if (uid <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[IMDBLog]|[IMMsgDb][IMDBHelper]getPassword, uid invalid: ");
            sb.append(uid);
            logi(StringBuilderCache.release(sb));
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("byte");
        sb2.append(uid);
        sb2.append("imwcdb");
        sb2.append(uid);
        sb2.append("dance");
        return StringBuilderCache.release(sb2);
    }

    public final synchronized IOpenHelper C3() {
        String strA3 = A3();
        if (TextUtils.isEmpty(strA3)) {
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_fatal_event";
            teaEventMonitorBuilder.LIZ("null_uid", Scene.SCENE_SERVICE);
            teaEventMonitorBuilder.LJFF();
            loge(O.C("[IMDBLog]|[IMMsgDb][IMDBHelper]getOpenHelper, db name invalid, currentDB=", strA3));
            return null;
        }
        getMainThreadReporter().g3();
        try {
            getHuoshanHook().i3(strA3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.ba.imd", "gophel", "java/lang/Throwable", ProfileManager.VERSION);
            loge("[IMDBLog]|[IMMsgDb][IMDBHelper]NormalDB getOpenHelper exception", th);
            getReportManager().l3("getOpenHelper", th, null, this.p);
        }
        if (this.u == null) {
            logi(O.C("[IMDBLog]|[IMMsgDb][IMDBHelper]getOpenHelper, create new:", strA3));
            this.u = x3(strA3, false);
            return this.u;
        }
        if (strA3.equals(this.f7841t)) {
            F3();
            return this.u;
        }
        logi(O.C("[IMDBLog]|[IMMsgDb][IMDBHelper]close previous:", this.f7841t, ", create new:", strA3));
        this.u.close();
        this.u = x3(strA3, false);
        return this.u;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void checkAndDelSaaSHistoryDB() {
        SPUtils sPUtils = getSPUtils();
        if (sPUtils.a.getBoolean(sPUtils.f4("delete_saas_history_db"), false)) {
            return;
        }
        logi("[IMDBLog]|[IMMsgDb][IMDBHelper]checkAndDelSaaSHistoryDB start");
        ISQLiteDatabase database = getDatabase();
        if (database == null || !database.isOpen()) {
            if (this.u != null) {
                this.u.close();
            }
            String dbName = getDbName();
            if (!TextUtils.isEmpty(getPassword())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("encrypted_");
                sb.append(dbName);
                dbName = StringBuilderCache.release(sb);
            }
            if (TextUtils.isEmpty(dbName) || getIMClient().getContext() == null) {
                return;
            }
            File fileB3 = B3(dbName);
            if (fileB3 != null && fileB3.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileB3);
                getSPUtils().i3(null);
            }
            this.u = null;
        }
        SPUtils sPUtils2 = getSPUtils();
        sPUtils2.a.putBoolean(sPUtils2.f4("delete_saas_history_db"), true);
        logi("[IMDBLog]|[IMMsgDb][IMDBHelper]checkAndDelSaaSHistoryDB end");
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void close() {
        IOpenHelper iOpenHelper = this.u;
        if (iOpenHelper != null) {
            iOpenHelper.close();
        }
        ImSdkCloseDBAndCleanOpenHelperExp imSdkCloseDBAndCleanOpenHelperExp = ImSdkCloseDBAndCleanOpenHelperExp.LIZ;
        IMSdkContext iMSdkContext = this.imSdkContext;
        imSdkCloseDBAndCleanOpenHelperExp.getClass();
        if (ImSdkCloseDBAndCleanOpenHelperExp.LIZ(iMSdkContext)) {
            this.u = null;
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final Pair<Long, Long> getDBAndWalFileSize() {
        String dBNameMayEncrypted = getDBNameMayEncrypted();
        long jConvertToKB = 0;
        if (getIMClient().getContext() == null) {
            return new Pair<>(0L, 0L);
        }
        try {
            File fileB3 = B3(dBNameMayEncrypted);
            if (fileB3 != null && fileB3.exists() && fileB3.isFile()) {
                long jConvertToKB2 = getCommonUtil().convertToKB(fileB3.length());
                String parent = fileB3.getParent();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(dBNameMayEncrypted);
                sb.append("-wal");
                File file = new File(parent, StringBuilderCache.release(sb));
                if (file.exists() && file.isFile()) {
                    jConvertToKB = getCommonUtil().convertToKB(file.length());
                }
                return new Pair<>(Long.valueOf(jConvertToKB2), Long.valueOf(jConvertToKB));
            }
            return new Pair<>(0L, 0L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.imd", "gdbfisiwdbna", "java/lang/Exception", ProfileManager.VERSION);
            loge("getDBFileSizeWithDbName", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return new Pair<>(0L, 0L);
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final DbSchema getDbSchema() {
        HashMap map = new HashMap();
        TableSchema tableSchema = j3().getTableSchema();
        map.put(tableSchema.LIZ, tableSchema);
        TableSchema tableSchema2 = k3().getTableSchema();
        map.put(tableSchema2.LIZ, tableSchema2);
        TableSchema tableSchema3 = m3().getTableSchema();
        map.put(tableSchema3.LIZ, tableSchema3);
        TableSchema tableSchema4 = l3().getTableSchema();
        map.put(tableSchema4.LIZ, tableSchema4);
        TableSchema tableSchema5 = p3().getTableSchema();
        map.put(tableSchema5.LIZ, tableSchema5);
        TableSchema tableSchema6 = r3().getTableSchema();
        map.put(tableSchema6.LIZ, tableSchema6);
        TableSchema tableSchema7 = t3().getTableSchema();
        map.put(tableSchema7.LIZ, tableSchema7);
        TableSchema tableSchema8 = s3().getTableSchema();
        map.put(tableSchema8.LIZ, tableSchema8);
        TableSchema tableSchema9 = u3().getTableSchema();
        map.put(tableSchema9.LIZ, tableSchema9);
        TableSchema tableSchema10 = n3().getTableSchema();
        map.put(tableSchema10.LIZ, tableSchema10);
        TableSchema tableSchema11 = o3().getTableSchema();
        map.put(tableSchema11.LIZ, tableSchema11);
        TableSchema tableSchema12 = v3().getTableSchema();
        map.put(tableSchema12.LIZ, tableSchema12);
        TableSchema tableSchema13 = q3().getTableSchema();
        map.put(tableSchema13.LIZ, tableSchema13);
        TableSchema tableSchema14 = g3().getTableSchema();
        map.put(tableSchema14.LIZ, tableSchema14);
        TableSchema tableSchema15 = h3().getTableSchema();
        map.put(tableSchema15.LIZ, tableSchema15);
        String str = this.f7841t;
        if (str == null) {
            str = "";
        }
        return new DbSchema(str, map);
    }

    public final UseEncryptedDb G3() {
        File fileB3;
        Boolean bool;
        String str = this.f7841t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypted_");
        sb.append(this.f7841t);
        String strRelease = StringBuilderCache.release(sb);
        String password = getPassword();
        getIMClient().getOptions().passWord = password;
        if (TextUtils.isEmpty(password)) {
            logi("[IMDBLog]|[IMMsgDb][IMDBHelper]password is empty");
            return new UseEncryptedDb(this, false, false);
        }
        if (D3(strRelease).booleanValue()) {
            logi("[IMDBLog]|[IMMsgDb][IMDBHelper]encrypted db exist!");
            SPUtils sPUtils = getSPUtils();
            if (sPUtils.a.getBoolean(sPUtils.f4("key_msg_db_migrate_start"), false)) {
                SPUtils sPUtils2 = getSPUtils();
                if (sPUtils2.a.getBoolean(sPUtils2.f4("msg_db_migrate_success"), false)) {
                    logi("[IMDBLog]|[IMMsgDb][IMDBHelper]migrate success,direct use encrypted db!");
                    return new UseEncryptedDb(this, true, false);
                }
                logi("[IMDBLog]|[IMMsgDb][IMDBHelper]migrate fail,delete encrypted db file!");
                y3(strRelease);
            } else {
                logi("[IMDBLog]|[IMMsgDb][IMDBHelper]direct use encrypted db!");
                return new UseEncryptedDb(this, true, false);
            }
        }
        if (D3(str).booleanValue()) {
            logi("[IMDBLog]|[IMMsgDb][IMDBHelper]unencrypted db exist, need migrate!");
            if (getIMClient().getContext() == null || (fileB3 = B3(str)) == null || !fileB3.exists() || fileB3.length() > ImDbSettings.LIZ(this.imSdkContext).getMigrateDbSizeLimit() || fileB3.getFreeSpace() < fileB3.length() * ImDbSettings.LIZ(this.imSdkContext).getMigrateFreeSpaceLimit()) {
                bool = Boolean.FALSE;
            } else {
                bool = Boolean.TRUE;
            }
            if (bool.booleanValue()) {
                logi("[IMDBLog]|[IMMsgDb][IMDBHelper]allow migrate!");
                return new UseEncryptedDb(this, true, true);
            }
            logi("[IMDBLog]|[IMMsgDb][IMDBHelper]migrate not allowed");
            return new UseEncryptedDb(this, false, false);
        }
        logi("[IMDBLog]|[IMMsgDb][IMDBHelper]unencrypted db not exist, direct use encrypted db!");
        return new UseEncryptedDb(this, true, false);
    }

    public final File B3(String str) {
        if (getIMClient().getContext() != null && !TextUtils.isEmpty(str)) {
            return getIMClient().getContext().getDatabasePath(str);
        }
        return null;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final boolean F0(String str) {
        ImSdkEnableAutoVacuumExp imSdkEnableAutoVacuumExp = ImSdkEnableAutoVacuumExp.LIZ;
        IMSdkContext iMSdkContext = this.imSdkContext;
        imSdkEnableAutoVacuumExp.getClass();
        if (ImSdkEnableAutoVacuumExp.LIZ(iMSdkContext)) {
            return true;
        }
        VacuumUtils vacuumUtils = VacuumUtils.LIZ;
        IMSdkContext iMSdkContext2 = this.imSdkContext;
        ISQLiteDatabase database = getDatabase();
        vacuumUtils.getClass();
        return VacuumUtils.LIZ(iMSdkContext2, database, str);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void close(ICursor iCursor) {
        if (iCursor != null) {
            try {
                iCursor.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.imd", "clo", "java/lang/Exception", ProfileManager.VERSION);
                loge("[IMDBLog]|[IMMsgDb][IMDBHelper]close cursor", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final Pair<Boolean, String> forceReconstructDB(Function1<Integer, Unit> function1) {
        IOpenHelper iOpenHelperC3 = C3();
        this.u = null;
        if (iOpenHelperC3 instanceof LocalWcdb2OpenHelper) {
            return iOpenHelperC3.doReconstructDB(getDBNameMayEncrypted(), function1);
        }
        return new Pair<>(Boolean.FALSE, "not wcdb");
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getBinderContent(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int i3 = i - 1;
            if (i2 <= i3) {
                sb.append("?");
                if (i2 != i3) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i2++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getDbName(boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encrypted_");
            sb.append(A3());
            return StringBuilderCache.release(sb);
        }
        return A3();
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void registerImDbMigrateListener(OnImDbMigrateListener onImDbMigrateListener) {
        synchronized (this.s) {
            if (!((ArrayList) this.s).contains(onImDbMigrateListener)) {
                ((ArrayList) this.s).add(onImDbMigrateListener);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void unRegisterImDbMigrateListener(OnImDbMigrateListener onImDbMigrateListener) {
        synchronized (this.s) {
            if (((ArrayList) this.s).contains(onImDbMigrateListener)) {
                ((ArrayList) this.s).remove(onImDbMigrateListener);
            }
        }
    }

    public IMDBHelper(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.p = DbType.SINGLE;
        SPUtils sPUtils = getSPUtils();
        this.q = sPUtils.a.getBoolean(sPUtils.f4("msg_db_encrypt"), false);
        this.r = false;
        this.s = new ArrayList();
    }

    public final Boolean D3(String str) {
        boolean z;
        if (getIMClient().getContext() == null) {
            return Boolean.FALSE;
        }
        File fileB3 = B3(str);
        if (fileB3 != null && fileB3.exists()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void LLJJLIIIJLLLLLLLZ(SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOpen ");
        sb.append(sQLiteDatabaseWCDB2Impl.getPath());
        logi(StringBuilderCache.release(sb));
        ((FtsSplitExpHelper) getInstance(FtsSplitExpHelper.class)).x3();
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void close(ISQLiteStatement iSQLiteStatement) {
        if (iSQLiteStatement != null) {
            try {
                iSQLiteStatement.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.imd", "clo", "java/lang/Exception", ProfileManager.VERSION);
                loge("[IMDBLog]|[IMMsgDb][IMDBHelper]close sqLiteStatement", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void onMigrateEnd(boolean z) {
        this.r = false;
        synchronized (this.s) {
            if (!((ArrayList) this.s).isEmpty()) {
                Iterator it = ((ArrayList) this.s).iterator();
                while (it.hasNext()) {
                    ((OnImDbMigrateListener) it.next()).onMigrateEnd(z);
                }
            }
        }
    }

    public final void y3(String str) {
        if (getIMClient().getContext() == null) {
            return;
        }
        File fileB3 = B3(str);
        getIMPerfMonitor().y3(str, "deleteDbFile");
        if (fileB3 != null && fileB3.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileB3);
        }
    }

    public final LocalWcdb2OpenHelper z3(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypted_");
        sb.append(this.f7841t);
        y3(StringBuilderCache.release(sb));
        SPUtils sPUtils = getSPUtils();
        sPUtils.a.putBoolean(sPUtils.f4("msg_db_migrate_success"), false);
        return new LocalWcdb2OpenHelper(this.imSdkContext, context, this.f7841t, 71, this.p);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void close(ISQLiteDatabase iSQLiteDatabase) {
        if (iSQLiteDatabase != null) {
            try {
                if (iSQLiteDatabase.inTransaction()) {
                    iSQLiteDatabase.endTransaction();
                }
                iSQLiteDatabase.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.imd", "clo", "java/lang/Exception", ProfileManager.VERSION);
                loge("[IMDBLog]|[IMMsgDb][IMDBHelper]close db", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void deleteDatabase(String str) {
        boolean zDeleteDatabase;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start delete ");
        sb.append(this.f7841t);
        sb.append(",from:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        if (this.u != null) {
            this.u.close();
        }
        Context context = getIMClient().getContext();
        if (context != null) {
            zDeleteDatabase = context.deleteDatabase(this.f7841t);
        } else {
            zDeleteDatabase = false;
        }
        this.u = null;
        getIMPerfMonitor().y3(this.f7841t, str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end success:");
        sb2.append(zDeleteDatabase);
        logi(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void onCreate(ISQLiteDatabase iSQLiteDatabase) {
        logi("[IMDBLog]|[IMMsgDb][IMDBHelper]onCreate");
        if (ImSdkDbUpgradeOptSettings.LIZ(this.imSdkContext)) {
            DbSchema dbSchema = getDbSchema();
            Iterator<TableSchema> it = dbSchema.LIZIZ.values().iterator();
            while (it.hasNext()) {
                List<String> list = it.next().LJ;
                if (!list.isEmpty()) {
                    Iterator<String> it2 = list.iterator();
                    while (it2.hasNext()) {
                        iSQLiteDatabase.execSQL(it2.next());
                    }
                }
            }
            iSQLiteDatabase.execSQL(E3());
            Iterator<TableSchema> it3 = dbSchema.LIZIZ.values().iterator();
            while (it3.hasNext()) {
                Iterator<IndexSchema> it4 = it3.next().LIZJ.values().iterator();
                while (it4.hasNext()) {
                    iSQLiteDatabase.execSQL(it4.next().LIZ());
                }
            }
            Iterator<TableSchema> it5 = dbSchema.LIZIZ.values().iterator();
            while (it5.hasNext()) {
                Iterator<TriggerSchema> it6 = it5.next().LIZLLL.values().iterator();
                while (it6.hasNext()) {
                    iSQLiteDatabase.execSQL(it6.next().LIZIZ);
                }
            }
            return;
        }
        iSQLiteDatabase.execSQL(l3().getCreator());
        iSQLiteDatabase.execSQL(s3().getCreator());
        iSQLiteDatabase.execSQL(j3().getCreator());
        iSQLiteDatabase.execSQL(n3().getCreator());
        iSQLiteDatabase.execSQL(k3().getCreator());
        iSQLiteDatabase.execSQL(p3().getCreator());
        iSQLiteDatabase.execSQL(r3().getCreator());
        iSQLiteDatabase.execSQL(o3().getCreator());
        iSQLiteDatabase.execSQL(u3().getCreator());
        iSQLiteDatabase.execSQL(m3().getCreator());
        iSQLiteDatabase.execSQL(t3().getCreator());
        iSQLiteDatabase.execSQL(v3().getCreator());
        iSQLiteDatabase.execSQL(q3().getCreator());
        iSQLiteDatabase.execSQL(g3().getCreator());
        iSQLiteDatabase.execSQL(h3().getCreator());
        iSQLiteDatabase.execSQL(E3());
        for (String str : s3().getIndexCreator()) {
            iSQLiteDatabase.execSQL(str);
        }
        for (String str2 : n3().getIndexCreator()) {
            iSQLiteDatabase.execSQL(str2);
        }
        iSQLiteDatabase.execSQL(m3().getIndexCreator());
        for (String str3 : t3().getIndexCreator()) {
            iSQLiteDatabase.execSQL(str3);
        }
        iSQLiteDatabase.execSQL(j3().getIndexCreator());
        for (String str4 : l3().getIndexCreator()) {
            iSQLiteDatabase.execSQL(str4);
        }
        for (String str5 : u3().getIndexCreator()) {
            iSQLiteDatabase.execSQL(str5);
        }
        if (getSearchUtils().j3()) {
            SPUtils sPUtils = getSPUtils();
            String strG4 = sPUtils.g4(1, "need_rebuild_msg_fts_index");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMSDK_SPUtils setNeedRebuildMsgFtsIndex key=");
            sb.append(strG4);
            sb.append(", value=");
            sb.append(false);
            sPUtils.logi(StringBuilderCache.release(sb));
            sPUtils.a.putBoolean(strG4, false);
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final List<List<String>> splitSqlParamList(List<String> list, int i) {
        if (list.size() <= i) {
            return Collections.singletonList(list);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next());
            if (arrayList2.size() >= i) {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void deleteDatabaseFor(String str, String str2) {
        String str3;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.imd", "gdbnafo", "java/lang/Exception", ProfileManager.VERSION);
            loge("[IMDBLog]|[IMMsgDb][IMDBHelper] getDBNameFor ", e);
        }
        if (Long.parseLong(str2) == 0) {
            logi("[IMDBLog]|[IMMsgDb][IMDBHelper]getDBName, uid invalid: " + str2);
            str3 = null;
        } else {
            if (getIMClient().getOptions().openMultiAppId) {
                str3 = str2 + "_aid" + str + "_im.db";
            } else {
                str3 = str2 + "_im.db";
            }
            if (!getIMClient().getBridge().isMainProcess()) {
                str3 = "sub_" + str3;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[IMDBLog]|[IMMsgDb][IMDBHelper]deleteDatabase start for encrypted_");
        sb.append(str3);
        logi(StringBuilderCache.release(sb));
        if (getContext() != null) {
            getContext().deleteDatabase(str3);
            Context context = getContext();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("encrypted_");
            sb2.append(str3);
            context.deleteDatabase(StringBuilderCache.release(sb2));
        }
        this.u = null;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[IMDBLog]|[IMMsgDb][IMDBHelper]deleteDatabase end for encrypted_");
        sb3.append(str3);
        logi(StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final Long getDBFileTotalSize(String str, List<String> list) {
        File fileB3;
        Long lValueOf = 0L;
        if (getIMClient().getContext() == null) {
            return lValueOf;
        }
        try {
            fileB3 = B3(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.imd", "gdbfitotsi", "java/lang/Exception", ProfileManager.VERSION);
            loge("getDBFileTotalSize", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
        if (fileB3 != null && fileB3.exists() && fileB3.isFile()) {
            lValueOf = Long.valueOf(lValueOf.longValue() + getCommonUtil().convertToKB(fileB3.length()));
            if (list != null) {
                for (String str2 : list) {
                    String parent = fileB3.getParent();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(str2);
                    File file = new File(parent, StringBuilderCache.release(sb));
                    if (file.exists() && file.isFile()) {
                        lValueOf = Long.valueOf(lValueOf.longValue() + getCommonUtil().convertToKB(file.length()));
                    }
                }
            }
            return lValueOf;
        }
        return lValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0637 A[PHI: r3
      0x0637: PHI (r3v47 java.lang.String) = (r3v44 java.lang.String), (r3v48 java.lang.String) binds: [B:139:0x0635, B:134:0x0615] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0269 A[PHI: r2
      0x0269: PHI (r2v18 com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper) = 
      (r2v14 com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper)
      (r2v19 com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper)
      (r2v19 com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper)
     binds: [B:46:0x0267, B:100:0x052d, B:102:0x0533] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0529 A[PHI: r2
      0x0529: PHI (r2v19 com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper) = 
      (r2v14 com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper)
      (r2v54 com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper)
     binds: [B:46:0x0267, B:98:0x04cf] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper x3(java.lang.String r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 1681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.base.IMDBHelper.x3(java.lang.String, boolean):com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper");
    }

    public class UseEncryptedDb {
        public boolean LIZ;
        public boolean LIZIZ;

        public UseEncryptedDb(IMDBHelper iMDBHelper, boolean z, boolean z2) {
            this.LIZ = z;
            this.LIZIZ = z2;
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final Pair LJJLIIIJLLLLLLLZ(Long l, Long l2, List list) {
        return new Pair(getFreeSpaceMayEncrypted(), Long.valueOf(Math.max(getDBFileTotalSize(getDBNameMayEncrypted(), list).longValue() * l.longValue(), l2.longValue())));
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void onDowngrade(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[IMDBLog]|[IMMsgDb][IMDBHelper]oldVersion:");
        sb.append(i);
        sb.append(",newVersion:");
        sb.append(i2);
        sb.append(", mDBName:");
        sb.append(this.f7841t);
        logi(StringBuilderCache.release(sb));
        getIMPerfMonitor().monitorDBDowngrade(i, i2);
        getIMClient().recover(true, "onDowngrade recover");
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void onUpgrade(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
        try {
            ((IMDBUpgradeHelper) getInstance(IMDBUpgradeHelper.class)).C3(iSQLiteDatabase, i, i2, this.q);
            getIMPerfMonitor().F3(null, true, getIMDBHelper().isEncrypt(), false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.ba.imd", "oupg", "java/lang/Throwable", ProfileManager.VERSION);
            getIMPerfMonitor().F3(th, false, getIMDBHelper().isEncrypt(), false);
            throw th;
        }
    }
}

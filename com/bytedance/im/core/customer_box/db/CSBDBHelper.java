package com.bytedance.im.core.customer_box.db;

import X.C20405914mE;
import X.C20442514s8;
import X.InterfaceC20413314nQ;
import X.InterfaceC20415414nl;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.customer_box.CSBSpUtils;
import com.bytedance.im.core.customer_box.db.dao.CSBConversationDao;
import com.bytedance.im.core.customer_box.db.dao.CSBMsgDao;
import com.bytedance.im.core.customer_box.handler.CSBMsgInitHandler;
import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.IIMDBHelper;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBDBHelper extends BaseIMDBHelper {
    public boolean g;
    public ISQLiteDatabase h;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void K3(SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl, int i, int i2) {
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final int getVersion() {
        return 1;
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void onDowngrade(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final String E3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(G3());
        sb.append("encrypted_");
        sb.append(I3());
        sb.append("_im_customer_box.db");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void J3() {
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDbCorruption ");
            sb.append(E3());
            sb.append(" has rebuild:");
            sb.append(this.g);
            C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
        }
        if (this.g) {
            return;
        }
        this.g = true;
        CSBSpUtils.Companion companion = CSBSpUtils.a;
        IMSdkContext iMSdkContext = this.imSdkContext;
        companion.getClass();
        CSBSpUtils.Companion.LIZ(iMSdkContext).clear();
        InterfaceC20415414nl dbTaskManager = getDbTaskManager();
        DbTaskParams dbTaskParams = new DbTaskParams("rebuildCSBDB", DbType.Customer_Box, DbAction.WRITE, DbExePriority.HIGH, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.db.CSBDBHelper$onDbCorruption$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ISQLiteDatabase iSQLiteDatabase = this.a.h;
                if (iSQLiteDatabase != null) {
                    try {
                        if (iSQLiteDatabase.isOpen()) {
                            iSQLiteDatabase.close();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.CSBDBHelper$onDbCorruption$1", "oru", "java/lang/Throwable", ProfileManager.VERSION);
                        InterfaceC20413314nQ cSBBoxBridge2 = this.a.getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge2 != null) {
                            C20405914mE.LIZIZ(cSBBoxBridge2, "onDbCorruption close db error", th, 4);
                        }
                    }
                    IIMDBHelper.LLLLL.getClass();
                    String[] strArr = IIMDBHelper.Companion.LIZIZ;
                    try {
                        String strE3 = this.a.E3();
                        String parent = new File(iSQLiteDatabase.getPath()).getParent();
                        CSBDBHelper cSBDBHelper = this.a;
                        for (String str : strArr) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strE3);
                            sb2.append(str);
                            File file = new File(parent, StringBuilderCache.release(sb2));
                            if (file.exists()) {
                                boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                InterfaceC20413314nQ cSBBoxBridge3 = cSBDBHelper.getBridge().getCSBBoxBridge();
                                if (cSBBoxBridge3 != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("onDbCorruption delete ");
                                    sb3.append(file.getAbsolutePath());
                                    sb3.append(' ');
                                    sb3.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                                    C20405914mE.LIZ(cSBBoxBridge3, StringBuilderCache.release(sb3));
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.i.co.customer_box.db.CSBDBHelper$onDbCorruption$1", "oru", "java/lang/Throwable", ProfileManager.VERSION);
                        InterfaceC20413314nQ cSBBoxBridge4 = this.a.getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge4 != null) {
                            C20405914mE.LIZIZ(cSBBoxBridge4, "onDbCorruption delete error", th2, 4);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
        dbTaskParams.LJFF = new ITaskCallback() { // from class: com.bytedance.im.core.customer_box.db.CSBDBHelper$onDbCorruption$2
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                InterfaceC20413314nQ cSBBoxBridge2 = this.a.getBridge().getCSBBoxBridge();
                if (cSBBoxBridge2 != null) {
                    BusinessBoxType[] businessBoxTypeArrLIZJ = ((C20442514s8) cSBBoxBridge2).LIZJ();
                    CSBDBHelper cSBDBHelper = this.a;
                    new CSBMsgInitHandler(cSBDBHelper.imSdkContext, businessBoxTypeArrLIZJ[0]).init();
                }
            }
        };
        dbTaskManager.LIZLLL(dbTaskParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBDBHelper(IMSdkContext imSdkContext) {
        super(imSdkContext, DbType.Customer_Box, false);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void onCreate(ISQLiteDatabase iSQLiteDatabase) {
        super.onCreate(iSQLiteDatabase);
        if (iSQLiteDatabase == null) {
            return;
        }
        this.h = iSQLiteDatabase;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TableSchema tableSchema = ((CSBConversationDao) getInstance(CSBConversationDao.class)).getTableSchema();
        linkedHashMap.put(tableSchema.LIZ, tableSchema);
        TableSchema tableSchema2 = ((CSBMsgDao) getInstance(CSBMsgDao.class)).getTableSchema();
        linkedHashMap.put(tableSchema2.LIZ, tableSchema2);
        DbSchema dbSchema = new DbSchema(E3(), linkedHashMap);
        B3(iSQLiteDatabase, dbSchema);
        z3(iSQLiteDatabase, dbSchema);
        C3(iSQLiteDatabase, dbSchema);
    }
}

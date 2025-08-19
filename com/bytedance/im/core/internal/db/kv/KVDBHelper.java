package com.bytedance.im.core.internal.db.kv;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.IMBaseConversationExtDao;
import com.bytedance.im.core.internal.db.IMConversationCoreExtDao;
import com.bytedance.im.core.internal.db.IMConversationKvDao;
import com.bytedance.im.core.internal.db.IMConversationSettingExtDao;
import com.bytedance.im.core.internal.db.IMMsgKvDao;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.RetryInitConversationKvHandler;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.IIMDBHelper;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class KVDBHelper extends BaseIMDBHelper {
    public volatile boolean g;
    public volatile int h;
    public volatile CountDownLatch i;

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
        sb.append("_im_kv.db");
        return StringBuilderCache.release(sb);
    }

    public final void L3() {
        File databasePath;
        close();
        IIMDBHelper.LLLLL.getClass();
        String[] strArr = IIMDBHelper.Companion.LIZIZ;
        String strE3 = E3();
        Context context = getContext();
        if (context != null && (databasePath = context.getDatabasePath(strE3)) != null) {
            String parent = databasePath.getParent();
            for (String str : strArr) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strE3);
                sb.append(str);
                File file = new File(parent, StringBuilderCache.release(sb));
                if (file.exists()) {
                    boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onDbCorruption delete ");
                    sb2.append(file.getAbsolutePath());
                    sb2.append(' ');
                    sb2.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                    logi(StringBuilderCache.release(sb2));
                }
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void J3() {
        CountDownLatch countDownLatch;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onKvDbCorruption rebuilding:");
        sb.append(this.g);
        sb.append(" rebuildCount:");
        sb.append(this.h);
        logi(StringBuilderCache.release(sb));
        if (this.g) {
            return;
        }
        this.g = true;
        if (this.h > 20) {
            return;
        }
        this.i = new CountDownLatch(1);
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_kv_db_corrupted";
        teaEventMonitorBuilder.LJFF();
        try {
            try {
                L3();
                super.LLJLLL(true);
                countDownLatch = this.i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.kv.KVDBHelper", "onDbCorruption", "java/lang/Exception", ProfileManager.VERSION);
                loge("onKvDbCorruption rebuild error", e);
                countDownLatch = this.i;
                if (countDownLatch != null) {
                }
            }
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            this.i = null;
            this.h++;
            executeDelay("RetryInitConvKv", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.kv.KVDBHelper$onDbCorruption$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    int[] iArrC1 = this.a.getCommonUtil().c1();
                    Intrinsics.checkNotNull(iArrC1);
                    final KVDBHelper kVDBHelper = this.a;
                    for (int i : iArrC1) {
                        RetryInitConversationKvHandler retryInitConversationKvHandler = new RetryInitConversationKvHandler(kVDBHelper.imSdkContext, new IRequestListener<Boolean>() { // from class: com.bytedance.im.core.internal.db.kv.KVDBHelper$onDbCorruption$1$1$1
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                kVDBHelper.g = false;
                                kVDBHelper.loge("kvdb rebuild data fail");
                                TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(kVDBHelper.imSdkContext);
                                teaEventMonitorBuilder2.LIZ = "im_sdk_kv_db_corrupted_repair";
                                teaEventMonitorBuilder2.LIZ(Boolean.FALSE, "success");
                                teaEventMonitorBuilder2.LJFF();
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Boolean bool) {
                                kVDBHelper.g = false;
                                kVDBHelper.logi("kvdb rebuild data success");
                                TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(kVDBHelper.imSdkContext);
                                teaEventMonitorBuilder2.LIZ = "im_sdk_kv_db_corrupted_repair";
                                teaEventMonitorBuilder2.LIZ(Boolean.TRUE, "success");
                                teaEventMonitorBuilder2.LJFF();
                            }
                        });
                        retryInitConversationKvHandler.e = i;
                        retryInitConversationKvHandler.F3(-1L);
                    }
                    return Unit.INSTANCE;
                }
            }, null, 5000L);
        } catch (Throwable th) {
            CountDownLatch countDownLatch2 = this.i;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
            this.i = null;
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KVDBHelper(IMSdkContext imSdkContext) {
        super(imSdkContext, DbType.SPLIT_KV, false);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper, com.bytedance.im.core.model.IIMDBHelper
    public final ISQLiteDatabase LLJLLL(boolean z) throws InterruptedException {
        if (this.i != null) {
            try {
                logi("kvdb wait rebuild");
                CountDownLatch countDownLatch = this.i;
                if (countDownLatch != null) {
                    countDownLatch.await();
                }
                logi("kvdb wait rebuild done");
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.kv.KVDBHelper", "gdat", "java/lang/InterruptedException", ProfileManager.VERSION);
                loge("KvDb wait rebuild", e);
            }
        }
        return super.LLJLLL(z);
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void onCreate(ISQLiteDatabase iSQLiteDatabase) {
        super.onCreate(iSQLiteDatabase);
        if (iSQLiteDatabase == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TableSchema tableSchemaZ3 = IMConversationKvDao.z3();
        linkedHashMap.put(tableSchemaZ3.LIZ, tableSchemaZ3);
        TableSchema tableSchema = ((IMBaseConversationExtDao) getInstance(IMConversationSettingExtDao.class)).getTableSchema();
        linkedHashMap.put(tableSchema.LIZ, tableSchema);
        TableSchema tableSchema2 = ((IMBaseConversationExtDao) getInstance(IMConversationCoreExtDao.class)).getTableSchema();
        linkedHashMap.put(tableSchema2.LIZ, tableSchema2);
        TableSchema tableSchema3 = ((IMMsgKvDao) getInstance(IMMsgKvDao.class)).getTableSchema();
        Intrinsics.checkNotNullExpressionValue(tableSchema3, "getTableSchema(...)");
        linkedHashMap.put(tableSchema3.LIZ, tableSchema3);
        DbSchema dbSchema = new DbSchema(E3(), linkedHashMap);
        B3(iSQLiteDatabase, dbSchema);
        z3(iSQLiteDatabase, dbSchema);
        C3(iSQLiteDatabase, dbSchema);
    }
}

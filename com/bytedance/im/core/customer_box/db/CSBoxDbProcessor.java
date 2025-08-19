package com.bytedance.im.core.customer_box.db;

import X.C20405914mE;
import X.InterfaceC20413314nQ;
import X.InterfaceC20415414nl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.customer_box.db.dao.CSBConversationDao;
import com.bytedance.im.core.customer_box.manager.BoxConversationCache;
import com.bytedance.im.core.customer_box.manager.CSBoxCacheManager;
import com.bytedance.im.core.customer_box.utils.CSBBoxUtils;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.splitdb.proxy.BaseSingleDBProxy;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS167S1200000_41;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes37.dex */
public final class CSBoxDbProcessor extends CSBDaoProvider {
    public final BusinessBoxType a;
    public final Lazy b;

    public final CSBoxCacheManager l3() {
        return (CSBoxCacheManager) this.b.getValue();
    }

    public final void r3() {
        getDbTaskManager().LIZLLL(new DbTaskParams("getDataCount", DbType.Customer_Box, DbAction.READ, DbExePriority.LOW, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.db.CSBoxDbProcessor$reportCSBDBStat$1
            /* JADX WARN: Removed duplicated region for block: B:17:0x00b4 A[Catch: all -> 0x0237, TRY_LEAVE, TryCatch #3 {all -> 0x0237, blocks: (B:15:0x00a5, B:17:0x00b4), top: B:58:0x00a5 }] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x00b8 A[PHI: r1
              0x00b8: PHI (r1v22 com.bytedance.im.core.db.wrapper.ICursor) = 
              (r1v4 com.bytedance.im.core.db.wrapper.ICursor)
              (r1v4 com.bytedance.im.core.db.wrapper.ICursor)
              (r1v24 com.bytedance.im.core.db.wrapper.ICursor)
              (r1v24 com.bytedance.im.core.db.wrapper.ICursor)
             binds: [B:16:0x00b2, B:17:0x00b4, B:5:0x0092, B:7:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:38:0x015f A[Catch: all -> 0x0221, TRY_LEAVE, TryCatch #0 {all -> 0x0221, blocks: (B:36:0x0150, B:38:0x015f), top: B:52:0x0150 }] */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0163 A[PHI: r1
              0x0163: PHI (r1v20 com.bytedance.im.core.db.wrapper.ICursor) = 
              (r1v9 com.bytedance.im.core.db.wrapper.ICursor)
              (r1v9 com.bytedance.im.core.db.wrapper.ICursor)
              (r1v21 com.bytedance.im.core.db.wrapper.ICursor)
              (r1v21 com.bytedance.im.core.db.wrapper.ICursor)
             binds: [B:37:0x015d, B:38:0x015f, B:24:0x013b, B:26:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:43:0x01a1  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() {
                /*
                    Method dump skipped, instructions count: 590
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.customer_box.db.CSBoxDbProcessor$reportCSBDBStat$1.LJLJLLL():java.lang.Object");
            }
        }));
    }

    public final CSBMessageModel o3(final String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return (CSBMessageModel) getDbTaskManager().LJ("getCSBLastMsg", DbType.Customer_Box, DbExePriority.HIGH, null, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.db.CSBoxDbProcessor$getLastMsg$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return this.a.i3().l3(this.a.a, conversationId);
            }
        });
    }

    public final void p3(final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC20415414nl dbTaskManager = getDbTaskManager();
        DbTaskParams dbTaskParams = new DbTaskParams("markReadAllCSBConversation", DbType.Customer_Box, DbAction.WRITE, DbExePriority.HIGH, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.db.CSBoxDbProcessor$markAllRead$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                CSBConversationDao cSBConversationDaoG3 = this.a.g3();
                BusinessBoxType boxType = this.a.a;
                cSBConversationDaoG3.getClass();
                Intrinsics.checkNotNullParameter(boxType, "boxType");
                String key = CSBConversationDao.DBCSBConversationColumn.COLUMN_BADGE_COUNT.getKey();
                String key2 = CSBConversationDao.DBCSBConversationColumn.COLUMN_READ_BADGE_COUNT.getKey();
                String key3 = CSBConversationDao.DBCSBConversationColumn.COLUMN_IMPORTANT_BADGE_COUNT.getKey();
                String key4 = CSBConversationDao.DBCSBConversationColumn.COLUMN_READ_IMPORTANT_BADGE_COUNT.getKey();
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UPDATE csb_conversation SET ");
                sb.append(key2);
                sb.append('=');
                sb.append(key);
                sb.append(',');
                sb.append(key4);
                sb.append('=');
                sb.append(key3);
                sb.append(" WHERE (");
                sb.append(key2);
                sb.append("!=");
                sb.append(key);
                sb.append(" OR ");
                sb.append(key4);
                sb.append("!=");
                sb.append(key3);
                sb.append(") ");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AND ");
                sb2.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_BUSINESS_ID.getKey());
                sb2.append('=');
                sb2.append(boxType.LIZ);
                sb2.append(" AND ");
                sb2.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_INBOX_TYPE.getKey());
                sb2.append('=');
                sb2.append(boxType.LIZIZ);
                StringBuilderCache.release(sb2);
                boolean zV3 = BaseSingleDBProxy.v3(cSBConversationDaoG3.h3(), strRelease);
                cSBConversationDaoG3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "markReadAllCSBConversation", null);
                return Boolean.valueOf(zV3);
            }
        });
        dbTaskParams.LJFF = new ITaskCallback() { // from class: com.bytedance.im.core.customer_box.db.CSBoxDbProcessor$markAllRead$2
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue()) {
                    this.a.l3().h3(this.a.a);
                }
                Function1<Boolean, Unit> function1 = callback;
                Intrinsics.checkNotNull(bool);
                function1.invoke(bool);
            }
        };
        dbTaskManager.LIZLLL(dbTaskParams);
    }

    public final boolean k3(List<CSBConversationModel> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            l3().h3(this.a);
            return ((Boolean) h3().u3("fullSyncCSBConversations", new ALambdaS566S0200000_41((List) data, (List<CSBConversationModel>) this, (CSBoxDbProcessor) 26))).booleanValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.CSBoxDbProcessor", "fullSyncCSBConversations", "java/lang/Throwable", ProfileManager.VERSION);
            InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fullSyncCSBConversations");
                sb.append(" error");
                C20405914mE.LIZIZ(cSBBoxBridge, StringBuilderCache.release(sb), th, 4);
                return false;
            }
            return false;
        }
    }

    public final List<CSBConversationModel> n3(List<String> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String conversationId : list) {
            CSBoxCacheManager cSBoxCacheManagerL3 = l3();
            BusinessBoxType boxType = this.a;
            cSBoxCacheManagerL3.getClass();
            Intrinsics.checkNotNullParameter(boxType, "boxType");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            CSBConversationModel cSBConversationModel = cSBoxCacheManagerL3.g3(boxType).get(conversationId);
            if (cSBConversationModel != null) {
                arrayList.add(cSBConversationModel);
            } else {
                arrayList2.add(conversationId);
            }
        }
        arrayList.addAll(g3().l3(this.a, arrayList2));
        return arrayList;
    }

    public final boolean s3(List<CSBConversationModel> conversations) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = conversations.iterator();
        while (it.hasNext()) {
            CSBMessageModel cSBMessageModel = ((CSBConversationModel) it.next()).LJIIJJI;
            if (cSBMessageModel != null) {
                arrayList.add(cSBMessageModel);
            }
        }
        try {
            boolean zBooleanValue = ((Boolean) h3().u3("writeConversations", new ALambdaS315S0300000_41(this, (CSBoxDbProcessor) conversations, (List<CSBConversationModel>) arrayList, (List<CSBMessageModel>) 1))).booleanValue();
            if (zBooleanValue) {
                CSBoxCacheManager cSBoxCacheManagerL3 = l3();
                BusinessBoxType boxType = this.a;
                cSBoxCacheManagerL3.getClass();
                Intrinsics.checkNotNullParameter(boxType, "boxType");
                BoxConversationCache boxConversationCacheG3 = cSBoxCacheManagerL3.g3(boxType);
                for (CSBConversationModel cSBConversationModel : conversations) {
                    boxConversationCacheG3.put(cSBConversationModel.LIZ, cSBConversationModel);
                }
            }
            return zBooleanValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.CSBoxDbProcessor", "writeConversations", "java/lang/Throwable", ProfileManager.VERSION);
            InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge != null) {
                C20405914mE.LIZIZ(cSBBoxBridge, "writeCSBConversations error", th, 4);
                return false;
            }
            return false;
        }
    }

    public final CSBConversationModel m3(String conversationId) {
        ICursor iCursorX3;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        CSBoxCacheManager cSBoxCacheManagerL3 = l3();
        BusinessBoxType boxType = this.a;
        cSBoxCacheManagerL3.getClass();
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        CSBConversationModel cSBConversationModel = cSBoxCacheManagerL3.g3(boxType).get(conversationId);
        if (cSBConversationModel == null) {
            CSBConversationDao cSBConversationDaoG3 = g3();
            BusinessBoxType boxType2 = this.a;
            cSBConversationDaoG3.getClass();
            Intrinsics.checkNotNullParameter(boxType2, "boxType");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT * FROM csb_conversation WHERE ");
            sb.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_CONVERSATION_ID.getKey());
            sb.append("=? AND ");
            sb.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_BUSINESS_ID.getKey());
            sb.append("=? AND ");
            sb.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_INBOX_TYPE.getKey());
            sb.append("=?");
            String strRelease = StringBuilderCache.release(sb);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map map = null;
            Map map2 = null;
            cSBConversationModel = null;
            try {
                iCursorX3 = cSBConversationDaoG3.h3().x3(strRelease, false, new String[]{conversationId, String.valueOf(boxType2.LIZ), String.valueOf(boxType2.LIZIZ)});
                if (iCursorX3 != null) {
                    try {
                        return (CSBConversationModel) CollectionsKt___CollectionsKt.firstOrNull((List) cSBConversationDaoG3.j3(boxType2, iCursorX3));
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.da.CSBConversationDao", "getCSBConversationById", "java/lang/Throwable", ProfileManager.VERSION);
                            InterfaceC20413314nQ cSBBoxBridge = cSBConversationDaoG3.getBridge().getCSBBoxBridge();
                            if (cSBBoxBridge != null) {
                                C20405914mE.LIZIZ(cSBBoxBridge, "getCSBConversationById error", th, 4);
                            }
                            return cSBConversationModel;
                        } finally {
                            cSBConversationDaoG3.h3().close(iCursorX3);
                            cSBConversationDaoG3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "getCSBConversationById", null);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                iCursorX3 = null;
            }
        }
        return cSBConversationModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBoxDbProcessor(IMSdkContext context, BusinessBoxType boxType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        this.a = boxType;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 33));
    }

    public final void j3(final String conversationId, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final CSBConversationModel cSBConversationModelM3 = m3(conversationId);
        if (cSBConversationModelM3 == null) {
            return;
        }
        final String str = "deleteCSBConversation";
        InterfaceC20415414nl dbTaskManager = getDbTaskManager();
        DbTaskParams dbTaskParams = new DbTaskParams("deleteCSBConversation", DbType.Customer_Box, DbAction.WRITE, DbExePriority.HIGH, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.db.CSBoxDbProcessor$deleteConversation$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean zBooleanValue;
                try {
                    zBooleanValue = ((Boolean) this.a.h3().u3(str, new ALambdaS167S1200000_41(this.a, cSBConversationModelM3, conversationId, 0))).booleanValue();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.CSBoxDbProcessor$deleteConversation$1", "oru", "java/lang/Throwable", ProfileManager.VERSION);
                    InterfaceC20413314nQ cSBBoxBridge = this.a.getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge != null) {
                        C20405914mE.LIZIZ(cSBBoxBridge, "deleteConversation error", th, 4);
                    }
                    zBooleanValue = false;
                }
                return Boolean.valueOf(zBooleanValue);
            }
        });
        dbTaskParams.LJFF = new ITaskCallback(callback) { // from class: com.bytedance.im.core.customer_box.db.CSBoxDbProcessor$sam$com_bytedance_im_core_internal_task_ITaskCallback$0
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(callback, "function");
                this.a = callback;
            }

            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final /* synthetic */ void LLIIJI(Object obj) {
                this.a.invoke(obj);
            }
        };
        dbTaskManager.LIZLLL(dbTaskParams);
    }

    public final boolean q3(List<CSBConversationModel> conversations, boolean z) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(conversations, 10)), 16));
        for (Object obj : conversations) {
            linkedHashMap.put(((CSBConversationModel) obj).LIZ, obj);
        }
        try {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(conversations, 10));
            Iterator<T> it = conversations.iterator();
            while (it.hasNext()) {
                arrayList.add(((CSBConversationModel) it.next()).LIZ);
            }
            Iterator it2 = ((ArrayList) n3(arrayList)).iterator();
            while (it2.hasNext()) {
                CSBConversationModel cSBConversationModel = (CSBConversationModel) it2.next();
                CSBConversationModel cSBConversationModel2 = (CSBConversationModel) linkedHashMap.get(cSBConversationModel.LIZ);
                if (cSBConversationModel2 != null) {
                    CSBBoxUtils.LIZ(this.imSdkContext, cSBConversationModel2, cSBConversationModel, z);
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.CSBoxDbProcessor", "mergeLocalCSBConversations", "java/lang/Throwable", ProfileManager.VERSION);
            InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge != null) {
                C20405914mE.LIZIZ(cSBBoxBridge, "mergeLocalCSBConversations error", th, 4);
                return false;
            }
            return false;
        }
    }
}

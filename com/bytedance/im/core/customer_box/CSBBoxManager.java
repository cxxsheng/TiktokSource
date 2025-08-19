package com.bytedance.im.core.customer_box;

import X.C1859830yOA;
import X.C20405914mE;
import X.C20442514s8;
import X.InterfaceC1859910yOI;
import X.InterfaceC20413314nQ;
import X.InterfaceC20415414nl;
import X.InterfaceC20442114s4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.customer_box.CSBSpUtils;
import com.bytedance.im.core.customer_box.db.CSBDaoProvider;
import com.bytedance.im.core.customer_box.db.CSBoxDbProcessor;
import com.bytedance.im.core.customer_box.db.dao.CSBConversationDao;
import com.bytedance.im.core.customer_box.handler.CSBMsgInitHandler;
import com.bytedance.im.core.customer_box.manager.CSBoxCacheManager;
import com.bytedance.im.core.customer_box.utils.CSBBoxMob;
import com.bytedance.im.core.customer_box.utils.CSBBoxUtils;
import com.bytedance.im.core.customer_box.utils.CSBConverter;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.im.core.model.csbbox.CSBConversationMeta;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBConversationUnreadResult;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.csbbox.CSBUnreadCountLimitSettings;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS122S1200000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBBoxManager extends CSBDaoProvider implements InterfaceC1859910yOI {
    public final BusinessBoxType a;
    public final BoxHolder b;
    public final CopyOnWriteArraySet<InterfaceC20442114s4> c;
    public volatile boolean d;
    public volatile boolean e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final InterfaceC20413314nQ i;
    public final CSBBoxLocalCache j;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    @Override // X.InterfaceC1859910yOI
    public final CSBBox R2() {
        return this.b.b;
    }

    public final CSBoxDbProcessor l3() {
        return (CSBoxDbProcessor) this.h.getValue();
    }

    public final void q3() {
        ensureInSubThread("CSBBoxMgr.onGetUpdateResponse", new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$onGetUpdateResponse$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return this.a.j3("onGetUpdateResponse");
            }
        }, new ITaskCallback() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$onGetUpdateResponse$2
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                this.a.k3((CSBBox) obj, "onGetUpdateResponse");
            }
        });
    }

    public final void m3() {
        if (!this.e && this.b.b == null) {
            ensureInSubThread("loadCacheCSBBox", new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$loadCacheCSBBox$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    InterfaceC20413314nQ cSBBoxBridge = this.a.getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CSBBoxMgr loadCacheCSBBox ");
                        sb.append(this.a.a);
                        C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
                    }
                    CSBBoxLocalCache cSBBoxLocalCache = this.a.j;
                    cSBBoxLocalCache.getClass();
                    CSBSpUtils.Companion companion = CSBSpUtils.a;
                    IMSdkContext iMSdkContext = cSBBoxLocalCache.imSdkContext;
                    companion.getClass();
                    CSBSpUtils cSBSpUtilsLIZ = CSBSpUtils.Companion.LIZ(iMSdkContext);
                    BusinessBoxType type = cSBBoxLocalCache.a;
                    cSBSpUtilsLIZ.getClass();
                    Intrinsics.checkNotNullParameter(type, "type");
                    String str = (String) cSBSpUtilsLIZ.g3(type, CSBSpKeys.CSB_BOX_CACHE.getKey(), "");
                    if (str != null && str.length() != 0) {
                        try {
                            cSBBoxLocalCache.b = (CSBBox) GsonUtil.getGson().fromJson(str, CSBBox.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.customer_box.CSBBoxLocalCache", "getLocalBox", "java/lang/Exception", ProfileManager.VERSION);
                            InterfaceC20413314nQ cSBBoxBridge2 = cSBBoxLocalCache.getBridge().getCSBBoxBridge();
                            if (cSBBoxBridge2 != null) {
                                C20405914mE.LIZIZ(cSBBoxBridge2, "getLocalBox error", e, 4);
                            }
                        }
                    }
                    return cSBBoxLocalCache.b;
                }
            }, new ITaskCallback() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$loadCacheCSBBox$2
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    this.a.k3((CSBBox) obj, "loadCacheCSBBox");
                }
            });
        }
    }

    @Override // X.InterfaceC1859910yOI
    public final void markReadAllCSBConversation() {
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            C20405914mE.LIZ(cSBBoxBridge, "CSBBoxMgr markReadAllCSBConversation");
        }
        l3().p3(new ALambdaS925S0100000_41(this, 13));
    }

    public final void t3() {
        getHostUtils().postTaskAfterBootFinish("stat_csb_count", new ALambdaS872S0100000_41(this, 32));
    }

    @Override // X.InterfaceC1859910yOI
    public final void u2() {
        if (getBridge().getCSBBoxBridge() != null && IMCSBBoxExp.isEnable()) {
            if (this.b.b != null) {
                k3(this.b.b, "loadCSBBoxExists");
            }
            if (this.d) {
                return;
            }
            if (this.e) {
                InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
                if (cSBBoxBridge != null) {
                    C20405914mE.LIZ(cSBBoxBridge, "CSBBoxMgr loadCSBBox in loading just return");
                    return;
                }
                return;
            }
            this.e = true;
            ensureInSubThread("CSBBoxMgr.buildCSBBox", new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$loadCSBBox$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    InterfaceC20413314nQ cSBBoxBridge2 = this.a.getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CSBBoxMgr loadCSBBox ");
                        sb.append(this.a.a);
                        C20405914mE.LIZ(cSBBoxBridge2, StringBuilderCache.release(sb));
                    }
                    return this.a.j3("loadCSBBox");
                }
            }, new ITaskCallback() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$loadCSBBox$2
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    this.a.e = false;
                    this.a.d = true;
                    this.a.k3((CSBBox) obj, "loadCSBBox");
                    CSBBoxManager cSBBoxManager = this.a;
                    InterfaceC20413314nQ cSBBoxBridge2 = cSBBoxManager.getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge2 != null) {
                        C20405914mE.LIZ(cSBBoxBridge2, "CSBBoxMgr initBusinessBox");
                    }
                    new CSBMsgInitHandler(cSBBoxManager.imSdkContext, cSBBoxManager.a).init();
                }
            });
        }
    }

    public final void o3(CSBConversationModel curConv) {
        Intrinsics.checkNotNullParameter(curConv, "curConv");
        ensureInSubThread("CSBBoxMgr.onGetConversation", new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$onGetConversation$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                this.a.k3(this.a.j3("onGetConversation"), "onGetConversation");
                return Unit.INSTANCE;
            }
        });
    }

    public final void p3(final int i) {
        ensureInSubThread("CSBBoxMgr.onGetInitResponse", new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$onGetInitResponse$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                InterfaceC20413314nQ cSBBoxBridge = this.a.getBridge().getCSBBoxBridge();
                if (cSBBoxBridge != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CSBBoxMgr onGetInitResponse size:");
                    sb.append(i);
                    C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
                }
                return this.a.j3("onGetInitResponse");
            }
        }, new ITaskCallback() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$onGetInitResponse$2
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                this.a.k3((CSBBox) obj, "onGetInitResponse");
            }
        });
    }

    @Override // X.InterfaceC1859910yOI
    public final void D0(InterfaceC20442114s4 interfaceC20442114s4) {
        if (getBridge().getCSBBoxBridge() != null && IMCSBBoxExp.isEnable()) {
            this.c.remove(interfaceC20442114s4);
        }
    }

    @Override // X.InterfaceC1859910yOI
    public final void U(C1859830yOA observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.i != null && IMCSBBoxExp.isEnable()) {
            this.c.add(observer);
        }
    }

    public final void n3(final CSBConversationModel conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        InterfaceC20415414nl dbTaskManager = getDbTaskManager();
        DbTaskParams dbTaskParams = new DbTaskParams("getLastCSBConversation", DbType.Customer_Box, DbAction.READ, DbExePriority.HIGH, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$onDeleteConversation$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ICursor iCursorX3;
                CSBConversationDao cSBConversationDaoG3 = this.a.g3();
                BusinessBoxType boxType = this.a.a;
                cSBConversationDaoG3.getClass();
                Intrinsics.checkNotNullParameter(boxType, "boxType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT * FROM csb_conversation WHERE ");
                sb.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_BUSINESS_ID.getKey());
                sb.append("=? AND ");
                sb.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_INBOX_TYPE.getKey());
                sb.append("=? ORDER BY ");
                sb.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_SORT_ORDER.getKey());
                sb.append(" DESC LIMIT 1");
                String strRelease = StringBuilderCache.release(sb);
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    iCursorX3 = cSBConversationDaoG3.h3().x3(strRelease, false, new String[]{String.valueOf(boxType.LIZ), String.valueOf(boxType.LIZIZ)});
                    if (iCursorX3 != null) {
                        try {
                            return (CSBConversationModel) CollectionsKt___CollectionsKt.firstOrNull((List) cSBConversationDaoG3.j3(boxType, iCursorX3));
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.da.CSBConversationDao", "getLastCSBConversation", "java/lang/Throwable", ProfileManager.VERSION);
                                InterfaceC20413314nQ cSBBoxBridge = cSBConversationDaoG3.getBridge().getCSBBoxBridge();
                                if (cSBBoxBridge != null) {
                                    C20405914mE.LIZIZ(cSBBoxBridge, "getLastCSBConversation error", th, 4);
                                }
                                return null;
                            } finally {
                                cSBConversationDaoG3.h3().close(iCursorX3);
                                cSBConversationDaoG3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "getLastCSBConversation", null);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iCursorX3 = null;
                }
                return null;
            }
        });
        dbTaskParams.LJFF = new ITaskCallback() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$onDeleteConversation$2
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                CSBBox cSBBox;
                String str;
                CSBConversationModel cSBConversationModel = (CSBConversationModel) obj;
                Long lValueOf = null;
                if (cSBConversationModel == null) {
                    this.a.k3(null, "onDeleteConversation");
                    return;
                }
                InterfaceC20413314nQ cSBBoxBridge = this.a.getBridge().getCSBBoxBridge();
                if (cSBBoxBridge == null) {
                    return;
                }
                CSBConversationUnreadResult cSBConversationUnreadResultLIZIZ = ((C20442514s8) cSBBoxBridge).LIZIZ(conversation);
                BoxHolder boxHolder = this.a.b;
                synchronized (boxHolder) {
                    if (boxHolder.b == null) {
                        boxHolder.b = boxHolder.g3();
                    }
                    cSBBox = boxHolder.b;
                    Intrinsics.checkNotNull(cSBBox);
                }
                CSBConversationModel cSBConversationModel2 = conversation;
                CSBBoxManager cSBBoxManager = this.a;
                cSBBox.LJIIJJI(cSBConversationModel2.LIZ);
                cSBBox.LJIIJ(cSBConversationUnreadResultLIZIZ);
                CSBMessageModel cSBMessageModel = cSBConversationModel.LJIIJJI;
                if (cSBMessageModel != null) {
                    str = cSBMessageModel.LJ;
                } else {
                    str = null;
                }
                cSBBox.LJIIL(str, new ALambdaS925S0100000_41(cSBBoxManager, 14));
                CSBMessageModel cSBMessageModel2 = cSBConversationModel.LJIIJJI;
                if (cSBMessageModel2 != null) {
                    lValueOf = Long.valueOf(cSBMessageModel2.LIZLLL);
                }
                cSBBox.LJIILIIL(lValueOf);
                cSBBox.LJIILL(cSBConversationModel.LJIIJ);
                cSBBoxManager.k3(cSBBox, "onDeleteConversation");
            }
        };
        dbTaskManager.LIZLLL(dbTaskParams);
    }

    public final CSBBox j3(String str) {
        List<CSBConversationModel> list = (List) getDbTaskManager().LJ("loadCSBBox", DbType.Customer_Box, DbExePriority.HIGH, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$buildCSBBox$conversations$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                int iIntValue;
                ICursor iCursorX3;
                CSBConversationDao cSBConversationDaoG3 = this.a.g3();
                CSBBoxManager cSBBoxManager = this.a;
                BusinessBoxType boxType = cSBBoxManager.a;
                if (cSBBoxManager.i != null) {
                    iIntValue = ((Number) CSBUnreadCountLimitSettings.LIZ.getValue()).intValue();
                } else {
                    iIntValue = 100;
                }
                cSBConversationDaoG3.getClass();
                Intrinsics.checkNotNullParameter(boxType, "boxType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT * FROM csb_conversation WHERE ");
                sb.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_BUSINESS_ID.getKey());
                sb.append('=');
                sb.append(boxType.LIZ);
                sb.append(" AND ");
                sb.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_INBOX_TYPE.getKey());
                sb.append('=');
                sb.append(boxType.LIZIZ);
                sb.append(" AND ");
                sb.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_LAST_MSG_SERVER_ID.getKey());
                sb.append(" IS NOT NULL ORDER BY ");
                sb.append(CSBConversationDao.DBCSBConversationColumn.COLUMN_SORT_ORDER.getKey());
                sb.append(" DESC LIMIT ");
                sb.append(iIntValue);
                String strRelease = StringBuilderCache.release(sb);
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    iCursorX3 = cSBConversationDaoG3.h3().x3(strRelease, false, null);
                    if (iCursorX3 != null) {
                        try {
                            return cSBConversationDaoG3.j3(boxType, iCursorX3);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.da.CSBConversationDao", "queryAllCSBConversations", "java/lang/Throwable", ProfileManager.VERSION);
                                InterfaceC20413314nQ cSBBoxBridge = cSBConversationDaoG3.getBridge().getCSBBoxBridge();
                                if (cSBBoxBridge != null) {
                                    C20405914mE.LIZIZ(cSBBoxBridge, "queryAllConversations error", th, 4);
                                }
                                cSBConversationDaoG3.h3().close(iCursorX3);
                                cSBConversationDaoG3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "queryAllCSBConversations", null);
                                return CollectionsKt__CollectionsKt.emptyList();
                            } finally {
                                cSBConversationDaoG3.h3().close(iCursorX3);
                                cSBConversationDaoG3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "queryAllCSBConversations", null);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iCursorX3 = null;
                }
                cSBConversationDaoG3.h3().close(iCursorX3);
                cSBConversationDaoG3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "queryAllCSBConversations", null);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CSBBoxMgr buildCSBBox [");
            sb.append(str);
            sb.append("] conversation size: ");
            sb.append(list.size());
            C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
        }
        Intrinsics.checkNotNull(list);
        return s3(list);
    }

    @Override // X.InterfaceC1859910yOI
    public final void updateCSBConversations(final List<CSBConversationMeta> data) {
        InterfaceC20413314nQ cSBBoxBridge;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isEmpty()) {
            InterfaceC20413314nQ cSBBoxBridge2 = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge2 != null) {
                C20405914mE.LIZ(cSBBoxBridge2, "CSBBoxMgr updateCSBConversations empty data");
                return;
            }
            return;
        }
        InterfaceC20413314nQ cSBBoxBridge3 = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CSBBoxMgr updateCSBConversations ");
            sb.append(data.size());
            C20405914mE.LIZ(cSBBoxBridge3, StringBuilderCache.release(sb));
        }
        if (getOptions().debuggable && (cSBBoxBridge = getBridge().getCSBBoxBridge()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CSBBoxMgr updateCSBConversations data: ");
            sb2.append(data);
            C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb2));
        }
        executeWrite("updateCSBConversations", DbType.Customer_Box, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager.updateCSBConversations.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                List<CSBConversationMeta> list = data;
                CSBBoxManager cSBBoxManager = this;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((CSBConverter) cSBBoxManager.g.getValue()).g3((CSBConversationMeta) it.next()));
                }
                CSBoxDbProcessor cSBoxDbProcessorL3 = this.l3();
                cSBoxDbProcessorL3.getClass();
                if (cSBoxDbProcessorL3.getOptions().debuggable) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        InterfaceC20413314nQ cSBBoxBridge4 = cSBoxDbProcessorL3.getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge4 != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("fullUpdateConversations before ");
                            sb3.append(next);
                            C20405914mE.LIZ(cSBBoxBridge4, StringBuilderCache.release(sb3));
                        }
                    }
                }
                cSBoxDbProcessorL3.q3(arrayList, true);
                if (cSBoxDbProcessorL3.getOptions().debuggable) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        InterfaceC20413314nQ cSBBoxBridge5 = cSBoxDbProcessorL3.getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge5 != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("fullUpdateConversations after ");
                            sb4.append(next2);
                            C20405914mE.LIZ(cSBBoxBridge5, StringBuilderCache.release(sb4));
                        }
                    }
                }
                if (cSBoxDbProcessorL3.s3(arrayList)) {
                    this.k3(this.j3("updateCSBConversations"), "updateCSBConversations");
                    return Unit.INSTANCE;
                }
                InterfaceC20413314nQ cSBBoxBridge6 = this.getBridge().getCSBBoxBridge();
                if (cSBBoxBridge6 == null) {
                    return null;
                }
                C20405914mE.LIZIZ(cSBBoxBridge6, "CSBBoxMgr update csb conversations failed", null, 6);
                return Unit.INSTANCE;
            }
        });
    }

    public final CSBBox s3(List<CSBConversationModel> list) {
        int iIntValue;
        Object next;
        long j;
        String str;
        long j2;
        Long lValueOf = null;
        if (list.isEmpty()) {
            return null;
        }
        ((CSBoxCacheManager) this.f.getValue()).h3(this.a);
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge == null) {
            return null;
        }
        if (getBridge().getCSBBoxBridge() != null) {
            iIntValue = ((Number) CSBUnreadCountLimitSettings.LIZ.getValue()).intValue();
        } else {
            iIntValue = 100;
        }
        int i = 0;
        int i2 = 0;
        long jMax = 0;
        for (CSBConversationModel model : list) {
            CSBConversationUnreadResult cSBConversationUnreadResultLIZIZ = ((C20442514s8) cSBBoxBridge).LIZIZ(model);
            i += cSBConversationUnreadResultLIZIZ.LIZ;
            i2 += cSBConversationUnreadResultLIZIZ.LIZIZ;
            CSBoxCacheManager cSBoxCacheManager = (CSBoxCacheManager) this.f.getValue();
            BusinessBoxType boxType = this.a;
            cSBoxCacheManager.getClass();
            Intrinsics.checkNotNullParameter(boxType, "boxType");
            if (cSBoxCacheManager.g3(boxType).size() < iIntValue) {
                CSBoxCacheManager cSBoxCacheManager2 = (CSBoxCacheManager) this.f.getValue();
                BusinessBoxType boxType2 = this.a;
                cSBoxCacheManager2.getClass();
                Intrinsics.checkNotNullParameter(boxType2, "boxType");
                Intrinsics.checkNotNullParameter(model, "model");
                cSBoxCacheManager2.g3(boxType2).put(model.LIZ, model);
            }
            if (cSBConversationUnreadResultLIZIZ.LIZ > 0) {
                CSBMessageModel cSBMessageModel = model.LJIIJJI;
                if (cSBMessageModel != null) {
                    j2 = cSBMessageModel.LIZLLL;
                } else {
                    j2 = 0;
                }
                jMax = Math.max(jMax, j2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((CSBConversationModel) obj).LJIIJJI != null) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                long j3 = ((CSBConversationModel) next).LJIIJ;
                do {
                    Object next2 = it.next();
                    long j4 = ((CSBConversationModel) next2).LJIIJ;
                    if (j3 < j4) {
                        next = next2;
                        j3 = j4;
                    }
                } while (it.hasNext());
            }
        }
        CSBConversationModel cSBConversationModel = (CSBConversationModel) next;
        if (cSBConversationModel == null) {
            return null;
        }
        long j5 = cSBConversationModel.LJIIJ;
        CSBMessageModel cSBMessageModel2 = cSBConversationModel.LJIIJJI;
        CSBBox cSBBoxG3 = this.b.g3();
        CSBMessageModel cSBMessageModel3 = cSBConversationModel.LJIIJJI;
        if (cSBMessageModel3 != null) {
            j = cSBMessageModel3.LIZLLL;
        } else {
            j = 0;
        }
        cSBBoxG3.LJIILLIIL(Long.valueOf(j));
        cSBBoxG3.LJIILJJIL(jMax);
        cSBBoxG3.LJIIJJI(cSBConversationModel.LIZ);
        cSBBoxG3.LIZ(new CSBConversationUnreadResult(i, i2));
        cSBBoxG3.LJIILL(j5);
        if (cSBMessageModel2 != null) {
            str = cSBMessageModel2.LJ;
        } else {
            str = null;
        }
        cSBBoxG3.LJIIL(str, new ALambdaS925S0100000_41(this, 16));
        if (cSBMessageModel2 != null) {
            lValueOf = Long.valueOf(cSBMessageModel2.LIZLLL);
        }
        cSBBoxG3.LJIILIIL(lValueOf);
        return cSBBoxG3;
    }

    @Override // X.InterfaceC1859910yOI
    public final void syncCSBConversations(final List<CSBConversationMeta> data, final int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        executeWrite("syncCSBConversations", DbType.Customer_Box, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager.syncCSBConversations.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                int iLIZLLL;
                InterfaceC20413314nQ cSBBoxBridge = CSBBoxManager.this.getBridge().getCSBBoxBridge();
                if (cSBBoxBridge != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CSBBoxMgr syncCSBConversations ");
                    sb.append(data.size());
                    C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
                }
                List<CSBConversationMeta> list = data;
                CSBBoxManager cSBBoxManager = CSBBoxManager.this;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((CSBConverter) cSBBoxManager.g.getValue()).g3((CSBConversationMeta) it.next()));
                }
                if (CSBBoxManager.this.l3().k3(arrayList)) {
                    CSBBox cSBBoxS3 = CSBBoxManager.this.s3(arrayList);
                    CSBBoxManager.this.k3(cSBBoxS3, "syncCSBConversations");
                    int i2 = 0;
                    if (cSBBoxS3 != null) {
                        iLIZLLL = cSBBoxS3.LIZLLL();
                    } else {
                        iLIZLLL = 0;
                    }
                    if (iLIZLLL != i) {
                        InterfaceC20413314nQ cSBBoxBridge2 = CSBBoxManager.this.getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("CSBBoxMgr unread diff ");
                            sb2.append(iLIZLLL);
                            sb2.append(':');
                            sb2.append(i);
                            C20405914mE.LIZIZ(cSBBoxBridge2, StringBuilderCache.release(sb2), null, 6);
                        }
                        List<CSBConversationMeta> list2 = data;
                        CSBBoxManager cSBBoxManager2 = CSBBoxManager.this;
                        for (T t2 : list2) {
                            InterfaceC20413314nQ cSBBoxBridge3 = cSBBoxManager2.getBridge().getCSBBoxBridge();
                            if (cSBBoxBridge3 != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("meta data: ");
                                sb3.append(t2);
                                C20405914mE.LIZ(cSBBoxBridge3, StringBuilderCache.release(sb3));
                            }
                        }
                        CSBBoxManager cSBBoxManager3 = CSBBoxManager.this;
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            InterfaceC20413314nQ cSBBoxBridge4 = cSBBoxManager3.getBridge().getCSBBoxBridge();
                            if (cSBBoxBridge4 != null) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("conversation: ");
                                sb4.append(next);
                                C20405914mE.LIZ(cSBBoxBridge4, StringBuilderCache.release(sb4));
                            }
                        }
                    }
                    CSBBoxMob cSBBoxMob = CSBBoxMob.LIZ;
                    CSBBoxManager cSBBoxManager4 = CSBBoxManager.this;
                    IMSdkContext imSdkContext = cSBBoxManager4.imSdkContext;
                    BusinessBoxType boxType = cSBBoxManager4.a;
                    int i3 = i;
                    cSBBoxMob.getClass();
                    Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
                    Intrinsics.checkNotNullParameter(boxType, "boxType");
                    if (iLIZLLL > i3) {
                        i2 = 1;
                    } else if (iLIZLLL < i3) {
                        i2 = -1;
                    }
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(imSdkContext);
                    teaEventMonitorBuilder.LIZ = "im_sdk_csb_unread_check";
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(boxType.LIZ), "biz_tag");
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(boxType.LIZIZ), "inbox_type");
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "count_compare");
                    teaEventMonitorBuilder.LJFF();
                    return Unit.INSTANCE;
                }
                InterfaceC20413314nQ cSBBoxBridge5 = CSBBoxManager.this.getBridge().getCSBBoxBridge();
                if (cSBBoxBridge5 == null) {
                    return null;
                }
                C20405914mE.LIZIZ(cSBBoxBridge5, "CSBBoxMgr syncCSBConversations db failed", null, 6);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1859910yOI
    public final void deleteCSBConversation(final String conversationId, final long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CSBBoxMgr deleteCSBConversation cId:");
            sb.append(conversationId);
            sb.append(" index:");
            sb.append(j);
            C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
        }
        executeWrite("deleteCSBConversation", DbType.Customer_Box, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager.deleteCSBConversation.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                CSBConversationModel cSBConversationModelM3 = CSBBoxManager.this.l3().m3(conversationId);
                if (cSBConversationModelM3 == null) {
                    InterfaceC20413314nQ cSBBoxBridge2 = CSBBoxManager.this.getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge2 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("deleteCSBConversation skip ");
                        sb2.append(conversationId);
                        sb2.append(" not exists");
                        C20405914mE.LIZ(cSBBoxBridge2, StringBuilderCache.release(sb2));
                    }
                } else {
                    long j2 = cSBConversationModelM3.LJII;
                    if (j2 <= j) {
                        CSBoxDbProcessor cSBoxDbProcessorL3 = CSBBoxManager.this.l3();
                        String str = conversationId;
                        cSBoxDbProcessorL3.j3(str, new ALambdaS122S1200000_41(CSBBoxManager.this, cSBConversationModelM3, str, 0));
                    } else {
                        InterfaceC20413314nQ cSBBoxBridge3 = CSBBoxManager.this.getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge3 != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("deleteCSBConversation skip minIndex:");
                            sb3.append(j2);
                            sb3.append(" > lastIndex:");
                            sb3.append(j);
                            C20405914mE.LIZ(cSBBoxBridge3, StringBuilderCache.release(sb3));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBBoxManager(IMSdkContext context, BusinessBoxType boxType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        this.a = boxType;
        this.b = new BoxHolder(this.imSdkContext, boxType);
        this.c = new CopyOnWriteArraySet<>();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 29));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 30));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 31));
        this.i = getBridge().getCSBBoxBridge();
        this.j = new CSBBoxLocalCache(this.imSdkContext, boxType);
    }

    public final void k3(final CSBBox cSBBox, String str) {
        final CSBBoxLocalCache cSBBoxLocalCache = this.j;
        if (!Intrinsics.areEqual(cSBBox, cSBBoxLocalCache.b)) {
            if (cSBBox == null) {
                CSBSpUtils.Companion companion = CSBSpUtils.a;
                IMSdkContext iMSdkContext = cSBBoxLocalCache.imSdkContext;
                companion.getClass();
                CSBSpUtils cSBSpUtilsLIZ = CSBSpUtils.Companion.LIZ(iMSdkContext);
                BusinessBoxType type = cSBBoxLocalCache.a;
                cSBSpUtilsLIZ.getClass();
                Intrinsics.checkNotNullParameter(type, "type");
                cSBSpUtilsLIZ.n3(type, CSBSpKeys.CSB_BOX_CACHE.getKey(), null);
                cSBBoxLocalCache.b = null;
            } else {
                cSBBoxLocalCache.execute("updateLocalCSBBox", new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxLocalCache$updateLocalBox$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        try {
                            String json = GsonUtil.getGson().toJson(cSBBox);
                            CSBSpUtils.Companion companion2 = CSBSpUtils.a;
                            IMSdkContext iMSdkContext2 = cSBBoxLocalCache.imSdkContext;
                            companion2.getClass();
                            CSBSpUtils cSBSpUtilsLIZ2 = CSBSpUtils.Companion.LIZ(iMSdkContext2);
                            BusinessBoxType type2 = cSBBoxLocalCache.a;
                            cSBSpUtilsLIZ2.getClass();
                            Intrinsics.checkNotNullParameter(type2, "type");
                            cSBSpUtilsLIZ2.n3(type2, CSBSpKeys.CSB_BOX_CACHE.getKey(), json);
                            cSBBoxLocalCache.b = cSBBox;
                            return Unit.INSTANCE;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.customer_box.CSBBoxLocalCache$updateLocalBox$1", "oru", "java/lang/Exception", ProfileManager.VERSION);
                            InterfaceC20413314nQ cSBBoxBridge = cSBBoxLocalCache.getBridge().getCSBBoxBridge();
                            if (cSBBoxBridge != null) {
                                C20405914mE.LIZIZ(cSBBoxBridge, "getLocalBox error", e, 4);
                                return Unit.INSTANCE;
                            }
                            return null;
                        }
                    }
                });
            }
        }
        this.b.b = cSBBox;
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CSBBoxMgr dispatchUpdateBox [");
            sb.append(str);
            sb.append("] ");
            sb.append(cSBBox);
            C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
        }
        ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$dispatchUpdateBox$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<InterfaceC20442114s4> it = this.a.c.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC20442114s4 next = it.next();
                    CSBBox cSBBox2 = cSBBox;
                    if (cSBBox2 == null) {
                        next.LIZ();
                    } else {
                        next.LIZIZ(cSBBox2);
                    }
                }
            }
        });
    }

    public final void r3(final CSBConversationModel preConv, final CSBConversationModel curConv, final String from) {
        Intrinsics.checkNotNullParameter(preConv, "preConv");
        Intrinsics.checkNotNullParameter(curConv, "curConv");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CSBBoxMgr.");
        sb.append(from);
        ensureInSubThread(StringBuilderCache.release(sb), new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.CSBBoxManager$onNewNotify$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                CSBBox cSBBox;
                CSBConversationUnreadResult cSBConversationUnreadResultLIZIZ;
                CSBConversationUnreadResult cSBConversationUnreadResultLIZIZ2;
                CSBConversationUnreadResult cSBConversationUnreadResult;
                String str;
                Long lValueOf;
                long j;
                InterfaceC20413314nQ cSBBoxBridge;
                CSBBoxManager cSBBoxManager = this.a;
                CSBConversationModel cSBConversationModel = preConv;
                CSBConversationModel cSBConversationModel2 = curConv;
                String str2 = from;
                BoxHolder boxHolder = cSBBoxManager.b;
                synchronized (boxHolder) {
                    if (boxHolder.b == null) {
                        boxHolder.b = boxHolder.g3();
                    }
                    cSBBox = boxHolder.b;
                    Intrinsics.checkNotNull(cSBBox);
                }
                String strLIZIZ = cSBBox.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    CSBBoxUtils cSBBoxUtils = CSBBoxUtils.LIZ;
                    IMSdkContext imSdkContext = cSBBoxManager.imSdkContext;
                    cSBBoxUtils.getClass();
                    Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
                    InterfaceC20413314nQ cSBBoxBridge2 = imSdkContext.getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge2 == null) {
                        cSBConversationUnreadResult = new CSBConversationUnreadResult(0, 0);
                    } else {
                        if (cSBConversationModel == null) {
                            cSBConversationUnreadResultLIZIZ = new CSBConversationUnreadResult(0, 0);
                        } else {
                            cSBConversationUnreadResultLIZIZ = ((C20442514s8) cSBBoxBridge2).LIZIZ(cSBConversationModel);
                        }
                        if (cSBConversationModel2 == null) {
                            cSBConversationUnreadResultLIZIZ2 = new CSBConversationUnreadResult(0, 0);
                        } else {
                            cSBConversationUnreadResultLIZIZ2 = ((C20442514s8) cSBBoxBridge2).LIZIZ(cSBConversationModel2);
                        }
                        cSBConversationUnreadResult = new CSBConversationUnreadResult(cSBConversationUnreadResultLIZIZ2.LIZ - cSBConversationUnreadResultLIZIZ.LIZ, cSBConversationUnreadResultLIZIZ2.LIZIZ - cSBConversationUnreadResultLIZIZ.LIZIZ);
                    }
                    if (cSBBoxManager.getOptions().debuggable && (cSBBoxBridge = cSBBoxManager.getBridge().getCSBBoxBridge()) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("CSBBoxMgr onUpdateSingle unread diff: ");
                        sb2.append(cSBConversationUnreadResult);
                        C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb2));
                    }
                    cSBBox.LIZ(cSBConversationUnreadResult);
                    InterfaceC20413314nQ interfaceC20413314nQ = cSBBoxManager.i;
                    if (interfaceC20413314nQ != null) {
                        if (((C20442514s8) interfaceC20413314nQ).LIZIZ(cSBConversationModel2).LIZ > 0) {
                            CSBMessageModel cSBMessageModel = cSBConversationModel2.LJIIJJI;
                            if (cSBMessageModel != null) {
                                j = cSBMessageModel.LIZLLL;
                            } else {
                                j = 0;
                            }
                            cSBBox.LJIILJJIL(j);
                        }
                        if (Intrinsics.areEqual(cSBBox.LIZIZ(), cSBConversationModel2.LIZ) || cSBConversationModel2.LJIIJ >= cSBBox.LJI()) {
                            cSBBox.LJIIJJI(cSBConversationModel2.LIZ);
                            CSBMessageModel cSBMessageModel2 = cSBConversationModel2.LJIIJJI;
                            Long lValueOf2 = null;
                            if (cSBMessageModel2 != null) {
                                str = cSBMessageModel2.LJ;
                            } else {
                                str = null;
                            }
                            cSBBox.LJIIL(str, new ALambdaS925S0100000_41(cSBBoxManager, 15));
                            cSBBox.LJIILL(cSBConversationModel2.LJIIJ);
                            CSBMessageModel cSBMessageModel3 = cSBConversationModel2.LJIIJJI;
                            if (cSBMessageModel3 != null) {
                                lValueOf = Long.valueOf(cSBMessageModel3.LIZLLL);
                            } else {
                                lValueOf = null;
                            }
                            cSBBox.LJIILIIL(lValueOf);
                            CSBMessageModel cSBMessageModel4 = cSBConversationModel2.LJIIJJI;
                            if (cSBMessageModel4 != null) {
                                lValueOf2 = Long.valueOf(cSBMessageModel4.LIZLLL);
                            }
                            cSBBox.LJIILLIIL(lValueOf2);
                        }
                        cSBBoxManager.k3(cSBBox, str2);
                    }
                } else {
                    cSBBoxManager.k3(cSBBoxManager.j3(str2), str2);
                }
                return Unit.INSTANCE;
            }
        });
    }
}

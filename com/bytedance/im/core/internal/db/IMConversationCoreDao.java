package com.bytedance.im.core.internal.db;

import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.ConversationCoreInfoQueryResult;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.db.IMConversationCoreDao;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.db.bean.ExtKeyValueVersion;
import com.bytedance.im.core.internal.db.dao.conversation.ConversationCoreDaoUtils;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.internal.link.handler.conversation.PullConversationInfoListHandler;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationBaseInfo;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.search.SearchUtils;
import com.bytedance.im.core.search.split.FtsSplitSearchGroupDao;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class IMConversationCoreDao extends SingleDaoProvider implements IIMConversationCoreDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final TableSchema getTableSchema() {
        HashMap map = new HashMap();
        for (IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn : IIMConversationCoreDao.DBConversationCoreColumn.values()) {
            String str = dBConversationCoreColumn.key;
            map.put(str, new ColumnSchema(str, "conversation_core", dBConversationCoreColumn.type));
        }
        return new TableSchema("conversation_core", map, Collections.emptyMap(), Collections.emptyMap(), getCreator());
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists conversation_core (");
        for (IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn : IIMConversationCoreDao.DBConversationCoreColumn.values()) {
            sb.append(dBConversationCoreColumn.key);
            sb.append(" ");
            sb.append(dBConversationCoreColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final void buildIndex() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery("SELECT * FROM conversation_core WHERE " + IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key + " !='' ", null);
                final List<ConversationCoreInfo> listB3 = B3(iCursorRawQuery);
                executeWrite("IMConversationCoreDao.buildIndex()", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14sC
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        IMConversationCoreDao iMConversationCoreDao = this.a;
                        iMConversationCoreDao.w3().h3(listB3);
                        return null;
                    }
                });
                SearchUtils searchUtils = getSearchUtils();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMConversationCoreDao rebuildIndex size=");
                sb.append(((ArrayList) listB3).size());
                searchUtils.reportCost(StringBuilderCache.release(sb), jCurrentTimeMillis2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc8", "buind", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("buildIndex ");
                sb2.append(e);
                loge(StringBuilderCache.release(sb2));
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationCoreDao.buildIndex()", jCurrentTimeMillis);
        } catch (Throwable th) {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final List<String> getCreatorInvalidConIds() throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("select ");
            IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID;
            sb.append(dBConversationCoreColumn.key);
            sb.append(" from conversation_core where ");
            sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key);
            sb.append("<0 and ");
            sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key);
            sb.append(" is not null ");
            iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
            if (iCursorRawQuery != null) {
                try {
                    try {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationCoreColumn.key);
                        ArrayList arrayList = new ArrayList();
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(iCursorRawQuery.getString(columnIndex));
                        }
                        getReportManager().reportDBCost("IMConversationCoreDao.getCreatorInvalidConIds()", jCurrentTimeMillis);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        return arrayList;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc8", "gcre2inv4con37ids", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationCoreDao getCreatorInvalidConIds " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDbHelperMultiInstanceExt().close(iCursor);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDbHelperMultiInstanceExt().close(iCursor);
            throw th;
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final void updateCreatorUid() throws Throwable {
        Map<String, Long> conversationIds = l3().getConversationIds(IMEnum.ConversationType.GROUP_CHAT);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("groupConId: ");
        sb.append(conversationIds);
        logi(StringBuilderCache.release(sb));
        if (conversationIds == null) {
            return;
        }
        if (conversationIds.isEmpty()) {
            getSPUtils().setConCoreInfoCreatorUpdated(true);
            return;
        }
        List<String> creatorInvalidConIds = getCreatorInvalidConIds();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalidConIds: ");
        sb2.append(creatorInvalidConIds);
        logi(StringBuilderCache.release(sb2));
        if (creatorInvalidConIds == null) {
            return;
        }
        if (creatorInvalidConIds.isEmpty()) {
            getSPUtils().setConCoreInfoCreatorUpdated(true);
            return;
        }
        ArrayList arrayList = null;
        for (Map.Entry<String, Long> entry : conversationIds.entrySet()) {
            String key = entry.getKey();
            Long value = entry.getValue();
            if (creatorInvalidConIds.contains(key)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(new ConversationBaseInfo(key, value.longValue(), IMEnum.ConversationType.GROUP_CHAT));
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("conBaseInfoList: ");
        sb3.append(arrayList);
        logi(StringBuilderCache.release(sb3));
        new PullConversationInfoListHandler(this.imSdkContext, new IRequestListener<List<Conversation>>() { // from class: com.bytedance.im.core.internal.db.IMConversationCoreDao.1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMConversationCoreDao iMConversationCoreDao = IMConversationCoreDao.this;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("updateCreatorUid onFailure: ");
                sb4.append(iMError);
                iMConversationCoreDao.loge(StringBuilderCache.release(sb4));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<Conversation> list) {
                IMConversationCoreDao iMConversationCoreDao = IMConversationCoreDao.this;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("result: ");
                sb4.append(list);
                iMConversationCoreDao.logi(StringBuilderCache.release(sb4));
                IMConversationCoreDao.this.getSPUtils().setConCoreInfoCreatorUpdated(true);
            }
        }).F3(0, arrayList);
    }

    public IMConversationCoreDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final Map<String, ConversationCoreInfo> getCoreInfoMap(List<String> list) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        D3(list, map, new HashMap(), new ArrayList(), new ArrayList<>(), true);
        getReportManager().reportDBCost("IMConversationCoreDao.getCoreInfoMap(List)", jCurrentTimeMillis);
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final ConversationCoreInfo get(String str) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        conversationCoreInfoA3 = null;
        conversationCoreInfoA3 = null;
        conversationCoreInfoA3 = null;
        ConversationCoreInfo conversationCoreInfoA3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select * from conversation_core where ");
            sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
            sb.append("=?");
            iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            conversationCoreInfoA3 = A3(iCursorRawQuery);
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc8", "g", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationCoreDao getByMessage ", e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationCoreDao.get(String)", jCurrentTimeMillis);
                        return conversationCoreInfoA3;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDbHelperMultiInstanceExt().close(iCursor);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDbHelperMultiInstanceExt().close(iCursor);
            throw th;
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMConversationCoreDao.get(String)", jCurrentTimeMillis);
        return conversationCoreInfoA3;
    }

    public final void F3(List<ConversationCoreInfo> list) {
        logi("conversation core etx start handleMigratedConvCoreExt");
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        final HashMap map = new HashMap();
        final StringBuilder sb = new StringBuilder();
        final ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ConversationCoreInfo conversationCoreInfo = (ConversationCoreInfo) it.next();
            if (!getSPUtils().S3(conversationCoreInfo.getConversationId())) {
                arrayList2.add(conversationCoreInfo.getConversationId());
                if (conversationCoreInfo.getExt() != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry<String, String> entry : conversationCoreInfo.getExt().entrySet()) {
                        arrayList3.add(new ExtKeyValueVersion(entry.getKey(), entry.getValue(), 0L));
                    }
                    map.put(conversationCoreInfo.getConversationId(), arrayList3);
                    sb.append(conversationCoreInfo.getConversationId());
                    sb.append("|");
                }
            }
        }
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14s0
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                IMConversationCoreDao iMConversationCoreDao = this.a;
                List list2 = arrayList2;
                HashMap map2 = map;
                StringBuilder sb2 = sb;
                iMConversationCoreDao.g3().A3(list2);
                if (iMConversationCoreDao.g3().y3(map2)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("conversation core etx migrate ");
                    sb3.append((Object) sb2);
                    iMConversationCoreDao.logi(StringBuilderCache.release(sb3));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        iMConversationCoreDao.getSPUtils().t4((String) it2.next());
                    }
                    return null;
                }
                iMConversationCoreDao.loge("conversation core ext migrate fail");
                return null;
            }
        };
        if (enableKVSplit()) {
            writeKvDB("handleMigratedConvCoreExt", DbExePriority.NORMAL, iTaskRunnable);
            return;
        }
        IMSdkContext iMSdkContext = this.imSdkContext;
        DbType dbType = DbType.CONV;
        if (iMSdkContext.LIZIZ(dbType)) {
            executeWrite("handleMigratedConvCoreExt", dbType, DbExePriority.NORMAL, iTaskRunnable);
        } else {
            iTaskRunnable.LJLJLLL();
        }
    }

    public final void G3(final List list) {
        final HashMap map = new HashMap();
        final StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ConversationCoreInfo conversationCoreInfo = (ConversationCoreInfo) it.next();
            if (conversationCoreInfo.getExt() != null) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : conversationCoreInfo.getExt().entrySet()) {
                    arrayList.add(new ExtKeyValueVersion(entry.getKey(), entry.getValue(), conversationCoreInfo.getExtVersionByKey(entry.getKey()).longValue()));
                }
                map.put(conversationCoreInfo.getConversationId(), arrayList);
                sb.append(conversationCoreInfo.getConversationId());
                sb.append("|");
            }
        }
        if (enableKVSplit()) {
            writeKvDB("insertOrUpdateCoreExtInfoTable", DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14t3
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationCoreDao iMConversationCoreDao = this.a;
                    HashMap map2 = map;
                    StringBuilder sb2 = sb;
                    List list2 = list;
                    boolean zY3 = iMConversationCoreDao.g3().y3(map2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("insertOrUpdateCoreExtInfoTable ");
                    sb3.append(zY3);
                    sb3.append(" for convId ");
                    sb3.append((Object) sb2);
                    iMConversationCoreDao.logDbFlow(StringBuilderCache.release(sb3));
                    iMConversationCoreDao.x3(list2, zY3);
                    return null;
                }
            });
            return;
        }
        boolean zY3 = g3().y3(map);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("insertOrUpdateCoreExtInfoTable ");
        sb2.append(zY3);
        sb2.append(" for convId ");
        sb2.append((Object) sb);
        logDbFlow(StringBuilderCache.release(sb2));
        x3(list, zY3);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final List<ConversationCoreInfo> getAll(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<ConversationCoreInfo> arrayList = new ArrayList<>();
        if (list.isEmpty()) {
            return arrayList;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM ");
                sb.append("conversation_core");
                sb.append(" WHERE ");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
                sb.append(" IN (");
                for (String str : list) {
                    sb.append("'");
                    sb.append(str);
                    sb.append("'");
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(")");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                arrayList = B3(iCursorRawQuery);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc8", "gal", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationCoreDao getByMessage ", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationCoreDao.getAll(List)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final String getConsultConversationId(String str) {
        String strE3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
                sb.append(", ");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key);
                sb.append(" from ");
                sb.append("conversation_core");
                sb.append(" where ");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key);
                sb.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(getUid())});
                strE3 = E3(iCursorRawQuery, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc8", "gcon24con3id", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConsultConversationId ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                strE3 = "";
            }
            getReportManager().reportDBCost("IMConversationCoreDao.getConsultConversationId(String)", jCurrentTimeMillis);
            return strE3;
        } finally {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        }
    }

    public final ConversationCoreInfo A3(ICursor iCursor) {
        ConversationCoreInfo conversationCoreInfo = new ConversationCoreInfo();
        conversationCoreInfo.setConversationId(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key)));
        conversationCoreInfo.setVersion(iCursor.getLong(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.key)));
        conversationCoreInfo.setName(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key)));
        conversationCoreInfo.setIcon(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key)));
        conversationCoreInfo.setDesc(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.key)));
        conversationCoreInfo.setNotice(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.key)));
        conversationCoreInfo.setOwner(iCursor.getLong(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key)));
        conversationCoreInfo.setSecOwner(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.key)));
        conversationCoreInfo.setSilent(iCursor.getInt(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.key)));
        conversationCoreInfo.setSilentNormalOnly(iCursor.getInt(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.key)));
        conversationCoreInfo.setMode(iCursor.getInt(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.key)));
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().S3(conversationCoreInfo.getConversationId())) {
            final ArrayList arrayList = new ArrayList();
            arrayList.add(conversationCoreInfo.getConversationId());
            Pair pair = (Pair) ((Map) queryKvDBSync("buildCoreInfo", DbExePriority.NORMAL, new HashMap(0), new ITaskRunnable() { // from class: X.14t5
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationCoreDao iMConversationCoreDao = this.a;
                    return iMConversationCoreDao.g3().C3(arrayList);
                }
            })).get(conversationCoreInfo.getConversationId());
            if (pair != null) {
                conversationCoreInfo.setExt((Map) pair.getFirst());
                conversationCoreInfo.setExtVersionMap((Map) pair.getSecond());
            } else if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext)) {
                if (getIMClient().getOptions().serializeExtOpt) {
                    conversationCoreInfo.setExtStrOpt(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key)));
                } else {
                    conversationCoreInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key)));
                }
            }
        } else if (getIMClient().getOptions().serializeExtOpt) {
            conversationCoreInfo.setExtStrOpt(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key)));
        } else {
            conversationCoreInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key)));
        }
        conversationCoreInfo.setCreatorUid(iCursor.getLong(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key)));
        conversationCoreInfo.setCreateTime(iCursor.getLong(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.key)));
        conversationCoreInfo.setSilentSource(iCursor.getInt(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.key)));
        conversationCoreInfo.setSilentUtilTime(iCursor.getLong(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.key)));
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && !getSPUtils().S3(conversationCoreInfo.getConversationId())) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(conversationCoreInfo);
            F3(arrayList2);
        }
        return conversationCoreInfo;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final boolean insertOrUpdate(final ConversationCoreInfo conversationCoreInfo) throws Throwable {
        ISQLiteStatement iSQLiteStatement;
        boolean z;
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversationCoreInfo == null || TextUtils.isEmpty(conversationCoreInfo.getConversationId())) {
            return false;
        }
        ISQLiteDatabase iSQLiteDatabase = null;
        iSQLiteStatementCompileStatement = null;
        iSQLiteStatementCompileStatement = null;
        iSQLiteStatementCompileStatement = null;
        ISQLiteStatement iSQLiteStatementCompileStatement = null;
        iSQLiteDatabase = null;
        try {
            if (getIMClient().getOptions().optOfflineMsgPullCost) {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationCoreDao .insertOrUpdate");
                try {
                    if (getIMDBProxy().replace("conversation_core", null, z3(conversationCoreInfo)) > 0) {
                        z = true;
                        try {
                            executeWrite("insertOrUpdateCoreInfoFTS", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14sB
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() {
                                    IMConversationCoreDao iMConversationCoreDao = this.a;
                                    ConversationCoreInfo info = conversationCoreInfo;
                                    FtsSplitSearchGroupDao ftsSplitSearchGroupDaoW3 = iMConversationCoreDao.w3();
                                    ftsSplitSearchGroupDaoW3.getClass();
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    if (ftsSplitSearchGroupDaoW3.getSearchUtils().g3() && !TextUtils.isEmpty(info.getName())) {
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        ContentValues contentValues = new ContentValues();
                                        try {
                                            contentValues.put("rowid", info.getConversationId());
                                            InterfaceC20431714qO searchBridge = ftsSplitSearchGroupDaoW3.getIMClient().getBridge().getSearchBridge();
                                            if (searchBridge != null) {
                                                contentValues.put("fts_name", searchBridge.LIZIZ(info.getName(), false));
                                            }
                                            ftsSplitSearchGroupDaoW3.g3().z3("fts_group_index_table", contentValues, null);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.i.co.sea.spl15.FtsSplitSearchGroupDao", "insoru", "java/lang/Throwable", ProfileManager.VERSION);
                                            ftsSplitSearchGroupDaoW3.loge("insertOrUpdateGroupFTS", th);
                                            IMMonitor.LIZLLL(ftsSplitSearchGroupDaoW3.imSdkContext, th);
                                        }
                                        ftsSplitSearchGroupDaoW3.getIMPerfMonitor().A3(System.currentTimeMillis() - jCurrentTimeMillis2, "insertOrUpdateGroupFTS");
                                    }
                                    return null;
                                }
                            });
                        } catch (Exception e) {
                            e = e;
                            iSQLiteStatement = iSQLiteStatementCompileStatement;
                            iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                            try {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc8", "insoru", "java/lang/Exception", ProfileManager.VERSION);
                                loge("IMConversationCoreDao insertOrUpdate ", e);
                                IMMonitor.LIZLLL(this.imSdkContext, e);
                                getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMConversationCoreDao .insertOrUpdate", false);
                                getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                                getReportManager().reportDBCost("IMConversationCoreDao.insertOrUpdate(ConversationCoreInfo)", jCurrentTimeMillis);
                                return z;
                            } catch (Throwable th) {
                                th = th;
                                getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMConversationCoreDao .insertOrUpdate", false);
                                getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                                throw th;
                            }
                        }
                    } else {
                        z = false;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                    iSQLiteStatement = null;
                    iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc8", "insoru", "java/lang/Exception", ProfileManager.VERSION);
                    loge("IMConversationCoreDao insertOrUpdate ", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                    getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMConversationCoreDao .insertOrUpdate", false);
                    getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                    getReportManager().reportDBCost("IMConversationCoreDao.insertOrUpdate(ConversationCoreInfo)", jCurrentTimeMillis);
                    return z;
                } catch (Throwable th2) {
                    th = th2;
                    iSQLiteStatement = null;
                    iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                    getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMConversationCoreDao .insertOrUpdate", false);
                    getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                    throw th;
                }
            } else {
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                sb.append("replace into conversation_core(");
                for (IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn : IIMConversationCoreDao.DBConversationCoreColumn.values()) {
                    sb.append(dBConversationCoreColumn.key);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append("?,");
                }
                String string = sb.toString();
                String string2 = sb2.toString();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(string.substring(0, string.length() - 1));
                sb3.append(") values (");
                sb3.append(string2.substring(0, string2.length() - 1));
                sb3.append(");");
                String strRelease = StringBuilderCache.release(sb3);
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationCoreDao .insertOrUpdate");
                try {
                    try {
                        iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(strRelease);
                        y3(iSQLiteStatementCompileStatement, conversationCoreInfo);
                        if (iSQLiteStatementCompileStatement.executeUpdateDelete() > 0) {
                            z = true;
                            executeWrite("insertOrUpdateCoreInfoFTS", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14sB
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() {
                                    IMConversationCoreDao iMConversationCoreDao = this.a;
                                    ConversationCoreInfo info = conversationCoreInfo;
                                    FtsSplitSearchGroupDao ftsSplitSearchGroupDaoW3 = iMConversationCoreDao.w3();
                                    ftsSplitSearchGroupDaoW3.getClass();
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    if (ftsSplitSearchGroupDaoW3.getSearchUtils().g3() && !TextUtils.isEmpty(info.getName())) {
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        ContentValues contentValues = new ContentValues();
                                        try {
                                            contentValues.put("rowid", info.getConversationId());
                                            InterfaceC20431714qO searchBridge = ftsSplitSearchGroupDaoW3.getIMClient().getBridge().getSearchBridge();
                                            if (searchBridge != null) {
                                                contentValues.put("fts_name", searchBridge.LIZIZ(info.getName(), false));
                                            }
                                            ftsSplitSearchGroupDaoW3.g3().z3("fts_group_index_table", contentValues, null);
                                        } catch (Throwable th3) {
                                            CatcherTrace.reportThrowable(th3, "c.b.i.co.sea.spl15.FtsSplitSearchGroupDao", "insoru", "java/lang/Throwable", ProfileManager.VERSION);
                                            ftsSplitSearchGroupDaoW3.loge("insertOrUpdateGroupFTS", th3);
                                            IMMonitor.LIZLLL(ftsSplitSearchGroupDaoW3.imSdkContext, th3);
                                        }
                                        ftsSplitSearchGroupDaoW3.getIMPerfMonitor().A3(System.currentTimeMillis() - jCurrentTimeMillis2, "insertOrUpdateGroupFTS");
                                    }
                                    return null;
                                }
                            });
                        }
                        z = false;
                    } catch (Exception e3) {
                        e = e3;
                        z = false;
                        iSQLiteStatement = iSQLiteStatementCompileStatement;
                        iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc8", "insoru", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationCoreDao insertOrUpdate ", e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMConversationCoreDao .insertOrUpdate", false);
                        getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                        getReportManager().reportDBCost("IMConversationCoreDao.insertOrUpdate(ConversationCoreInfo)", jCurrentTimeMillis);
                        return z;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    iSQLiteStatement = iSQLiteStatementCompileStatement;
                    iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                    getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMConversationCoreDao .insertOrUpdate", false);
                    getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(conversationCoreInfo);
            G3(arrayList);
            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationCoreDao .insertOrUpdate", true);
            getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
        } catch (Exception e4) {
            e = e4;
            z = false;
            iSQLiteStatement = null;
        } catch (Throwable th4) {
            th = th4;
            iSQLiteStatement = null;
        }
        getReportManager().reportDBCost("IMConversationCoreDao.insertOrUpdate(ConversationCoreInfo)", jCurrentTimeMillis);
        return z;
    }

    public final ContentValues z3(ConversationCoreInfo conversationCoreInfo) {
        if (conversationCoreInfo == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key, getCommonUtil().getSafeString(conversationCoreInfo.getConversationId()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.key, Long.valueOf(conversationCoreInfo.getVersion()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key, getCommonUtil().getSafeString(conversationCoreInfo.getName()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.key, getCommonUtil().getSafeString(conversationCoreInfo.getDesc()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key, getCommonUtil().getSafeString(conversationCoreInfo.getIcon()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.key, getCommonUtil().getSafeString(conversationCoreInfo.getNotice()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key, Long.valueOf(conversationCoreInfo.getOwner()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.key, getCommonUtil().getSafeString(conversationCoreInfo.getSecOwner()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.key, Integer.valueOf(conversationCoreInfo.getSilent()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.key, Integer.valueOf(conversationCoreInfo.getSilentNormalOnly()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.key, Integer.valueOf(conversationCoreInfo.getMode()));
        if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext)) {
            if (getIMClient().getOptions().serializeExtOpt) {
                contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key, getCommonUtil().getSafeString(conversationCoreInfo.getExtStrOpt()));
            } else {
                contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key, getCommonUtil().getSafeString(conversationCoreInfo.getExtStr()));
            }
        }
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key, Long.valueOf(conversationCoreInfo.getCreatorUid()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.key, Long.valueOf(conversationCoreInfo.getCreateTime()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.key, Integer.valueOf(conversationCoreInfo.getSilentSource()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.key, Long.valueOf(conversationCoreInfo.getSilentUtilTime()));
        return contentValues;
    }

    public final List<ConversationCoreInfo> B3(ICursor iCursor) {
        if (iCursor == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList();
        int columnIndex = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.key);
        int columnIndex3 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key);
        int columnIndex4 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key);
        int columnIndex5 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.key);
        int columnIndex6 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.key);
        int columnIndex7 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key);
        int columnIndex8 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.key);
        int columnIndex9 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.key);
        int columnIndex10 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.key);
        int columnIndex11 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.key);
        int columnIndex12 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key);
        int columnIndex13 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key);
        int columnIndex14 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.key);
        int columnIndex15 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.key);
        int columnIndex16 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.key);
        final ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        HashMap map2 = new HashMap();
        while (iCursor.moveToNext()) {
            ConversationCoreInfo conversationCoreInfo = new ConversationCoreInfo();
            conversationCoreInfo.setConversationId(iCursor.getString(columnIndex));
            conversationCoreInfo.setVersion(iCursor.getLong(columnIndex2));
            conversationCoreInfo.setName(iCursor.getString(columnIndex3));
            conversationCoreInfo.setIcon(iCursor.getString(columnIndex4));
            conversationCoreInfo.setDesc(iCursor.getString(columnIndex5));
            conversationCoreInfo.setNotice(iCursor.getString(columnIndex6));
            conversationCoreInfo.setOwner(iCursor.getLong(columnIndex7));
            conversationCoreInfo.setSecOwner(iCursor.getString(columnIndex8));
            conversationCoreInfo.setSilent(iCursor.getInt(columnIndex9));
            conversationCoreInfo.setSilentNormalOnly(iCursor.getInt(columnIndex10));
            conversationCoreInfo.setMode(iCursor.getInt(columnIndex11));
            if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().S3(conversationCoreInfo.getConversationId())) {
                arrayList2.add(conversationCoreInfo.getConversationId());
                map.put(conversationCoreInfo.getConversationId(), conversationCoreInfo);
                map2.put(conversationCoreInfo.getConversationId(), iCursor.getString(columnIndex12));
            } else {
                if (getIMClient().getOptions().serializeExtOpt) {
                    conversationCoreInfo.setExtStrOpt(iCursor.getString(columnIndex12));
                } else {
                    conversationCoreInfo.setExtStr(iCursor.getString(columnIndex12));
                }
                arrayList3.add(conversationCoreInfo);
            }
            conversationCoreInfo.setCreatorUid(iCursor.getLong(columnIndex13));
            conversationCoreInfo.setCreateTime(iCursor.getLong(columnIndex14));
            conversationCoreInfo.setSilentSource(iCursor.getInt(columnIndex15));
            conversationCoreInfo.setSilentUtilTime(iCursor.getLong(columnIndex16));
            arrayList.add(conversationCoreInfo);
        }
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
            Map map3 = (Map) queryKvDBSync("buildCoreInfoList2", DbExePriority.NORMAL, new HashMap(0), new ITaskRunnable() { // from class: X.14t4
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationCoreDao iMConversationCoreDao = this.a;
                    return iMConversationCoreDao.g3().C3(arrayList2);
                }
            });
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                ConversationCoreInfo conversationCoreInfo2 = (ConversationCoreInfo) map.get(next);
                Pair pair = (Pair) map3.get(next);
                if (pair != null && conversationCoreInfo2 != null) {
                    conversationCoreInfo2.setExt((Map) pair.getFirst());
                    conversationCoreInfo2.setExtVersionMap((Map) pair.getSecond());
                } else if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext) && conversationCoreInfo2 != null) {
                    if (getIMClient().getOptions().serializeExtOpt) {
                        conversationCoreInfo2.setExtStrOpt((String) map2.get(next));
                    } else {
                        conversationCoreInfo2.setExtStr((String) map2.get(next));
                    }
                }
            }
            F3(arrayList3);
        }
        return arrayList;
    }

    public final void x3(List list, boolean z) {
        if (z) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                getSPUtils().t4(((ConversationCoreInfo) it.next()).getConversationId());
            }
        }
    }

    public final String E3(ICursor iCursor, String str) {
        if (iCursor == null) {
            return "";
        }
        int columnIndex = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key);
        while (iCursor.moveToNext()) {
            Map<String, String> mapConvertMap = GsonUtil.convertMap(iCursor.getString(columnIndex2));
            if (mapConvertMap != null && str.equals(mapConvertMap.get("a:s_service_provider_uid"))) {
                return iCursor.getString(columnIndex);
            }
        }
        return "";
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final ConversationCoreInfoQueryResult LJLLJ(List<String> list, boolean z) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList<ConversationCoreInfo> arrayList2 = new ArrayList<>();
        D3(list, map, map2, arrayList, arrayList2, !z);
        getReportManager().reportDBCost("getCoreInfoMapForBuildConversationList", jCurrentTimeMillis);
        return new ConversationCoreInfoQueryResult(map, map2, arrayList, arrayList2);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final boolean delete(String str, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        sb.append("=?");
        boolean zDelete = iMDBProxy.delete("conversation_core", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("IMConversationCoreDao.delete(String,Boolean)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final boolean LJJJJJL(String str, ConversationCoreInfo conversationCoreInfo) {
        boolean z = false;
        if (!TextUtils.isEmpty(str) && conversationCoreInfo != null && ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ContentValues contentValues = new ContentValues();
            if (getOptions().serializeExtOpt) {
                contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key, conversationCoreInfo.getExtStrOpt());
            } else {
                contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key, conversationCoreInfo.getExtStr());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
            sb.append("=?");
            if (getIMDBProxy().update("conversation_core", contentValues, StringBuilderCache.release(sb), new String[]{str}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("IMConversationCoreDao.updateCoreExt(String,Map)", jCurrentTimeMillis);
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final boolean updateName(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateName:");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            logi(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key, str2);
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
                sb2.append("=?");
                if (iMDBProxy.update("conversation_core", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc8", "una", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateName error", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateName:");
            sb3.append(z);
            logi(StringBuilderCache.release(sb3));
            getReportManager().reportDBCost("IMConversationCoreDao.updateName(String,String)", jCurrentTimeMillis);
        }
        return z;
    }

    public final void y3(ISQLiteStatement iSQLiteStatement, ConversationCoreInfo conversationCoreInfo) {
        if (iSQLiteStatement != null && conversationCoreInfo != null) {
            iSQLiteStatement.clearBindings();
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getConversationId()));
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.ordinal() + 1, conversationCoreInfo.getVersion());
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getName()));
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getIcon()));
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getDesc()));
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getNotice()));
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.ordinal() + 1, conversationCoreInfo.getOwner());
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getSecOwner()));
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.ordinal() + 1, conversationCoreInfo.getSilent());
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.ordinal() + 1, conversationCoreInfo.getSilentNormalOnly());
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.ordinal() + 1, conversationCoreInfo.getMode());
            if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext)) {
                if (getIMClient().getOptions().serializeExtOpt) {
                    iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getExtStrOpt()));
                } else {
                    iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getExtStr()));
                }
            }
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.ordinal() + 1, conversationCoreInfo.getCreatorUid());
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.ordinal() + 1, conversationCoreInfo.getCreateTime());
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.ordinal() + 1, conversationCoreInfo.getSilentSource());
            iSQLiteStatement.bindLong(1 + IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.ordinal(), conversationCoreInfo.getSilentUtilTime());
        }
    }

    public final void D3(List<String> list, Map<String, ConversationCoreInfo> map, Map<String, String> map2, List<String> list2, ArrayList<ConversationCoreInfo> arrayList, boolean z) throws Throwable {
        if (list.size() <= 0) {
            return;
        }
        int i = getIMClient().getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select * from conversation_core where ");
        sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        sb.append(" in (");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = new StringBuilder(strRelease);
        ICursor iCursorRawQuery = null;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i2 != i - 1 && i3 != list.size() - 1) {
                i2++;
                sb2.append("'");
                sb2.append(list.get(i3));
                sb2.append("',");
            } else {
                sb2.append("'");
                sb2.append(list.get(i3));
                sb2.append("')");
                try {
                    try {
                        iCursorRawQuery = getIMDBProxy().rawQuery(sb2.toString(), null);
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    C3(iCursorRawQuery, map, map2, list2, arrayList, z);
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc8", "getCoreInfoMapInner", "java/lang/Exception", ProfileManager.VERSION);
                    loge("IMConversationCoreDao getCoreInfoMap ", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    sb2 = new StringBuilder(strRelease);
                    i2 = 0;
                } catch (Throwable th2) {
                    th = th2;
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    throw th;
                }
                sb2 = new StringBuilder(strRelease);
                i2 = 0;
            }
        }
    }

    public final void C3(ICursor iCursor, Map<String, ConversationCoreInfo> map, Map<String, String> map2, List<String> list, ArrayList<ConversationCoreInfo> arrayList, boolean z) {
        if (iCursor == null) {
            return;
        }
        int columnIndex = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.key);
        int columnIndex3 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key);
        int columnIndex4 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key);
        int columnIndex5 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.key);
        int columnIndex6 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.key);
        int columnIndex7 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key);
        int columnIndex8 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.key);
        int columnIndex9 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.key);
        int columnIndex10 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.key);
        int columnIndex11 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.key);
        int columnIndex12 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key);
        int columnIndex13 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key);
        int columnIndex14 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.key);
        int columnIndex15 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.key);
        int columnIndex16 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.key);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        while (iCursor.moveToNext()) {
            ConversationCoreInfo conversationCoreInfo = new ConversationCoreInfo();
            String string = iCursor.getString(columnIndex);
            conversationCoreInfo.setConversationId(string);
            conversationCoreInfo.setVersion(iCursor.getLong(columnIndex2));
            conversationCoreInfo.setName(iCursor.getString(columnIndex3));
            conversationCoreInfo.setIcon(iCursor.getString(columnIndex4));
            conversationCoreInfo.setDesc(iCursor.getString(columnIndex5));
            conversationCoreInfo.setNotice(iCursor.getString(columnIndex6));
            conversationCoreInfo.setOwner(iCursor.getLong(columnIndex7));
            conversationCoreInfo.setSecOwner(iCursor.getString(columnIndex8));
            conversationCoreInfo.setSilent(iCursor.getInt(columnIndex9));
            conversationCoreInfo.setSilentNormalOnly(iCursor.getInt(columnIndex10));
            conversationCoreInfo.setMode(iCursor.getInt(columnIndex11));
            if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().S3(conversationCoreInfo.getConversationId())) {
                arrayList2.add(conversationCoreInfo.getConversationId());
                ((HashMap) map2).put(conversationCoreInfo.getConversationId(), iCursor.getString(columnIndex12));
            } else {
                if (getIMClient().getOptions().serializeExtOpt) {
                    conversationCoreInfo.setExtStrOpt(iCursor.getString(columnIndex12));
                } else {
                    conversationCoreInfo.setExtStr(iCursor.getString(columnIndex12));
                }
                arrayList3.add(conversationCoreInfo);
            }
            conversationCoreInfo.setCreatorUid(iCursor.getLong(columnIndex13));
            conversationCoreInfo.setCreateTime(iCursor.getLong(columnIndex14));
            conversationCoreInfo.setSilentSource(iCursor.getInt(columnIndex15));
            conversationCoreInfo.setSilentUtilTime(iCursor.getLong(columnIndex16));
            ((HashMap) map).put(string, conversationCoreInfo);
        }
        ((ArrayList) list).addAll(arrayList2);
        arrayList.addAll(arrayList3);
        if (enableKVSplit()) {
            if (z && ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
                new ConversationCoreDaoUtils(this.imSdkContext).g3(arrayList2, arrayList3, map, map2, (Map) queryKvDBSync("buildCoreInfoList", DbExePriority.NORMAL, new HashMap(0), new ITaskRunnable() { // from class: X.14t7
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        IMConversationCoreDao iMConversationCoreDao = this.a;
                        return iMConversationCoreDao.g3().C3(arrayList2);
                    }
                }));
                return;
            }
            return;
        }
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
            Map<String, Pair<Map<String, String>, Map<String, Long>>> mapC3 = g3().C3(arrayList2);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ConversationCoreInfo conversationCoreInfo2 = (ConversationCoreInfo) ((HashMap) map).get(str);
                Pair<Map<String, String>, Map<String, Long>> pair = mapC3.get(str);
                if (pair != null && conversationCoreInfo2 != null) {
                    conversationCoreInfo2.setExt(pair.getFirst());
                    conversationCoreInfo2.setExtVersionMap(pair.getSecond());
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error when query conversation core ext in buildValueList map, convId: ");
                    sb.append(str);
                    loge(StringBuilderCache.release(sb));
                    if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext) && conversationCoreInfo2 != null) {
                        if (getIMClient().getOptions().serializeExtOpt) {
                            conversationCoreInfo2.setExtStrOpt((String) ((HashMap) map2).get(str));
                        } else {
                            conversationCoreInfo2.setExtStr((String) ((HashMap) map2).get(str));
                        }
                    }
                }
            }
            F3(arrayList3);
        }
    }
}

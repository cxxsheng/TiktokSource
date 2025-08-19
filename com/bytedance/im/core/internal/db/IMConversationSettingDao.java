package com.bytedance.im.core.internal.db;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.ConversationSettingInfoQueryResult;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.db.IMConversationSettingDao;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.db.bean.ExtKeyValueVersion;
import com.bytedance.im.core.internal.db.dao.conversation.ConversationSettingDaoUtils;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationSettingInfo;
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

/* loaded from: classes37.dex */
public class IMConversationSettingDao extends SingleDaoProvider implements IIMConversationSettingDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final TableSchema getTableSchema() {
        HashMap map = new HashMap();
        for (IIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn : IIMConversationSettingDao.DBConversationSettingColumn.values()) {
            String str = dBConversationSettingColumn.key;
            map.put(str, new ColumnSchema(str, "conversation_setting", dBConversationSettingColumn.type));
        }
        return new TableSchema("conversation_setting", map, Collections.emptyMap(), Collections.emptyMap(), getCreator());
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists conversation_setting (");
        for (IIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn : IIMConversationSettingDao.DBConversationSettingColumn.values()) {
            sb.append(dBConversationSettingColumn.key);
            sb.append(" ");
            sb.append(dBConversationSettingColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final boolean hasLocalMuteConversations() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C("SELECT ", IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key, " FROM conversation_setting WHERE ", IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key, " = 1 LIMIT 1"), null);
                if (iCursorRawQuery != null) {
                    if (iCursorRawQuery.getCount() > 0) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc15", "halocmutcon16", "java/lang/Exception", ProfileManager.VERSION);
                loge("hasLocalMuteConversations ", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationSettingDao.hasLocalMuteConversations()", jCurrentTimeMillis);
            return z;
        } catch (Throwable th) {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            throw th;
        }
    }

    public IMConversationSettingDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final boolean delete(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
        sb.append("=?");
        boolean zDelete = iMDBProxy.delete("conversation_setting", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("IMConversationSettingDao.delete(String)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final Map<String, ConversationSettingInfo> getSettingInfoMap(List<String> list) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        A3(list, map, new HashMap(), new ArrayList(), new ArrayList<>(), true);
        getReportManager().reportDBCost("IMConversationSettingDao.getSettingInfoMap(List)", jCurrentTimeMillis);
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final ConversationSettingInfo get(String str) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        conversationSettingInfoY3 = null;
        conversationSettingInfoY3 = null;
        conversationSettingInfoY3 = null;
        ConversationSettingInfo conversationSettingInfoY3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select * from conversation_setting where ");
            sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
            sb.append("=?");
            iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            conversationSettingInfoY3 = y3(iCursorRawQuery);
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc15", "g", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationSettingDao getByMessage ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationSettingDao.get(String)", jCurrentTimeMillis);
                        return conversationSettingInfoY3;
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
        getReportManager().reportDBCost("IMConversationSettingDao.get(String)", jCurrentTimeMillis);
        return conversationSettingInfoY3;
    }

    public final void B3(List<ConversationSettingInfo> list) {
        logd("conversation setting ext start handleMigratedConvSettingsExt");
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        final HashMap map = new HashMap();
        final StringBuilder sb = new StringBuilder();
        final ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ConversationSettingInfo conversationSettingInfo = (ConversationSettingInfo) it.next();
            if (!getSPUtils().T3(conversationSettingInfo.getConversationId())) {
                arrayList2.add(conversationSettingInfo.getConversationId());
                if (conversationSettingInfo.getExt() != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry<String, String> entry : conversationSettingInfo.getExt().entrySet()) {
                        arrayList3.add(new ExtKeyValueVersion(entry.getKey(), entry.getValue(), 0L));
                    }
                    map.put(conversationSettingInfo.getConversationId(), arrayList3);
                    sb.append(conversationSettingInfo.getConversationId());
                    sb.append("|");
                }
            }
        }
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14s1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                IMConversationSettingDao iMConversationSettingDao = this.a;
                List list2 = arrayList2;
                HashMap map2 = map;
                StringBuilder sb2 = sb;
                iMConversationSettingDao.h3().A3(list2);
                boolean zY3 = iMConversationSettingDao.h3().y3(map2);
                if (zY3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("conversation settings etx migrate ");
                    sb3.append((Object) sb2);
                    iMConversationSettingDao.logi(StringBuilderCache.release(sb3));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        iMConversationSettingDao.getSPUtils().u4((String) it2.next());
                    }
                } else {
                    iMConversationSettingDao.loge("conversation setting ext migrate fail");
                }
                return Boolean.valueOf(zY3);
            }
        };
        if (enableKVSplit()) {
            writeKvDB("handleMigratedConvSettingsExt", DbExePriority.NORMAL, iTaskRunnable);
            return;
        }
        DbType dbType = DbType.CONV;
        if (controlDbWrite(dbType)) {
            executeWrite("handleMigratedConvSettingsExt", dbType, DbExePriority.NORMAL, iTaskRunnable);
        } else {
            iTaskRunnable.LJLJLLL();
        }
    }

    public final void C3(List list) {
        final HashMap map = new HashMap();
        final StringBuilder sb = new StringBuilder();
        final ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ConversationSettingInfo conversationSettingInfo = (ConversationSettingInfo) it.next();
            arrayList.add(conversationSettingInfo.getConversationId());
            if (conversationSettingInfo.getExt() != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry<String, String> entry : conversationSettingInfo.getExt().entrySet()) {
                    arrayList2.add(new ExtKeyValueVersion(entry.getKey(), entry.getValue(), conversationSettingInfo.getExtVersionByKey(entry.getKey()).longValue()));
                }
                map.put(conversationSettingInfo.getConversationId(), arrayList2);
                sb.append(conversationSettingInfo.getConversationId());
                sb.append("|");
            }
        }
        if (enableKVSplit()) {
            writeKvDB("insertOrUpdateSettingExtIntoTable", DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14s2
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationSettingDao iMConversationSettingDao = this.a;
                    HashMap map2 = map;
                    StringBuilder sb2 = sb;
                    List list2 = arrayList;
                    boolean zY3 = iMConversationSettingDao.h3().y3(map2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("insertOrUpdateSettingExtIntoTable ");
                    sb3.append(zY3);
                    sb3.append(" for id ");
                    sb3.append((Object) sb2);
                    iMConversationSettingDao.logi(StringBuilderCache.release(sb3));
                    if (zY3) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            iMConversationSettingDao.getSPUtils().u4((String) it2.next());
                        }
                    }
                    return Boolean.valueOf(zY3);
                }
            });
            return;
        }
        boolean zY3 = h3().y3(map);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("insertOrUpdateSettingExtIntoTable ");
        sb2.append(zY3);
        sb2.append(" for id ");
        sb2.append((Object) sb);
        logi(StringBuilderCache.release(sb2));
        if (zY3) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                getSPUtils().u4((String) it2.next());
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final boolean insertOrUpdate(ConversationSettingInfo conversationSettingInfo) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (conversationSettingInfo == null || TextUtils.isEmpty(conversationSettingInfo.getConversationId())) {
            return false;
        }
        ISQLiteStatement iSQLiteStatementCompileStatement = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                sb.append("replace into conversation_setting(");
                for (IIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn : IIMConversationSettingDao.DBConversationSettingColumn.values()) {
                    sb.append(dBConversationSettingColumn.key);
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
                iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(StringBuilderCache.release(sb3));
                if (iSQLiteStatementCompileStatement != null) {
                    x3(iSQLiteStatementCompileStatement, conversationSettingInfo);
                    if (iSQLiteStatementCompileStatement.executeUpdateDelete() > 0) {
                        z = true;
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(conversationSettingInfo);
                C3(arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc15", "insoru", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationSettingDao insertOrUpdate", e);
                getIMDBProxy().monitorDBException(iSQLiteStatementCompileStatement, e);
            }
            getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
            getReportManager().reportDBCost("IMConversationSettingDao.insertOrUpdate(ConversationSettingInfo)", jCurrentTimeMillis);
            return z;
        } catch (Throwable th) {
            getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
            throw th;
        }
    }

    public final ConversationSettingInfo y3(ICursor iCursor) {
        ConversationSettingInfo conversationSettingInfo = new ConversationSettingInfo();
        conversationSettingInfo.setConversationId(iCursor.getString(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key)));
        conversationSettingInfo.setVersion(iCursor.getLong(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_VERSION.key)));
        conversationSettingInfo.setStickTop(iCursor.getInt(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_STICK_TOP.key)));
        conversationSettingInfo.setMute(iCursor.getInt(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key)));
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().T3(conversationSettingInfo.getConversationId())) {
            final ArrayList arrayList = new ArrayList();
            arrayList.add(conversationSettingInfo.getConversationId());
            Pair pair = (Pair) ((Map) queryKvDBSync("buildSettingInfo", DbExePriority.NORMAL, new HashMap(0), new ITaskRunnable() { // from class: X.14t6
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationSettingDao iMConversationSettingDao = this.a;
                    return iMConversationSettingDao.h3().C3(arrayList);
                }
            })).get(conversationSettingInfo.getConversationId());
            if (pair != null) {
                conversationSettingInfo.setExt((Map) pair.getFirst());
                conversationSettingInfo.setExtVersionMap((Map) pair.getSecond());
            } else if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext)) {
                if (getIMClient().getOptions().serializeExtOpt) {
                    conversationSettingInfo.setExtStrOpt(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key)));
                } else {
                    conversationSettingInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key)));
                }
            }
        } else if (getIMClient().getOptions().serializeExtOpt) {
            conversationSettingInfo.setExtStrOpt(iCursor.getString(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.key)));
        } else {
            conversationSettingInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.key)));
        }
        conversationSettingInfo.setFavor(iCursor.getInt(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_FAVORITE.key)));
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && !getSPUtils().T3(conversationSettingInfo.getConversationId())) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(conversationSettingInfo);
            B3(arrayList2);
        }
        return conversationSettingInfo;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final ConversationSettingInfoQueryResult LLLIIII(List<String> list, boolean z) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList<ConversationSettingInfo> arrayList2 = new ArrayList<>();
        A3(list, map, map2, arrayList, arrayList2, !z);
        getReportManager().reportDBCost("getSettingInfoMapForBuildConversationList", jCurrentTimeMillis);
        return new ConversationSettingInfoQueryResult(map, map2, arrayList, arrayList2);
    }

    public final void x3(ISQLiteStatement iSQLiteStatement, ConversationSettingInfo conversationSettingInfo) {
        if (conversationSettingInfo != null) {
            iSQLiteStatement.clearBindings();
            iSQLiteStatement.bindString(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.ordinal() + 1, getCommonUtil().getSafeString(conversationSettingInfo.getConversationId()));
            iSQLiteStatement.bindLong(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_VERSION.ordinal() + 1, conversationSettingInfo.getVersion());
            iSQLiteStatement.bindLong(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_STICK_TOP.ordinal() + 1, conversationSettingInfo.getStickTop());
            iSQLiteStatement.bindLong(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.ordinal() + 1, conversationSettingInfo.getMute());
            if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext)) {
                if (getIMClient().getOptions().serializeExtOpt) {
                    iSQLiteStatement.bindString(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.ordinal() + 1, getCommonUtil().getSafeString(conversationSettingInfo.getExtStrOpt()));
                } else {
                    iSQLiteStatement.bindString(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.ordinal() + 1, getCommonUtil().getSafeString(conversationSettingInfo.getExtStr()));
                }
            }
            iSQLiteStatement.bindLong(1 + IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_FAVORITE.ordinal(), conversationSettingInfo.getFavor());
        }
    }

    public final void A3(List<String> list, Map<String, ConversationSettingInfo> map, Map<String, String> map2, List<String> list2, ArrayList<ConversationSettingInfo> arrayList, boolean z) throws Throwable {
        if (list.size() <= 0) {
            return;
        }
        int i = getIMClient().getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select * from conversation_setting where ");
        sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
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
                    z3(iCursorRawQuery, map, map2, list2, arrayList, z);
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc15", "getSettingInfoMapInner", "java/lang/Exception", ProfileManager.VERSION);
                    loge("IMConversationSettingDao getSettingInfoMap ", e);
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

    public final void z3(ICursor iCursor, Map<String, ConversationSettingInfo> map, Map<String, String> map2, final List<String> list, ArrayList<ConversationSettingInfo> arrayList, boolean z) {
        if (iCursor == null) {
            return;
        }
        int columnIndex = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_VERSION.key);
        int columnIndex3 = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_STICK_TOP.key);
        int columnIndex4 = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key);
        int columnIndex5 = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.key);
        int columnIndex6 = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_FAVORITE.key);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        while (iCursor.moveToNext()) {
            ConversationSettingInfo conversationSettingInfo = new ConversationSettingInfo();
            String string = iCursor.getString(columnIndex);
            conversationSettingInfo.setConversationId(string);
            conversationSettingInfo.setVersion(iCursor.getLong(columnIndex2));
            conversationSettingInfo.setStickTop(iCursor.getInt(columnIndex3));
            conversationSettingInfo.setMute(iCursor.getInt(columnIndex4));
            if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().T3(conversationSettingInfo.getConversationId())) {
                arrayList2.add(conversationSettingInfo.getConversationId());
                ((HashMap) map2).put(conversationSettingInfo.getConversationId(), iCursor.getString(columnIndex5));
            } else {
                if (getIMClient().getOptions().serializeExtOpt) {
                    conversationSettingInfo.setExtStrOpt(iCursor.getString(columnIndex5));
                } else {
                    conversationSettingInfo.setExtStr(iCursor.getString(columnIndex5));
                }
                arrayList3.add(conversationSettingInfo);
            }
            conversationSettingInfo.setFavor(iCursor.getInt(columnIndex6));
            ((HashMap) map).put(string, conversationSettingInfo);
        }
        ((ArrayList) list).addAll(arrayList2);
        arrayList.addAll(arrayList3);
        if (enableKVSplit()) {
            if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && z) {
                new ConversationSettingDaoUtils(this.imSdkContext).g3(arrayList2, arrayList3, map, map2, (Map) queryKvDBSync("buildSettingInfoList", DbExePriority.NORMAL, new HashMap(0), new ITaskRunnable() { // from class: X.14t8
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        IMConversationSettingDao iMConversationSettingDao = this.a;
                        return iMConversationSettingDao.h3().C3(list);
                    }
                }));
                return;
            }
            return;
        }
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
            Map<String, Pair<Map<String, String>, Map<String, Long>>> mapC3 = h3().C3(arrayList2);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ConversationSettingInfo conversationSettingInfo2 = (ConversationSettingInfo) ((HashMap) map).get(str);
                Pair<Map<String, String>, Map<String, Long>> pair = mapC3.get(str);
                if (pair != null && conversationSettingInfo2 != null) {
                    conversationSettingInfo2.setExt(pair.getFirst());
                    conversationSettingInfo2.setExtVersionMap(pair.getSecond());
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error when query conversation settings ext in buildValueList, convId: ");
                    sb.append(str);
                    loge(StringBuilderCache.release(sb));
                    if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext) && conversationSettingInfo2 != null) {
                        if (getIMClient().getOptions().serializeExtOpt) {
                            conversationSettingInfo2.setExtStrOpt((String) ((HashMap) map2).get(str));
                        } else {
                            conversationSettingInfo2.setExtStr((String) ((HashMap) map2).get(str));
                        }
                    }
                }
            }
            B3(arrayList3);
        }
    }
}

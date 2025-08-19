package com.bytedance.im.core.internal.db.dao.conversation;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMConversationIntegrityDao extends IMConversationCommonDao implements IIMConversationIntegrityDao {
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final Map<String, Integer> getAllConversationIdMap() throws Throwable {
        ICursor iCursorRawQuery;
        HashMap map;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("getAllConversationIdMap");
        ICursor iCursor = null;
        map = null;
        HashMap map2 = null;
        iCursor = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
                sb.append(dBConversationColumn.key);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                IMBaseConversationDao.DBConversationColumn dBConversationColumn2 = IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED;
                sb.append(dBConversationColumn2.key);
                sb.append(" from conversation_list where ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0");
                iCursorRawQuery = getIMDBProxy().rawQuery(IMBaseConversationDao.x3(sb.toString()), null);
                if (iCursorRawQuery != null) {
                    try {
                        try {
                            HashMap map3 = new HashMap();
                            try {
                                int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                                int columnIndex2 = iCursorRawQuery.getColumnIndex(dBConversationColumn2.key);
                                while (iCursorRawQuery.moveToNext()) {
                                    map3.put(iCursorRawQuery.getString(columnIndex), Integer.valueOf(iCursorRawQuery.getInt(columnIndex2)));
                                }
                                map2 = map3;
                            } catch (Exception e) {
                                e = e;
                                map2 = map3;
                                map = map2;
                                iCursor = iCursorRawQuery;
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc3", "galcon3idma", "java/lang/Exception", ProfileManager.VERSION);
                                loge("getAllConversationIdMap " + e);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                IMMonitor.LIZLLL(this.imSdkContext, e);
                                getIMDBHelper().close(iCursor);
                                return map;
                            }
                        } catch (Throwable th) {
                            th = th;
                            getIMDBHelper().close(iCursorRawQuery);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
                getReportManager().reportDBCost("IMConversationIntegrityDao.getAllConversationIdMap()", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return map2;
            } catch (Exception e3) {
                e = e3;
                map = null;
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = iCursor;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final List<String> getAllConversationId() throws Throwable {
        ICursor iCursorRawQuery;
        ArrayList arrayList;
        ArrayList arrayList2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("getAllConversationId");
        ICursor iCursor = null;
        arrayList = null;
        ArrayList arrayList3 = null;
        iCursor = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
                sb.append(dBConversationColumn.key);
                sb.append(" from conversation_list where ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0");
                iCursorRawQuery = getIMDBProxy().rawQuery(IMBaseConversationDao.x3(sb.toString()), null);
                if (iCursorRawQuery != null) {
                    try {
                        try {
                            arrayList2 = new ArrayList();
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                            while (iCursorRawQuery.moveToNext()) {
                                arrayList2.add(iCursorRawQuery.getString(columnIndex));
                            }
                            arrayList3 = arrayList2;
                        } catch (Exception e2) {
                            e = e2;
                            arrayList3 = arrayList2;
                            arrayList = arrayList3;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc3", "galcon3id", "java/lang/Exception", ProfileManager.VERSION);
                            loge("getAllConversationId " + e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            IMMonitor.LIZLLL(this.imSdkContext, e);
                            getIMDBHelper().close(iCursor);
                            return arrayList;
                        }
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                }
                getReportManager().reportDBCost("IMConversationIntegrityDao.getAllConversationId()", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return arrayList3;
            } catch (Exception e3) {
                e = e3;
                arrayList = null;
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = iCursor;
        }
    }

    public IMConversationIntegrityDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final ArrayList<Long> getAllConversaionShortId(int i) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("getAllConversationShortId");
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList<Long> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_SHORT_ID;
                sb.append(dBConversationColumn.key);
                sb.append(" from conversation_list where ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0");
                String str = IMBaseConversationDao.x3(sb.toString()) + " order by " + IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key + " desc ";
                if (z) {
                    str = str + "limit " + i;
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str, null);
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(Long.valueOf(iCursorRawQuery.getLong(columnIndex)));
                    }
                }
                getReportManager().reportDBCost("IMConversationIntegrityDao.getAllConversaionShortId(Int)", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc3", "galcon65sho2id", "java/lang/Exception", ProfileManager.VERSION);
                loge("getAllConversationShortId " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final String getConversationIdFromUidSync(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || "0".equals(str)) {
            return "";
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("SELECT ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
                sb.append(dBConversationColumn.key);
                sb.append(" FROM conversation_list WHERE ");
                sb.append(dBConversationColumn.key);
                sb.append(" LIKE '%");
                sb.append(str);
                sb.append("%'");
                String string = sb.toString();
                if (getCommonUtil().l3()) {
                    string = string + " AND " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(string, null);
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                    String string2 = "";
                    while (iCursorRawQuery.moveToNext()) {
                        string2 = iCursorRawQuery.getString(columnIndex);
                    }
                    getReportManager().reportDBCost("IMConversationIntegrityDao.getConversationIdFromUidSync(String)", jCurrentTimeMillis);
                    return string2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc3", "gcon3idfuidsy", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationIdFromUidSync " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            return "";
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final List<String> batchGetConversationIdFromUidSync(List<String> list) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT ");
            sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb.append(" FROM ");
            sb.append("conversation_list");
            sb.append(" WHERE (");
            for (String str : list) {
                if (str != null && !"0".equals(str)) {
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                    sb.append(" LIKE '%");
                    sb.append(str);
                    sb.append("%' OR )");
                }
            }
            sb.delete(sb.length() - 5, sb.length() - 1);
            if (getCommonUtil().l3()) {
                sb.append(" AND ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                sb.append("=");
                sb.append(0);
            }
            iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
            if (iCursorRawQuery != null) {
                try {
                    int columnIndex = iCursorRawQuery.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(iCursorRawQuery.getString(columnIndex));
                    }
                    getReportManager().reportDBCost("IMConversationIntegrityDao.batchGetConversationIdFromUidSync(List)", jCurrentTimeMillis);
                    getIMDBHelper().close(iCursorRawQuery);
                    return arrayList;
                } catch (Exception e) {
                    e = e;
                    try {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc3", "batgcon3idfuidsy", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getConversationIdFromUidSync " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        iCursor = iCursorRawQuery;
                        getIMDBHelper().close(iCursor);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iCursor = iCursorRawQuery;
                    getIMDBHelper().close(iCursor);
                    throw th;
                }
            }
            getIMDBHelper().close(iCursorRawQuery);
            return null;
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final Map<String, Long> getConversationIds(int i) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("select ");
            IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
            sb.append(dBConversationColumn.key);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn2 = IMBaseConversationDao.DBConversationColumn.COLUMN_SHORT_ID;
            sb.append(dBConversationColumn2.key);
            sb.append(" from conversation_list");
            String string = sb.toString();
            if (i > 0) {
                string = string + " where " + IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key + "=" + i;
                if (getCommonUtil().l3()) {
                    string = string + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
            } else if (getCommonUtil().l3()) {
                string = string + " where " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
            }
            iCursorRawQuery = getIMDBProxy().rawQuery(string, null);
            if (iCursorRawQuery != null) {
                try {
                    HashMap map = new HashMap();
                    int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                    int columnIndex2 = iCursorRawQuery.getColumnIndex(dBConversationColumn2.key);
                    while (iCursorRawQuery.moveToNext()) {
                        map.put(iCursorRawQuery.getString(columnIndex), Long.valueOf(iCursorRawQuery.getLong(columnIndex2)));
                    }
                    getReportManager().reportDBCost("IMConversationIntegrityDao.getConversationIds(Int)", jCurrentTimeMillis);
                    getIMDBHelper().close(iCursorRawQuery);
                    return map;
                } catch (Exception e) {
                    e = e;
                    try {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc3", "gcon3ids", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getAllGroupConversationIds " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        iCursor = iCursorRawQuery;
                        getIMDBHelper().close(iCursor);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iCursor = iCursorRawQuery;
                    getIMDBHelper().close(iCursor);
                    throw th;
                }
            }
            getIMDBHelper().close(iCursorRawQuery);
            return null;
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final List<String> getAllConversationId(boolean z, int i) throws Throwable {
        ICursor iCursorRawQuery;
        ArrayList arrayList;
        ArrayList arrayList2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("getAllConversationId");
        ICursor iCursor = null;
        arrayList = null;
        ArrayList arrayList3 = null;
        iCursor = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
                sb.append(dBConversationColumn.key);
                sb.append(" from conversation_list where ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0");
                iCursorRawQuery = getIMDBProxy().rawQuery(IMBaseConversationDao.x3(sb.toString()), null);
                if (iCursorRawQuery != null) {
                    try {
                        try {
                            arrayList2 = new ArrayList();
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                            while (iCursorRawQuery.moveToNext()) {
                                arrayList2.add(iCursorRawQuery.getString(columnIndex));
                            }
                            arrayList3 = arrayList2;
                        } catch (Exception e2) {
                            e = e2;
                            arrayList3 = arrayList2;
                            arrayList = arrayList3;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc3", "galcon3id", "java/lang/Exception", ProfileManager.VERSION);
                            loge("getAllConversationId " + e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            IMMonitor.LIZLLL(this.imSdkContext, e);
                            getIMDBHelper().close(iCursor);
                            return arrayList;
                        }
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                }
                getReportManager().reportDBCost("IMConversationIntegrityDao.getAllConversationId(Boolean,Int)", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return arrayList3;
            } catch (Exception e3) {
                e = e3;
                arrayList = null;
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = iCursor;
        }
    }
}

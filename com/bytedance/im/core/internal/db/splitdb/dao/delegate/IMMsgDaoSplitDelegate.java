package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import O.O;
import X.InterfaceC20383114iY;
import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.db.extensions.QuerySQLExtensionsForCleanPage;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMAttachmentDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgPropertyDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.utils.CommonUtil;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.label.ConversationLabelCalculator2;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DbQueryMessageParam;
import com.bytedance.im.core.model.DbUpdateMessageParam;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes37.dex */
public final class IMMsgDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC20383114iY {
    @Override // X.InterfaceC20383114iY
    public final Message getTargetMsgByIndex(String str, long j) {
        return null;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean updateMessageLocalExt(String str, Map<String, String> map) {
        return false;
    }

    @Override // X.InterfaceC20383114iY
    public final Map<Integer, Long> y1() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((ArrayList) getIMMessageDBProxy().A3()).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Integer numValueOf = Integer.valueOf(iIntValue);
            SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
            splitDbIMMsgDaoS3.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ICursor iCursor = null;
            long j = 0;
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().getClass();
                String strB3 = IMMessageDBProxy.B3(iIntValue, 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT MAX(rowid) AS rowid FROM ");
                sb.append(strB3);
                ICursor iCursorG3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().G3(iIntValue, StringBuilderCache.release(sb), null);
                if (iCursorG3 != null) {
                    if (iCursorG3.moveToFirst()) {
                        j = iCursorG3.getLong(iCursorG3.getColumnIndex("rowid"));
                    }
                    iCursor = iCursorG3;
                }
            } finally {
                try {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                    splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMaxRowid(Int)", jCurrentTimeMillis);
                    linkedHashMap.put(numValueOf, Long.valueOf(j));
                } catch (Throwable th) {
                }
            }
            splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMaxRowid(Int)", jCurrentTimeMillis);
            linkedHashMap.put(numValueOf, Long.valueOf(j));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:21|31|22|38) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00de, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00df, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.i.co.in.db.sp.da.spl2", "galmscou", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r8.loge("getAllMsgCount", r6);
        com.bytedance.im.core.metric.IMMonitor.LIZLLL(r8.imSdkContext, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0100, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0108, code lost:
    
        throw r1;
     */
    @Override // X.InterfaceC20383114iY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getAllMsgCount() {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgDaoSplitDelegate.getAllMsgCount():int");
    }

    @Override // X.InterfaceC20383114iY
    public final List<String> getSendingUuidList() {
        long j;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        if (splitDbIMMsgDaoS3.getSPUtils().V3()) {
            j = -1;
        } else {
            j = 0;
        }
        String[] strArr = {String.valueOf(j), String.valueOf(splitDbIMMsgDaoS3.getUid()), "2"};
        Iterator it = ((ArrayList) splitDbIMMsgDaoS3.getIMMessageDBProxy().A3()).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            try {
                StringsKt.clear(sb);
                splitDbIMMsgDaoS3.getIMMessageDBProxy().getClass();
                List listD3 = IMMessageDBProxy.D3();
                Iterator it2 = ((ArrayList) listD3).iterator();
                int i = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    int iIntValue2 = ((Number) next).intValue();
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().getClass();
                    String strB3 = IMMessageDBProxy.B3(iIntValue, iIntValue2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SELECT ");
                    sb2.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
                    sb2.append(" FROM ");
                    sb2.append(strB3);
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" WHERE ");
                    sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.getKey());
                    sb3.append("<=?");
                    sb.append(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" AND ");
                    sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SENDER.getKey());
                    sb4.append("=?");
                    sb.append(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(" AND ");
                    sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_STATUS.getKey());
                    sb5.append("<?");
                    sb.append(StringBuilderCache.release(sb5));
                    if (i < ((ArrayList) listD3).size() - 1) {
                        sb.append(" UNION ");
                    }
                    i = i2;
                }
                IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorG3 = iMMessageDBProxy.G3(iIntValue, string, strArr);
                if (iCursorG3 != null) {
                    int columnIndex = iCursorG3.getColumnIndex(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
                    while (iCursorG3.moveToNext()) {
                        String string2 = iCursorG3.getString(columnIndex);
                        if (string2 != null) {
                            arrayList.add(string2);
                        }
                    }
                } else {
                    iCursorG3 = null;
                }
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorG3);
            } finally {
                try {
                } finally {
                }
            }
        }
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getSendingUuidList()", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean markUnSendFail() {
        long j;
        Iterator it = ((ArrayList) getIMMessageDBProxy().A3()).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
            splitDbIMMsgDaoS3.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            splitDbIMMsgDaoS3.logDbFlow("markUnSendFail");
            if (splitDbIMMsgDaoS3.getSPUtils().V3()) {
                j = -1;
            } else {
                j = 0;
            }
            String[] strArr = {"3", String.valueOf(j), String.valueOf(splitDbIMMsgDaoS3.getUid()), "2"};
            splitDbIMMsgDaoS3.getIMMessageDBProxy().getClass();
            Iterator it2 = ((ArrayList) IMMessageDBProxy.D3()).iterator();
            while (true) {
                boolean z = true;
                while (it2.hasNext()) {
                    int iIntValue2 = ((Number) it2.next()).intValue();
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().getClass();
                    String strB3 = IMMessageDBProxy.B3(iIntValue, iIntValue2);
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("UPDATE ");
                    sb2.append(strB3);
                    sb2.append(" SET ");
                    SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_STATUS;
                    sb2.append(dBMsgColumn.getKey());
                    sb2.append("=?");
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" WHERE ");
                    sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.getKey());
                    sb3.append("<=?");
                    sb.append(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" AND ");
                    sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SENDER.getKey());
                    sb4.append("=?");
                    sb.append(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(" AND ");
                    sb5.append(dBMsgColumn.getKey());
                    sb5.append("<?");
                    sb.append(StringBuilderCache.release(sb5));
                    if (z) {
                        IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        iMMessageDBProxy.getClass();
                        if (iMMessageDBProxy.k3(iMMessageDBProxy.x3(iIntValue, true), string, strArr)) {
                            break;
                        }
                    }
                    z = false;
                }
            }
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.markUnSendFail(Int)", jCurrentTimeMillis);
        }
        return true;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean updateTableFlag() {
        LinkedHashMap linkedHashMap;
        ISQLiteDatabase iSQLiteDatabaseG3;
        IMMessageDBProxy iMMessageDBProxy;
        ICursor iCursorG3;
        IMMessageDBProxy iMMessageDBProxy2;
        int i;
        String strB3;
        StringBuilder sb;
        ICursor iCursorG32;
        String string;
        ICursor iCursorG33;
        String string2;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SplitDbIMAttachmentDao splitDbIMAttachmentDaoL3 = splitDbIMMsgDaoS3.l3();
        splitDbIMAttachmentDaoL3.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("SELECT ");
        sb3.append(SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_CONVERSATION_ID.getKey());
        sb3.append(',');
        sb2.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(' ');
        sb4.append(SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_UUID.getKey());
        sb4.append(" FROM attachment");
        sb2.append(StringBuilderCache.release(sb4));
        Iterator it = ((ArrayList) splitDbIMAttachmentDaoL3.getIMMessageDBProxy().A3()).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            try {
                IMMessageDBProxy iMMessageDBProxy3 = splitDbIMAttachmentDaoL3.getIMMessageDBProxy();
                try {
                    String string3 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    iCursorG33 = iMMessageDBProxy3.G3(iIntValue, string3, null);
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl20", "gmsuuma", "java/lang/Throwable", ProfileManager.VERSION);
                        splitDbIMAttachmentDaoL3.loge("getMsgUuidMap", th);
                        IMMonitor.LIZLLL(splitDbIMAttachmentDaoL3.imSdkContext, th);
                        iCursorG33 = null;
                        splitDbIMAttachmentDaoL3.getIMMessageDBProxy().close(iCursorG33);
                    } catch (Throwable th2) {
                        splitDbIMAttachmentDaoL3.getIMMessageDBProxy().close((ICursor) null);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (iCursorG33 != null) {
                int columnIndex = iCursorG33.getColumnIndex(SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_CONVERSATION_ID.getKey());
                int columnIndex2 = iCursorG33.getColumnIndex(SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_UUID.getKey());
                while (iCursorG33.moveToNext()) {
                    String string4 = iCursorG33.getString(columnIndex);
                    if (string4 != null && (string2 = iCursorG33.getString(columnIndex2)) != null) {
                        linkedHashMap2.put(string2, string4);
                    }
                }
            } else {
                iCursorG33 = null;
            }
            splitDbIMAttachmentDaoL3.getIMMessageDBProxy().close(iCursorG33);
        }
        splitDbIMAttachmentDaoL3.getReportManager().reportDBCost("SplitDbIMAttachmentDao.getMsgUuidMap()", jCurrentTimeMillis2);
        SplitDbIMMsgPropertyDao splitDbIMMsgPropertyDaoU3 = splitDbIMMsgDaoS3.u3();
        splitDbIMMsgPropertyDaoU3.getClass();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        StringBuilder sb5 = new StringBuilder();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("SELECT ");
        sb6.append(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.getKey());
        sb6.append(',');
        sb5.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(' ');
        sb7.append(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey());
        sb7.append(" FROM msg_property_new");
        sb5.append(StringBuilderCache.release(sb7));
        Iterator it2 = ((ArrayList) splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().A3()).iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            try {
                IMMessageDBProxy iMMessageDBProxy4 = splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy();
                try {
                    String string5 = sb5.toString();
                    Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                    try {
                        iCursorG32 = iMMessageDBProxy4.G3(iIntValue2, string5, null);
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl11", "gmsuuma", "java/lang/Throwable", ProfileManager.VERSION);
                            splitDbIMMsgPropertyDaoU3.loge("getMsgUuidMap", th);
                            IMMonitor.LIZLLL(splitDbIMMsgPropertyDaoU3.imSdkContext, th);
                            iCursorG32 = null;
                            splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().close(iCursorG32);
                        } catch (Throwable th5) {
                            splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().close((ICursor) null);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
            }
            if (iCursorG32 != null) {
                int columnIndex3 = iCursorG32.getColumnIndex(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.getKey());
                int columnIndex4 = iCursorG32.getColumnIndex(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey());
                while (iCursorG32.moveToNext()) {
                    String string6 = iCursorG32.getString(columnIndex3);
                    if (string6 != null && (string = iCursorG32.getString(columnIndex4)) != null) {
                        linkedHashMap3.put(string, string6);
                    }
                }
            } else {
                iCursorG32 = null;
            }
            splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().close(iCursorG32);
        }
        splitDbIMMsgPropertyDaoU3.getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.getMsgUuidMap()", jCurrentTimeMillis3);
        SplitDbIMMsgDao splitDbIMMsgDaoS32 = splitDbIMMsgDaoS3.s3();
        splitDbIMMsgDaoS32.getClass();
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        StringBuilder sb8 = new StringBuilder();
        Iterator it3 = ((ArrayList) splitDbIMMsgDaoS32.getIMMessageDBProxy().A3()).iterator();
        while (it3.hasNext()) {
            int iIntValue3 = ((Number) it3.next()).intValue();
            try {
                StringsKt.clear(sb8);
                splitDbIMMsgDaoS32.getIMMessageDBProxy().getClass();
                Iterator it4 = ((ArrayList) IMMessageDBProxy.D3()).iterator();
                int i2 = 0;
                while (it4.hasNext()) {
                    try {
                        Object next = it4.next();
                        i = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        try {
                            int iIntValue4 = ((Number) next).intValue();
                            splitDbIMMsgDaoS32.getIMMessageDBProxy().getClass();
                            strB3 = IMMessageDBProxy.B3(iIntValue3, iIntValue4);
                            try {
                                sb = StringBuilderCache.get();
                                sb.append("SELECT ");
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                    }
                    try {
                        sb.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                        sb.append(',');
                        sb8.append(StringBuilderCache.release(sb));
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append(' ');
                        sb9.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
                        sb9.append(',');
                        sb8.append(StringBuilderCache.release(sb9));
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append(' ');
                        sb10.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_TABLE_FLAG.getKey());
                        sb10.append(" FROM ");
                        sb10.append(strB3);
                        sb8.append(StringBuilderCache.release(sb10));
                        if (i2 < ((ArrayList) r15).size() - 1) {
                            sb8.append(" UNION ");
                        }
                        i2 = i;
                    } catch (Throwable th11) {
                        th = th11;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "golflama", "java/lang/Throwable", ProfileManager.VERSION);
                            splitDbIMMsgDaoS32.loge("getOldFlagMap", th);
                            IMMonitor.LIZLLL(splitDbIMMsgDaoS32.imSdkContext, th);
                            iMMessageDBProxy2 = splitDbIMMsgDaoS32.getIMMessageDBProxy();
                            iCursorG3 = null;
                            iMMessageDBProxy2.close(iCursorG3);
                        } catch (Throwable th12) {
                            splitDbIMMsgDaoS32.getIMMessageDBProxy().close((ICursor) null);
                            throw th12;
                        }
                    }
                }
                IMMessageDBProxy iMMessageDBProxy5 = splitDbIMMsgDaoS32.getIMMessageDBProxy();
                String string7 = sb8.toString();
                Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                iCursorG3 = iMMessageDBProxy5.G3(iIntValue3, string7, null);
                if (iCursorG3 != null) {
                    int columnIndex5 = iCursorG3.getColumnIndex(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                    int columnIndex6 = iCursorG3.getColumnIndex(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
                    int columnIndex7 = iCursorG3.getColumnIndex(SplitDbIMMsgDao.DBMsgColumn.COLUMN_TABLE_FLAG.getKey());
                    while (iCursorG3.moveToNext()) {
                        String string8 = iCursorG3.getString(columnIndex5);
                        String str = "";
                        if (string8 == null) {
                            string8 = "";
                        }
                        String string9 = iCursorG3.getString(columnIndex6);
                        if (string9 != null) {
                            str = string9;
                        }
                        long j = iCursorG3.getLong(columnIndex7);
                        Map linkedHashMap5 = (Map) linkedHashMap4.get(string8);
                        if (linkedHashMap5 == null) {
                            linkedHashMap5 = new LinkedHashMap();
                        }
                        try {
                            linkedHashMap5.put(str, Long.valueOf(j));
                            linkedHashMap4.put(string8, linkedHashMap5);
                        } catch (Throwable th13) {
                            th = th13;
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "golflama", "java/lang/Throwable", ProfileManager.VERSION);
                            splitDbIMMsgDaoS32.loge("getOldFlagMap", th);
                            IMMonitor.LIZLLL(splitDbIMMsgDaoS32.imSdkContext, th);
                            iMMessageDBProxy2 = splitDbIMMsgDaoS32.getIMMessageDBProxy();
                            iCursorG3 = null;
                            iMMessageDBProxy2.close(iCursorG3);
                        }
                    }
                } else {
                    iCursorG3 = null;
                }
                iMMessageDBProxy2 = splitDbIMMsgDaoS32.getIMMessageDBProxy();
            } catch (Throwable th14) {
                th = th14;
            }
            iMMessageDBProxy2.close(iCursorG3);
        }
        splitDbIMMsgDaoS32.getReportManager().reportDBCost("SplitDbIMMsgDao.getOldFlagMap()", jCurrentTimeMillis4);
        if (linkedHashMap4.isEmpty() || (linkedHashMap2.isEmpty() && linkedHashMap3.isEmpty())) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it5 = linkedHashMap4.entrySet().iterator();
            loop7: while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it5.next();
                Object key = entry.getKey();
                for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                    Object key2 = entry2.getKey();
                    long jLongValue = ((Number) entry2.getValue()).longValue();
                    if (linkedHashMap2.containsKey(key2)) {
                        CommonUtil commonUtil = splitDbIMMsgDaoS3.getCommonUtil();
                        SplitDbIMMsgDao.TableFlagEnum tableFlagEnum = SplitDbIMMsgDao.TableFlagEnum.FLAG_ATTACHMENT;
                        if (!commonUtil.hasProperty(jLongValue, tableFlagEnum.getValue())) {
                            jLongValue = splitDbIMMsgDaoS3.getCommonUtil().addProperty(jLongValue, tableFlagEnum.getValue());
                        }
                    } else {
                        jLongValue = splitDbIMMsgDaoS3.getCommonUtil().removeProperty(jLongValue, ~SplitDbIMMsgDao.TableFlagEnum.FLAG_ATTACHMENT.getValue());
                    }
                    if (linkedHashMap3.containsKey(key2)) {
                        CommonUtil commonUtil2 = splitDbIMMsgDaoS3.getCommonUtil();
                        SplitDbIMMsgDao.TableFlagEnum tableFlagEnum2 = SplitDbIMMsgDao.TableFlagEnum.FLAG_MSG_PROPERTY;
                        if (!commonUtil2.hasProperty(jLongValue, tableFlagEnum2.getValue())) {
                            jLongValue = splitDbIMMsgDaoS3.getCommonUtil().addProperty(jLongValue, tableFlagEnum2.getValue());
                        }
                    } else {
                        jLongValue = splitDbIMMsgDaoS3.getCommonUtil().removeProperty(jLongValue, ~SplitDbIMMsgDao.TableFlagEnum.FLAG_MSG_PROPERTY.getValue());
                    }
                    Map linkedHashMap6 = (Map) linkedHashMap.get(key);
                    if (linkedHashMap6 == null) {
                        linkedHashMap6 = new LinkedHashMap();
                    }
                    linkedHashMap6.put(key2, Long.valueOf(jLongValue));
                    linkedHashMap.put(key, linkedHashMap6);
                    if (!splitDbIMMsgDaoS3.getMsgMultiTableOptManager().canUpdateMsgTableFlag()) {
                        linkedHashMap.clear();
                        break loop7;
                    }
                }
            }
        }
        Iterator<Map.Entry<Integer, List<String>>> it6 = splitDbIMMsgDaoS3.w3(CollectionsKt___CollectionsKt.toList(linkedHashMap.keySet())).entrySet().iterator();
        while (true) {
            boolean z = true;
            if (it6.hasNext()) {
                Map.Entry<Integer, List<String>> next2 = it6.next();
                int iIntValue5 = next2.getKey().intValue();
                List<String> value = next2.getValue();
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                for (Object obj : value) {
                    Object objEmptyMap = linkedHashMap.get(obj);
                    if (objEmptyMap == null) {
                        objEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    linkedHashMap7.put(obj, objEmptyMap);
                }
                if (!linkedHashMap7.isEmpty()) {
                    try {
                        IMMessageDBProxy iMMessageDBProxy6 = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                        iMMessageDBProxy6.getClass();
                        iSQLiteDatabaseG3 = iMMessageDBProxy6.g3(iMMessageDBProxy6.x3(iIntValue5, true), "updateTableFlag");
                        try {
                        } catch (Throwable th15) {
                            th = th15;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "utab1fla", "java/lang/Throwable", ProfileManager.VERSION);
                                splitDbIMMsgDaoS3.loge("updateTableFlag", th);
                                IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                                iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                                z = false;
                                iMMessageDBProxy.j3(iSQLiteDatabaseG3, "updateTableFlag", z);
                            } catch (Throwable th16) {
                                splitDbIMMsgDaoS3.getIMMessageDBProxy().j3(iSQLiteDatabaseG3, "updateTableFlag", false);
                                throw th16;
                            }
                        }
                    } catch (Throwable th17) {
                        th = th17;
                        iSQLiteDatabaseG3 = null;
                    }
                    for (Map.Entry entry3 : linkedHashMap7.entrySet()) {
                        String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3((String) entry3.getKey());
                        for (Map.Entry entry4 : ((Map) entry3.getValue()).entrySet()) {
                            String str2 = (String) entry4.getKey();
                            long jLongValue2 = ((Number) entry4.getValue()).longValue();
                            ContentValues contentValues = new ContentValues();
                            contentValues.put(SplitDbIMMsgDao.DBMsgColumn.COLUMN_TABLE_FLAG.getKey(), Long.valueOf(jLongValue2));
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
                            sb11.append("=?");
                            if (splitDbIMMsgDaoS3.getIMMessageDBProxy().K3(strC3, contentValues, StringBuilderCache.release(sb11), new String[]{str2}, iIntValue5) < 0 || !splitDbIMMsgDaoS3.getMsgMultiTableOptManager().canUpdateMsgTableFlag()) {
                                iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                                z = false;
                                break;
                            }
                        }
                    }
                    iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                    iMMessageDBProxy.j3(iSQLiteDatabaseG3, "updateTableFlag", z);
                }
            } else {
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.updateTableFlag()", jCurrentTimeMillis);
                return true;
            }
        }
    }

    @Override // X.InterfaceC20383114iY
    public final boolean updateMessage(Message message) {
        return updateMessage(message, true, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMsgDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20383114iY
    public final Message T2(String str) {
        return s3().p0(str, true);
    }

    @Override // X.InterfaceC20383114iY
    public final Message getLastHintMessage(String str) {
        return s3().getLastHintMessage(str);
    }

    @Override // X.InterfaceC20383114iY
    public final Message getLastShowMsg(String str) {
        return s3().getLastShowMsg(str);
    }

    @Override // X.InterfaceC20383114iY
    public final Message getLastShowMsgOpt(Conversation conversation) {
        return s3().getLastShowMsgOpt(conversation);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> getMsgByServerIdList(List<Long> list) {
        return s3().getMsgByServerIdList(list);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean markLocalMsgRead(List<String> list) {
        return s3().markLocalMsgRead(list);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean insertMessage(Message message) {
        String conversationId;
        if (message == null || (conversationId = message.getConversationId()) == null || conversationId.length() == 0) {
            return false;
        }
        IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
        String conversationId2 = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        return ((Boolean) iMMessageDBProxy.v3(conversationId2, "insertMessage", new ALambdaS566S0200000_41(this, message, 33))).booleanValue();
    }

    @Override // X.InterfaceC20383114iY
    public final List<Long> LJIIIIZZ(String str) {
        List<Long> listEmptyList;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ICursor iCursorG3 = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT DISTINCT(");
                sb.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.getKey());
                sb.append(") FROM ");
                sb.append(splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str));
                sb.append(" WHERE ");
                sb.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append("=?");
                iCursorG3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().G3(splitDbIMMsgDaoS3.getIMMessageDBProxy().z3(str), StringBuilderCache.release(sb), new String[]{str});
                if (iCursorG3 != null) {
                    ArrayList arrayList = new ArrayList();
                    while (iCursorG3.moveToNext()) {
                        arrayList.add(Long.valueOf(iCursorG3.getLong(0)));
                    }
                    splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.hasDuplicateShortId(String)", jCurrentTimeMillis);
                    listEmptyList = arrayList;
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (iCursorG3 == null) {
                    return listEmptyList;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl2", "getDuplicateShortIdList", "java/lang/Exception", ProfileManager.VERSION);
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                if (0 == 0) {
                    return listEmptyList;
                }
            }
            return listEmptyList;
        } finally {
            if (0 != 0) {
                iCursorG3.close();
            }
        }
    }

    @Override // X.InterfaceC20383114iY
    public final long LJIILLIIL(String str) throws Throwable {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jLIZLLL = 0;
        if (str == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorG3 = null;
        try {
            try {
                QuerySQLExtensionsForCleanPage querySQLExtensionsForCleanPage = QuerySQLExtensionsForCleanPage.LIZ;
                String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                querySQLExtensionsForCleanPage.getClass();
                iCursorG3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().G3(splitDbIMMsgDaoS3.getIMMessageDBProxy().z3(str), QuerySQLExtensionsForCleanPage.LIZJ(strC3, true), new String[]{str});
            } catch (Exception e) {
                e = e;
            }
            if (iCursorG3 != null) {
                try {
                    if (iCursorG3.moveToFirst()) {
                        jLIZLLL = QuerySQLExtensionsForCleanPage.LIZLLL(iCursorG3.getLong(1), iCursorG3.getLong(0), splitDbIMMsgDaoS3.getUid(), str);
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl2", "getMsgDiskSize", "java/lang/Exception", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge(e.toString());
                    if (iCursorG3 != null) {
                        iCursorG3.close();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("convId=");
                    sb.append(str);
                    sb.append(" res=");
                    sb.append(jLIZLLL);
                    splitDbIMMsgDaoS3.logd("getMsgDiskSize in SplitDbIMMsgDao", StringBuilderCache.release(sb));
                    return jLIZLLL;
                } catch (Throwable th) {
                    th = th;
                    iCursorG3.close();
                    throw th;
                }
                iCursorG3.close();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("convId=");
            sb2.append(str);
            sb2.append(" res=");
            sb2.append(jLIZLLL);
            splitDbIMMsgDaoS3.logd("getMsgDiskSize in SplitDbIMMsgDao", StringBuilderCache.release(sb2));
            return jLIZLLL;
        } catch (Throwable th2) {
            th = th2;
            if (iCursorG3 == null) {
                throw th;
            }
        }
    }

    @Override // X.InterfaceC20383114iY
    public final long getMaxIndexV1(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ORDER BY ");
            sb4.append(dBMsgColumn.getKey());
            sb4.append(" DESC");
            sb.append(StringBuilderCache.release(sb4));
            sb.append(" LIMIT ?");
            String[] strArr = {str, ProfileManager.VERSION};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
                iCursor = iCursorH3;
            }
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMaxIndexV1(String)", jCurrentTimeMillis);
        } finally {
            try {
                return j;
            } finally {
            }
        }
        return j;
    }

    @Override // X.InterfaceC20383114iY
    public final long getMaxIndexV2(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT MAX(");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(')');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AS ");
            sb3.append(dBMsgColumn.getKey());
            sb3.append(" FROM ");
            sb3.append(strC3);
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str});
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("cid:");
                sb5.append(str);
                sb5.append(", indexV2:");
                sb5.append(j);
                splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb5));
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMaxIndexV2(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        StringBuilder sb52 = StringBuilderCache.get();
        sb52.append("cid:");
        sb52.append(str);
        sb52.append(", indexV2:");
        sb52.append(j);
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb52));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMaxIndexV2(String)", jCurrentTimeMillis);
        return j;
    }

    @Override // X.InterfaceC20383114iY
    public final long getMinContinueMsgIndex(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long jFindMinContinueIndexV2 = -1;
        if (z) {
            return -1L;
        }
        ICursor iCursor = null;
        try {
            ArrayList arrayList = new ArrayList();
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str});
            if (iCursorH3 != null) {
                SplitDbIMMsgDao.C3(splitDbIMMsgDaoS3, iCursorH3, arrayList, false, null, 124);
                iCursor = iCursorH3;
            }
            jFindMinContinueIndexV2 = splitDbIMMsgDaoS3.getLeakMsgRepairManager().findMinContinueIndexV2(str, arrayList);
            splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gmincon20msind", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMMsgDaoS3.loge("getMinContinueMsgIndex", th);
                IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
            } finally {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
            }
        }
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMinContinueMsgIndex(String)", jCurrentTimeMillis);
        return jFindMinContinueIndexV2;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean hasMsgByConversation(String str) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        boolean z2 = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            String key = SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey();
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            sb2.append(key);
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
            sb5.append("=?");
            sb.append(StringBuilderCache.release(sb5));
            Intrinsics.checkNotNull(sb);
            splitDbIMMsgDaoS3.y3(str, sb);
            sb.append(" LIMIT 1");
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str, "0", "0"});
            if (iCursorH3 != null) {
                if (iCursorH3.getCount() <= 0) {
                    z = false;
                }
                iCursor = iCursorH3;
                z2 = z;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.hasMsgByConversation(String)", jCurrentTimeMillis);
                return z2;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.hasMsgByConversation(String)", jCurrentTimeMillis);
        return z2;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> getConversationAllMessage(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ORDER BY ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb4.append(" DESC,");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(' ');
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb5.append(" DESC");
            sb.append(StringBuilderCache.release(sb5));
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str});
            if (iCursorH3 != null) {
                SplitDbIMMsgDao.C3(splitDbIMMsgDaoS3, iCursorH3, arrayList, false, null, 124);
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("cid:");
                sb6.append(str);
                sb6.append(", size:");
                sb6.append(arrayList.size());
                splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb6));
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getConversationAllMessage(String)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        StringBuilder sb62 = StringBuilderCache.get();
        sb62.append("cid:");
        sb62.append(str);
        sb62.append(", size:");
        sb62.append(arrayList.size());
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb62));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getConversationAllMessage(String)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20383114iY
    public final long getFirstShowMsgIndex(String str) {
        long j;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            ICursor iCursor = null;
            try {
                String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT ");
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
                sb2.append(dBMsgColumn.getKey());
                sb2.append(" FROM ");
                sb2.append(strC3);
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" WHERE ");
                sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb3.append("=?");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND ");
                sb4.append(dBMsgColumn.getKey());
                sb4.append(">?");
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND ");
                sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
                sb5.append("=?");
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" AND ");
                sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
                sb6.append("=?");
                sb.append(StringBuilderCache.release(sb6));
                Intrinsics.checkNotNull(sb);
                splitDbIMMsgDaoS3.y3(str, sb);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" ORDER BY ");
                sb7.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
                sb7.append(" ASC,");
                sb.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
                sb8.append(" ASC");
                sb.append(StringBuilderCache.release(sb8));
                sb.append(" LIMIT ?");
                String[] strArr = {str, "10000000", "0", "0", ProfileManager.VERSION};
                IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
                if (iCursorH3 != null) {
                    if (iCursorH3.moveToFirst()) {
                        j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                    } else {
                        j = 0;
                    }
                    iCursor = iCursorH3;
                } else {
                    j = 0;
                }
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gfirsmsind", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge("getFirstShowMsgIndex", th);
                    IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                    j = 0;
                } finally {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                }
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("cid:");
            sb9.append(str);
            sb9.append(", index:");
            sb9.append(j);
            splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb9));
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getFirstShowMsgIndex(String)", jCurrentTimeMillis);
            return j;
        }
        return 0L;
    }

    @Override // X.InterfaceC20383114iY
    public final long getLastMsgIndex(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ORDER BY ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb4.append(" DESC,");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(' ');
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb5.append(" DESC");
            sb.append(StringBuilderCache.release(sb5));
            sb.append(" LIMIT ?");
            String[] strArr = {str, ProfileManager.VERSION};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("cid: ");
                sb6.append(str);
                sb6.append(", index: ");
                sb6.append(j);
                splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb6));
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLastMsgIndex(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        StringBuilder sb62 = StringBuilderCache.get();
        sb62.append("cid: ");
        sb62.append(str);
        sb62.append(", index: ");
        sb62.append(j);
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb62));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLastMsgIndex(String)", jCurrentTimeMillis);
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, com.bytedance.im.core.model.Message] */
    @Override // X.InterfaceC20383114iY
    public final Message getLastMsgInfo(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ICursor iCursor = null;
        if (z) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(' ');
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn2 = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2;
            sb3.append(dBMsgColumn2.getKey());
            sb3.append(", ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn3 = SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX;
            sb3.append(dBMsgColumn3.getKey());
            sb3.append(" FROM ");
            sb3.append(strC3);
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" ORDER BY ");
            sb5.append(dBMsgColumn3.getKey());
            sb5.append(" DESC, ");
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb5.append(" DESC");
            sb.append(StringBuilderCache.release(sb5));
            sb.append(" LIMIT ?");
            String[] strArr = {str, ProfileManager.VERSION};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                int columnIndex = iCursorH3.getColumnIndex(dBMsgColumn.getKey());
                int columnIndex2 = iCursorH3.getColumnIndex(dBMsgColumn2.getKey());
                int columnIndex3 = iCursorH3.getColumnIndex(dBMsgColumn3.getKey());
                if (iCursorH3.moveToFirst()) {
                    ?? message = new Message(splitDbIMMsgDaoS3.getModuleDepend());
                    message.setIndex(iCursorH3.getLong(columnIndex));
                    message.setIndexInConversationV2(iCursorH3.getLong(columnIndex2));
                    message.setOrderIndex(iCursorH3.getLong(columnIndex3));
                    objectRef.element = message;
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLastMsgInfo(String)", jCurrentTimeMillis);
                return (Message) objectRef.element;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLastMsgInfo(String)", jCurrentTimeMillis);
        return (Message) objectRef.element;
    }

    @Override // X.InterfaceC20383114iY
    public final long getLastMsgOrderIndex(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ORDER BY ");
            sb4.append(dBMsgColumn.getKey());
            sb4.append(" DESC,");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(' ');
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb5.append(" DESC");
            sb.append(StringBuilderCache.release(sb5));
            sb.append(" LIMIT ?");
            String[] strArr = {str, ProfileManager.VERSION};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("cid: ");
                sb6.append(str);
                sb6.append(", index: ");
                sb6.append(j);
                splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb6));
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLastMsgOrderIndex(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        StringBuilder sb62 = StringBuilderCache.get();
        sb62.append("cid: ");
        sb62.append(str);
        sb62.append(", index: ");
        sb62.append(j);
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb62));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLastMsgOrderIndex(String)", jCurrentTimeMillis);
        return j;
    }

    @Override // X.InterfaceC20383114iY
    public final long getLastShowMsgIndex(String str) {
        long j;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            ICursor iCursor = null;
            try {
                String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT ");
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
                sb2.append(dBMsgColumn.getKey());
                sb2.append(" FROM ");
                sb2.append(strC3);
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" WHERE ");
                sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb3.append("=?");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND ");
                sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
                sb4.append("=?");
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND ");
                sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
                sb5.append("=?");
                sb.append(StringBuilderCache.release(sb5));
                Intrinsics.checkNotNull(sb);
                splitDbIMMsgDaoS3.y3(str, sb);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" ORDER BY ");
                sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
                sb6.append(" DESC,");
                sb.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(' ');
                sb7.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
                sb7.append(" DESC");
                sb.append(StringBuilderCache.release(sb7));
                sb.append(" LIMIT ?");
                String[] strArr = {str, "0", "0", ProfileManager.VERSION};
                IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
                if (iCursorH3 != null) {
                    if (iCursorH3.moveToFirst()) {
                        j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                    } else {
                        j = 0;
                    }
                    iCursor = iCursorH3;
                } else {
                    j = 0;
                }
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "glassmsind", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge("getLastShowMsgIndex", th);
                    IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                    j = 0;
                } finally {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                }
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("cid: ");
            sb8.append(str);
            sb8.append(", index: ");
            sb8.append(j);
            splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb8));
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLastShowMsgIndex(String)", jCurrentTimeMillis);
            return j;
        }
        return 0L;
    }

    @Override // X.InterfaceC20383114iY
    public final long getLegalOldestIndex(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(dBMsgColumn.getKey());
            sb4.append(">?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" ORDER BY ");
            sb5.append(dBMsgColumn.getKey());
            sb5.append(" ASC,");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(' ');
            sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb6.append(" ASC");
            sb.append(StringBuilderCache.release(sb6));
            sb.append(" LIMIT ?");
            String[] strArr = {str, "10000000", ProfileManager.VERSION};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("cid: ");
                sb7.append(str);
                sb7.append(", index: ");
                sb7.append(j);
                splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb7));
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLegalOldestIndex(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        StringBuilder sb72 = StringBuilderCache.get();
        sb72.append("cid: ");
        sb72.append(str);
        sb72.append(", index: ");
        sb72.append(j);
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb72));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLegalOldestIndex(String)", jCurrentTimeMillis);
        return j;
    }

    @Override // X.InterfaceC20383114iY
    public final long getLegalOldestOrderIndex(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1.getKey());
            sb4.append(">?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" ORDER BY ");
            sb5.append(dBMsgColumn.getKey());
            sb5.append(" ASC,");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(' ');
            sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb6.append(" ASC");
            sb.append(StringBuilderCache.release(sb6));
            sb.append(" LIMIT ?");
            String[] strArr = {str, "10000000", ProfileManager.VERSION};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("cid: ");
                sb7.append(str);
                sb7.append(", orderIndex: ");
                sb7.append(j);
                splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb7));
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLegalOldestOrderIndex(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        StringBuilder sb72 = StringBuilderCache.get();
        sb72.append("cid: ");
        sb72.append(str);
        sb72.append(", orderIndex: ");
        sb72.append(j);
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb72));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLegalOldestOrderIndex(String)", jCurrentTimeMillis);
        return j;
    }

    @Override // X.InterfaceC20383114iY
    public final long getMaxMsgCreatedTime(String str) {
        boolean z;
        ICursor iCursorH3;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" ORDER BY ");
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb5.append(" DESC, ");
            sb5.append(dBMsgColumn.getKey());
            sb5.append(" DESC");
            sb.append(StringBuilderCache.release(sb5));
            sb.append(" LIMIT ?");
            String[] strArr = {str, "0", ProfileManager.VERSION};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
            } else {
                iCursorH3 = null;
            }
            try {
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMaxMsgCreatedTime(String)", jCurrentTimeMillis);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gmaxmscrti", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge("getMaxMsgCreatedTime", th);
                    IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                    return j;
                } finally {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorH3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorH3 = null;
        }
        return j;
    }

    @Override // X.InterfaceC20383114iY
    public final long getMinIndexV1(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT MIN(");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(')');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AS ");
            sb3.append(dBMsgColumn.getKey());
            sb3.append(" FROM ");
            sb3.append(strC3);
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(dBMsgColumn.getKey());
            sb5.append(">?");
            sb.append(StringBuilderCache.release(sb5));
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str, "10000000"});
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMinIndexV1(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMinIndexV1(String)", jCurrentTimeMillis);
        return j;
    }

    @Override // X.InterfaceC20383114iY
    public final long getMinIndexV2(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT MIN(");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(')');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AS ");
            sb3.append(dBMsgColumn.getKey());
            sb3.append(" FROM ");
            sb3.append(strC3);
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(dBMsgColumn.getKey());
            sb5.append(">=?");
            sb.append(StringBuilderCache.release(sb5));
            String[] strArr = {str, String.valueOf(splitDbIMMsgDaoS3.getSPUtils().getBaseMsgIndexV2())};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMinIndexV2(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMinIndexV2(String)", jCurrentTimeMillis);
        return j;
    }

    @Override // X.InterfaceC20383114iY
    public final void makeB2cInfoMsg(Conversation conversation) {
        ICursor iCursorH3;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversation != null) {
            String conversationId = conversation.getConversationId();
            ConversationCoreInfo coreInfo = conversation.getCoreInfo();
            if (conversationId != null && conversationId.length() != 0 && !conversation.isGroupChat() && conversation.getLastMessage() != null && conversation.getLastMessage().getIndex() > conversation.getReadIndex() && coreInfo != null && coreInfo.getOwner() > 0) {
                ConversationLabelCalculator2 conversationLabelCalculator2 = splitDbIMMsgDaoS3.getIMClient().getConversationLabelCalculator2();
                Intrinsics.checkNotNullExpressionValue(conversationLabelCalculator2, "getConversationLabelCalculator2(...)");
                if (conversationLabelCalculator2.supportB2cEnterpriseMode()) {
                    try {
                        String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(conversationId);
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SELECT rowid, * FROM ");
                        sb2.append(strC3);
                        sb.append(StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" WHERE ");
                        sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_LABEL_LIST_STR.getKey());
                        sb3.append(" LIKE '%留资%'");
                        sb.append(StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(" AND ");
                        sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                        sb4.append("=?");
                        sb.append(StringBuilderCache.release(sb4));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(" AND ");
                        SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2;
                        sb5.append(dBMsgColumn.getKey());
                        sb5.append(">?");
                        sb.append(StringBuilderCache.release(sb5));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(" AND ");
                        sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_READ_STATUS.getKey());
                        sb6.append("=?");
                        sb.append(StringBuilderCache.release(sb6));
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(" AND ");
                        sb7.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
                        sb7.append("=?");
                        sb.append(StringBuilderCache.release(sb7));
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(" AND ");
                        sb8.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
                        sb8.append("=?");
                        sb.append(StringBuilderCache.release(sb8));
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append(" ORDER BY ");
                        sb9.append(dBMsgColumn.getKey());
                        sb9.append(" DESC");
                        sb.append(StringBuilderCache.release(sb9));
                        sb.append(" LIMIT ?");
                        String[] strArr = {conversationId, String.valueOf(conversation.getReadIndexV2()), "0", "0", "0", ProfileManager.VERSION};
                        IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        iCursorH3 = iMMessageDBProxy.H3(conversationId, string, strArr);
                        if (iCursorH3 != null) {
                            if (iCursorH3.moveToFirst()) {
                                conversation.setB2cInfoMessage(splitDbIMMsgDaoS3.B3(iCursorH3, true));
                            }
                        } else {
                            iCursorH3 = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        iCursorH3 = null;
                    }
                    try {
                        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.makeB2cInfoMsg(Conversation)", jCurrentTimeMillis);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "makb2ims", "java/lang/Throwable", ProfileManager.VERSION);
                            splitDbIMMsgDaoS3.loge("makeB2cInfoMsg", th);
                            IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                        } finally {
                            splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorH3);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC20383114iY
    public final boolean markUnSendFail(long j) {
        long j2;
        Iterator it = ((ArrayList) getIMMessageDBProxy().A3()).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
            splitDbIMMsgDaoS3.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
            try {
                StringBuilder sb = new StringBuilder();
                if (splitDbIMMsgDaoS3.getSPUtils().V3()) {
                    j2 = -1;
                } else {
                    j2 = 0;
                }
                String strValueOf = String.valueOf(j2);
                int i = 0;
                String[] strArr = {strValueOf, String.valueOf(splitDbIMMsgDaoS3.getUid()), "2"};
                splitDbIMMsgDaoS3.getIMMessageDBProxy().getClass();
                List listD3 = IMMessageDBProxy.D3();
                Iterator it2 = ((ArrayList) listD3).iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    int iIntValue2 = ((Number) next).intValue();
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().getClass();
                    String strB3 = IMMessageDBProxy.B3(iIntValue, iIntValue2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    try {
                        sb2.append("SELECT rowid, * FROM ");
                        sb2.append(strB3);
                        sb.append(StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" WHERE ");
                        sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.getKey());
                        sb3.append("<=?");
                        sb.append(StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(" AND ");
                        sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SENDER.getKey());
                        sb4.append("=?");
                        sb.append(StringBuilderCache.release(sb4));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(" AND ");
                        sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_STATUS.getKey());
                        sb5.append("<?");
                        sb.append(StringBuilderCache.release(sb5));
                        if (i < ((ArrayList) listD3).size() - 1) {
                            sb.append(" UNION ");
                        }
                        i = i2;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "marunsenfa", "java/lang/Throwable", ProfileManager.VERSION);
                            splitDbIMMsgDaoS3.loge("markUnSendFail", th);
                            IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.markUnSendFail(Int,Long)", jCurrentTimeMillis);
                        } finally {
                            splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                        }
                    }
                }
                IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorG3 = iMMessageDBProxy.G3(iIntValue, string, strArr);
                if (iCursorG3 != null) {
                    while (iCursorG3.moveToNext()) {
                        Message messageB3 = splitDbIMMsgDaoS3.B3(iCursorG3, true);
                        if (messageB3.getCreatedAt() < jCurrentTimeMillis2 || !Intrinsics.areEqual(messageB3.getLocalExtValue("s:wait_for_send"), ProfileManager.VERSION)) {
                            splitDbIMMsgDaoS3.M3(messageB3.getConversationId(), messageB3.getUuid());
                        }
                    }
                } else {
                    iCursorG3 = null;
                }
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorG3);
            } catch (Throwable th2) {
                th = th2;
            }
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.markUnSendFail(Int,Long)", jCurrentTimeMillis);
        }
        return true;
    }

    @Override // X.InterfaceC20383114iY
    public final List<String> t2(String str) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2.getKey());
            sb4.append("<?");
            sb.append(StringBuilderCache.release(sb4));
            String[] strArr = {str, String.valueOf(splitDbIMMsgDaoS3.getSPUtils().getBaseMsgIndexV2())};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                int columnIndex = iCursorH3.getColumnIndex(dBMsgColumn.getKey());
                while (iCursorH3.moveToNext()) {
                    String string2 = iCursorH3.getString(columnIndex);
                    if (string2 != null) {
                        arrayList.add(string2);
                    }
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("cid: ");
                sb5.append(str);
                sb5.append(", size: ");
                sb5.append(arrayList.size());
                splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb5));
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getIndexV2InvalidMsgUuidList(String)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        StringBuilder sb52 = StringBuilderCache.get();
        sb52.append("cid: ");
        sb52.append(str);
        sb52.append(", size: ");
        sb52.append(arrayList.size());
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb52));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getIndexV2InvalidMsgUuidList(String)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20383114iY
    public final void makeUnreadGroupOwnerMsg(Conversation conversation) {
        String conversationId;
        ICursor iCursor;
        ICursor iCursorH3;
        long owner;
        List<IMessageFilter> arrayList;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversation != null && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0 && conversation.isGroupChat() && conversation.getLastMessage() != null && conversation.getLastMessage().getIndex() > conversation.getReadIndex() && conversation.getCoreInfo() != null && conversation.getCoreInfo().getOwner() > 0 && splitDbIMMsgDaoS3.getAspectWrapper().LJJLIIIJJI(conversation, "SplitDbIMMsgDao.checkCanSkipWithOpt")) {
            Map<String, String> localExt = conversation.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            String str = localExt.get("a:s_history_unread_group_owner_msg_status");
            if (!TextUtils.isEmpty(str) && Intrinsics.areEqual(ProfileManager.VERSION, str)) {
                return;
            }
            try {
                String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(conversationId);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT rowid, * FROM ");
                sb2.append(strC3);
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" WHERE ");
                sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb3.append("=?");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND ");
                sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SENDER.getKey());
                sb4.append("=?");
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND ");
                sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_READ_STATUS.getKey());
                sb5.append("=?");
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" AND ");
                sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1.getKey());
                sb6.append(">?");
                sb.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" AND ");
                sb7.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
                sb7.append("=?");
                sb.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(" AND ");
                sb8.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
                sb8.append("=?");
                sb.append(StringBuilderCache.release(sb8));
                Intrinsics.checkNotNull(sb);
                splitDbIMMsgDaoS3.y3(conversationId, sb);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" ORDER BY ");
                sb9.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
                sb9.append(" DESC,");
                sb.append(StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(' ');
                sb10.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
                sb10.append(" DESC");
                sb.append(StringBuilderCache.release(sb10));
                String[] strArr = new String[6];
                strArr[0] = conversationId;
                ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                if (coreInfo != null) {
                    try {
                        owner = coreInfo.getOwner();
                    } catch (Throwable th) {
                        th = th;
                        iCursorH3 = null;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "makunrgrowms", "java/lang/Throwable", ProfileManager.VERSION);
                            splitDbIMMsgDaoS3.loge("makeUnreadGroupOwnerMsg", th);
                            IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                        } finally {
                            splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorH3);
                        }
                    }
                } else {
                    owner = 0;
                }
                strArr[1] = String.valueOf(owner);
                strArr[2] = "0";
                strArr[3] = String.valueOf(conversation.getReadIndex());
                strArr[4] = "0";
                strArr[5] = "0";
                IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iCursorH3 = iMMessageDBProxy.H3(conversationId, string, strArr);
                if (iCursorH3 != null) {
                    iCursor = null;
                    try {
                        conversation.setUnreadGroupOwnerMessages(null);
                        List<IMessageFilter> list = splitDbIMMsgDaoS3.getConversationListModel().c;
                        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                            arrayList = new ArrayList<>();
                        }
                        ArrayList arrayList2 = new ArrayList();
                        while (iCursorH3.moveToNext() && (!arrayList.isEmpty())) {
                            splitDbIMMsgDaoS3.getAspectWrapper().J0(arrayList, splitDbIMMsgDaoS3.B3(iCursorH3, true), arrayList2, "SplitDbIMMsgDao.makeUnreadGroupOwnerMsg");
                        }
                        conversation.setUnreadGroupOwnerMessages(arrayList2);
                    } catch (Throwable th2) {
                        th = th2;
                        iCursorH3 = iCursor;
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "makunrgrowms", "java/lang/Throwable", ProfileManager.VERSION);
                        splitDbIMMsgDaoS3.loge("makeUnreadGroupOwnerMsg", th);
                        IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                    }
                } else {
                    iCursorH3 = null;
                }
                try {
                    splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.makeUnreadGroupOwnerMsg(Conversation)", jCurrentTimeMillis);
                } catch (Throwable th3) {
                    th = th3;
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "makunrgrowms", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge("makeUnreadGroupOwnerMsg", th);
                    IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                }
            } catch (Throwable th4) {
                th = th4;
                iCursor = null;
            }
        }
    }

    @Override // X.InterfaceC20383114iY
    public final boolean LJJJZ(long j, String str) {
        return s3().LJJJZ(j, str);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean LLLZLL(String str, List<String> list) {
        return SplitDbIMMsgDao.z3(s3(), str, list);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean hasMsgWhenOrderLessMinIndex(String str, long j) {
        return s3().LJJJZ(j * 1000, str);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean t1(String str, String str2) {
        return s3().t1(str, str2);
    }

    @Override // X.InterfaceC20383114iY
    public final Message LJJZZI(long j, String str) {
        if (str != null && str.length() != 0) {
            return s3().J3(j, str, true);
        }
        return s3().LLLLLZ(j, true);
    }

    @Override // X.InterfaceC20383114iY
    public final Message LJLI(long j, String str) {
        if (str != null && str.length() != 0) {
            return s3().J3(j, str, false);
        }
        return s3().LLLLLZ(j, false);
    }

    @Override // X.InterfaceC20383114iY
    public final Message LLLII(String str, String str2) {
        if (str != null && str.length() != 0) {
            return s3().K3(str, str2, true);
        }
        return s3().p0(str2, true);
    }

    @Override // X.InterfaceC20383114iY
    public final Message LLLIIIIL(String str, String str2) {
        if (str != null && str.length() != 0) {
            return s3().K3(str, str2, false);
        }
        return s3().p0(str2, false);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean LJJIZ(Message message, DbUpdateMessageParam dbUpdateMessageParam) {
        String conversationId;
        ISQLiteDatabase iSQLiteDatabaseT3 = null;
        try {
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            if (message != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            iSQLiteDatabaseT3 = iMMessageDBProxy.t3(conversationId, "updateMessage");
            boolean zLJJIZ = s3().LJJIZ(message, dbUpdateMessageParam);
            getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "updateMessage", zLJJIZ);
            return zLJJIZ;
        } catch (Throwable th) {
            getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "updateMessage", false);
            throw th;
        }
    }

    @Override // X.InterfaceC20383114iY
    public final boolean LJJIJL(String str, String str2) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zU3 = false;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
            sb.append("=?");
            zU3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().u3(str, strC3, StringBuilderCache.release(sb), new String[]{str2});
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.testRealDeleteMsg(String,String)", jCurrentTimeMillis);
            if (zU3) {
                r3().delete(str, str2);
                u3().delete(str, str2);
                l3().delete(str, str2);
                t3().delete(str, str2);
            }
        }
        return zU3;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean B(String str, String str2) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        boolean z2 = false;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT COUNT(*) FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str, str2});
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    if (iCursorH3.getInt(iCursorH3.getColumnIndex("COUNT(*)")) <= 0) {
                        z = false;
                    }
                    z2 = z;
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.hasLocalMsg(String,String)", jCurrentTimeMillis);
                return z2;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.hasLocalMsg(String,String)", jCurrentTimeMillis);
        return z2;
    }

    @Override // X.InterfaceC20383114iY
    public final int LJIL(long j, String str) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        int i = 0;
        if (str.length() == 0) {
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        try {
            ICursor iCursorH3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().H3(str, O.C("SELECT COUNT(*) FROM ", splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str), " WHERE ", SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey(), "=? AND ", SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey(), "<=?"), new String[]{str, String.valueOf(j)});
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    i = iCursorH3.getInt(0);
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMsgCountByOrderIndex(String,Long)", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMsgCountByOrderIndex(String,Long)", jCurrentTimeMillis);
        return i;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> LLLILZJ(String str, List<Long> list) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return s3().getMsgByServerIdList(list);
        }
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            if (list == null || list.isEmpty()) {
                z3 = true;
            }
            if (!z3) {
                ArrayList arrayList = new ArrayList();
                ICursor iCursor = null;
                try {
                    String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SELECT rowid, * FROM ");
                    sb2.append(strC3);
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" WHERE ");
                    sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.getKey());
                    sb3.append(" IN (");
                    sb.append(StringBuilderCache.release(sb3));
                    sb.append(splitDbIMMsgDaoS3.getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb.append(")");
                    IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, null);
                    if (iCursorH3 != null) {
                        SplitDbIMMsgDao.C3(splitDbIMMsgDaoS3, iCursorH3, arrayList, false, null, 124);
                        iCursor = iCursorH3;
                    }
                    splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMsgByServerIdList(String,List)", jCurrentTimeMillis);
                } finally {
                    try {
                        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                        splitDbIMMsgDaoS3.H3(arrayList);
                        return arrayList;
                    } catch (Throwable th) {
                    }
                }
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.H3(arrayList);
                return arrayList;
            }
        }
        return new ArrayList();
    }

    @Override // X.InterfaceC20383114iY
    public final boolean Q(long j, String str) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        boolean z2 = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT COUNT(*) FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            String[] strArr = {String.valueOf(j)};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    if (iCursorH3.getInt(iCursorH3.getColumnIndex("COUNT(*)")) <= 0) {
                        z = false;
                    }
                    z2 = z;
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.hasLocalMsg(String,Long)", jCurrentTimeMillis);
                return z2;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.hasLocalMsg(String,Long)", jCurrentTimeMillis);
        return z2;
    }

    @Override // X.InterfaceC20383114iY
    public final void checkMissedMsgIndexV2List(String str, List<Long> list) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
            ICursor iCursor = null;
            try {
                String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT ");
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2;
                sb2.append(dBMsgColumn.getKey());
                sb2.append(" FROM ");
                sb2.append(strC3);
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" WHERE ");
                sb3.append(dBMsgColumn.getKey());
                sb3.append(" IN (");
                sb.append(StringBuilderCache.release(sb3));
                sb.append(splitDbIMMsgDaoS3.getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(") AND ");
                sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb4.append("='");
                sb4.append(str);
                sb4.append('\'');
                sb.append(StringBuilderCache.release(sb4));
                IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, null);
                if (iCursorH3 != null) {
                    int columnIndex = iCursorH3.getColumnIndex(dBMsgColumn.getKey());
                    while (iCursorH3.moveToNext()) {
                        list.remove(Long.valueOf(iCursorH3.getLong(columnIndex)));
                    }
                    iCursor = iCursorH3;
                }
            } finally {
                try {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                    splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.checkMissedMsgIndexV2List(String,List)", jCurrentTimeMillis);
                } catch (Throwable th) {
                }
            }
            splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.checkMissedMsgIndexV2List(String,List)", jCurrentTimeMillis);
        }
    }

    @Override // X.InterfaceC20383114iY
    public final long getMaxOrderIndex(String str, long j) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j2 = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT max(");
            sb2.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb2.append(") FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1.getKey());
            sb4.append("<=?");
            sb.append(StringBuilderCache.release(sb4));
            sb.append(" LIMIT ?");
            String[] strArr = {str, String.valueOf(j), "50"};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j2 = iCursorH3.getLong(0);
                }
                iCursor = iCursorH3;
            }
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMaxOrderIndex(String,Long)", jCurrentTimeMillis);
        } finally {
            try {
                return j2;
            } finally {
            }
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // X.InterfaceC20383114iY
    public final Message getMsgByIndex(String str, long j) {
        boolean z;
        Message message;
        ICursor iCursor;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ?? B3 = 0;
        Message message2 = null;
        B3 = 0;
        if (z) {
            return null;
        }
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            String[] strArr = {str, String.valueOf(j)};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    B3 = splitDbIMMsgDaoS3.B3(iCursorH3, true);
                    message2 = B3;
                }
                message = message2;
                B3 = iCursorH3;
            } else {
                message = null;
            }
            try {
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMsgByIndex(String,Long)", jCurrentTimeMillis);
                iCursor = B3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gmsbind", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge("getMsgByIndex", th);
                    IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                    iCursor = B3;
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                    return splitDbIMMsgDaoS3.G3(message);
                } catch (Throwable th2) {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(B3);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            message = B3;
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        return splitDbIMMsgDaoS3.G3(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // X.InterfaceC20383114iY
    public final Message getTargetMsgByOrderIndex(String str, long j) {
        boolean z;
        Message message;
        ICursor iCursor;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ?? B3 = 0;
        Message message2 = null;
        B3 = 0;
        if (z || j <= 0) {
            return null;
        }
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            Intrinsics.checkNotNull(sb);
            splitDbIMMsgDaoS3.y3(str, sb);
            String[] strArr = {str, String.valueOf(j)};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    B3 = splitDbIMMsgDaoS3.B3(iCursorH3, true);
                    message2 = B3;
                }
                message = message2;
                B3 = iCursorH3;
            } else {
                message = null;
            }
            try {
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getTargetMsgByOrderIndex(String,Long)", jCurrentTimeMillis);
                iCursor = B3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gtarmsbordind", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge("getTargetMsgByOrderIndex", th);
                    IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                    iCursor = B3;
                    return message;
                } finally {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(B3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            message = B3;
        }
        return message;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean markLocalMsgRead(String str, long j) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (str != null && str.length() != 0) {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            ContentValues contentValues = new ContentValues();
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_READ_STATUS;
            contentValues.put(dBMsgColumn.getKey(), (Integer) 1);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb2.append("=?");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1.getKey());
            sb3.append("<?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(dBMsgColumn.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            if (splitDbIMMsgDaoS3.getIMMessageDBProxy().J3(contentValues, str, strC3, sb.toString(), new String[]{str, String.valueOf(j), "0"}) > 0) {
                z = true;
            }
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.markLocalMsgRead(String,Long)", jCurrentTimeMillis);
        }
        return z;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Long> n0(String str, List<String> list) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (list == null || list.isEmpty()) {
                z2 = true;
            }
            if (!z2) {
                ArrayList arrayList = new ArrayList();
                ICursor iCursor = null;
                try {
                    String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SELECT ");
                    SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_SERVER_ID;
                    sb2.append(dBMsgColumn.getKey());
                    sb2.append(" FROM ");
                    sb2.append(strC3);
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" WHERE ");
                    sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
                    sb3.append(" IN (");
                    sb.append(StringBuilderCache.release(sb3));
                    sb.append(splitDbIMMsgDaoS3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
                    sb.append(")");
                    Intrinsics.checkNotNull(sb);
                    splitDbIMMsgDaoS3.y3(str, sb);
                    IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, null);
                    if (iCursorH3 != null) {
                        int columnIndex = iCursorH3.getColumnIndex(dBMsgColumn.getKey());
                        while (iCursorH3.moveToNext()) {
                            arrayList.add(Long.valueOf(iCursorH3.getLong(columnIndex)));
                        }
                        iCursor = iCursorH3;
                    }
                    splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.batchGetMsgServerId()", jCurrentTimeMillis);
                } finally {
                    try {
                        return arrayList;
                    } finally {
                    }
                }
                return arrayList;
            }
        }
        return new ArrayList();
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> LLFF(String str, List<String> list) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (list == null || list.isEmpty()) {
                z2 = true;
            }
            if (!z2) {
                ArrayList arrayList = new ArrayList();
                ICursor iCursor = null;
                try {
                    String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SELECT rowid, * FROM ");
                    sb2.append(strC3);
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" WHERE ");
                    sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
                    sb3.append(" IN (");
                    sb.append(StringBuilderCache.release(sb3));
                    sb.append(splitDbIMMsgDaoS3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(") AND ");
                    sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
                    sb4.append("=0");
                    sb.append(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(" AND ");
                    sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
                    sb5.append("=0");
                    sb.append(StringBuilderCache.release(sb5));
                    IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, null);
                    if (iCursorH3 != null) {
                        SplitDbIMMsgDao.C3(splitDbIMMsgDaoS3, iCursorH3, arrayList, false, null, 124);
                        iCursor = iCursorH3;
                    }
                } finally {
                    try {
                        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.batchGetMsgByUuid(String,List)", jCurrentTimeMillis);
                        splitDbIMMsgDaoS3.H3(arrayList);
                        return arrayList;
                    } catch (Throwable th) {
                    }
                }
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.batchGetMsgByUuid(String,List)", jCurrentTimeMillis);
                splitDbIMMsgDaoS3.H3(arrayList);
                return arrayList;
            }
        }
        return new ArrayList();
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> LLJ(int i, String str) {
        boolean z;
        List<Integer> listA3;
        ICursor iCursorG3;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            listA3 = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(getIMMessageDBProxy().z3(str)));
        } else {
            listA3 = getIMMessageDBProxy().A3();
        }
        Iterator<T> it = listA3.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            long jT3 = getSPUtils().t3(iIntValue);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMsgListNeedFtsIndex split db:");
            sb.append(iIntValue);
            sb.append(" startRow:");
            sb.append(jT3);
            logi(StringBuilderCache.release(sb));
            SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
            splitDbIMMsgDaoS3.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList2 = new ArrayList();
            List<Integer> listLIZLLL = splitDbIMMsgDaoS3.getBridge().getSearchBridge().LIZLLL();
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().getClass();
                String strB3 = IMMessageDBProxy.B3(iIntValue, i2);
                StringBuilder sb2 = new StringBuilder();
                StringBuilder sb3 = StringBuilderCache.get();
                try {
                    sb3.append("SELECT rowid, * FROM ");
                    sb3.append(strB3);
                    sb2.append(StringBuilderCache.release(sb3));
                    if (str != null && str.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(" WHERE ");
                        sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                        sb4.append(" = '");
                        sb4.append(str);
                        sb4.append('\'');
                        sb2.append(StringBuilderCache.release(sb4));
                        sb2.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.getKey());
                        sb2.append("=1");
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(" WHERE rowid > ");
                        sb5.append(jT3);
                        sb2.append(StringBuilderCache.release(sb5));
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(" AND ");
                    sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_TYPE.getKey());
                    sb6.append(" IN (");
                    sb2.append(StringBuilderCache.release(sb6));
                    sb2.append(splitDbIMMsgDaoS3.getCommonUtil().LLLLIIL(listLIZLLL, Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb2.append(") ORDER BY rowid ASC");
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(" LIMIT ");
                    sb7.append(i);
                    sb2.append(StringBuilderCache.release(sb7));
                    IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                    String string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    iCursorG3 = iMMessageDBProxy.G3(iIntValue, string, null);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (iCursorG3 != null) {
                try {
                    SplitDbIMMsgDao.C3(splitDbIMMsgDaoS3, iCursorG3, arrayList2, false, null, 124);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gmslineeftind", "java/lang/Throwable", ProfileManager.VERSION);
                        splitDbIMMsgDaoS3.loge("getMsgListNeedFtsIndex", th);
                        IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                        iCursorG3 = null;
                        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorG3);
                        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMsgListNeedFtsIndex(Int,Long,Int)", jCurrentTimeMillis);
                        arrayList.addAll(arrayList2);
                        i2 = 0;
                    } catch (Throwable th4) {
                        splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                        throw th4;
                    }
                }
            } else {
                iCursorG3 = null;
            }
            splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorG3);
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMsgListNeedFtsIndex(Int,Long,Int)", jCurrentTimeMillis);
            arrayList.addAll(arrayList2);
            i2 = 0;
        }
        final Comparator comparator = new Comparator() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgDaoSplitDelegate$getMsgListNeedFtsIndex$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) t2).getRowId()), Long.valueOf(((Message) t3).getRowId()));
            }
        };
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgDaoSplitDelegate$getMsgListNeedFtsIndex$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                int iCompare = comparator.compare(t2, t3);
                if (iCompare == 0) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) t2).getCreatedAt()), Long.valueOf(((Message) t3).getCreatedAt()));
                }
                return iCompare;
            }
        });
        return arrayList.subList(i2, Math.min(i, arrayList.size()));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0145  */
    @Override // X.InterfaceC20383114iY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean forceDeleteMsgByMinIndex(java.lang.String r18, long r19) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgDaoSplitDelegate.forceDeleteMsgByMinIndex(java.lang.String, long):boolean");
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> getCheckMsgListByIndexV2Range(String str, Range range) {
        boolean z;
        ICursor iCursorH3;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && range.isValid()) {
            ArrayList arrayList = new ArrayList();
            try {
                String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT ");
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID;
                sb2.append(dBMsgColumn.getKey());
                sb2.append(',');
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(' ');
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn2 = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
                sb3.append(dBMsgColumn2.getKey());
                sb3.append(',');
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(' ');
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn3 = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2;
                sb4.append(dBMsgColumn3.getKey());
                sb4.append(',');
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(' ');
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn4 = SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS;
                sb5.append(dBMsgColumn4.getKey());
                sb5.append(',');
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(' ');
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn5 = SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED;
                sb6.append(dBMsgColumn5.getKey());
                sb6.append(" FROM ");
                sb6.append(strC3);
                sb.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" WHERE ");
                sb7.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb7.append("=?");
                sb.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(" AND ");
                sb8.append(dBMsgColumn3.getKey());
                sb8.append(">=?");
                sb.append(StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" AND ");
                sb9.append(dBMsgColumn3.getKey());
                sb9.append("<=?");
                sb.append(StringBuilderCache.release(sb9));
                String[] strArr = {str, String.valueOf(range.start), String.valueOf(range.end)};
                IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
                if (iCursorH3 != null) {
                    int columnIndex = iCursorH3.getColumnIndex(dBMsgColumn.getKey());
                    int columnIndex2 = iCursorH3.getColumnIndex(dBMsgColumn2.getKey());
                    int columnIndex3 = iCursorH3.getColumnIndex(dBMsgColumn3.getKey());
                    int columnIndex4 = iCursorH3.getColumnIndex(dBMsgColumn4.getKey());
                    int columnIndex5 = iCursorH3.getColumnIndex(dBMsgColumn5.getKey());
                    while (iCursorH3.moveToNext()) {
                        Message message = new Message(splitDbIMMsgDaoS3.getModuleDepend());
                        message.setUuid(splitDbIMMsgDaoS3.getCommonUtil().getSafeString(iCursorH3.getString(columnIndex)));
                        message.setIndex(iCursorH3.getLong(columnIndex2));
                        message.setIndexInConversationV2(iCursorH3.getLong(columnIndex3));
                        message.setSvrStatus(iCursorH3.getInt(columnIndex4));
                        message.setDeleted(iCursorH3.getInt(columnIndex5));
                        arrayList.add(message);
                    }
                } else {
                    iCursorH3 = null;
                }
                try {
                    splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getCheckMsgListByIndexV2Range(String,Range)", jCurrentTimeMillis);
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gchmslibindv2ran", "java/lang/Throwable", ProfileManager.VERSION);
                        splitDbIMMsgDaoS3.loge("getCheckMsgListByIndexV2Range", th);
                        IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                        return arrayList;
                    } finally {
                        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorH3);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                iCursorH3 = null;
            }
            return arrayList;
        }
        return new ArrayList();
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> getConMessagesDesc(String str, int i) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" ORDER BY ");
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb5.append(" DESC,");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(' ');
            sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb6.append(" DESC");
            sb.append(StringBuilderCache.release(sb6));
            sb.append(" LIMIT ?");
            String[] strArr = {str, "0", String.valueOf(i)};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                SplitDbIMMsgDao.C3(splitDbIMMsgDaoS3, iCursorH3, arrayList, false, null, 124);
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getConMessagesDesc(String,Int)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getConMessagesDesc(String,Int)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20383114iY
    public final long getIndexByIndexV2(String str, long j) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j2 = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            String[] strArr = {str, String.valueOf(j)};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j2 = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("cid: ");
                sb5.append(str);
                sb5.append(", indexV2: ");
                sb5.append(j);
                sb5.append(", indexV1: ");
                sb5.append(j2);
                splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb5));
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getIndexByIndexV2(String,Long)", jCurrentTimeMillis);
                return j2;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        StringBuilder sb52 = StringBuilderCache.get();
        sb52.append("cid: ");
        sb52.append(str);
        sb52.append(", indexV2: ");
        sb52.append(j);
        sb52.append(", indexV1: ");
        sb52.append(j2);
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb52));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getIndexByIndexV2(String,Long)", jCurrentTimeMillis);
        return j2;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Long> getIndexV2ListByRange(String str, Range range) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && range.isValid()) {
            ArrayList arrayList = new ArrayList();
            ICursor iCursor = null;
            try {
                String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT ");
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2;
                sb2.append(dBMsgColumn.getKey());
                sb2.append(" FROM ");
                sb2.append(strC3);
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" WHERE ");
                sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb3.append("=?");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND ");
                sb4.append(dBMsgColumn.getKey());
                sb4.append(">=?");
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND ");
                sb5.append(dBMsgColumn.getKey());
                sb5.append("<=?");
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" ORDER BY ");
                sb6.append(dBMsgColumn.getKey());
                sb6.append(" ASC");
                sb.append(StringBuilderCache.release(sb6));
                String[] strArr = {str, String.valueOf(range.start), String.valueOf(range.end)};
                IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
                if (iCursorH3 != null) {
                    int columnIndex = iCursorH3.getColumnIndex(dBMsgColumn.getKey());
                    while (iCursorH3.moveToNext()) {
                        arrayList.add(Long.valueOf(iCursorH3.getLong(columnIndex)));
                    }
                    iCursor = iCursorH3;
                }
            } finally {
                try {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("cud: ");
                    sb7.append(str);
                    sb7.append(", size: ");
                    sb7.append(arrayList.size());
                    splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb7));
                    splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getIndexV2ListByRange(String,Range)", jCurrentTimeMillis);
                    return arrayList;
                } catch (Throwable th) {
                }
            }
            splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
            StringBuilder sb72 = StringBuilderCache.get();
            sb72.append("cud: ");
            sb72.append(str);
            sb72.append(", size: ");
            sb72.append(arrayList.size());
            splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb72));
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getIndexV2ListByRange(String,Range)", jCurrentTimeMillis);
            return arrayList;
        }
        return new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // X.InterfaceC20383114iY
    public final Message getLastSendMsg(String str, long j) {
        boolean z;
        Message message;
        ICursor iCursor;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ?? B3 = 0;
        Message message2 = null;
        B3 = 0;
        if (z) {
            return null;
        }
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SENDER.getKey());
            sb5.append("=?");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" AND ");
            sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
            sb6.append("=?");
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" AND ");
            sb7.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
            sb7.append("=?");
            sb.append(StringBuilderCache.release(sb7));
            Intrinsics.checkNotNull(sb);
            splitDbIMMsgDaoS3.y3(str, sb);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(" ORDER BY ");
            sb8.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb8.append(" DESC,");
            sb.append(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(' ');
            sb9.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb9.append(" DESC");
            sb.append(StringBuilderCache.release(sb9));
            sb.append(" LIMIT ?");
            String[] strArr = {str, String.valueOf(j), String.valueOf(splitDbIMMsgDaoS3.getUid()), "0", "0", ProfileManager.VERSION};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    B3 = splitDbIMMsgDaoS3.B3(iCursorH3, true);
                    message2 = B3;
                }
                message = message2;
                B3 = iCursorH3;
            } else {
                message = null;
            }
            try {
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLastSendMsg(String,Long)", jCurrentTimeMillis);
                iCursor = B3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "glassenms", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge("getLastSendMsg", th);
                    IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                    iCursor = B3;
                    return message;
                } finally {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(B3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            message = B3;
        }
        return message;
    }

    @Override // X.InterfaceC20383114iY
    public final long getLegalOldestIndexByMinOrder(String str, long j) {
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j2 = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(dBMsgColumn.getKey());
            sb4.append(">?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb5.append(">=?");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" ORDER BY ");
            sb6.append(dBMsgColumn.getKey());
            sb6.append(" ASC,");
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(' ');
            sb7.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb7.append(" ASC");
            sb.append(StringBuilderCache.release(sb7));
            sb.append(" LIMIT ?");
            String[] strArr = {str, "10000000", String.valueOf(j), ProfileManager.VERSION};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    j2 = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("getLegalOldestIndexByMinOrder, cid: ");
                sb8.append(str);
                sb8.append(", index: ");
                sb8.append(j2);
                splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb8));
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLegalOldestIndexByMinOrder(String,Long)", jCurrentTimeMillis);
                return j2;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        StringBuilder sb82 = StringBuilderCache.get();
        sb82.append("getLegalOldestIndexByMinOrder, cid: ");
        sb82.append(str);
        sb82.append(", index: ");
        sb82.append(j2);
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb82));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getLegalOldestIndexByMinOrder(String,Long)", jCurrentTimeMillis);
        return j2;
    }

    @Override // X.InterfaceC20383114iY
    public final long getOrderIndex(String str, long j) {
        long j2;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convId: ");
        sb.append(str);
        sb.append(", msgIndex: ");
        sb.append(j);
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            try {
                String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                StringBuilder sb2 = new StringBuilder();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SELECT ");
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX;
                sb3.append(dBMsgColumn.getKey());
                sb3.append(" FROM ");
                sb3.append(strC3);
                sb2.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" WHERE ");
                sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb4.append("=?");
                sb2.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND ");
                sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
                sb5.append("=?");
                sb2.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" AND ");
                sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
                sb6.append("=?");
                sb2.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" AND ");
                sb7.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1.getKey());
                sb7.append("=?");
                sb2.append(StringBuilderCache.release(sb7));
                String[] strArr = {str, "0", "0", String.valueOf(j)};
                IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
                if (iCursorH3 != null) {
                    if (iCursorH3.moveToFirst()) {
                        j2 = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                    } else {
                        j2 = 0;
                    }
                } else {
                    iCursorH3 = null;
                    j2 = 0;
                }
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorH3);
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gordind", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge("getOrderIndex", th);
                    IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                    j2 = 0;
                } catch (Throwable th2) {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                    throw th2;
                }
            }
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getOrderIndex(String,Long)", jCurrentTimeMillis);
            return j2;
        }
        return 0L;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> initMessageList(String str, int i) {
        boolean z;
        ICursor iCursorH3;
        Integer numValueOf;
        Integer numValueOf2;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            splitDbIMMsgDaoS3.logi("conversationId is empty");
            return new ArrayList();
        }
        if (i <= 0) {
            i = 20;
        }
        ArrayList arrayList = new ArrayList();
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
            sb5.append("=?");
            sb.append(StringBuilderCache.release(sb5));
            Intrinsics.checkNotNull(sb);
            splitDbIMMsgDaoS3.y3(str, sb);
            if (splitDbIMMsgDaoS3.getDebugConfigUtils().isDebug()) {
                long jB3 = splitDbIMMsgDaoS3.getSPUtils().B3(str);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("initMessageList split db, localVisibleMinOrderIndex: ");
                sb6.append(jB3);
                splitDbIMMsgDaoS3.logd(StringBuilderCache.release(sb6));
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" ORDER BY ");
            sb7.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb7.append(" DESC,");
            sb.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(' ');
            sb8.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb8.append(" DESC");
            sb.append(StringBuilderCache.release(sb8));
            sb.append(" LIMIT ?");
            String[] strArr = {str, "0", "0", String.valueOf(i)};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("initMessageList before-buildChatMessageList cId=");
                sb9.append(str);
                sb9.append(" rowCount=");
                if (iCursorH3 == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(iCursorH3.getCount());
                }
                sb9.append(numValueOf);
                splitDbIMMsgDaoS3.logi(StringBuilderCache.release(sb9));
                if (iCursorH3 != null) {
                    SplitDbIMMsgDao.C3(splitDbIMMsgDaoS3, iCursorH3, arrayList, true, linkedHashMap, 112);
                }
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("initMessageList after-buildChatMessageList cId=");
                sb10.append(str);
                sb10.append(" rowCount=");
                if (iCursorH3 == null) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = Integer.valueOf(iCursorH3.getCount());
                }
                sb10.append(numValueOf2);
                sb10.append(" resultLen=");
                sb10.append(arrayList.size());
                splitDbIMMsgDaoS3.logi(StringBuilderCache.release(sb10));
                linkedHashMap.put("duration_build_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                linkedHashMap.put("duration_db_cost", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                linkedHashMap.put("conversation_id", str);
                splitDbIMMsgDaoS3.getReportManager().k3(jCurrentTimeMillis, "SplitDbIMMsgDao.initMessageList(String,Int,IntArray)", linkedHashMap);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "inmeli", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge("initMessageList", th);
                    IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                    return arrayList;
                } finally {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorH3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorH3 = null;
        }
        return arrayList;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryNewerMessageList(String str, long j, long j2) {
        return s3().queryNewerMessageList(str, j, j2, 0, null, false);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryTargetMessageList(String str, long j, int i) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        return splitDbIMMsgDaoS3.queryTargetMessageList(str, j, new Range(Long.MIN_VALUE, Long.MAX_VALUE), i);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean X1(long j, String str, String str2) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || j <= 0) {
            return false;
        }
        String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMMsgDao.DBMsgColumn.COLUMN_VERSION.getKey(), Long.valueOf(j));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
        sb.append("=?");
        if (splitDbIMMsgDaoS3.getIMMessageDBProxy().J3(contentValues, str, strC3, StringBuilderCache.release(sb), new String[]{str2}) <= 0) {
            z = false;
        }
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.updateMsgVersion(String,String,Long)", jCurrentTimeMillis);
        return z;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean LJJJI(int i, long j, String str) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        boolean zU3 = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
        sb.append("=? AND ");
        sb.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
        sb.append("<=? LIMIT ?");
        String strRelease = StringBuilderCache.release(sb);
        String[] strArr = {str, String.valueOf(j), String.valueOf(i)};
        ISQLiteDatabase iSQLiteDatabaseT3 = null;
        try {
            iSQLiteDatabaseT3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().t3(str, "SplitDbIMMsgDao.forceDeleteMsgByMinOrderIndex");
            zU3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().u3(str, strC3, strRelease, strArr);
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "SplitDbIMMsgDao.forceDeleteMsgByMinOrderIndex", zU3);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.forceDeleteMsgByMinOrderIndex(String,Long,Int)", jCurrentTimeMillis);
                return zU3;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "SplitDbIMMsgDao.forceDeleteMsgByMinOrderIndex", zU3);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.forceDeleteMsgByMinOrderIndex(String,Long,Int)", jCurrentTimeMillis);
        return zU3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.bytedance.im.core.model.Message] */
    @Override // X.InterfaceC20383114iY
    public final Message LLIIIJ(String str, String str2, DbQueryMessageParam dbQueryMessageParam) {
        boolean z;
        Message message;
        Message message2;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ?? A3 = 0;
        Message message3 = null;
        ICursor iCursor = null;
        if (z || str2 == null || str2.length() == 0) {
            return null;
        }
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            ArrayList arrayList = new ArrayList();
            if (dbQueryMessageParam.LIZ) {
                arrayList.add(SplitDbIMMsgDao.DBMsgColumn.COLUMN_EXT.getKey());
            }
            if (dbQueryMessageParam.LIZIZ) {
                arrayList.add(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
            }
            if (dbQueryMessageParam.LIZJ) {
                arrayList.add(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
            }
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            sb2.append(splitDbIMMsgDaoS3.getCommonUtil().LLLLIIL(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP));
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str2});
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    A3 = splitDbIMMsgDaoS3.A3(iCursorH3, dbQueryMessageParam);
                    message3 = A3;
                }
                message2 = message3;
                iCursor = iCursorH3;
            } else {
                message2 = null;
            }
            splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
            message = message2;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMMsgDaoS3.loge("getMsg", th);
                IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
            } finally {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(A3);
            }
        }
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMsg(String,String,QueryMessageParam)", jCurrentTimeMillis);
        return message;
    }

    @Override // X.InterfaceC20383114iY
    public final int computeMsgCount(String str, long j, long j2) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        if (str == null || str.length() == 0) {
            return 0;
        }
        ICursor iCursor = null;
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT COUNT(*) FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
            sb4.append(dBMsgColumn.getKey());
            sb4.append(">=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(dBMsgColumn.getKey());
            sb5.append("<=?");
            sb.append(StringBuilderCache.release(sb5));
            String[] strArr = {str, String.valueOf(j), String.valueOf(j2)};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    i = iCursorH3.getInt(iCursorH3.getColumnIndex("COUNT(*)"));
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.computeMsgCount(String,Long,Long)", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.computeMsgCount(String,Long,Long)", jCurrentTimeMillis);
        return i;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean m0(String str, String str2, Map<String, String> map) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uuid:");
        sb.append(str2);
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb));
        String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
        ContentValues contentValues = new ContentValues();
        String key = SplitDbIMMsgDao.DBMsgColumn.COLUMN_LOCAL_INFO.getKey();
        splitDbIMMsgDaoS3.getConvertUtils().getClass();
        contentValues.put(key, ConvertUtils.s3(map));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
        sb2.append("=?");
        if (splitDbIMMsgDaoS3.getIMMessageDBProxy().J3(contentValues, str, strC3, StringBuilderCache.release(sb2), new String[]{str2}) == -1) {
            z = false;
        }
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.updateMsgLocalExt(String,String,Map)", jCurrentTimeMillis);
        return z;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean updateMessage(Message message, boolean z, boolean z2) throws Throwable {
        String conversationId;
        long tableFlag;
        ISQLiteDatabase iSQLiteDatabaseT3 = null;
        boolean z3 = false;
        try {
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            if (message != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            iSQLiteDatabaseT3 = iMMessageDBProxy.t3(conversationId, "updateMessage");
            try {
                CommonUtil commonUtil = getCommonUtil();
                long tableFlag2 = 0;
                if (message != null) {
                    tableFlag = message.getTableFlag();
                } else {
                    tableFlag = 0;
                }
                SplitDbIMMsgDao.TableFlagEnum tableFlagEnum = SplitDbIMMsgDao.TableFlagEnum.FLAG_MSG_PROPERTY;
                boolean zHasProperty = commonUtil.hasProperty(tableFlag, tableFlagEnum.getValue());
                boolean zUpdateMessage = s3().updateMessage(message);
                try {
                    CommonUtil commonUtil2 = getCommonUtil();
                    if (message != null) {
                        tableFlag2 = message.getTableFlag();
                    }
                    boolean zHasProperty2 = commonUtil2.hasProperty(tableFlag2, tableFlagEnum.getValue());
                    if (!ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext) || zHasProperty || zHasProperty2) {
                        z3 = true;
                    }
                    if (zUpdateMessage) {
                        if (z && z3) {
                            u3().updateMessageProperty(message);
                        }
                        if (z2 && message != null && message.getAttachments() != null) {
                            zUpdateMessage = l3().C3(message.getConversationId(), message.getAttachments());
                        }
                    }
                    try {
                        r3().upsert(message);
                        getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "updateMessage", zUpdateMessage);
                        if (message != null) {
                            message.isRecalled();
                        }
                        return zUpdateMessage;
                    } catch (Throwable th) {
                        th = th;
                        z3 = zUpdateMessage;
                        getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "updateMessage", z3);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z3 = zUpdateMessage;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // X.InterfaceC20383114iY
    public final Pair<Integer, Range> b2(long j, long j2, long j3) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Range range = new Range(Long.MAX_VALUE, Long.MIN_VALUE);
        int count = 0;
        ICursor iCursor = null;
        try {
            String strP3 = splitDbIMMsgDaoS3.n3().P3(j);
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(strP3);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2;
            sb2.append(dBMsgColumn.getKey());
            sb2.append(" FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn2 = SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME;
            sb4.append(dBMsgColumn2.getKey());
            sb4.append(">?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(dBMsgColumn2.getKey());
            sb5.append("<?");
            sb.append(StringBuilderCache.release(sb5));
            String[] strArr = {strP3, String.valueOf(j2), String.valueOf(j3)};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(strP3, string, strArr);
            if (iCursorH3 != null) {
                count = iCursorH3.getCount();
                int columnIndex = iCursorH3.getColumnIndex(dBMsgColumn.getKey());
                while (iCursorH3.moveToNext()) {
                    long j4 = iCursorH3.getLong(columnIndex);
                    if (j4 > -1) {
                        range.start = Math.min(j4, range.start);
                        range.end = Math.max(j4, range.end);
                    }
                }
                iCursor = iCursorH3;
            }
        } finally {
            try {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
                splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMsgListByTime(Long,Long,Long)", jCurrentTimeMillis);
                return new Pair<>(Integer.valueOf(count), range);
            } catch (Throwable th) {
            }
        }
        splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursor);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getMsgListByTime(Long,Long,Long)", jCurrentTimeMillis);
        return new Pair<>(Integer.valueOf(count), range);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean markLocalMsgRead(String str, long j, long j2) {
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("UPDATE ");
        sb2.append(strC3);
        sb2.append(" SET ");
        sb2.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_READ_STATUS.getKey());
        sb2.append("=?");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" WHERE ");
        sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
        sb3.append("=?");
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" AND ");
        SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1;
        sb4.append(dBMsgColumn.getKey());
        sb4.append(">=?");
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(" AND ");
        sb5.append(dBMsgColumn.getKey());
        sb5.append("<=?");
        sb.append(StringBuilderCache.release(sb5));
        String[] strArr = {ProfileManager.VERSION, str, String.valueOf(j), String.valueOf(j2)};
        IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        boolean zW3 = iMMessageDBProxy.w3(str, string, strArr);
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.markLocalMsgRead(String,Long,Long)", jCurrentTimeMillis);
        return zW3;
    }

    @Override // X.InterfaceC20383114iY
    public final long getOrderIndexByIndexV2(String str, Range range, boolean z) {
        long j;
        Range range2;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        if (range != null && range.isValid() && ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            if (z) {
                range2 = new Range(Math.max(range.start, range.end - 5), range.end);
            } else {
                long j2 = range.start;
                range2 = new Range(j2, Math.min(range.end, 5 + j2));
            }
            range = range2;
        }
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convId: ");
        sb.append(str);
        sb.append(", range: ");
        sb.append(range);
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb));
        if (str != null && str.length() != 0 && range != null && range.isValid()) {
            try {
                String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
                StringBuilder sb2 = new StringBuilder();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SELECT ");
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX;
                sb3.append(dBMsgColumn.getKey());
                sb3.append(" FROM ");
                sb3.append(strC3);
                sb2.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" WHERE ");
                sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb4.append("=?");
                sb2.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND ");
                sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
                sb5.append("=?");
                sb2.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" AND ");
                sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
                sb6.append("=?");
                sb2.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" AND ");
                SplitDbIMMsgDao.DBMsgColumn dBMsgColumn2 = SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2;
                sb7.append(dBMsgColumn2.getKey());
                sb7.append(">=?");
                sb2.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(" AND ");
                sb8.append(dBMsgColumn2.getKey());
                sb8.append("<=?");
                sb2.append(StringBuilderCache.release(sb8));
                if (z) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(" ORDER BY ");
                    sb9.append(dBMsgColumn.getKey());
                    sb9.append(" DESC,");
                    sb2.append(StringBuilderCache.release(sb9));
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(' ');
                    sb10.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
                    sb10.append(" DESC");
                    sb2.append(StringBuilderCache.release(sb10));
                } else {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(" ORDER BY ");
                    sb11.append(dBMsgColumn.getKey());
                    sb11.append(" ASC,");
                    sb2.append(StringBuilderCache.release(sb11));
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append(' ');
                    sb12.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
                    sb12.append(" ASC");
                    sb2.append(StringBuilderCache.release(sb12));
                }
                sb2.append(" LIMIT ?");
                String[] strArr = {str, "0", "0", String.valueOf(range.start), String.valueOf(range.end), ProfileManager.VERSION};
                IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
                if (iCursorH3 != null) {
                    if (iCursorH3.moveToFirst()) {
                        j = iCursorH3.getLong(iCursorH3.getColumnIndex(dBMsgColumn.getKey()));
                    } else {
                        j = 0;
                    }
                } else {
                    iCursorH3 = null;
                    j = 0;
                }
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorH3);
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gordindbindv2", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgDaoS3.loge("getOrderIndexByIndexV2", th);
                    IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                    j = 0;
                } catch (Throwable th2) {
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                    throw th2;
                }
            }
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.getOrderIndexByIndexV2(String,Range,Boolean)", jCurrentTimeMillis);
            return j;
        }
        return 0L;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryTargetMessageList(String str, long j, Range range, int i) {
        return s3().queryTargetMessageList(str, j, range, i);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryOlderMessageList(String str, long j, long j2, int i) {
        return s3().queryOlderMessageList(str, j, j2, i, null);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryNewerMessageList(String str, long j, long j2, int i) {
        return s3().queryNewerMessageList(str, j, j2, i, null, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00fc A[Catch: all -> 0x0181, TRY_LEAVE, TryCatch #0 {all -> 0x0181, blocks: (B:12:0x002f, B:14:0x00ed, B:19:0x00f5, B:23:0x00fc), top: B:45:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015e A[Catch: all -> 0x017f, TryCatch #2 {all -> 0x017f, blocks: (B:24:0x011e, B:25:0x0132, B:27:0x015e, B:28:0x0166, B:30:0x016c, B:32:0x0172), top: B:49:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0176  */
    @Override // X.InterfaceC20383114iY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> LJI(java.lang.String r25, long r26, long r28, int[] r30) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgDaoSplitDelegate.LJI(java.lang.String, long, long, int[]):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [long] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // X.InterfaceC20383114iY
    public final List LJJIIZI(long j, int i, String str, int[] iArr) {
        ?? r2;
        int i2;
        long j2;
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            r2 = 0;
        } else {
            r2 = 1;
        }
        if (r2 != 0) {
            return new ArrayList();
        }
        if (i <= 0) {
            i2 = 20;
        } else {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList();
        try {
            r2 = j;
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
            sb5.append("=?");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" AND ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME;
            sb6.append(dBMsgColumn.getKey());
            sb6.append(">=?");
            sb.append(StringBuilderCache.release(sb6));
            Intrinsics.checkNotNull(sb);
            splitDbIMMsgDaoS3.y3(str, sb);
            if (iArr != null) {
                if (iArr.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(" AND ");
                    sb7.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_TYPE.getKey());
                    sb7.append(" IN (");
                    sb.append(StringBuilderCache.release(sb7));
                    sb.append(splitDbIMMsgDaoS3.getCommonUtil().LLLLIIL(ArraysKt___ArraysKt.toList(iArr), Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb.append(")");
                }
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(" ORDER BY ");
            sb8.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb8.append(" DESC,");
            sb.append(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(' ');
            sb9.append(dBMsgColumn.getKey());
            sb9.append(" DESC");
            sb.append(StringBuilderCache.release(sb9));
            sb.append(" LIMIT ?");
            String[] strArr = {str, "0", "0", String.valueOf((long) r2), String.valueOf(i2)};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                SplitDbIMMsgDao.C3(splitDbIMMsgDaoS3, iCursorH3, arrayList, false, null, 124);
            } else {
                iCursorH3 = null;
            }
            splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorH3);
            j2 = r2;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "qold1melis8", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMMsgDaoS3.loge("queryOlderMessageList", th);
                IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
            } finally {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
            }
        }
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("cid: ");
        sb10.append(str);
        sb10.append(" minOrderIndex: ");
        sb10.append(j2);
        sb10.append(", limit: ");
        sb10.append(i);
        sb10.append(", count: ");
        sb10.append(arrayList.size());
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb10));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.queryOlderMessageList2(String,Long,Int,IntArray)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryOlderMessageList(String str, long j, long j2, int i, int[] iArr) {
        return s3().queryOlderMessageList(str, j, j2, i, iArr);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryOlderMessageListForClean(String str, long j, long j2, int i, int[] iArr) {
        boolean z;
        int i2;
        boolean z2;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new ArrayList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i <= 0) {
            i2 = 20;
        } else {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList();
        try {
            String strC3 = splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX;
            sb4.append(dBMsgColumn.getKey());
            sb4.append("<?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(dBMsgColumn.getKey());
            sb5.append(">?");
            sb.append(StringBuilderCache.release(sb5));
            if (iArr != null) {
                if (iArr.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(" AND ");
                    sb6.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_TYPE.getKey());
                    sb6.append(" IN (");
                    sb.append(StringBuilderCache.release(sb6));
                    sb.append(splitDbIMMsgDaoS3.getCommonUtil().LLLLIIL(ArraysKt___ArraysKt.toList(iArr), Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb.append(")");
                }
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" ORDER BY ");
            sb7.append(dBMsgColumn.getKey());
            sb7.append(" DESC,");
            sb.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(' ');
            sb8.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb8.append(" DESC");
            sb.append(StringBuilderCache.release(sb8));
            sb.append(" LIMIT ?");
            String[] strArr = {str, String.valueOf(j), String.valueOf(j2), String.valueOf(i2)};
            IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                SplitDbIMMsgDao.C3(splitDbIMMsgDaoS3, iCursorH3, arrayList, false, null, 12);
            } else {
                iCursorH3 = null;
            }
            splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorH3);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "queryOlderMessageListForCleanPage", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMMsgDaoS3.loge("queryOlderMessageListForCleanPage", th);
                IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
            } finally {
                splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
            }
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("queryOlderMessageListForCleanPage cid: ");
        sb9.append(str);
        sb9.append(", startOrderIndex: ");
        sb9.append(j);
        sb9.append(", minOrderIndex: ");
        sb9.append(j2);
        sb9.append(", limit: ");
        sb9.append(i);
        sb9.append(", count: ");
        sb9.append(arrayList.size());
        splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb9));
        splitDbIMMsgDaoS3.getReportManager().reportDBCost("queryOlderMessageListForCleanPage", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryNewerMessageList(String str, long j, long j2, int i, int[] iArr, boolean z) {
        return s3().queryNewerMessageList(str, j, j2, i, iArr, z);
    }
}

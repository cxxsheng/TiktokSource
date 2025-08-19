package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20428814pv;
import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgPropertyDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMMsgPropertyDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC20428814pv {
    @Override // X.InterfaceC20428814pv
    public final int LJJIJLIJ() {
        int i;
        ICursor iCursorG3;
        Iterator it = ((ArrayList) getIMMessageDBProxy().A3()).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            SplitDbIMMsgPropertyDao splitDbIMMsgPropertyDaoU3 = u3();
            splitDbIMMsgPropertyDaoU3.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ICursor iCursor = null;
            try {
                iCursorG3 = splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().G3(iIntValue, "SELECT COUNT(*) FROM msg_property_new", null);
            } finally {
                try {
                    i = 0;
                    splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().close(iCursor);
                    splitDbIMMsgPropertyDaoU3.getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.getMsgPropertyCount(Int)", jCurrentTimeMillis);
                    i2 += i;
                } catch (Throwable th) {
                }
            }
            if (iCursorG3 != null) {
                if (iCursorG3.moveToFirst()) {
                    i = iCursorG3.getInt(0);
                } else {
                    i = 0;
                }
                iCursor = iCursorG3;
            } else {
                i = 0;
            }
            splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().close(iCursor);
            splitDbIMMsgPropertyDaoU3.getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.getMsgPropertyCount(Int)", jCurrentTimeMillis);
            i2 += i;
        }
        return i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMsgPropertyDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20428814pv
    public final void injectMessageProperties(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        u3().injectMessageProperties(message);
    }

    @Override // X.InterfaceC20428814pv
    public final void v0(LocalPropertyItem localPropertyItem, String str) {
        String str2;
        String str3;
        String str4;
        ISQLiteStatement iSQLiteStatementH3;
        ISQLiteDatabase iSQLiteDatabaseT3;
        IMMessageDBProxy iMMessageDBProxy;
        SplitDbIMMsgPropertyDao splitDbIMMsgPropertyDaoU3 = u3();
        splitDbIMMsgPropertyDaoU3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (localPropertyItem != null) {
            str2 = localPropertyItem.msgUuid;
            str3 = localPropertyItem.key;
            str4 = localPropertyItem.idempotent_id;
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        boolean z = true;
        if (str != null && str.length() != 0 && localPropertyItem != null && str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0 && str4 != null && str4.length() != 0) {
            splitDbIMMsgPropertyDaoU3.logDbFlow("updatePropertySending");
            localPropertyItem.status = 1;
            try {
                iSQLiteDatabaseT3 = splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().t3(str, "IMMsgProperty.updatePropertySending");
                try {
                    LocalPropertyItem localPropertyItemE3 = splitDbIMMsgPropertyDaoU3.E3(str, str2, str3, str4);
                    if (localPropertyItemE3 == null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("INSERT OR IGNORE INTO msg_property_new");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(" VALUES(");
                        SplitDbIMMsgPropertyDao.DBMsgPropertyColumn[] dBMsgPropertyColumnArrValues = SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.values();
                        ArrayList arrayList = new ArrayList(dBMsgPropertyColumnArrValues.length);
                        for (SplitDbIMMsgPropertyDao.DBMsgPropertyColumn dBMsgPropertyColumn : dBMsgPropertyColumnArrValues) {
                            arrayList.add(dBMsgPropertyColumn.getKey());
                        }
                        sb2.append(splitDbIMMsgPropertyDaoU3.getBinderContent(arrayList.size()));
                        sb2.append(')');
                        sb.append(sb2.toString());
                        IMMessageDBProxy iMMessageDBProxy2 = splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy();
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        iMMessageDBProxy2.getClass();
                        if (str != null && str.length() != 0) {
                            iSQLiteStatementH3 = iMMessageDBProxy2.h3(iMMessageDBProxy2.x3(iMMessageDBProxy2.z3(str), true), string);
                            if (iSQLiteStatementH3 != null) {
                                try {
                                    splitDbIMMsgPropertyDaoU3.z3(iSQLiteStatementH3, localPropertyItem);
                                    iSQLiteStatementH3.executeInsert();
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl11", "upro1sen3", "java/lang/Throwable", ProfileManager.VERSION);
                                        splitDbIMMsgPropertyDaoU3.loge("updatePropertySending", th);
                                        IMMonitor.LIZLLL(splitDbIMMsgPropertyDaoU3.imSdkContext, th);
                                        iMMessageDBProxy = splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy();
                                        z = false;
                                        iMMessageDBProxy.j3(iSQLiteDatabaseT3, "IMMsgProperty.updatePropertySending", z);
                                        splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().close(iSQLiteStatementH3);
                                        splitDbIMMsgPropertyDaoU3.getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.updatePropertySending(String,LocalPropertyItem)", jCurrentTimeMillis);
                                    } catch (Throwable th2) {
                                        splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "IMMsgProperty.updatePropertySending", false);
                                        splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().close(iSQLiteStatementH3);
                                        throw th2;
                                    }
                                }
                            }
                        } else {
                            iSQLiteStatementH3 = null;
                        }
                    } else {
                        int i = localPropertyItemE3.status;
                        if (i == 1 || i == 4) {
                            localPropertyItem.status = 4;
                        }
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_SENDER.getKey(), localPropertyItem.uid);
                        contentValues.put(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_SENDER_SEC.getKey(), localPropertyItem.sec_uid);
                        contentValues.put(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_VALUE.getKey(), localPropertyItem.value);
                        contentValues.put(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_DELETED.getKey(), Integer.valueOf(localPropertyItem.deleted));
                        contentValues.put(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_VERSION.getKey(), Long.valueOf(localPropertyItem.version));
                        contentValues.put(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_STATUS.getKey(), Integer.valueOf(localPropertyItem.status));
                        StringBuilder sb3 = new StringBuilder();
                        SplitDbIMMsgPropertyDao.y3(sb3);
                        z = true;
                        splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().J3(contentValues, str, "msg_property_new", sb3.toString(), new String[]{str2, str3, str4});
                        iSQLiteStatementH3 = null;
                    }
                    iMMessageDBProxy = splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy();
                } catch (Throwable th3) {
                    th = th3;
                    iSQLiteStatementH3 = null;
                }
            } catch (Throwable th4) {
                th = th4;
                iSQLiteStatementH3 = null;
                iSQLiteDatabaseT3 = null;
            }
            iMMessageDBProxy.j3(iSQLiteDatabaseT3, "IMMsgProperty.updatePropertySending", z);
            splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().close(iSQLiteStatementH3);
            splitDbIMMsgPropertyDaoU3.getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.updatePropertySending(String,LocalPropertyItem)", jCurrentTimeMillis);
        }
    }

    @Override // X.InterfaceC20428814pv
    public final LocalPropertyItem LLJZ(String str, LocalPropertyItem localPropertyItem, boolean z) {
        String str2;
        String str3;
        String str4;
        int i;
        SplitDbIMMsgPropertyDao splitDbIMMsgPropertyDaoU3 = u3();
        splitDbIMMsgPropertyDaoU3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (localPropertyItem != null) {
            str2 = localPropertyItem.msgUuid;
            str3 = localPropertyItem.key;
            str4 = localPropertyItem.idempotent_id;
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        if (str != null && str.length() != 0 && localPropertyItem != null && str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0 && str4 != null && str4.length() != 0) {
            splitDbIMMsgPropertyDaoU3.logDbFlow("updateSendingProperty");
            LocalPropertyItem localPropertyItemE3 = splitDbIMMsgPropertyDaoU3.E3(str, str2, str3, str4);
            if (localPropertyItemE3 != null) {
                if (localPropertyItemE3.status != 4) {
                    localPropertyItemE3 = null;
                }
                if (z) {
                    i = 2;
                } else {
                    i = 3;
                }
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_STATUS.getKey(), Integer.valueOf(i));
                    StringBuilder sb = new StringBuilder();
                    SplitDbIMMsgPropertyDao.y3(sb);
                    splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().J3(contentValues, str, "msg_property_new", sb.toString(), new String[]{str2, str3, str4});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl11", "usen3pro1", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMMsgPropertyDaoU3.loge("updateSendingProperty", th);
                    IMMonitor.LIZLLL(splitDbIMMsgPropertyDaoU3.imSdkContext, th);
                    localPropertyItemE3 = null;
                }
                splitDbIMMsgPropertyDaoU3.getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.updateSendingProperty(String,LocalPropertyItem,Boolean)", jCurrentTimeMillis);
                return localPropertyItemE3;
            }
            return null;
        }
        return null;
    }
}

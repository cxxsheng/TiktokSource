package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20393114kA;
import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbBaseDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationCoreDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationCoreDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC20393114kA {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0211  */
    @Override // X.InterfaceC20393114kA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateCreatorUid() {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationCoreDaoSplitDelegate.updateCreatorUid():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationCoreDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20393114kA
    public final boolean delete(String str) {
        return m3().delete(str);
    }

    @Override // X.InterfaceC20393114kA
    public final boolean insertOrUpdate(ConversationCoreInfo conversationCoreInfo) {
        return m3().insertOrUpdate(conversationCoreInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.im.core.model.ConversationCoreInfo] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // X.InterfaceC20393114kA
    public final ConversationCoreInfo get(String str) {
        boolean z;
        ConversationCoreInfo conversationCoreInfo;
        ICursor iCursor;
        SplitDbIMConversationCoreDao splitDbIMConversationCoreDaoM3 = m3();
        splitDbIMConversationCoreDaoM3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ?? Y3 = 0;
        ConversationCoreInfo conversationCoreInfo2 = null;
        Y3 = 0;
        if (z) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder("SELECT * FROM conversation_core");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.getKey());
            sb2.append("=?");
            sb.append(StringBuilderCache.release(sb2));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationCoreDaoM3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    Y3 = splitDbIMConversationCoreDaoM3.y3(iCursorX3);
                    conversationCoreInfo2 = Y3;
                }
                conversationCoreInfo = conversationCoreInfo2;
                Y3 = iCursorX3;
            } else {
                conversationCoreInfo = null;
            }
            try {
                splitDbIMConversationCoreDaoM3.getReportManager().reportDBCost("SplitDbIMConversationCoreDao.get(String)", jCurrentTimeMillis);
                iCursor = Y3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl12", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationCoreDaoM3.loge("IMConversationCoreDao.getByMessage", th);
                    IMMonitor.LIZLLL(splitDbIMConversationCoreDaoM3.imSdkContext, th);
                    iCursor = Y3;
                    return conversationCoreInfo;
                } finally {
                    splitDbIMConversationCoreDaoM3.h3().close(Y3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            conversationCoreInfo = Y3;
        }
        return conversationCoreInfo;
    }

    @Override // X.InterfaceC20393114kA
    public final String getConsultConversationId(String str) {
        boolean z;
        SplitDbIMConversationCoreDao splitDbIMConversationCoreDaoM3 = m3();
        splitDbIMConversationCoreDaoM3.getClass();
        String string = "";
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
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn = SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID;
            sb2.append(dBConversationCoreColumn.getKey());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(' ');
            SplitDbIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn2 = SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT;
            sb3.append(dBConversationCoreColumn2.getKey());
            sb3.append(" FROM conversation_core");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationCoreDaoM3.h3();
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string2, false, new String[]{str});
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationCoreColumn.getKey());
                int columnIndex2 = iCursorX3.getColumnIndex(dBConversationCoreColumn2.getKey());
                while (true) {
                    if (!iCursorX3.moveToNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(str, GsonUtil.convertMap(iCursorX3.getString(columnIndex2)).get("a:s_service_provider_uid"))) {
                        string = iCursorX3.getString(columnIndex);
                        break;
                    }
                }
                iCursor = iCursorX3;
            }
            splitDbIMConversationCoreDaoM3.getReportManager().reportDBCost("SplitDbIMConversationCoreDao.getConsultConversationId(String)", jCurrentTimeMillis);
        } finally {
            try {
                return string;
            } finally {
            }
        }
        return string;
    }

    @Override // X.InterfaceC20393114kA
    public final Map<String, ConversationCoreInfo> getCoreInfoMap(List<String> list) {
        boolean z;
        SplitDbIMConversationCoreDao splitDbIMConversationCoreDaoM3 = m3();
        splitDbIMConversationCoreDaoM3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (List list2 : SplitDbBaseDao.x3(splitDbIMConversationCoreDaoM3.getIMClient().getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit, list)) {
            ICursor iCursor = null;
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM conversation_core");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" WHERE ");
                sb2.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.getKey());
                sb2.append(" IN (");
                sb.append(StringBuilderCache.release(sb2));
                sb.append(splitDbIMConversationCoreDaoM3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list2));
                sb.append(")");
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationCoreDaoM3.h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    splitDbIMConversationCoreDaoM3.z3(iCursorX3, linkedHashMap);
                    iCursor = iCursorX3;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        splitDbIMConversationCoreDaoM3.getReportManager().reportDBCost("SplitDbIMConversationCoreDao.getCoreInfoMap(List)", jCurrentTimeMillis);
        return linkedHashMap;
    }

    @Override // X.InterfaceC20393114kA
    public final boolean LJJJJJL(String str, ConversationCoreInfo conversationCoreInfo) {
        SplitDbIMConversationCoreDao splitDbIMConversationCoreDaoM3 = m3();
        splitDbIMConversationCoreDaoM3.getClass();
        if (str == null || str.length() == 0 || conversationCoreInfo == null || !ImSdkConversationExtOpAB.LIZLLL(splitDbIMConversationCoreDaoM3.imSdkContext)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        if (splitDbIMConversationCoreDaoM3.getOptions().serializeExtOpt) {
            contentValues.put(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.getKey(), conversationCoreInfo.getExtStrOpt());
        } else {
            contentValues.put(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.getKey(), conversationCoreInfo.getExtStr());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.getKey());
        sb.append("=?");
        int iUpdate = splitDbIMConversationCoreDaoM3.h3().update("conversation_core", contentValues, StringBuilderCache.release(sb), new String[]{str});
        splitDbIMConversationCoreDaoM3.getReportManager().reportDBCost("SplitDbIMConversationCoreDao.updateCoreExt(String,ConversationCoreInfo)", jCurrentTimeMillis);
        if (iUpdate > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20393114kA
    public final boolean updateName(String str, String str2) {
        SplitDbIMConversationCoreDao splitDbIMConversationCoreDaoM3 = m3();
        splitDbIMConversationCoreDaoM3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateName: ");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        splitDbIMConversationCoreDaoM3.logi(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.getKey(), str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        int iUpdate = splitDbIMConversationCoreDaoM3.h3().update("conversation_core", contentValues, StringBuilderCache.release(sb2), new String[]{str});
        splitDbIMConversationCoreDaoM3.getReportManager().reportDBCost("SplitDbIMConversationCoreDao.updateName(String,String)", jCurrentTimeMillis);
        if (iUpdate > 0) {
            return true;
        }
        return false;
    }
}

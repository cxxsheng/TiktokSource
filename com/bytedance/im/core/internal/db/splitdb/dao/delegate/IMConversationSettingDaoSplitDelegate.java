package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20373914h4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationSettingDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationSettingDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC20373914h4 {
    @Override // X.InterfaceC20373914h4
    public final boolean hasLocalMuteConversations() {
        SplitDbIMConversationSettingDao splitDbIMConversationSettingDaoQ3 = q3();
        splitDbIMConversationSettingDaoQ3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("SELECT count(*) FROM conversation_setting");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.getKey());
            sb2.append("=?");
            sb.append(StringBuilderCache.release(sb2));
            String[] strArr = {ProfileManager.VERSION};
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationSettingDaoQ3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, strArr);
            if (iCursorX3 != null) {
                if (iCursorX3.getInt(iCursorX3.getColumnIndex("count(*)")) > 0) {
                    z = true;
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationSettingDaoQ3.h3().close(iCursor);
                splitDbIMConversationSettingDaoQ3.getReportManager().reportDBCost("SplitDbIMConversationSettingDao.hasLocalMuteConversations()", jCurrentTimeMillis);
                return z;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationSettingDaoQ3.h3().close(iCursor);
        splitDbIMConversationSettingDaoQ3.getReportManager().reportDBCost("SplitDbIMConversationSettingDao.hasLocalMuteConversations()", jCurrentTimeMillis);
        return z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationSettingDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20373914h4
    public final Map<String, ConversationSettingInfo> getSettingInfoMap(List<String> list) {
        return q3().getSettingInfoMap(list);
    }

    @Override // X.InterfaceC20373914h4
    public final boolean insertOrUpdate(ConversationSettingInfo conversationSettingInfo) {
        return q3().insertOrUpdate(conversationSettingInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.im.core.model.ConversationSettingInfo] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // X.InterfaceC20373914h4
    public final ConversationSettingInfo get(String str) {
        boolean z;
        ConversationSettingInfo conversationSettingInfo;
        ICursor iCursor;
        SplitDbIMConversationSettingDao splitDbIMConversationSettingDaoQ3 = q3();
        splitDbIMConversationSettingDaoQ3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ?? Z3 = 0;
        ConversationSettingInfo conversationSettingInfo2 = null;
        Z3 = 0;
        if (z) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder("SELECT * FROM conversation_setting");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
            sb2.append("=?");
            sb.append(StringBuilderCache.release(sb2));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationSettingDaoQ3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    Z3 = splitDbIMConversationSettingDaoQ3.z3(iCursorX3);
                    conversationSettingInfo2 = Z3;
                }
                conversationSettingInfo = conversationSettingInfo2;
                Z3 = iCursorX3;
            } else {
                conversationSettingInfo = null;
            }
            try {
                splitDbIMConversationSettingDaoQ3.getReportManager().reportDBCost("SplitDbIMConversationSettingDao.get(String)", jCurrentTimeMillis);
                iCursor = Z3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl24", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationSettingDaoQ3.loge("IMConversationSettingDao.getByMessage", th);
                    IMMonitor.LIZLLL(splitDbIMConversationSettingDaoQ3.imSdkContext, th);
                    iCursor = Z3;
                    return conversationSettingInfo;
                } finally {
                    splitDbIMConversationSettingDaoQ3.h3().close(Z3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            conversationSettingInfo = Z3;
        }
        return conversationSettingInfo;
    }
}

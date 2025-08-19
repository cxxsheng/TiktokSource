package com.bytedance.im.core.internal.db.dao.conversation;

import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao;
import com.bytedance.im.core.exp.ImSdkMaxStrangerCountPerRefreshSettings;
import com.bytedance.im.core.exp.ImSingleAidoubleSetting;
import com.bytedance.im.core.exp.ImStrangeGarbageListAB;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public class IMConversationBoxDao extends IMConversationCommonDao implements IIMConversationBoxDao {
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final Conversation getLatestConsultBoxConversation() {
        ArrayList arrayList = (ArrayList) U3(1, -1L, true);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Conversation) arrayList.get(0);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final Conversation getLatestUserBoxConversation() {
        ArrayList arrayList = (ArrayList) U3(1, -1L, false);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Conversation) arrayList.get(0);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getUnReadStrangerBoxConversationList() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("getUnReadStrangerBoxConversationList");
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                String str = "select * from conversation_list where " + IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key + "=0 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key + "=1 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key + " > 0";
                if (getCommonUtil().l3()) {
                    str = str + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str, null);
                E3(iCursorRawQuery, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "gunreastr6boxcon3li", "java/lang/Exception", ProfileManager.VERSION);
                loge("getUnReadConversationList " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationBoxDao.getUnReadStrangerBoxConversationList()", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final int LJJJLZIJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        int i = 0;
        try {
            try {
                StringBuilder sb = new StringBuilder("select count(*) from conversation_list INNER JOIN conversation_setting AS setting ON conversation_list.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append("=setting.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" WHERE (setting.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.key);
                sb.append(" LIKE '%\"is_garbage_conv\":\"1\"%') and ((");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER;
                sb.append(dBConversationColumn.key);
                sb.append("=1 and ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                sb.append("=");
                sb.append(IMEnum.ConversationType.SINGLE_CHAT);
                String str = (sb.toString() + ")") + " or (" + dBConversationColumn.key + "=0 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key + "=1";
                if (getCommonUtil().l3()) {
                    str = str + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                iCursorRawQuery = getIMDBProxy().rawQuery((str + "))") + " AND " + IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key + ">0", null);
                if (iCursorRawQuery != null) {
                    iCursorRawQuery.moveToFirst();
                    i = iCursorRawQuery.getInt(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "getGarbageStrangerCount", "java/lang/Exception", ProfileManager.VERSION);
                loge("getGarbageStrangerCount " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationBoxDao.getGarbageStrangerCount()", jCurrentTimeMillis);
            return i;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0188 A[LOOP:0: B:50:0x0182->B:52:0x0188, LOOP_END] */
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long mayTrimStranger() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.dao.conversation.IMConversationBoxDao.mayTrimStranger():long");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int X3() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.dao.conversation.IMConversationBoxDao.X3():int");
    }

    public IMConversationBoxDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final void LJIIZILJ(Conversation conversation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_INBOX.key, Integer.valueOf(conversation.getInboxType()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb.append("=?");
            getIMDBProxy().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{conversation.getConversationId()});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "updateConversationInboxType", "java/lang/Exception", ProfileManager.VERSION);
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
        getReportManager().reportDBCost("IMConversationBoxDao.updateConversationInboxType(Conversation)", jCurrentTimeMillis);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean deleteAllStranger(int i) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logi("inbox:" + i);
        try {
            List<String> listV3 = V3(i, false);
            if (listV3 != null && !listV3.isEmpty()) {
                Iterator<String> it = listV3.iterator();
                while (it.hasNext()) {
                    deleteConversation(it.next());
                }
            }
            getReportManager().reportDBCost("IMConversationBoxDao.deleteAllStranger(Int)", jCurrentTimeMillis);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "delalstr6", "java/lang/Exception", ProfileManager.VERSION);
            loge("deleteAllStranger", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return false;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final Conversation getLatestStrangerConversation(int i) {
        Message lastMessage;
        String uuid;
        Conversation conversation = null;
        if (ImStrangeGarbageListAB.enable(this.imSdkContext)) {
            logi("getLatestStrangerConversationWithOutGarbage() start");
            for (Conversation conversation2 : getStrangerConversations(i, ImSdkMaxStrangerCountPerRefreshSettings.getValue(this.imSdkContext))) {
                if (conversation2 != null) {
                    ConversationSettingInfo settingInfo = conversation2.getSettingInfo();
                    if (conversation2.getLastMessage() != null && (settingInfo == null || !ProfileManager.VERSION.equals(settingInfo.getExt().get("is_garbage_conv")))) {
                        lastMessage = conversation2.getLastMessage();
                        conversation = conversation2;
                        break;
                    }
                }
            }
            lastMessage = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLatestStrangerConversationWithOutGarbage() converstaion: ");
            sb.append(conversation);
            sb.append(" lastConversation.getLastMessage():");
            if (lastMessage != null) {
                uuid = lastMessage.getUuid();
            } else {
                uuid = "null";
            }
            sb.append(uuid);
            logi(StringBuilderCache.release(sb));
            return conversation;
        }
        List<Conversation> strangerConversations = getStrangerConversations(i, 5);
        if (strangerConversations != null && !strangerConversations.isEmpty()) {
            for (Conversation conversation3 : strangerConversations) {
                if (conversation3 != null && conversation3.getLastMessage() != null) {
                    return conversation3;
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final StrangerBox getStrangerBox(int i) {
        Message lastMessage;
        String uuid;
        Conversation latestStrangerConversation = getLatestStrangerConversation(i);
        Conversation conversation = null;
        if (latestStrangerConversation == null) {
            loge("getStrangerBox, no conversation");
            return null;
        }
        if (ImSingleAidoubleSetting.LIZ(this.imSdkContext)) {
            ArrayList arrayList = (ArrayList) W3(i, ImSdkMaxStrangerCountPerRefreshSettings.getValue(this.imSdkContext), -1L, -1L, -1L, false, true);
            if (!arrayList.isEmpty()) {
                boolean zEnable = ImStrangeGarbageListAB.enable(this.imSdkContext);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Conversation conversation2 = (Conversation) it.next();
                    if (conversation2 != null && (lastMessage = conversation2.getLastMessage()) != null) {
                        if (zEnable) {
                            ConversationSettingInfo settingInfo = conversation2.getSettingInfo();
                            if (settingInfo == null || !ProfileManager.VERSION.equals(settingInfo.getExt().get("is_garbage_conv"))) {
                                lastMessage = conversation2.getLastMessage();
                            }
                        }
                        conversation = conversation2;
                        break;
                    }
                }
                lastMessage = null;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTopSortOrderStrangerConversation() converstaion: ");
                sb.append(conversation);
                sb.append(" lastConversation.getLastMessage():");
                if (lastMessage != null) {
                    uuid = lastMessage.getUuid();
                } else {
                    uuid = "null";
                }
                sb.append(uuid);
                logi(StringBuilderCache.release(sb));
            }
        }
        if (!isPigeon()) {
            return new StrangerBox(X3(), latestStrangerConversation, conversation, new ArrayList());
        }
        return new StrangerBox(X3(), latestStrangerConversation, conversation, getStrangerConversations(i, ImSdkMaxStrangerCountPerRefreshSettings.getValue(getSdkContext())));
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final void markStrangerRead(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logi("inbox:" + i);
        try {
            List<String> listV3 = V3(i, true);
            r3().deleteAll(listV3);
            s3().markLocalMsgRead(listV3);
            getIMDBProxy().execSQL("update conversation_list set " + IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key + "=0, " + IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX.key + "=" + IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_INDEX.key + ", " + IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V2.key + "=" + IMBaseConversationDao.DBConversationColumn.COLUMN_MAX_INDEX_V2.key + ", " + IMBaseConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.key + "=" + IMBaseConversationDao.DBConversationColumn.COLUMN_BADGE_COUNT.key + " where " + IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key + "=1 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_INBOX.key + "=" + i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "marstr6rea", "java/lang/Exception", ProfileManager.VERSION);
            loge("markStrangerRead", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
        getReportManager().reportDBCost("IMConversationBoxDao.markStrangerRead(Int)", jCurrentTimeMillis);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean transferStrangerConversation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transferStrangerConversation:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key, (Integer) 0);
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER_VERSION.key, (Integer) 0);
            if (getStrangerManager().getIMClient().getOptions().creatorChatOptExpVal != 0) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key, (Integer) 1);
            }
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                z = true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("result:");
            sb3.append(z);
            logi(StringBuilderCache.release(sb3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "tra3str6con3", "java/lang/Exception", ProfileManager.VERSION);
            loge("transferStrangerConversation ", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
        getReportManager().reportDBCost("IMConversationBoxDao.transferStrangerConversation(String)", jCurrentTimeMillis);
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getConsultBoxConversation(int i, long j) {
        return U3(i, j, true);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2) {
        return getStrangerConversations(i, i2, -1L);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getUserBoxConversation(int i, long j) {
        return U3(i, j, false);
    }

    public final List<String> V3(int i, boolean z) throws Throwable {
        ICursor iCursorRawQuery;
        ArrayList arrayList;
        ICursor iCursor = null;
        ArrayList arrayList2 = null;
        iCursor = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
                sb.append(dBConversationColumn.key);
                sb.append(" from conversation_list where ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=1 and ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_INBOX.key);
                sb.append("=");
                sb.append(i);
                String strX3 = IMBaseConversationDao.x3(sb.toString());
                if (getCommonUtil().m3()) {
                    strX3 = strX3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                if (z) {
                    strX3 = strX3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0";
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strX3, null);
                if (iCursorRawQuery != null) {
                    try {
                        try {
                            arrayList = new ArrayList();
                            try {
                                int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                                while (iCursorRawQuery.moveToNext()) {
                                    arrayList.add(iCursorRawQuery.getString(columnIndex));
                                }
                                arrayList2 = arrayList;
                            } catch (Exception e) {
                                e = e;
                                iCursor = iCursorRawQuery;
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "gstr6con3ids", "java/lang/Exception", ProfileManager.VERSION);
                                loge("getConversationIds " + e);
                                IMMonitor.LIZLLL(this.imSdkContext, e);
                                getIMDBHelper().close(iCursor);
                                return arrayList;
                            }
                        } catch (Throwable th) {
                            th = th;
                            getIMDBHelper().close(iCursorRawQuery);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        arrayList = null;
                    }
                }
                getIMDBHelper().close(iCursorRawQuery);
                return arrayList2;
            } catch (Exception e3) {
                e = e3;
                arrayList = null;
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = iCursor;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean addOrRemoveConversationFromFoldBox(String str, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addOrRemoveConversationFromFoldedBox:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key, Integer.valueOf(i));
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                z = true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("result:");
            sb3.append(z);
            logi(StringBuilderCache.release(sb3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "aorremcon3ffol1box", "java/lang/Exception", ProfileManager.VERSION);
            loge("addOrRemoveConversationFromFoldedBox", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
        getReportManager().reportDBCost("IMConversationBoxDao.addOrRemoveConversationFromFoldBox(String,Int)", jCurrentTimeMillis);
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerBoxNormalConversations(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logi("getStrangerBoxConversations, limit:" + i + ", timeStamp:" + j);
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select * from conversation_list where ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0 and ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
                sb.append("=1 and ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME;
                sb.append(dBConversationColumn.key);
                sb.append(">=");
                sb.append(j);
                String string = sb.toString();
                if (getCommonUtil().l3()) {
                    string = string + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                String str = string + " order by " + dBConversationColumn.key + " desc";
                if (i > 0) {
                    str = str + " limit " + i;
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str, null);
                if (iCursorRawQuery != null) {
                    E3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "gstr6boxnorcon16", "java/lang/Exception", ProfileManager.VERSION);
                loge("getStrangerConversations " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationBoxDao.getStrangerBoxNormalConversations(Int,Long)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean moveOutConversationFromStrangerBox(String str, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeConversationFromStrangerBox:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key, Integer.valueOf(i));
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                z = true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("result:");
            sb3.append(z);
            logi(StringBuilderCache.release(sb3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "movoucon3fstr6box", "java/lang/Exception", ProfileManager.VERSION);
            loge("moveOutConversationFromStrangerBox", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
        getReportManager().reportDBCost("IMConversationBoxDao.moveOutConversationFromStrangerBox(String,Int)", jCurrentTimeMillis);
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2, long j) {
        return getStrangerConversations(i, i2, j, -1L, false);
    }

    public final List U3(int i, long j, boolean z) {
        String str;
        logi("getLatestConversation");
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                String str2 = "select * from conversation_list where " + IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key + "=" + IMEnum.ConversationType.CONSULT_CHAT;
                if (z) {
                    str = str2 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_ROLE.key + "=" + IMEnum.ConversationRole.USER;
                } else {
                    str = str2 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_ROLE.key + "=" + IMEnum.ConversationRole.CUSTOMER_SERVICE;
                }
                if (getCommonUtil().l3()) {
                    str = str + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                if (j != -1) {
                    str = str + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + "<" + j;
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str + " order by " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + " desc limit " + i, null);
                if (iCursorRawQuery != null) {
                    E3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "gcon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("getStrangerConversations " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            return arrayList;
        } finally {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z) {
        return getStrangerConversations(i, i2, j, j2, z, -1L);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List LJIIJJI(int i, long j, long j2, long j3, boolean z) throws Throwable {
        ICursor iCursorRawQuery;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logi("inbox:0, limit:" + i + ", maxUpdateTime:" + j + ", minUpdateTime:" + j3 + ", minVersion:" + j2);
        ArrayList<Conversation> arrayList = new ArrayList<>();
        try {
            try {
                StringBuilder sb = new StringBuilder("SELECT conversation.* FROM conversation_list AS conversation LEFT JOIN conversation_setting AS setting ON conversation.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append("=setting.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" WHERE (setting.");
                IIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn = IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT;
                sb.append(dBConversationSettingColumn.key);
                sb.append(" NOT LIKE '%\"is_garbage_conv\":\"1\"%' OR setting.");
                sb.append(dBConversationSettingColumn.key);
                sb.append(" IS NULL) and ((");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER;
                sb.append(dBConversationColumn.key);
                sb.append("=1 and ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_INBOX.key);
                sb.append("=0 and ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                sb.append("=");
                sb.append(IMEnum.ConversationType.SINGLE_CHAT);
                String string = sb.toString();
                if (j2 > 0) {
                    try {
                        str = string + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER_VERSION.key + ">" + j2 + ")";
                    } catch (Exception e) {
                        e = e;
                        iCursorRawQuery = null;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "getPureStrangerConversations", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getStrangerConversations " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationBoxDao.getPureStrangerConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        iCursorRawQuery = null;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                } else {
                    try {
                        str = string + ")";
                    } catch (Exception e2) {
                        e = e2;
                        iCursorRawQuery = null;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "getPureStrangerConversations", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getStrangerConversations " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationBoxDao.getPureStrangerConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        iCursorRawQuery = null;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                }
                String str2 = str + " or (" + dBConversationColumn.key + "=0 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key + "=1";
                if (getCommonUtil().l3()) {
                    str2 = str2 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                String str3 = str2 + "))";
                if (j != -1) {
                    str3 = str3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + "<" + j;
                }
                if (j3 != -1) {
                    str3 = str3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + ">" + j3;
                }
                if (z) {
                    str3 = str3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0";
                }
                String str4 = str3 + " AND " + IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key + ">0";
                iCursorRawQuery = null;
                try {
                    iCursorRawQuery = getIMDBProxy().rawQuery(str4 + " order by " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + " desc limit " + i, null);
                    if (iCursorRawQuery != null) {
                        try {
                            try {
                                if (getCommonUtil().isStrangerSyncOptimization()) {
                                    E3(iCursorRawQuery, arrayList);
                                } else {
                                    while (iCursorRawQuery.moveToNext()) {
                                        arrayList.add(B3(iCursorRawQuery));
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "getPureStrangerConversations", "java/lang/Exception", ProfileManager.VERSION);
                                loge("getStrangerConversations " + e);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                IMMonitor.LIZLLL(this.imSdkContext, e);
                                getIMDBHelper().close(iCursorRawQuery);
                                getReportManager().reportDBCost("IMConversationBoxDao.getPureStrangerConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
                                return arrayList;
                            }
                        } catch (Exception e4) {
                            e = e4;
                        } catch (Throwable th3) {
                            th = th3;
                            getIMDBHelper().close(iCursorRawQuery);
                            throw th;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e6) {
            e = e6;
            iCursorRawQuery = null;
        } catch (Throwable th6) {
            th = th6;
            iCursorRawQuery = null;
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMConversationBoxDao.getPureStrangerConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List LLLILZ(int i, long j, long j2, long j3, boolean z) throws Throwable {
        ICursor iCursorRawQuery;
        String str;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logi("inbox:0, limit:" + i + ", maxUpdateTime:" + j + ", minUpdateTime:" + j3 + ", minVersion:" + j2);
        ArrayList<Conversation> arrayList = new ArrayList<>();
        try {
            try {
                StringBuilder sb = new StringBuilder("select * from conversation_list INNER JOIN conversation_setting AS setting ON conversation_list.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append("=setting.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" WHERE (setting.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.key);
                sb.append(" LIKE '%\"is_garbage_conv\":\"1\"%') and ((");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER;
                sb.append(dBConversationColumn.key);
                sb.append("=1 and ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_INBOX.key);
                sb.append("=0 and ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                sb.append("=");
                sb.append(IMEnum.ConversationType.SINGLE_CHAT);
                String string = sb.toString();
                if (j2 > 0) {
                    try {
                        str = string + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER_VERSION.key + ">" + j2 + ")";
                    } catch (Exception e) {
                        e = e;
                        iCursorRawQuery = null;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "getGarbageConversations", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getStrangerConversations " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationBoxDao.getGarbageConversations(Int,Int,Long,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        iCursorRawQuery = null;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                } else {
                    str = string + ")";
                }
                String str3 = str + " or (" + dBConversationColumn.key + "=0 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key + "=1";
                if (getCommonUtil().l3()) {
                    str3 = str3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                String str4 = str3 + "))";
                if (j != -1) {
                    str4 = str4 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + "<" + j;
                }
                if (j3 != -1) {
                    str4 = str4 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + ">" + j3;
                }
                if (z) {
                    str4 = str4 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0";
                }
                str2 = str4 + " AND " + IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key + ">0";
                iCursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(str2 + " order by " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + " desc limit " + i, null);
                if (iCursorRawQuery != null) {
                    try {
                        if (getCommonUtil().isStrangerSyncOptimization()) {
                            E3(iCursorRawQuery, arrayList);
                        } else {
                            while (iCursorRawQuery.moveToNext()) {
                                arrayList.add(B3(iCursorRawQuery));
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "getGarbageConversations", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getStrangerConversations " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationBoxDao.getGarbageConversations(Int,Int,Long,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
                        return arrayList;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            } catch (Throwable th3) {
                th = th3;
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            iCursorRawQuery = null;
        } catch (Throwable th4) {
            th = th4;
            iCursorRawQuery = null;
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMConversationBoxDao.getGarbageConversations(Int,Int,Long,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z, long j3) {
        return W3(i, i2, j, j2, j3, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.im.core.dependency.IIMSdkDBHelper] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.im.core.dependency.IIMSdkDBHelper] */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.bytedance.im.core.client.mi.AbstractMultiInstanceObject, com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao, com.bytedance.im.core.internal.db.dao.conversation.IMConversationBoxDao, com.bytedance.im.core.mi.MultiInstanceBaseForIMClient, com.bytedance.im.core.mi.MultiInstanceBaseObject] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v0, types: [long] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.StringBuilder] */
    public final List W3(int i, int i2, long j, long j2, long j3, boolean z, boolean z2) throws Throwable {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ?? sb = new StringBuilder("inbox:");
        sb.append(i);
        sb.append(", limit:");
        sb.append(i2);
        sb.append(", maxUpdateTime:");
        ?? RawQuery = j;
        sb.append(RawQuery);
        sb.append(", minUpdateTime:");
        sb.append(j3);
        sb.append(", minVersion:");
        sb.append(j2);
        logi(sb.toString());
        ArrayList arrayList = new ArrayList();
        try {
            try {
                StringBuilder sb2 = new StringBuilder("select * from conversation_list where ((");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER;
                try {
                    sb2.append(dBConversationColumn.key);
                    sb2.append("=1 and ");
                    sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_INBOX.key);
                    sb2.append("=");
                    sb2.append(i);
                    sb2.append(" and ");
                    sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                    sb2.append("=");
                    sb2.append(IMEnum.ConversationType.SINGLE_CHAT);
                    String string = sb2.toString();
                    if (j2 > 0) {
                        try {
                            str = string + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER_VERSION.key + ">" + j2 + ")";
                        } catch (Exception e) {
                            e = e;
                            RawQuery = 0;
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "gstr6con16", "java/lang/Exception", ProfileManager.VERSION);
                            loge("getStrangerConversations " + e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            IMMonitor.LIZLLL(this.imSdkContext, e);
                            getIMDBHelper().close(RawQuery);
                            getReportManager().reportDBCost("IMConversationBoxDao.getStrangerConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            RawQuery = 0;
                            getIMDBHelper().close(RawQuery);
                            throw th;
                        }
                    } else {
                        str = string + ")";
                    }
                    String str2 = str + " or (" + dBConversationColumn.key + "=0 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key + "=1";
                    if (getCommonUtil().l3()) {
                        str2 = str2 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                    }
                    String str3 = str2 + "))";
                    if (RawQuery != -1) {
                        str3 = str3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + "<" + RawQuery;
                    }
                    if (j3 != -1) {
                        str3 = str3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + ">" + j3;
                    }
                    if (z) {
                        str3 = str3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0";
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str3);
                    sb3.append(" AND ");
                    IMBaseConversationDao.DBConversationColumn dBConversationColumn2 = IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
                    sb3.append(dBConversationColumn2.key);
                    sb3.append(">0");
                    String string2 = sb3.toString();
                    String str4 = IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key;
                    if (z2) {
                        str4 = dBConversationColumn2.key;
                    }
                    RawQuery = 0;
                    RawQuery = 0;
                    try {
                        RawQuery = getIMDBProxy().rawQuery(string2 + " order by " + str4 + " desc limit " + i2, null);
                        if (RawQuery != 0) {
                            try {
                                try {
                                    if (getCommonUtil().isStrangerSyncOptimization()) {
                                        E3(RawQuery, arrayList);
                                    } else {
                                        while (RawQuery.moveToNext()) {
                                            arrayList.add(B3(RawQuery));
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc2", "gstr6con16", "java/lang/Exception", ProfileManager.VERSION);
                                    loge("getStrangerConversations " + e);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    IMMonitor.LIZLLL(this.imSdkContext, e);
                                    getIMDBHelper().close(RawQuery);
                                    getReportManager().reportDBCost("IMConversationBoxDao.getStrangerConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
                                    return arrayList;
                                }
                            } catch (Exception e3) {
                                e = e3;
                            } catch (Throwable th2) {
                                th = th2;
                                getIMDBHelper().close(RawQuery);
                                throw th;
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e5) {
                    e = e5;
                    RawQuery = 0;
                } catch (Throwable th4) {
                    th = th4;
                    RawQuery = 0;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e6) {
            e = e6;
            RawQuery = 0;
        } catch (Throwable th6) {
            th = th6;
            RawQuery = 0;
        }
        getIMDBHelper().close(RawQuery);
        getReportManager().reportDBCost("IMConversationBoxDao.getStrangerConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
        return arrayList;
    }
}

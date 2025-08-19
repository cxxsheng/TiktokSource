package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC582150Mle;
import android.content.ContentValues;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.IMShareMergeUpdateMsgFix;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMShareMergeListDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMInfoDBProxy;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMShareMergeListDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC582150Mle {
    @Override // X.InterfaceC582150Mle
    public final int LIZIZ() {
        SplitDbIMShareMergeListDao splitDbIMShareMergeListDaoV3 = v3();
        splitDbIMShareMergeListDaoV3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        ICursor iCursor = null;
        try {
            ICursor iCursorX3 = splitDbIMShareMergeListDaoV3.i3().x3("SELECT COUNT(*) FROM share_merge_msg", false, null);
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    i = iCursorX3.getInt(0);
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMShareMergeListDaoV3.i3().close(iCursor);
                splitDbIMShareMergeListDaoV3.getReportManager().reportDBCost("SplitDbIMShareMergeListDao.getShareMergeMsgCount()", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        splitDbIMShareMergeListDaoV3.i3().close(iCursor);
        splitDbIMShareMergeListDaoV3.getReportManager().reportDBCost("SplitDbIMShareMergeListDao.getShareMergeMsgCount()", jCurrentTimeMillis);
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareMergeListDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC582150Mle
    public final boolean insertOrUpdate(ShareMergeMsgDbModel model) {
        String json;
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        SplitDbIMShareMergeListDao splitDbIMShareMergeListDaoV3 = v3();
        splitDbIMShareMergeListDaoV3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_SERVER_ID.getKey(), Long.valueOf(model.getMsgId()));
        contentValues.put(SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_CONVERSATION_ID.getKey(), model.getCardConversationId());
        String key = SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_MSG_DATA.getKey();
        Message msg = model.getMsg();
        if (msg == null) {
            json = "";
        } else {
            msg.getContent();
            json = GsonProtectorUtils.toJson(GsonUtil.getGson(), msg);
        }
        contentValues.put(key, json);
        contentValues.put(SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_CREATED_TIME.getKey(), Long.valueOf(model.getCreateTime()));
        contentValues.put(SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_REQUEST_TIME.getKey(), Long.valueOf(model.getRequestTime()));
        if (splitDbIMShareMergeListDaoV3.i3().z3("share_merge_msg", contentValues, null) > 0) {
            z = true;
        } else {
            z = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertOrUpdate failed, ");
            sb.append(model);
            splitDbIMShareMergeListDaoV3.loge(StringBuilderCache.release(sb));
        }
        splitDbIMShareMergeListDaoV3.getReportManager().reportDBCost("SplitDbIMShareMergeListDao.insertOrUpdate(ShareMergeMsgDbModel)", jCurrentTimeMillis);
        return z;
    }

    @Override // X.InterfaceC582150Mle
    public final boolean updateMsg(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        SplitDbIMShareMergeListDao splitDbIMShareMergeListDaoV3 = v3();
        splitDbIMShareMergeListDaoV3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        String key = SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_MSG_DATA.getKey();
        message.getContent();
        contentValues.put(key, GsonProtectorUtils.toJson(GsonUtil.getGson(), message));
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_CONVERSATION_ID.getKey());
        sb2.append("=?");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" AND ");
        sb3.append(SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_SERVER_ID.getKey());
        sb3.append("=?");
        sb.append(StringBuilderCache.release(sb3));
        boolean z = false;
        int iUpdate = splitDbIMShareMergeListDaoV3.i3().update("share_merge_msg", contentValues, sb.toString(), new String[]{message.getConversationId(), String.valueOf(message.getMsgId())});
        IMShareMergeUpdateMsgFix iMShareMergeUpdateMsgFix = IMShareMergeUpdateMsgFix.LIZ;
        IMSdkContext context = splitDbIMShareMergeListDaoV3.imSdkContext;
        iMShareMergeUpdateMsgFix.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (iUpdate > ((Number) ABSettingsManager.LIZLLL(context, "im_fix_share_merge_update_msg_fix", -1, true)).intValue()) {
            z = true;
        }
        splitDbIMShareMergeListDaoV3.getReportManager().reportDBCost("SplitDbIMShareMergeListDao.updateMsg(Message)", jCurrentTimeMillis);
        return z;
    }

    @Override // X.InterfaceC582150Mle
    public final List<ShareMergeMsgDbModel> query(String conversationId, List<Long> msgServerIdList) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(msgServerIdList, "msgServerIdList");
        SplitDbIMShareMergeListDao splitDbIMShareMergeListDaoV3 = v3();
        splitDbIMShareMergeListDaoV3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("SELECT * FROM share_merge_msg");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_CONVERSATION_ID.getKey());
            sb2.append("='");
            sb2.append(conversationId);
            sb2.append('\'');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_SERVER_ID.getKey());
            sb3.append(" IN (");
            sb.append(StringBuilderCache.release(sb3));
            sb.append(splitDbIMShareMergeListDaoV3.getCommonUtil().LLLLIIL(msgServerIdList, Constants.ACCEPT_TIME_SEPARATOR_SP));
            sb.append(")");
            IMInfoDBProxy iMInfoDBProxyI3 = splitDbIMShareMergeListDaoV3.i3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMInfoDBProxyI3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMShareMergeListDaoV3.y3(iCursorX3, arrayList);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMShareMergeListDaoV3.i3().close(iCursor);
                splitDbIMShareMergeListDaoV3.getReportManager().reportDBCost("SplitDbIMShareMergeListDao.query(String,List)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMShareMergeListDaoV3.i3().close(iCursor);
        splitDbIMShareMergeListDaoV3.getReportManager().reportDBCost("SplitDbIMShareMergeListDao.query(String,List)", jCurrentTimeMillis);
        return arrayList;
    }
}

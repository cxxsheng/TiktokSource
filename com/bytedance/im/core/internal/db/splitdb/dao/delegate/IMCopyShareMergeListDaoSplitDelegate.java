package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC580950Mji;
import android.content.ContentValues;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.IMShareMergeUpdateMsgFix;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMCopyShareMergeListDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMInfoDBProxy;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMCopyShareMergeListDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC580950Mji {
    @Override // X.InterfaceC580950Mji
    public final int LIZIZ() {
        SplitDbIMCopyShareMergeListDao splitDbIMCopyShareMergeListDaoG3 = g3();
        splitDbIMCopyShareMergeListDaoG3.getClass();
        int i = 0;
        ICursor iCursor = null;
        try {
            ICursor iCursorX3 = splitDbIMCopyShareMergeListDaoG3.i3().x3("SELECT COUNT(*) FROM copy_share_merge_msg", false, null);
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    i = iCursorX3.getInt(0);
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                return i;
            } finally {
            }
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCopyShareMergeListDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC580950Mji
    public final boolean insertOrUpdate(ShareMergeMsgDbModel model) {
        String json;
        Intrinsics.checkNotNullParameter(model, "model");
        SplitDbIMCopyShareMergeListDao splitDbIMCopyShareMergeListDaoG3 = g3();
        splitDbIMCopyShareMergeListDaoG3.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.COLUMN_KEY.getKey(), splitDbIMCopyShareMergeListDaoG3.z3(model.LJFF, model.getMsgId()));
        contentValues.put(SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.COLUMN_ORIGIN_SERVER_ID.getKey(), Long.valueOf(model.LJFF));
        contentValues.put(SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.COLUMN_SERVER_ID.getKey(), Long.valueOf(model.getMsgId()));
        contentValues.put(SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.COLUMN_CONVERSATION_ID.getKey(), model.getCardConversationId());
        String key = SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.COLUMN_MSG_DATA.getKey();
        Message msg = model.getMsg();
        if (msg == null) {
            json = "";
        } else {
            msg.getContent();
            json = GsonProtectorUtils.toJson(GsonUtil.getGson(), msg);
        }
        contentValues.put(key, json);
        contentValues.put(SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.COLUMN_CREATED_TIME.getKey(), Long.valueOf(model.getCreateTime()));
        contentValues.put(SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.COLUMN_REQUEST_TIME.getKey(), Long.valueOf(model.getRequestTime()));
        if (splitDbIMCopyShareMergeListDaoG3.i3().z3("copy_share_merge_msg", contentValues, null) > 0) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share_merge_new insertOrUpdate failed, ");
        sb.append(model);
        splitDbIMCopyShareMergeListDaoG3.loge(StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.InterfaceC580950Mji
    public final boolean LJJJIL(Message message, long j) {
        Intrinsics.checkNotNullParameter(message, "message");
        SplitDbIMCopyShareMergeListDao splitDbIMCopyShareMergeListDaoG3 = g3();
        splitDbIMCopyShareMergeListDaoG3.getClass();
        ContentValues contentValues = new ContentValues();
        String key = SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.COLUMN_MSG_DATA.getKey();
        message.getContent();
        contentValues.put(key, GsonProtectorUtils.toJson(GsonUtil.getGson(), message));
        String strZ3 = splitDbIMCopyShareMergeListDaoG3.z3(j, message.getMsgId());
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.COLUMN_KEY.getKey());
        sb2.append("=?");
        sb.append(StringBuilderCache.release(sb2));
        int iUpdate = splitDbIMCopyShareMergeListDaoG3.i3().update("copy_share_merge_msg", contentValues, sb.toString(), new String[]{strZ3});
        IMShareMergeUpdateMsgFix iMShareMergeUpdateMsgFix = IMShareMergeUpdateMsgFix.LIZ;
        IMSdkContext context = splitDbIMCopyShareMergeListDaoG3.imSdkContext;
        iMShareMergeUpdateMsgFix.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (iUpdate > ((Number) ABSettingsManager.LIZLLL(context, "im_fix_share_merge_update_msg_fix", -1, true)).intValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC580950Mji
    public final List<ShareMergeMsgDbModel> LJ(long j, String conversationId, List<Long> msgServerIdList) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(msgServerIdList, "msgServerIdList");
        SplitDbIMCopyShareMergeListDao splitDbIMCopyShareMergeListDaoG3 = g3();
        splitDbIMCopyShareMergeListDaoG3.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(msgServerIdList, 10));
        Iterator<T> it = msgServerIdList.iterator();
        while (it.hasNext()) {
            arrayList2.add(splitDbIMCopyShareMergeListDaoG3.z3(j, ((Number) it.next()).longValue()));
        }
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM copy_share_merge_msg");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.COLUMN_KEY.getKey());
            sb2.append(" IN ('");
            sb.append(StringBuilderCache.release(sb2));
            sb.append(splitDbIMCopyShareMergeListDaoG3.getCommonUtil().LLLLIIL(arrayList2, "','"));
            sb.append("')");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("share_merge_new query sql size is ");
            sb3.append(arrayList2.size());
            splitDbIMCopyShareMergeListDaoG3.logi("IMCopyShareMergeListDaoSplit", StringBuilderCache.release(sb3));
            IMInfoDBProxy iMInfoDBProxyI3 = splitDbIMCopyShareMergeListDaoG3.i3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMInfoDBProxyI3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMCopyShareMergeListDaoG3.y3(iCursorX3, arrayList);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMCopyShareMergeListDaoG3.i3().close(iCursor);
                splitDbIMCopyShareMergeListDaoG3.logi("IMCopyShareMergeListDaoSplit", "share_merge_new result is " + arrayList.size());
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMCopyShareMergeListDaoG3.i3().close(iCursor);
        splitDbIMCopyShareMergeListDaoG3.logi("IMCopyShareMergeListDaoSplit", "share_merge_new result is " + arrayList.size());
        return arrayList;
    }
}

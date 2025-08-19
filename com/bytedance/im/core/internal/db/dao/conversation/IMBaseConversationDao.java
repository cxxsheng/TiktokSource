package com.bytedance.im.core.internal.db.dao.conversation;

import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.model.ConversationInitParam;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* loaded from: classes37.dex */
public class IMBaseConversationDao extends SingleDaoProvider {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x07da  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0801 A[PHI: r2
      0x0801: PHI (r2v1 boolean) = (r2v0 boolean), (r2v20 boolean) binds: [B:180:0x07fd, B:69:0x05c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0806 A[PHI: r2 r5
      0x0806: PHI (r2v2 boolean) = (r2v1 boolean), (r2v19 boolean) binds: [B:183:0x0802, B:72:0x05cd] A[DONT_GENERATE, DONT_INLINE]
      0x0806: PHI (r5v2 boolean) = (r5v1 boolean), (r5v31 boolean) binds: [B:183:0x0802, B:72:0x05cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x080b A[PHI: r2 r4 r5
      0x080b: PHI (r2v3 boolean) = (r2v2 boolean), (r2v18 boolean) binds: [B:186:0x0807, B:75:0x05d4] A[DONT_GENERATE, DONT_INLINE]
      0x080b: PHI (r4v2 boolean) = (r4v1 boolean), (r4v14 boolean) binds: [B:186:0x0807, B:75:0x05d4] A[DONT_GENERATE, DONT_INLINE]
      0x080b: PHI (r5v3 boolean) = (r5v2 boolean), (r5v30 boolean) binds: [B:186:0x0807, B:75:0x05d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0810 A[PHI: r2 r3 r4 r5
      0x0810: PHI (r2v4 boolean) = (r2v3 boolean), (r2v17 boolean) binds: [B:189:0x080c, B:78:0x05db] A[DONT_GENERATE, DONT_INLINE]
      0x0810: PHI (r3v1 boolean) = (r3v0 boolean), (r3v33 boolean) binds: [B:189:0x080c, B:78:0x05db] A[DONT_GENERATE, DONT_INLINE]
      0x0810: PHI (r4v3 boolean) = (r4v2 boolean), (r4v13 boolean) binds: [B:189:0x080c, B:78:0x05db] A[DONT_GENERATE, DONT_INLINE]
      0x0810: PHI (r5v4 boolean) = (r5v3 boolean), (r5v29 boolean) binds: [B:189:0x080c, B:78:0x05db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x091d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x05e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D3(com.bytedance.im.core.db.wrapper.ICursor r71, com.bytedance.im.core.db.model.IMConversationBuildParams r72, java.util.ArrayList<com.bytedance.im.core.model.Conversation> r73, com.bytedance.im.core.db.model.ConversationInitParam r74, boolean r75) {
        /*
            Method dump skipped, instructions count: 2361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao.D3(com.bytedance.im.core.db.wrapper.ICursor, com.bytedance.im.core.db.model.IMConversationBuildParams, java.util.ArrayList, com.bytedance.im.core.db.model.ConversationInitParam, boolean):void");
    }

    public final String J3() {
        return K3("");
    }

    public final String L3() {
        StringBuilder sb = new StringBuilder("SELECT ");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        for (DBConversationColumn dBConversationColumn : DBConversationColumn.values()) {
            sb2.setLength(0);
            sb2.append("conv");
            sb2.append(".");
            sb2.append(dBConversationColumn.key);
            arrayList.add(sb2.toString());
        }
        for (IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn : IIMConversationCoreDao.DBConversationCoreColumn.values()) {
            sb2.setLength(0);
            sb2.append("core");
            sb2.append(".");
            sb2.append(dBConversationCoreColumn.key);
            sb2.append(" AS ");
            String str = dBConversationCoreColumn.key;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("core");
            sb3.append("_");
            sb3.append(str);
            sb2.append(StringBuilderCache.release(sb3));
            arrayList.add(sb2.toString());
        }
        for (IIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn : IIMConversationSettingDao.DBConversationSettingColumn.values()) {
            sb2.setLength(0);
            sb2.append("setting");
            sb2.append(".");
            sb2.append(dBConversationSettingColumn.key);
            sb2.append(" AS ");
            String str2 = dBConversationSettingColumn.key;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("setting");
            sb4.append("_");
            sb4.append(str2);
            sb2.append(StringBuilderCache.release(sb4));
            arrayList.add(sb2.toString());
        }
        sb.append(TextUtils.join(", ", arrayList));
        sb.append(" FROM conversation_list conv LEFT JOIN conversation_core core ON conv.");
        DBConversationColumn dBConversationColumn2 = DBConversationColumn.COLUMN_ID;
        sb.append(dBConversationColumn2.key);
        sb.append(" = core.");
        sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        sb.append(" LEFT JOIN conversation_setting setting ON conv.");
        sb.append(dBConversationColumn2.key);
        sb.append(" = setting.");
        sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
        sb.append(" WHERE conv.");
        sb.append(DBConversationColumn.COLUMN_STRANGER.key);
        sb.append("=0 AND conv.");
        sb.append(DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
        sb.append("=0 AND conv.");
        sb.append(DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
        sb.append(" IN (");
        sb.append(IMEnum.ConversationType.SINGLE_CHAT);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(IMEnum.ConversationType.GROUP_CHAT);
        sb.append(")");
        if (getCommonUtil().l3()) {
            sb.append(" AND conv.");
            sb.append(DBConversationColumn.COLUMN_DELETED.key);
            sb.append("=0");
        }
        if (getFoldGroupBoxManager().g3()) {
            sb.append(" AND conv.");
            sb.append(DBConversationColumn.COLUMN_IS_FOLDED.key);
            sb.append("=0");
        }
        if (getIMClient().getOptions().enableNotDisplayConversation) {
            sb.append(" AND ");
            sb.append(H3("conv"));
        }
        sb.append(" AND conv.");
        sb.append(DBConversationColumn.COLUMN_SORT_ORDER.key);
        sb.append(">0");
        return sb.toString();
    }

    public IMBaseConversationDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final Conversation B3(ICursor iCursor) {
        return C3(iCursor, new IMConversationBuildParams(), null);
    }

    public final String H3(String str) {
        return I3(new int[]{2}, str, 0);
    }

    public static String x3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" and ");
        sb.append(DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
        sb.append(" in (");
        sb.append(IMEnum.ConversationType.SINGLE_CHAT);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(IMEnum.ConversationType.GROUP_CHAT);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public static void y3(StringBuilder sb) {
        sb.append(" and ");
        sb.append(DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
        sb.append(" in (");
        sb.append(IMEnum.ConversationType.SINGLE_CHAT);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(IMEnum.ConversationType.GROUP_CHAT);
        sb.append(")");
    }

    public final String K3(String str) {
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" ORDER BY ");
            sb.append(A3(DBConversationColumn.COLUMN_SORT_ORDER.key, str));
            sb.append(" DESC");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" ORDER BY ");
        sb2.append(A3(DBConversationColumn.COLUMN_SORT_ORDER.key, str));
        sb2.append(" DESC, ");
        sb2.append(A3(DBConversationColumn.COLUMN_UPDATE_TIME.key, str));
        sb2.append(" DESC");
        return StringBuilderCache.release(sb2);
    }

    public final String z3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" where ");
        sb.append(DBConversationColumn.COLUMN_STRANGER.key);
        sb.append("=");
        sb.append(0);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(" and ");
        sb2.append(DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
        sb2.append("=");
        sb2.append(0);
        String strX3 = x3(StringBuilderCache.release(sb2));
        if (getCommonUtil().l3()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strX3);
            sb3.append(" and ");
            sb3.append(DBConversationColumn.COLUMN_DELETED.key);
            sb3.append("=");
            sb3.append(0);
            strX3 = StringBuilderCache.release(sb3);
        }
        if (getFoldGroupBoxManager().g3()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strX3);
            sb4.append(" and ");
            sb4.append(DBConversationColumn.COLUMN_IS_FOLDED.key);
            sb4.append("=");
            sb4.append(0);
            strX3 = StringBuilderCache.release(sb4);
        }
        if (getIMClient().getOptions().enableNotDisplayConversation) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strX3);
            sb5.append(" AND ");
            sb5.append(H3(null));
            strX3 = StringBuilderCache.release(sb5);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(strX3);
        sb6.append(" AND ");
        sb6.append(DBConversationColumn.COLUMN_SORT_ORDER.key);
        sb6.append(">0");
        return StringBuilderCache.release(sb6);
    }

    public final void E3(ICursor iCursor, ArrayList<Conversation> arrayList) {
        D3(iCursor, new IMConversationBuildParams(), arrayList, null, false);
    }

    public final String A3(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(".");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final ContentValues G3(long j, Conversation conversation) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationColumn.COLUMN_ID.key, getCommonUtil().getSafeString(conversation.getConversationId()));
        contentValues.put(DBConversationColumn.COLUMN_SHORT_ID.key, Long.valueOf(conversation.getConversationShortId()));
        contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_INDEX.key, Long.valueOf(conversation.getLastMessageIndex()));
        contentValues.put(DBConversationColumn.COLUMN_UPDATE_TIME.key, Long.valueOf(conversation.getUpdatedTime()));
        contentValues.put(DBConversationColumn.COLUMN_UNREAD_COUNT.key, Long.valueOf(conversation.getUnreadCount()));
        contentValues.put(DBConversationColumn.COLUMN_COLUMN_TICKET.key, getCommonUtil().getSafeString(conversation.getTicket()));
        contentValues.put(DBConversationColumn.COLUMN_CONVERSATION_TYPE.key, Integer.valueOf(conversation.getConversationType()));
        contentValues.put(DBConversationColumn.COLUMN_CONVERSATION_ROLE.key, Integer.valueOf(conversation.getRole()));
        contentValues.put(DBConversationColumn.COLUMN_DRAFT_TIME.key, Long.valueOf(conversation.getDraftTime()));
        contentValues.put(DBConversationColumn.COLUMN_DRAFT_CONTENT.key, getCommonUtil().getSafeString(conversation.getDraftContent()));
        contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX.key, Long.valueOf(conversation.getMinIndex()));
        if (getIMClient().getOptions().serializeExtOpt) {
            contentValues.put(DBConversationColumn.COLUMN_LOCAL_INFO.key, getCommonUtil().getSafeString(conversation.getLocalExtStrOpt()));
        } else {
            contentValues.put(DBConversationColumn.COLUMN_LOCAL_INFO.key, getCommonUtil().getSafeString(conversation.getLocalExtStr()));
        }
        contentValues.put(DBConversationColumn.COLUMN_READ_INDEX.key, Long.valueOf(conversation.getReadIndex()));
        contentValues.put(DBConversationColumn.COLUMN_INBOX.key, Integer.valueOf(conversation.getInboxType()));
        contentValues.put(DBConversationColumn.COLUMN_IS_MEMBER.key, Integer.valueOf(conversation.isMember() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_HAS_MORE.key, Integer.valueOf(conversation.hasMore() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_MEMBER_COUNT.key, Integer.valueOf(conversation.getMemberCount()));
        contentValues.put(DBConversationColumn.COLUMN_STATUS.key, Integer.valueOf(conversation.getStatus()));
        contentValues.put(DBConversationColumn.COLUMN_PARTICIPANT.key, getCommonUtil().getSafeString(conversation.getMemberStr()));
        contentValues.put(DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key, getCommonUtil().getSafeString(conversation.getLastShowMessageUuid()));
        contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key, Long.valueOf(conversation.getLastMessageOrderIndex()));
        contentValues.put(DBConversationColumn.COLUMN_STRANGER.key, Integer.valueOf(conversation.isStranger() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_STRANGER_VERSION.key, Long.valueOf(conversation.getStrangerVersion()));
        contentValues.put(DBConversationColumn.COLUMN_SORT_ORDER.key, Long.valueOf(j));
        contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key, Long.valueOf(conversation.getUnreadDemoteTime()));
        contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX_V2.key, Long.valueOf(conversation.getMinIndexV2()));
        contentValues.put(DBConversationColumn.COLUMN_MAX_INDEX_V2.key, Long.valueOf(conversation.getMaxIndexV2()));
        contentValues.put(DBConversationColumn.COLUMN_READ_INDEX_V2.key, Long.valueOf(conversation.getReadIndexV2()));
        contentValues.put(DBConversationColumn.COLUMN_BADGE_COUNT.key, Integer.valueOf(conversation.getBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getReadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_IS_IN_BOX.key, (Integer) 0);
        contentValues.put(DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key, Integer.valueOf(conversation.isInStrangerBox() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_DELETED.key, Integer.valueOf(conversation.getDeleted()));
        contentValues.put(DBConversationColumn.COLUMN_DELETE_TIME.key, Long.valueOf(conversation.getDeleteTime()));
        contentValues.put(DBConversationColumn.COLUMN_LABEL_VERSION.key, Integer.valueOf(conversation.getLabelVersion()));
        contentValues.put(DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key, Long.valueOf(conversation.getBizUnreadCount()));
        contentValues.put(DBConversationColumn.COLUMN_IS_FOLDED.key, Integer.valueOf(conversation.isFolded() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_LABEL_LIST_STR.key, conversation.getLabelListStr());
        if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint()) {
            contentValues.put(DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.key, conversation.getLastHintMessageUuid());
        }
        contentValues.put(DBConversationColumn.COLUMN_ROOT_MSG_UUID.key, conversation.getRootMessageClientId());
        contentValues.put(DBConversationColumn.COLUMN_ROOT_MSG_ID.key, Long.valueOf(conversation.getRootMessageId()));
        contentValues.put(DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.key, Long.valueOf(conversation.getRootConversationShortId()));
        contentValues.put(DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantReadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantUnreadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT.key, Integer.valueOf(conversation.getThreadImportantBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getThreadImportantReadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key, Integer.valueOf(conversation.getThreadImportantUnreadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT.key, Integer.valueOf(conversation.getThreadMessageCount()));
        contentValues.put(DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS.key, Integer.valueOf(conversation.getThreadSubscribeStatus()));
        return contentValues;
    }

    public final void M3(ICursor iCursor, ArrayList<Conversation> arrayList, ConversationInitParam conversationInitParam) {
        D3(iCursor, new IMConversationBuildParams(), arrayList, conversationInitParam, enableKVSplit());
    }

    public final String I3(int[] iArr, String str, Integer num) {
        String string;
        String strRelease = DBConversationColumn.COLUMN_STATUS.key;
        if (str != null && !str.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".");
            sb.append(strRelease);
            strRelease = StringBuilderCache.release(sb);
        }
        if (num != null) {
            string = num.toString();
        } else {
            string = "?";
        }
        int i = 0;
        for (int i2 : iArr) {
            i |= i2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("(");
        sb2.append(strRelease);
        sb2.append(" & ");
        sb2.append(i);
        sb2.append(")=");
        sb2.append(string);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.Conversation C3(com.bytedance.im.core.db.wrapper.ICursor r20, com.bytedance.im.core.db.model.IMConversationBuildParams r21, com.bytedance.im.core.db.model.Consumer<com.bytedance.im.core.model.Conversation> r22) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao.C3(com.bytedance.im.core.db.wrapper.ICursor, com.bytedance.im.core.db.model.IMConversationBuildParams, com.bytedance.im.core.db.model.Consumer):com.bytedance.im.core.model.Conversation");
    }

    public enum DBConversationColumn implements MarkDb {
        COLUMN_ID("conversation_id", "TEXT PRIMARY KEY"),
        COLUMN_SHORT_ID("short_id", "BIGINT"),
        COLUMN_CONVERSATION_TYPE("type", "INTEGER"),
        COLUMN_CONVERSATION_ROLE("role", "INTEGER"),
        COLUMN_LAST_MSG_INDEX("last_msg_index", "BIGINT"),
        COLUMN_UPDATE_TIME("updated_time", "INTEGER"),
        COLUMN_UNREAD_COUNT("unread_count", "INTEGER"),
        COLUMN_READ_INDEX("read_index", "BIGINT"),
        COLUMN_INBOX("inbox", "INTEGER"),
        COLUMN_MIN_INDEX("min_index", "BIGINT"),
        COLUMN_DRAFT_TIME("drafted_time", "INTEGER"),
        COLUMN_COLUMN_TICKET("ticket", "TEXT"),
        COLUMN_DRAFT_CONTENT("draft_content", "TEXT"),
        COLUMN_LOCAL_INFO("local_info", "TEXT"),
        COLUMN_IS_MEMBER("is_member", "INTEGER"),
        COLUMN_HAS_MORE("has_more", "INTEGER"),
        COLUMN_MEMBER_COUNT("member_count", "INTEGER"),
        COLUMN_STATUS("status", "INTEGER"),
        COLUMN_PARTICIPANT("participant", "TEXT"),
        COLUMN_LAST_SHOW_MSG_UUID("last_show_msg_uuid", "TEXT"),
        COLUMN_LAST_MSG_ORDER_INDEX("last_msg_order_index", "BIGINT"),
        COLUMN_STRANGER("stranger", "INTEGER default 0"),
        COLUMN_SORT_ORDER("sort_order", "INTEGER"),
        COLUMN_MIN_INDEX_V2("min_index_v2", "BIGINT"),
        COLUMN_MAX_INDEX_V2("max_index_v2", "BIGINT"),
        COLUMN_READ_INDEX_V2("read_index_v2", "BIGINT"),
        COLUMN_BADGE_COUNT("badge_count", "INTEGER"),
        COLUMN_READ_BADGE_COUNT("read_badge_count", "INTEGER"),
        COLUMN_IS_IN_BOX("is_in_box", "INTEGER DEFAULT 0"),
        COLUMN_STRANGER_VERSION("stranger_version", "BIGINT DEFAULT 0"),
        COLUMN_IS_IN_STRANGER_BOX("is_in_stranger_box", "INTEGER DEFAULT 0"),
        COLUMN_DELETED("deleted", "INTEGER DEFAULT 0"),
        COLUMN_DELETE_TIME("delete_time", "INTEGER DEFAULT 0"),
        COLUMN_LAST_MSG_CREATE_TIME("last_msg_create_time", "INTEGER DEFAULT 0"),
        COLUMN_UNREAD_DOWNGRADE("unread_downgrade", "INTEGER default -1"),
        COLUMN_LABEL_VERSION("label_version", "INTEGER default 0"),
        COLUMN_IS_FOLDED("is_folded", "INTEGER DEFAULT 0"),
        COLUMN_LABEL_LIST_STR("label_str_list", "TEXT"),
        COLUMN_LAST_HINT_MSG_UUID("last_hint_msg_uuid", "TEXT DEFAULT NULL"),
        COLUMN_BIZ_UNREAD_COUNT("biz_unread_count", "INTEGER default 0"),
        COLUMN_ROOT_MSG_UUID("root_msg_uuid", "TEXT"),
        COLUMN_ROOT_MSG_ID("root_msg_id", "BIGINT DEFAULT 0"),
        COLUMN_ROOT_CONV_SHORT_ID("root_conv_short_id", "BIGINT DEFAULT 0"),
        COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT("total_thread_important_badge_count", "INTEGER DEFAULT 0"),
        COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT("total_thread_important_read_badge_count", "INTEGER DEFAULT 0"),
        COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT("total_thread_important_unread_badge_count", "INTEGER DEFAULT 0"),
        COLUMN_THREAD_IMPORTANT_BADGE_COUNT("thread_important_badge_count", "INTEGER DEFAULT 0"),
        COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT("thread_important_read_badge_count", "INTEGER DEFAULT 0"),
        COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT("thread_important_unread_badge_count", "INTEGER DEFAULT 0"),
        COLUMN_THREAD_MESSAGE_COUNT("thread_msg_count", "INTEGER DEFAULT 0"),
        COLUMN_THREAD_SUBSCRIBE_STATUS("subscribe_status", "INTEGER DEFAULT 0");

        public final String key;
        public final String type;

        DBConversationColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }

    public final void F3(Conversation conversation, ICursor iCursor, int i, int i2) {
        long cursorLongValue;
        String string;
        String conversationId = conversation.getConversationId();
        SPUtils sPUtils = getSPUtils();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conv_draft_content_");
        sb.append(conversationId);
        if (sPUtils.a.contains(sPUtils.f4(StringBuilderCache.release(sb)))) {
            SPUtils sPUtils2 = getSPUtils();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("conv_draft_time_");
            sb2.append(conversationId);
            cursorLongValue = ((Long) sPUtils2.P3(StringBuilderCache.release(sb2), 0L)).longValue();
            SPUtils sPUtils3 = getSPUtils();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("conv_draft_content_");
            sb3.append(conversationId);
            string = (String) sPUtils3.P3(StringBuilderCache.release(sb3), "");
        } else {
            if (i < 0) {
                i = iCursor.getColumnIndex(DBConversationColumn.COLUMN_DRAFT_TIME.key);
            }
            cursorLongValue = getCommonUtil().getCursorLongValue(iCursor, i, DBConversationColumn.COLUMN_DRAFT_TIME.key);
            if (i2 < 0) {
                i2 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_DRAFT_CONTENT.key);
            }
            string = iCursor.getString(i2);
        }
        conversation.setDraftTime(cursorLongValue);
        conversation.setDraftContent(string);
    }
}

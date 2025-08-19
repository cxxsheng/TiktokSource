package com.bytedance.im.core.internal.db.conversation;

import android.text.TextUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.model.ConversationInitParam;
import com.bytedance.im.core.db.model.ConversationLoadMetrics;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.ConversationCoreInfoQueryResult;
import com.bytedance.im.core.dependency.dao.ConversationSettingInfoQueryResult;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.db.dao.conversation.ConversationCoreDaoUtils;
import com.bytedance.im.core.internal.db.dao.conversation.ConversationListKvQuery;
import com.bytedance.im.core.internal.db.dao.conversation.ConversationSettingDaoUtils;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.internal.db.dao.conversation.QueryConversationListParam;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BuildConvListWithFullJoinUtil extends SingleDaoProvider {

    public static final class ColumnIndicesHolder {
        public int LIZ = -1;
        public int LIZIZ = -1;
        public int LIZJ = -1;
        public int LIZLLL = -1;
        public int LJ = -1;
        public int LJFF = -1;
        public int LJI = -1;
        public int LJII = -1;
        public int LJIIIIZZ = -1;
        public int LJIIIZ = -1;
        public int LJIIJ = -1;
        public int LJIIJJI = -1;
        public int LJIIL = -1;
        public int LJIILIIL = -1;
        public int LJIILJJIL = -1;
        public int LJIILL = -1;
        public int LJIILLIIL = -1;
        public int LJIIZILJ = -1;
        public int LJIJ = -1;
        public int LJIJI = -1;
        public int LJIJJ = -1;
        public int LJIJJLI = -1;
        public int LJIL = -1;
        public int LJJ = -1;
        public int LJJI = -1;
        public int LJJIFFI = -1;
        public int LJJII = -1;
        public int LJJIII = -1;
        public int LJJIIJ = -1;
        public int LJJIIJZLJL = -1;
        public int LJJIIZ = -1;
        public int LJJIIZI = -1;
        public int LJJIJ = -1;
        public int LJJIJIIJI = -1;
        public int LJJIJIIJIL = -1;
        public int LJJIJIL = -1;
        public int LJJIJL = -1;
        public int LJJIJLIJ = -1;
        public int LJJIL = -1;
        public int LJJIZ = -1;
        public int LJJJ = -1;
        public int LJJJI = -1;
        public int LJJJIL = -1;
        public int LJJJJ = -1;
        public int LJJJJI = -1;
        public int LJJJJIZL = -1;
        public int LJJJJJ = -1;
        public int LJJJJJL = -1;
        public int LJJJJL = -1;
        public int LJJJJLI = -1;
        public int LJJJJLL = -1;
        public int LJJJJZ = -1;
        public int LJJJJZI = -1;
        public int LJJJLIIL = -1;
        public int LJJJLL = -1;
        public int LJJJLZIJ = -1;
        public int LJJJZ = -1;
        public int LJJL = -1;
        public int LJJLI = -1;
        public int LJJLIIIIJ = -1;
        public int LJJLIIIJ = -1;
        public int LJJLIIIJILLIZJL = -1;
        public int LJJLIIIJJI = -1;
        public int LJJLIIIJJIZ = -1;
        public int LJJLIIIJL = -1;
        public int LJJLIIIJLJLI = -1;
        public int LJJLIIIJLLLLLLLZ = -1;
        public int LJJLIIJ = -1;
        public int LJJLIL = -1;
        public int LJJLJ = -1;
        public int LJJLJLI = -1;
    }

    public final void x3(ICursor iCursor, IMConversationBuildParams buildParams, List<Conversation> convList, ConversationInitParam conversationInitParam, boolean z) {
        Map<String, List<Long>> memberIdMap;
        Map<String, List<Message>> mapLLILZ;
        long cursorLongValue;
        Intrinsics.checkNotNullParameter(buildParams, "buildParams");
        Intrinsics.checkNotNullParameter(convList, "convList");
        if (iCursor == null) {
            return;
        }
        ConversationLoadMetrics metrics = conversationInitParam != null ? conversationInitParam.getMetrics() : null;
        if (metrics != null) {
            metrics.begin("build_list_cost");
        }
        ColumnIndicesHolder columnIndicesHolder = new ColumnIndicesHolder();
        columnIndicesHolder.LIZ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        columnIndicesHolder.LIZIZ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_SHORT_ID.key);
        columnIndicesHolder.LIZJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key);
        columnIndicesHolder.LIZLLL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key);
        columnIndicesHolder.LJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_COLUMN_TICKET.key);
        columnIndicesHolder.LJFF = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
        columnIndicesHolder.LJI = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_ROLE.key);
        columnIndicesHolder.LJII = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_DRAFT_TIME.key);
        columnIndicesHolder.LJIIIIZZ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_DRAFT_CONTENT.key);
        columnIndicesHolder.LJIIIZ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX.key);
        columnIndicesHolder.LJIIJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.key);
        columnIndicesHolder.LJIIJJI = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX.key);
        columnIndicesHolder.LJIIL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_INDEX.key);
        columnIndicesHolder.LJIILIIL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_INBOX.key);
        columnIndicesHolder.LJIILJJIL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.key);
        columnIndicesHolder.LJIILL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_HAS_MORE.key);
        columnIndicesHolder.LJIILLIIL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_MEMBER_COUNT.key);
        columnIndicesHolder.LJIIZILJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_STATUS.key);
        columnIndicesHolder.LJIJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_PARTICIPANT.key);
        columnIndicesHolder.LJIJI = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key);
        columnIndicesHolder.LJIJJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key);
        columnIndicesHolder.LJIJJLI = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key);
        columnIndicesHolder.LJIL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
        columnIndicesHolder.LJJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER_VERSION.key);
        columnIndicesHolder.LJJI = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key);
        columnIndicesHolder.LJJIFFI = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V2.key);
        columnIndicesHolder.LJJII = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_MAX_INDEX_V2.key);
        columnIndicesHolder.LJJIII = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V2.key);
        columnIndicesHolder.LJJIIJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_BADGE_COUNT.key);
        columnIndicesHolder.LJJIIJZLJL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.key);
        iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_BOX.key);
        columnIndicesHolder.LJJIIZ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
        columnIndicesHolder.LJJIIZI = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
        columnIndicesHolder.LJJIJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETE_TIME.key);
        columnIndicesHolder.LJJIJIIJI = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_VERSION.key);
        columnIndicesHolder.LJJIJIIJIL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key);
        columnIndicesHolder.LJJIJIL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
        columnIndicesHolder.LJJIJL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.key);
        columnIndicesHolder.LJJIJLIJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key);
        columnIndicesHolder.LJJIL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_UUID.key);
        columnIndicesHolder.LJJIZ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_ID.key);
        columnIndicesHolder.LJJJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.key);
        columnIndicesHolder.LJJJI = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT.key);
        columnIndicesHolder.LJJJIL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.key);
        columnIndicesHolder.LJJJJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key);
        columnIndicesHolder.LJJJJI = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT.key);
        columnIndicesHolder.LJJJJIZL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT.key);
        columnIndicesHolder.LJJJJJ = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key);
        columnIndicesHolder.LJJJJJL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT.key);
        columnIndicesHolder.LJJJJL = iCursor.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS.key);
        String key = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key;
        Intrinsics.checkNotNullExpressionValue(key, "key");
        columnIndicesHolder.LJJJJLI = iCursor.getColumnIndex(y3("core", key));
        String key2 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.key;
        Intrinsics.checkNotNullExpressionValue(key2, "key");
        columnIndicesHolder.LJJJJLL = iCursor.getColumnIndex(y3("core", key2));
        String key3 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key;
        Intrinsics.checkNotNullExpressionValue(key3, "key");
        columnIndicesHolder.LJJJJZ = iCursor.getColumnIndex(y3("core", key3));
        String key4 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key;
        Intrinsics.checkNotNullExpressionValue(key4, "key");
        columnIndicesHolder.LJJJJZI = iCursor.getColumnIndex(y3("core", key4));
        String key5 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.key;
        Intrinsics.checkNotNullExpressionValue(key5, "key");
        columnIndicesHolder.LJJJLIIL = iCursor.getColumnIndex(y3("core", key5));
        String key6 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.key;
        Intrinsics.checkNotNullExpressionValue(key6, "key");
        columnIndicesHolder.LJJJLL = iCursor.getColumnIndex(y3("core", key6));
        String key7 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key;
        Intrinsics.checkNotNullExpressionValue(key7, "key");
        columnIndicesHolder.LJJJLZIJ = iCursor.getColumnIndex(y3("core", key7));
        String key8 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.key;
        Intrinsics.checkNotNullExpressionValue(key8, "key");
        columnIndicesHolder.LJJJZ = iCursor.getColumnIndex(y3("core", key8));
        String key9 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.key;
        Intrinsics.checkNotNullExpressionValue(key9, "key");
        columnIndicesHolder.LJJL = iCursor.getColumnIndex(y3("core", key9));
        String key10 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.key;
        Intrinsics.checkNotNullExpressionValue(key10, "key");
        columnIndicesHolder.LJJLI = iCursor.getColumnIndex(y3("core", key10));
        String key11 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.key;
        Intrinsics.checkNotNullExpressionValue(key11, "key");
        columnIndicesHolder.LJJLIIIIJ = iCursor.getColumnIndex(y3("core", key11));
        String key12 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key;
        Intrinsics.checkNotNullExpressionValue(key12, "key");
        columnIndicesHolder.LJJLIIIJ = iCursor.getColumnIndex(y3("core", key12));
        String key13 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key;
        Intrinsics.checkNotNullExpressionValue(key13, "key");
        columnIndicesHolder.LJJLIIIJILLIZJL = iCursor.getColumnIndex(y3("core", key13));
        String key14 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.key;
        Intrinsics.checkNotNullExpressionValue(key14, "key");
        columnIndicesHolder.LJJLIIIJJI = iCursor.getColumnIndex(y3("core", key14));
        String key15 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.key;
        Intrinsics.checkNotNullExpressionValue(key15, "key");
        columnIndicesHolder.LJJLIIIJJIZ = iCursor.getColumnIndex(y3("core", key15));
        String key16 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.key;
        Intrinsics.checkNotNullExpressionValue(key16, "key");
        columnIndicesHolder.LJJLIIIJL = iCursor.getColumnIndex(y3("core", key16));
        String key17 = IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key;
        Intrinsics.checkNotNullExpressionValue(key17, "key");
        columnIndicesHolder.LJJLIIIJLJLI = iCursor.getColumnIndex(y3("setting", key17));
        String key18 = IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_VERSION.key;
        Intrinsics.checkNotNullExpressionValue(key18, "key");
        columnIndicesHolder.LJJLIIIJLLLLLLLZ = iCursor.getColumnIndex(y3("setting", key18));
        String key19 = IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_STICK_TOP.key;
        Intrinsics.checkNotNullExpressionValue(key19, "key");
        columnIndicesHolder.LJJLIIJ = iCursor.getColumnIndex(y3("setting", key19));
        String key20 = IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key;
        Intrinsics.checkNotNullExpressionValue(key20, "key");
        columnIndicesHolder.LJJLIL = iCursor.getColumnIndex(y3("setting", key20));
        String key21 = IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.key;
        Intrinsics.checkNotNullExpressionValue(key21, "key");
        columnIndicesHolder.LJJLJ = iCursor.getColumnIndex(y3("setting", key21));
        String key22 = IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_FAVORITE.key;
        Intrinsics.checkNotNullExpressionValue(key22, "key");
        columnIndicesHolder.LJJLJLI = iCursor.getColumnIndex(y3("setting", key22));
        final BuildConvListParams buildConvListParams = new BuildConvListParams();
        buildConvListParams.LIZIZ = buildParams;
        buildConvListParams.LIZJ = metrics;
        buildConvListParams.LIZLLL = convList;
        buildConvListParams.LIZ = z;
        while (iCursor.moveToNext()) {
            Conversation conversation = new Conversation(getModuleDepend());
            String string = iCursor.getString(columnIndicesHolder.LIZ);
            String str = "";
            if (string == null) {
                string = "";
            }
            ((ArrayList) buildConvListParams.LJ).add(string);
            conversation.setConversationId(string);
            conversation.setConversationShortId(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LIZIZ, IMBaseConversationDao.DBConversationColumn.COLUMN_SHORT_ID.key));
            conversation.setUpdatedTime(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LIZJ, IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key));
            conversation.setUnreadCount(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LIZLLL, IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key));
            conversation.setTicket(iCursor.getString(columnIndicesHolder.LJ));
            conversation.setConversationType(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJFF, IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key));
            conversation.setRole(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJI, IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_ROLE.key));
            int i = columnIndicesHolder.LJII;
            int i2 = columnIndicesHolder.LJIIIIZZ;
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
                Object objP3 = sPUtils2.P3(StringBuilderCache.release(sb2), 0L);
                Intrinsics.checkNotNullExpressionValue(objP3, "getValue(...)");
                cursorLongValue = ((Number) objP3).longValue();
                SPUtils sPUtils3 = getSPUtils();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("conv_draft_content_");
                sb3.append(conversationId);
                Object objP32 = sPUtils3.P3(StringBuilderCache.release(sb3), "");
                Intrinsics.checkNotNullExpressionValue(objP32, "getValue(...)");
                str = (String) objP32;
            } else {
                cursorLongValue = getCommonUtil().getCursorLongValue(iCursor, i, IMBaseConversationDao.DBConversationColumn.COLUMN_DRAFT_TIME.key);
                String string2 = iCursor.getString(i2);
                if (string2 != null) {
                    str = string2;
                }
            }
            conversation.setDraftTime(cursorLongValue);
            conversation.setDraftContent(str);
            conversation.setMinIndex(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJIIIZ, IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX.key));
            conversation.setLocalExtStrOpt(iCursor.getString(columnIndicesHolder.LJIIJ));
            conversation.setReadIndex(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJIIJJI, IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX.key));
            conversation.setLastMessageIndex(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJIIL, IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_INDEX.key));
            conversation.setInboxType(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJIILIIL, IMBaseConversationDao.DBConversationColumn.COLUMN_INBOX.key));
            conversation.setIsMember(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJIILJJIL, IMBaseConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.key) == 1);
            conversation.setHasMore(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJIILL, IMBaseConversationDao.DBConversationColumn.COLUMN_HAS_MORE.key) == 1);
            conversation.setMemberCount(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJIILLIIL, IMBaseConversationDao.DBConversationColumn.COLUMN_MEMBER_COUNT.key));
            conversation.setStatus(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJIIZILJ, IMBaseConversationDao.DBConversationColumn.COLUMN_STATUS.key));
            conversation.setMemberStr(iCursor.getString(columnIndicesHolder.LJIJ));
            conversation.setLastShowMessageUuid(iCursor.getString(columnIndicesHolder.LJIJI));
            conversation.setOrderTimestamp(iCursor.getLong(columnIndicesHolder.LJIJJ));
            conversation.setLastMessageOrderIndex(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJIJJLI, IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key));
            conversation.setStranger(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJIL, IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key) == 1);
            conversation.setStrangerVersion(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJJ, IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER_VERSION.key));
            conversation.setMinIndexV2(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJJIFFI, IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V2.key));
            conversation.setMaxIndexV2(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJJII, IMBaseConversationDao.DBConversationColumn.COLUMN_MAX_INDEX_V2.key));
            conversation.setReadIndexV2(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJJIII, IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V2.key));
            conversation.setBadgeCount(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJIIJ, IMBaseConversationDao.DBConversationColumn.COLUMN_BADGE_COUNT.key));
            conversation.setReadBadgeCount(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJIIJZLJL, IMBaseConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.key));
            conversation.setInStrangerBox(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJIIZ, IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key) == 1);
            conversation.setDeleted(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJIIZI, IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key));
            conversation.setDeleteTime(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJJIJ, IMBaseConversationDao.DBConversationColumn.COLUMN_DELETE_TIME.key));
            conversation.setLabelVersion(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJIJIIJI, IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_VERSION.key));
            conversation.setFolded(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJIJIIJIL, IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key) == 1);
            conversation.setLabelListStr(iCursor.getString(columnIndicesHolder.LJJIJIL));
            if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint()) {
                conversation.setLastHintMessageUuid(iCursor.getString(columnIndicesHolder.LJJIJL));
            }
            conversation.setBizUnreadCount(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJJIJLIJ, IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key));
            conversation.setRootMessageClientId(iCursor.getString(columnIndicesHolder.LJJIL));
            conversation.setRootMessageId(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJJIZ, IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_ID.key));
            conversation.setRootConversationShortId(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJJJ, IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.key));
            conversation.setTotalThreadImportantBadgeCount(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJJI, IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT.key));
            conversation.setTotalThreadImportantReadBadgeCount(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJJIL, IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.key));
            conversation.setTotalThreadImportantUnreadBadgeCount(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJJJ, IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key));
            conversation.setThreadImportantBadgeCount(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJJJI, IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT.key));
            conversation.setThreadImportantReadBadgeCount(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJJJIZL, IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT.key));
            conversation.setThreadImportantUnreadBadgeCount(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJJJJ, IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key));
            conversation.setThreadMessageCount(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJJJJL, IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT.key));
            conversation.setThreadSubscribeStatus(getCommonUtil().getCursorIntValue(iCursor, columnIndicesHolder.LJJJJL, IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS.key));
            if (!TextUtils.isEmpty(conversation.getLastShowMessageUuid())) {
                Set<String> set = buildConvListParams.LJII;
                String lastShowMessageUuid = conversation.getLastShowMessageUuid();
                Intrinsics.checkNotNullExpressionValue(lastShowMessageUuid, "getLastShowMessageUuid(...)");
                set.add(lastShowMessageUuid);
            }
            if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint() && !TextUtils.isEmpty(conversation.getLastHintMessageUuid())) {
                Set<String> set2 = buildConvListParams.LJIIIIZZ;
                String lastHintMessageUuid = conversation.getLastHintMessageUuid();
                Intrinsics.checkNotNullExpressionValue(lastHintMessageUuid, "getLastHintMessageUuid(...)");
                set2.add(lastHintMessageUuid);
            }
            conversation.setSortOrder(getCommonUtil().getCursorLongValue(iCursor, columnIndicesHolder.LJJI, IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key));
            if (conversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
                ((ArrayList) buildConvListParams.LJIIIZ).add(string);
            } else {
                ((ArrayList) buildConvListParams.LJIIJ).add(string);
            }
            buildConvListParams.LJIIJJI.put(string, Long.valueOf(conversation.getReadIndex()));
            buildConvListParams.LIZLLL.add(conversation);
            String string3 = iCursor.getString(columnIndicesHolder.LJJJJLI);
            if (string3 != null) {
                ConversationCoreInfo conversationCoreInfo = new ConversationCoreInfo();
                conversationCoreInfo.setConversationId(string3);
                conversationCoreInfo.setVersion(iCursor.getLong(columnIndicesHolder.LJJJJLL));
                conversationCoreInfo.setName(iCursor.getString(columnIndicesHolder.LJJJJZ));
                conversationCoreInfo.setIcon(iCursor.getString(columnIndicesHolder.LJJJJZI));
                conversationCoreInfo.setDesc(iCursor.getString(columnIndicesHolder.LJJJLIIL));
                conversationCoreInfo.setNotice(iCursor.getString(columnIndicesHolder.LJJJLL));
                conversationCoreInfo.setOwner(iCursor.getLong(columnIndicesHolder.LJJJLZIJ));
                conversationCoreInfo.setSecOwner(iCursor.getString(columnIndicesHolder.LJJJZ));
                conversationCoreInfo.setSilent(iCursor.getInt(columnIndicesHolder.LJJL));
                conversationCoreInfo.setSilentNormalOnly(iCursor.getInt(columnIndicesHolder.LJJLI));
                conversationCoreInfo.setMode(iCursor.getInt(columnIndicesHolder.LJJLIIIIJ));
                if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().S3(string3)) {
                    List<String> list = buildConvListParams.LJFF;
                    String conversationId2 = conversationCoreInfo.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                    ((ArrayList) list).add(conversationId2);
                    buildConvListParams.LJIILJJIL.put(string3, iCursor.getString(columnIndicesHolder.LJJLIIIJ));
                } else {
                    conversationCoreInfo.setExtStrOpt(iCursor.getString(columnIndicesHolder.LJJLIIIJ));
                    ((ArrayList) buildConvListParams.LJIILIIL).add(conversationCoreInfo);
                }
                conversationCoreInfo.setCreatorUid(iCursor.getLong(columnIndicesHolder.LJJLIIIJILLIZJL));
                conversationCoreInfo.setCreateTime(iCursor.getLong(columnIndicesHolder.LJJLIIIJJI));
                conversationCoreInfo.setSilentSource(iCursor.getInt(columnIndicesHolder.LJJLIIIJJIZ));
                conversationCoreInfo.setSilentUtilTime(iCursor.getLong(columnIndicesHolder.LJJLIIIJL));
                buildConvListParams.LJIIL.put(string3, conversationCoreInfo);
            }
            String string4 = iCursor.getString(columnIndicesHolder.LJJLIIIJLJLI);
            if (string4 != null) {
                ConversationSettingInfo conversationSettingInfo = new ConversationSettingInfo();
                conversationSettingInfo.setConversationId(string4);
                conversationSettingInfo.setVersion(iCursor.getLong(columnIndicesHolder.LJJLIIIJLLLLLLLZ));
                conversationSettingInfo.setStickTop(iCursor.getInt(columnIndicesHolder.LJJLIIJ));
                conversationSettingInfo.setMute(iCursor.getInt(columnIndicesHolder.LJJLIL));
                if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().T3(string4)) {
                    List<String> list2 = buildConvListParams.LJI;
                    String conversationId3 = conversationSettingInfo.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                    ((ArrayList) list2).add(conversationId3);
                    buildConvListParams.LJIIZILJ.put(string4, iCursor.getString(columnIndicesHolder.LJJLJ));
                } else {
                    conversationSettingInfo.setExtStrOpt(iCursor.getString(columnIndicesHolder.LJJLJ));
                    ((ArrayList) buildConvListParams.LJIILLIIL).add(conversationSettingInfo);
                }
                conversationSettingInfo.setFavor(iCursor.getInt(columnIndicesHolder.LJJLJLI));
                buildConvListParams.LJIILL.put(string4, conversationSettingInfo);
            }
        }
        if (!z) {
            if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
                final List<String> list3 = buildConvListParams.LJ;
                new ConversationCoreDaoUtils(this.imSdkContext).g3(buildConvListParams.LJFF, buildConvListParams.LJIILIIL, buildConvListParams.LJIIL, buildConvListParams.LJIILJJIL, (Map) queryKvDBSync("BuildConvListFullJoin.getAllCoreExt", DbExePriority.HIGH, MapsKt__MapsKt.emptyMap(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.conversation.BuildConvListWithFullJoinUtil$fillUpCoreExt$batchExtInf$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        return this.a.g3().C3(list3);
                    }
                }));
            }
            if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
                final List<String> list4 = buildConvListParams.LJI;
                Map map = (Map) queryKvDBSync("BuildConvListFullJoin.getAllSettingExt", DbExePriority.HIGH, MapsKt__MapsKt.emptyMap(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.conversation.BuildConvListWithFullJoinUtil$fillUpSettingExt$batchExtInf$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        return this.a.h3().C3(list4);
                    }
                });
                ConversationSettingDaoUtils conversationSettingDaoUtils = new ConversationSettingDaoUtils(this.imSdkContext);
                Map<String, ConversationSettingInfo> map2 = buildConvListParams.LJIILL;
                Map<String, String> map3 = buildConvListParams.LJIIZILJ;
                List<String> list5 = buildConvListParams.LJI;
                List<ConversationSettingInfo> list6 = buildConvListParams.LJIILLIIL;
                Intrinsics.checkNotNull(map);
                conversationSettingDaoUtils.g3(list5, list6, map2, map3, map);
            }
        }
        if (metrics != null) {
            metrics.end("build_list_cost");
        }
        if (((ArrayList) buildConvListParams.LJ).isEmpty()) {
            return;
        }
        IMConversationBuildParams iMConversationBuildParams = buildConvListParams.LIZIZ;
        ConversationLoadMetrics conversationLoadMetrics = buildConvListParams.LIZJ;
        if (iMConversationBuildParams.fullInfo || iMConversationBuildParams.buildNeedMember) {
            if (conversationLoadMetrics != null) {
                conversationLoadMetrics.begin("member_id_cost");
            }
            if (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
                memberIdMap = n3().getMemberIdMap(buildConvListParams.LJIIJ);
                if (memberIdMap == null) {
                    memberIdMap = MapsKt__MapsKt.emptyMap();
                }
            } else {
                memberIdMap = n3().getMemberIdMap(buildConvListParams.LJ);
                if (memberIdMap == null) {
                    memberIdMap = MapsKt__MapsKt.emptyMap();
                }
            }
            buildConvListParams.LJIJ.putAll(memberIdMap);
            if (conversationLoadMetrics != null) {
                conversationLoadMetrics.end("member_id_cost");
            }
            if (conversationLoadMetrics != null) {
                conversationLoadMetrics.begin("member_map_cost");
            }
            Map<String, List<Member>> membersMap = n3().getMembersMap(buildConvListParams.LJIIIZ);
            if (membersMap == null) {
                membersMap = MapsKt__MapsKt.emptyMap();
            }
            buildConvListParams.LJIJI.putAll(membersMap);
            if (conversationLoadMetrics != null) {
                conversationLoadMetrics.end("member_map_cost");
            }
        }
        IMConversationBuildParams iMConversationBuildParams2 = buildConvListParams.LIZIZ;
        ConversationLoadMetrics conversationLoadMetrics2 = buildConvListParams.LIZJ;
        if (iMConversationBuildParams2.fullInfo || iMConversationBuildParams2.buildNeedUnreadSelfMentionedMsg) {
            if (conversationLoadMetrics2 != null) {
                conversationLoadMetrics2.begin("unread_self_msg_cost");
            }
            if (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
                mapLLILZ = r3().LLILZ(buildConvListParams.LJIIJ, buildConvListParams.LJIIJJI, buildConvListParams.LIZ);
                if (mapLLILZ == null) {
                    mapLLILZ = MapsKt__MapsKt.emptyMap();
                }
            } else {
                mapLLILZ = r3().LLILZ(buildConvListParams.LJ, buildConvListParams.LJIIJJI, buildConvListParams.LIZ);
                if (mapLLILZ == null) {
                    mapLLILZ = MapsKt__MapsKt.emptyMap();
                }
            }
            buildConvListParams.LJIJJ.putAll(mapLLILZ);
            if (conversationLoadMetrics2 != null) {
                conversationLoadMetrics2.end("unread_self_msg_cost");
            }
        }
        IMConversationBuildParams iMConversationBuildParams3 = buildConvListParams.LIZIZ;
        ConversationLoadMetrics conversationLoadMetrics3 = buildConvListParams.LIZJ;
        if (iMConversationBuildParams3.fullInfo || iMConversationBuildParams3.buildNeedKv) {
            if (conversationLoadMetrics3 != null) {
                conversationLoadMetrics3.begin("conv_kv_cost");
            }
            if (!buildConvListParams.LIZ) {
                Map<? extends String, ? extends Map<String, String>> map4 = (Map) queryKvDBSync("BuildConvListFullJoin.AllConversationKV", DbExePriority.HIGH, MapsKt__MapsKt.emptyMap(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.conversation.BuildConvListWithFullJoinUtil$buildLocalKv$localKvMap$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        return this.a.m3().getAllConversationKV(buildConvListParams.LJ);
                    }
                });
                Map<String, Map<String, String>> map5 = buildConvListParams.LJIJJLI;
                Intrinsics.checkNotNull(map4);
                map5.putAll(map4);
            }
            if (conversationLoadMetrics3 != null) {
                conversationLoadMetrics3.end("conv_kv_cost");
            }
        }
        if (conversationLoadMetrics != null) {
            conversationLoadMetrics.begin("fill_up_cost");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMConversationBuildParams iMConversationBuildParams4 = buildConvListParams.LIZIZ;
        if ((iMConversationBuildParams4.fullInfo || iMConversationBuildParams4.buildNeedLastMsg) && (!buildConvListParams.LJII.isEmpty() || !buildConvListParams.LJIIIIZZ.isEmpty())) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(buildConvListParams.LJII);
            linkedHashSet.addAll(buildConvListParams.LJIIIIZZ);
            for (Message message : s3().LLZZ(CollectionsKt___CollectionsKt.toList(linkedHashSet), buildConvListParams.LIZ)) {
                buildConvListParams.LJIL.put(message.getUuid(), message);
            }
            buildConvListParams.LJJ.putAll(buildConvListParams.LJIL);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        for (Conversation conversation2 : buildConvListParams.LIZLLL) {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            if (iMConversationBuildParams.fullInfo || iMConversationBuildParams.buildNeedLastMsg) {
                Message messageLLLZIL = (Message) ((LinkedHashMap) buildConvListParams.LJIL).get(conversation2.getLastShowMessageUuid());
                if (messageLLLZIL == null) {
                    messageLLLZIL = s3().LLLZIL(conversation2, buildConvListParams.LIZ);
                    if (messageLLLZIL != null) {
                        buildConvListParams.LJIL.put(messageLLLZIL.getUuid(), messageLLLZIL);
                    } else {
                        messageLLLZIL = null;
                    }
                }
                if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint()) {
                    if (((LinkedHashMap) buildConvListParams.LJJ).get(conversation2.getLastHintMessageUuid()) == null) {
                        Message messageLLIIIILZ = s3().LLIIIILZ(conversation2, messageLLLZIL, buildConvListParams.LIZ);
                        if (messageLLIIIILZ != null) {
                            buildConvListParams.LJJ.put(messageLLIIIILZ.getUuid(), messageLLIIIILZ);
                        } else {
                            messageLLIIIILZ = null;
                        }
                        String lastHintMessageUuid2 = conversation2.getLastHintMessageUuid();
                        if ((lastHintMessageUuid2 == null || lastHintMessageUuid2.length() == 0) && messageLLIIIILZ != null) {
                            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                            teaEventMonitorBuilder.LIZ = "im_sdk_last_hint_msg_empty";
                            teaEventMonitorBuilder.LIZ(conversation2.getConversationId(), "conversation_id");
                            teaEventMonitorBuilder.LIZ(Integer.valueOf(conversation2.getLastHintMessageUuid() == null ? 1 : 0), "is_hint_uuid_null");
                            teaEventMonitorBuilder.LIZ(messageLLIIIILZ.getUuid(), "last_msg_uuid");
                            teaEventMonitorBuilder.LJFF();
                        }
                    }
                }
            }
            jCurrentTimeMillis2 += System.currentTimeMillis() - jCurrentTimeMillis3;
        }
        if (buildConvListParams.LIZ && !buildConvListParams.LIZLLL.isEmpty()) {
            IMConversationBuildParams iMConversationBuildParams5 = buildConvListParams.LIZIZ;
            buildConvListParams.LJIJJLI.putAll(new ConversationListKvQuery(this.imSdkContext).x3(new QueryConversationListParam(buildConvListParams.LIZLLL, new ConversationCoreInfoQueryResult(buildConvListParams.LJIIL, buildConvListParams.LJIILJJIL, buildConvListParams.LJFF, buildConvListParams.LJIILIIL), new ConversationSettingInfoQueryResult(buildConvListParams.LJIILL, buildConvListParams.LJIIZILJ, buildConvListParams.LJI, buildConvListParams.LJIILLIIL), buildConvListParams.LJIJJ, buildConvListParams.LJIL, buildConvListParams.LJJ, iMConversationBuildParams5.fullInfo || iMConversationBuildParams5.buildNeedKv)).LIZ);
        }
        long jCurrentTimeMillis4 = 0;
        for (Conversation conversation3 : buildConvListParams.LIZLLL) {
            String conversationId4 = conversation3.getConversationId();
            List<Long> list7 = (List) ((LinkedHashMap) buildConvListParams.LJIJ).get(conversationId4);
            List<? extends Member> list8 = conversation3.isSingleChat() ? (List) ((LinkedHashMap) buildConvListParams.LJIJI).get(conversationId4) : null;
            ConversationCoreInfo conversationCoreInfo2 = (ConversationCoreInfo) ((LinkedHashMap) buildConvListParams.LJIIL).get(conversationId4);
            ConversationSettingInfo conversationSettingInfo2 = (ConversationSettingInfo) ((LinkedHashMap) buildConvListParams.LJIILL).get(conversationId4);
            List<Message> list9 = (List) ((LinkedHashMap) buildConvListParams.LJIJJ).get(conversationId4);
            Map<String, String> map6 = (Map) ((LinkedHashMap) buildConvListParams.LJIJJLI).get(conversationId4);
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            Message message2 = (Message) ((LinkedHashMap) buildConvListParams.LJIL).get(conversation3.getLastShowMessageUuid());
            Message message3 = (Message) ((LinkedHashMap) buildConvListParams.LJJ).get(conversation3.getLastHintMessageUuid());
            getIMConversationDaoUtil().updateConversationInfo(conversation3, message2, conversationCoreInfo2, conversationSettingInfo2, list9);
            getIMConversationDaoUtil().fillConversationWithFullInfo(conversation3, iMConversationBuildParams, list7, list8, map6, message3);
            jCurrentTimeMillis4 += System.currentTimeMillis() - jCurrentTimeMillis5;
        }
        if (conversationLoadMetrics != null) {
            conversationLoadMetrics.save("last_msg_cost", jCurrentTimeMillis2);
            conversationLoadMetrics.save("group_owner_msg_cost", jCurrentTimeMillis4);
            conversationLoadMetrics.end("fill_up_cost");
        }
    }

    public static final class BuildConvListParams {
        public boolean LIZ;
        public IMConversationBuildParams LIZIZ = new IMConversationBuildParams();
        public ConversationLoadMetrics LIZJ;
        public List<Conversation> LIZLLL;
        public final List<String> LJ;
        public final List<String> LJFF;
        public final List<String> LJI;
        public final Set<String> LJII;
        public final Set<String> LJIIIIZZ;
        public final List<String> LJIIIZ;
        public final List<String> LJIIJ;
        public final Map<String, Long> LJIIJJI;
        public final Map<String, ConversationCoreInfo> LJIIL;
        public final List<ConversationCoreInfo> LJIILIIL;
        public final Map<String, String> LJIILJJIL;
        public final Map<String, ConversationSettingInfo> LJIILL;
        public final List<ConversationSettingInfo> LJIILLIIL;
        public final Map<String, String> LJIIZILJ;
        public final Map<String, List<Long>> LJIJ;
        public final Map<String, List<Member>> LJIJI;
        public final Map<String, List<Message>> LJIJJ;
        public final Map<String, Map<String, String>> LJIJJLI;
        public final Map<String, Message> LJIL;
        public final Map<String, Message> LJJ;

        public BuildConvListParams() {
            new ColumnIndicesHolder();
            this.LIZLLL = new ArrayList();
            this.LJ = new ArrayList();
            this.LJFF = new ArrayList();
            this.LJI = new ArrayList();
            this.LJII = new LinkedHashSet();
            this.LJIIIIZZ = new LinkedHashSet();
            this.LJIIIZ = new ArrayList();
            this.LJIIJ = new ArrayList();
            this.LJIIJJI = new LinkedHashMap();
            this.LJIIL = new LinkedHashMap();
            this.LJIILIIL = new ArrayList();
            this.LJIILJJIL = new LinkedHashMap();
            this.LJIILL = new LinkedHashMap();
            this.LJIILLIIL = new ArrayList();
            this.LJIIZILJ = new LinkedHashMap();
            this.LJIJ = new LinkedHashMap();
            this.LJIJI = new LinkedHashMap();
            this.LJIJJ = new LinkedHashMap();
            this.LJIJJLI = new LinkedHashMap();
            this.LJIL = new LinkedHashMap();
            this.LJJ = new LinkedHashMap();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildConvListWithFullJoinUtil(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final String y3(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}

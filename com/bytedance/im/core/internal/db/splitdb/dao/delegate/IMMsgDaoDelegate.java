package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20383114iY;
import com.bytedance.im.core.dependency.dao.IIMMsgDao;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbQueryMessageParam;
import com.bytedance.im.core.model.DbUpdateMessageParam;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMMsgDaoDelegate extends BaseDaoDelegate implements InterfaceC20383114iY {
    @Override // X.InterfaceC20383114iY
    public final int getAllMsgCount() {
        return s3().getAllMsgCount();
    }

    @Override // X.InterfaceC20383114iY
    public final List<String> getSendingUuidList() {
        List<String> sendingUuidList = s3().getSendingUuidList();
        if (sendingUuidList == null) {
            return new ArrayList();
        }
        return sendingUuidList;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean updateTableFlag() {
        return s3().updateTableFlag();
    }

    @Override // X.InterfaceC20383114iY
    public final boolean markUnSendFail() {
        return s3().markUnSendFail();
    }

    @Override // X.InterfaceC20383114iY
    public final Map<Integer, Long> y1() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(0, Long.valueOf(s3().getMaxRowid())));
    }

    @Override // X.InterfaceC20383114iY
    public final void makeB2cInfoMsg(Conversation conversation) {
        s3().makeB2cInfoMsg(conversation);
    }

    @Override // X.InterfaceC20383114iY
    public final void makeUnreadGroupOwnerMsg(Conversation conversation) {
        s3().makeUnreadGroupOwnerMsg(conversation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMsgDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20383114iY
    public final List<Long> LJIIIIZZ(String str) {
        List<Long> listLJIIIIZZ = s3().LJIIIIZZ(str);
        Intrinsics.checkNotNullExpressionValue(listLJIIIIZZ, "getDuplicateShortIdList(...)");
        return listLJIIIIZZ;
    }

    @Override // X.InterfaceC20383114iY
    public final long LJIILLIIL(String str) {
        return s3().LJIILLIIL(str);
    }

    @Override // X.InterfaceC20383114iY
    public final Message T2(String str) {
        return s3().p0(str, true);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> getConversationAllMessage(String str) {
        List<Message> conversationAllMessage = s3().getConversationAllMessage(str);
        if (conversationAllMessage == null) {
            return new ArrayList();
        }
        return conversationAllMessage;
    }

    @Override // X.InterfaceC20383114iY
    public final long getFirstShowMsgIndex(String str) {
        return s3().getFirstShowMsgIndex(str);
    }

    @Override // X.InterfaceC20383114iY
    public final Message getLastHintMessage(String str) {
        return s3().getLastHintMessage(str);
    }

    @Override // X.InterfaceC20383114iY
    public final long getLastMsgIndex(String str) {
        return s3().getLastMsgIndex(str);
    }

    @Override // X.InterfaceC20383114iY
    public final Message getLastMsgInfo(String str) {
        return s3().getLastMsgInfo(str);
    }

    @Override // X.InterfaceC20383114iY
    public final long getLastMsgOrderIndex(String str) {
        return s3().getLastMsgOrderIndex(str);
    }

    @Override // X.InterfaceC20383114iY
    public final Message getLastShowMsg(String str) {
        return s3().getLastShowMsg(str);
    }

    @Override // X.InterfaceC20383114iY
    public final long getLastShowMsgIndex(String str) {
        return s3().getLastShowMsgIndex(str);
    }

    @Override // X.InterfaceC20383114iY
    public final Message getLastShowMsgOpt(Conversation conversation) {
        return s3().getLastShowMsgOpt(conversation);
    }

    @Override // X.InterfaceC20383114iY
    public final long getLegalOldestIndex(String str) {
        return s3().getLegalOldestIndex(str);
    }

    @Override // X.InterfaceC20383114iY
    public final long getLegalOldestOrderIndex(String str) {
        return s3().getLegalOldestOrderIndex(str);
    }

    @Override // X.InterfaceC20383114iY
    public final long getMaxIndexV1(String str) {
        return s3().getMaxIndexV1(str);
    }

    @Override // X.InterfaceC20383114iY
    public final long getMaxIndexV2(String str) {
        return s3().getMaxIndexV2(str);
    }

    @Override // X.InterfaceC20383114iY
    public final long getMaxMsgCreatedTime(String str) {
        return s3().getMaxMsgCreatedTime(str);
    }

    @Override // X.InterfaceC20383114iY
    public final long getMinContinueMsgIndex(String str) {
        return s3().getMinContinueMsgIndex(str);
    }

    @Override // X.InterfaceC20383114iY
    public final long getMinIndexV1(String str) {
        return s3().getMinIndexV1(str);
    }

    @Override // X.InterfaceC20383114iY
    public final long getMinIndexV2(String str) {
        return s3().getMinIndexV2(str);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> getMsgByServerIdList(List<Long> list) {
        List<Message> msgByServerIdList = s3().getMsgByServerIdList(list);
        if (msgByServerIdList == null) {
            return new ArrayList();
        }
        return msgByServerIdList;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean hasMsgByConversation(String str) {
        return s3().hasMsgByConversation(str);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean insertMessage(Message message) {
        return s3().insertMessage(message);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean markUnSendFail(long j) {
        return s3().markUnSendFail(j);
    }

    @Override // X.InterfaceC20383114iY
    public final List<String> t2(String str) {
        List<String> indexV2InvalidMessageList = s3().getIndexV2InvalidMessageList(str);
        if (indexV2InvalidMessageList == null) {
            return new ArrayList();
        }
        return indexV2InvalidMessageList;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean updateMessage(Message message) {
        return s3().updateMessage(message, true, true);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean markLocalMsgRead(List<String> list) {
        return s3().markLocalMsgRead(list);
    }

    @Override // X.InterfaceC20383114iY
    public final void checkMissedMsgIndexV2List(String str, List<Long> list) {
        s3().checkMissedMsgIndexV2List(str, list);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean B(String str, String str2) {
        return s3().hasLocalMsg(str2);
    }

    @Override // X.InterfaceC20383114iY
    public final int LJIL(long j, String str) {
        return s3().LJIL(j, str);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean LJJIJL(String str, String str2) {
        return s3().testRealDeleteMsg(str2);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean LJJIZ(Message message, DbUpdateMessageParam dbUpdateMessageParam) {
        return s3().LJJIZ(message, dbUpdateMessageParam);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean LJJJZ(long j, String str) {
        return s3().LJJJZ(j, str);
    }

    @Override // X.InterfaceC20383114iY
    public final Message LJJZZI(long j, String str) {
        return s3().LLLLLZ(j, true);
    }

    @Override // X.InterfaceC20383114iY
    public final Message LJLI(long j, String str) {
        return s3().LLLLLZ(j, false);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> LLFF(String str, List<String> list) {
        List<Message> listBatchGetMsgByUuid = s3().batchGetMsgByUuid(list);
        if (listBatchGetMsgByUuid == null) {
            return new ArrayList();
        }
        return listBatchGetMsgByUuid;
    }

    @Override // X.InterfaceC20383114iY
    public final Message LLLII(String str, String str2) {
        return s3().p0(str2, true);
    }

    @Override // X.InterfaceC20383114iY
    public final Message LLLIIIIL(String str, String str2) {
        return s3().p0(str2, false);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> LLLILZJ(String str, List<Long> list) {
        List<Message> msgByServerIdList = s3().getMsgByServerIdList(list);
        if (msgByServerIdList == null) {
            return new ArrayList();
        }
        return msgByServerIdList;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean LLLZLL(String str, List<String> list) {
        return s3().batchDeleteMsg(list);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean Q(long j, String str) {
        return s3().hasLocalMsg(j);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean forceDeleteMsgByMinIndex(String str, long j) {
        return s3().forceDeleteMsgByMinIndex(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> getCheckMsgListByIndexV2Range(String str, Range range) {
        List<Message> checkMsgListByIndexV2Range = s3().getCheckMsgListByIndexV2Range(str, range);
        Intrinsics.checkNotNullExpressionValue(checkMsgListByIndexV2Range, "getCheckMsgListByIndexV2Range(...)");
        return checkMsgListByIndexV2Range;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> getConMessagesDesc(String str, int i) {
        List<Message> conMessagesDesc = s3().getConMessagesDesc(str, i);
        if (conMessagesDesc == null) {
            return new ArrayList();
        }
        return conMessagesDesc;
    }

    @Override // X.InterfaceC20383114iY
    public final long getIndexByIndexV2(String str, long j) {
        return s3().getIndexByIndexV2(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Long> getIndexV2ListByRange(String str, Range range) {
        List<Long> indexV2ListByRange = s3().getIndexV2ListByRange(str, range);
        if (indexV2ListByRange == null) {
            return new ArrayList();
        }
        return indexV2ListByRange;
    }

    @Override // X.InterfaceC20383114iY
    public final Message getLastSendMsg(String str, long j) {
        return s3().getLastSendMsg(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final long getLegalOldestIndexByMinOrder(String str, long j) {
        return s3().getLegalOldestIndexByMinOrder(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final long getMaxOrderIndex(String str, long j) {
        return s3().getMaxOrderIndex(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final Message getMsgByIndex(String str, long j) {
        return s3().getMsgByIndex(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final long getOrderIndex(String str, long j) {
        return s3().getOrderIndex(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final Message getTargetMsgByIndex(String str, long j) {
        return s3().getTargetMsgByIndex(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final Message getTargetMsgByOrderIndex(String str, long j) {
        return s3().getTargetMsgByOrderIndex(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean hasMsgWhenOrderLessMinIndex(String str, long j) {
        return s3().hasMsgWhenOrderLessMinIndex(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> initMessageList(String str, int i) {
        List<Message> listInitMessageList = s3().initMessageList(str, i);
        if (listInitMessageList == null) {
            return new ArrayList();
        }
        return listInitMessageList;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean markLocalMsgRead(String str, long j) {
        return s3().markLocalMsgRead(str, j);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Long> n0(String str, List<String> list) {
        List<Long> listBatchGetMsgServerId = s3().batchGetMsgServerId(list);
        Intrinsics.checkNotNullExpressionValue(listBatchGetMsgServerId, "batchGetMsgServerId(...)");
        return listBatchGetMsgServerId;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean t1(String str, String str2) {
        return s3().deleteMsg(str2);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean updateMessageLocalExt(String str, Map<String, String> map) {
        return s3().updateMessageLocalExt(str, map);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> LLJ(int i, String str) {
        long jT3 = getSPUtils().t3(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMsgListNeedFtsIndex startRow:");
        sb.append(jT3);
        logi(StringBuilderCache.release(sb));
        List<Message> listLLJJJJLIIL = s3().LLJJJJLIIL(i, jT3, str);
        Intrinsics.checkNotNullExpressionValue(listLLJJJJLIIL, "getMsgListNeedFtsIndex(...)");
        return listLLJJJJLIIL;
    }

    @Override // X.InterfaceC20383114iY
    public final Message LLIIIJ(String str, String str2, DbQueryMessageParam dbQueryMessageParam) {
        return s3().p1(str2, dbQueryMessageParam);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean X1(long j, String str, String str2) {
        return s3().updateMsgVersion(str2, j);
    }

    @Override // X.InterfaceC20383114iY
    public final int computeMsgCount(String str, long j, long j2) {
        return s3().computeMsgCount(str, j, j2);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean m0(String str, String str2, Map<String, String> map) {
        return s3().updateMsgLocalExt(str2, map);
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryTargetMessageList(String str, long j, int i) {
        List<Message> listQueryTargetMessageList = s3().queryTargetMessageList(str, j, i);
        if (listQueryTargetMessageList == null) {
            return new ArrayList();
        }
        return listQueryTargetMessageList;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean LJJJI(int i, long j, String str) {
        boolean zLJJJI = s3().LJJJI(i, j, str);
        if (zLJJJI && str != null && str.length() != 0) {
            getFTSSearchMsgBizDaoDelegate().LLJILJIL(i, j, str);
        }
        return zLJJJI;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryNewerMessageList(String str, long j, long j2) {
        List<Message> listQueryNewerMessageList = s3().queryNewerMessageList(str, j, j2);
        if (listQueryNewerMessageList == null) {
            return new ArrayList();
        }
        return listQueryNewerMessageList;
    }

    @Override // X.InterfaceC20383114iY
    public final boolean updateMessage(Message message, boolean z, boolean z2) {
        return s3().updateMessage(message, z, z2);
    }

    @Override // X.InterfaceC20383114iY
    public final Pair<Integer, Range> b2(long j, long j2, long j3) {
        int iIntValue;
        Object range;
        Integer num;
        android.util.Pair<Integer, Range> msgListByTime = s3().getMsgListByTime(Long.valueOf(j), j2, j3);
        if (msgListByTime != null && (num = (Integer) msgListByTime.first) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        if (msgListByTime == null || (range = msgListByTime.second) == null) {
            range = new Range();
        }
        return new Pair<>(numValueOf, range);
    }

    @Override // X.InterfaceC20383114iY
    public final long getOrderIndexByIndexV2(String str, Range range, boolean z) {
        Range range2;
        IIMMsgDao iIMMsgDaoS3 = s3();
        if (range != null && range.isValid() && ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            if (z) {
                range2 = new Range(Math.max(range.start, range.end - 5), range.end);
            } else {
                long j = range.start;
                range2 = new Range(j, Math.min(range.end, 5 + j));
            }
            range = range2;
        }
        return iIMMsgDaoS3.getOrderIndexByIndexV2(str, range, z);
    }

    @Override // X.InterfaceC20383114iY
    public final boolean markLocalMsgRead(String str, long j, long j2) {
        return s3().markLocalMsgRead(str, j, j2);
    }

    @Override // X.InterfaceC20383114iY
    public final List<String> LJI(String str, long j, long j2, int[] iArr) {
        List<String> listLJI = s3().LJI(str, j, j2, iArr);
        Intrinsics.checkNotNullExpressionValue(listLJI, "queryOlderMsgUuidList(...)");
        return listLJI;
    }

    @Override // X.InterfaceC20383114iY
    public final List LJJIIZI(long j, int i, String str, int[] iArr) {
        List listLJJIIZI = s3().LJJIIZI(j, i, str, iArr);
        if (listLJJIIZI == null) {
            return new ArrayList();
        }
        return listLJJIIZI;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryTargetMessageList(String str, long j, Range range, int i) {
        List<Message> listQueryTargetMessageList = s3().queryTargetMessageList(str, j, range, i);
        if (listQueryTargetMessageList == null) {
            return new ArrayList();
        }
        return listQueryTargetMessageList;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryOlderMessageList(String str, long j, long j2, int i) {
        List<Message> listQueryOlderMessageList = s3().queryOlderMessageList(str, j, j2, i);
        if (listQueryOlderMessageList == null) {
            return new ArrayList();
        }
        return listQueryOlderMessageList;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryNewerMessageList(String str, long j, long j2, int i) {
        List<Message> listQueryNewerMessageList = s3().queryNewerMessageList(str, j, j2, i);
        if (listQueryNewerMessageList == null) {
            return new ArrayList();
        }
        return listQueryNewerMessageList;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryOlderMessageList(String str, long j, long j2, int i, int[] iArr) {
        List<Message> listQueryOlderMessageList = s3().queryOlderMessageList(str, j, j2, i, iArr);
        if (listQueryOlderMessageList == null) {
            return new ArrayList();
        }
        return listQueryOlderMessageList;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryOlderMessageListForClean(String str, long j, long j2, int i, int[] iArr) {
        List<Message> listQueryOlderMessageListForClean = s3().queryOlderMessageListForClean(str, j, j2, i, iArr);
        if (listQueryOlderMessageListForClean == null) {
            return new ArrayList();
        }
        return listQueryOlderMessageListForClean;
    }

    @Override // X.InterfaceC20383114iY
    public final List<Message> queryNewerMessageList(String str, long j, long j2, int i, int[] iArr, boolean z) {
        List<Message> listQueryNewerMessageList = s3().queryNewerMessageList(str, j, j2, i, iArr, z);
        if (listQueryNewerMessageList == null) {
            return new ArrayList();
        }
        return listQueryNewerMessageList;
    }
}

package com.bytedance.im.core.dependency.dao;

import android.util.Pair;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbQueryMessageParam;
import com.bytedance.im.core.model.DbUpdateMessageParam;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMMsgDao {
    Map<String, List<Message>> C1(List<String> list, boolean z);

    List<String> LJI(String str, long j, long j2, int[] iArr);

    List<Long> LJIIIIZZ(String str);

    long LJIILLIIL(String str);

    int LJIL(long j, String str);

    List LJJIIZI(long j, int i, String str, int[] iArr);

    boolean LJJIZ(Message message, DbUpdateMessageParam dbUpdateMessageParam);

    boolean LJJJI(int i, long j, String str);

    boolean LJJJZ(long j, String str);

    Message LLIIIILZ(Conversation conversation, Message message, boolean z);

    List LLJJJJLIIL(int i, long j, String str);

    Message LLLLLZ(long j, boolean z);

    Message LLLZIL(Conversation conversation, boolean z);

    List<Message> LLZZ(List<String> list, boolean z);

    boolean addOrderIndex(String str, long j, long j2);

    boolean batchDeleteMsg(List<String> list);

    List<Message> batchGetMsgByUuid(List<String> list);

    List<Long> batchGetMsgServerId(List<String> list);

    void checkMissedMsgIndexV2List(String str, List<Long> list);

    int computeMsgCount(String str, long j, long j2);

    long computeUnreadMsgCount(String str, long j);

    long computeUnreadMsgCount(String str, long j, long j2);

    boolean deleteMsg(String str);

    boolean deleteMsgByTime(String str, long j);

    boolean deleteMsgByType(String str);

    Collection<String> filterExists(Collection<String> collection);

    boolean forceDeleteAllMsg(String str);

    boolean forceDeleteMsgByMinIndex(String str, long j);

    int getAllMsgCount();

    List<Message> getCheckMsgListByIndexV2Range(String str, Range range);

    List<Message> getConMessagesDesc(String str, int i);

    List<Message> getConversationAllMessage(String str);

    String getCreator();

    long getFirstShowMsgIndex(String str);

    long getIndexByIndexV2(String str, long j);

    String[] getIndexCreator();

    List<String> getIndexV2InvalidMessageList(String str);

    List<Long> getIndexV2ListByRange(String str, Range range);

    Message getLastHintMessage(String str);

    Message getLastHintMessageByUuid(String str, String str2);

    Message getLastHintMessageOpt(Conversation conversation, Message message);

    long getLastMsgByCreateTime();

    long getLastMsgIndex(String str);

    Message getLastMsgInfo(String str);

    long getLastMsgOrderIndex(String str);

    Message getLastSendMsg(String str, long j);

    Message getLastShowMsg(String str);

    Message getLastShowMsgByUuid(String str, String str2);

    long getLastShowMsgIndex(String str);

    Message getLastShowMsgOpt(Conversation conversation);

    long getLegalOldestIndex(String str);

    long getLegalOldestIndexByMinOrder(String str, long j);

    long getLegalOldestIndexHasIndexV2(String str);

    long getLegalOldestOrderIndex(String str);

    long getMaxIndexV1(String str);

    long getMaxIndexV2(String str);

    long getMaxMsgCreatedTime(String str);

    long getMaxOrderIndex(String str, long j);

    long getMaxRowid();

    long getMinContinueMsgIndex(String str);

    long getMinIndexV1(String str);

    long getMinIndexV2(String str);

    long getMinOrderIndex(String str);

    Message getMsgByIndex(String str, long j);

    List<Message> getMsgByServerIdList(List<Long> list);

    int getMsgCountByRowids(String str, List<Integer> list);

    long getMsgIndexByOffset(String str, long j, int i);

    List<Message> getMsgList(List<String> list, long j);

    List<Message> getMsgListByRowids(List<Integer> list);

    Pair<Integer, Range> getMsgListByTime(Long l, long j, long j2);

    Map<String, List<Message>> getMsgListMap(List<String> list);

    long getOrderIndex(String str, long j);

    long getOrderIndexByIndexV2(String str, long j);

    long getOrderIndexByIndexV2(String str, Range range, boolean z);

    int getRecentMessageCountInConversations(List<String> list, long j, int i);

    List<Message> getSatisfiedMessage(String str, long j, int[] iArr, int i, boolean z, long j2, long j3, long j4);

    List<String> getSendingUuidList();

    TableSchema getTableSchema();

    Message getTargetMsgByIndex(String str, long j);

    Message getTargetMsgByOrderIndex(String str, long j);

    List<Message> getUnSendMsgList(long j, int i);

    boolean hasLocalMsg(long j);

    boolean hasLocalMsg(String str);

    boolean hasMsgByConversation(String str);

    boolean hasMsgWhenOrderLessMinIndex(String str, long j);

    List<Message> initMessageList(String str, int i);

    List<Message> initMessageList(String str, int i, int[] iArr);

    List<Message> initMessageList(String str, int i, int[] iArr, long j);

    boolean insertMessage(Message message);

    void makeB2cInfoMsg(Conversation conversation);

    void makeUnreadGroupOwnerMsg(Conversation conversation);

    boolean markLocalMsgRead(String str, long j);

    boolean markLocalMsgRead(String str, long j, long j2);

    boolean markLocalMsgRead(List<String> list);

    boolean markUnSendFail();

    boolean markUnSendFail(long j);

    Message p0(String str, boolean z);

    Message p1(String str, DbQueryMessageParam dbQueryMessageParam);

    List<Message> queryByOrderRange(String str, Range range, int i, int[] iArr);

    List<Message> queryNewerMessageList(String str, long j, long j2);

    List<Message> queryNewerMessageList(String str, long j, long j2, int i);

    List<Message> queryNewerMessageList(String str, long j, long j2, int i, int[] iArr, boolean z);

    List<Message> queryOlderMessageList(String str, long j, long j2, int i);

    List<Message> queryOlderMessageList(String str, long j, long j2, int i, int[] iArr);

    List<Message> queryOlderMessageListForClean(String str, long j, long j2, int i, int[] iArr);

    List<Message> querySpecialMessageList(String str, int[] iArr);

    List<Message> queryTargetMessageList(String str, long j, int i);

    List<Message> queryTargetMessageList(String str, long j, Range range, int i);

    void resetMsgFtsIndex();

    boolean testRealDeleteMsg(String str);

    boolean updateMessage(Message message);

    boolean updateMessage(Message message, boolean z, boolean z2);

    boolean updateMessageLocalExt(String str, Map<String, String> map);

    boolean updateMessageSendStatus(String str, int i);

    void updateMsgFtsIndex(List<String> list);

    boolean updateMsgLocalExt(String str, Map<String, String> map);

    boolean updateMsgVersion(String str, long j);

    boolean updateTableFlag();

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMMsgDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Message $default$getLastHintMessageForConversationList(IIMMsgDao iIMMsgDao, Conversation conversation, Message message, boolean z) {
            return null;
        }

        public static Message $default$getLastShowMsgForConversationList(IIMMsgDao iIMMsgDao, Conversation conversation, boolean z) {
            return null;
        }

        public static List $default$queryOlderMessageListForClean(IIMMsgDao iIMMsgDao, String str, long j, long j2, int i, int[] iArr) {
            return null;
        }

        public static TableSchema $default$getTableSchema(IIMMsgDao iIMMsgDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }

        public static List $default$batchGetMsgByUuidForConversationList(IIMMsgDao iIMMsgDao, List list, boolean z) {
            return new ArrayList(0);
        }

        public static Map $default$getMsgListMapForConversationList(IIMMsgDao iIMMsgDao, List list, boolean z) {
            return new HashMap(0);
        }
    }
}

package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.im.core.model.read.NeedUpdateReadStateItem;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMConversationMemberReadDao {
    String getCreator();

    List<Long> getMemberIdList(String str);

    List<ParticipantIndexInfo> getMemberList(String str);

    TableSchema getTableSchema();

    boolean insertOrUpdateMemberRead(String str, Map<Long, ParticipantIndexInfo> map, NeedUpdateReadStateItem needUpdateReadStateItem);

    boolean insertOrUpdateMemberReadIndex(String str, Map<Long, ParticipantIndexInfo> map);

    HashMap<String, HashMap<Long, ParticipantIndexInfo>> loadConList(List<String> list);

    Map<Long, ParticipantIndexInfo> loadIndexInfoToMap(String str, Map<Long, ParticipantIndexInfo> map);

    int removeMember(String str, List<Long> list);

    int removeMemberNoTrans(String str, List<Long> list);

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static TableSchema $default$getTableSchema(IIMConversationMemberReadDao iIMConversationMemberReadDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }
    }
}

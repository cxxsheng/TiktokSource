package com.bytedance.im.core.dependency.dao;

import android.util.LongSparseArray;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.Participant;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes37.dex */
public interface IIMConversationMemberDao {
    Map<String, Map<String, Member>> LJIIIZ(Map<String, List<String>> map);

    void deleteClosedSubConvMembers();

    boolean deleteConversation(String str);

    int getConversationMemberCount(String str);

    String getCreator();

    List<Member> getGroupManagerList(String str);

    String[] getIndexCreator();

    long getLargestOrder(String str);

    int getMemberCount();

    List<Long> getMemberId(String str);

    Map<String, List<Long>> getMemberIdMap(List<String> list);

    List<Member> getMemberList(String str);

    List<Member> getMemberList(String str, List<Long> list);

    LongSparseArray<Member> getMemberMap(String str, List<Long> list);

    Pair<HashMap<Long, Member>, List<Member>> getMemberMap(String str);

    Map<String, List<Member>> getMembersMap(List<String> list);

    List<Long> getNeedDeleteMemberList(List<Long> list, List<Member> list2);

    TableSchema getTableSchema();

    boolean insertOrUpdateMember(String str, int i, List<Member> list);

    boolean insertOrUpdateMember(String str, int i, List<Member> list, Map<Long, Member> map);

    boolean insertOrUpdateMemberNoTrans(String str, int i, List<Member> list);

    List<Member> queryGroupMembersByUid(List<String> list);

    Member queryMember(String str, String str2);

    int removeMember(String str, List<Long> list);

    int removeMemberNoTrans(String str, List<Long> list);

    int removeMemberOpt(String str, List<Participant> list);

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMConversationMemberDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static TableSchema $default$getTableSchema(IIMConversationMemberDao iIMConversationMemberDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }
    }
}

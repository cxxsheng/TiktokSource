package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20383414ib;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Member;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationMemberDaoDelegate extends BaseDaoDelegate implements InterfaceC20383414ib {
    @Override // X.InterfaceC20383414ib
    public final void deleteClosedSubConvMembers() {
        n3().deleteClosedSubConvMembers();
    }

    @Override // X.InterfaceC20383414ib
    public final int getMemberCount() {
        return n3().getMemberCount();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationMemberDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20383414ib
    public final Map<String, Map<String, Member>> LJIIIZ(Map<String, ? extends List<String>> convIdUidList) {
        Intrinsics.checkNotNullParameter(convIdUidList, "convIdUidList");
        return n3().LJIIIZ(convIdUidList);
    }

    @Override // X.InterfaceC20383414ib
    public final boolean deleteConversation(String str) {
        return n3().deleteConversation(str);
    }

    @Override // X.InterfaceC20383414ib
    public final int getConversationMemberCount(String str) {
        return n3().getConversationMemberCount(str);
    }

    @Override // X.InterfaceC20383414ib
    public final List<Member> getGroupManagerList(String str) {
        List<Member> groupManagerList = n3().getGroupManagerList(str);
        if (groupManagerList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return groupManagerList;
    }

    @Override // X.InterfaceC20383414ib
    public final long getLargestOrder(String str) {
        return n3().getLargestOrder(str);
    }

    @Override // X.InterfaceC20383414ib
    public final List<Long> getMemberIdList(String str) {
        List<Long> memberId = n3().getMemberId(str);
        if (memberId == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return memberId;
    }

    @Override // X.InterfaceC20383414ib
    public final List<Member> getMemberList(String str) {
        List<Member> memberList = n3().getMemberList(str);
        if (memberList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return memberList;
    }

    @Override // X.InterfaceC20383414ib
    public final List<Member> queryGroupMembersByUid(List<String> list) {
        List<Member> listQueryGroupMembersByUid = n3().queryGroupMembersByUid(list);
        if (listQueryGroupMembersByUid == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listQueryGroupMembersByUid;
    }

    @Override // X.InterfaceC20383414ib
    public final Pair<HashMap<Long, Member>, List<Member>> getMemberMap(String str) {
        Pair<HashMap<Long, Member>, List<Member>> memberMap = n3().getMemberMap(str);
        if (memberMap == null) {
            return new Pair<>(new HashMap(), CollectionsKt__CollectionsKt.emptyList());
        }
        return memberMap;
    }

    @Override // X.InterfaceC20383414ib
    public final List<Long> getNeedDeleteMemberList(List<Long> list, List<? extends Member> list2) {
        List<Long> needDeleteMemberList = n3().getNeedDeleteMemberList(list, list2);
        if (needDeleteMemberList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return needDeleteMemberList;
    }

    @Override // X.InterfaceC20383414ib
    public final Member queryMember(String str, String str2) {
        return n3().queryMember(str, str2);
    }

    @Override // X.InterfaceC20383414ib
    public final int removeMember(String str, List<Long> list) {
        return n3().removeMember(str, list);
    }

    @Override // X.InterfaceC20383414ib
    public final int removeMemberNoTrans(String str, List<Long> list) {
        return n3().removeMemberNoTrans(str, list);
    }

    @Override // X.InterfaceC20383414ib
    public final List<Member> getMemberList(String str, List<Long> list) {
        List<Member> memberList = n3().getMemberList(str, list);
        if (memberList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return memberList;
    }

    @Override // X.InterfaceC20383414ib
    public final boolean insertOrUpdateMemberNoTrans(String str, int i, List<? extends Member> list) {
        return n3().insertOrUpdateMemberNoTrans(str, i, list);
    }

    @Override // X.InterfaceC20383414ib
    public final boolean insertOrUpdateMember(String str, int i, List<? extends Member> list) {
        return n3().insertOrUpdateMember(str, i, list);
    }

    @Override // X.InterfaceC20383414ib
    public final boolean insertOrUpdateMember(String str, int i, List<? extends Member> list, Map<Long, ? extends Member> map) {
        return n3().insertOrUpdateMember(str, i, list, map);
    }
}

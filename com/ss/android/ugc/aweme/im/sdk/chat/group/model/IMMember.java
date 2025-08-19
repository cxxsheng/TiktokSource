package com.ss.android.ugc.aweme.im.sdk.chat.group.model;

import X.C1730320v1H;
import X.C1748690vUu;
import X.C1748700vUv;
import X.C194974119t;
import X.C194978119x;
import X.C194980119z;
import X.C375730EhU;
import X.C397260Fb7;
import X.C397270Fb8;
import X.C579200Mgt;
import X.InterfaceC397290FbA;
import com.bd.im.model.group.tag.UserTagLevel;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLiveSubscriptionModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class IMMember extends IMContact implements InterfaceC397290FbA {
    public static final C397270Fb8 Companion = new Object() { // from class: X.0Fb8
    };
    public GroupMemberActiveTagModel activeInfo;
    public String aliasInitial;
    public String aliasInitialLetter;
    public String aliasPinyin;
    public GroupMemberClubTagModel clubInfo;
    public GroupMemberFansValueTagModel fansValueInfo;
    public GroupMemberLiveSubscriptionModel liveSubscriptionInfo;
    public volatile Member member;
    public int relationListItemTypeWhenSearch;
    public String sortWeight;
    public Map<String, UserTagModel> tagModelMap;
    public IMUser user;

    public static /* synthetic */ void getRelationListItemTypeWhenSearch$annotations() {
    }

    public boolean isAI() {
        return false;
    }

    public final GroupMemberActiveTagModel getActiveInfo() {
        return this.activeInfo;
    }

    public final String getAliasInitial() {
        return this.aliasInitial;
    }

    public final String getAliasInitialLetter() {
        return this.aliasInitialLetter;
    }

    public final String getAliasPinyin() {
        return this.aliasPinyin;
    }

    public final GroupMemberClubTagModel getClubInfo() {
        return this.clubInfo;
    }

    public final GroupMemberFansValueTagModel getFansValueInfo() {
        return this.fansValueInfo;
    }

    public final IMUser getImUser() {
        return this.user;
    }

    public final GroupMemberLiveSubscriptionModel getLiveSubscriptionInfo() {
        return this.liveSubscriptionInfo;
    }

    public final Member getMember() {
        return this.member;
    }

    public final int getRelationListItemTypeWhenSearch() {
        return this.relationListItemTypeWhenSearch;
    }

    public final Map<String, UserTagModel> getTagModelMap() {
        return this.tagModelMap;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getDisplayName() {
        return getMemberDisplayName();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getSingleId() {
        return getUidS();
    }

    public final boolean activeInfoValid() {
        GroupMemberActiveTagModel groupMemberActiveTagModel = this.activeInfo;
        if (groupMemberActiveTagModel == null || !groupMemberActiveTagModel.activeInfoValid()) {
            return false;
        }
        return true;
    }

    public final boolean clubInfoValid() {
        GroupMemberClubTagModel groupMemberClubTagModel = this.clubInfo;
        if (groupMemberClubTagModel == null || !groupMemberClubTagModel.clubInfoValid()) {
            return false;
        }
        return true;
    }

    public final boolean fansValueInfoValid() {
        GroupMemberFansValueTagModel groupMemberFansValueTagModel = this.fansValueInfo;
        if (groupMemberFansValueTagModel == null || !groupMemberFansValueTagModel.fansValueInfoValid()) {
            return false;
        }
        return true;
    }

    public String getConversationId() {
        Member member = this.member;
        if (member != null) {
            return member.getConversationId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public UrlModel getDisplayAvatar() {
        IMUser iMUser = this.user;
        if (iMUser != null) {
            return iMUser.getDisplayAvatar();
        }
        return null;
    }

    public final int getFollowStatus() {
        IMUser iMUser = this.user;
        if (iMUser != null) {
            return iMUser.getFollowStatus();
        }
        return 0;
    }

    public final String getGroupAliasOrNickName() {
        String strLJI = C579200Mgt.LJI(this, "group.alias.default", getConversationId());
        if (strLJI == null) {
            return "";
        }
        return strLJI;
    }

    public String getMemberDisplayName() {
        return C579200Mgt.LJI(this, "member.name", getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getNickName() {
        IMUser iMUser = this.user;
        if (iMUser != null) {
            return iMUser.getNickName();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getUidS() {
        return String.valueOf(getUid());
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String toUidString() {
        IMUser iMUser = this.user;
        if (iMUser != null) {
            return iMUser.toUidString();
        }
        return null;
    }

    public final String getRoleTag() {
        IMUser iMUser;
        if (C1748700vUv.LIZ(this.user) && (iMUser = this.user) != null) {
            return iMUser.getRoleTag();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getSecUid() {
        String secUid;
        IMUser iMUser = this.user;
        if (iMUser == null || (secUid = iMUser.getSecUid()) == null) {
            Member member = this.member;
            if (member != null) {
                return member.getSecUid();
            }
            return null;
        }
        return secUid;
    }

    public final long getUid() {
        Member member;
        IMUser iMUser = this.user;
        if (iMUser != null) {
            String uid = iMUser.getUid();
            if (uid == null) {
                return -1L;
            }
            return Long.parseLong(uid);
        }
        if (this.member == null || (member = this.member) == null) {
            return -1L;
        }
        return member.getUid();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getUserName() {
        String displayName = getDisplayName();
        if (displayName == null) {
            IMUser iMUser = this.user;
            if (iMUser != null) {
                return iMUser.getUserName();
            }
            return null;
        }
        return displayName;
    }

    public final String getInitialLetter() {
        IMUser iMUser;
        String strLIZJ;
        String alias;
        Member member = this.member;
        if ((member != null && (alias = member.getAlias()) != null && alias.length() == 0) || ((iMUser = this.user) != null && (strLIZJ = UExKt.LIZJ(iMUser)) != null && strLIZJ.length() > 0)) {
            IMUser iMUser2 = this.user;
            if (iMUser2 != null) {
                return iMUser2.getInitialLetter();
            }
            return null;
        }
        return this.aliasInitialLetter;
    }

    public final List<UserTagModel> getMemberTagModelList() {
        Collection<UserTagModel> collectionValues;
        List<String> levelKeys;
        ArrayList arrayList = new ArrayList();
        Map<String, UserTagModel> map = this.tagModelMap;
        if (map != null && (collectionValues = map.values()) != null) {
            for (UserTagModel userTagModel : collectionValues) {
                UserTagLevel userTagLevel = userTagModel.getUserTagLevel();
                if (userTagLevel != null) {
                    levelKeys = userTagLevel.getLevelKeys();
                } else {
                    levelKeys = null;
                }
                if (C1748690vUu.LIZIZ(levelKeys)) {
                    arrayList.add(userTagModel);
                }
            }
        }
        return arrayList;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        IMUser iMUser = this.user;
        int iHashCode5 = 0;
        if (iMUser != null) {
            iHashCode = iMUser.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.aliasPinyin;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.aliasInitial;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.sortWeight;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        Member member = this.member;
        if (member != null) {
            iHashCode5 = member.hashCode();
        }
        return i4 + iHashCode5;
    }

    public final String toSimpleString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.hashCode());
        sb.append(' ');
        sb.append(toUidString());
        sb.append(" ac=");
        sb.append(this.activeInfo);
        sb.append(" aliasPinyin=");
        sb.append(this.aliasPinyin);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMember(member=");
        sb.append(this.member);
        sb.append(", activeInfo=");
        sb.append(this.activeInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSortWeight() {
        boolean z;
        IMUser iMUser;
        String strLIZJ;
        String alias;
        Member member = this.member;
        if (member != null && (alias = member.getAlias()) != null && alias.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String alias2 = null;
        if (z || ((iMUser = this.user) != null && (strLIZJ = UExKt.LIZJ(iMUser)) != null && strLIZJ.length() > 0)) {
            IMUser iMUser2 = this.user;
            if (iMUser2 == null) {
                return null;
            }
            return iMUser2.getSortWeight();
        }
        String str = this.sortWeight;
        if (str == null || str.length() == 0) {
            C194980119z c194980119zLIZ = C194980119z.LIZ();
            Member member2 = this.member;
            if (member2 != null) {
                alias2 = member2.getAlias();
            }
            this.sortWeight = c194980119zLIZ.LIZ.LIZ(alias2);
        }
        return this.sortWeight;
    }

    public final int inActiveStageIndex() {
        C375730EhU c375730EhULIZ;
        List<C397260Fb7> listLIZIZ;
        long jLongValue;
        GroupMemberActiveTagModel groupMemberActiveTagModel = this.activeInfo;
        if (groupMemberActiveTagModel != null && (c375730EhULIZ = C1730320v1H.LIZ()) != null && (listLIZIZ = c375730EhULIZ.LIZIZ()) != null) {
            int i = 0;
            for (Object obj : listLIZIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Long lLIZ = ((C397260Fb7) obj).LIZ();
                long jLongValue2 = 0;
                if (lLIZ != null) {
                    jLongValue = lLIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                Long inactiveTime = groupMemberActiveTagModel.getInactiveTime();
                if (inactiveTime != null) {
                    jLongValue2 = inactiveTime.longValue();
                }
                if (jLongValue < jLongValue2) {
                    return i;
                }
                i = i2;
            }
            return -1;
        }
        return -1;
    }

    public final boolean isInActive() {
        List<C397260Fb7> listLIZIZ;
        long jLongValue;
        GroupMemberActiveTagModel groupMemberActiveTagModel = this.activeInfo;
        if (groupMemberActiveTagModel != null) {
            C375730EhU c375730EhULIZ = C1730320v1H.LIZ();
            if (c375730EhULIZ != null) {
                listLIZIZ = c375730EhULIZ.LIZIZ();
            } else {
                listLIZIZ = null;
            }
            if (C1748690vUu.LIZIZ(listLIZIZ)) {
                Intrinsics.checkNotNull(listLIZIZ);
                Long lLIZ = listLIZIZ.get(listLIZIZ.size() - 1).LIZ();
                long jLongValue2 = 0;
                if (lLIZ != null) {
                    jLongValue = lLIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                Long inactiveTime = groupMemberActiveTagModel.getInactiveTime();
                if (inactiveTime != null) {
                    jLongValue2 = inactiveTime.longValue();
                }
                if (jLongValue < jLongValue2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void setActiveInfo(GroupMemberActiveTagModel groupMemberActiveTagModel) {
        this.activeInfo = groupMemberActiveTagModel;
    }

    public final void setAliasInitial(String str) {
        this.aliasInitial = str;
    }

    public final void setAliasInitialLetter(String str) {
        this.aliasInitialLetter = str;
    }

    public final void setAliasPinyin(String str) {
        this.aliasPinyin = str;
    }

    public final void setClubInfo(GroupMemberClubTagModel groupMemberClubTagModel) {
        this.clubInfo = groupMemberClubTagModel;
    }

    public final void setFansValueInfo(GroupMemberFansValueTagModel groupMemberFansValueTagModel) {
        this.fansValueInfo = groupMemberFansValueTagModel;
    }

    public final void setLiveSubscriptionInfo(GroupMemberLiveSubscriptionModel groupMemberLiveSubscriptionModel) {
        this.liveSubscriptionInfo = groupMemberLiveSubscriptionModel;
    }

    public final void setRelationListItemTypeWhenSearch(int i) {
        this.relationListItemTypeWhenSearch = i;
    }

    public final void setTagModelMap(Map<String, UserTagModel> map) {
        this.tagModelMap = map;
    }

    public final String getActiveTag(Conversation conversation) {
        GroupMemberActiveTagModel groupMemberActiveTagModel;
        String activeTag;
        if (!ConversationExtKt.LIZLLL(conversation) || (groupMemberActiveTagModel = this.activeInfo) == null || (activeTag = groupMemberActiveTagModel.getActiveTag(ConversationExtKt.LJLLLL(conversation))) == null) {
            return "";
        }
        return activeTag;
    }

    public final String getActualActiveTag(Conversation conversation) {
        String activeTag;
        GroupMemberActiveTagModel groupMemberActiveTagModel = this.activeInfo;
        if (groupMemberActiveTagModel == null || (activeTag = groupMemberActiveTagModel.getActiveTag(ConversationExtKt.LJLLLL(conversation))) == null) {
            return "";
        }
        return activeTag;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
        IMMember iMMember = (IMMember) obj;
        if (Intrinsics.areEqual(this.user, iMMember.user) && Intrinsics.areEqual(this.aliasPinyin, iMMember.aliasPinyin) && Intrinsics.areEqual(this.aliasInitial, iMMember.aliasInitial) && Intrinsics.areEqual(this.sortWeight, iMMember.sortWeight) && Intrinsics.areEqual(this.member, iMMember.member)) {
            return true;
        }
        return false;
    }

    public final void setMember(Member member) {
        String alias;
        String alias2;
        String alias3;
        this.member = member;
        if (member != null && (alias = member.getAlias()) != null && alias.length() > 0) {
            String alias4 = null;
            if (member != null) {
                alias2 = member.getAlias();
            } else {
                alias2 = null;
            }
            String strLJ = C194978119x.LJ(alias2);
            Intrinsics.checkNotNullExpressionValue(strLJ, "hanziToPinyin(...)");
            String lowerCase = strLJ.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            this.aliasPinyin = lowerCase;
            if (member != null) {
                alias3 = member.getAlias();
            } else {
                alias3 = null;
            }
            String strLJFF = C194978119x.LJFF(alias3);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "hanziToPinyinInitial(...)");
            String lowerCase2 = strLJFF.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            this.aliasInitial = lowerCase2;
            C194980119z c194980119zLIZ = C194980119z.LIZ();
            if (member != null) {
                alias4 = member.getAlias();
            }
            this.aliasInitialLetter = c194980119zLIZ.LIZ.LIZIZ(alias4);
        }
    }

    public final void setImUser(IMUser iMUser) {
        this.user = iMUser;
        C194974119t.LJIILLIIL().getClass();
        if (iMUser != null) {
            String strLJ = C194978119x.LJ(iMUser.getDisplayName());
            if (iMUser.getSortWeight() == null) {
                iMUser.setSortWeight(C194980119z.LIZ().LIZ.LIZ(strLJ));
            }
            if (iMUser.getInitialLetter() == null) {
                iMUser.setInitialLetter(C194980119z.LIZ().LIZ.LIZIZ(strLJ));
            }
            if (iMUser.getRemarkPinyin() == null) {
                iMUser.setRemarkPinyin(C194978119x.LJ(UExKt.LIZJ(iMUser)).toLowerCase(Locale.getDefault()));
            }
            if (iMUser.getRemarkInitial() == null) {
                iMUser.setRemarkInitial(C194978119x.LJFF(UExKt.LIZJ(iMUser)).toLowerCase(Locale.getDefault()));
            }
            if (iMUser.getNickNamePinyin() == null) {
                iMUser.setNickNamePinyin(C194978119x.LJ(iMUser.getNickName()).toLowerCase());
            }
            if (iMUser.getNickNameInitial() == null) {
                iMUser.setNickNameInitial(C194978119x.LJFF(iMUser.getNickName()).toLowerCase());
            }
        }
    }
}

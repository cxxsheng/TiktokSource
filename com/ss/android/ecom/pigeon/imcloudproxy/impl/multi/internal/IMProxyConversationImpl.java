package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal;

import X.C1101110eeQ;
import X.C20399714lE;
import X.C20407114mQ;
import X.C20441514ry;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMProxyConversationImpl implements IMProxyConversation {
    public final Conversation LIZ;
    public final WeakReference<IConversationListModel> LIZIZ;
    public C20399714lE LIZJ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final int LIZ() {
        return this.LIZ.getReadBadgeCount();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final String draftContent() {
        return this.LIZ.getDraftContent();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final int getBadgeCount() {
        return this.LIZ.getBadgeCount();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final long getConversationShortId() {
        return this.LIZ.getConversationShortId();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final int getConversationType() {
        return this.LIZ.getConversationType();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final int getInboxType() {
        return this.LIZ.getInboxType();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final long getMinIndex() {
        return this.LIZ.getMinIndex();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final long getReadIndex() {
        return this.LIZ.getReadIndex();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final long getUnreadCount() {
        return this.LIZ.getUnreadCount();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final long getUpdateTime() {
        return this.LIZ.getUpdatedTime();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final boolean hasMore() {
        return this.LIZ.hasMore();
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final boolean isConversationDissolved() {
        return this.LIZ.isDissolved();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final boolean isMember() {
        return this.LIZ.isMember();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final boolean isMute() {
        return this.LIZ.isMute();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final boolean isStickTop() {
        return this.LIZ.isStickTop();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final String getConversationId() {
        String conversationId = this.LIZ.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        return conversationId;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final Map<String, String> getCoreInfoExt() {
        ConversationCoreInfo coreInfo = this.LIZ.getCoreInfo();
        if (coreInfo != null) {
            return coreInfo.getExt();
        }
        return null;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final Long getDraftTime() {
        return Long.valueOf(this.LIZ.getDraftTime());
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final IMProxyMessage getLastMessage() {
        Message lastMessage = this.LIZ.getLastMessage();
        if (lastMessage != null) {
            return new C20441514ry(lastMessage);
        }
        return null;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final Map<String, String> getLocalExt() {
        Map<String, String> localExt = this.LIZ.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        return localExt;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final Map<String, String> getSettingInfoExt() {
        ConversationSettingInfo settingInfo = this.LIZ.getSettingInfo();
        if (settingInfo != null) {
            return settingInfo.getExt();
        }
        return null;
    }

    public final String toString() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final IMProxyConversation clone() {
        Conversation conversationM588clone = this.LIZ.m588clone();
        Intrinsics.checkNotNullExpressionValue(conversationM588clone, "clone(...)");
        return new IMProxyConversationImpl(conversationM588clone, this.LIZIZ);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final String getConversationNotice() {
        String notice;
        ConversationCoreInfo coreInfo = this.LIZ.getCoreInfo();
        if (coreInfo == null || (notice = coreInfo.getNotice()) == null) {
            return "";
        }
        return notice;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final IMProxyConversationSubInfo getConversationSubInfo() {
        ConversationSubInfo subInfo = this.LIZ.getSubInfo();
        C20399714lE c20399714lE = this.LIZJ;
        if (subInfo != null && (c20399714lE == null || !Intrinsics.areEqual(c20399714lE.LIZ, subInfo))) {
            this.LIZJ = new C20399714lE(subInfo);
        }
        return this.LIZJ;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final Map<String, String> getCoreInfoExtNotNull() {
        Map<String, String> ext;
        ConversationCoreInfo coreInfo = this.LIZ.getCoreInfo();
        if (coreInfo == null || (ext = coreInfo.getExt()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return ext;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final IMProxyConversationCoreInfo getConversationCoreInfo() {
        final int memberCount = this.LIZ.getMemberCount();
        ConversationCoreInfo coreInfo = this.LIZ.getCoreInfo();
        if (coreInfo != null) {
            final String name = coreInfo.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            final String icon = coreInfo.getIcon();
            Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
            final long owner = coreInfo.getOwner();
            final String notice = coreInfo.getNotice();
            if (notice == null) {
                notice = "";
            }
            return new IMProxyConversationCoreInfo(name, icon, memberCount, owner, notice) { // from class: X.0eeZ
                public final String LIZ;
                public final String LIZIZ;
                public final int LIZJ;
                public final long LIZLLL;
                public final String LJ;

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo
                public final String getConversationAvatarUrl() {
                    return this.LIZIZ;
                }

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo
                public final int getConversationMemberCount() {
                    return this.LIZJ;
                }

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo
                public final String getConversationName() {
                    return this.LIZ;
                }

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo
                public final String getNotice() {
                    return this.LJ;
                }

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo
                public final long getOwnerId() {
                    return this.LIZLLL;
                }

                {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(icon, "avatarUrl");
                    Intrinsics.checkNotNullParameter(notice, "notice");
                    this.LIZ = name;
                    this.LIZIZ = icon;
                    this.LIZJ = memberCount;
                    this.LIZLLL = owner;
                    this.LJ = notice;
                }
            };
        }
        final String str = "";
        final String str2 = "";
        final long j = 0;
        final String str3 = "";
        return new IMProxyConversationCoreInfo(str, str2, memberCount, j, str3) { // from class: X.0eeZ
            public final String LIZ;
            public final String LIZIZ;
            public final int LIZJ;
            public final long LIZLLL;
            public final String LJ;

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo
            public final String getConversationAvatarUrl() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo
            public final int getConversationMemberCount() {
                return this.LIZJ;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo
            public final String getConversationName() {
                return this.LIZ;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo
            public final String getNotice() {
                return this.LJ;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo
            public final long getOwnerId() {
                return this.LIZLLL;
            }

            {
                Intrinsics.checkNotNullParameter(str, "name");
                Intrinsics.checkNotNullParameter(str2, "avatarUrl");
                Intrinsics.checkNotNullParameter(str3, "notice");
                this.LIZ = str;
                this.LIZIZ = str2;
                this.LIZJ = memberCount;
                this.LIZLLL = j;
                this.LJ = str3;
            }
        };
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final List<IMProxyMember> getMemberList() {
        List<Member> members = this.LIZ.getMembers();
        if (members != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(members, 10));
            for (Member member : members) {
                Intrinsics.checkNotNull(member);
                arrayList.add(new C20407114mQ(member));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final StringBuilder getConversationDebugInfo() {
        String strJoinToString$default;
        ConversationUnreadCountInfo.ConversationUnreadCountType unreadCountType;
        Integer readBadgeCount;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("old unReadCount：");
        sb2.append(this.LIZ.getUnreadCount());
        sb2.append('\n');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("old readBadgeCount：");
        sb3.append(this.LIZ.getReadBadgeCount());
        sb3.append('\n');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("old badgeCount：");
        sb4.append(this.LIZ.getBadgeCount());
        sb4.append('\n');
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("new unReadCount：");
        ConversationUnreadCountInfo convUnreadCountInfo = this.LIZ.getConvUnreadCountInfo();
        if (convUnreadCountInfo != null && (!convUnreadCountInfo.LIZ.isEmpty())) {
            Collection<ConversationUnreadCountInfo.ConversationUnreadCount> unreadCountList = convUnreadCountInfo.getUnreadCountList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(unreadCountList, 10));
            for (ConversationUnreadCountInfo.ConversationUnreadCount conversationUnreadCount : unreadCountList) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("(type:");
                Integer badgeCount = null;
                if (conversationUnreadCount != null) {
                    unreadCountType = conversationUnreadCount.getUnreadCountType();
                } else {
                    unreadCountType = null;
                }
                sb6.append(unreadCountType);
                sb6.append(",readBadgeCount:");
                if (conversationUnreadCount != null) {
                    readBadgeCount = conversationUnreadCount.getReadBadgeCount();
                } else {
                    readBadgeCount = null;
                }
                sb6.append(readBadgeCount);
                sb6.append(",badgeCount:");
                if (conversationUnreadCount != null) {
                    badgeCount = conversationUnreadCount.getBadgeCount();
                }
                sb6.append(badgeCount);
                sb6.append(')');
                arrayList.add(StringBuilderCache.release(sb6));
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, ";", null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = "no data";
        }
        sb5.append(strJoinToString$default);
        sb.append(StringBuilderCache.release(sb5));
        return sb;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof IMProxyConversationImpl) {
            return Intrinsics.areEqual(this.LIZ, ((IMProxyConversationImpl) obj).LIZ);
        }
        return false;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final long getUnreadCountWithType(int i) {
        int iIntValue;
        ConversationUnreadCountInfo convUnreadCountInfo = this.LIZ.getConvUnreadCountInfo();
        if (convUnreadCountInfo != null) {
            ConversationUnreadCountInfo.ConversationUnreadCount unreadCount = convUnreadCountInfo.getUnreadCount(ConversationUnreadCountInfo.ConversationUnreadCountType.Companion.getType(i));
            int iIntValue2 = -1;
            if (unreadCount != null) {
                Integer badgeCount = unreadCount.getBadgeCount();
                if (badgeCount != null) {
                    iIntValue = badgeCount.intValue();
                } else {
                    iIntValue = -1;
                    if (unreadCount != null) {
                    }
                    if (iIntValue < 0 && iIntValue2 >= 0) {
                        long j = iIntValue - iIntValue2;
                        if (j < 0) {
                            return 0L;
                        }
                        return j;
                    }
                }
                Integer readBadgeCount = unreadCount.getReadBadgeCount();
                if (readBadgeCount != null) {
                    iIntValue2 = readBadgeCount.intValue();
                }
                return iIntValue < 0 ? -1L : -1L;
            }
            return -1L;
        }
        return -1L;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    public final void queryMemberList(IMProxyCallback<List<IMProxyMember>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IConversationListModel iConversationListModel = this.LIZIZ.get();
        if (iConversationListModel != null) {
            iConversationListModel.queryMemberList(this.LIZ.getConversationId(), C1101110eeQ.LIZIZ(callback, AFLambdaS381S0000000_23.get$arr$(106)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1100310ed8 LIZIZ(int r5) {
        /*
            r4 = this;
            com.bytedance.im.core.model.Conversation r0 = r4.LIZ
            com.bytedance.im.core.model.ConversationUnreadCountInfo r1 = r0.getConvUnreadCountInfo()
            r3 = -1
            if (r1 == 0) goto L3b
            com.bytedance.im.core.model.ConversationUnreadCountInfo$ConversationUnreadCountType$Companion r0 = com.bytedance.im.core.model.ConversationUnreadCountInfo.ConversationUnreadCountType.Companion
            com.bytedance.im.core.model.ConversationUnreadCountInfo$ConversationUnreadCountType r0 = r0.getType(r5)
            com.bytedance.im.core.model.ConversationUnreadCountInfo$ConversationUnreadCount r1 = r1.getUnreadCount(r0)
            if (r1 == 0) goto L37
            java.lang.Integer r0 = r1.getBadgeCount()
            if (r0 == 0) goto L37
            int r2 = r0.intValue()
        L1f:
            java.lang.Integer r0 = r1.getReadBadgeCount()
            if (r0 == 0) goto L29
            int r3 = r0.intValue()
        L29:
            if (r2 < 0) goto L35
            if (r3 < 0) goto L35
            int r1 = r2 - r3
        L2f:
            X.0ed8 r0 = new X.0ed8
            r0.<init>(r5, r2, r3, r1)
            return r0
        L35:
            r1 = 0
            goto L2f
        L37:
            r2 = -1
            if (r1 == 0) goto L29
            goto L1f
        L3b:
            X.0ed8 r0 = new X.0ed8
            r0.<init>(r5, r3, r3, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyConversationImpl.LIZIZ(int):X.0ed8");
    }

    public IMProxyConversationImpl(Conversation conversation, WeakReference<IConversationListModel> weakRefConvList) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(weakRefConvList, "weakRefConvList");
        this.LIZ = conversation;
        this.LIZIZ = weakRefConvList;
    }
}

package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC1834280xix;
import X.C0FF8;
import X.C0FQE;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1753040vbv;
import X.C1753050vbw;
import X.C1753060vbx;
import X.C1753070vby;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C387380F0r;
import X.C394770FTc;
import X.C522410KUa;
import X.C559630LqQ;
import X.C568800MCl;
import X.C969580bEH;
import X.C972860bJZ;
import X.InterfaceC1710080uUd;
import X.InterfaceC1753080vbz;
import X.InterfaceC1866510yYw;
import X.InterfaceC371120Ea3;
import X.InterfaceC969590bEI;
import Y.ACallableS400S0100000_13;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.im.abtest.GroupMemberConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.ImFetchGroupMemberSyncSetting;
import com.ss.android.ugc.aweme.im.abtest.ImGroupChatMonitorSampleSetting;
import com.ss.android.ugc.aweme.im.abtest.ImGroupMemberBusinessConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.ImGroupMemberRealTimeUpdateSetting;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupMemberVersionExp;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupMemberTagSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.setting.ImFetchUserCheckUidFixSettings;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.ALambdaS13S3100000_36;
import kotlin.jvm.internal.ALambdaS199S1100000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes29.dex */
public final class GroupMemberManager {
    public static volatile boolean LJIIIIZZ;
    public static final GroupMemberManager LIZ = new GroupMemberManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(703));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(704));
    public static final ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC1753080vbz>> LIZLLL = new ConcurrentHashMap<>();
    public static final CopyOnWriteArraySet<String> LJ = new CopyOnWriteArraySet<>();
    public static ConcurrentHashMap<String, Long> LJFF = new ConcurrentHashMap<>();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(638));
    public static final Map<String, C972860bJZ> LJII = new ConcurrentHashMap();
    public static final Map<String, C394770FTc> LJIIIZ = new ConcurrentHashMap();
    public static final C969580bEH LJIIJ = new InterfaceC969590bEI() { // from class: X.0bEH
        @Override // X.InterfaceC969590bEI
        public final void LIZ(List<? extends IMUser> userList) {
            List mutableList;
            List mutableList2;
            Intrinsics.checkNotNullParameter(userList, "userList");
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (IMUser iMUser : userList) {
                linkedHashMap.put(Long.valueOf(C522410KUa.LJ(iMUser.getUid())), iMUser);
            }
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            Set setKeySet = GroupMemberManager.LJIJJ().keySet();
            if (setKeySet != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) setKeySet);
            } else {
                mutableList = null;
            }
            if (mutableList != null) {
                for (Object obj : mutableList) {
                    GroupMemberManager groupMemberManager2 = GroupMemberManager.LIZ;
                    List<IMMember> list = (List) GroupMemberManager.LJIJJ().get(obj);
                    if (list != null) {
                        for (IMMember iMMember : list) {
                            long uid = iMMember.getUid();
                            if (uid > 0) {
                                IMUser iMUser2 = (IMUser) linkedHashMap.get(Long.valueOf(uid));
                                if (iMMember.getImUser() != null && iMUser2 != null) {
                                    iMMember.setImUser(iMUser2);
                                }
                            }
                        }
                    }
                }
            }
            GroupMemberManager groupMemberManager3 = GroupMemberManager.LIZ;
            Set setKeySet2 = GroupMemberManager.LJIJJLI().keySet();
            if (setKeySet2 != null && (mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) setKeySet2)) != null) {
                for (Object obj2 : mutableList2) {
                    GroupMemberManager groupMemberManager4 = GroupMemberManager.LIZ;
                    IMMember iMMember2 = (IMMember) GroupMemberManager.LJIJJLI().get(obj2);
                    if (iMMember2 != null) {
                        long uid2 = iMMember2.getUid();
                        if (uid2 > 0) {
                            IMUser iMUser3 = (IMUser) linkedHashMap.get(Long.valueOf(uid2));
                            if (iMMember2 != null && iMMember2.getImUser() != null && iMUser3 != null) {
                                iMMember2.setImUser(iMUser3);
                            }
                        }
                    }
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "onUpdateUserList cost time: " + (jCurrentTimeMillis2 - jCurrentTimeMillis), null);
        }
    };
    public static final GroupMemberManager$conversationListObserver$1 LJIIJJI = new InterfaceC1710080uUd() { // from class: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$conversationListObserver$1
        @Override // com.bytedance.im.core.model.IConversationObserver
        public final int getSortSeq() {
            return -100;
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onCreateConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onPreloadMember(Map map) {
            IConversationObserver.CC.$default$onPreloadMember(this, map);
        }

        @Override // com.bytedance.im.core.model.IConversationListObserver
        public final /* synthetic */ void onQueryConversationPage(List list, boolean z, long j, String str, TraceLog traceLog) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
            IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationListObserver
        public final /* synthetic */ void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
            IConversationListObserver.CC.$default$onUpdateConversation2(this, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
            IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
        }

        public static void LIZ(Function0 run) {
            Intrinsics.checkNotNullParameter(run, "run");
            if (IMGroupMemberVersionExp.INSTANCE.isEnable()) {
                run.invoke();
                return;
            }
            GlobalScope globalScope = GlobalScope.INSTANCE;
            ImThreadManager imThreadManager = ImThreadManager.LIZ;
            BuildersKt__Builders_commonKt.launch$default(globalScope, ImThreadManager.LIZIZ(), null, new GroupMemberManager$conversationListObserver$1$updateGroupMemberMap$1(run, null), 2, null);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onLeaveConversation(Conversation conversation) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            if (GroupMemberManager.LJIL(conversation.getConversationId())) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "not group", null);
                return;
            }
            InterfaceC1866510yYw interfaceC1866510yYwLJIJJ = GroupMemberManager.LJIJJ();
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            interfaceC1866510yYwLJIJJ.remove(conversationId);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onAddMembers(List<? extends Member> memberList) {
            Intrinsics.checkNotNullParameter(memberList, "memberList");
            if (memberList.isEmpty()) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "empty", null);
                return;
            }
            String conversationId = memberList.get(0).getConversationId();
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            if (GroupMemberManager.LJIL(conversationId)) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "not group", null);
                return;
            }
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId: ");
            sb.append(conversationId);
            sb.append(", onAddMembers memberList.size = ");
            sb.append(memberList.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            InterfaceC1866510yYw interfaceC1866510yYwLJIJJ = GroupMemberManager.LJIJJ();
            Intrinsics.checkNotNull(conversationId);
            if (interfaceC1866510yYwLJIJJ.get(conversationId) != null) {
                groupMemberManager.LIZIZ(conversationId, memberList);
            } else {
                if (!IMGroupMemberVersionExp.INSTANCE.isEnable()) {
                    return;
                }
                LIZ(new ALambdaS199S1100000_23((List) memberList, (List<? extends Member>) conversationId, (String) 5));
            }
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onRemoveMembers(List<? extends Member> memberList) {
            Intrinsics.checkNotNullParameter(memberList, "memberList");
            if (memberList.isEmpty()) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "empty", null);
                return;
            }
            String conversationId = memberList.get(0).getConversationId();
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            if (GroupMemberManager.LJIL(conversationId)) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "not group", null);
                return;
            }
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conId: ");
            sb.append(conversationId);
            sb.append(", onRemoveMembers memberList.size = ");
            sb.append(memberList.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            InterfaceC1866510yYw interfaceC1866510yYwLJIJJ = GroupMemberManager.LJIJJ();
            Intrinsics.checkNotNull(conversationId);
            if (interfaceC1866510yYwLJIJJ.get(conversationId) != null) {
                groupMemberManager.LJJII(conversationId, memberList);
            } else {
                if (!((Boolean) ImGroupMemberRealTimeUpdateSetting.LIZ.getValue()).booleanValue()) {
                    return;
                }
                LIZ(new ALambdaS854S0100000_23(memberList, (List<? extends Member>) 416));
            }
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onUpdateMembers(List<? extends Member> memberList) {
            Object next;
            Object next2;
            Intrinsics.checkNotNullParameter(memberList, "memberList");
            if (memberList.isEmpty()) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "empty", null);
                return;
            }
            String conversationId = memberList.get(0).getConversationId();
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            if (GroupMemberManager.LJIL(conversationId)) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "not group", null);
                return;
            }
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId: ");
            sb.append(conversationId);
            sb.append(", onUpdateMembers memberList.size = ");
            sb.append(memberList.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            InterfaceC1866510yYw interfaceC1866510yYwLJIJJ = GroupMemberManager.LJIJJ();
            Intrinsics.checkNotNull(conversationId);
            if (interfaceC1866510yYwLJIJJ.get(conversationId) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateMemberToCache2, cId: ");
                sb2.append(conversationId);
                sb2.append(", size: ");
                sb2.append(Integer.valueOf(memberList.size()));
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                if (conversationId != null && conversationId.length() != 0 && !memberList.isEmpty()) {
                    List list = (List) GroupMemberManager.LJIJJ().get(conversationId);
                    if (list != null && !list.isEmpty()) {
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                        boolean z = false;
                        for (Member member : memberList) {
                            if (IMGroupMemberVersionExp.INSTANCE.isEnable()) {
                                Iterator it = mutableList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (((IMMember) next).getUid() == member.getUid()) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                IMMember iMMember = (IMMember) next;
                                if (iMMember == null) {
                                    iMMember = new IMMember();
                                }
                                iMMember.setMember(member);
                                mutableList.add(iMMember);
                                z = true;
                            } else {
                                Iterator it2 = mutableList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                        if (((IMMember) next2).getUid() == member.getUid()) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                IMMember iMMember2 = (IMMember) next2;
                                if (iMMember2 != null) {
                                    iMMember2.setMember(member);
                                }
                            }
                        }
                        if (z) {
                            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) GroupMemberManager.LJJIIJZLJL(mutableList));
                        }
                        groupMemberManager.getClass();
                        GroupMemberManager.LJJIII("updateMemberToCache2", conversationId, null, mutableList, true);
                        return;
                    }
                    IMLog2.LJIIJ(iMModuleTag, "cache list is null", null);
                    return;
                }
                IMLog2.LJIIJ(iMModuleTag, "params error", null);
                return;
            }
            if (((Boolean) ImGroupMemberRealTimeUpdateSetting.LIZ.getValue()).booleanValue()) {
                LIZ(new ALambdaS199S1100000_23((List) memberList, (List<? extends Member>) conversationId, (String) 7));
            }
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            if (GroupMemberManager.LJIL(conversation.getConversationId())) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "not group", null);
            } else {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "onDeleteConversation", null);
            }
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onUpdateConversation(Conversation conversation, int i) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            if (GroupMemberManager.LJIL(conversation.getConversationId())) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "not group", null);
                return;
            }
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdateConversation, reason: ");
            sb.append(i);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onLoadMember2(String conversationId, List<? extends Member> list) {
            Integer numValueOf;
            Integer numValueOf2;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            if (GroupMemberManager.LJIL(conversationId)) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "not group", null);
                return;
            }
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId: ");
            sb.append(conversationId);
            sb.append(", onLoadMember, size: ");
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (GroupMemberManager.LJIJJ().get(conversationId) != null) {
                if (list == null) {
                    IMLog2.LJIIJ(iMModuleTag, "onLoadMember, memberList is null", null);
                    return;
                }
                if (list.isEmpty()) {
                    IMLog2.LJIIJ(iMModuleTag, "onLoadMember, memberList is empty", null);
                    return;
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLoadMember, size: ");
                sb2.append(Integer.valueOf(list.size()));
                sb2.append(", memberCount: ");
                if (conversationLJII != null) {
                    numValueOf2 = Integer.valueOf(conversationLJII.getMemberCount());
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                if (conversationLJII == null || conversationLJII.getMemberCount() != list.size()) {
                    IMLog2.LIZJ(iMModuleTag, "count error");
                    if (!IMGroupMemberVersionExp.INSTANCE.isEnable()) {
                        IMLog2.LIZJ(iMModuleTag, "count error return");
                        return;
                    }
                }
                Pair pairLIZLLL = GroupMemberManager.LIZLLL(conversationId, "onLoadMember", list);
                List list2 = (List) pairLIZLLL.getSecond();
                boolean zBooleanValue = ((Boolean) pairLIZLLL.getFirst()).booleanValue();
                groupMemberManager.getClass();
                GroupMemberManager.LJJIII("onLoadMember2", conversationId, null, list2, zBooleanValue);
                return;
            }
            if (((Boolean) ImGroupMemberRealTimeUpdateSetting.LIZ.getValue()).booleanValue()) {
                LIZ(new ALambdaS199S1100000_23((List) list, (List<? extends Member>) conversationId, (String) 6));
            }
        }
    };

    public static InterfaceC1866510yYw LJIJJ() {
        return (InterfaceC1866510yYw) LIZIZ.getValue();
    }

    public static InterfaceC1866510yYw LJIJJLI() {
        return (InterfaceC1866510yYw) LIZJ.getValue();
    }

    public static void LIZ() {
        if (!LJIIIIZZ) {
            C1723450uqC.LIZ().LIZ(LJIIJJI);
            if (((GroupMemberConfigSetting) ImGroupMemberBusinessConfigSetting.LIZIZ.getValue()).getRealTimeUpdateUser() == 1) {
                C969580bEH i = LJIIJ;
                IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                Intrinsics.checkNotNullParameter(i, "i");
                IMUserRepository.LJIIL.add(i);
            }
        }
        LJIIIIZZ = true;
    }

    public static List LJIIJ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return LJIILIIL(conversationId, null, false);
    }

    public static List LJJ(List list) {
        if (((GroupMemberConfigSetting) ImGroupMemberBusinessConfigSetting.LIZIZ.getValue()).getReturnListOpt() == 1) {
            if (list != null) {
                return CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            }
            return null;
        }
        return list;
    }

    public static final long LJJIIZ(Member member) {
        if (member != null) {
            if (member.getRole() == GroupRole.OWNER.getValue()) {
                return 100 * member.getSortOrder();
            }
            return member.getSortOrder();
        }
        return 0L;
    }

    public static boolean LJIL(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (!TextUtils.isEmpty(str)) {
            if ((conversationLJII == null || conversationLJII.isGroupChat()) && C1754620veT.LJ(str) <= 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJJIIJZLJL(java.util.Collection r2) {
        /*
            if (r2 == 0) goto L18
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L12
            com.ss.android.ugc.aweme.im.group.api.exp.IMGroupMemberVersionExp r0 = com.ss.android.ugc.aweme.im.group.api.exp.IMGroupMemberVersionExp.INSTANCE
            boolean r0 = r0.isEnable()
            if (r0 == 0) goto L1d
            if (r2 == 0) goto L18
        L12:
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r2)
            if (r0 != 0) goto L1c
        L18:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L1c:
            return r0
        L1d:
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r2)
            Y.AComparatorS62S0000000_8 r1 = new Y.AComparatorS62S0000000_8
            r0 = 16
            r1.<init>(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.sortedWith(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJJIIJZLJL(java.util.Collection):java.util.List");
    }

    public static List LJIJ(List list) {
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(String.valueOf(((Member) it.next()).getUid()));
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LJ = "GroupMemberManager-getIMMemberList";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZJ = arrayList2;
        IMUserRepository.LJIILLIIL(userRequestParam, null);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Member member = (Member) list.get(i);
            IMMember iMMember = new IMMember();
            C0FF8 c0ff82 = new C0FF8();
            c0ff82.LIZ.LIZ = String.valueOf(member.getUid());
            c0ff82.LIZ.LIZIZ = member.getSecUid();
            c0ff82.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam2 = c0ff82.LIZ;
            userRequestParam2.LJ = "GroupManager-getIMMemberList";
            iMMember.setImUser(IMUserRepository.LJJIFFI(userRequestParam2));
            iMMember.setMember(member);
            if (member.getRole() == GroupRole.OWNER.getValue()) {
                arrayList.add(0, iMMember);
            } else {
                arrayList.add(iMMember);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v74, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember] */
    /* JADX WARN: Type inference failed for: r4v88, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.lang.Object] */
    public static IMMember LJIIIZ(C1753050vbw params) {
        String strLJLI;
        T next;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        UserRequestParam.Scene scene;
        boolean z5;
        Intrinsics.checkNotNullParameter(params, "params");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.LIZ);
        if (conversationLJII != null) {
            strLJLI = ConversationExtKt.LJLI(conversationLJII);
        } else {
            strLJLI = null;
        }
        if (conversationLJII == null || !conversationLJII.isThreadChat() || strLJLI == null) {
            strLJLI = params.LIZ;
        }
        long j = params.LIZIZ;
        String str = params.LIZJ;
        if (str == null) {
            str = "";
        }
        Function1<? super IMMember, Unit> function1 = params.LIZLLL;
        Long lValueOf = Long.valueOf(j);
        if (lValueOf != null && lValueOf.longValue() > 0) {
            if (strLJLI != null && !LJIL(strLJLI)) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                List list = (List) LJIJJ().get(strLJLI);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            Member member = ((IMMember) next).getMember();
                            if (member != null && member.getUid() == j) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                } else {
                    next = 0;
                }
                objectRef.element = next;
                String strLJ = LJ(j, strLJLI);
                if (objectRef.element == 0) {
                    objectRef.element = LJIJJLI().get(strLJ);
                }
                T t2 = objectRef.element;
                if (t2 != 0 && ((IMMember) t2).getImUser() == null && ImGroupMemberTagSetting.LIZ().getEnable()) {
                    IMMember iMMember = (IMMember) objectRef.element;
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(j);
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                    c0ff8.LIZ.LJII = !ImFetchUserCheckUidFixSettings.LIZ();
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "GroupMemberManager-getGroupMember2";
                    iMMember.setImUser(IMUserRepository.LJIILJJIL(userRequestParam, null));
                }
                T t3 = objectRef.element;
                if (t3 != 0 && ((IMMember) t3).getImUser() != null) {
                    if (function1 != null) {
                        function1.invoke(objectRef.element);
                    }
                    return (IMMember) objectRef.element;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strLIZ = C0FQE.LIZ();
                boolean zLJFF = C568800MCl.LJFF();
                Ref.LongRef longRef = new Ref.LongRef();
                Ref.LongRef longRef2 = new Ref.LongRef();
                if (!zLJFF) {
                    if (objectRef.element == 0) {
                        objectRef.element = new IMMember();
                    }
                    if (((IMMember) objectRef.element).getMember() == null) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Member memberLJIJJLI = C1754620veT.LIZ(strLJLI).LJIJJLI(String.valueOf(j));
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getGroupMemberSync conId: ");
                        sb.append(strLJLI);
                        sb.append(" costTIme: ");
                        long j2 = jCurrentTimeMillis3 - jCurrentTimeMillis2;
                        sb.append(j2);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        Pair pair = new Pair(memberLJIJJLI, Long.valueOf(j2));
                        ((IMMember) objectRef.element).setMember((Member) pair.getFirst());
                        longRef2.element = ((Number) pair.getSecond()).longValue();
                    }
                    IMUser imUser = ((IMMember) objectRef.element).getImUser();
                    if (imUser == null) {
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        if (((Boolean) ImFetchGroupMemberSyncSetting.LIZ.getValue()).booleanValue()) {
                            scene = UserRequestParam.Scene.CACHE_DB;
                        } else {
                            scene = UserRequestParam.Scene.CACHE_DB_NET;
                        }
                        C0FF8 c0ff82 = new C0FF8();
                        c0ff82.LIZ.LIZ = String.valueOf(j);
                        c0ff82.LIZIZ(scene);
                        c0ff82.LIZ.LJII = !ImFetchUserCheckUidFixSettings.LIZ();
                        UserRequestParam userRequestParam2 = c0ff82.LIZ;
                        userRequestParam2.LJ = "GroupMemberManager-getIMUser3";
                        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam2);
                        if (iMUserLJJ == null) {
                            C1753040vbv c1753040vbv = C1753040vbv.LIZIZ;
                            String strValueOf = String.valueOf(j);
                            c1753040vbv.getClass();
                            C1753040vbv.LIZJ(SyncSampleEntry.TYPE, strValueOf);
                        }
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_MEMBER;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("uid:");
                        sb2.append(j);
                        sb2.append(", sync imuser is null: ");
                        if (iMUserLJJ == null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        sb2.append(z5);
                        sb2.append(", scene: ");
                        sb2.append(scene);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        Pair pair2 = new Pair(iMUserLJJ, Long.valueOf(jCurrentTimeMillis5 - jCurrentTimeMillis4));
                        imUser = (IMUser) pair2.getFirst();
                        ((IMMember) objectRef.element).setImUser(imUser);
                        longRef.element = ((Number) pair2.getSecond()).longValue();
                    }
                    IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_MEMBER;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fetch cId: ");
                    sb3.append(strLJLI);
                    sb3.append(", uid:");
                    sb3.append(j);
                    sb3.append(", source: ");
                    sb3.append(str);
                    sb3.append(", isMainThread: ");
                    sb3.append(zLJFF);
                    sb3.append(", imUserComplete: ");
                    if (imUser != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb3.append(z2);
                    sb3.append(", imMemberComplete: ");
                    if (((IMMember) objectRef.element).getMember() != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    sb3.append(z3);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    if (((IMMember) objectRef.element).getImUser() != null) {
                        C1753040vbv c1753040vbv2 = C1753040vbv.LIZIZ;
                        boolean zLJFF2 = C568800MCl.LJFF();
                        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (imUser != null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        c1753040vbv2.LIZIZ(jCurrentTimeMillis6, longRef2.element, longRef.element, strLJLI, str, zLJFF2, z4);
                        LJJIJIIJI((IMMember) objectRef.element, strLJLI, strLIZ);
                        if (function1 != null) {
                            function1.invoke(objectRef.element);
                        }
                        return (IMMember) objectRef.element;
                    }
                }
                synchronized (C394770FTc.class) {
                    Map<String, C394770FTc> map = LJIIIZ;
                    C394770FTc c394770FTc = (C394770FTc) ((ConcurrentHashMap) map).get(strLJ);
                    if (c394770FTc == null) {
                        c394770FTc = new C394770FTc();
                        ((ConcurrentHashMap) map).put(strLJ, c394770FTc);
                        IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "new memberCallbackInfo", null);
                    }
                    if (function1 != null) {
                        c394770FTc.LIZ.add(function1);
                    }
                    z = c394770FTc.LIZIZ;
                    c394770FTc.LIZIZ = true;
                    IMModuleTag iMModuleTag4 = IMModuleTag.GROUP_MEMBER;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("addQueryMember key: ");
                    sb4.append(strLJ);
                    sb4.append(" source: ");
                    sb4.append(str);
                    sb4.append(", isFetching: ");
                    sb4.append(z);
                    IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                }
                if (!z) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new GroupMemberManager$getGroupMember2$2(objectRef, longRef2, longRef, strLJLI, str, jCurrentTimeMillis, j, zLJFF, strLIZ, strLJ, null), 2, null);
                }
                return (IMMember) objectRef.element;
            }
            if (function1 != null) {
                function1.invoke(null);
            }
            return null;
        }
        C559630LqQ.LJFF("uid invalid", false, false, true, 4);
        if (function1 != null) {
            function1.invoke(null);
        }
        return null;
    }

    public static List LJIIL(String conversationId, Function1 function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return LJIILIIL(conversationId, function1, false);
    }

    public static String LJ(long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(String conversationId, final Function1 function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
        conversationModelImplLIZ.LJIJJ().LLJJJIL(conversationModelImplLIZ.LIZIZ, new IRequestListener<List<? extends Member>>() { // from class: X.0Lsf
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                Function1<List<? extends IMMember>, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(null);
                }
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends Member> list) {
                Task taskCall = Task.call(new ACallableS400S0100000_13(list, 15), (Executor) GroupMemberManager.LJI.getValue());
                final Function1<List<? extends IMMember>, Unit> function12 = function1;
                taskCall.continueWith(new Continuation() { // from class: X.02hX
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        Function1<List<? extends IMMember>, Unit> function13;
                        if (task.isCompleted() && (function13 = function12) != 0) {
                            function13.invoke(task.getResult());
                        }
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        });
    }

    public static void LJIIZILJ(String conversationId, Function1 callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJIILIIL(conversationId, new ALambdaS892S0100000_8(callback, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 253), false);
    }

    public static void LJJI(String conversationId, InterfaceC1753080vbz observer) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC1753080vbz>> concurrentHashMap = LIZLLL;
        CopyOnWriteArraySet<InterfaceC1753080vbz> copyOnWriteArraySet = concurrentHashMap.get(conversationId);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            concurrentHashMap.put(conversationId, copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(observer);
    }

    public static void LJJIIZI(String conversationId, InterfaceC1753080vbz observer) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(observer, "observer");
        CopyOnWriteArraySet<InterfaceC1753080vbz> copyOnWriteArraySet = LIZLLL.get(conversationId);
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.remove(observer);
        }
    }

    public static void LIZJ(String str, List list) {
        Integer numValueOf;
        List<Function1> mutableList;
        String simpleName;
        CopyOnWriteArrayList<Function1<List<? extends IMMember>, Unit>> copyOnWriteArrayList;
        CopyOnWriteArrayList<Function1<List<? extends IMMember>, Unit>> copyOnWriteArrayList2;
        synchronized (C972860bJZ.class) {
            Map<String, C972860bJZ> map = LJII;
            C972860bJZ c972860bJZ = (C972860bJZ) ((ConcurrentHashMap) map).get(str);
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callbackMemberListListener, callback: ");
            if (c972860bJZ == null || (copyOnWriteArrayList2 = c972860bJZ.LIZ) == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(copyOnWriteArrayList2.size());
            }
            sb.append(numValueOf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (c972860bJZ == null || (copyOnWriteArrayList = c972860bJZ.LIZ) == null) {
                mutableList = null;
                if (c972860bJZ != null) {
                }
            } else {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) copyOnWriteArrayList);
            }
            c972860bJZ.LIZIZ = false;
            CopyOnWriteArrayList<Function1<List<? extends IMMember>, Unit>> copyOnWriteArrayList3 = c972860bJZ.LIZ;
            if (copyOnWriteArrayList3 != null) {
                copyOnWriteArrayList3.clear();
            }
        }
        if (mutableList != null) {
            for (Function1 function1 : mutableList) {
                IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_MEMBER;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("callbackMemberListListener, callback: ");
                if (function1 != null) {
                    simpleName = function1.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb2.append(simpleName);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                if (function1 != null) {
                    function1.invoke(list);
                }
            }
        }
    }

    public final void LIZIZ(String str, List<? extends Member> list) {
        Integer numValueOf;
        Object next;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMemberToCache2, cId: ");
        sb.append(str);
        sb.append(", size: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
            List list2 = (List) LJIJJ().get(str);
            if (list2 == null) {
                IMLog2.LJIIJ(iMModuleTag, "cache list is null", null);
                return;
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
            if (mutableList == null) {
                mutableList = new ArrayList();
            }
            boolean z = false;
            for (Member member : list) {
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((IMMember) next).getUid() == member.getUid()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IMMember iMMember = (IMMember) next;
                if (iMMember == null) {
                    IMMember iMMember2 = new IMMember();
                    iMMember2.setMember(member);
                    if (member.getRole() == GroupRole.OWNER.getValue()) {
                        mutableList.add(0, iMMember2);
                    } else {
                        mutableList.add(iMMember2);
                    }
                    z = true;
                } else {
                    iMMember.setMember(member);
                }
            }
            if (z) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LJJIIJZLJL(mutableList));
            }
            getClass();
            LJJIII("addMemberToCache2", str, null, mutableList, true);
            return;
        }
        IMLog2.LJIIJ(iMModuleTag, "params error", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJI(long r12, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends com.ss.android.ugc.aweme.im.service.model.IMUser, java.lang.Long>> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getIMUser$1
            if (r0 == 0) goto Lad
            r7 = r14
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getIMUser$1 r7 = (com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getIMUser$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lad
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r9 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 1
            if (r0 == 0) goto L71
            if (r0 != r6) goto Lb4
            long r2 = r7.J$2
            long r4 = r7.J$1
            long r12 = r7.J$0
            kotlin.ResultKt.throwOnFailure(r9)
        L28:
            if (r9 != 0) goto L38
            X.0vbv r0 = X.C1753040vbv.LIZIZ
            java.lang.String r1 = java.lang.String.valueOf(r12)
            r0.getClass()
            java.lang.String r0 = "async"
            X.C1753040vbv.LIZJ(r0, r1)
        L38:
            long r0 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r10 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_MEMBER
            java.lang.StringBuilder r8 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r7 = "getIMUser cost time: "
            r8.append(r7)
            long r2 = r2 - r4
            r8.append(r2)
            java.lang.String r2 = ", "
            r8.append(r2)
            long r0 = r0 - r4
            r8.append(r0)
            java.lang.String r2 = ", async imuser is null: "
            r8.append(r2)
            if (r9 == 0) goto L5c
            r6 = 0
        L5c:
            r8.append(r6)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r8)
            r2 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r10, r3, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r2.<init>(r9, r0)
            return r2
        L71:
            kotlin.ResultKt.throwOnFailure(r9)
            long r4 = java.lang.System.currentTimeMillis()
            long r2 = java.lang.System.currentTimeMillis()
            X.0FF8 r9 = new X.0FF8
            r9.<init>()
            java.lang.String r1 = java.lang.String.valueOf(r12)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r9.LIZ
            r0.LIZ = r1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r0 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.CACHE_DB_NET
            r9.LIZIZ(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.setting.ImFetchUserCheckUidFixSettings.LIZ()
            r1 = r0 ^ 1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r9.LIZ
            r0.LJII = r1
            java.lang.String r1 = "GroupMemberManager-getIMUser2"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r9.LIZ
            r0.LJ = r1
            r7.J$0 = r12
            r7.J$1 = r4
            r7.J$2 = r2
            r7.label = r6
            java.lang.Object r9 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIJJLI(r0, r7)
            if (r9 != r8) goto L28
            return r8
        Lad:
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getIMUser$1 r7 = new com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getIMUser$1
            r7.<init>(r11, r14)
            goto L12
        Lb4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJIJI(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(java.lang.String r8, java.util.List<? extends com.bytedance.im.core.model.Member> r9) {
        /*
            r7 = this;
            if (r8 == 0) goto L4f
            int r0 = r8.length()
            if (r0 == 0) goto L4f
            r0 = 0
        L9:
            r2 = 0
            if (r0 != 0) goto L98
            if (r9 == 0) goto L98
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto L98
            X.0yYw r0 = LJIJJ()
            java.lang.Object r6 = r0.get(r8)
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L90
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L90
            if (r9 == 0) goto L57
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r9, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r9.iterator()
        L37:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r2.next()
            com.bytedance.im.core.model.Member r0 = (com.bytedance.im.core.model.Member) r0
            long r0 = r0.getUid()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.add(r0)
            goto L37
        L4f:
            r0 = 1
            goto L9
        L51:
            java.util.HashSet r5 = kotlin.collections.CollectionsKt.toHashSet(r3)
            if (r5 != 0) goto L5c
        L57:
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
        L5c:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r6 == 0) goto L85
            java.util.Iterator r3 = r6.iterator()
        L67:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L85
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember r2 = (com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember) r2
            long r0 = r2.getUid()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r5.contains(r0)
            if (r0 != 0) goto L67
            r4.add(r2)
            goto L67
        L85:
            java.lang.String r2 = "removeMemberFromCache2"
            r1 = 1
            r7.getClass()
            r0 = 0
            LJJIII(r2, r8, r0, r4, r1)
            return
        L90:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_MEMBER
            java.lang.String r0 = "cache list is null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r2)
            return
        L98:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_MEMBER
            java.lang.String r0 = "params error"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJJII(java.lang.String, java.util.List):void");
    }

    public static IMMember LJI(long j, String conversationId, String source) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(source, "source");
        return LJIILL(j, null, conversationId, source);
    }

    public static void LJIIJJI(String conversationId, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LJIILIIL(conversationId, function1, z);
    }

    public static Object LJIILJJIL(String conversationId, boolean z, kotlin.coroutines.Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        Function1<List<? extends IMMember>, Unit> function1 = new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getGroupMemberListSuspend$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                List<? extends IMMember> list2 = list;
                kotlin.coroutines.Continuation<List<? extends IMMember>> continuation2 = safeContinuation;
                Result.m1866constructorimpl(list2);
                continuation2.resumeWith(list2);
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LJIILIIL(conversationId, function1, z);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List LJIILIIL(String str, final Function1 function1, boolean z) {
        String strLJLI;
        boolean z2;
        boolean z3;
        String simpleName;
        String simpleName2;
        final String str2 = str;
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        if (conversationLJII != null) {
            strLJLI = ConversationExtKt.LJLI(conversationLJII);
        } else {
            strLJLI = null;
        }
        if (conversationLJII != null && conversationLJII.isThreadChat()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && strLJLI != null) {
            str2 = strLJLI;
        }
        List list = (List) LJIJJ().get(str2);
        if (z) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGroupMemberListAndImUser2 callback: ");
            if (function1 != null) {
                simpleName2 = function1.getClass().getSimpleName();
            } else {
                simpleName2 = null;
            }
            sb.append(simpleName2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return LJJ(LJIILIIL(str2, new ALambdaS134S1100000_8(str2, (String) function1, (Function1<? super List<? extends IMMember>, Unit>) 9), false));
        }
        final String strLIZ = C0FQE.LIZ();
        if (list == null) {
            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_MEMBER;
            IMLog2.LJIIJ(iMModuleTag2, "addMemberListListener", null);
            synchronized (C972860bJZ.class) {
                Map<String, C972860bJZ> map = LJII;
                C972860bJZ c972860bJZ = (C972860bJZ) ((ConcurrentHashMap) map).get(str2);
                if (c972860bJZ == null) {
                    c972860bJZ = new C972860bJZ();
                    ((ConcurrentHashMap) map).put(str2, c972860bJZ);
                }
                if (function1 != null) {
                    c972860bJZ.LIZ.add(function1);
                }
                z3 = c972860bJZ.LIZIZ;
                c972860bJZ.LIZIZ = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addMemberListListener, isFetching: ");
                sb2.append(z3);
                sb2.append(", scene: ");
                if (function1 == null) {
                    simpleName = null;
                } else {
                    simpleName = function1.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            }
            if (!z3) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C1754620veT.LIZ(str2).LJIJJ().V0(new IRequestListener<List<? extends Member>>() { // from class: X.0FE3
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        String simpleName3;
                        IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "queryMemberList error", null);
                        C1753040vbv c1753040vbv = C1753040vbv.LIZIZ;
                        String str3 = str2;
                        Function1<List<? extends IMMember>, Unit> function12 = function1;
                        if (function12 != null) {
                            simpleName3 = function12.getClass().getSimpleName();
                        } else {
                            simpleName3 = null;
                        }
                        c1753040vbv.LJ(-1, str3, simpleName3, System.currentTimeMillis() - jCurrentTimeMillis, false);
                        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                        GroupMemberManager.LIZJ(str2, null);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<? extends Member> list2) {
                        Integer numValueOf;
                        boolean z4;
                        String simpleName3;
                        int size;
                        List<? extends Member> list3 = list2;
                        IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_MEMBER;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("queryMemberList onSuccess, conId: ");
                        sb3.append(str2);
                        sb3.append(", size: ");
                        if (list3 != null) {
                            numValueOf = Integer.valueOf(list3.size());
                        } else {
                            numValueOf = null;
                        }
                        sb3.append(numValueOf);
                        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                        if (conversationLJII == null || C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII) || (list3 != null && list3.size() == conversationLJII.getMemberCount())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        C1753040vbv c1753040vbv = C1753040vbv.LIZIZ;
                        String str3 = str2;
                        Function1<List<? extends IMMember>, Unit> function12 = function1;
                        if (function12 != null) {
                            simpleName3 = function12.getClass().getSimpleName();
                        } else {
                            simpleName3 = null;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (list3 != null) {
                            size = list3.size();
                        } else {
                            size = -1;
                        }
                        c1753040vbv.LJ(size, str3, simpleName3, jCurrentTimeMillis2, z4);
                        if (list3 != null) {
                            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                            Pair pairLIZLLL = GroupMemberManager.LIZLLL(str2, "getGroupMemberList2", list3);
                            GroupMemberManager.LIZJ(str2, (List) pairLIZLLL.getSecond());
                            GroupMemberManager.LJJIII("queryMemberList_success", str2, strLIZ, (List) pairLIZLLL.getSecond(), ((Boolean) pairLIZLLL.getFirst()).booleanValue());
                            return;
                        }
                        GroupMemberManager groupMemberManager2 = GroupMemberManager.LIZ;
                        GroupMemberManager.LIZJ(str2, null);
                    }
                });
            }
        } else if (function1 != null) {
            function1.invoke(LJJ(list));
        }
        return LJJ(list);
    }

    public static void LJJIJIIJI(IMMember iMMember, String str, String str2) {
        Long lValueOf;
        String strLIZ = C0FQE.LIZ();
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(strLIZ) && !TextUtils.equals(str2, strLIZ)) {
            C1753040vbv.LIZIZ.getClass();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", "queryMember");
            C1866710yZG.LJFF("im_group_member_error", c1849320y7D.builder());
            return;
        }
        Object obj = null;
        if (iMMember != null && (lValueOf = Long.valueOf(iMMember.getUid())) != null && lValueOf.longValue() > 0 && !LJIL(str)) {
            List list = (List) LJIJJ().get(str);
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((IMMember) next).getUid() == iMMember.getUid()) {
                        obj = next;
                        break;
                    }
                }
                IMMember iMMember2 = (IMMember) obj;
                if (iMMember2 != null) {
                    if (iMMember.getMember() != null && iMMember2.getMember() == null) {
                        iMMember2.setMember(iMMember.getMember());
                    }
                    if (iMMember.getImUser() != null && iMMember2.getImUser() == null) {
                        iMMember2.setImUser(iMMember.getImUser());
                    }
                } else {
                    LJIJJLI().put(LJ(iMMember.getUid(), str), iMMember);
                }
            } else {
                LJIJJLI().put(LJ(iMMember.getUid(), str), iMMember);
            }
            LIZ();
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "member is null", null);
    }

    public static Pair LIZLLL(String str, String str2, List list) {
        InterfaceC1753080vbz next;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUpdateGroupMemberListCache, from: ");
        sb.append(str2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        List<IMMember> list2 = (List) LJIJJ().get(str);
        CopyOnWriteArraySet<InterfaceC1753080vbz> copyOnWriteArraySet = LIZLLL.get(str);
        if (copyOnWriteArraySet != null) {
            Iterator<InterfaceC1753080vbz> it = copyOnWriteArraySet.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.LJIIJ()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
        } else {
            next = null;
        }
        if (next != null && list2 != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_MEMBER;
            IMLog2.LJIIJ(iMModuleTag2, "checkImMemberUpdate", null);
            if (list2.size() != list.size()) {
                IMLog2.LJIIJ(iMModuleTag2, "checkImMemberUpdate size", null);
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Member member = ((IMMember) it2.next()).getMember();
                        if (member == null) {
                            break;
                        }
                        linkedHashMap.put(Long.valueOf(member.getUid()), member);
                    } else {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            Member member2 = (Member) it3.next();
                            Member member3 = (Member) linkedHashMap.get(Long.valueOf(member2.getUid()));
                            if (member3 == null || !member3.absolutelyEqual(member2)) {
                            }
                        }
                        IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_MEMBER;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("checkImMemberUpdate false, cost time: ");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb2), null);
                        return new Pair(Boolean.FALSE, list2);
                    }
                }
            }
        }
        IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "checkUpdateGroupMemberListCache", null);
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (list2 != null) {
            for (IMMember iMMember : list2) {
                linkedHashMap2.put(Long.valueOf(iMMember.getUid()), iMMember);
            }
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Member member4 = (Member) list.get(i);
            IMMember iMMember2 = (IMMember) linkedHashMap2.get(Long.valueOf(member4.getUid()));
            if (iMMember2 == null) {
                iMMember2 = new IMMember();
            }
            iMMember2.setMember(member4);
            if (member4.getRole() == GroupRole.OWNER.getValue()) {
                arrayList.add(0, iMMember2);
            } else {
                arrayList.add(iMMember2);
            }
        }
        IMModuleTag iMModuleTag4 = IMModuleTag.GROUP_MEMBER;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("check update cost time: ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb3.append(", 赋值：");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis3);
        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb3), null);
        return new Pair(Boolean.TRUE, arrayList);
    }

    public static IMMember LJIIIIZZ(long j, Function1 function1, String conversationId, String source) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(source, "source");
        return LJIILL(j, function1, conversationId, source);
    }

    public static IMMember LJII(long j, String conversationId, String source, Function1 function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(source, "source");
        C1753050vbw c1753050vbw = new C1753070vby().LIZ;
        c1753050vbw.LIZ = conversationId;
        c1753050vbw.LIZIZ = j;
        c1753050vbw.LIZJ = source;
        c1753050vbw.LIZLLL = function1;
        return LJIIIZ(c1753050vbw);
    }

    public static IMMember LJIILL(long j, Function1 function1, String conversationId, String source) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(source, "source");
        C1753050vbw c1753050vbw = new C1753070vby().LIZ;
        c1753050vbw.LIZ = conversationId;
        c1753050vbw.LIZIZ = j;
        c1753050vbw.LIZJ = source;
        c1753050vbw.LIZLLL = function1;
        return LJIIIZ(c1753050vbw);
    }

    public static Object LJIILLIIL(String str, long j, String str2, kotlin.coroutines.Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        LJII(j, str, str2, new Function1<IMMember, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getGroupMemberSuspend$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IMMember iMMember) {
                IMMember iMMember2 = iMMember;
                kotlin.coroutines.Continuation<IMMember> continuation2 = safeContinuation;
                Result.m1866constructorimpl(iMMember2);
                continuation2.resumeWith(iMMember2);
                return Unit.INSTANCE;
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0xj2] */
    public static void LJJIFFI(final String str, final List removeMemberList, final Map map, final IRequestListener removeCallback) {
        Intrinsics.checkNotNullParameter(removeMemberList, "removeMemberList");
        Intrinsics.checkNotNullParameter(removeCallback, "removeCallback");
        if (str == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(removeMemberList, 10));
        Iterator it = removeMemberList.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        ?? r4 = new AbstractC1834280xix<List<? extends Member>>(str, conversationModelImplLIZ, jCurrentTimeMillis, removeMemberList, removeCallback, map) { // from class: X.0xj2
            public final /* synthetic */ String b;
            public final /* synthetic */ AbstractC1754990vf4 c;
            public final /* synthetic */ long d;
            public final /* synthetic */ List<Long> e;
            public final /* synthetic */ IRequestListener<List<Member>> f;
            public final /* synthetic */ Map<String, String> g;

            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                return new C1834290xiy("v1/conversation/remove_participants", this.d, "remove_members", "GroupMemberManager", MapsKt__MapsKt.hashMapOf(TuplesKt.to("members", C01NS.LIZ(this.e)), TuplesKt.to("biz_ext", String.valueOf(this.g))));
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                super.onFailure(iMError);
                C1854550yFe.LJLLL(false, this.c.LIZIZ(), this.e.size(), System.currentTimeMillis() - this.d);
                this.f.onFailure(iMError);
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                List<Member> list = (List) obj;
                super.onSuccess(list);
                if (list != null && !list.isEmpty()) {
                    C1854550yFe.LJLLL(true, this.c.LIZIZ(), this.e.size(), System.currentTimeMillis() - this.d);
                    GroupMemberManager.LIZ.LJJII(this.b, list);
                    this.f.onSuccess(list);
                    return;
                }
                C1854550yFe.LJLLL(false, this.c.LIZIZ(), 0, System.currentTimeMillis() - this.d);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str);
                this.b = str;
                this.c = conversationModelImplLIZ;
                this.d = jCurrentTimeMillis;
                this.e = removeMemberList;
                this.f = removeCallback;
                this.g = map;
            }
        };
        conversationModelImplLIZ.LJIJJ().LLLJ(C1748690vUu.LJI(arrayList), map, r4);
    }

    public static void LJJIJ(String conId, String uid, String secUid, String remarkName, Function1 function1) {
        Intrinsics.checkNotNullParameter(conId, "conId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(remarkName, "remarkName");
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        C1753070vby c1753070vby = new C1753070vby();
        c1753070vby.LIZ.LIZ = conId;
        long jLJ = C522410KUa.LJ(uid);
        C1753050vbw c1753050vbw = c1753070vby.LIZ;
        c1753050vbw.LIZIZ = jLJ;
        c1753050vbw.LIZJ = "updateOneIMMemberInfoInMem";
        ALambdaS13S3100000_36 aLambdaS13S3100000_36 = new ALambdaS13S3100000_36(remarkName, (String) function1, (Function1<? super IMMember, Unit>) strLIZ, uid, (String) 0);
        C1753050vbw c1753050vbw2 = c1753070vby.LIZ;
        c1753050vbw2.LIZLLL = aLambdaS13S3100000_36;
        LJIIIZ(c1753050vbw2);
    }

    public static void LJJIII(String enterFrom, String str, String str2, List list, boolean z) {
        Integer numValueOf;
        IMUser imUser;
        String strLIZ = C0FQE.LIZ();
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(strLIZ) && !TextUtils.equals(str2, strLIZ)) {
            C1753040vbv.LIZIZ.getClass();
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", enterFrom);
            C1866710yZG.LJFF("im_group_member_error", c1849320y7D.builder());
            if (((C1753060vbx) ImGroupChatMonitorSampleSetting.LIZIZ.getValue()).LIZ()) {
                return;
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from: ");
        sb.append(enterFrom);
        sb.append(", conversationId: ");
        sb.append(str);
        sb.append(", size: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LJIJJ().put(str, list);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMContact iMContact = (IMContact) it.next();
                linkedHashMap.put(iMContact.getUidS(), iMContact);
            }
        }
        System.currentTimeMillis();
        Set<String> setKeySet = LJIJJLI().keySet();
        if (setKeySet != null) {
            for (String str3 : setKeySet) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"_"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    String str4 = (String) listSplit$default.get(0);
                    Object obj = listSplit$default.get(1);
                    if (TextUtils.equals(str, str4) && linkedHashMap.containsKey(obj)) {
                        IMMember iMMember = (IMMember) LJIJJLI().remove(str3);
                        if (iMMember != null) {
                            imUser = iMMember.getImUser();
                        } else {
                            imUser = null;
                        }
                        IMMember iMMember2 = (IMMember) linkedHashMap.get(obj);
                        if (imUser != null && iMMember2 != null && iMMember2.getImUser() == null && iMMember2 != null) {
                            iMMember2.setImUser(imUser);
                        }
                    }
                }
            }
        }
        CopyOnWriteArraySet<InterfaceC1753080vbz> copyOnWriteArraySet = LIZLLL.get(str);
        if (copyOnWriteArraySet != null) {
            Iterator<InterfaceC1753080vbz> it2 = copyOnWriteArraySet.iterator();
            while (it2.hasNext()) {
                InterfaceC1753080vbz next = it2.next();
                if (z || !next.LJIIJ()) {
                    next.LJFF(str, enterFrom, list);
                }
            }
        }
        LIZ();
    }
}

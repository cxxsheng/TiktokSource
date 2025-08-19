package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1723450uqC;
import X.C1724860usT;
import X.C1724880usV;
import X.C1733480v6N;
import X.C1754620veT;
import X.C20433414qf;
import X.C20433614qh;
import X.InterfaceC1710110uUg;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import X.InterfaceC1753080vbz;
import X.InterfaceC1854380yFN;
import X.InterfaceC530330KkG;
import Y.ACallableS19S1100000_34;
import Y.AContinuationS679S0100000_34;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberServiceLogic;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupMemberVersionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveFetchHeartbeatChannel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupMemberServiceLogic extends RipsServiceLogic implements InterfaceC1753080vbz, InterfaceC1854380yFN, InterfaceC530330KkG, InterfaceC1710110uUg {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final SessionInfo c;
    public final MutableLiveData<List<IMMember>> d;
    public ActiveFetchHeartbeatChannel e;
    public final ReadOnlyProperty f;
    public final MutableLiveData<Integer> g;
    public final ReadOnlyProperty h;
    public String i;
    public ConversationModelImpl j;
    public boolean k;

    @Override // X.InterfaceC1753080vbz
    public final boolean LJIIJ() {
        return true;
    }

    @Override // X.InterfaceC1854380yFN
    public final void ML(Throwable th) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void observerDataAfterBootFinish() {
        LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onCreateOpt() {
        super.onCreateOpt();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final boolean needFirstFrameOpt() {
        return IMEnterChatServiceLogicOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.e;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(false);
        }
    }

    public final String LJIILLIIL() {
        SessionInfo sessionInfo = this.c;
        if (sessionInfo instanceof ThreadSessionInfo) {
            return ((ThreadSessionInfo) sessionInfo).getAttachedConversationId();
        }
        return sessionInfo.getConversationId();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupMemberServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/group/GroupChatListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupMemberServiceLogic.class, "conversationQuery", "getConversationQuery()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void LJIIZILJ() {
        if (!UserActiveStatusManager.LJIL()) {
            CrashlyticsWrapper.log("GroupChatRoomRootLogic getGroupMemberActiveStatus config disabled");
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJ.clear();
            return;
        }
        UserActiveStatusManager.LIZLLL(LJIILLIIL(), new InterfaceC1854380yFN() { // from class: X.0FZ1
            @Override // X.InterfaceC1854380yFN
            public final void ML(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupChatRoomRootLogic onUserActiveStatusFetchError: ");
                sb.append(th.getMessage());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1854380yFN
            public final void bF(C1733480v6N fetchedResult) {
                Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
                GroupMemberManager.LJ.clear();
                for (Map.Entry<String, Long> entry : fetchedResult.LIZ.entrySet()) {
                    if (UserActiveStatusManager.LJJIFFI(entry.getValue().longValue()).getFirst().booleanValue()) {
                        GroupMemberManager.LJ.add(entry.getKey());
                    }
                }
                GroupMemberManager groupMemberManager2 = GroupMemberManager.LIZ;
                ConcurrentHashMap<String, Long> concurrentHashMap = fetchedResult.LIZ;
                Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
                GroupMemberManager.LJFF = concurrentHashMap;
            }
        }, false);
    }

    public final void LJIJ() {
        int iIntValue = 0;
        if (ThreadUtils.isMainThread()) {
            MutableLiveData<Integer> mutableLiveData = this.g;
            Integer value = mutableLiveData.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            }
            mutableLiveData.setValue(Integer.valueOf(iIntValue + 1));
            return;
        }
        MutableLiveData<Integer> mutableLiveData2 = this.g;
        Integer value2 = mutableLiveData2.getValue();
        if (value2 != null) {
            iIntValue = value2.intValue();
        }
        mutableLiveData2.postValue(Integer.valueOf(iIntValue + 1));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJJIIZI(LJIILLIIL(), this);
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.e;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(true);
        }
        this.e = null;
        String str = this.i;
        if (str != null) {
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            UserActiveStatusManager.LJJIIJZLJL(str);
            this.i = null;
        }
        ConversationModelImpl conversationModelImpl = this.j;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        String strLJIILLIIL = LJIILLIIL();
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.e;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(true);
        }
        this.e = null;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(C1724860usT.LIZ(strLJIILLIIL));
        this.e = UserActiveStatusManager.LJFF(UserActiveFetchScene.CHAT_PULL, linkedHashSet, this, false, false);
        LJIIZILJ();
    }

    public final void LJIJI() {
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJJI(LJIILLIIL(), this);
        PlatformAbility.LIZIZ.getAwemeUser().LJI((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 101));
        LJIIZILJ();
        ((ListLogicApi) this.f.getValue(this, l[0])).registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0usR
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onLoadOlderMessage(List<Message> list) {
                this.a.getClass();
            }

            @Override // X.InterfaceC1714660uc1
            public final void onSendMessage(Message message) {
                List<Long> singleMentionIdsForSending;
                Member member;
                if (message == null) {
                    return;
                }
                if ((message.getMsgStatus() == 0 || message.getMsgStatus() == 1) && (singleMentionIdsForSending = message.getSingleMentionIdsForSending()) != null) {
                    GroupMemberServiceLogic groupMemberServiceLogic = this.a;
                    for (Long l2 : singleMentionIdsForSending) {
                        GroupMemberManager groupMemberManager2 = GroupMemberManager.LIZ;
                        String strLJIILLIIL = groupMemberServiceLogic.LJIILLIIL();
                        Intrinsics.checkNotNull(l2);
                        IMMember iMMemberLJI = GroupMemberManager.LJI(l2.longValue(), strLJIILLIIL, "sendMessage");
                        if (iMMemberLJI != null && (member = iMMemberLJI.getMember()) != null) {
                            member.setMentionTime(System.currentTimeMillis());
                            String conversationId = member.getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            C1754620veT.LIZ(conversationId).LJIJJ().LLLLIL(conversationId, message.getConversationType(), member, null);
                        }
                    }
                }
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                this.a.getClass();
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                this.a.getClass();
            }
        }, false);
        GroupMemberManager.LJIIJJI(LJIILLIIL(), null, false);
        Object obj = getInjectionAware().get(LifecycleOwner.class, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UserActiveFetchScene.CHAT_HEARTBEAT.getValue());
        sb.append(obj.hashCode());
        String strRelease = StringBuilderCache.release(sb);
        this.i = strRelease;
        if (strRelease != null) {
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            UserActiveStatusManager.LJJIIJ(strRelease, this);
        }
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(LJIILLIIL());
        this.j = conversationModelImplLIZ;
        conversationModelImplLIZ.LJFF(this);
    }

    @Override // X.InterfaceC1854380yFN
    public final void bF(C1733480v6N fetchedResult) {
        Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
        LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = new MutableLiveData<>();
        this.f = getInjectionAware().LJIIIZ(this, GroupChatListApi.class, null);
        this.g = new MutableLiveData<>();
        this.h = getInjectionAware().LJIIIZ(this, GroupConversationQueryServiceLogic.class, null);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        if (IMGroupMemberVersionExp.INSTANCE.isEnable(conversation) && i == 5 && !this.k) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            String strLJIILLIIL = LJIILLIIL();
            c20433414qfLIZ.getClass();
            C20433614qh.LJ().U1(strLJIILLIIL);
            this.k = true;
        }
    }

    @Override // X.InterfaceC530330KkG
    public final void eH0(UserActiveFetchScene scene, Set<String> updateKeyList) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(updateKeyList, "updateKeyList");
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        UserActiveFetchScene fetchScene = UserActiveFetchScene.CHAT_PULL;
        String groupId = this.c.getConversationId();
        Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        if (updateKeyList.contains(C1724880usV.LIZ(fetchScene, groupId)) || scene == UserActiveFetchScene.LOCAL_CONFIG_CHANGE) {
            IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("active status update: ");
            sb.append(this.c.getConversationId());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            LJIJ();
        }
    }

    @Override // X.InterfaceC1753080vbz
    public final void LJFF(String conversationId, String str, List list) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ImTask.callInBackground("GroupMemberServiceLogic_onMemberCacheUpdate", new ACallableS19S1100000_34(this, conversationId, 7)).continueWith(new AContinuationS679S0100000_34(this, 20), Task.UI_THREAD_EXECUTOR);
        if (list != null) {
            this.d.setValue(list);
        }
    }
}

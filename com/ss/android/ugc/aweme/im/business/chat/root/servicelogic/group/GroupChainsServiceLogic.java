package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1724110urG;
import X.C1731270v2o;
import X.C1754270vdu;
import X.C1754620veT;
import X.C581720Mkx;
import X.InterfaceC1710110uUg;
import X.InterfaceC1714660uc1;
import X.InterfaceC1724130urI;
import X.InterfaceC1728110uxi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.GroupChainsTechConfigSettings;
import com.ss.android.ugc.aweme.im.abtest.IMGroupChainsSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.group.groupchains.data.GroupChainsDataFetcher;
import com.ss.android.ugc.aweme.im.business.group.groupchains.data.GroupChainsDataRepository;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes29.dex */
public final class GroupChainsServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final String c;
    public ConversationModelImpl d;
    public final ReadOnlyProperty e;
    public final Lazy f;
    public final Map<String, Boolean> g;
    public final Map<String, Boolean> h;
    public final Set<String> i;
    public final GroupChainsServiceLogic$messageHandler$1 j;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupChainsServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        k = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((GroupChainsDataFetcher) this.f.getValue()).LIZIZ("11");
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.c);
        this.d = conversationModelImplLIZ;
        conversationModelImplLIZ.LJFF(new InterfaceC1710110uUg() { // from class: X.0urF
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

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                ((GroupChainsDataFetcher) this.a.f.getValue()).LIZIZ("12");
            }
        });
        if (((C1724110urG) GroupChainsTechConfigSettings.LIZIZ.getValue()).LIZ()) {
            ((ListLogicApi) this.e.getValue(this, k[0])).registerMessageListener(this.j, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.d;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
        ((ListLogicApi) this.e.getValue(this, k[0])).unregisterMessageListener(this.j);
        GroupChainsDataFetcher groupChainsDataFetcher = (GroupChainsDataFetcher) this.f.getValue();
        ((CompositeDisposable) groupChainsDataFetcher.LIZIZ.getValue()).clear();
        Lazy lazy = GroupChainsDataRepository.LIZ;
        String convId = groupChainsDataFetcher.LIZ;
        Intrinsics.checkNotNullParameter(convId, "convId");
        ((InterfaceC1724130urI) GroupChainsDataRepository.LIZ.getValue()).LL(convId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupChainsServiceLogic$messageHandler$1] */
    public GroupChainsServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = ((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getConversationId();
        this.e = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 679));
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashSet();
        this.j = new InterfaceC1714660uc1() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupChainsServiceLogic$messageHandler$1
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoadOlderMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void queryMessage(List list, String str) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onSendMessageAsyncResp(Message message, boolean z) {
                String chainsId;
                if (message != null && message.getMsgType() == 152) {
                    Object contentObj = message.getContentObj();
                    if (contentObj == null) {
                        contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
                    }
                    if (!(contentObj instanceof GroupChainsContent)) {
                        contentObj = null;
                    }
                    GroupChainsContent groupChainsContent = (GroupChainsContent) contentObj;
                    if (groupChainsContent != null && (chainsId = groupChainsContent.getChainsId()) != null && chainsId.length() != 0 && groupChainsContent != null && groupChainsContent.getSource() != 1) {
                        this.a.LJIIZILJ(chainsId, "0");
                    }
                }
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                if (list == null) {
                    return;
                }
                List list2 = CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.filterNotNull(SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(list), AFLambdaS356S0000000_4.get$arr$(351)), AFLambdaS367S0000000_13.get$arr$(120)), AFLambdaS367S0000000_13.get$arr$(BuildConfig.VERSION_CODE)), AFLambdaS367S0000000_13.get$arr$(122)))));
                GroupChainsServiceLogic groupChainsServiceLogic = this.a;
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    groupChainsServiceLogic.LJIIZILJ((String) it.next(), ProfileManager.VERSION);
                }
            }
        };
    }

    public final boolean LJIILLIIL(GroupChainsContent groupChainsContent) {
        String chainsId;
        boolean z = false;
        if (groupChainsContent == null || (chainsId = groupChainsContent.getChainsId()) == null) {
            return false;
        }
        if (!((Boolean) IMGroupChainsSettings.LIZJ.getValue()).booleanValue()) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("don't show join: switch: false convId: ");
            sb.append(this.c);
            sb.append(" chainsId:");
            sb.append(chainsId);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        String str = this.c;
        if (groupChainsContent.getSource() == 1 && !Intrinsics.areEqual(groupChainsContent.getSourceConvID(), str)) {
            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_CHAINS;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("don't show join: fromOtherConversation: cur: ");
            sb2.append(this.c);
            sb2.append(" chainsId:");
            sb2.append(chainsId);
            sb2.append(" source: ");
            sb2.append(groupChainsContent.getSourceConvID());
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return false;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
        Object objValueOf = linkedHashMap.get(chainsId);
        if (objValueOf == null) {
            Lazy lazy = GroupChainsDataRepository.LIZ;
            C1731270v2o c1731270v2oLIZ = GroupChainsDataRepository.LIZ(this.c, chainsId);
            if (c1731270v2oLIZ == null || !C581720Mkx.LJI(c1731270v2oLIZ)) {
                z = true;
            }
            objValueOf = Boolean.valueOf(z);
            linkedHashMap.put(chainsId, objValueOf);
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    public final void LJIIZILJ(String str, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (str != null && str.length() != 0) {
            ((GroupChainsDataFetcher) this.f.getValue()).LIZ(str, from);
        }
    }
}

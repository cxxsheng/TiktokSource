package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1723450uqC;
import X.C1750190vXK;
import X.C1754620veT;
import X.C320220Ca9;
import X.InterfaceC1710110uUg;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMessageReplyServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupAIDoubleFuncSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupMessageReplyServiceLogic extends RipsServiceLogic implements InterfaceC1710110uUg {
    public static final /* synthetic */ KProperty<Object>[] i;
    public ConversationModelImpl c;
    public final SessionInfo d;
    public final ReadOnlyProperty e;
    public final MutableLiveData<List<Long>> f;
    public List<Long> g;
    public boolean h;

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
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i2) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i2);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    public final GroupChatListApi LJIILLIIL() {
        return (GroupChatListApi) this.e.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupMessageReplyServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/group/GroupChatListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        LJIILLIIL().registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uUh
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoadOlderMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onDelMessage(Message message) {
                if (message == null) {
                    return;
                }
                GroupMessageReplyServiceLogic groupMessageReplyServiceLogic = this.a;
                groupMessageReplyServiceLogic.LJIIZILJ(CollectionsKt___CollectionsKt.toMutableList((Collection) groupMessageReplyServiceLogic.LJIILLIIL().getMessageList()), "onDelMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void onRecallMessage(Message message) {
                if (message == null) {
                    return;
                }
                GroupMessageReplyServiceLogic groupMessageReplyServiceLogic = this.a;
                groupMessageReplyServiceLogic.LJIIZILJ(CollectionsKt___CollectionsKt.toMutableList((Collection) groupMessageReplyServiceLogic.LJIILLIIL().getMessageList()), "onRecallMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void onSendMessage(Message message) {
                if (message == null) {
                    return;
                }
                GroupMessageReplyServiceLogic groupMessageReplyServiceLogic = this.a;
                groupMessageReplyServiceLogic.LJIIZILJ(CollectionsKt___CollectionsKt.toMutableList((Collection) groupMessageReplyServiceLogic.LJIILLIIL().getMessageList()), "onSendMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void onUpdateMessage(List<Message> list) {
                GroupMessageReplyServiceLogic groupMessageReplyServiceLogic = this.a;
                groupMessageReplyServiceLogic.LJIIZILJ(CollectionsKt___CollectionsKt.toMutableList((Collection) groupMessageReplyServiceLogic.LJIILLIIL().getMessageList()), "onUpdateMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i2) {
                GroupMessageReplyServiceLogic groupMessageReplyServiceLogic = this.a;
                groupMessageReplyServiceLogic.LJIIZILJ(CollectionsKt___CollectionsKt.toMutableList((Collection) groupMessageReplyServiceLogic.LJIILLIIL().getMessageList()), "newMessageArrive");
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                GroupMessageReplyServiceLogic groupMessageReplyServiceLogic = this.a;
                groupMessageReplyServiceLogic.LJIIZILJ(CollectionsKt___CollectionsKt.toMutableList((Collection) groupMessageReplyServiceLogic.LJIILLIIL().getMessageList()), "queryMessage");
            }
        }, false);
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.d.getConversationId());
        this.c = conversationModelImplLIZ;
        conversationModelImplLIZ.LJFF(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.c;
        if (conversationModelImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationModel");
            conversationModelImpl = null;
        }
        conversationModelImpl.LJIIL();
        Set set = (Set) ((LinkedHashMap) C320220Ca9.LIZIZ).get(this.d.getConversationId());
        if (set != null) {
            set.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMessageReplyServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.d = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.e = getInjectionAware().LJIIIZ(this, GroupChatListApi.class, null);
        this.f = new MutableLiveData<>();
        this.g = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i2) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i2);
        List<ChatBot> chatBots = conversation.getChatBots();
        if (chatBots == null) {
            chatBots = new ArrayList<>();
        }
        if (chatBots.size() == this.g.size()) {
            Iterator<T> it = chatBots.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!CollectionsKt___CollectionsKt.contains(this.g, ((ChatBot) it.next()).getUid())) {
                        break;
                    }
                } else if (ConversationExtKt.LJIILL(conversation) == this.h) {
                    return;
                }
            }
        }
        LJIIZILJ(CollectionsKt___CollectionsKt.toMutableList((Collection) LJIILLIIL().getMessageList()), "groupBotsUpdate");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List<java.lang.Long>] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    public final void LJIIZILJ(List<Message> list, String str) {
        ?? EmptyList;
        List<ChatBot> chatBots;
        Object next;
        List<ChatBot> chatBots2;
        long jLongValue;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.d.getConversationId());
        if (conversationLJII != null && (chatBots2 = conversationLJII.getChatBots()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(chatBots2, 10));
            Iterator it = chatBots2.iterator();
            while (it.hasNext()) {
                Long uid = ((ChatBot) it.next()).getUid();
                if (uid != null) {
                    jLongValue = uid.longValue();
                } else {
                    jLongValue = 0;
                }
                EmptyList.add(Long.valueOf(jLongValue));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.g = EmptyList;
        this.h = ConversationExtKt.LJIILL(conversationLJII);
        if (conversationLJII != null) {
            chatBots = conversationLJII.getChatBots();
        } else {
            chatBots = null;
        }
        ArrayList arrayList = new ArrayList();
        new HashSet();
        for (Message message : list) {
            long sender = message.getSender();
            if (chatBots != null) {
                Iterator it2 = chatBots.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        Long uid2 = ((ChatBot) next).getUid();
                        if (uid2 != null && uid2.longValue() == sender) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ChatBot chatBot = (ChatBot) next;
                if (chatBot != null && ((chatBot.getExt() != null && !chatBot.isAiDouble()) || (ConversationExtKt.LJIILL(conversationLJII) && (IMGroupAIDoubleFuncSetting.LIZ() & 1) == 1))) {
                    if (!TextUtils.equals(message.getLocalExt().get("message_back_reply"), "true")) {
                        String conversationId = message.getConversationId();
                        conversationId.toString();
                        Map<String, Long> map = C320220Ca9.LIZ;
                        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                        Long lValueOf = (Long) linkedHashMap.get(conversationId);
                        if (lValueOf == null) {
                            IMKevaConfig.Companion.getClass();
                            lValueOf = Long.valueOf(C1750190vXK.LIZ().getGroupChatAiMessageIndex(conversationId));
                            map.put(conversationId, lValueOf);
                        }
                        if (message.getOrderIndex() >= lValueOf.longValue()) {
                            arrayList.add(Long.valueOf(message.getMsgId()));
                            String conversationId2 = message.getConversationId();
                            conversationId2.toString();
                            Long lValueOf2 = (Long) linkedHashMap.get(conversationId2);
                            long orderIndex = message.getOrderIndex();
                            if (lValueOf2 == null) {
                                IMKevaConfig.Companion.getClass();
                                lValueOf2 = Long.valueOf(C1750190vXK.LIZ().getGroupChatAiMessageIndex(conversationId2));
                                map.put(conversationId2, lValueOf2);
                            }
                            if (lValueOf2.longValue() < orderIndex) {
                                Long lValueOf3 = Long.valueOf(orderIndex);
                                map.put(conversationId2, lValueOf3);
                                IMKevaConfig.Companion.getClass();
                                C1750190vXK.LIZ().setGroupChatAiMessageIndex(conversationId2, lValueOf3.longValue());
                            }
                        }
                    }
                    this.f.setValue(arrayList);
                }
            }
        }
        this.f.setValue(arrayList);
    }
}

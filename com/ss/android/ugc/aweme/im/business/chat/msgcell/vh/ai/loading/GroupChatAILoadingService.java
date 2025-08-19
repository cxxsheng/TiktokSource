package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading;

import X.C098S;
import X.C0MPA;
import X.C1709040uSx;
import X.C1710150uUk;
import X.C1711230uWU;
import X.C1717240ugB;
import X.C1723450uqC;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20437114rG;
import X.InterfaceC1709060uSz;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import X.InterfaceC557060LmH;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.GroupAIDoubleLoadingMobSetting;
import com.ss.android.ugc.aweme.im.abtest.IMAIDoubleLoadingMsgTypeBlockSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.GroupChatAILoadingService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupAIDoubleFuncSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAiConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class GroupChatAILoadingService extends RipsServiceLogic implements InterfaceC1714660uc1, InterfaceC1709060uSz {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public Message h;
    public final long i;
    public final long j;
    public final C1710150uUk k;

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onLoadOlderMessage(List list) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onLoading() {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
    }

    public final ListLogicApi LJIILLIIL() {
        return (ListLogicApi) this.c.getValue(this, l[0]);
    }

    public final List<Pair<Long, Message>> LJIIZILJ() {
        return (List) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        LJIILLIIL().registerMessageListener(this, false);
        LJIILLIIL().addMemoryMsgInterceptor(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupChatAILoadingService.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupChatAILoadingService.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/group/GroupChatListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        LJIILLIIL().unregisterMessageListener(this);
        if (this.h != null) {
            if (this.k.LIZIZ != 0) {
                LJIJJLI("user_leave");
                C1710150uUk c1710150uUk = this.k;
                c1710150uUk.LIZ = 0L;
                c1710150uUk.LIZIZ = 0L;
                c1710150uUk.LIZLLL = null;
                c1710150uUk.LIZJ = false;
            }
            this.h = null;
        }
    }

    public final void LJIL() {
        Conversation conversationLJII;
        Boolean boolValueOf;
        long serverTimeMillis = TimeUtils.getServerTimeMillis();
        Iterator<Pair<Long, Message>> it = LJIIZILJ().iterator();
        Pair<Long, Message> pair = null;
        while (it.hasNext()) {
            Pair<Long, Message> next = it.next();
            if (LJIJJ(next.getSecond(), Long.valueOf(serverTimeMillis))) {
                it.remove();
            } else {
                pair = next;
            }
        }
        if (pair == null || (conversationLJII = C1723450uqC.LIZ().LJII(((SessionInfo) this.e.getValue()).getConversationId())) == null) {
            return;
        }
        long createdAt = pair.getSecond().getCreatedAt();
        long j = this.i;
        long j2 = (createdAt + j) - serverTimeMillis;
        if (j2 <= j) {
            j = j2;
        }
        long jLongValue = pair.getFirst().longValue();
        List<ChatBot> chatBots = conversationLJII.getChatBots();
        if (chatBots != null) {
            String secUid = null;
            ChatBot chatBot = null;
            for (ChatBot chatBot2 : chatBots) {
                Long uid = chatBot2.getUid();
                if (uid != null && jLongValue == uid.longValue()) {
                    secUid = chatBot2.getSecUid();
                    chatBot = chatBot2;
                }
            }
            if (secUid != null) {
                InterfaceC557060LmH.LIZ.getClass();
                C0MPA.LIZ();
                Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(((SessionInfo) this.e.getValue()).getConversationId());
                if (conversationLJII2 != null) {
                    builderLIZ.conversation(conversationLJII2);
                }
                builderLIZ.msgType(7);
                builderLIZ.content(GsonUtil.toJson(TextContent.obtain("...")));
                Message messageBuild = builderLIZ.build();
                messageBuild.setMsgStatus(2);
                messageBuild.setSender(jLongValue);
                messageBuild.setSecSender(secUid);
                messageBuild.setConversationId(((SessionInfo) this.e.getValue()).getConversationId());
                messageBuild.setCreatedAt(TimeUtils.getServerTimeMillis());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = C1717240ugB.LIZ;
                linkedHashMap.put("a:is_ai_fake_msg", ProfileManager.VERSION);
                linkedHashMap.put("a:is_from_robot", ProfileManager.VERSION);
                if (chatBot != null) {
                    boolValueOf = Boolean.valueOf(chatBot.isGroupAssistAIBot());
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZIZ(boolValueOf)) {
                    linkedHashMap.put("a:robot_ability", "5");
                    linkedHashMap.put("a:robot_fake_ref_type", "49");
                } else {
                    linkedHashMap.put("a:robot_ability", "3");
                }
                messageBuild.setExt(linkedHashMap);
                QmiHandler.removeCallbacksAndMessages2((Handler) this.f.getValue(), null);
                LJIILLIIL().refresh(CollectionsKt__CollectionsJVMKt.listOf(messageBuild), 1, "group-ai-loading");
                this.h = messageBuild;
                this.k.LIZIZ = System.currentTimeMillis();
                this.k.LIZ = pair.getSecond().getMsgId();
                this.k.LIZLLL = pair.getFirst();
                this.k.LIZJ = pair.getSecond().isSelf();
                ((Handler) this.f.getValue()).postDelayed(new Runnable() { // from class: X.0uUj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GroupChatAILoadingService groupChatAILoadingService = this.a;
                        groupChatAILoadingService.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLoadingMsgExpired,loadingQueue.size=");
                        sb.append(groupChatAILoadingService.LJIIZILJ().size());
                        IMLog.LIZ(StringBuilderCache.release(sb));
                        groupChatAILoadingService.LJJ("expired");
                        CollectionsKt__MutableCollectionsKt.removeFirst(groupChatAILoadingService.LJIIZILJ());
                        groupChatAILoadingService.LJIL();
                    }
                }, j);
            }
        }
    }

    @Override // X.InterfaceC1714660uc1
    public final void onUpdateMessage(List<Message> list) {
        LJIJ("onUpdateMessage");
    }

    @Override // X.InterfaceC1714660uc1
    public final void onDelMessage(Message message) {
        if (message != null && message.isSelf()) {
            LJIJ("onDelMessage");
        }
    }

    @Override // X.InterfaceC1714660uc1
    public final void onSendMessage(Message message) {
        if (message != null && LJIJI(message)) {
            LJIJ("onSendMessage");
        }
    }

    public static boolean LJIJI(Message message) {
        if ((message.getMsgStatus() == 2 || message.getMsgStatus() == 5) && !message.isDeleted() && !message.isRecalled()) {
            int[] iArr = IMAIDoubleLoadingMsgTypeBlockSetting.LIZ;
            if (!ArraysKt___ArraysKt.contains((int[]) IMAIDoubleLoadingMsgTypeBlockSetting.LIZIZ.getValue(), message.getMsgType())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1709060uSz
    public final void LJIIIZ(List<Message> list) {
        String content;
        Intrinsics.checkNotNullParameter(list, "list");
        Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIntercept,list=");
        if (message != null) {
            content = message.getContent();
        } else {
            content = null;
        }
        sb.append(content);
        IMLog.LIZ(StringBuilderCache.release(sb));
        Message message2 = this.h;
        if (message2 != null && !LJIJJ(message2, null) && !list.contains(message2)) {
            list.add(0, message2);
        }
    }

    @Override // X.InterfaceC1714660uc1
    public final void onRecallMessage(Message message) {
        String str;
        if (message == null) {
            return;
        }
        Map<String, String> ext = message.getExt();
        if (ext != null) {
            str = ext.get("s:recall_role");
        } else {
            str = null;
        }
        if (message.isSelf() && Intrinsics.areEqual(str, String.valueOf(GroupRole.SYSTEM.getValue()))) {
            LJIJ("onRecallMessage");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatAILoadingService(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.d = getInjectionAware().LJIIIZ(this, GroupChatListApi.class, null);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 519));
        this.f = LazyKt__LazyJVMKt.lazy((GroupChatAILoadingService$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.GroupChatAILoadingService$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "GroupChatAILoadingService$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(512));
        this.i = ImAiConfigSetting.LIZ().LJFF() * 1000;
        this.j = ImAiConfigSetting.LIZ().LIZLLL() * 1000;
        this.k = new C1710150uUk();
    }

    public final void LJIJJLI(String str) {
        Map<String, Double> map = GroupAIDoubleLoadingMobSetting.LIZ;
        if (str.length() != 0) {
            Double dValueOf = (Double) ((Map) GroupAIDoubleLoadingMobSetting.LIZIZ.getValue()).get(str);
            if (dValueOf == null) {
                dValueOf = Double.valueOf(1.0d);
            }
            if (dValueOf.doubleValue() >= 1.0d || Math.random() < dValueOf.doubleValue()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIJJLI(jCurrentTimeMillis - this.k.LIZIZ, "duration");
                c1849320y7D.LJJIFFI(MiPushCommandMessage.KEY_REASON, str);
                c1849320y7D.LJIL(this.k.LIZJ ? 1 : 0, "isSelf");
                c1849320y7D.LJIJJLI(this.k.LIZ, "refMsgId");
                c1849320y7D.LJI(this.k.LIZLLL, "botUid");
                C1866710yZG.LJFF("aidouble_group_loading_dismiss", c1849320y7D.builder());
            }
        }
    }

    public final void LJJ(String str) {
        Message message = this.h;
        if (message != null) {
            Iterator<T> it = LJIILLIIL().getMemoryMsgList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Message) next).getUuid(), message.getUuid())) {
                    if (next != null) {
                        LJIILLIIL().refresh(CollectionsKt__CollectionsJVMKt.listOf(next), 3, "ai-loading");
                        LJIJJLI(str);
                    }
                }
            }
            C1710150uUk c1710150uUk = this.k;
            c1710150uUk.LIZ = 0L;
            c1710150uUk.LIZIZ = 0L;
            c1710150uUk.LIZLLL = null;
            c1710150uUk.LIZJ = false;
            this.h = null;
            QmiHandler.removeCallbacksAndMessages2((Handler) this.f.getValue(), null);
        }
    }

    public final void LJIJ(String str) {
        List<ChatBot> chatBots;
        List<Message> arrayList;
        Message message;
        Long longOrNull;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMessageListChange-source=");
        sb.append(str);
        IMLog.LIZ(StringBuilderCache.release(sb));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((SessionInfo) this.e.getValue()).getConversationId());
        if (conversationLJII != null && (chatBots = conversationLJII.getChatBots()) != null && !chatBots.isEmpty() && !C1711230uWU.LIZLLL(conversationLJII.getMember())) {
            long serverTimeMillis = TimeUtils.getServerTimeMillis();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ListLogicApi listLogicApi = (ListLogicApi) this.d.getValue(this, l[1]);
            if (listLogicApi == null || (arrayList = listLogicApi.getMessageList()) == null) {
                arrayList = new ArrayList<>();
            }
            for (Message message2 : arrayList) {
                if (LJIJJ(message2, Long.valueOf(serverTimeMillis))) {
                    break;
                }
                if (!C1709040uSx.LJII(message2) && !C1709040uSx.LIZLLL(message2)) {
                    List<Long> mentionIds = message2.getMentionIds();
                    if (mentionIds != null && !mentionIds.isEmpty() && LJIJI(message2) && !ConversationExtKt.LLFFF(conversationLJII)) {
                        List<Long> mentionIds2 = message2.getMentionIds();
                        Intrinsics.checkNotNullExpressionValue(mentionIds2, "getMentionIds(...)");
                        for (Long l2 : mentionIds2) {
                            Intrinsics.checkNotNull(l2);
                            long jLongValue = l2.longValue();
                            List<ChatBot> chatBots2 = conversationLJII.getChatBots();
                            if (chatBots2 != null) {
                                Iterator<T> it = chatBots2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    ChatBot chatBot = (ChatBot) it.next();
                                    Long uid = chatBot.getUid();
                                    if (uid != null && uid.longValue() == jLongValue) {
                                        if (chatBot.isEnable() && (!chatBot.isAiDouble() || ((IMGroupAIDoubleFuncSetting.LIZ() & 2) == 2 && ConversationExtKt.LLFII(jLongValue, conversationLJII)))) {
                                            if (!linkedHashSet.contains(Long.valueOf(message2.getMsgId()))) {
                                                linkedHashMap.put(Long.valueOf(message2.getMsgId()), new Pair(l2, message2));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    long refMsgId = message2.getRefMsgId();
                    if (refMsgId <= 0) {
                        String str2 = message2.getExt().get("a:bot_resp_msg_id");
                        if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                            refMsgId = longOrNull.longValue();
                        }
                    }
                    if (refMsgId > 0) {
                        linkedHashSet.add(Long.valueOf(refMsgId));
                        linkedHashMap.remove(Long.valueOf(refMsgId));
                    }
                }
            }
            String uuid = null;
            if (!linkedHashMap.isEmpty()) {
                Collection collectionValues = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                List listReversed = CollectionsKt___CollectionsKt.reversed(collectionValues);
                if (listReversed != null && !listReversed.isEmpty()) {
                    Pair pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) LJIIZILJ());
                    LJIIZILJ().clear();
                    LJIIZILJ().addAll(listReversed);
                    if (this.h != null) {
                        if (pair != null && (message = (Message) pair.getSecond()) != null) {
                            uuid = message.getUuid();
                        }
                        if (Intrinsics.areEqual(uuid, ((Message) ((Pair) CollectionsKt___CollectionsKt.first(listReversed)).getSecond()).getUuid())) {
                            IMLog.i("handleMessageListChange showing loadingmsg not change");
                            return;
                        }
                    }
                    LJJ("replace");
                    LJIL();
                    return;
                }
            }
            LJJ("replied");
            LJIIZILJ().clear();
            return;
        }
        LJJ("switch_change");
        LJIIZILJ().clear();
    }

    @Override // X.InterfaceC1714660uc1
    public final void queryMessage(List<Message> list, String str) {
        LJIJ("queryMessage");
    }

    @Override // X.InterfaceC1714660uc1
    public final void newMessageArrive(List<Message> list, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newMessageArrive-");
        sb.append(i);
        LJIJ(StringBuilderCache.release(sb));
    }

    public final boolean LJIJJ(Message message, Long l2) {
        String str;
        long j;
        long serverTimeMillis;
        Map<String, String> ext = message.getExt();
        if (ext != null) {
            str = ext.get("a:robot_fake_ref_type");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "49")) {
            j = this.j;
        } else {
            j = this.i;
        }
        long createdAt = message.getCreatedAt() + j;
        if (l2 != null) {
            serverTimeMillis = l2.longValue();
        } else {
            serverTimeMillis = TimeUtils.getServerTimeMillis();
        }
        if (createdAt < serverTimeMillis) {
            return true;
        }
        return false;
    }
}

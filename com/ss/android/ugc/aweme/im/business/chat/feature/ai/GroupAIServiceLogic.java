package com.ss.android.ugc.aweme.im.business.chat.feature.ai;

import X.C1709040uSx;
import X.C1710270uUw;
import X.C1711310uWc;
import X.C1723450uqC;
import X.C1731290v2q;
import X.C1732790v5G;
import X.C1881390yww;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import X.InterfaceC577420Me1;
import Y.AObjectS171S0100000_34;
import Y.AObserverS264S0100000_34;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.IMGroupAIMsgQuickAtBlockSetting;
import com.ss.android.ugc.aweme.im.abtest.IMGroupAIMsgQuickReplyExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.ai.GroupAIServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.groupai.GroupAIQuickAtApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupAIServiceLogic extends RipsServiceLogic implements GroupAIQuickAtApi {
    public static final /* synthetic */ KProperty<Object>[] k;
    public static final int l;
    public final SessionInfo c;
    public final MutableLiveData<Long> d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public ChatRoomState i;
    public final Lazy j;

    public final ListLogicApi LJIILLIIL() {
        return (ListLogicApi) this.g.getValue(this, k[2]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.groupai.GroupAIQuickAtApi
    public final LiveData<Long> getShowBtnMsgIndexLivedata() {
        return (LiveData) this.j.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupAIServiceLogic.class, "groupChatAtLogic", "getGroupChatAtLogic()Lcom/ss/android/ugc/aweme/im/group/api/rips/GroupAtApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupAIServiceLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupAIServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GroupAIServiceLogic.class, "groupSilentServiceLogic", "getGroupSilentServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupSilentServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        l = 20;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onBootFinished() {
        MutableLiveData<C1711310uWc> mutableLiveData;
        LiveData liveDataDistinctUntilChanged;
        super.onBootFinished();
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = this.c;
        stateHelper.getClass();
        if (!StateHelper.LJIILL(sessionInfo)) {
            ReadOnlyProperty readOnlyProperty = this.f;
            KProperty<?>[] kPropertyArr = k;
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[1]);
            if (chatRoomStateServiceLogic != null && chatRoomStateServiceLogic.LJIJI(ChatRoomState.NORMAL)) {
                this.i = ChatRoomState.NORMAL;
                ChatRoomStateServiceLogic chatRoomStateServiceLogic2 = (ChatRoomStateServiceLogic) this.f.getValue(this, kPropertyArr[1]);
                if (chatRoomStateServiceLogic2 != null) {
                    chatRoomStateServiceLogic2.LJIILLIIL(new AObjectS171S0100000_34(this, 4));
                }
                LJIILLIIL().getRefreshLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS264S0100000_34(this, 0));
                LJIILLIIL().registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uUu
                    @Override // X.InterfaceC1714660uc1
                    public final /* synthetic */ void onLoadOlderMessage(List list) {
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final /* synthetic */ void onLoading() {
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final /* synthetic */ void onSendMessage(Message message) {
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final /* synthetic */ void queryMessage(List list, String str) {
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final void onDelMessage(Message message) {
                        if (message == null || !C1709040uSx.LJIIIIZZ(message)) {
                            return;
                        }
                        GroupAIServiceLogic groupAIServiceLogic = this.a;
                        groupAIServiceLogic.LJIIZILJ(groupAIServiceLogic.LJIILLIIL().getMessageList(), "onDelMessage");
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final void onRecallMessage(Message message) {
                        if (message == null || !C1709040uSx.LJIIIIZZ(message)) {
                            return;
                        }
                        GroupAIServiceLogic groupAIServiceLogic = this.a;
                        groupAIServiceLogic.LJIIZILJ(groupAIServiceLogic.LJIILLIIL().getMessageList(), "onRecallMessage");
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final void onUpdateMessage(List<Message> list) {
                        if (list == null) {
                            return;
                        }
                        Iterator<Message> it = list.iterator();
                        while (it.hasNext()) {
                            if (C1709040uSx.LJIIIIZZ(it.next())) {
                                GroupAIServiceLogic groupAIServiceLogic = this.a;
                                groupAIServiceLogic.LJIIZILJ(groupAIServiceLogic.LJIILLIIL().getMessageList(), "onUpdateMessage");
                            }
                        }
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final void newMessageArrive(List<Message> list, int i) {
                        GroupAIServiceLogic groupAIServiceLogic = this.a;
                        groupAIServiceLogic.LJIIZILJ(groupAIServiceLogic.LJIILLIIL().getMessageList(), "newMessageArrive");
                    }
                }, false);
                GroupSilentServiceLogic groupSilentServiceLogic = (GroupSilentServiceLogic) this.h.getValue(this, kPropertyArr[3]);
                if (groupSilentServiceLogic != null && (mutableLiveData = groupSilentServiceLogic.e) != null && (liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(mutableLiveData)) != null) {
                    liveDataDistinctUntilChanged.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881390yww(new ALambdaS918S0100000_34(this, 76)));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAIServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = new MutableLiveData<>(null);
        this.e = getInjectionAware().LJI(this, GroupAtApi.class, null);
        this.f = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.g = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.h = getInjectionAware().LJI(this, GroupSilentServiceLogic.class, null);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 174));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.groupai.GroupAIQuickAtApi
    public final void quickAtClick(Message msg) {
        Object obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Number) IMGroupAIMsgQuickReplyExp.LIZ.getValue()).intValue() == 2) {
            Object obj2 = null;
            if (ImInputDrawerExp.LIZ(Integer.valueOf(this.c.getChatType()))) {
                RefMsgApi refMsgApiLIZIZ = C1710270uUw.LIZIZ((Context) getInjectionAware().get(Context.class, null));
                if (refMsgApiLIZIZ != null) {
                    refMsgApiLIZIZ.onReferenceMsg(msg, "group_ai_quick_at");
                    return;
                }
                return;
            }
            Context context = (Context) getInjectionAware().get(Context.class, null);
            if (!(context instanceof FragmentActivity) || context == null) {
                return;
            }
            RipsScene ripsScene = RipsScene.ChatRoom;
            InterfaceC577420Me1 interfaceC577420Me1 = (InterfaceC577420Me1) RipsDslKt.getRipsService(context, InputApi.class, ripsScene);
            if (interfaceC577420Me1 == null) {
                if (context != null) {
                    obj = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, ripsScene);
                } else {
                    obj = null;
                }
                if (obj instanceof InterfaceC577420Me1) {
                    obj2 = obj;
                }
                interfaceC577420Me1 = (InterfaceC577420Me1) obj2;
                if (interfaceC577420Me1 == null) {
                    return;
                }
            }
            interfaceC577420Me1.onReferenceMsg(msg, "group_ai_quick_at");
            return;
        }
        GroupAtApi groupAtApi = (GroupAtApi) this.e.getValue(this, k[0]);
        if (groupAtApi == null) {
            return;
        }
        groupAtApi.atGroupAssistantAI("quick_at_button");
    }

    public final void LJIIZILJ(List<Message> list, String str) {
        List<ChatBot> chatBots;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateShowIndex,source=");
        sb.append(str);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII != null && (chatBots = conversationLJII.getChatBots()) != null) {
            Iterator<T> it = chatBots.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                ChatBot chatBot = (ChatBot) next;
                if (chatBot.isGroupAssistAIBot() && chatBot.isEnable()) {
                    if (next != null && !ConversationExtKt.LLJIJIL(conversationLJII)) {
                        int i = 0;
                        for (Message message : list) {
                            i++;
                            if (i >= l) {
                                return;
                            }
                            if (!message.isSelf()) {
                                GroupAIQuickAtApi.Companion.getClass();
                                if (!message.isSelf() && C1709040uSx.LJIIIIZZ(message) && !message.isRecalled() && !message.isDeleted() && !CommonExtKt.LJJJLL(message) && !C1731290v2q.LJIIL(message) && !ArraysKt___ArraysKt.contains((int[]) IMGroupAIMsgQuickAtBlockSetting.LIZIZ.getValue(), message.getMsgType()) && C1732790v5G.LJIIIIZZ(message)) {
                                    IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_AI;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("updateShowIndex set, ");
                                    sb2.append(message.getIndex());
                                    IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                    this.d.setValue(Long.valueOf(message.getIndex()));
                                    return;
                                }
                            }
                        }
                        this.d.setValue(null);
                        return;
                    }
                }
            }
        }
        this.d.setValue(null);
    }
}

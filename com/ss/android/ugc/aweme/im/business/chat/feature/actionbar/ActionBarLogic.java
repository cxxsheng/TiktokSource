package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.C1705320uMx;
import X.C1705590uNO;
import X.C1705600uNP;
import X.C1708870uSg;
import X.C1717050ufs;
import X.C1717060uft;
import X.C1719960ukZ;
import X.C1719980ukb;
import X.C1720070ukk;
import X.C1720080ukl;
import X.C1720120ukp;
import X.C1720320ul9;
import X.C1721670unK;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1755000vf5;
import X.C1855830yHi;
import X.C514280JzT;
import X.C568800MCl;
import X.InterfaceC1714660uc1;
import X.InterfaceC1723540uqL;
import X.InterfaceC1734660v8H;
import X.RunnableC503540Ji9;
import Y.ACallableS127S0200000_34;
import Y.ACallableS15S0210000_34;
import Y.ACallableS19S1100000_34;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.crash.Ensure;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMActionBarJumpFixExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.snapshot.SnapActionBarOp;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.AcbMonitorSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.SupportSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.manager.PictureSwitchManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.SimplePriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS58S0210000_34;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public class ActionBarLogic extends SimplePriorityLogic<C1720120ukp> implements ActionBarApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final MutableLiveData<List<C1721670unK>> actionBarDataStatus;
    public final Lazy actionbarReplyEmojiModel$delegate;
    public boolean canShowByPriority;
    public final ReadOnlyProperty chatBottomApi$delegate;
    public final ReadOnlyProperty chatListApi$delegate;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public int curConversationChatBotSize;
    public int curPanelType;
    public boolean currentConsecutiveChatSwitch;
    public final ReadOnlyProperty idleTipsApi$delegate;
    public final ReadOnlyProperty incentiveService$delegate;
    public final ReadOnlyProperty inputApi$delegate;
    public boolean isFirstShow;
    public final long mUid;
    public boolean noShowBigCard;
    public final MutableLiveData<Unit> notifyEvent;
    public final ReadOnlyProperty panelApi$delegate;
    public final InputPanelParams params;
    public final Lazy receiveTextListener$delegate;
    public final SessionInfo sessionInfo;
    public final HashSet<String> suppressingBiz;
    public final Lazy viewModel$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public boolean canSwitchFrom(InterfaceC1723540uqL interfaceC1723540uqL) {
        return true;
    }

    public void observeSilent() {
    }

    public void onFetchDataSuccess() {
    }

    public boolean shouldPreShow() {
        return true;
    }

    public final boolean shouldShowInPanelType(int i) {
        return i == -1;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi
    public MutableLiveData<List<C1721670unK>> getActionBarDataStatus() {
        return this.actionBarDataStatus;
    }

    public final MutableLiveData<Unit> getNotifyEvent() {
        return this.notifyEvent;
    }

    public final InputPanelParams getParams() {
        return this.params;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final HashSet<String> getSuppressingBiz() {
        return this.suppressingBiz;
    }

    public final void updateInputPanelHeight() {
        getIdleTipsApi().onStripShow();
    }

    private final C1705600uNP getActionbarReplyEmojiModel() {
        return (C1705600uNP) this.actionbarReplyEmojiModel$delegate.getValue();
    }

    private final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final IdleTipsApi getIdleTipsApi() {
        return (IdleTipsApi) this.idleTipsApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final IncentiveChatServiceLogic getIncentiveService() {
        return (IncentiveChatServiceLogic) this.incentiveService$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final C1719960ukZ getViewModel() {
        return (C1719960ukZ) this.viewModel$delegate.getValue();
    }

    private final void observeChatList() {
        getChatListApi().registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0ufB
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
            public final void onSendMessage(Message message) {
                C1716630ufC.LIZLLL(message, "onSendMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void onDelMessage(Message message) {
                PictureSwitchManager.Companion.LIZLLL(message, "onDelMessage");
                C1716630ufC.LIZLLL(message, "onDelMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void onRecallMessage(Message message) {
                PictureSwitchManager.Companion.LIZLLL(message, "onRecallMessage");
                C1716630ufC.LIZLLL(message, "onRecallMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void onUpdateMessage(List<Message> list) {
                PictureSwitchManager.Companion.LIZJ(list);
                C1716630ufC.LIZJ("onUpdateMessage", list);
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar_from_get_msg", "", false, false, null, false, 48));
                PictureSwitchManager.Companion.LIZJ(list);
                C1716630ufC.LIZJ("newMessageArrive", list);
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String from) {
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(from, "from");
                PictureSwitchManager.Companion.LIZIZ(list);
                String conversationId = this.a.getSessionInfo().getConversationId();
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                C1716640ufD c1716640ufDLIZ = C1716630ufC.LIZ(conversationId);
                if (c1716640ufDLIZ.LIZ) {
                    c1716640ufDLIZ.LIZ = false;
                    C1716630ufC.LIZJ("onQueryMessage", list);
                }
            }
        }, false);
    }

    private final void observePanelChange() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0ukX
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                boolean zBooleanValue;
                Boolean boolIsKeyBoardNoneSwitch = this.a.getPanelApi().isKeyBoardNoneSwitch();
                if (boolIsKeyBoardNoneSwitch != null) {
                    zBooleanValue = boolIsKeyBoardNoneSwitch.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ActionBarLogic actionBarLogic = this.a;
                actionBarLogic.curPanelType = i;
                InputPanelParams params = actionBarLogic.getParams();
                Intrinsics.checkNotNullParameter(params, "params");
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                boolean zLJJLL = GroupConfigsManager.LJJLL(params.LIZ);
                if (this.a.shouldShowInPanelType(i)) {
                    this.a.showActionBar(true, "panelChange", zBooleanValue);
                    if (zLJJLL) {
                        EventBusWrapper.post(new C1718430ui6(false));
                        return;
                    }
                    return;
                }
                C1719980ukb.LIZLLL(this.a.getSessionInfo().getConversationId()).LIZLLL = "";
                ActionBarLogic.refresh$default(this.a, new C1720070ukk(true, false, false, 14), false, false, false, 14, null);
                this.a.hideActionBar(false, "panelChange", zBooleanValue);
                if (!zLJJLL) {
                    return;
                }
                EventBusWrapper.post(new C1719970uka());
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi
    public void forceClose() {
        setState(AFLambdaS392S0000000_34.get$arr$(14));
    }

    public final ChatBottomApi getChatBottomApi() {
        return (ChatBottomApi) this.chatBottomApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ReceiveTextListener getReceiveTextListener() {
        return (ReceiveTextListener) this.receiveTextListener$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        this.canShowByPriority = false;
        setState(AFLambdaS392S0000000_34.get$arr$(16));
    }

    public boolean canDoSnapOp() {
        if (!this.sessionInfo.isStrangerChat() && !this.sessionInfo.isFormatChat()) {
            return true;
        }
        return false;
    }

    public boolean canShowByPriorityInBusiness() {
        if (this.canShowByPriority && this.suppressingBiz.isEmpty() && shouldShowInPanelType(getPanelApi().getPanelType())) {
            return true;
        }
        return false;
    }

    public boolean canShowWithCache() {
        if (!shouldShowInPanelType(getPanelApi().getPanelType()) || !C1719980ukb.LIZ(this.sessionInfo)) {
            return false;
        }
        return true;
    }

    public boolean canShowWithCache2() {
        if (!shouldShowInPanelType(getPanelApi().getPanelType()) || !C1719980ukb.LIZ(this.sessionInfo)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.SimplePriorityLogic
    public boolean shouldShow() {
        boolean zLJFF = C1719980ukb.LJFF(this.params.LIZ);
        IMModuleTag iMModuleTag = IMModuleTag.ActionBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldShow=");
        sb.append(zLJFF);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return zLJFF;
    }

    private final void observeIncentiveChat() {
        MutableLiveData<C1855830yHi> mutableLiveData;
        IncentiveChatServiceLogic incentiveService = getIncentiveService();
        if (incentiveService != null && (mutableLiveData = incentiveService.f) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514280JzT(new ALambdaS918S0100000_34(this, 38)));
        }
    }

    private final void observeRemove() {
        getViewModel().a.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514280JzT(new ALambdaS918S0100000_34(this, 40)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi
    public void forceCloseBigCard() {
        List<C1721670unK> list;
        C1721670unK c1721670unK;
        C1720120ukp c1720120ukp = (C1720120ukp) getState();
        if (c1720120ukp != null && (list = c1720120ukp.b) != null && (c1721670unK = (C1721670unK) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && c1721670unK.LJIILJJIL == 1) {
            this.noShowBigCard = true;
            setState(AFLambdaS392S0000000_34.get$arr$(15));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        if (((Boolean) IMActionBarJumpFixExp.LIZ.getValue()).booleanValue()) {
            List<C1721670unK> value = getActionBarDataStatus().getValue();
            if (value == null || value.isEmpty()) {
                ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 156);
                TransmitHandler transmitHandler = ThreadExtensionKt.LIZ;
                AsyncStackHandler.postAtFrontOfQueue(ThreadExtensionKt.LIZ, new RunnableC503540Ji9(aLambdaS865S0100000_34));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi
    public void showBigCard() {
        List<C1721670unK> list;
        C1721670unK c1721670unK;
        C1720120ukp c1720120ukp = (C1720120ukp) getState();
        if (c1720120ukp != null && (list = c1720120ukp.b) != null && (c1721670unK = (C1721670unK) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && c1721670unK.LJIILJJIL == 1) {
            this.noShowBigCard = false;
            if (this.curPanelType == -1) {
                setState(AFLambdaS392S0000000_34.get$arr$(19));
            }
        }
    }

    public final boolean useSnapReady() {
        List<C1721670unK> value = getActionBarDataStatus().getValue();
        if ((value != null && !value.isEmpty()) || this.mUid != C568800MCl.LIZLLL()) {
            return false;
        }
        SnapActionBarOp snapActionBarOp = SnapActionBarOp.a;
        String convId = this.sessionInfo.getConversationId();
        Intrinsics.checkNotNullParameter(convId, "convId");
        if (!SnapActionBarOp.b.containsKey(convId)) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ActionBarLogic.class, "idleTipsApi", "getIdleTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/inputtips/idletips/IdleTipsApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ActionBarLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ActionBarLogic.class, "incentiveService", "getIncentiveService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/IncentiveChatServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ActionBarLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ActionBarLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ActionBarLogic.class, "chatBottomApi", "getChatBottomApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/ChatBottomApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ActionBarLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    private final void observeConversationUpdate() {
        int size;
        List<ChatBot> chatBots;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        this.currentConsecutiveChatSwitch = C1755000vf5.LIZ(conversationLJII);
        if (conversationLJII != null && (chatBots = conversationLJII.getChatBots()) != null) {
            size = chatBots.size();
        } else {
            size = 0;
        }
        this.curConversationChatBotSize = size;
        getConversationInfoServiceLogic().h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514280JzT(new ALambdaS918S0100000_34(this, 37)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0uNO, X.0uc1] */
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData mutableLiveData;
        super.onCreate();
        observeRemove();
        observePanelChange();
        observeSilent();
        observeChatList();
        observeIncentiveChat();
        observeConversationUpdate();
        if (canDoSnapOp()) {
            SnapActionBarOp.a.LIZIZ(this.sessionInfo.getConversationId());
        }
        EventBusWrapper.register(this);
        final C1705600uNP actionbarReplyEmojiModel = getActionbarReplyEmojiModel();
        if (actionbarReplyEmojiModel != null) {
            final ListLogicApi listApi = getChatListApi();
            final SessionInfo sessionInfo = this.sessionInfo;
            Intrinsics.checkNotNullParameter(listApi, "listApi");
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            actionbarReplyEmojiModel.d.getClass();
            if (C1708870uSg.LJ(sessionInfo)) {
                ?? r1 = new InterfaceC1714660uc1() { // from class: X.0uNO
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
                    public final /* synthetic */ void queryMessage(List list, String str) {
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final void onDelMessage(Message message) {
                        actionbarReplyEmojiModel.Yk1(listApi, sessionInfo);
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final void onRecallMessage(Message message) {
                        actionbarReplyEmojiModel.Yk1(listApi, sessionInfo);
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final void onUpdateMessage(List<Message> list) {
                        actionbarReplyEmojiModel.Yk1(listApi, sessionInfo);
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final void newMessageArrive(List<Message> list, int i) {
                        actionbarReplyEmojiModel.Yk1(listApi, sessionInfo);
                    }

                    @Override // X.InterfaceC1714660uc1
                    public final void onSendMessageAsyncResp(Message message, boolean z) {
                        actionbarReplyEmojiModel.Yk1(listApi, sessionInfo);
                    }
                };
                actionbarReplyEmojiModel.a = r1;
                listApi.registerMessageListener(r1, false);
            }
        }
        C1705600uNP actionbarReplyEmojiModel2 = getActionbarReplyEmojiModel();
        if (actionbarReplyEmojiModel2 != null && (mutableLiveData = actionbarReplyEmojiModel2.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514280JzT(new ALambdaS896S0100000_12(this, 365)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        String conversationId;
        C1705600uNP actionbarReplyEmojiModel;
        super.onDestroy();
        ConcurrentHashMap<String, List<String>> concurrentHashMap = C1720080ukl.LIZ;
        InputPanelParams params = this.params;
        Intrinsics.checkNotNullParameter(params, "params");
        SessionInfo sessionInfo = params.LIZ;
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        Task.callInBackground(new ACallableS19S1100000_34(params, conversationId, 3));
        String conversationId2 = this.sessionInfo.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
        if (C1719980ukb.LIZJ == null) {
            C1719980ukb.LIZIZ.remove(conversationId2);
        }
        C1719980ukb.LIZJ = null;
        ((LinkedHashMap) SupportSchemaUtils.LIZ).clear();
        EventBusWrapper.unregister(this);
        if (C1705320uMx.LIZJ && (actionbarReplyEmojiModel = getActionbarReplyEmojiModel()) != null) {
            ListLogicApi listApi = getChatListApi();
            Intrinsics.checkNotNullParameter(listApi, "listApi");
            C1705590uNO c1705590uNO = actionbarReplyEmojiModel.a;
            if (c1705590uNO != null) {
                listApi.unregisterMessageListener(c1705590uNO);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        List<C1721670unK> value;
        super.onStop();
        if (((Boolean) IMActionBarJumpFixExp.LIZ.getValue()).booleanValue() && this.mUid == C568800MCl.LIZLLL() && canDoSnapOp() && (value = getActionBarDataStatus().getValue()) != null && !value.isEmpty()) {
            IMLog iMLog = IMLog.LIZ;
            SnapActionBarOp snapActionBarOp = SnapActionBarOp.a;
            String conversationId = this.sessionInfo.getConversationId();
            List<C1721670unK> value2 = getActionBarDataStatus().getValue();
            if (value2 == null) {
                value2 = CollectionsKt__CollectionsKt.emptyList();
            }
            SnapActionBarOp.LIZJ(conversationId, value2);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        IMLog2.LJIIJ(IMModuleTag.ActionBar, "show", null);
        this.canShowByPriority = true;
        showWithCache();
        if (AbIMPreloadWithRedDot.LIZ()) {
            refresh$default(this, new C1720070ukk(false, true, true, 8), false, false, this.isFirstShow, 6, null);
        } else {
            refresh$default(this, new C1720070ukk(false, false, false, 14), false, false, this.isFirstShow, 6, null);
        }
        ImPerfMonitor.LIZIZ(this.sessionInfo.getConversationId(), "show");
        this.isFirstShow = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0110  */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showWithCache() {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic.showWithCache():void");
    }

    public void onFetchData(List<C1721670unK> result) {
        boolean z;
        Intrinsics.checkNotNullParameter(result, "result");
        C1705600uNP actionbarReplyEmojiModel = getActionbarReplyEmojiModel();
        if (actionbarReplyEmojiModel != null) {
            Iterator<T> it = result.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C1721670unK) next).LJIIIIZZ instanceof C1717060uft) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
            z = false;
            if (z != actionbarReplyEmojiModel.e) {
                actionbarReplyEmojiModel.e = z;
            }
        }
    }

    @Subscribe
    public final void onRefreshEvent(C1720320ul9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMModuleTag iMModuleTag = IMModuleTag.ActionBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionbarManager event start fresh ");
        sb.append(event.LIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Task.call(new ACallableS127S0200000_34(event, this, 5), ImThreadManager.LJFF());
    }

    @Subscribe
    public final void onVisibilityNotified(C1717050ufs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.sessionInfo.isSameConversation(event.LIZJ) && Intrinsics.areEqual(event.LIZ, "show_menu")) {
            if (event.LIZIZ) {
                this.suppressingBiz.remove(event.LIZ);
                showActionBar$default(this, false, null, false, 7, null);
            } else {
                this.suppressingBiz.add(event.LIZ);
                hideActionBar$default(this, true, null, false, 6, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.suppressingBiz = new HashSet<>();
        this.mUid = C568800MCl.LIZLLL();
        this.isFirstShow = true;
        this.receiveTextListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 157));
        this.viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 158));
        this.actionbarReplyEmojiModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 155));
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.idleTipsApi$delegate = getInjectionAware().LJIIIZ(this, IdleTipsApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.incentiveService$delegate = getInjectionAware().LJI(this, IncentiveChatServiceLogic.class, null);
        this.params = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.chatListApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.chatBottomApi$delegate = getInjectionAware().LJIIIZ(this, ChatBottomApi.class, null);
        this.curPanelType = -1;
        this.notifyEvent = new MutableLiveData<>();
        this.actionBarDataStatus = new MutableLiveData<>();
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
    }

    private final void forceCheckConfigNet(boolean z, Function0<Unit> function0) {
        if (!z) {
            StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
            if (StrategyConfigManager.LJIILIIL() != null) {
                function0.invoke();
                return;
            }
        }
        StrategyConfigManager.LIZ(StrategyConfigManager.a, z, function0, false, 0, 12);
    }

    public final boolean isSameData(List<C1721670unK> list, List<C1721670unK> list2) {
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!list.get(i).LIZIZ(list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final void hideActionBar(final boolean z, final String changeFrom, final boolean z2) {
        Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
        setState(new Function1<C1720120ukp, C1720120ukp>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic.hideActionBar.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1720120ukp invoke(C1720120ukp c1720120ukp) {
                C1720120ukp setState = c1720120ukp;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                C1720120ukp c1720120ukpLIZ = C1720120ukp.LIZ(setState, z, null, false, false, true, false, 78);
                String str = changeFrom;
                boolean z3 = z2;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c1720120ukpLIZ.h = str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hideActionBar_");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                c1720120ukpLIZ.i = strRelease;
                c1720120ukpLIZ.j = z3;
                return c1720120ukpLIZ;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showActionBar(final boolean z, final String changeFrom, final boolean z2) {
        List<C1721670unK> list;
        C1720120ukp c1720120ukp;
        List<C1721670unK> list2;
        C1721670unK c1721670unK;
        Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
        C1720120ukp c1720120ukp2 = (C1720120ukp) getState();
        if (c1720120ukp2 != null) {
            list = c1720120ukp2.b;
        } else {
            list = null;
        }
        if (C1748690vUu.LIZIZ(list)) {
            if (!C1719980ukb.LIZ(this.sessionInfo) || ((c1720120ukp = (C1720120ukp) getState()) != null && (list2 = c1720120ukp.b) != null && (c1721670unK = list2.get(0)) != null && c1721670unK.LJIILJJIL == 1 && this.noShowBigCard)) {
                setState(new ALambdaS85S1000000_34(changeFrom, 0));
            } else {
                setState(new Function1<C1720120ukp, C1720120ukp>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic.showActionBar.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ C1720120ukp invoke(C1720120ukp c1720120ukp3) {
                        boolean z3;
                        C1720120ukp setState = c1720120ukp3;
                        Intrinsics.checkNotNullParameter(setState, "$this$setState");
                        ActionBarLogic actionBarLogic = ActionBarLogic.this;
                        if (actionBarLogic.canShowByPriority && actionBarLogic.getSuppressingBiz().isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        C1720120ukp c1720120ukpLIZ = C1720120ukp.LIZ(setState, z, null, false, z3, false, false, 110);
                        String str = changeFrom;
                        boolean z4 = z2;
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        c1720120ukpLIZ.h = str;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showActionBar_");
                        sb.append(str);
                        String strRelease = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        c1720120ukpLIZ.i = strRelease;
                        c1720120ukpLIZ.j = z4;
                        return c1720120ukpLIZ;
                    }
                });
            }
        }
    }

    public final void refresh(final C1720070ukk refreshActionbarConfigParam, final boolean z, final boolean z2, final boolean z3) {
        Intrinsics.checkNotNullParameter(refreshActionbarConfigParam, "refreshActionbarConfigParam");
        if (!this.canShowByPriority) {
            return;
        }
        if (!C1719980ukb.LIZ(this.sessionInfo)) {
            setState(AFLambdaS392S0000000_34.get$arr$(17));
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.ActionBar, "refresh start", null);
        IMLog2.LJIIJ(IMModuleTag.GROUP_PFP, "acb refresh start", null);
        forceCheckConfigNet(z, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic.refresh.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Task taskCall = Task.call(new ACallableS15S0210000_34(refreshActionbarConfigParam, z, this, 0), ImThreadManager.LJFF());
                final ActionBarLogic actionBarLogic = this;
                final C1720070ukk c1720070ukk = refreshActionbarConfigParam;
                final boolean z4 = z2;
                final boolean z5 = z3;
                taskCall.continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic.refresh.2.2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // bolts.Continuation
                    public final Object then(Task<List<C1721670unK>> task) {
                        Map map;
                        Map map2;
                        Boolean bool;
                        Boolean bool2;
                        List<C1721670unK> list;
                        Boolean bool3;
                        actionBarLogic.onFetchDataSuccess();
                        final List<C1721670unK> actionDataList = task.getResult();
                        if (actionDataList == null) {
                            actionDataList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        ConcurrentHashMap<String, List<String>> concurrentHashMap = C1720080ukl.LIZ;
                        final String convId = actionBarLogic.getSessionInfo().getConversationId();
                        final String chatType = actionBarLogic.getParams().LIZJ();
                        Intrinsics.checkNotNullParameter(convId, "convId");
                        Intrinsics.checkNotNullParameter(actionDataList, "actionDataList");
                        Intrinsics.checkNotNullParameter(chatType, "chatType");
                        Lazy lazy = AcbMonitorSetting.LIZIZ;
                        Map map3 = (Map) lazy.getValue();
                        if ((map3 != null && (bool3 = (Boolean) map3.get("acb_show_monitor")) != null && bool3.booleanValue()) || (((map = (Map) lazy.getValue()) != null && (bool2 = (Boolean) map.get("acb_reload_diff")) != null && bool2.booleanValue()) || ((map2 = (Map) lazy.getValue()) != null && (bool = (Boolean) map2.get("acb_leave_chat_diff")) != null && bool.booleanValue()))) {
                            Task.callInBackground(new Callable() { // from class: X.0ukj
                                /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
                                @Override // java.util.concurrent.Callable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final java.lang.Object call() {
                                    /*
                                        Method dump skipped, instructions count: 299
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1720060ukj.call():java.lang.Object");
                                }
                            });
                        }
                        if (task.getError() != null) {
                            Ensure.ensureNotReachHere(task.getError(), "ActionbarManager init error");
                            IMModuleTag iMModuleTag = IMModuleTag.ActionBar;
                            Exception error = task.getError();
                            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
                            IMLog2.LIZLLL(iMModuleTag, "ActionbarManager init", error);
                        }
                        IMModuleTag iMModuleTag2 = IMModuleTag.ActionBar;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get data size=");
                        sb.append(actionDataList.size());
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb), null);
                        if (C1748690vUu.LIZIZ(actionDataList)) {
                            ActionBarLogic actionBarLogic2 = actionBarLogic;
                            C1720120ukp c1720120ukp = (C1720120ukp) actionBarLogic2.getState();
                            if (c1720120ukp != null) {
                                list = c1720120ukp.b;
                            } else {
                                list = null;
                            }
                            if (!actionBarLogic2.isSameData(actionDataList, list)) {
                                IMLog2.LJIIJ(iMModuleTag2, "refresh actionbarView", null);
                                actionBarLogic.setState(new ALambdaS58S0210000_34((List) actionDataList, (List<C1721670unK>) c1720070ukk, (C1720070ukk) z4, false));
                                if (actionBarLogic.canShowByPriorityInBusiness()) {
                                    IMKevaConfig.Companion.getClass();
                                    C1750190vXK.LIZ().setHasActionbar(actionBarLogic.getSessionInfo().getConversationId(), true);
                                    actionBarLogic.setState(new ALambdaS41S0010000_34(z5, 1));
                                } else {
                                    IMKevaConfig.Companion.getClass();
                                    C1750190vXK.LIZ().setHasActionbar(actionBarLogic.getSessionInfo().getConversationId(), false);
                                }
                            } else {
                                IMLog2.LJIIJ(iMModuleTag2, "same data,no refresh actionbarView", null);
                            }
                        } else {
                            IMLog2.LJIIJ(iMModuleTag2, "no data,hide actionbarView", null);
                            IMKevaConfig.Companion.getClass();
                            C1750190vXK.LIZ().setHasActionbar(actionBarLogic.getSessionInfo().getConversationId(), false);
                            actionBarLogic.setState(new ALambdaS918S0100000_34(actionDataList, (List<C1721670unK>) 41));
                        }
                        actionBarLogic.getActionBarDataStatus().setValue(actionDataList);
                        return actionBarLogic.setState(AFLambdaS392S0000000_34.get$arr$(18));
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return Unit.INSTANCE;
            }
        });
    }

    public static /* synthetic */ void hideActionBar$default(ActionBarLogic actionBarLogic, boolean z, String str, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = true;
            }
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            actionBarLogic.hideActionBar(z, str, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideActionBar");
    }

    public static /* synthetic */ void showActionBar$default(ActionBarLogic actionBarLogic, boolean z, String str, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = true;
            }
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            actionBarLogic.showActionBar(z, str, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showActionBar");
    }

    public static /* synthetic */ void refresh$default(ActionBarLogic actionBarLogic, C1720070ukk c1720070ukk, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            if ((i & 8) != 0) {
                z3 = false;
            }
            actionBarLogic.refresh(c1720070ukk, z, z2, z3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
    }
}

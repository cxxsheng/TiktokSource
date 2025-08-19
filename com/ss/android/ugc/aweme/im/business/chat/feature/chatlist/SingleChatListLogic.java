package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist;

import X.C0FXV;
import X.C0MOR;
import X.C0MPA;
import X.C0UUX;
import X.C1714190ubG;
import X.C1717160ug3;
import X.C1717280ugF;
import X.C1717540ugf;
import X.C1720200ukx;
import X.C1720620uld;
import X.C1723010upU;
import X.C1723020upV;
import X.C1723040upX;
import X.C1723200upn;
import X.C1723280upv;
import X.C1723290upw;
import X.C1723450uqC;
import X.C1728220uxt;
import X.C1729600v07;
import X.C1729700v0H;
import X.C1731250v2m;
import X.C1731290v2q;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1747530vT2;
import X.C1748700vUv;
import X.C1750140vXF;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1754620veT;
import X.C1866710yZG;
import X.C1AK7;
import X.C20437114rG;
import X.C2119008Bt;
import X.C514480Jzn;
import X.C559630LqQ;
import X.C568800MCl;
import X.C574440MYd;
import X.C575770MbM;
import X.C582190Mli;
import X.C960210azA;
import X.C970200bFH;
import X.InterfaceC1714660uc1;
import X.InterfaceC1723110upe;
import X.InterfaceC1851250yAK;
import X.InterfaceC557060LmH;
import Y.AContinuationS679S0100000_34;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.abtest.ABFormatComponentReduceExp;
import com.ss.android.ugc.aweme.im.abtest.ABIMMedicalConvMsgDelSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMMedicalConvMsgLimitSetting;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatReflowSetting;
import com.ss.android.ugc.aweme.im.abtest.IMVirtualAccountNoticeSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.urgereply.UrgeReplyUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.single.SingleChatListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.single.SlideLeftHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.utils.ChatLocalMessageSender;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.StrangeGreetEmojiViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.SingleTitleLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model.JoinFansGroupContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.PromptCreateFansGroupContent;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OfflineNotificationServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserLabelServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.AddInviteFansGroupCardViewModel;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.proto.InsertNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMCanInviteCFSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImServiceMedicalChatIdentityCardSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FastEnterPersonalHomeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.CardEntryResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.servicechat.ServiceChatManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.BackFlowInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.screen.ScreenshotManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class SingleChatListLogic extends ChatListLogic implements SingleChatListApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty businessServiceLogic$delegate;
    public C0MOR expressionResponses;
    public final BehaviorSubject<Boolean> fetchSingleChatBusinessInfoDone;
    public final BehaviorSubject<Boolean> fetchSingleChatUserInfoDone;
    public Message greetMessage;
    public boolean hasQueriedSecondInfoOther;
    public boolean hasRequestedEnterChat;
    public final Lazy inviteOtherFansGroupViewModel$delegate;
    public boolean isConversationReady;
    public boolean isFetchStrangeMessageEmpty;
    public boolean isFetchUserStatus;
    public boolean isMessageEmptyOrOpen;
    public boolean isQueryMsgStatus;
    public Message lastNonSystemMessage;
    public final ReadOnlyProperty localCardApi$delegate;
    public final C1723200upn mEnterpriseChatPanelDelegate;
    public IMUser mLocalUser;
    public Message mTipsMessage;
    public InterfaceC1723110upe markFriendStatusChangedListener;
    public List<Message> queryList;
    public final ScreenshotManager screenshotManager;
    public Message singleChatEnterMessage;
    public final ReadOnlyProperty singleEnterChatRequestServiceLogic$delegate;
    public final SingleSessionInfo singleSessionInfo;
    public final ReadOnlyProperty singleTitleLogicApi$delegate;
    public final SlideLeftHelper slideLeftHelper;
    public Message topIdMsgForStranger;
    public Message topIdentityMessage;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;
    public final ReadOnlyProperty userLabelServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() throws NumberFormatException {
        onSingleChatListLogicCreate();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatRipsOptExp.LIZ();
    }

    private final boolean chatInHalfScreen() {
        return getSessionInfo().getLoadingByHalfScreen();
    }

    private final AddInviteFansGroupCardViewModel getInviteOtherFansGroupViewModel() {
        return (AddInviteFansGroupCardViewModel) this.inviteOtherFansGroupViewModel$delegate.getValue();
    }

    private final LocalMessageApi getLocalCardApi() {
        return (LocalMessageApi) this.localCardApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final boolean getShowStrangeGreet() {
        return getChatListMessagePipelineHandler().LIZIZ.b1;
    }

    private final AbsEnterChatRequestServiceLogic getSingleEnterChatRequestServiceLogic() {
        return (AbsEnterChatRequestServiceLogic) this.singleEnterChatRequestServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final SingleTitleLogicApi getSingleTitleLogicApi() {
        return (SingleTitleLogicApi) this.singleTitleLogicApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final SingleUserLabelServiceLogic getUserLabelServiceLogic() {
        return (SingleUserLabelServiceLogic) this.userLabelServiceLogic$delegate.getValue(this, $$delegatedProperties[5]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void checkConversation() {
        BaseChatBusinessServiceLogic businessServiceLogic = getBusinessServiceLogic();
        if (businessServiceLogic != null) {
            businessServiceLogic.LJIILLIIL(0);
        }
    }

    public final BaseChatBusinessServiceLogic getBusinessServiceLogic() {
        return (BaseChatBusinessServiceLogic) this.businessServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0upP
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
            public final void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                C1731680v3T.LJIIJ(this.a.getSessionInfo().getConversationId(), list);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String from) throws JSONException {
                Intrinsics.checkNotNullParameter(from, "from");
                this.a.mEnterpriseChatPanelDelegate.LIZIZ(list);
                if (list != null && !list.isEmpty()) {
                    EventBusWrapper.postSticky(new C581730Mky(this.a.getSessionInfo(), list));
                }
                SingleChatListLogic singleChatListLogic = this.a;
                singleChatListLogic.isQueryMsgStatus = true;
                singleChatListLogic.queryList = list;
                Message message = null;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!C1729600v07.LJJJJIZL((Message) next)) {
                            message = next;
                            break;
                        }
                    }
                    message = message;
                }
                singleChatListLogic.lastNonSystemMessage = message;
                this.a.tryQueryInfoOtherSecond();
                this.a.tryRequestEnterChatWhenUserAndMsgReady();
            }
        }, false);
        tryBuildIdentityMessageCache();
        super.onCreateOpt();
    }

    private final void addSingleChatEnterMessage() {
        Message message = this.singleChatEnterMessage;
        if (message != null) {
            List<Message> listLIZJ = getMMessageModel().LIZJ();
            android.os.Message message2 = StepTaskUtil.LIZ;
            listLIZJ.add(StepTaskUtil.LJIIIIZZ(listLIZJ, message), message);
        }
    }

    private final ScreenshotManager createScreenManager() {
        if (getSessionInfo().isFormatChat() && ABFormatComponentReduceExp.LIZ()) {
            return null;
        }
        return new ScreenshotManager();
    }

    private final boolean isEnterPriseChat() {
        if (this.singleSessionInfo.getChatType() == 2) {
            return true;
        }
        IMUser iMUser = this.mLocalUser;
        if (iMUser == null || iMUser.getCommerceUserLevel() <= 0) {
            return false;
        }
        this.singleSessionInfo.setChatType(2);
        return true;
    }

    private final boolean showUpdateTipsMessage() {
        if (getSessionInfo().getChatType() == 3 || getSessionInfo().getEnterFrom() != 3) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void doLogicAfterFirstFrame() throws NumberFormatException {
        super.doLogicAfterFirstFrame();
        tryBuildStrangerIDMsg();
        if (this.singleSessionInfo.getChatType() == 1) {
            this.isFetchStrangeMessageEmpty = true;
            checkAndRealShowStrangeGreetEmoji();
        } else {
            this.isFetchStrangeMessageEmpty = true;
            checkAndRealShowStrangeGreetEmoji();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
        UrgeReplyUtils urgeReplyUtils = UrgeReplyUtils.LIZ;
        String conversationId = getSessionInfo().getConversationId();
        urgeReplyUtils.getClass();
        UrgeReplyUtils.LIZIZ(conversationId);
    }

    private final boolean canShowServiceIdentity() {
        List<Long> roleIds;
        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
        IMUser iMUser = this.mLocalUser;
        List<Long> roleIds2 = null;
        if (iMUser != null) {
            roleIds = iMUser.getRoleIds();
        } else {
            roleIds = null;
        }
        if (C1750140vXF.LIZJ(roleIds)) {
            IMUser iMUser2 = this.mLocalUser;
            if (iMUser2 != null) {
                roleIds2 = iMUser2.getRoleIds();
            }
            if (C1717540ugf.LIZ() != 2 || !C1748700vUv.LJIJJLI(roleIds2) || C1748700vUv.LJIJJ(roleIds2)) {
                return true;
            }
        }
        return false;
    }

    private final boolean canShowServiceMedical() {
        List<Long> roleIds;
        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
        IMUser iMUser = this.mLocalUser;
        if (iMUser != null) {
            roleIds = iMUser.getRoleIds();
        } else {
            roleIds = null;
        }
        if (!C1750140vXF.LIZJ(roleIds) && DefaultFlavorService.LIZIZ().LJJJJLL() && ((Number) ImServiceMedicalChatIdentityCardSetting.LIZ.getValue()).intValue() <= 0 && ServiceChatManager.LJ(this.mLocalUser)) {
            return true;
        }
        return false;
    }

    public final boolean checkAndHideStrangeGreetEmoji() {
        Conversation conversationLJII;
        if (!getShowStrangeGreet() || (conversationLJII = C1723450uqC.LIZ().LJII(this.singleSessionInfo.getConversationId())) == null) {
            return false;
        }
        Message message = this.greetMessage;
        if (message != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(message);
            refresh(arrayList, 3, "SingleChatPanel.checkAndHideStrangeGreetEmoji");
        }
        C1720620uld.LIZJ(conversationLJII, "a:s_has_closed_stranger_greet_tip", ProfileManager.VERSION);
        setShowStrangeGreet(false);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.single.SingleChatListApi
    public boolean checkIdentityFirstScreenShow() {
        ChatLinearLayoutManager chatLinearLayoutManager = (ChatLinearLayoutManager) getInjectionAware().get(ChatLinearLayoutManager.class, null);
        int iLJIJI = chatLinearLayoutManager.LJIJI();
        int iLJIJJ = chatLinearLayoutManager.LJIJJ();
        if (iLJIJI > iLJIJJ) {
            return false;
        }
        while (true) {
            Message messageLJII = getMAdapterController().LJII(iLJIJI);
            if (messageLJII != null && Intrinsics.areEqual(messageLJII, this.topIdentityMessage)) {
                return true;
            }
            if (iLJIJI != iLJIJJ) {
                iLJIJI++;
            } else {
                return false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        InterfaceC1723110upe interfaceC1723110upe;
        super.onDestroy();
        if (IMCanInviteCFSetting.LIZ() && (interfaceC1723110upe = this.markFriendStatusChangedListener) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unregister ");
            sb.append(interfaceC1723110upe);
            IMLog.LIZ(StringBuilderCache.release(sb));
            PlatformAbility.LIZIZ.getAwemeUser().LIZLLL(interfaceC1723110upe);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleChatListLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleChatListLogic.class, "businessServiceLogic", "getBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/BaseChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleChatListLogic.class, "singleEnterChatRequestServiceLogic", "getSingleEnterChatRequestServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleChatListLogic.class, "singleTitleLogicApi", "getSingleTitleLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/SingleTitleLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SingleChatListLogic.class, "localCardApi", "getLocalCardApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/happybirthday/LocalMessageApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SingleChatListLogic.class, "userLabelServiceLogic", "getUserLabelServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/SingleUserLabelServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    private final void addLocalCreateGroupTipsCard() {
        if (C1754050vdY.LJ().LIZ.getInt("key_prompt_create_group_times", 0) < 5 && !C1754050vdY.LJ().LJJIL(getSessionInfo().getConversationId())) {
            PromptCreateFansGroupContent promptCreateFansGroupContent = new PromptCreateFansGroupContent();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
            if (conversationLJII == null) {
                return;
            }
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
            builderLIZ.conversation(conversationLJII);
            builderLIZ.msgType(9985);
            builderLIZ.content(GsonUtil.LJIIJJI(promptCreateFansGroupContent));
            Message messageBuild = builderLIZ.build();
            messageBuild.setMsgStatus(5);
            Keva keva = C1754050vdY.LJ().LIZ;
            keva.storeInt("key_prompt_create_group_times", keva.getInt("key_prompt_create_group_times", 0) + 1);
            C1714190ubG chatListMessagePipelineHandler = getChatListMessagePipelineHandler();
            Intrinsics.checkNotNull(messageBuild);
            chatListMessagePipelineHandler.LJFF(messageBuild, "single_chat_enter_message", null);
        }
    }

    public final void checkAndPushNoticeForRealNameChange() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null) {
            return;
        }
        Map<String, String> localExt = conversationLJII.getLocalExt();
        if (localExt == null) {
            localExt = new LinkedHashMap<>();
        }
        if (!StringsKt__StringsJVMKt.equals$default(localExt.get("key_real_name_notice"), ProfileManager.VERSION, false, 2, null)) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            SystemContent systemContent = new SystemContent();
            systemContent.setType(9998);
            systemContent.setTips(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113ab8));
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
            builderLIZ.conversation(conversationLJII);
            builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
            builderLIZ.msgType(1);
            Message messageBuild = builderLIZ.build();
            messageBuild.setMsgStatus(5);
            CommonExtKt.addMessage(messageBuild, null);
            C1720620uld.LIZJ(conversationLJII, "key_real_name_notice", ProfileManager.VERSION);
        }
    }

    public final void initInviteFansGroupCard() {
        LocalMessageApi localCardApi = getLocalCardApi();
        if (localCardApi != null) {
            localCardApi.regInsertCard2MsgListReq(getInviteOtherFansGroupViewModel());
        }
        AddInviteFansGroupCardViewModel inviteOtherFansGroupViewModel = getInviteOtherFansGroupViewModel();
        LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
        inviteOtherFansGroupViewModel.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        lifecycleOwner.getLifecycle().addObserver(inviteOtherFansGroupViewModel);
        ((LiveData) getInviteOtherFansGroupViewModel().c.getValue()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 7));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        super.onPause();
        ScreenshotManager screenshotManager = this.screenshotManager;
        if (screenshotManager != null) {
            Object objLIZ = getInjectionAware().LIZ(Boolean.class, "halfMode");
            boolean loadingByFragmentInFullScreen = getSessionInfo().getLoadingByFragmentInFullScreen();
            if (!(!SettingsManager.getInstance().getBooleanValue("im_once_text_sceen_open_setting", true)) && ImTextOnceViewShowExperiment.LIZIZ) {
                Disposable disposable = screenshotManager.d;
                if (disposable != null) {
                    disposable.dispose();
                }
                screenshotManager.c = null;
                screenshotManager.a = -1;
                screenshotManager.b = null;
                if (Intrinsics.areEqual(objLIZ, Boolean.TRUE) || loadingByFragmentInFullScreen) {
                    screenshotManager.stopObserver();
                }
                screenshotManager.e = null;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        initSessionMsgBlockStatus();
        ScreenshotManager screenshotManager = this.screenshotManager;
        if (screenshotManager != null) {
            screenshotManager.LIZ(getSessionInfo().getConversationId(), getSessionInfo().getChatRoomId(), (ChatLinearLayoutManager) getInjectionAware().get(ChatLinearLayoutManager.class, null), (Boolean) getInjectionAware().LIZ(Boolean.class, "halfMode"), getSessionInfo().getLoadingByFragmentInFullScreen(), this);
        }
    }

    public void tryBuildIdentityMessageCache() {
        Conversation conversationLJII;
        if (PlatformAbility.LIZIZ.getAccount().LJI() || (conversationLJII = C1723450uqC.LIZ().LJII(this.singleSessionInfo.getConversationId())) == null) {
            return;
        }
        String localKV = conversationLJII.getLocalKV("key_top_identity_msg");
        if (!TextUtils.isEmpty(localKV)) {
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            this.topIdentityMessage = SDKManager.o.getBeanCreateService().deserializeMessage(localKV);
            C1714190ubG chatListMessagePipelineHandler = getChatListMessagePipelineHandler();
            Message message = this.topIdentityMessage;
            chatListMessagePipelineHandler.getClass();
            if (message != null) {
                chatListMessagePipelineHandler.LIZIZ.B.put("top_identity_message", message);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:4:0x0013, B:6:0x0019, B:8:0x0023, B:10:0x0029, B:11:0x0037), top: B:22:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initSessionMsgBlockStatus() {
        /*
            r6 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.getSessionInfo()
            java.lang.String r0 = r0.getConversationId()
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            r5 = 0
            if (r0 == 0) goto L37
            java.util.Map r1 = r0.getExt()     // Catch: java.lang.Throwable -> L40
            if (r1 == 0) goto L37
            java.lang.String r0 = "a:ec_shop_card_msg_block_setting"
            java.lang.Object r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L40
            if (r2 == 0) goto L37
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L37
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L40
            r1.<init>()     // Catch: java.lang.Throwable -> L40
            java.lang.Class<X.0upW> r0 = X.C1723030upW.class
            java.lang.Object r3 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L40
            X.0upW r3 = (X.C1723030upW) r3     // Catch: java.lang.Throwable -> L40
            goto L59
        L37:
            X.0upW r3 = new X.0upW     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = "1"
            r0 = r1
            r3.<init>(r1, r0)     // Catch: java.lang.Throwable -> L40
            goto L59
        L40:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.chatlist.sin10"
            java.lang.String r2 = "insesmsblsta"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = 12
            X.C559630LqQ.LJI(r4, r5, r5, r0)
            X.0upW r3 = new X.0upW
            java.lang.String r1 = "1"
            r0 = r1
            r3.<init>(r1, r0)
        L59:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.getSessionInfo()
            java.util.Map r0 = r0.getBlockMsgLocalStatus()
            if (r0 != 0) goto L6f
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r6.getSessionInfo()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.setBlockMsgLocalStatus(r0)
        L6f:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.getSessionInfo()
            java.util.Map r2 = r0.getBlockMsgLocalStatus()
            if (r2 == 0) goto L8b
            java.lang.String r1 = r3.LIZ()
            java.lang.String r0 = "daily_activity_goods_card"
            r2.put(r0, r1)
            java.lang.String r1 = "shop_coupon_card"
            java.lang.String r0 = r3.LIZJ()
            r2.put(r1, r0)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic.initSessionMsgBlockStatus():void");
    }

    public final boolean checkAndRealShowStrangeGreetEmoji() {
        String secUid;
        final Conversation conversationLJII;
        IMUser fromUser;
        IMUser fromUser2;
        if (C1720200ukx.LIZLLL || getShowStrangeGreet() || !this.isMessageEmptyOrOpen || !this.isFetchStrangeMessageEmpty || !this.isFetchUserStatus) {
            return false;
        }
        IMUser fromUser3 = this.singleSessionInfo.getFromUser();
        List<Long> roleIds = null;
        if (fromUser3 != null) {
            secUid = fromUser3.getSecUid();
        } else {
            secUid = null;
        }
        if (TextUtils.isEmpty(secUid) || ConversationExtKt.LLJJJ(getSessionInfo())) {
            return false;
        }
        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
        IMUser iMUser = this.mLocalUser;
        if (iMUser != null) {
            roleIds = iMUser.getRoleIds();
        }
        if (C1750140vXF.LIZJ(roleIds) || (conversationLJII = C1723450uqC.LIZ().LJII(this.singleSessionInfo.getConversationId())) == null) {
            return false;
        }
        setShowStrangeGreet(true);
        if (showStrangeGreetEmoji(conversationLJII) && (((fromUser = this.singleSessionInfo.getFromUser()) == null || fromUser.getFollowStatus() != 2) && (fromUser2 = this.singleSessionInfo.getFromUser()) != null)) {
            Callback callback = new Callback() { // from class: X.0upT
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    List<? extends Emoji> list = (List) obj;
                    if (list != null && !list.isEmpty()) {
                        this.LIZ.addStrangeGreetEmoji(conversationLJII, list);
                        C1720620uld.LIZJ(conversationLJII, "a:s_has_closed_stranger_greet_tip", "0");
                    }
                }
            };
            ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
            if (!PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON() && !ServiceChatManager.LJ(fromUser2)) {
                ChatRoomApiUtil.LIZ.fetchGreetEmoji(fromUser2.getSecUid()).continueWith(new AContinuationS679S0100000_34((Object) callback, 26), Task.UI_THREAD_EXECUTOR);
                return true;
            }
        }
        return true;
    }

    public final void checkShowVirtualAccountNotice() {
        IMUser iMUser;
        List<Long> roleIds;
        String uid;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null || (iMUser = this.mLocalUser) == null || (roleIds = iMUser.getRoleIds()) == null || !roleIds.contains(31L) || (uid = iMUser.getUid()) == null) {
            return;
        }
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().hasVirtualAccountNoticeShown(uid)) {
            return;
        }
        String strLJIILL = C1729700v0H.LJIILL(iMUser, true, "contact.name", getSessionInfo().getConversationId());
        C1723040upX c1723040upX = (C1723040upX) IMVirtualAccountNoticeSettings.LIZIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJIILL);
        sb.append("是 {{1}} ");
        sb.append(c1723040upX.LIZJ());
        String strRelease = StringBuilderCache.release(sb);
        SystemContent systemContent = new SystemContent();
        systemContent.setType(146);
        systemContent.setTips(strRelease);
        SystemContent.Key key = new SystemContent.Key();
        key.setAction(4);
        key.setLink(c1723040upX.LIZ());
        key.setKey(ProfileManager.VERSION);
        key.setName(c1723040upX.LIZIZ());
        systemContent.setTemplate(new SystemContent.Key[]{key});
        try {
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
            builderLIZ.conversation(conversationLJII);
            builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
            builderLIZ.msgType(1);
            Message messageBuild = builderLIZ.build();
            messageBuild.setMsgStatus(5);
            messageBuild.putLocalCache(-1, Boolean.TRUE);
            C1736770vBg.LIZ(messageBuild, null, null, null);
            C1750190vXK.LIZ().setVirtualAccountNoticeShown(uid, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.chatlist.sin10", "chsviracc1not", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
    }

    public final void tryBuildStrangerIDMsg() throws NumberFormatException {
        Conversation conversationLJII;
        String nickname;
        long j;
        if (this.topIdMsgForStranger == null && (conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId())) != null && ConversationExtKt.LLJJIJI(conversationLJII) && !canShowServiceIdentity() && !canShowServiceMedical()) {
            IMUser fromUser = this.singleSessionInfo.getFromUser();
            FastEnterPersonalHomeContent fastEnterPersonalHomeContent = new FastEnterPersonalHomeContent();
            String secUid = null;
            if (fromUser != null) {
                nickname = fromUser.getNickname();
            } else {
                nickname = null;
            }
            fastEnterPersonalHomeContent.setNickname(nickname);
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
            builderLIZ.LIZ.conversationId = getSessionInfo().getConversationId();
            builderLIZ.msgType(9987);
            builderLIZ.content(GsonUtil.LJIIJJI(fastEnterPersonalHomeContent));
            Message messageBuild = builderLIZ.build();
            messageBuild.setMsgStatus(2);
            String singleChatFromUserId = getSessionInfo().getSingleChatFromUserId();
            if (singleChatFromUserId != null) {
                j = Long.parseLong(singleChatFromUserId);
            } else {
                j = -1;
            }
            messageBuild.setSender(j);
            IMUser singleChatFromUser = getSessionInfo().getSingleChatFromUser();
            if (singleChatFromUser != null) {
                secUid = singleChatFromUser.getSecUid();
            }
            messageBuild.setSecSender(secUid);
            messageBuild.setCreatedAt(0L);
            messageBuild.setMsgId(0L);
            messageBuild.addLocalExt("s:message_index_is_first", ProfileManager.VERSION);
            this.topIdMsgForStranger = messageBuild;
            C1714190ubG chatListMessagePipelineHandler = getChatListMessagePipelineHandler();
            Message message = this.topIdMsgForStranger;
            chatListMessagePipelineHandler.getClass();
            if (message != null) {
                chatListMessagePipelineHandler.LIZIZ.B.put("stranger_top_avatar", message);
            }
        }
    }

    public final void tryMobEnterChatAfter() {
        String str;
        List<Long> roleIds;
        String str2;
        HashMap map = new HashMap();
        if (getSessionInfo().isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        map.put("chat_type", str);
        map.put("conversation_id", getSessionInfo().getConversationId());
        map.put("enter_from", getSessionInfo().getEnterFromForMob());
        map.put("enter_method", getSessionInfo().getEnterMethodForMob());
        map.put("to_user_id", getSessionInfo().getSingleChatFromUserId());
        IMUser singleChatFromUser = getSessionInfo().getSingleChatFromUser();
        if (singleChatFromUser != null) {
            roleIds = singleChatFromUser.getRoleIds();
        } else {
            roleIds = null;
        }
        map.put("to_role_ids", String.valueOf(roleIds));
        for (Map.Entry entry : ((LinkedHashMap) C1717280ugF.LJFF(getSessionInfo().getSingleChatFromUserId())).entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        SingleTitleLogicApi singleTitleLogicApi = getSingleTitleLogicApi();
        if (singleTitleLogicApi != null && singleTitleLogicApi.getUserOnlineDotShow()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("online_dot", str2);
        C1866710yZG.LJFF("enter_chat_after", map);
    }

    private final void onSingleChatListLogicCreate() throws NumberFormatException {
        MutableLiveData<IMUser> mutableLiveDataLJIIZILJ;
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        C1AK7<IMUser> c1ak7LJIJ;
        MutableLiveData<Conversation> mutableLiveDataLJIIZILJ2;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        tryBuildStrangerIDMsg();
        if (IMCanInviteCFSetting.LIZ()) {
            InterfaceC1851250yAK awemeUser = PlatformAbility.LIZIZ.getAwemeUser();
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            InterfaceC1723110upe interfaceC1723110upe = new InterfaceC1723110upe() { // from class: X.0upc
                @Override // X.InterfaceC1723110upe
                public final void LIZ(C962160b2J c962160b2J) {
                    String uid;
                    String secUid;
                    int iHashCode;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mark friend ");
                    sb.append(c962160b2J);
                    IMLog.i(StringBuilderCache.release(sb));
                    int i = c962160b2J.LIZIZ;
                    if (i == 1 || i == 2) {
                        IMUser fromUser = this.LIZ.singleSessionInfo.getFromUser();
                        if (fromUser != null) {
                            fromUser.setNewFriendType(c962160b2J.LIZIZ);
                        }
                        C0FF8 c0ff8 = new C0FF8();
                        IMUser fromUser2 = this.LIZ.singleSessionInfo.getFromUser();
                        Integer numValueOf = null;
                        if (fromUser2 != null) {
                            uid = fromUser2.getUid();
                        } else {
                            uid = null;
                        }
                        c0ff8.LIZ.LIZ = uid;
                        IMUser fromUser3 = this.LIZ.singleSessionInfo.getFromUser();
                        if (fromUser3 != null) {
                            secUid = fromUser3.getSecUid();
                        } else {
                            secUid = null;
                        }
                        c0ff8.LIZ.LIZIZ = secUid;
                        c0ff8.LIZ.LJ = "markFriendOnChange";
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
                        if (iMUserLJIILJJIL != null) {
                            iMUserLJIILJJIL.setNewFriendType(c962160b2J.LIZIZ);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("NewFriendType ");
                        IMUser fromUser4 = this.LIZ.singleSessionInfo.getFromUser();
                        if (fromUser4 != null) {
                            iHashCode = fromUser4.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        sb2.append(iHashCode);
                        sb2.append(' ');
                        IMUser fromUser5 = this.LIZ.singleSessionInfo.getFromUser();
                        if (fromUser5 != null) {
                            numValueOf = Integer.valueOf(fromUser5.getNewFriendType());
                        }
                        sb2.append(numValueOf);
                        IMLog.LIZ(StringBuilderCache.release(sb2));
                    }
                }
            };
            this.markFriendStatusChangedListener = interfaceC1723110upe;
            awemeUser.LJIILIIL(lifecycleOwner, interfaceC1723110upe);
        }
        registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0upQ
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
            public final void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                C1731680v3T.LJIIJ(this.a.getSessionInfo().getConversationId(), list);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String from) throws JSONException {
                Intrinsics.checkNotNullParameter(from, "from");
                this.a.mEnterpriseChatPanelDelegate.LIZIZ(list);
                if (list != null && !list.isEmpty()) {
                    EventBusWrapper.postSticky(new C581730Mky(this.a.getSessionInfo(), list));
                }
                SingleChatListLogic singleChatListLogic = this.a;
                singleChatListLogic.isQueryMsgStatus = true;
                singleChatListLogic.queryList = list;
                Message message = null;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!C1729600v07.LJJJJIZL((Message) next)) {
                            message = next;
                            break;
                        }
                    }
                    message = message;
                }
                singleChatListLogic.lastNonSystemMessage = message;
                this.a.tryQueryInfoOtherSecond();
                this.a.tryRequestEnterChatWhenUserAndMsgReady();
            }
        }, false);
        tryBuildIdentityMessageCache();
        super.onCreate();
        StrangeGreetEmojiViewModel strangeGreetEmojiViewModelLIZ = C2119008Bt.LIZ((Context) getInjectionAware().get(Context.class, null));
        if (strangeGreetEmojiViewModelLIZ != null && (mutableLiveDataYk1 = strangeGreetEmojiViewModelLIZ.Yk1()) != null) {
            mutableLiveDataYk1.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 13));
        }
        if (this.singleSessionInfo.getChatType() == 1) {
            this.isFetchStrangeMessageEmpty = true;
            checkAndRealShowStrangeGreetEmoji();
        } else {
            this.isFetchStrangeMessageEmpty = true;
            checkAndRealShowStrangeGreetEmoji();
        }
        BaseChatBusinessServiceLogic businessServiceLogic = getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveDataLJIIZILJ2 = businessServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 14));
        }
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 171), 16));
        }
        BaseChatBusinessServiceLogic businessServiceLogic2 = getBusinessServiceLogic();
        if (businessServiceLogic2 != null && (mutableLiveData = businessServiceLogic2.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514480Jzn(new ALambdaS918S0100000_34(this, 172)));
        }
        AbsUserInfoServiceLogic userInfoServiceLogic2 = getUserInfoServiceLogic();
        if (userInfoServiceLogic2 != null && (mutableLiveDataLJIIZILJ = userInfoServiceLogic2.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514480Jzn(new ALambdaS918S0100000_34(this, 173)));
        }
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            mRecyclerView.addOnScrollListener(this.slideLeftHelper);
        }
        SingleUserLabelServiceLogic userLabelServiceLogic = getUserLabelServiceLogic();
        if (userLabelServiceLogic != null) {
            userLabelServiceLogic.LJIIZILJ(new AObjectS171S0100000_34(this, 15));
        }
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        if (singleEnterChatRequestServiceLogic != null) {
            singleEnterChatRequestServiceLogic.LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 12));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        MutableLiveData<IMUser> mutableLiveDataLJIIZILJ;
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        C1AK7<IMUser> c1ak7LJIJ;
        MutableLiveData<Conversation> mutableLiveDataLJIIZILJ2;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        super.observerDataAfterBootFinish();
        StrangeGreetEmojiViewModel strangeGreetEmojiViewModelLIZ = C2119008Bt.LIZ((Context) getInjectionAware().get(Context.class, null));
        if (strangeGreetEmojiViewModelLIZ != null && (mutableLiveDataYk1 = strangeGreetEmojiViewModelLIZ.Yk1()) != null) {
            mutableLiveDataYk1.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 8));
        }
        BaseChatBusinessServiceLogic businessServiceLogic = getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveDataLJIIZILJ2 = businessServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 9));
        }
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 168), 16));
        }
        BaseChatBusinessServiceLogic businessServiceLogic2 = getBusinessServiceLogic();
        if (businessServiceLogic2 != null && (mutableLiveData = businessServiceLogic2.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514480Jzn(new ALambdaS918S0100000_34(this, 169)));
        }
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        if (singleEnterChatRequestServiceLogic != null) {
            singleEnterChatRequestServiceLogic.LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 10));
        }
        SingleUserLabelServiceLogic userLabelServiceLogic = getUserLabelServiceLogic();
        if (userLabelServiceLogic != null) {
            userLabelServiceLogic.LJIIZILJ(new AObjectS171S0100000_34(this, 11));
        }
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            mRecyclerView.addOnScrollListener(this.slideLeftHelper);
        }
        if (IMCanInviteCFSetting.LIZ()) {
            InterfaceC1851250yAK awemeUser = PlatformAbility.LIZIZ.getAwemeUser();
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            InterfaceC1723110upe interfaceC1723110upe = new InterfaceC1723110upe() { // from class: X.0upb
                @Override // X.InterfaceC1723110upe
                public final void LIZ(C962160b2J c962160b2J) {
                    String uid;
                    String secUid;
                    int iHashCode;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mark friend ");
                    sb.append(c962160b2J);
                    IMLog.i(StringBuilderCache.release(sb));
                    int i = c962160b2J.LIZIZ;
                    if (i == 1 || i == 2) {
                        IMUser fromUser = this.LIZ.singleSessionInfo.getFromUser();
                        if (fromUser != null) {
                            fromUser.setNewFriendType(c962160b2J.LIZIZ);
                        }
                        C0FF8 c0ff8 = new C0FF8();
                        IMUser fromUser2 = this.LIZ.singleSessionInfo.getFromUser();
                        Integer numValueOf = null;
                        if (fromUser2 != null) {
                            uid = fromUser2.getUid();
                        } else {
                            uid = null;
                        }
                        c0ff8.LIZ.LIZ = uid;
                        IMUser fromUser3 = this.LIZ.singleSessionInfo.getFromUser();
                        if (fromUser3 != null) {
                            secUid = fromUser3.getSecUid();
                        } else {
                            secUid = null;
                        }
                        c0ff8.LIZ.LIZIZ = secUid;
                        c0ff8.LIZ.LJ = "markFriendOnChange";
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
                        if (iMUserLJIILJJIL != null) {
                            iMUserLJIILJJIL.setNewFriendType(c962160b2J.LIZIZ);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("NewFriendType ");
                        IMUser fromUser4 = this.LIZ.singleSessionInfo.getFromUser();
                        if (fromUser4 != null) {
                            iHashCode = fromUser4.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        sb2.append(iHashCode);
                        sb2.append(' ');
                        IMUser fromUser5 = this.LIZ.singleSessionInfo.getFromUser();
                        if (fromUser5 != null) {
                            numValueOf = Integer.valueOf(fromUser5.getNewFriendType());
                        }
                        sb2.append(numValueOf);
                        IMLog.LIZ(StringBuilderCache.release(sb2));
                    }
                }
            };
            this.markFriendStatusChangedListener = interfaceC1723110upe;
            awemeUser.LJIILIIL(lifecycleOwner, interfaceC1723110upe);
        }
        AbsUserInfoServiceLogic userInfoServiceLogic2 = getUserInfoServiceLogic();
        if (userInfoServiceLogic2 != null && (mutableLiveDataLJIIZILJ = userInfoServiceLogic2.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514480Jzn(new ALambdaS918S0100000_34(this, 170)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int tryBuildIdentityMessage() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic.tryBuildIdentityMessage():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tryQueryInfoOtherSecond() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic.tryQueryInfoOtherSecond():void");
    }

    public final void tryRequestEnterChatWhenUserAndMsgReady() {
        LinkedHashMap linkedHashMap;
        Boolean boolIsRepeat;
        BackFlowInfo backFlowInfo;
        String activityType;
        String jumpSchema;
        Map<String, String> ext;
        String str;
        if (!this.isConversationReady) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "conversation not ready", null);
            return;
        }
        if (!this.isFetchUserStatus) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "user not ready", null);
            return;
        }
        if (!this.isQueryMsgStatus) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "message not ready", null);
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null) {
            IMLog2.LIZJ(IMModuleTag.ENTER_CHAT_REQUEST, "conversation=null");
            return;
        }
        if (this.hasRequestedEnterChat) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "has request source 2", null);
            return;
        }
        boolean z = true;
        this.hasRequestedEnterChat = true;
        IMModuleTag iMModuleTag = IMModuleTag.ENTER_CHAT_REQUEST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEnterChatRequest 2 for ");
        sb.append(conversationLJII.getConversationId());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!IMEnterChatReflowSetting.LIZ() && getSessionInfo().getBackFlowInfo() != null && ((backFlowInfo = getSessionInfo().getBackFlowInfo()) == null || !Intrinsics.areEqual(backFlowInfo.isRepeat(), Boolean.TRUE))) {
            linkedHashMap = new LinkedHashMap();
            BackFlowInfo backFlowInfo2 = getSessionInfo().getBackFlowInfo();
            String str2 = "";
            if (backFlowInfo2 == null || (activityType = backFlowInfo2.getActivityType()) == null) {
                activityType = "";
            }
            linkedHashMap.put("mango_activity_type", activityType);
            BackFlowInfo backFlowInfo3 = getSessionInfo().getBackFlowInfo();
            if (backFlowInfo3 == null || (jumpSchema = backFlowInfo3.getJumpSchema()) == null) {
                jumpSchema = "";
            }
            linkedHashMap.put("mango_schema", jumpSchema);
            BackFlowInfo backFlowInfo4 = getSessionInfo().getBackFlowInfo();
            if (backFlowInfo4 != null && (ext = backFlowInfo4.getExt()) != null && (str = ext.get("reflow_channel")) != null) {
                str2 = str;
            }
            linkedHashMap.put("mango_reflow_channel", str2);
        } else {
            linkedHashMap = null;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.MANGO_CONTACT;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("backflow sendEnterChatRequest extra : ");
        sb2.append(linkedHashMap);
        sb2.append(", backFlowInfo = ");
        sb2.append(getSessionInfo().getBackFlowInfo());
        sb2.append(", repeat: ");
        BackFlowInfo backFlowInfo5 = getSessionInfo().getBackFlowInfo();
        if (backFlowInfo5 != null) {
            boolIsRepeat = backFlowInfo5.isRepeat();
        } else {
            boolIsRepeat = null;
        }
        sb2.append(boolIsRepeat);
        sb2.append(' ');
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        if (singleEnterChatRequestServiceLogic != null) {
            IMUser iMUser = this.mLocalUser;
            Message message = this.lastNonSystemMessage;
            if (linkedHashMap == null) {
                z = false;
            }
            singleEnterChatRequestServiceLogic.LJIJI(conversationLJII, 2, linkedHashMap, iMUser, message, null, Boolean.valueOf(z));
        }
    }

    private final void setShowStrangeGreet(boolean z) {
        getChatListMessagePipelineHandler().LIZIZ.b1 = z;
    }

    private final void setSingleChatEnterMessage(Message message) {
        this.singleChatEnterMessage = message;
        updateDataByInsert(21, false);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic$isMessageShowOnScreen$1", f = "SingleChatListLogic.kt", i = {}, l = {1073}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic$isMessageShowOnScreen$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Message $message;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Message message, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$message = message;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$message, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C1736770vBg.LIZJ(this.$message, true, null);
            return Unit.INSTANCE;
        }
    }

    private final boolean filterStrangerBigAvatar(Message message) {
        boolean zLLJJIJI = false;
        if (9987 != message.getMsgType()) {
            return false;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII != null) {
            zLLJJIJI = ConversationExtKt.LLJJIJI(conversationLJII);
        }
        return !zLLJJIJI;
    }

    private final void showGroupCreatePromptIf(InfoOtherResponse infoOtherResponse) {
        C960210azA c960210azALJLLJ;
        IMUser fromUser;
        if (infoOtherResponse != null && (c960210azALJLLJ = infoOtherResponse.LJLLJ()) != null && Intrinsics.areEqual(c960210azALJLLJ.LIZ(), Boolean.TRUE) && (fromUser = this.singleSessionInfo.getFromUser()) != null && !fromUser.isBlocked()) {
            addLocalCreateGroupTipsCard();
        }
    }

    private final boolean showStrangeGreetEmoji(Conversation conversation) {
        String str;
        Map<String, String> localExt = conversation.getLocalExt();
        if (localExt != null) {
            str = localExt.get("a:s_has_closed_stranger_greet_tip");
        } else {
            str = null;
        }
        if (!TextUtils.equals(str, ProfileManager.VERSION) && !isEnterPriseChat()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void checkAndTriggerShowStrangerGreetEmoji(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            return;
        }
        android.os.Message message2 = StepTaskUtil.LIZ;
        StepTaskUtil.LIZJ(message, (Context) getInjectionAware().get(Context.class, null));
    }

    @Subscribe
    public final void onEvent(C0FXV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(getSessionInfo().getConversationId(), event.LIZIZ)) {
            return;
        }
        UrgeReplyUtils urgeReplyUtils = UrgeReplyUtils.LIZ;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        String conversationId = getSessionInfo().getConversationId();
        AdapterController<Message> mAdapterController = getMAdapterController();
        int i = event.LIZ;
        FragmentManager fragmentManagerLIZJ = C1728220uxt.LIZJ(this, 15);
        urgeReplyUtils.getClass();
        UrgeReplyUtils.LIZ(context, conversationId, mAdapterController, i, fragmentManagerLIZJ);
    }

    private final boolean overIsSelfJudge(Message message) {
        SystemContent systemContent;
        SystemContent.Key[] template;
        String str;
        if (C575770MbM.LIZ() && message.getMsgType() == 1 && (systemContent = (SystemContent) CommonExtKt.LJJJZ(message, SystemContent.class, true)) != null && (template = systemContent.getTemplate()) != null) {
            for (SystemContent.Key key : template) {
                Map<String, String> extra = key.getExtra();
                if (extra != null) {
                    str = extra.get("single_chat_ignore_for_sender");
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Subscribe
    public final void onEvent(C970200bFH event) {
        List<C1723280upv> mutableList;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(getSessionInfo().getConversationId(), event.LIZIZ)) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null) {
            IMLog.LIZJ("process PushInsertNoticeEvent skipped because conversation=null");
            return;
        }
        List<InsertNoticeContent> list = event.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C1747530vT2.LIZ((InsertNoticeContent) it.next()));
        }
        if (!arrayList.isEmpty() && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList)) != null) {
            tryInsertNotice(mutableList, conversationLJII);
        }
    }

    public final void tryInsertExpressionTags(C0MOR c0mor) {
        Object contentObj;
        this.expressionResponses = c0mor;
        if (this.topIdentityMessage != null && canShowServiceIdentity()) {
            Message message = this.topIdentityMessage;
            if (message != null) {
                contentObj = message.getContentObj();
            } else {
                contentObj = null;
            }
            if (contentObj instanceof OfficialIdentityInfoContent) {
                OfficialIdentityInfoContent officialIdentityInfoContent = (OfficialIdentityInfoContent) contentObj;
                if (officialIdentityInfoContent.getType() == 10303) {
                    officialIdentityInfoContent.setExpression(c0mor);
                    try {
                        Message message2 = this.topIdentityMessage;
                        if (message2 != null) {
                            message2.setContent(GsonUtil.LJIIJJI(contentObj));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.sin10", "trinsexp8tag1", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                    }
                    Message message3 = this.topIdentityMessage;
                    if (message3 != null) {
                        getChatListMessagePipelineHandler().LJFF(message3, "top_identity_message", null);
                    }
                    C1754620veT.LIZ(getSessionInfo().getConversationId()).LJIJI("key_top_identity_msg", FormatExtensionKtKt.toJSONString(this.topIdentityMessage));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        SessionInfo sessionInfo = getSessionInfo();
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        SingleSessionInfo singleSessionInfo = (SingleSessionInfo) sessionInfo;
        this.singleSessionInfo = singleSessionInfo;
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.businessServiceLogic$delegate = getInjectionAware().LJI(this, BaseChatBusinessServiceLogic.class, null);
        this.singleEnterChatRequestServiceLogic$delegate = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
        this.singleTitleLogicApi$delegate = getInjectionAware().LJI(this, SingleTitleLogicApi.class, null);
        this.screenshotManager = createScreenManager();
        SessionInfo sessionInfo2 = getSessionInfo();
        Intrinsics.checkNotNull(sessionInfo2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.mEnterpriseChatPanelDelegate = new C1723200upn((SingleSessionInfo) sessionInfo2);
        this.inviteOtherFansGroupViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 195));
        Boolean bool = Boolean.FALSE;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.fetchSingleChatBusinessInfoDone = behaviorSubjectCreateDefault;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.fetchSingleChatUserInfoDone = behaviorSubjectCreateDefault2;
        this.localCardApi$delegate = getInjectionAware().LJI(this, LocalMessageApi.class, null);
        this.slideLeftHelper = new SlideLeftHelper(singleSessionInfo);
        this.userLabelServiceLogic$delegate = getInjectionAware().LJI(this, SingleUserLabelServiceLogic.class, null);
    }

    private final boolean isMessageShowOnScreen(Message message) {
        Boolean boolValueOf;
        BaseContent baseContent;
        Integer numValueOf;
        CoroutineScope coroutineScope;
        boolean z;
        List<Long> roleIds;
        if (filterStrangerBigAvatar(message)) {
            return false;
        }
        if (110 == message.getMsgType()) {
            ArrayList arrayList = (ArrayList) ABIMMedicalConvMsgLimitSetting.LIZIZ.getValue();
            if (arrayList != null) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        IMUser iMUser = this.mLocalUser;
                        if (iMUser != null && (roleIds = iMUser.getRoleIds()) != null && roleIds.contains(Long.valueOf(iIntValue))) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                }
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                if (message.getContentObj() == null) {
                    message.setContentObj(C574440MYd.LIZ(message, null));
                }
                Object contentObj = message.getContentObj();
                if ((contentObj instanceof BaseContent) && (baseContent = (BaseContent) contentObj) != null && (numValueOf = Integer.valueOf(baseContent.getType())) != null && numValueOf.intValue() == 1102000) {
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("medical conv filter bullet card  todel:");
                    sb.append(ABIMMedicalConvMsgDelSetting.LIZ());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (ABIMMedicalConvMsgDelSetting.LIZ() && (coroutineScope = getCoroutineScope()) != null) {
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(message, null), 2, null);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void addCreatorFansGroupCard(CardEntryResponse cardEntryResponse) {
        int iIntValue;
        Conversation conversationLJII;
        if (cardEntryResponse == null) {
            return;
        }
        HashMap<String, String> localMap = getSessionInfo().getLocalMap();
        localMap.put("msg_local_invite_fans_group_subtitle", cardEntryResponse.getSubtitle());
        localMap.put("msg_local_invite_fansgroup_title", cardEntryResponse.getTitle());
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        String conversationId = getSessionInfo().getConversationId();
        Integer numLJJLIIIJLJLI = cardEntryResponse.LJJLIIIJLJLI();
        if (numLJJLIIIJLJLI != null) {
            iIntValue = numLJJLIIIJLJLI.intValue();
        } else {
            iIntValue = 0;
        }
        c1754050vdYLJ.LJL(iIntValue, conversationId);
        Integer numLJJLIIIJLJLI2 = cardEntryResponse.LJJLIIIJLJLI();
        if (numLJJLIIIJLJLI2 == null || numLJJLIIIJLJLI2.intValue() <= 0 || (conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId())) == null) {
            return;
        }
        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
        String conversationId2 = getSessionInfo().getConversationId();
        c1754050vdYLJ2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_fans_group_can_show_");
        sb.append(conversationId2);
        c1754050vdYLJ2.LIZ.storeBoolean(StringBuilderCache.release(sb), true);
        JoinFansGroupContent joinFansGroupContent = new JoinFansGroupContent();
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversationLJII);
        builderLIZ.msgType(9996);
        builderLIZ.content(GsonUtil.LJIIJJI(joinFansGroupContent));
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(5);
        C1736770vBg.LIZ(messageBuild, null, null, null);
        AdapterController<Message> mAdapterController = getMAdapterController();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getSimpleName());
        sb2.append("_addCreatorFansGroupCard");
        mAdapterController.LIZ(StringBuilderCache.release(sb2), -1, null);
    }

    public final void handleEnterChatResponse(EnterChatResponse enterChatResponse) {
        String string;
        String string2;
        List<C1723290upw> listLIZ;
        if (enterChatResponse == null) {
            IMLog2.LIZJ(IMModuleTag.CHAT_ROOM, "response=null");
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null) {
            IMLog2.LIZJ(IMModuleTag.CHAT_ROOM, "conversation=null");
            return;
        }
        Integer num = enterChatResponse.f;
        if (num != null && num.intValue() == 2) {
            tryInsertExpressionTags(enterChatResponse.LJJLIIIJLLLLLLLZ());
        } else {
            C0MOR c0morLJJLIIIJLLLLLLLZ = enterChatResponse.LJJLIIIJLLLLLLLZ();
            if (c0morLJJLIIIJLLLLLLLZ != null) {
                tryInsertExpressionTags(c0morLJJLIIIJLLLLLLLZ);
            }
        }
        C0UUX c0uuxLJJLJLI = enterChatResponse.LJJLJLI();
        if (c0uuxLJJLJLI != null && (listLIZ = c0uuxLJJLJLI.LIZ()) != null) {
            ChatLocalMessageSender.LIZIZ(listLIZ, conversationLJII, this);
        }
        C1723010upU c1723010upULJJLIIIJLJLI = enterChatResponse.LJJLIIIJLJLI();
        if (c1723010upULJJLIIIJLJLI != null) {
            C1723020upV c1723020upVLIZ = c1723010upULJJLIIIJLJLI.LIZ();
            String str = "";
            if (c1723020upVLIZ == null || (string = Long.valueOf(c1723020upVLIZ.LIZIZ()).toString()) == null) {
                string = "";
            }
            ConversationExtKt.LLLII(conversationLJII, "enterpriseUID", string, true);
            C1723020upV c1723020upVLIZ2 = c1723010upULJJLIIIJLJLI.LIZ();
            if (c1723020upVLIZ2 != null && (string2 = Long.valueOf(c1723020upVLIZ2.LIZ()).toString()) != null) {
                str = string2;
            }
            ConversationExtKt.LLLII(conversationLJII, "customerUID", str, true);
            buildBizMessageMobParams();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f9, code lost:
    
        if (getFirstHookMessageInMemory() != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fb, code lost:
    
        r1 = r9.topIdMsgForStranger;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fd, code lost:
    
        if (r1 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ff, code lost:
    
        r10.add(r10.size(), r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0106, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleMemoryMessage(java.util.List<com.bytedance.im.core.model.Message> r10) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic.handleMemoryMessage(java.util.List):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void updateDataBeforeNotifyInternal(TraceLog traceLog) {
        boolean z;
        boolean z2;
        BaseOfflineNotificationManager baseOfflineNotificationManager;
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        TraceLog.Companion companion = TraceLog.LJI;
        traceLog.LIZIZ("updateDataS_2-1", false);
        Message message = null;
        if (this.mTipsMessage != null && !CollectionsKt___CollectionsKt.contains(getMMessageModel().LIZJ(), this.mTipsMessage)) {
            List<Message> listLIZJ = getMMessageModel().LIZJ();
            Message message2 = this.mTipsMessage;
            Intrinsics.checkNotNull(message2);
            listLIZJ.add(0, message2);
            this.mTipsMessage = null;
        }
        boolean z3 = true;
        if (getFoldMsgViewModel() != null) {
            z = true;
        } else {
            z = false;
        }
        traceLog.LIZIZ("updateDataS_2-2", false);
        addSingleChatEnterMessage();
        traceLog.LIZIZ("updateDataS_2-3", false);
        getMAdapterController().clear();
        if (C1731250v2m.LIZ()) {
            getMAdapterController().LJIIJ(0, C1717160ug3.LIZ(getMMessageModel()));
        }
        List<Message> listLIZLLL = getMMessageModel().LIZLLL();
        handleMemoryMessage(listLIZLLL);
        traceLog.LIZIZ("updateDataS_2-4", false);
        updateDateUseInterceptor(listLIZLLL);
        traceLog.LIZIZ("updateDataS_2-5", false);
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZLLL) {
                if (!C1736770vBg.LJIIZILJ((Message) obj, getSessionInfo())) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            setFilterMessageSize(listLIZLLL.size() - mutableList.size());
            C582190Mli foldMsgViewModel = getFoldMsgViewModel();
            if (foldMsgViewModel != null) {
                listLIZLLL = foldMsgViewModel.al1(getConversationId(), mutableList);
            }
        }
        traceLog.LIZIZ("updateDataS_2-6", false);
        HashSet hashSet = new HashSet(listLIZLLL.size());
        long jLIZLLL = C568800MCl.LIZLLL();
        int size = listLIZLLL.size();
        int i = 0;
        while (i < size) {
            Message message3 = listLIZLLL.get(i);
            if (jLIZLLL == message3.getSender()) {
                z2 = true;
                if (!getHasMessageMySelfSendAfterJudge() && !overIsSelfJudge(message3)) {
                    setHasMessageMySelfSendAfterJudge(z3);
                }
                if (!getHasMessageMySelfSend()) {
                    setHasMessageMySelfSend(z3);
                }
            } else {
                z2 = false;
            }
            if (z || !C1736770vBg.LJIIZILJ(message3, getSessionInfo())) {
                if (!hashSet.contains(message3)) {
                    if (!isMessageShowOnScreen(message3)) {
                        String tag = getTAG();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("position=");
                        sb.append(i);
                        sb.append("Not_need_show_on_screen");
                        IMLog.e(tag, StringBuilderCache.release(sb));
                    } else if (message3.getMsgType() == 9987) {
                        message = message3;
                    } else {
                        hashSet.add(message3);
                        getMAdapterController().LJIJ(message3);
                        OfflineNotificationServiceLogic offlineNotificationServiceLogic = getOfflineNotificationServiceLogic();
                        if (offlineNotificationServiceLogic != null && (baseOfflineNotificationManager = offlineNotificationServiceLogic.c) != null) {
                            baseOfflineNotificationManager.LJIIIZ(message3, z2);
                        }
                    }
                } else {
                    logSameMessageInList(i, listLIZLLL.size(), message3);
                }
            }
            i++;
            z3 = true;
        }
        traceLog.LIZIZ("updateDataS_2-6", false);
        if (message != null) {
            getMAdapterController().LJIJ(message);
        }
        traceLog.LIZIZ("updateDataS_2-7", false);
        getMessageLoadPresenter().LIZ(getMAdapterController().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY));
        traceLog.LIZIZ("updateDataS_2-8", false);
    }

    public final void addStrangeGreetEmoji(Conversation conversation, List<? extends Emoji> list) {
        SayHelloContent sayHelloContent = new SayHelloContent();
        sayHelloContent.setEmojiList(list);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversation);
        builderLIZ.msgType(1010);
        builderLIZ.content(GsonUtil.LJIIJJI(sayHelloContent));
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(2);
        this.greetMessage = messageBuild;
        ArrayList arrayList = new ArrayList();
        Message message = this.greetMessage;
        if (message != null) {
            arrayList.add(message);
        }
        Message message2 = this.greetMessage;
        if (message2 != null) {
            getChatListMessagePipelineHandler().LJFF(message2, "greet_message", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void checkAndTriggerShowStrangerGreetEmoji(int i, List<Message> messageList) {
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            return;
        }
        android.os.Message message = StepTaskUtil.LIZ;
        StepTaskUtil.LIZIZ((Context) getInjectionAware().get(Context.class, null), messageList);
    }

    public final void tryInsertNotice(List<C1723280upv> list, Conversation conversation) {
        Integer numLJ;
        if (list != null && !list.isEmpty()) {
            List<Message> listLJIILLIIL = getMAdapterController().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C1723280upv c1723280upv = (C1723280upv) obj;
                if (c1723280upv != null && (numLJ = c1723280upv.LJ()) != null && numLJ.intValue() > 0) {
                    Iterator it = CollectionsKt___CollectionsKt.take(listLJIILLIIL, numLJ.intValue()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        Message message = (Message) next;
                        if (message.getMsgType() == 1) {
                            int iLIZJ = C1731290v2q.LIZJ(message);
                            Integer numLJIIIZ = c1723280upv.LJIIIZ();
                            if (numLJIIIZ != null && iLIZJ == numLJIIIZ.intValue() && !C1729600v07.LJJII(message)) {
                                if (next != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("tryInsertNotice, skipped an item with aweType: ");
                                    sb.append(c1723280upv.LJIIIZ());
                                    IMLog.i(StringBuilderCache.release(sb));
                                }
                            }
                        }
                    }
                } else {
                    IMLog iMLog = IMLog.LIZ;
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1723280upv c1723280upv2 = (C1723280upv) it2.next();
                if (c1723280upv2 != null) {
                    ChatLocalMessageSender.LIZJ(c1723280upv2, conversation);
                }
            }
            return;
        }
        C559630LqQ.LJI(new IllegalStateException(" insertNoticeResponses is null"), false, false, 4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void trySlideLeft(float f, float f2, float f3, float f4, float f5) {
        this.slideLeftHelper.LLJJJIL(f, f2, f3, f4, f5, getMRecyclerView());
    }
}

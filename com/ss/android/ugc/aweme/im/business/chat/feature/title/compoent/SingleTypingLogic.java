package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.C0FQE;
import X.C1709040uSx;
import X.C1720090ukm;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1846380y2T;
import X.C539460Kyz;
import X.InterfaceC1714660uc1;
import X.InterfaceC530110Kju;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.PetAIMemorySetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.InputTypingContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfoKt;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* loaded from: classes29.dex */
public final class SingleTypingLogic extends BasicRipsLogic<C1720090ukm> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public Long currentAtAIMsgId;
    public final ReadOnlyProperty enterChatServiceLogic$delegate;
    public boolean isObservingInputStatus;
    public final ReadOnlyProperty listApi$delegate;
    public Job petAIInputCheckJob;
    public final SessionInfo sessionInfo;
    public Job userInputCheckJob;

    private final AbsEnterChatRequestServiceLogic getEnterChatServiceLogic() {
        return (AbsEnterChatRequestServiceLogic) this.enterChatServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ListLogicApi getListApi() {
        return (ListLogicApi) this.listApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void tryObservePetAIInputStatus() {
        getListApi().registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uV2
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
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onUpdateMessage(List<Message> list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onSendMessage(Message message) {
                this.a.checkPetAIMsgList("onSendMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                this.a.checkPetAIMsgList("newMessageArrive");
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String str) {
                this.a.checkPetAIMsgList("queryMessage");
            }
        }, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        Job job = this.userInputCheckJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.petAIInputCheckJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void tryObserveInputStatus() {
        if (this.isObservingInputStatus || !supportsInputStatusByCommonConditions()) {
            return;
        }
        this.isObservingInputStatus = true;
        getListApi().getMessageModel().LJIJJLI(new IP2PMessageObserver() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTypingLogic.tryObserveInputStatus.1
            @Override // com.bytedance.im.core.model.IP2PMessageObserver
            public final int supportP2PMsgType() {
                return 1;
            }

            @Override // com.bytedance.im.core.model.IP2PMessageObserver
            public final void onGetP2PMessage(int i, int i2, Message message) {
                String uid;
                Integer status;
                if (message != null && message.getMsgType() == 1) {
                    SessionInfo sessionInfo = SingleTypingLogic.this.sessionInfo;
                    if (sessionInfo instanceof SingleSessionInfo) {
                        IMUser fromUser = ((SingleSessionInfo) sessionInfo).getFromUser();
                        if (fromUser != null) {
                            uid = fromUser.getUid();
                        } else {
                            uid = null;
                        }
                        if (Intrinsics.areEqual(uid, String.valueOf(message.getSender()))) {
                            try {
                                InputTypingContent inputTypingContent = (InputTypingContent) GsonUtil.LJ(InputTypingContent.class, message.getContent());
                                if (inputTypingContent != null && (status = inputTypingContent.getStatus()) != null) {
                                    if (status.intValue() == 1) {
                                        SingleTypingLogic.this.postState(AFLambdaS392S0000000_34.get$arr$(BuildConfig.VERSION_CODE));
                                        Job job = SingleTypingLogic.this.userInputCheckJob;
                                        if (job != null) {
                                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                        }
                                        Job job2 = SingleTypingLogic.this.petAIInputCheckJob;
                                        if (job2 != null) {
                                            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                                        }
                                        SingleTypingLogic singleTypingLogic = SingleTypingLogic.this;
                                        singleTypingLogic.userInputCheckJob = BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(singleTypingLogic), null, null, new SingleTypingLogic$tryObserveInputStatus$1$onGetP2PMessage$2(SingleTypingLogic.this, null), 3, null);
                                        return;
                                    }
                                    if (status.intValue() == 2) {
                                        C1720090ukm state = SingleTypingLogic.this.getState();
                                        if (state != null && state.a == 2) {
                                            return;
                                        }
                                        SingleTypingLogic.this.postState(AFLambdaS392S0000000_34.get$arr$(123));
                                        Job job3 = SingleTypingLogic.this.userInputCheckJob;
                                        if (job3 != null) {
                                            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.tit1.compoent.SingleTypingLogic$tryObserveInputStatus$1", "onGetP2PMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                CrashlyticsWrapper.logException(th);
                            }
                        }
                    }
                }
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleTypingLogic.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleTypingLogic.class, "enterChatServiceLogic", "getEnterChatServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final boolean supportsInputStatusByCommonConditions() {
        IMUser fromUser;
        SessionInfo sessionInfo = this.sessionInfo;
        if (!(sessionInfo instanceof SingleSessionInfo) || (fromUser = ((SingleSessionInfo) sessionInfo).getFromUser()) == null || Intrinsics.areEqual(fromUser.getUid(), C0FQE.LIZ()) || fromUser.isBlock() || fromUser.isBlocked() || !C1754270vdu.LIZ().LIZLLL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        super.onCreate();
        SessionInfo sessionInfo = this.sessionInfo;
        Long lValueOf = null;
        if (sessionInfo instanceof SingleSessionInfo) {
            singleSessionInfo = (SingleSessionInfo) sessionInfo;
        } else {
            singleSessionInfo = null;
        }
        if (singleSessionInfo != null && (fromUser = singleSessionInfo.getFromUser()) != null && fromUser.getFollowStatus() == 2) {
            tryObserveInputStatus();
        }
        AbsEnterChatRequestServiceLogic enterChatServiceLogic = getEnterChatServiceLogic();
        if (enterChatServiceLogic != null) {
            enterChatServiceLogic.LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 62));
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (PetAIMemorySetting.LIZ().LJIIIIZZ() == 1) {
            InterfaceC530110Kju interfaceC530110KjuLIZIZ = C1846380y2T.LIZIZ.LIZIZ();
            if (conversationLJII != null) {
                lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
            }
            if (interfaceC530110KjuLIZIZ.LJFF(lValueOf)) {
                tryObservePetAIInputStatus();
                checkPetAIMsgList("onCreate");
            }
        }
    }

    private final boolean isShowPetAILoading(Message message) {
        if (!C1709040uSx.LJIIIZ(message) && !TickleMessageInfoKt.isTicklePetAINotice(message)) {
            return false;
        }
        return true;
    }

    private final boolean isCanShowInputStatusAIMsg(Message message) {
        if (message.getMsgStatus() != 2 && message.getMsgStatus() != 5) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleTypingLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.listApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.enterChatServiceLogic$delegate = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    private final void tryDismissPetAIInputStatus(String str) {
        C1720090ukm state = getState();
        if (state != null && state.a == 2) {
            postState(AFLambdaS392S0000000_34.get$arr$(120));
            IMModuleTag iMModuleTag = IMModuleTag.PETAI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryDismissPetAIInputStatus source=");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        Job job = this.petAIInputCheckJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.petAIInputCheckJob = null;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTypingLogic$checkPetAIMsgList$2", f = "SingleTypingUI.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTypingLogic$checkPetAIMsgList$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $source;
        public final /* synthetic */ long $timeoutMills;
        public int label;
        public final /* synthetic */ SingleTypingLogic this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, SingleTypingLogic singleTypingLogic, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$timeoutMills = j;
            this.this$0 = singleTypingLogic;
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$timeoutMills, this.this$0, this.$source, continuation);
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
                long j = this.$timeoutMills;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.postState(AFLambdaS392S0000000_34.get$arr$(119));
            IMModuleTag iMModuleTag = IMModuleTag.PETAI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleMsgListChange ");
            sb.append(this.$source);
            sb.append(",hide2");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return Unit.INSTANCE;
        }
    }

    public final void checkPetAIMsgList(String str) {
        Integer numValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkPetAIMsgList enter source=");
        sb.append(str);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII == null) {
            return;
        }
        C1720090ukm state = getState();
        if (state != null && state.a == 1) {
            IMLog2.LIZ(iMModuleTag, "checkPetAIMsgList STATUS_OPPOSITE_INPUT", null);
            return;
        }
        if (!ConversationExtKt.LJLJLJ(conversationLJII)) {
            IMLog2.LIZ(iMModuleTag, "checkPetAIMsgList no petai", null);
            tryDismissPetAIInputStatus("no_pet_ai");
            return;
        }
        long jLIZ = C539460Kyz.LIZ();
        long jLJIIIZ = PetAIMemorySetting.LIZ().LJIIIZ() * 1000;
        for (Message message : getListApi().getMessageList()) {
            if (message.getCreatedAt() + jLJIIIZ < jLIZ) {
                break;
            }
            if (isCanShowInputStatusAIMsg(message)) {
                if (!isShowPetAILoading(message)) {
                    if (C1709040uSx.LJIILL(message)) {
                        break;
                    }
                } else {
                    C1720090ukm state2 = getState();
                    if (state2 != null) {
                        numValueOf = Integer.valueOf(state2.a);
                        if (numValueOf != null && numValueOf.intValue() == 0) {
                            postState(AFLambdaS392S0000000_34.get$arr$(118));
                            IMModuleTag iMModuleTag2 = IMModuleTag.PETAI;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handleMsgListChange ");
                            sb2.append(str);
                            sb2.append(",show,msgId=");
                            sb2.append(message.getMsgId());
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                            this.petAIInputCheckJob = BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass2(jLJIIIZ, this, str, null), 3, null);
                            return;
                        }
                    } else {
                        numValueOf = null;
                    }
                    IMModuleTag iMModuleTag3 = IMModuleTag.PETAI;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("checkPetAIMsgList has needReplyMsg but currentStatus=");
                    sb3.append(numValueOf);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    return;
                }
            }
        }
        IMLog2.LIZ(IMModuleTag.PETAI, "checkPetAIMsgList no needReplyMsg", null);
        tryDismissPetAIInputStatus("noNeedShowMsg");
    }
}

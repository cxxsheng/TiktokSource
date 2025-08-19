package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.AbstractC1721230umc;
import X.C1710510uVK;
import X.C1721240umd;
import X.C1723450uqC;
import X.C1854550yFe;
import X.C1866710yZG;
import X.InterfaceC2249731Cum;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public final class GroupChatAvatarLogical extends ChatAvatarLogical {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatProfileApi$delegate;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final GroupSessionInfo sessionInfo;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        super.onCreateOpt();
        initActiveView();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        updateState();
    }

    private final ChatProfileApi getChatProfileApi() {
        return (ChatProfileApi) this.chatProfileApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void doLogicAfterFirstFrame() {
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass1(null), 7);
    }

    public final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical
    public void initActiveView() {
        boolean online;
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.CHAT_PULL, this.sessionInfo.getConversationId());
        if (groupActiveInfoLJIIIZ != null) {
            online = groupActiveInfoLJIIIZ.getOnline();
        } else {
            online = false;
        }
        updateActiveView(online, this.sessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        ExtensionsKt.LIZIZ(this, 0L, new C2431651(null), 7);
        initActiveView();
    }

    public final void updateState() {
        setState(new ALambdaS918S0100000_34(C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId()), 447));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupChatAvatarLogical.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupChatAvatarLogical.class, "chatProfileApi", "getChatProfileApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/component/ChatProfileApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupChatAvatarLogical.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical, com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarApi
    public void performClick() {
        Function1<GroupSessionInfo, Unit> function1LJIIL;
        StateFlow<AbstractC1721230umc> titleScene;
        TitleController titleController = getTitleController();
        AbstractC1721230umc value = null;
        if (titleController != null && (titleScene = titleController.getTitleScene()) != null) {
            value = titleScene.getValue();
        }
        if (value instanceof C1721240umd) {
            return;
        }
        super.performClick();
        new C1854550yFe();
        HashMap map = new HashMap();
        map.put("chat_type", "group");
        map.put("to_user_id", "");
        map.put("is_online", "");
        C1866710yZG.LJFF("click_chat_left_corner", map);
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        GroupSessionInfo sessionInfo = this.sessionInfo;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        InterfaceC2249731Cum interfaceC2249731Cum = (InterfaceC2249731Cum) ((LinkedHashMap) GroupConfigsManager.LIZIZ).get(sessionInfo.getGroupType());
        if (interfaceC2249731Cum != null && (function1LJIIL = interfaceC2249731Cum.LJIIL(sessionInfo)) != null) {
            function1LJIIL.invoke(this.sessionInfo);
            return;
        }
        ChatProfileApi chatProfileApi = getChatProfileApi();
        if (chatProfileApi == null) {
            return;
        }
        chatProfileApi.goChatProfile("click_left_corner");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatAvatarLogical$doLogicAfterFirstFrame$1", f = "GroupChatAvatarUI.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatAvatarLogical$doLogicAfterFirstFrame$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupChatAvatarLogical.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableLiveData<C1710510uVK> mutableLiveData;
            Flow flowLIZ;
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
                ConversationInfoServiceLogic conversationInfoServiceLogic = GroupChatAvatarLogical.this.getConversationInfoServiceLogic();
                if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null && (flowLIZ = ExtensionsKt.LIZ(mutableLiveData)) != null) {
                    final GroupChatAvatarLogical groupChatAvatarLogical = GroupChatAvatarLogical.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0Knj
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            groupChatAvatarLogical.updateState();
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatAvatarLogical$onCreate$1", f = "GroupChatAvatarUI.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatAvatarLogical$onCreate$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public static final class C2431651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2431651(Continuation<? super C2431651> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupChatAvatarLogical.this.new C2431651(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableLiveData<C1710510uVK> mutableLiveData;
            Flow flowLIZ;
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
                ConversationInfoServiceLogic conversationInfoServiceLogic = GroupChatAvatarLogical.this.getConversationInfoServiceLogic();
                if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null && (flowLIZ = ExtensionsKt.LIZ(mutableLiveData)) != null) {
                    final GroupChatAvatarLogical groupChatAvatarLogical = GroupChatAvatarLogical.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0Knk
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            groupChatAvatarLogical.updateState();
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatAvatarLogical(InjectionAware injectionAware, GroupSessionInfo sessionInfo) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.sessionInfo = sessionInfo;
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.chatProfileApi$delegate = getInjectionAware().LJI(this, ChatProfileApi.class, null);
        this.titleController$delegate = getInjectionAware().LJI(this, TitleController.class, null);
    }
}

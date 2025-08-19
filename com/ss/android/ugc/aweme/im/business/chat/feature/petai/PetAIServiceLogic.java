package com.ss.android.ugc.aweme.im.business.chat.feature.petai;

import X.C0KOQ;
import X.C0UQL;
import X.C1710270uUw;
import X.C1719990ukc;
import X.C1723450uqC;
import X.C1730050v0q;
import X.C1846380y2T;
import X.C20433614qh;
import X.C20553215Nv;
import X.C530060Kjp;
import X.C581020Mjp;
import X.InterfaceC1703210uJY;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import X.InterfaceC534120KqN;
import X.InterfaceC577420Me1;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIMsgQuickReplyExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.ImPetAIAggrOptSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes29.dex */
public final class PetAIServiceLogic extends RipsServiceLogic implements PetAIQuickAtApi {
    public static final /* synthetic */ KProperty<Object>[] x;
    public static boolean y;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final SessionInfo e;
    public final MutableLiveData<Long> f;
    public final ReadOnlyProperty g;
    public boolean h;
    public Job i;
    public final AdapterController<Message> j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final ReadOnlyProperty f10470m;
    public int n;
    public C530060Kjp o;
    public final ReadOnlyProperty p;
    public final ReadOnlyProperty q;
    public final MutableLiveData<C0UQL> r;
    public final MutableLiveData s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10471t;
    public final Lazy u;
    public ChatRoomState v;
    public final Lazy w;

    public final ListLogicApi LJIILLIIL() {
        return (ListLogicApi) this.f10470m.getValue(this, x[5]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIQuickAtApi
    public final LiveData<Long> getShowBtnMsgIndexLivedata() {
        return (LiveData) this.w.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        C530060Kjp c530060Kjp = this.o;
        if (c530060Kjp != null) {
            InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
            String conversationId = this.e.getConversationId();
            interfaceC1703210uJYLIZ.getClass();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            C20433614qh.LJIJ().E0(conversationId, c530060Kjp);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PetAIServiceLogic.class, "businessInfoServiceLogic", "getBusinessInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PetAIServiceLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PetAIServiceLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PetAIServiceLogic.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PetAIServiceLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PetAIServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(PetAIServiceLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(PetAIServiceLogic.class, "singleChatAtLogic", "getSingleChatAtLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/at/ISingleChatAtApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        y = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0Kjp, com.bytedance.im.core.model.IMessageObserver] */
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onBootFinished() {
        super.onBootFinished();
        LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass1(null), 3, null);
        ReadOnlyProperty readOnlyProperty = this.d;
        KProperty<?>[] kPropertyArr = x;
        ((ConversationInfoServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[1])).h.observe(lifecycleOwner, new C0KOQ(new ALambdaS918S0100000_34(this, 387)));
        InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
        String conversationId = this.e.getConversationId();
        ?? r1 = new InterfaceC534120KqN() { // from class: X.0Kjp
            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LIZ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                C529980Kjh.LIZIZ(this, str, str2, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onAddMessage(int i, Message message) {
                C529980Kjh.LIZJ(this, i, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onClearMessage(String str, boolean z) {
                C529980Kjh.LIZLLL(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onDelMessage(Message message) {
                C529980Kjh.LJ(this, message);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
                C529980Kjh.LJI(this, message, map, map2);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadFrom(String str) {
                IMessageObserver.CC.$default$onLoadFrom(this, str);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                C529980Kjh.LJII(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoadOlder(List list) {
                C529980Kjh.LJIIIIZZ(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadOlder(List list, boolean z) {
                C529980Kjh.LJIIIZ(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoading() {
                C529980Kjh.LJIIJ(this);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onMinIndexUpdated() {
                IMessageObserver.CC.$default$onMinIndexUpdated(this);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
                C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
                C529980Kjh.LJIIL(this, list, i, str);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRecallMessage(Message message) {
                C529980Kjh.LJIILIIL(this, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRegisterStickObserver(List list) {
                C529980Kjh.LJIILJJIL(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                C529980Kjh.LJIILLIIL(this, message, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onUpdateMessage(List list, int i) {
                C529980Kjh.LJIJ(this, list, i);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                C529980Kjh.LJIJI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LJIJJ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                C529980Kjh.LJIJJLI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
                this.a.n = 0;
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
                String conversationId2;
                C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
                C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
                SessionInfo sessionInfo = this.a.e;
                if (sessionInfo != null) {
                    conversationId2 = sessionInfo.getConversationId();
                } else {
                    conversationId2 = null;
                }
                if (c20553215Nv.LJIJJ(conversationId2) == StreakState.LIGHT && list != null) {
                    PetAIServiceLogic petAIServiceLogic = this.a;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (C1846380y2T.LIZIZ.LIZIZ().LIZ((Message) it.next())) {
                            int i2 = petAIServiceLogic.n + 1;
                            petAIServiceLogic.n = i2;
                            if (i2 % 2 == 1) {
                                IMLog2.LJIIJ(IMModuleTag.PETAI, "wwwww pet ai speak", null);
                                EventCenter.enqueueEvent(new Event("im_spark_pet_speak_update_event", System.currentTimeMillis(), null));
                            }
                        } else {
                            petAIServiceLogic.n = 0;
                        }
                    }
                }
            }
        };
        this.o = r1;
        interfaceC1703210uJYLIZ.getClass();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C20433614qh.LJIJ().T1(conversationId, r1);
        ((ConversationInfoServiceLogic) this.p.getValue(this, kPropertyArr[6])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0KOQ(new ALambdaS918S0100000_34(this, 386)));
        C20553215Nv.LIZIZ.LJJII().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0KOQ(new ALambdaS918S0100000_34(this, 384)));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        if (((Number) IMPetAIMsgQuickReplyExp.LIZ.getValue()).intValue() > 0) {
            StateHelper stateHelper = StateHelper.LIZ;
            SessionInfo sessionInfo = this.e;
            stateHelper.getClass();
            if (!StateHelper.LJIILL(sessionInfo)) {
                ReadOnlyProperty readOnlyProperty = this.g;
                KProperty<?>[] kPropertyArr = x;
                ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[2]);
                if (chatRoomStateServiceLogic != null && chatRoomStateServiceLogic.LJIJI(ChatRoomState.NORMAL)) {
                    this.v = ChatRoomState.NORMAL;
                    ChatRoomStateServiceLogic chatRoomStateServiceLogic2 = (ChatRoomStateServiceLogic) this.g.getValue(this, kPropertyArr[2]);
                    if (chatRoomStateServiceLogic2 != null) {
                        chatRoomStateServiceLogic2.LJIILLIIL(new AObjectS171S0100000_34(this, 45));
                    }
                    LJIILLIIL().getQueryMessageLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0KOQ(new ALambdaS918S0100000_34(this, 385)));
                    LJIILLIIL().registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uV0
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
                        public final /* synthetic */ void onUpdateMessage(List list) {
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final /* synthetic */ void queryMessage(List list, String str) {
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final void onDelMessage(Message message) {
                            if (message == null || !C1709040uSx.LJIILL(message)) {
                                return;
                            }
                            PetAIServiceLogic petAIServiceLogic = this.a;
                            petAIServiceLogic.LJIJI(petAIServiceLogic.LJIILLIIL().getMessageList(), "onDelMessage");
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final void onRecallMessage(Message message) {
                            if (message == null || !C1709040uSx.LJIILL(message)) {
                                return;
                            }
                            PetAIServiceLogic petAIServiceLogic = this.a;
                            petAIServiceLogic.LJIJI(petAIServiceLogic.LJIILLIIL().getMessageList(), "onRecallMessage");
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final void newMessageArrive(List<Message> list, int i) {
                            PetAIServiceLogic petAIServiceLogic = this.a;
                            petAIServiceLogic.LJIJI(petAIServiceLogic.LJIILLIIL().getMessageList(), "newMessageArrive");
                        }
                    }, false);
                }
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onBootFinished$1", f = "PetAIServiceLogic.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onBootFinished$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PetAIServiceLogic.this.new AnonymousClass1(continuation);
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
                if (!C1719990ukc.LIZIZ.LIZIZ().LIZJ()) {
                    return Unit.INSTANCE;
                }
                String conversationId = PetAIServiceLogic.this.e.getConversationId();
                this.label = 1;
                obj = ConversationUtilKt.LIZIZ(conversationId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Conversation conversation = (Conversation) obj;
            if (conversation == null) {
                return Unit.INSTANCE;
            }
            PetAIServiceLogic.this.LJIIZILJ(ConversationExtKt.LJLJLJ(conversation));
            PetAIServiceLogic petAIServiceLogic = PetAIServiceLogic.this;
            if (!petAIServiceLogic.h) {
                petAIServiceLogic.LJIJ(conversation);
            }
            return Unit.INSTANCE;
        }
    }

    public final boolean LJIJ(Conversation conversation) {
        if (this.f10471t) {
            return false;
        }
        this.f10471t = true;
        PetAIServiceImpl petAIServiceImpl = (PetAIServiceImpl) this.u.getValue();
        LifecycleCoroutineScope lifecycleScope = ExtensionsKt.LIZJ(this);
        petAIServiceImpl.getClass();
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        petAIServiceImpl.LJ("onEnterChat");
        Lazy lazy = ImPetAIAggrOptSetting.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0) {
            PetAIServiceImpl.LJII().LJJIJ(conversation, ((Number) lazy.getValue()).intValue(), lifecycleScope);
            return true;
        }
        PetAIServiceImpl.LJII().LJJIFFI(conversation);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetAIServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.e = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.f = new MutableLiveData<>(null);
        this.g = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.j = (AdapterController) getInjectionAware().get(AdapterController.class, null);
        this.k = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.l = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.f10470m = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.p = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.q = getInjectionAware().LJI(this, ISingleChatAtApi.class, null);
        MutableLiveData<C0UQL> mutableLiveData = new MutableLiveData<>();
        this.r = mutableLiveData;
        this.s = mutableLiveData;
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(183));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 318));
    }

    public final void LJIIZILJ(boolean z) {
        if (z == this.h) {
            return;
        }
        this.h = z;
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasPetAI change,newValue: ");
        sb.append(z);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Job job = this.i;
        boolean z2 = true;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.e.getConversationId());
        if (conversationLJII != null) {
            boolean z3 = !z;
            if ((z && !LJIJ(conversationLJII)) || ((z2 = z3))) {
                Object value = this.u.getValue();
                String convShortIdStr = String.valueOf(conversationLJII.getConversationShortId());
                value.getClass();
                Intrinsics.checkNotNullParameter(convShortIdStr, "convShortIdStr");
                PetAIServiceImpl.LJII().LJJIIJZLJL(convShortIdStr);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onHasPetAIChanged,convShortId=");
            sb2.append(conversationLJII.getConversationShortId());
            sb2.append(" petAIEnabled=");
            sb2.append(z);
            sb2.append(", needRequestBasicInfo=");
            sb2.append(z2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        }
        if (z) {
            this.i = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null)), null, null, new PetAIServiceLogic$onHasPetAIChanged$2(this, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIQuickAtApi
    public final void quickAtClick(Message msg) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Number) IMPetAIMsgQuickReplyExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        Object obj2 = null;
        if (z) {
            if (ImInputDrawerExp.LIZ(Integer.valueOf(this.e.getChatType()))) {
                RefMsgApi refMsgApiLIZIZ = C1710270uUw.LIZIZ((Context) getInjectionAware().get(Context.class, null));
                if (refMsgApiLIZIZ != null) {
                    refMsgApiLIZIZ.onReferenceMsg(msg, "bubble");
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
            interfaceC577420Me1.onReferenceMsg(msg, "bubble");
            return;
        }
        ISingleChatAtApi iSingleChatAtApi = (ISingleChatAtApi) this.q.getValue(this, x[7]);
        if (iSingleChatAtApi == null) {
            return;
        }
        iSingleChatAtApi.addAIMention(AFLambdaS392S0000000_34.get$arr$(91), "bubble", null, null);
    }

    public final void LJIJI(List<Message> list, String str) {
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateShowIndex,source=");
        sb.append(str);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!C1846380y2T.LIZIZ.LIZIZ().LIZLLL(C1723450uqC.LIZ().LJII(this.e.getConversationId()))) {
            this.f.setValue(null);
            return;
        }
        for (Message message : list) {
            if (!message.isSelf()) {
                PetAIQuickAtApi.Companion.getClass();
                if (C581020Mjp.LIZ(message)) {
                    this.f.setValue(Long.valueOf(message.getIndex()));
                    return;
                }
            }
        }
        this.f.setValue(null);
    }
}

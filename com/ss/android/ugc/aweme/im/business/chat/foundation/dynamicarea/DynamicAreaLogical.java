package com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea;

import X.AbstractC1721230umc;
import X.C1710510uVK;
import X.C1722630uos;
import X.C1722640uot;
import X.C1723450uqC;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1918950zvW;
import X.C514770K0q;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class DynamicAreaLogical extends BasicRipsLogic<C1722640uot> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty businessServiceLogic$delegate;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public DynamicAreaInfoResponse dynamicResponseLocal;
    public boolean hasBusinessInfoResponse;
    public final boolean hasDynamicBefore;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        observeChange();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        super.onCreateOpt();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        updateState(false);
    }

    private final ChatBusinessServiceLogic getBusinessServiceLogic() {
        return (ChatBusinessServiceLogic) this.businessServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        updateState(false);
        observeChange();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DynamicAreaLogical.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DynamicAreaLogical.class, "businessServiceLogic", "getBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DynamicAreaLogical.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    private final void observeChange() {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        EventBusWrapper.register(this);
        ChatBusinessServiceLogic businessServiceLogic = getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveData = businessServiceLogic.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514770K0q(new ALambdaS918S0100000_34(this, 497)));
        }
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass2(null), 7);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass3(null), 7);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaLogical$observeChange$2", f = "DynamicAreaLogical.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaLogical$observeChange$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DynamicAreaLogical.this.new AnonymousClass2(continuation);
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
                ConversationInfoServiceLogic conversationInfoServiceLogic = DynamicAreaLogical.this.getConversationInfoServiceLogic();
                if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null && (flowLIZ = ExtensionsKt.LIZ(mutableLiveData)) != null) {
                    final DynamicAreaLogical dynamicAreaLogical = DynamicAreaLogical.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0Kng
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            UpdateConversationInfo updateConversationInfo = ((C1710510uVK) obj2).LIZIZ;
                            if (updateConversationInfo != null && (updateConversationInfo.LJ == 5 || updateConversationInfo.LJ == 6 || updateConversationInfo.LJ == 4)) {
                                dynamicAreaLogical.updateState(false);
                            }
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaLogical$observeChange$3", f = "DynamicAreaLogical.kt", i = {}, l = {BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaLogical$observeChange$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DynamicAreaLogical.this.new AnonymousClass3(continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StateFlow<AbstractC1721230umc> titleScene = DynamicAreaLogical.this.getTitleController().getTitleScene();
                final DynamicAreaLogical dynamicAreaLogical = DynamicAreaLogical.this;
                FlowCollector<? super AbstractC1721230umc> flowCollector = new FlowCollector() { // from class: X.0KnU
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        dynamicAreaLogical.updateState(false);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (titleScene.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicAreaLogical(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
        this.businessServiceLogic$delegate = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        String conversationId = sessionInfo.getConversationId();
        Keva keva = c1754050vdYLJ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_dynamic_area");
        sb.append(conversationId);
        this.hasDynamicBefore = keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDynamicAreaVipSpaceRead(C1722630uos event) {
        DynamicAreaInfoResponse dynamicAreaInfoResponse;
        Integer numLIZLLL;
        Intrinsics.checkNotNullParameter(event, "event");
        C1722640uot state = getState();
        if (state != null) {
            dynamicAreaInfoResponse = state.b;
        } else {
            dynamicAreaInfoResponse = null;
        }
        if (!this.sessionInfo.isSameConversation(event.LIZ)) {
            if (dynamicAreaInfoResponse == null || dynamicAreaInfoResponse.getType() != 11) {
                return;
            }
        } else if (dynamicAreaInfoResponse == null) {
            return;
        }
        C1918950zvW c1918950zvWLJJLJ = dynamicAreaInfoResponse.LJJLJ();
        if (c1918950zvWLJJLJ != null && (numLIZLLL = c1918950zvWLJJLJ.LIZLLL()) != null && numLIZLLL.intValue() == 1) {
            DynamicAreaInfoResponse dynamicAreaInfoResponseLJJLIIIJLJLI = dynamicAreaInfoResponse.LJJLIIIJLJLI();
            dynamicAreaInfoResponseLJJLIIIJLJLI.LJJZZIII();
            this.dynamicResponseLocal = dynamicAreaInfoResponseLJJLIIIJLJLI;
            setState(new ALambdaS918S0100000_34(dynamicAreaInfoResponseLJJLIIIJLJLI, 498));
        }
    }

    public final void updateState(boolean z) {
        boolean z2;
        String localKV;
        boolean z3;
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        InfoOtherResponse value;
        DynamicAreaInfoResponse dynamicAreaInfoResponseLJJLL;
        String conversationId = this.sessionInfo.getConversationId();
        boolean z4 = true;
        if (conversationId.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        DynamicAreaInfoResponse dynamicAreaInfoResponse = null;
        if (!z2) {
            conversationId = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        String jSONString = "";
        if (conversationLJII == null || (localKV = conversationLJII.getLocalKV("a:conv_dynamic_info_rsp")) == null) {
            localKV = "";
        }
        DynamicAreaInfoResponse dynamicAreaInfoResponse2 = (DynamicAreaInfoResponse) GsonUtil.LJII(DynamicAreaInfoResponse.class, localKV);
        if (this.hasDynamicBefore && !this.hasBusinessInfoResponse && dynamicAreaInfoResponse2 == null) {
            return;
        }
        if ((!this.sessionInfo.isSingleChat() || !C1754270vdu.LJI().LJIIIIZZ()) && !this.sessionInfo.getNeedShowAdReportBtn()) {
            if (dynamicAreaInfoResponse2 != null && dynamicAreaInfoResponse2.isValid() && !this.hasBusinessInfoResponse) {
                z3 = false;
            } else if (!z) {
                dynamicAreaInfoResponse = this.dynamicResponseLocal;
                z3 = false;
                dynamicAreaInfoResponse2 = dynamicAreaInfoResponse;
            } else {
                ChatBusinessServiceLogic businessServiceLogic = getBusinessServiceLogic();
                if (businessServiceLogic != null && (mutableLiveData = businessServiceLogic.c) != null && (value = mutableLiveData.getValue()) != null && (dynamicAreaInfoResponseLJJLL = value.LJJLL()) != null && dynamicAreaInfoResponseLJJLL.isValid()) {
                    dynamicAreaInfoResponse = dynamicAreaInfoResponseLJJLL;
                }
                this.dynamicResponseLocal = dynamicAreaInfoResponse;
                z3 = true;
                dynamicAreaInfoResponse2 = dynamicAreaInfoResponse;
            }
        } else {
            z3 = false;
            dynamicAreaInfoResponse2 = dynamicAreaInfoResponse;
        }
        if (conversationId != null) {
            if (z3 && (dynamicAreaInfoResponse2 == null || dynamicAreaInfoResponse2.getType() != 3)) {
                jSONString = FormatExtensionKtKt.toJSONString(dynamicAreaInfoResponse2);
            }
            if (conversationLJII != null) {
                ConversationExtKt.LLLII(conversationLJII, "a:conv_dynamic_info_rsp", jSONString, false);
            }
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            if (dynamicAreaInfoResponse2 == null) {
                z4 = false;
            }
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has_dynamic_area");
            sb.append(conversationId);
            keva.storeBoolean(StringBuilderCache.release(sb), z4);
        }
        setState(new ALambdaS918S0100000_34(dynamicAreaInfoResponse2, 499));
    }
}

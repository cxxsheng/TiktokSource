package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.AbstractC1721480un1;
import X.C1451405fR;
import X.C1710500uVJ;
import X.C1721460umz;
import X.C1721490un2;
import X.C1722490uoe;
import X.C1848800y6N;
import X.RunnableC1722480uod;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.abtest.ABTestTitleBarActiveLocationOpt;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.util.ImChatCallSelectBottomDialog;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupAVCallServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason;
import com.ss.android.ugc.aweme.im.sdk.chat.VoipEntranceShowMode;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes29.dex */
public final class GroupChatCallLogic extends ChatCallLogical {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final MutableStateFlow<AbstractC1721480un1> callIcon;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final ReadOnlyProperty conversationQueryServiceLogic$delegate;
    public final ReadOnlyProperty groupAVCallServiceLogic$delegate;
    public final ReadOnlyProperty groupMemberServiceLogic$delegate;
    public final MutableStateFlow<Boolean> onlineState;
    public final GroupSessionInfo sessionInfo;
    public final C1722490uoe voipEntranceMonitor;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical
    public MutableStateFlow<AbstractC1721480un1> getCallIcon() {
        return this.callIcon;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical
    public MutableStateFlow<Boolean> getOnlineState() {
        return this.onlineState;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        observeChange();
    }

    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatCallLogic$startMergeCall$1, reason: invalid class name and case insensitive filesystem */
    public /* synthetic */ class C2431671 extends FunctionReferenceImpl implements Function0<Unit> {
        public C2431671(Object obj) {
            super(0, obj, GroupChatCallLogic.class, "startVideoCall", "startVideoCall()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ChatCallLogical) this.receiver).startVideoCall();
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatCallLogic$startMergeCall$2, reason: invalid class name and case insensitive filesystem */
    public /* synthetic */ class C2431682 extends FunctionReferenceImpl implements Function0<Unit> {
        public C2431682(Object obj) {
            super(0, obj, GroupChatCallLogic.class, "startAudioCall", "startAudioCall()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ChatCallLogical) this.receiver).startAudioCall();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final GroupAVCallServiceLogic getGroupAVCallServiceLogic() {
        return (GroupAVCallServiceLogic) this.groupAVCallServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final GroupConversationQueryServiceLogic getConversationQueryServiceLogic() {
        return (GroupConversationQueryServiceLogic) this.conversationQueryServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final GroupMemberServiceLogic getGroupMemberServiceLogic() {
        return (GroupMemberServiceLogic) this.groupMemberServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        C1722490uoe c1722490uoe = this.voipEntranceMonitor;
        RunnableC1722480uod runnableC1722480uod = c1722490uoe.LJFF;
        if (runnableC1722480uod != null) {
            QmiHandler.removeCallbacks2(c1722490uoe.LIZIZ, runnableC1722480uod);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        ExtensionsKt.LIZIZ(this, 0L, new C2431661(null), 7);
    }

    private final void observeChange() {
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass1(null), 7);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass2(null), 7);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observeChange();
        C1722490uoe c1722490uoe = this.voipEntranceMonitor;
        RunnableC1722480uod runnableC1722480uod = c1722490uoe.LJFF;
        if (runnableC1722480uod != null) {
            c1722490uoe.LIZIZ.postDelayed(runnableC1722480uod, 1000L);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        super.onCreateOpt();
        C1722490uoe c1722490uoe = this.voipEntranceMonitor;
        RunnableC1722480uod runnableC1722480uod = c1722490uoe.LJFF;
        if (runnableC1722480uod != null) {
            c1722490uoe.LIZIZ.postDelayed(runnableC1722480uod, 1000L);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical
    public void startMergeCall() {
        ImChatCallSelectBottomDialog imChatCallSelectBottomDialog = new ImChatCallSelectBottomDialog((Context) getInjectionAware().get(Context.class, null), new C2431671(this), new C2431682(this));
        C1451405fR.LIZ(imChatCallSelectBottomDialog, 3, (LifecycleOwner) getInjectionAware().LIZ(LifecycleOwner.class, null));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(imChatCallSelectBottomDialog);
    }

    public final void updateState() {
        getCallIcon().setValue(getCurrentCallIcon());
        MutableStateFlow<Boolean> onlineState = getOnlineState();
        boolean z = true;
        if (!(!GroupMemberManager.LJ.isEmpty()) || ((Number) ABTestTitleBarActiveLocationOpt.LIZ.getValue()).intValue() != 0) {
            z = false;
        }
        onlineState.setValue(Boolean.valueOf(z));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupChatCallLogic.class, "conversationQueryServiceLogic", "getConversationQueryServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupChatCallLogic.class, "groupMemberServiceLogic", "getGroupMemberServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupMemberServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupChatCallLogic.class, "groupAVCallServiceLogic", "getGroupAVCallServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupAVCallServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GroupChatCallLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    private final AbstractC1721480un1 getCurrentCallIcon() {
        boolean zLLJJJ = ConversationExtKt.LLJJJ(this.sessionInfo);
        NoEntranceReason noEntranceReasonGroupDisableVoipEntranceReason = this.sessionInfo.groupDisableVoipEntranceReason();
        if (zLLJJJ) {
            this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.NO_ENTRANCE);
            this.voipEntranceMonitor.LIZIZ(NoEntranceReason.AI_CHAT_NOT_SUPPORT);
            return C1721490un2.LIZ;
        }
        NoEntranceReason noEntranceReason = NoEntranceReason.ENABLE;
        if (noEntranceReasonGroupDisableVoipEntranceReason != noEntranceReason) {
            this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.NO_ENTRANCE);
            this.voipEntranceMonitor.LIZIZ(noEntranceReasonGroupDisableVoipEntranceReason);
            return C1721490un2.LIZ;
        }
        this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.AUDIO_AND_VIDEO);
        this.voipEntranceMonitor.LIZIZ(noEntranceReason);
        return new C1721460umz(0);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical
    public void startAudioCall() {
        XrMobEnterFrom xrMobEnterFrom;
        if (this.sessionInfo.getLoadingByHalfScreen()) {
            xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
        } else {
            xrMobEnterFrom = XrMobEnterFrom.CHAT;
        }
        XrMobParams xrMobParams = new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.CHAT_TOP_BAR.getValue(), null, null);
        GroupAVCallServiceLogic groupAVCallServiceLogic = getGroupAVCallServiceLogic();
        if (groupAVCallServiceLogic != null) {
            groupAVCallServiceLogic.LJIIZILJ("top", 1, false, false, null, null, xrMobParams);
        }
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJIJI(this.sessionInfo.getConversationId(), "audio", "top", getLogOnline(), true);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical
    public void startVideoCall() {
        XrMobEnterFrom xrMobEnterFrom;
        if (this.sessionInfo.getLoadingByHalfScreen()) {
            xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
        } else {
            xrMobEnterFrom = XrMobEnterFrom.CHAT;
        }
        XrMobParams xrMobParams = new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.CHAT_TOP_BAR.getValue(), null, null);
        GroupAVCallServiceLogic groupAVCallServiceLogic = getGroupAVCallServiceLogic();
        if (groupAVCallServiceLogic != null) {
            groupAVCallServiceLogic.LJIIZILJ("top", 0, false, false, null, null, xrMobParams);
        }
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJIJI(this.sessionInfo.getConversationId(), UGCMonitor.TYPE_VIDEO, "top", getLogOnline(), true);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatCallLogic$onResume$1", f = "GroupChatCallUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatCallLogic$onResume$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2431661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2431661(Continuation<? super C2431661> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupChatCallLogic.this.new C2431661(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GroupChatCallLogic.this.updateState();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatCallLogic$observeChange$1", f = "GroupChatCallUI.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatCallLogic$observeChange$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupChatCallLogic.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableLiveData<Integer> mutableLiveData;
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
                GroupMemberServiceLogic groupMemberServiceLogic = GroupChatCallLogic.this.getGroupMemberServiceLogic();
                if (groupMemberServiceLogic != null && (mutableLiveData = groupMemberServiceLogic.g) != null && (flowLIZ = ExtensionsKt.LIZ(mutableLiveData)) != null) {
                    final GroupChatCallLogic groupChatCallLogic = GroupChatCallLogic.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0EZW
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            groupChatCallLogic.updateState();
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatCallLogic$observeChange$2", f = "GroupChatCallUI.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatCallLogic$observeChange$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupChatCallLogic.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableLiveData<C1710500uVJ> mutableLiveData;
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
                GroupConversationQueryServiceLogic conversationQueryServiceLogic = GroupChatCallLogic.this.getConversationQueryServiceLogic();
                if (conversationQueryServiceLogic != null && (mutableLiveData = conversationQueryServiceLogic.d) != null && (flowLIZ = ExtensionsKt.LIZ(mutableLiveData)) != null) {
                    final GroupChatCallLogic groupChatCallLogic = GroupChatCallLogic.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0EZX
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            groupChatCallLogic.updateState();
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
    public GroupChatCallLogic(InjectionAware injectionAware, GroupSessionInfo sessionInfo) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.sessionInfo = sessionInfo;
        this.conversationQueryServiceLogic$delegate = getInjectionAware().LJI(this, GroupConversationQueryServiceLogic.class, null);
        this.groupMemberServiceLogic$delegate = getInjectionAware().LJI(this, GroupMemberServiceLogic.class, null);
        this.groupAVCallServiceLogic$delegate = getInjectionAware().LJI(this, GroupAVCallServiceLogic.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.voipEntranceMonitor = new C1722490uoe(sessionInfo.getConversationId(), true);
        this.callIcon = StateFlowKt.MutableStateFlow(getCurrentCallIcon());
        this.onlineState = StateFlowKt.MutableStateFlow(Boolean.valueOf(((Number) ABTestTitleBarActiveLocationOpt.LIZ.getValue()).intValue() == 0 && (GroupMemberManager.LJ.isEmpty() ^ true)));
    }
}

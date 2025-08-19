package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.AbstractC1721230umc;
import X.AbstractC1721480un1;
import X.C1451405fR;
import X.C1710510uVK;
import X.C1721250ume;
import X.C1721450umy;
import X.C1721460umz;
import X.C1721490un2;
import X.C1722490uoe;
import X.C1722500uof;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1AK1;
import X.C1AK7;
import X.C568800MCl;
import X.InterfaceC1722610uoq;
import X.RunnableC1722480uod;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABTestTitleBarActiveLocationOpt;
import com.ss.android.ugc.aweme.im.abtest.PrivateVoidRoleIdBlackList;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.util.ImChatCallSelectBottomDialog;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.VoipEntranceShowMode;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.servicechat.ServiceChatManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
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
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes29.dex */
public final class SingleChatCallLogic extends ChatCallLogical {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1722500uof Companion;
    public final MutableStateFlow<AbstractC1721480un1> callIcon;
    public final boolean canShowAudioCall;
    public final boolean canShowVideoCall;
    public boolean checkShowChatCallEntrance;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final MutableStateFlow<Boolean> onlineState;
    public final SingleSessionInfo sessionInfo;
    public final ReadOnlyProperty titleController$delegate;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;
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

    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$startMergeCall$1, reason: invalid class name and case insensitive filesystem */
    public /* synthetic */ class C2431701 extends FunctionReferenceImpl implements Function0<Unit> {
        public C2431701(Object obj) {
            super(0, obj, SingleChatCallLogic.class, "startVideoCall", "startVideoCall()V", 0);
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

    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$startMergeCall$2, reason: invalid class name and case insensitive filesystem */
    public /* synthetic */ class C2431712 extends FunctionReferenceImpl implements Function0<Unit> {
        public C2431712(Object obj) {
            super(0, obj, SingleChatCallLogic.class, "startAudioCall", "startAudioCall()V", 0);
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

    public final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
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
        ExtensionsKt.LIZIZ(this, 0L, new C2431691(null), 7);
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

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0uof] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleChatCallLogic.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleChatCallLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleChatCallLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.0uof
        };
    }

    private final void observeChange() {
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass1(null), 7);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass2(null), 7);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass3(null), 7);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass4(null), 7);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical
    public void startMergeCall() {
        ImChatCallSelectBottomDialog imChatCallSelectBottomDialog = new ImChatCallSelectBottomDialog((Context) getInjectionAware().get(Context.class, null), new C2431701(this), new C2431712(this));
        C1451405fR.LIZ(imChatCallSelectBottomDialog, 3, (LifecycleOwner) getInjectionAware().LIZ(LifecycleOwner.class, null));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(imChatCallSelectBottomDialog);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            PlatformAbility.LIZIZ.getXrtcAwemeService().LJIILLIIL(this.sessionInfo.getSingleChatFromSecUserId(), Long.valueOf(conversationLJII.getConversationShortId()), conversationLJII.isSingleChat());
        }
    }

    public final void updateState() {
        long jLongValue;
        IMUser fromUser;
        getCallIcon().setValue(getCurrentCallIcon());
        C1721250ume c1721250ume = (C1721250ume) CollectionsKt___CollectionsKt.lastOrNull((List) getTitleController().getActiveStatusEvent().getReplayCache());
        if (c1721250ume != null) {
            MutableStateFlow<Boolean> onlineState = getOnlineState();
            Long l = c1721250ume.LIZ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            boolean z = false;
            if (UserActiveStatusManager.LJJIII(jLongValue).getFirst().booleanValue() && (fromUser = this.sessionInfo.getFromUser()) != null && fromUser.getFollowStatus() == 2 && ((Number) ABTestTitleBarActiveLocationOpt.LIZ.getValue()).intValue() == 0) {
                z = true;
            }
            onlineState.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical
    public void startAudioCall() {
        Conversation conversationLJII;
        XrMobEnterFrom xrMobEnterFrom;
        String str;
        Long lValueOf;
        PrivateVoidRoleIdBlackList privateVoidRoleIdBlackList = PrivateVoidRoleIdBlackList.LIZ;
        SingleSessionInfo singleSessionInfo = this.sessionInfo;
        privateVoidRoleIdBlackList.getClass();
        if (PrivateVoidRoleIdBlackList.LIZ(singleSessionInfo)) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getXrtcAwemeService().LJIIIZ()) {
            conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        } else {
            conversationLJII = null;
        }
        if (this.sessionInfo.getLoadingByHalfScreen()) {
            xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
        } else {
            xrMobEnterFrom = XrMobEnterFrom.CHAT;
        }
        XrMobParams xrMobParams = new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.CHAT_TOP_BAR.getValue(), null, null);
        InterfaceC1722610uoq xrtcAwemeService = platformAbility.getXrtcAwemeService();
        IMUser fromUser = this.sessionInfo.getFromUser();
        if (getTitleController().getTitleScene().getValue().LIZ()) {
            str = "chat_half";
        } else {
            str = "chat";
        }
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        xrtcAwemeService.LJJJJZI(new StartIMSingleCallParams(fromUser, null, null, false, "top", str, 1, null, null, false, null, null, null, null, lValueOf, null, xrMobParams), platformAbility.getXrtcAwemeService().LJJL(this.sessionInfo), null);
        String str2 = C1848800y6N.LIZ;
        C1848800y6N.LJIJI(this.sessionInfo.getConversationId(), "audio", "top", getLogOnline(), false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical
    public void startVideoCall() {
        Conversation conversationLJII;
        XrMobEnterFrom xrMobEnterFrom;
        String str;
        Long lValueOf;
        PrivateVoidRoleIdBlackList privateVoidRoleIdBlackList = PrivateVoidRoleIdBlackList.LIZ;
        SingleSessionInfo singleSessionInfo = this.sessionInfo;
        privateVoidRoleIdBlackList.getClass();
        if (PrivateVoidRoleIdBlackList.LIZ(singleSessionInfo)) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getXrtcAwemeService().LJIIIZ()) {
            conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        } else {
            conversationLJII = null;
        }
        if (this.sessionInfo.getLoadingByHalfScreen()) {
            xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
        } else {
            xrMobEnterFrom = XrMobEnterFrom.CHAT;
        }
        XrMobParams xrMobParams = new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.CHAT_TOP_BAR.getValue(), null, null);
        InterfaceC1722610uoq xrtcAwemeService = platformAbility.getXrtcAwemeService();
        IMUser fromUser = this.sessionInfo.getFromUser();
        if (getTitleController().getTitleScene().getValue().LIZ()) {
            str = "chat_half";
        } else {
            str = "chat";
        }
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        xrtcAwemeService.LJJJJZI(new StartIMSingleCallParams(fromUser, null, null, false, "top", str, 0, null, null, false, null, null, null, null, lValueOf, null, xrMobParams), platformAbility.getXrtcAwemeService().LJJL(this.sessionInfo), null);
        String str2 = C1848800y6N.LIZ;
        C1848800y6N.LJIJI(this.sessionInfo.getConversationId(), UGCMonitor.TYPE_VIDEO, "top", getLogOnline(), false);
    }

    private final AbstractC1721480un1 getCurrentCallIcon() {
        IMUser iMUser;
        NoEntranceReason noEntranceReason;
        VoipEntranceShowMode voipEntranceShowMode;
        Integer numValueOf;
        C1AK7<IMUser> c1ak7LJIJ;
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        Integer numValueOf2 = null;
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            Object obj = c1ak7LJIJ.LJ;
            if (obj == C1AK1.LJIIIZ) {
                obj = null;
            }
            iMUser = (IMUser) obj;
        } else {
            iMUser = null;
        }
        if (ServiceChatManager.LJ(iMUser)) {
            this.voipEntranceMonitor.LIZIZ(NoEntranceReason.MEDICAL_CHAT_NOT_SUPPORT);
            this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.NO_ENTRANCE);
            return C1721490un2.LIZ;
        }
        if (C1754270vdu.LJI().LJIIIIZZ()) {
            this.voipEntranceMonitor.LIZIZ(NoEntranceReason.ENTERPRISE_MODE_NOT_SUPPORT);
            this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.NO_ENTRANCE);
            return C1721490un2.LIZ;
        }
        if (ConversationExtKt.LLJJJ(this.sessionInfo)) {
            this.voipEntranceMonitor.LIZIZ(NoEntranceReason.AI_CHAT_NOT_SUPPORT);
            this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.NO_ENTRANCE);
            return C1721490un2.LIZ;
        }
        if (this.sessionInfo.getNeedShowAdReportBtn()) {
            this.voipEntranceMonitor.LIZIZ(NoEntranceReason.CONFLICT_AD_REPORT);
            this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.NO_ENTRANCE);
            return C1721490un2.LIZ;
        }
        if (this.sessionInfo.isAuthorSupporterChat()) {
            this.voipEntranceMonitor.LIZIZ(NoEntranceReason.AUTHOR_CHAT_NOT_SUPPORT);
            VoipEntranceShowMode voipEntranceShowMode2 = VoipEntranceShowMode.NO_ENTRANCE;
            return C1721490un2.LIZ;
        }
        if (C568800MCl.LJII(String.valueOf(C1754620veT.LJ(this.sessionInfo.getConversationId())))) {
            this.voipEntranceMonitor.LIZIZ(NoEntranceReason.SELF_CHAT_NOT_SUPPORT);
            VoipEntranceShowMode voipEntranceShowMode3 = VoipEntranceShowMode.NO_ENTRANCE;
            return C1721490un2.LIZ;
        }
        if (!this.checkShowChatCallEntrance) {
            this.voipEntranceMonitor.LIZIZ(NoEntranceReason.BANNED_BY_VOIP_SETTING);
            this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.NO_ENTRANCE);
            return C1721490un2.LIZ;
        }
        IMUser fromUser = this.sessionInfo.getFromUser();
        if (fromUser != null && fromUser.getFollowStatus() == 2) {
            boolean z = this.canShowVideoCall;
            if (!z && !this.canShowAudioCall) {
                this.voipEntranceMonitor.LIZIZ(NoEntranceReason.BANNED_TOTAL_BY_REMOTE);
                this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.NO_ENTRANCE);
                return C1721490un2.LIZ;
            }
            if (this.canShowAudioCall && z) {
                this.voipEntranceMonitor.LIZIZ(NoEntranceReason.ENABLE);
                this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.AUDIO_AND_VIDEO);
                return new C1721460umz(0);
            }
            C1722490uoe c1722490uoe = this.voipEntranceMonitor;
            if (z) {
                noEntranceReason = NoEntranceReason.BANNED_AUDIO_BY_REMOTE;
            } else {
                noEntranceReason = NoEntranceReason.BANNED_VIDEO_BY_REMOTE;
            }
            c1722490uoe.LIZIZ(noEntranceReason);
            C1722490uoe c1722490uoe2 = this.voipEntranceMonitor;
            if (this.canShowVideoCall) {
                voipEntranceShowMode = VoipEntranceShowMode.ONLY_VIDEO;
            } else {
                voipEntranceShowMode = VoipEntranceShowMode.ONLY_AUDIO;
            }
            c1722490uoe2.LIZ(voipEntranceShowMode);
            if (this.canShowAudioCall) {
                numValueOf = Integer.valueOf(R.drawable.im_ic_titlebar_audio);
            } else {
                numValueOf = null;
            }
            if (this.canShowVideoCall) {
                numValueOf2 = Integer.valueOf(R.drawable.im_ic_titlebar_video);
            }
            return new C1721450umy(numValueOf2, numValueOf);
        }
        this.voipEntranceMonitor.LIZIZ(NoEntranceReason.NOT_FOLLOW_EACH_OTHER);
        this.voipEntranceMonitor.LIZ(VoipEntranceShowMode.NO_ENTRANCE);
        return C1721490un2.LIZ;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$onResume$1", f = "SingleChatCallUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$onResume$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public static final class C2431691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2431691(Continuation<? super C2431691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleChatCallLogic.this.new C2431691(continuation);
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
                SingleChatCallLogic.this.updateState();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$observeChange$1", f = "SingleChatCallUI.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$observeChange$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleChatCallLogic.this.new AnonymousClass1(continuation);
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
                ConversationInfoServiceLogic conversationInfoServiceLogic = SingleChatCallLogic.this.getConversationInfoServiceLogic();
                if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null && (flowLIZ = ExtensionsKt.LIZ(mutableLiveData)) != null) {
                    final SingleChatCallLogic singleChatCallLogic = SingleChatCallLogic.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0Kni
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            UpdateConversationInfo updateConversationInfo = ((C1710510uVK) obj2).LIZIZ;
                            if (updateConversationInfo != null && (updateConversationInfo.LJ == 5 || updateConversationInfo.LJ == 6 || updateConversationInfo.LJ == 4)) {
                                singleChatCallLogic.updateState();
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$observeChange$3", f = "SingleChatCallUI.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$observeChange$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleChatCallLogic.this.new AnonymousClass3(continuation);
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
                StateFlow<AbstractC1721230umc> titleScene = SingleChatCallLogic.this.getTitleController().getTitleScene();
                final SingleChatCallLogic singleChatCallLogic = SingleChatCallLogic.this;
                FlowCollector<? super AbstractC1721230umc> flowCollector = new FlowCollector() { // from class: X.0KnS
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        singleChatCallLogic.updateState();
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$observeChange$4", f = "SingleChatCallUI.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$observeChange$4, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleChatCallLogic.this.new AnonymousClass4(continuation);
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
                SharedFlow<C1721250ume> activeStatusEvent = SingleChatCallLogic.this.getTitleController().getActiveStatusEvent();
                final SingleChatCallLogic singleChatCallLogic = SingleChatCallLogic.this;
                FlowCollector<? super C1721250ume> flowCollector = new FlowCollector() { // from class: X.0KnR
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        singleChatCallLogic.updateState();
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (activeStatusEvent.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$observeChange$2", f = "SingleChatCallUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallLogic$observeChange$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleChatCallLogic.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C1AK7<IMUser> c1ak7LJIJ;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AbsUserInfoServiceLogic userInfoServiceLogic = SingleChatCallLogic.this.getUserInfoServiceLogic();
                if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
                    c1ak7LJIJ.LIZLLL((LifecycleOwner) SingleChatCallLogic.this.getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(SingleChatCallLogic.this, 459), 57));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatCallLogic(InjectionAware injectionAware, SingleSessionInfo sessionInfo) {
        IMUser fromUser;
        String secUid;
        boolean zBooleanValue;
        IMUser fromUser2;
        String secUid2;
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.sessionInfo = sessionInfo;
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        this.canShowVideoCall = platformAbility.getXrtcAwemeService().LJJJJJL(sessionInfo.getSingleChatFromUserId(), sessionInfo.getConversationId(), "SingleCallLogical");
        this.canShowAudioCall = platformAbility.getXrtcAwemeService().LJJJI(sessionInfo.getSingleChatFromUserId(), sessionInfo.getConversationId(), "SingleCallLogical");
        boolean z = false;
        this.voipEntranceMonitor = new C1722490uoe(sessionInfo.getConversationId(), false);
        InterfaceC1722610uoq xrtcAwemeService = platformAbility.getXrtcAwemeService();
        platformAbility.getXrtcAwemeService().LJJJJJ();
        xrtcAwemeService.LJJIJIIJIL(sessionInfo, 4, new ALambdaS918S0100000_34(this, 458));
        this.callIcon = StateFlowKt.MutableStateFlow(getCurrentCallIcon());
        if (((Number) ABTestTitleBarActiveLocationOpt.LIZ.getValue()).intValue() == 0) {
            IMUser fromUser3 = sessionInfo.getFromUser();
            if (fromUser3 != null && fromUser3.getFollowStatus() == 2) {
                IMUser fromUser4 = sessionInfo.getFromUser();
                if (fromUser4 != null && (secUid2 = fromUser4.getSecUid()) != null) {
                    zBooleanValue = UserActiveStatusManager.LJIILJJIL(secUid2).getFirst().booleanValue();
                    if (zBooleanValue) {
                        z = true;
                    }
                }
            } else {
                IMUser fromUser5 = sessionInfo.getFromUser();
                if ((fromUser5 == null || !fromUser5.isBlocked()) && (fromUser = sessionInfo.getFromUser()) != null && (secUid = fromUser.getSecUid()) != null) {
                    zBooleanValue = UserActiveStatusManager.LJIILL(secUid).getFirst().booleanValue();
                    if (zBooleanValue && (fromUser2 = sessionInfo.getFromUser()) != null && fromUser2.getFollowStatus() == 2) {
                        z = true;
                    }
                }
            }
        }
        this.onlineState = StateFlowKt.MutableStateFlow(Boolean.valueOf(z));
    }
}

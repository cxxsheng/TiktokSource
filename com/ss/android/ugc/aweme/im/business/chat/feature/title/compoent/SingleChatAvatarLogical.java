package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.AbstractC1721230umc;
import X.C1710510uVK;
import X.C1721240umd;
import X.C1721250ume;
import X.C1721360ump;
import X.C1723450uqC;
import X.C1748700vUv;
import X.C1851260yAL;
import X.C1854550yFe;
import X.C1862150yRu;
import X.C1866710yZG;
import X.C1AK1;
import X.C1AK7;
import X.C574780MZl;
import X.C8160030p;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.biz.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.im.service.model.BackFlowInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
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
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class SingleChatAvatarLogical extends ChatAvatarLogical {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final SingleSessionInfo sessionInfo;
    public final AbsUserInfoServiceLogic singleUserInfoServiceLogic;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        updateState();
    }

    public final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final void updateColorRing() {
        int i = C1721360ump.LIZ;
        DefaultFlavorService.LIZIZ().LJJIJIIJI();
        if ((C1721360ump.LIZ & 2) != 0) {
            setState(new ALambdaS918S0100000_34(this, 455));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleChatAvatarLogical.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleChatAvatarLogical.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
        initActiveView();
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass1(null), 7);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass2(null), 7);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass3(null), 7);
    }

    public final void updateState() {
        C1AK7<IMUser> c1ak7LJIJ;
        AbsUserInfoServiceLogic absUserInfoServiceLogic = this.singleUserInfoServiceLogic;
        if (absUserInfoServiceLogic != null && (c1ak7LJIJ = absUserInfoServiceLogic.LJIJ()) != null) {
            Object obj = c1ak7LJIJ.LJ;
            if (obj == C1AK1.LJIIIZ) {
                obj = null;
            }
            IMUser iMUser = (IMUser) obj;
            if (iMUser != null && iMUser.isOverSeaUser() == 1) {
                setState(new ALambdaS918S0100000_34(this, 456));
                return;
            }
        }
        setState(new ALambdaS918S0100000_34(this, 457));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical
    public void initActiveView() {
        String secUid;
        Pair<Boolean, String> pairLJIILL;
        IMUser fromUser = this.sessionInfo.getFromUser();
        if (fromUser != null && (secUid = fromUser.getSecUid()) != null) {
            IMUser fromUser2 = this.sessionInfo.getFromUser();
            boolean zBooleanValue = false;
            if (fromUser2 != null && fromUser2.getFollowStatus() == 2) {
                pairLJIILL = UserActiveStatusManager.LJIILJJIL(secUid);
            } else {
                IMUser fromUser3 = this.sessionInfo.getFromUser();
                if (fromUser3 == null || !fromUser3.isBlocked()) {
                    pairLJIILL = UserActiveStatusManager.LJIILL(secUid);
                }
                updateActiveView(zBooleanValue, this.sessionInfo);
            }
            if (pairLJIILL != null) {
                zBooleanValue = pairLJIILL.getFirst().booleanValue();
            }
            updateActiveView(zBooleanValue, this.sessionInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical, com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarApi
    public void performClick() {
        AbstractC1721230umc value;
        String uid;
        int followStatus;
        String uid2;
        String uid3;
        String uid4;
        String secUid;
        String str;
        String str2;
        Map<String, String> ext;
        Map<String, String> ext2;
        StateFlow<AbstractC1721230umc> titleScene;
        TitleController titleController = getTitleController();
        String secUid2 = null;
        if (titleController != null && (titleScene = titleController.getTitleScene()) != null) {
            value = titleScene.getValue();
        } else {
            value = null;
        }
        if (value instanceof C1721240umd) {
            return;
        }
        super.performClick();
        IMUser fromUser = this.sessionInfo.getFromUser();
        if (fromUser != null) {
            uid = fromUser.getUid();
        } else {
            uid = null;
        }
        if (uid == null) {
            uid = "";
        }
        IMUser fromUser2 = this.sessionInfo.getFromUser();
        if (fromUser2 != null) {
            followStatus = fromUser2.getFollowStatus();
        } else {
            followStatus = -1;
        }
        new C1854550yFe();
        HashMap map = new HashMap();
        map.put("chat_type", "private");
        map.put("to_user_id", uid);
        map.put("is_online", "");
        C1866710yZG.LJFF("click_chat_left_corner", map);
        if (ImAbNewReportV2Experiment.LIZ()) {
            EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent(uid);
            enterPersonalDetailEvent.LJII(this.sessionInfo.getConversationId(), "click_top_head");
            enterPersonalDetailEvent.report();
        } else {
            new C1854550yFe();
            C1854550yFe.LJIILL(uid, String.valueOf(followStatus), "chat", "", "click_left_corner");
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (this.sessionInfo.getBackFlowInfo() != null) {
            C1748700vUv c1748700vUv = C1748700vUv.LIZ;
            IMUser fromUser3 = this.sessionInfo.getFromUser();
            if (fromUser3 != null) {
                uid4 = fromUser3.getUid();
            } else {
                uid4 = null;
            }
            IMUser fromUser4 = this.sessionInfo.getFromUser();
            if (fromUser4 != null) {
                secUid = fromUser4.getSecUid();
            } else {
                secUid = null;
            }
            BackFlowInfo backFlowInfo = this.sessionInfo.getBackFlowInfo();
            if (backFlowInfo != null && (ext2 = backFlowInfo.getExt()) != null) {
                str = ext2.get("reflow_channel");
            } else {
                str = null;
            }
            BackFlowInfo backFlowInfo2 = this.sessionInfo.getBackFlowInfo();
            if (backFlowInfo2 != null && (ext = backFlowInfo2.getExt()) != null) {
                str2 = ext.get("reflow_channel");
            } else {
                str2 = null;
            }
            Map<String, String> logExtras = this.sessionInfo.getLogExtras();
            if (logExtras != null) {
                secUid2 = logExtras.get("activity_name");
            }
            C1748700vUv.LJI(c1748700vUv, uid4, conversationLJII, secUid, false, secUid2, str, str2, null, null, 392);
            return;
        }
        if (ImAbNewReportV3Experiment.LIZ()) {
            C1748700vUv c1748700vUv2 = C1748700vUv.LIZ;
            IMUser fromUser5 = this.sessionInfo.getFromUser();
            if (fromUser5 != null) {
                uid3 = fromUser5.getUid();
            } else {
                uid3 = null;
            }
            IMUser fromUser6 = this.sessionInfo.getFromUser();
            if (fromUser6 != null) {
                secUid2 = fromUser6.getSecUid();
            }
            C1748700vUv.LJI(c1748700vUv2, uid3, conversationLJII, secUid2, false, null, C574780MZl.LIZ(this.sessionInfo), "chat", null, null, 408);
            return;
        }
        C1748700vUv c1748700vUv3 = C1748700vUv.LIZ;
        IMUser fromUser7 = this.sessionInfo.getFromUser();
        if (fromUser7 != null) {
            uid2 = fromUser7.getUid();
        } else {
            uid2 = null;
        }
        IMUser fromUser8 = this.sessionInfo.getFromUser();
        if (fromUser8 != null) {
            secUid2 = fromUser8.getSecUid();
        }
        C1748700vUv.LJI(c1748700vUv3, uid2, conversationLJII, secUid2, false, null, "chat", "chat", null, null, 408);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onBlockUserBaseEvent(C1862150yRu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateColorRing();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onBlockUserEvent(C1851260yAL event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateColorRing();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onFollowStatusEvent(FollowStatus event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateColorRing();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onIgnoreCloseFriendEvent(C8160030p event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateColorRing();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarLogical$onCreate$1", f = "SingleChatAvatarUI.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarLogical$onCreate$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleChatAvatarLogical.this.new AnonymousClass1(continuation);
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
                ConversationInfoServiceLogic conversationInfoServiceLogic = SingleChatAvatarLogical.this.getConversationInfoServiceLogic();
                if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null && (flowLIZ = ExtensionsKt.LIZ(mutableLiveData)) != null) {
                    final SingleChatAvatarLogical singleChatAvatarLogical = SingleChatAvatarLogical.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0Knh
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            singleChatAvatarLogical.updateState();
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarLogical$onCreate$3", f = "SingleChatAvatarUI.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarLogical$onCreate$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleChatAvatarLogical.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SharedFlow<C1721250ume> activeStatusEvent;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                TitleController titleController = SingleChatAvatarLogical.this.getTitleController();
                if (titleController != null && (activeStatusEvent = titleController.getActiveStatusEvent()) != null) {
                    final SingleChatAvatarLogical singleChatAvatarLogical = SingleChatAvatarLogical.this;
                    FlowCollector<? super C1721250ume> flowCollector = new FlowCollector() { // from class: X.0L6w
                        /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                            /*
                                r6 = this;
                                X.0ume r7 = (X.C1721250ume) r7
                                java.lang.Long r0 = r7.LIZ
                                r3 = 0
                                if (r0 == 0) goto L55
                                long r4 = r0.longValue()
                                r1 = 0
                                int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                                if (r0 <= 0) goto L55
                                java.lang.Long r0 = r7.LIZ
                                if (r0 == 0) goto L19
                                long r1 = r0.longValue()
                            L19:
                                kotlin.Pair r1 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager.LJJIII(r1)
                                java.lang.Object r0 = r1.getFirst()
                                java.lang.Boolean r0 = (java.lang.Boolean) r0
                                boolean r0 = r0.booleanValue()
                                if (r0 != 0) goto L41
                                java.lang.Object r0 = r1.getSecond()
                                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                                if (r0 == 0) goto L37
                                int r0 = r0.length()
                                if (r0 != 0) goto L41
                            L37:
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarLogical r1 = r1
                                com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r1.sessionInfo
                                r1.updateActiveView(r3, r0)
                            L3e:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L41:
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarLogical r2 = r1
                                java.lang.Object r0 = r1.getFirst()
                                java.lang.Boolean r0 = (java.lang.Boolean) r0
                                boolean r1 = r0.booleanValue()
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarLogical r0 = r1
                                com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r0.sessionInfo
                                r2.updateActiveView(r1, r0)
                                goto L3e
                            L55:
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarLogical r1 = r1
                                com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r1.sessionInfo
                                r1.updateActiveView(r3, r0)
                                goto L3e
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C541870L6w.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    };
                    this.label = 1;
                    if (activeStatusEvent.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarLogical$onCreate$2", f = "SingleChatAvatarUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarLogical$onCreate$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleChatAvatarLogical.this.new AnonymousClass2(continuation);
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
                AbsUserInfoServiceLogic absUserInfoServiceLogic = SingleChatAvatarLogical.this.singleUserInfoServiceLogic;
                if (absUserInfoServiceLogic != null && (c1ak7LJIJ = absUserInfoServiceLogic.LJIJ()) != null) {
                    c1ak7LJIJ.LIZLLL((LifecycleOwner) SingleChatAvatarLogical.this.getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(SingleChatAvatarLogical.this, 454), 56));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatAvatarLogical(InjectionAware injectionAware, SingleSessionInfo sessionInfo) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.sessionInfo = sessionInfo;
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.singleUserInfoServiceLogic = (AbsUserInfoServiceLogic) getInjectionAware().LIZ(AbsUserInfoServiceLogic.class, null);
        this.titleController$delegate = getInjectionAware().LJI(this, TitleController.class, null);
    }
}

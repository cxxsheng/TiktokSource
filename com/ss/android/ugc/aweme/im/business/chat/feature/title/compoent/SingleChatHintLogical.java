package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.AbstractC1721230umc;
import X.C1721250ume;
import X.C1721410umu;
import X.C1721420umv;
import X.C1AK7;
import X.C20716815vH;
import X.C514690K0i;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatHintLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserLabelServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAIHintColorSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public final class SingleChatHintLogical extends ChatHintLogical {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public int lastRefreshTitleBarHintReason;
    public Pair<Boolean, String> mLastActiveStatus;
    public long mLastActiveTime;
    public final ReadOnlyProperty pigeonApi$delegate;
    public final SingleSessionInfo sessionInfo;
    public final ReadOnlyProperty titleController$delegate;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;
    public final ReadOnlyProperty userLabelServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
        this.mLastActiveStatus = null;
    }

    private final PigeonDarenTipApi getPigeonApi() {
        return (PigeonDarenTipApi) this.pigeonApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final SingleUserLabelServiceLogic getUserLabelServiceLogic() {
        return (SingleUserLabelServiceLogic) this.userLabelServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        updatePigeonHint();
        updateAiHint();
        long j = this.mLastActiveTime;
        if (j > 0) {
            handleActiveStatusEvent(new C1721250ume(Long.valueOf(j), false));
        }
    }

    public final void updatePigeonHint() {
        String pigeonTipShowHint = getPigeonApi().getPigeonTipShowHint();
        if (pigeonTipShowHint != null) {
            updateTitleHintIfNeed$default(this, pigeonTipShowHint, false, 1, false, null, 24, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        C1AK7<IMUser> c1ak7LJIJ;
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 460), 60));
        }
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass2(null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatHintLogical
    public void onClickHint() {
        String strLIZJ;
        if (this.lastRefreshTitleBarHintReason == 0 && ConversationExtKt.LLJJJ(this.sessionInfo)) {
            if (ConversationExtKt.LJZL(this.sessionInfo)) {
                strLIZJ = IMAbAIChatFoundationSetting.LIZJ().LJII();
                if (strLIZJ == null) {
                    strLIZJ = "aweme://lynxview/?enable_prefetch=1&enable_canvas=1&enable_canvas_optimize=1&url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Femotion_care_fe%2Femotion_care_fe%2Fpages%2Fxiaoan-psychological-area%2Fmood-agreement%2Ftemplate%2Ftemplate.js&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Femotion_care_fe%2Femotion_care_fe%2Fpages%2Fxiaoan-psychological-area%2Fmood-agreement%2Ftemplate%2Ftemplate.js&channel=emotion_care_fe&bundle=/pages/xiaoan-psychological-area/mood-agreement/template/template.js&hide_nav_bar=true&should_full_screen=1&use_gecko_first=1";
                }
            } else {
                strLIZJ = IMAbAIChatFoundationSetting.LIZJ().LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "aweme://webview?url=https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/im/ai-chat.html";
                }
            }
            List<String> list = C20716815vH.LIZ;
            C20716815vH.LIZJ((Context) getInjectionAware().get(Context.class, null), strLIZJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        SingleUserLabelServiceLogic userLabelServiceLogic = getUserLabelServiceLogic();
        if (userLabelServiceLogic != null) {
            userLabelServiceLogic.LJIJ(new AObjectS171S0100000_34(this, 59));
        }
        getTitleController().getActiveStatusEventLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514690K0i(new ALambdaS918S0100000_34(this, 462)));
        initOnlineInfoFromCache();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleChatHintLogical.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleChatHintLogical.class, "pigeonApi", "getPigeonApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/b2c/pigeondaren/PigeonDarenTipApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleChatHintLogical.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleChatHintLogical.class, "userLabelServiceLogic", "getUserLabelServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/SingleUserLabelServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    private final void initOnlineInfoFromCache() {
        String secUid;
        boolean z;
        Pair<Boolean, String> pairLJIILL;
        String second;
        IMUser fromUser = this.sessionInfo.getFromUser();
        if (fromUser != null && (secUid = fromUser.getSecUid()) != null) {
            IMUser fromUser2 = this.sessionInfo.getFromUser();
            if (fromUser2 != null && fromUser2.getFollowStatus() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                pairLJIILL = UserActiveStatusManager.LJIILJJIL(secUid);
            } else {
                IMUser fromUser3 = this.sessionInfo.getFromUser();
                if (fromUser3 != null && fromUser3.isBlocked()) {
                    return;
                } else {
                    pairLJIILL = UserActiveStatusManager.LJIILL(secUid);
                }
            }
            if (pairLJIILL != null && (second = pairLJIILL.getSecond()) != null && second.length() != 0) {
                updateTitleHintIfNeed$default(this, second, false, 2, false, null, 24, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        C1721420umv state;
        C1AK7<IMUser> c1ak7LJIJ;
        super.onCreate();
        SingleUserLabelServiceLogic userLabelServiceLogic = getUserLabelServiceLogic();
        if (userLabelServiceLogic != null) {
            userLabelServiceLogic.LJIJ(new AObjectS171S0100000_34(this, 58));
        }
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 461), 60));
        }
        if (!this.sessionInfo.getLoadingByHalfScreen() && (state = getState()) != null && !state.a && state.b.length() > 0) {
            setState(AFLambdaS392S0000000_34.get$arr$(117));
        }
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass4(null), 3, null);
        initOnlineInfoFromCache();
    }

    public final void updateAiHint() {
        IMUser fromUser;
        String roleTag;
        String strLIZ;
        if (ConversationExtKt.LLJJJ(this.sessionInfo) && IMAbAIChatFoundationSetting.LIZJ().LJFF() == 1 && (fromUser = this.sessionInfo.getFromUser()) != null && (roleTag = fromUser.getRoleTag()) != null && roleTag.length() != 0) {
            C1721410umu c1721410umu = IMAIHintColorSetting.LIZ;
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                strLIZ = IMAIHintColorSetting.LIZ().LIZIZ();
            } else {
                strLIZ = IMAIHintColorSetting.LIZ().LIZ();
            }
            updateTitleHintIfNeed(roleTag, true, 0, true, strLIZ);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2", f = "SingleChatHintUI.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleChatHintLogical.this.new AnonymousClass2(continuation);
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
                final StateFlow<AbstractC1721230umc> titleScene = SingleChatHintLogical.this.getTitleController().getTitleScene();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                        Object objCollect = titleScene.collect(new AnonymousClass2(flowCollector), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2$invokeSuspend$$inlined$map$1$2", f = "SingleChatHintUI.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            public Object L$0;
                            public int label;
                            public /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.a = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L3d
                                r4 = r7
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2$invokeSuspend$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                                int r2 = r4.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L3d
                                int r2 = r2 - r1
                                r4.label = r2
                            L12:
                                java.lang.Object r1 = r4.result
                                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r4.label
                                r2 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r2) goto L43
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                                X.0umc r6 = (X.AbstractC1721230umc) r6
                                boolean r0 = r6.LIZ()
                                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                                r4.label = r2
                                java.lang.Object r0 = r1.emit(r0, r4)
                                if (r0 != r3) goto L22
                                return r3
                            L3d:
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2$invokeSuspend$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2$invokeSuspend$$inlined$map$1$2$1
                                r4.<init>(r7)
                                goto L12
                            L43:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$observerDataAfterBootFinish$2$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                });
                final SingleChatHintLogical singleChatHintLogical = SingleChatHintLogical.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0umt
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        C1721420umv state;
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        singleChatHintLogical.updatePigeonHint();
                        singleChatHintLogical.updateAiHint();
                        if (!zBooleanValue && (state = singleChatHintLogical.getState()) != null) {
                            SingleChatHintLogical singleChatHintLogical2 = singleChatHintLogical;
                            if (!state.a && state.b.length() > 0) {
                                singleChatHintLogical2.setState(AFLambdaS392S0000000_34.get$arr$(116));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$onCreate$4", f = "SingleChatHintUI.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$onCreate$4, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleChatHintLogical.this.new AnonymousClass4(continuation);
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
                SharedFlow<C1721250ume> activeStatusEvent = SingleChatHintLogical.this.getTitleController().getActiveStatusEvent();
                final SingleChatHintLogical singleChatHintLogical = SingleChatHintLogical.this;
                FlowCollector<? super C1721250ume> flowCollector = new FlowCollector() { // from class: X.0KnV
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        singleChatHintLogical.handleActiveStatusEvent((C1721250ume) obj2);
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

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleActiveStatusEvent(X.C1721250ume r18) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical.handleActiveStatusEvent(X.0ume):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatHintLogical(InjectionAware injectionAware, SingleSessionInfo sessionInfo) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.sessionInfo = sessionInfo;
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
        this.pigeonApi$delegate = getInjectionAware().LJIIIZ(this, PigeonDarenTipApi.class, null);
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.userLabelServiceLogic$delegate = getInjectionAware().LJI(this, SingleUserLabelServiceLogic.class, null);
        this.lastRefreshTitleBarHintReason = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateTitleHintIfNeed(final java.lang.String r9, final boolean r10, final int r11, final boolean r12, final java.lang.String r13) {
        /*
            r8 = this;
            r2 = r9
            if (r2 == 0) goto L20
            int r0 = r2.length()
            if (r0 == 0) goto L20
            r0 = 0
        La:
            r3 = r8
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.rips.State r0 = r3.getState()
            X.0umv r0 = (X.C1721420umv) r0
            if (r0 == 0) goto L1f
            java.lang.String r0 = r0.b
            if (r0 == 0) goto L1f
            int r0 = r0.length()
            if (r0 != 0) goto L22
        L1f:
            return
        L20:
            r0 = 1
            goto La
        L22:
            int r1 = r3.lastRefreshTitleBarHintReason
            r0 = -1
            r7 = r11
            if (r1 == r0) goto L66
            if (r2 == 0) goto L30
            int r0 = r2.length()
            if (r0 != 0) goto L49
        L30:
            com.ss.android.ugc.aweme.rips.State r0 = r3.getState()
            X.0umv r0 = (X.C1721420umv) r0
            if (r0 == 0) goto L47
            java.lang.String r0 = r0.b
            if (r0 == 0) goto L47
            int r0 = r0.length()
            if (r0 == 0) goto L47
            int r0 = r3.lastRefreshTitleBarHintReason
            if (r0 == r7) goto L66
            return
        L47:
            if (r2 == 0) goto L66
        L49:
            int r0 = r2.length()
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.rips.State r0 = r3.getState()
            X.0umv r0 = (X.C1721420umv) r0
            if (r0 == 0) goto L66
            java.lang.String r0 = r0.b
            if (r0 == 0) goto L66
            int r0 = r0.length()
            if (r0 == 0) goto L66
            int r0 = r3.lastRefreshTitleBarHintReason
            if (r7 <= r0) goto L66
            return
        L66:
            r3.lastRefreshTitleBarHintReason = r7
            com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$updateTitleHintIfNeed$1 r1 = new com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical$updateTitleHintIfNeed$1
            r4 = r13
            r5 = r12
            r6 = r10
            r1.<init>()
            r3.setState(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical.updateTitleHintIfNeed(java.lang.String, boolean, int, boolean, java.lang.String):void");
    }

    public static /* synthetic */ void updateTitleHintIfNeed$default(SingleChatHintLogical singleChatHintLogical, String str, boolean z, int i, boolean z2, String str2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        singleChatHintLogical.updateTitleHintIfNeed(str, z, i, z2, str2);
    }
}

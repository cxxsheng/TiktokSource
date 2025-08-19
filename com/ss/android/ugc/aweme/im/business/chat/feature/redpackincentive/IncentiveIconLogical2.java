package com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive;

import X.AbstractC1721230umc;
import X.AbstractC1855430yH4;
import X.C0FF8;
import X.C0UQD;
import X.C11A6;
import X.C1710510uVK;
import X.C1721070umM;
import X.C1723450uqC;
import X.C1730230v18;
import X.C1748700vUv;
import X.C1838840xqJ;
import X.C1855070yGU;
import X.C1855240yGl;
import X.C1855640yHP;
import X.C1855690yHU;
import X.C1855710yHW;
import X.C1855720yHX;
import X.C1855750yHa;
import X.C1881420ywz;
import X.C557901zi;
import X.C778910UaE;
import X.C908430Zde;
import X.C970350bFW;
import X.InterfaceC1094950eUU;
import X.InterfaceC1855730yHY;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.DynamicIndicatorServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings.IncentiveChatCircleGroupSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.settings.IMIncentiveChatEnableChatEntrance;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes31.dex */
public final class IncentiveIconLogical2 extends BasicRipsLogic<C1855720yHX> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1721070umM config;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final ReadOnlyProperty dynamicIndicatorServiceLogic$delegate;
    public boolean groupIndicatorShouldExit;
    public IncentiveIconLogical2$observer$1 observer;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty titleController$delegate;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    public final C1721070umM getConfig() {
        return this.config;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        checkIndicatorDynamicData();
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final DynamicIndicatorServiceLogic getDynamicIndicatorServiceLogic() {
        return (DynamicIndicatorServiceLogic) this.dynamicIndicatorServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void checkIndicatorDynamicData() {
        Map<String, AbstractC1855430yH4> value;
        MutableLiveData<Map<String, AbstractC1855430yH4>> mutableLiveData;
        DynamicIndicatorServiceLogic dynamicIndicatorServiceLogic = getDynamicIndicatorServiceLogic();
        if (dynamicIndicatorServiceLogic != null && (mutableLiveData = dynamicIndicatorServiceLogic.d) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        updateIndicatorDynamicData(value);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        C1855070yGU.LIZIZ.LJII().LJ(this.sessionInfo.getConversationId(), this.observer);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IncentiveIconLogical2.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(IncentiveIconLogical2.class, "dynamicIndicatorServiceLogic", "getDynamicIndicatorServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/DynamicIndicatorServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(IncentiveIconLogical2.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(IncentiveIconLogical2.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<Map<String, AbstractC1855430yH4>> mutableLiveData;
        MutableLiveData<IMUser> mutableLiveDataLJIILLIIL;
        MutableLiveData<C1710510uVK> mutableLiveData2;
        super.onCreate();
        ConversationInfoServiceLogic conversationInfoServiceLogic = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic != null && (mutableLiveData2 = conversationInfoServiceLogic.h) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881420ywz(new ALambdaS920S0100000_36(this, 124)));
        }
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (mutableLiveDataLJIILLIIL = userInfoServiceLogic.LJIILLIIL()) != null) {
            mutableLiveDataLJIILLIIL.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881420ywz(new ALambdaS920S0100000_36(this, 125)));
        }
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass3(null), 3, null);
        DynamicIndicatorServiceLogic dynamicIndicatorServiceLogic = getDynamicIndicatorServiceLogic();
        if (dynamicIndicatorServiceLogic != null && (mutableLiveData = dynamicIndicatorServiceLogic.d) != null) {
            new C908430Zde(mutableLiveData).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881420ywz(new ALambdaS920S0100000_36(this, 126)));
        }
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass5(null), 3, null);
        if (this.sessionInfo.isGroupChat()) {
            C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
            c1855070yGU.LJII().LIZLLL(this.sessionInfo.getConversationId(), this.observer);
            c1855070yGU.LJI().LIZJ().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881420ywz(new ALambdaS920S0100000_36(this, NitaOptAB.OPEN_ALL)));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconLogical2$onCreate$3", f = "IncentiveIconUI2.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconLogical2$onCreate$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IncentiveIconLogical2.this.new AnonymousClass3(continuation);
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
                StateFlow<AbstractC1721230umc> titleScene = IncentiveIconLogical2.this.getTitleController().getTitleScene();
                final IncentiveIconLogical2 incentiveIconLogical2 = IncentiveIconLogical2.this;
                FlowCollector<? super AbstractC1721230umc> flowCollector = new FlowCollector() { // from class: X.0Knd
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        incentiveIconLogical2.checkIndicatorDynamicData();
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconLogical2$onCreate$5", f = "IncentiveIconUI2.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconLogical2$onCreate$5, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IncentiveIconLogical2.this.new AnonymousClass5(continuation);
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
                SharedFlow<Boolean> markHideIncentiveEvent = IncentiveIconLogical2.this.getTitleController().getMarkHideIncentiveEvent();
                final IncentiveIconLogical2 incentiveIconLogical2 = IncentiveIconLogical2.this;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0Kne
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        incentiveIconLogical2.markHideIncentiveProgress(((Boolean) obj2).booleanValue());
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (markHideIncentiveEvent.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public static final IMUser shouldHide$getIMUser(Conversation conversation) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = C11A6.LJII(conversation);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "shouldHide-getIMUser-cache";
        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
        if (iMUserLJJ == null) {
            C0FF8 c0ff82 = new C0FF8();
            c0ff82.LIZ.LIZ = C11A6.LJII(conversation);
            c0ff82.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            UserRequestParam userRequestParam2 = c0ff82.LIZ;
            userRequestParam2.LJ = "shouldHide-getIMUser-cache-db-net";
            IMUserRepository.LJIILJJIL(userRequestParam2, null);
            return null;
        }
        return iMUserLJJ;
    }

    public final void markHideGroupIndicator(C778910UaE c778910UaE) {
        C1855710yHW c1855710yHW;
        Set<String> set = c778910UaE.LIZ;
        if (set != null && set.contains(this.sessionInfo.getConversationId())) {
            C1855720yHX state = getState();
            if (state == null || (c1855710yHW = state.a) == null) {
                c1855710yHW = new C1855710yHW(false, false, (Map) null, 15);
            }
            setState(new ALambdaS920S0100000_36(C1855710yHW.LIZ(c1855710yHW, false, false, false, null, 14), BuildConfig.VERSION_CODE));
            this.groupIndicatorShouldExit = true;
        }
    }

    private final boolean shouldHide(C1855240yGl c1855240yGl) {
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo instanceof SingleSessionInfo) {
            if (C1730230v18.LIZ(false, false) && shouldHide$currentIncentiveStatusAllowed(c1855240yGl, this)) {
                IMUser fromUser = ((SingleSessionInfo) this.sessionInfo).getFromUser();
                if (fromUser == null) {
                    return false;
                }
                if (!fromUser.isBlock() && !fromUser.isBlocked() && fromUser.getFollowStatus() == 2) {
                    return false;
                }
            }
        } else if ((sessionInfo instanceof GroupSessionInfo) && C1730230v18.LIZ(true, true) && ((C1855070yGU.LIZIZ.LIZJ().LJIILL(this.sessionInfo.getConversationId(), true) || (c1855240yGl != null && Intrinsics.areEqual(c1855240yGl.LIZ, Boolean.TRUE))) && !C1838840xqJ.LIZIZ.LIZJ().LIZIZ(this.sessionInfo.getConversationId()) && !this.groupIndicatorShouldExit)) {
            return false;
        }
        return true;
    }

    public final void markHideIncentiveProgress(boolean z) {
        C1855710yHW c1855710yHW;
        if (z && this.sessionInfo.isGroupChat()) {
            return;
        }
        C1855720yHX state = getState();
        if (state == null || (c1855710yHW = state.a) == null) {
            c1855710yHW = new C1855710yHW(false, false, (Map) null, 15);
        }
        if ((this.sessionInfo instanceof SingleSessionInfo) && ((C0UQD) IMIncentiveChatEnableChatEntrance.LIZIZ.getValue()).LIZ()) {
            IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
            long jLIZIZ = PlatformAbility.LIZIZ.getIncentive().LIZIZ();
            iMIncentiveMangoControlSettings.getClass();
            if (IMIncentiveMangoControlSettings.LIZIZ(jLIZIZ) && c1855710yHW.LIZ) {
                return;
            }
        }
        if (z != c1855710yHW.LIZIZ) {
            setState(new ALambdaS920S0100000_36(C1855710yHW.LIZ(c1855710yHW, false, z, false, null, 13), 122));
        }
    }

    public final void updateIndicatorDynamicData(Map<String, AbstractC1855430yH4> map) {
        AbstractC1855430yH4 abstractC1855430yH4;
        C1855240yGl c1855240yGl;
        String str;
        Object objCreateFailure;
        Map<String, String> map2;
        C1855710yHW c1855710yHW;
        C1855710yHW c1855710yHW2;
        C1855710yHW c1855710yHW3;
        C1855710yHW c1855710yHW4;
        getTitleController().getTitleScene().getValue().getClass();
        C1855710yHW c1855710yHW5 = null;
        if (map != null) {
            abstractC1855430yH4 = map.get("IncentiveChat");
        } else {
            abstractC1855430yH4 = null;
        }
        if ((abstractC1855430yH4 instanceof C1855240yGl) && (c1855240yGl = (C1855240yGl) abstractC1855430yH4) != null && (str = c1855240yGl.LIZIZ) != null && str.length() != 0) {
            try {
                C557901zi c557901zi = InterfaceC1855730yHY.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("other_info_response", c1855240yGl.LIZJ);
                linkedHashMap.put("byteSync", c1855240yGl.LIZLLL);
                linkedHashMap.put("cold_start_response", c1855240yGl.LIZIZ);
                linkedHashMap.put("command_message", c1855240yGl.LJ);
                c557901zi.getClass();
                objCreateFailure = C557901zi.LIZ(linkedHashMap);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.redpackincentive.inc22", "uind1dyd", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                objCreateFailure = "";
            }
            C1855720yHX state = getState();
            if (state != null && (c1855710yHW4 = state.a) != null) {
                map2 = c1855710yHW4.LIZLLL;
            } else {
                map2 = null;
            }
            boolean zLIZ = getTitleController().getTitleScene().getValue().LIZ();
            if (shouldHide(c1855240yGl)) {
                C1855720yHX state2 = getState();
                if (state2 != null && (c1855710yHW3 = state2.a) != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (map2 != null) {
                        linkedHashMap2.putAll(map2);
                    }
                    linkedHashMap2.put("IncentiveChat", objCreateFailure);
                    c1855710yHW = C1855710yHW.LIZ(c1855710yHW3, false, false, zLIZ, linkedHashMap2, 2);
                } else {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.put("IncentiveChat", objCreateFailure);
                    c1855710yHW = new C1855710yHW(false, zLIZ, (Map) linkedHashMap3, 2);
                }
            } else {
                C1855720yHX state3 = getState();
                if (state3 != null && (c1855710yHW2 = state3.a) != null) {
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    if (map2 != null) {
                        linkedHashMap4.putAll(map2);
                    }
                    linkedHashMap4.put("IncentiveChat", objCreateFailure);
                    c1855710yHW = C1855710yHW.LIZ(c1855710yHW2, true, false, zLIZ, linkedHashMap4, 2);
                } else {
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                    linkedHashMap5.put("IncentiveChat", objCreateFailure);
                    c1855710yHW = new C1855710yHW(true, zLIZ, (Map) linkedHashMap5, 2);
                }
            }
            C1855720yHX state4 = getState();
            if (state4 != null) {
                c1855710yHW5 = state4.a;
            }
            if (Intrinsics.areEqual(c1855710yHW, c1855710yHW5)) {
                return;
            }
            setState(new ALambdaS920S0100000_36(c1855710yHW, 128));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconLogical2$observer$1] */
    public IncentiveIconLogical2(InjectionAware injectionAware, C1721070umM config) {
        C1855690yHU c1855690yHULIZ;
        List<String> groupOn;
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
        this.dynamicIndicatorServiceLogic$delegate = getInjectionAware().LJI(this, DynamicIndicatorServiceLogic.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        String conversationId = sessionInfo.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        boolean z = false;
        if (IncentiveChatEntranceSetting.LIZ().LJ() && (c1855690yHULIZ = C970350bFW.LIZ(conversationId)) != null && (groupOn = IncentiveChatCircleGroupSettings.INSTANCE.getValue().getGroupOn()) != null && CollectionsKt___CollectionsKt.contains(groupOn, c1855690yHULIZ.LIZ()) && c1855690yHULIZ.LIZJ() + 1 > IncentiveChatEntranceSetting.LIZ().LJIIIZ()) {
            z = true;
        }
        this.groupIndicatorShouldExit = z;
        this.observer = new InterfaceC1094950eUU() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconLogical2$observer$1
            @Override // X.InterfaceC1094950eUU
            public final void LIZ(List<String> conversationIds) {
                C1855710yHW c1855710yHW;
                Intrinsics.checkNotNullParameter(conversationIds, "conversationIds");
                C1855720yHX state = this.LIZ.getState();
                if (state == null || (c1855710yHW = state.a) == null) {
                    c1855710yHW = new C1855710yHW(false, false, (Map) null, 15);
                }
                if (c1855710yHW.LIZ && !conversationIds.contains(this.LIZ.sessionInfo.getConversationId())) {
                    this.LIZ.setState(new ALambdaS920S0100000_36(C1855710yHW.LIZ(c1855710yHW, false, false, false, null, 14), 123));
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean shouldHide$currentIncentiveStatusAllowed(C1855240yGl c1855240yGl, IncentiveIconLogical2 incentiveIconLogical2) {
        boolean zAreEqual;
        if (c1855240yGl != null) {
            zAreEqual = Intrinsics.areEqual(c1855240yGl.LIZ, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            return true;
        }
        Lazy lazy = IMIncentiveChatEnableChatEntrance.LIZIZ;
        if (!((C0UQD) lazy.getValue()).LIZ()) {
            return false;
        }
        IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
        long jLIZIZ = PlatformAbility.LIZIZ.getIncentive().LIZIZ();
        iMIncentiveMangoControlSettings.getClass();
        if (!IMIncentiveMangoControlSettings.LIZIZ(jLIZIZ)) {
            return false;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(incentiveIconLogical2.sessionInfo.getConversationId());
        if (conversationLJII == null) {
            return true;
        }
        IMUser iMUserShouldHide$getIMUser = shouldHide$getIMUser(conversationLJII);
        IMUser.Companion.getClass();
        if (C1748700vUv.LJIILLIIL(IMUser.Companion.LIZLLL(iMUserShouldHide$getIMUser))) {
            return false;
        }
        if (((C0UQD) lazy.getValue()).LIZIZ() && (iMUserShouldHide$getIMUser == null || iMUserShouldHide$getIMUser.getFollowStatus() != 2 || iMUserShouldHide$getIMUser.getSocialRelationSubType() != 11)) {
            return false;
        }
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        if (C1855640yHP.LIZIZ(c1855070yGU.LJI().LJJIJIL(incentiveIconLogical2.sessionInfo.getConversationId()))) {
            return true;
        }
        C1855750yHa c1855750yHa = (C1855750yHa) c1855070yGU.LJI().LJJIIZI(conversationLJII.isGroupChat()).getValue();
        if (c1855750yHa == null || !c1855750yHa.LIZLLL(conversationLJII.isGroupChat())) {
            return false;
        }
        return true;
    }
}

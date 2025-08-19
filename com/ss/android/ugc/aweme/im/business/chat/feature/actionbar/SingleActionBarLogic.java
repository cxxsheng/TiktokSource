package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.C1718730uia;
import X.C1719930ukW;
import X.C1720070ukk;
import X.C1720120ukp;
import X.C1720320ul9;
import X.C1721670unK;
import X.C1723450uqC;
import X.C1AK7;
import X.C403230Fkk;
import X.C514310JzW;
import X.C514320JzX;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIAcbATSetting;
import com.ss.android.ugc.aweme.im.abtest.ImEnterPriseGuestActionBarExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.SingleStrangerApiServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerServiceApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarApi;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.experiment.ImNonmutualUnfamiliarAcbExp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class SingleActionBarLogic extends ActionBarLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Lazy enterPriseDelegate$delegate;
    public boolean hasPetAIBot;
    public final ReadOnlyProperty inputMenuApi$delegate;
    public final ReadOnlyProperty petAIServiceLogic$delegate;
    public final boolean showStrangerBar;
    public final ReadOnlyProperty singleChatBusinessServiceLogic$delegate;
    public final ReadOnlyProperty strangerApi$delegate;
    public final ReadOnlyProperty strangerBarApi$delegate;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public boolean shouldPreShow() {
        return !this.showStrangerBar;
    }

    private final PetAIServiceLogic getPetAIServiceLogic() {
        return (PetAIServiceLogic) this.petAIServiceLogic$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final BaseChatBusinessServiceLogic getSingleChatBusinessServiceLogic() {
        return (BaseChatBusinessServiceLogic) this.singleChatBusinessServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final StrangerServiceApi getStrangerApi() {
        return (StrangerServiceApi) this.strangerApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final StrangerBarApi getStrangerBarApi() {
        return (StrangerBarApi) this.strangerBarApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public boolean canShowByPriorityInBusiness() {
        if (super.canShowByPriorityInBusiness() && !checkHasMenuShow()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public boolean canShowWithCache() {
        if (checkHasMenuShow()) {
            return false;
        }
        return super.canShowWithCache();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public boolean canShowWithCache2() {
        if (checkHasMenuShow()) {
            return false;
        }
        return super.canShowWithCache2();
    }

    public final C1719930ukW getEnterPriseDelegate() {
        return (C1719930ukW) this.enterPriseDelegate$delegate.getValue();
    }

    public final InputMenuApi getInputMenuApi() {
        return (InputMenuApi) this.inputMenuApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observeLoadedUser();
        observeInputUI();
        observePetAIChange();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public void showWithCache() {
        LiveData<Boolean> strangerBarData;
        StrangerBarApi strangerBarApi = getStrangerBarApi();
        if (strangerBarApi != null && (strangerBarData = strangerBarApi.getStrangerBarData()) != null && Intrinsics.areEqual(strangerBarData.getValue(), Boolean.TRUE)) {
            return;
        }
        super.showWithCache();
    }

    private final boolean cancelJudgeStrangerChat() {
        try {
            if (!SettingsManager.getInstance().getBooleanValue("im_history_stranger_bug_fix", true)) {
                return getSessionInfo().isStrangerChat();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ims18", "gena", "java/lang/Exception", ProfileManager.VERSION);
        }
        return true;
    }

    private final void observePetAIChange() {
        MutableLiveData mutableLiveData;
        if (!IMPetAIAcbATSetting.LIZ()) {
            return;
        }
        this.hasPetAIBot = ConversationExtKt.LJLJLJ(C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId()));
        PetAIServiceLogic petAIServiceLogic = getPetAIServiceLogic();
        if (petAIServiceLogic != null && (mutableLiveData = petAIServiceLogic.s) != null) {
            mutableLiveData.observe(getOwner(), new C514310JzW(new ALambdaS918S0100000_34(this, 70)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public void observeSilent() {
        StrangerBarApi strangerBarApi;
        LiveData<Boolean> strangerBarData;
        super.observeSilent();
        if (cancelJudgeStrangerChat() && (strangerBarApi = getStrangerBarApi()) != null && (strangerBarData = strangerBarApi.getStrangerBarData()) != null) {
            strangerBarData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514310JzW(new ALambdaS918S0100000_34(this, 71)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleActionBarLogic.class, "inputMenuApi", "getInputMenuApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/menu/InputMenuApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleActionBarLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleActionBarLogic.class, "singleChatBusinessServiceLogic", "getSingleChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/BaseChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleActionBarLogic.class, "strangerApi", "getStrangerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/stranger/StrangerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SingleActionBarLogic.class, "strangerBarApi", "getStrangerBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/stranger/strangerbar/StrangerBarApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SingleActionBarLogic.class, "petAIServiceLogic", "getPetAIServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/petai/PetAIServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic, com.ss.android.ugc.aweme.rips.SimplePriorityLogic
    public boolean shouldShow() {
        boolean zAreEqual;
        StrangerBarApi strangerBarApi;
        LiveData<Boolean> strangerBarData;
        LiveData<Boolean> liveDataIsStrangerHideAcb;
        IMLog iMLog = IMLog.LIZ;
        StrangerServiceApi strangerApi = getStrangerApi();
        if (strangerApi != null && (liveDataIsStrangerHideAcb = strangerApi.isStrangerHideAcb()) != null) {
            zAreEqual = Intrinsics.areEqual(liveDataIsStrangerHideAcb.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            IMLog2.LJIIJ(IMModuleTag.ActionBar, "stranger hide acb", null);
            return false;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII != null && ConversationExtKt.LLJJIJI(conversationLJII) && (strangerBarApi = getStrangerBarApi()) != null && (strangerBarData = strangerBarApi.getStrangerBarData()) != null && Intrinsics.areEqual(strangerBarData.getValue(), Boolean.TRUE)) {
            IMLog2.LJIIJ(IMModuleTag.ActionBar, "isStrangerChat", null);
            return false;
        }
        return super.shouldShow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r0.booleanValue() != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0093 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean checkHasMenuShow() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.getSessionInfo()
            int r0 = r0.getChatType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp.LIZ(r0)
            r4 = 1
            r2 = 0
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi r0 = r5.getInputMenuApi()
            androidx.lifecycle.LiveData r0 = r0.exposeState()
            if (r0 == 0) goto L62
            java.lang.Object r0 = r0.getValue()
            X.0uia r0 = (X.C1718730uia) r0
            if (r0 == 0) goto L62
            java.lang.Boolean r0 = r0.a
            if (r0 == 0) goto L62
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L62
        L30:
            return r4
        L31:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi r0 = r5.getInputApi()
            androidx.lifecycle.LiveData r0 = r0.getEnterPriseMenuShowStatus()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L60
            boolean r1 = r0.booleanValue()
        L45:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi r0 = r5.getInputApi()
            androidx.lifecycle.LiveData r0 = r0.getImPrivateChatMenuShowStatus()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L5e
            boolean r0 = r0.booleanValue()
        L59:
            if (r1 != 0) goto L30
            if (r0 == 0) goto L62
            return r4
        L5e:
            r0 = 0
            goto L59
        L60:
            r1 = 0
            goto L45
        L62:
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r1 = X.C1750190vXK.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.getSessionInfo()
            java.lang.String r0 = r0.getConversationId()
            boolean r3 = r1.hasPrivateChatMenu(r0)
            if (r3 == 0) goto L93
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ActionBar
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "checkHasMenuShow hasPrivateChatMenu="
            r1.<init>(r0)
            r1.append(r3)
            java.lang.String r0 = ",cancel show actionbar"
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            r0 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r1, r0)
            return r4
        L93:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.SingleActionBarLogic.checkHasMenuShow():boolean");
    }

    private final void observeLoadedUser() {
        AbsUserInfoServiceLogic userInfoServiceLogic;
        C1AK7<IMUser> c1ak7LJIJ;
        LiveData<Boolean> liveDataIsStrangerHideAcb;
        MutableLiveData<Conversation> mutableLiveDataLJIJ;
        C1AK7<IMUser> c1ak7LJIJ2;
        MutableLiveData<IMUser> mutableLiveDataLJIILLIIL;
        AbsUserInfoServiceLogic userInfoServiceLogic2 = getUserInfoServiceLogic();
        if (userInfoServiceLogic2 != null && (mutableLiveDataLJIILLIIL = userInfoServiceLogic2.LJIILLIIL()) != null) {
            mutableLiveDataLJIILLIIL.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514310JzW(new ALambdaS918S0100000_34(this, 67)));
        }
        AbsUserInfoServiceLogic userInfoServiceLogic3 = getUserInfoServiceLogic();
        if (userInfoServiceLogic3 != null && (c1ak7LJIJ2 = userInfoServiceLogic3.LJIJ()) != null) {
            c1ak7LJIJ2.LIZLLL(getOwner(), new AObjectS171S0100000_34(this, 2));
        }
        BaseChatBusinessServiceLogic singleChatBusinessServiceLogic = getSingleChatBusinessServiceLogic();
        if (singleChatBusinessServiceLogic != null && (mutableLiveDataLJIJ = singleChatBusinessServiceLogic.LJIJ()) != null) {
            mutableLiveDataLJIJ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514310JzW(new ALambdaS896S0100000_12(this, 368)));
        }
        StrangerServiceApi strangerApi = getStrangerApi();
        if (strangerApi != null && (liveDataIsStrangerHideAcb = strangerApi.isStrangerHideAcb()) != null) {
            liveDataIsStrangerHideAcb.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514310JzW(new ALambdaS918S0100000_34(this, 68)));
        }
        if (getSessionInfo().isSingleChat() && (userInfoServiceLogic = getUserInfoServiceLogic()) != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 69), 3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void refreshActionBar() {
        boolean zLLJJIJI;
        List<C1721670unK> list;
        C1721670unK c1721670unK;
        Integer numValueOf;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (Intrinsics.areEqual(ImNonmutualUnfamiliarAcbExp.LIZ.getValue(), ProfileManager.VERSION)) {
            zLLJJIJI = ConversationExtKt.LLJJI(getSessionInfo());
        } else {
            zLLJJIJI = ConversationExtKt.LLJJIJI(conversationLJII);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyy refresh user info stra = ");
        sb.append(zLLJJIJI);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (conversationLJII != null && zLLJJIJI && conversationLJII.isSingleChat()) {
            C1720120ukp c1720120ukp = (C1720120ukp) getState();
            if (c1720120ukp != null && (list = c1720120ukp.b) != null && (c1721670unK = (C1721670unK) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (numValueOf = Integer.valueOf(c1721670unK.LJIILJJIL)) != null && numValueOf.intValue() == -500) {
                getNotifyEvent().setValue(Unit.INSTANCE);
            } else {
                EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", null, true, false, null, false, 58));
            }
        }
    }

    private final void observeInputUI() {
        IMUser value;
        LiveData liveDataLIZIZ;
        LiveData<Boolean> imPrivateChatMenuShowStatus;
        LiveData<Boolean> enterPriseMenuShowStatus;
        LiveData<C1718730uia> liveDataExposeState;
        LiveData liveDataLIZIZ2;
        MutableLiveData<IMUser> mutableLiveDataLJIIZILJ;
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (mutableLiveDataLJIIZILJ = userInfoServiceLogic.LJIIZILJ()) != null) {
            value = mutableLiveDataLJIIZILJ.getValue();
        } else {
            value = null;
        }
        if (ImEnterPriseGuestActionBarExp.LIZ()) {
            getEnterPriseDelegate().getClass();
            if (value != null && value.isEnterprise()) {
                getEnterPriseDelegate().LIZLLL = new ALambdaS865S0100000_34(this, 169);
                getEnterPriseDelegate().LJ = new ALambdaS865S0100000_34(this, 170);
                C1719930ukW enterPriseDelegate = getEnterPriseDelegate();
                LifecycleOwner owner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
                enterPriseDelegate.getClass();
                Intrinsics.checkNotNullParameter(owner, "owner");
                if (ImInputDrawerExp.LIZ(Integer.valueOf(enterPriseDelegate.LIZJ.getChatType()))) {
                    InputMenuApi inputMenuApi = enterPriseDelegate.LIZIZ;
                    if (inputMenuApi != null && (liveDataExposeState = inputMenuApi.exposeState()) != null && (liveDataLIZIZ2 = RipsLiveDataDslKt.LIZIZ(liveDataExposeState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogicEnterPriseDelegate$addInputObserver$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((C1718730uia) obj).a;
                        }
                    })) != null) {
                        liveDataLIZIZ2.observe(owner, new C514320JzX(new ALambdaS918S0100000_34(enterPriseDelegate, 42)));
                        return;
                    }
                    return;
                }
                InputApi inputApi = enterPriseDelegate.LIZ;
                if (inputApi != null && (enterPriseMenuShowStatus = inputApi.getEnterPriseMenuShowStatus()) != null) {
                    enterPriseMenuShowStatus.observe(owner, new C514320JzX(new ALambdaS918S0100000_34(enterPriseDelegate, 43)));
                }
                InputApi inputApi2 = enterPriseDelegate.LIZ;
                if (inputApi2 == null || (imPrivateChatMenuShowStatus = inputApi2.getImPrivateChatMenuShowStatus()) == null) {
                    return;
                }
                imPrivateChatMenuShowStatus.observe(owner, new C514320JzX(new ALambdaS918S0100000_34(enterPriseDelegate, 44)));
                return;
            }
        }
        if (ImInputDrawerExp.LIZ(Integer.valueOf(getSessionInfo().getChatType()))) {
            LiveData<C1718730uia> liveDataExposeState2 = getInputMenuApi().exposeState();
            if (liveDataExposeState2 == null || (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(liveDataExposeState2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.SingleActionBarLogic.observeInputUI.3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1718730uia) obj).a;
                }
            })) == null) {
                return;
            }
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514310JzW(new ALambdaS918S0100000_34(this, 65)));
            return;
        }
        getInputApi().getImPrivateChatMenuShowStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514310JzW(new ALambdaS918S0100000_34(this, 66)));
    }

    @Subscribe
    public final void onRefreshEvent(C403230Fkk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(getSessionInfo().getConversationId(), event.LIZIZ)) {
            return;
        }
        IMLog iMLog = IMLog.LIZ;
        ActionBarLogic.refresh$default(this, new C1720070ukk(true, false, false, 14), true, true, false, 8, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleActionBarLogic(InjectionAware injectionAware) {
        boolean zBooleanValue;
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.inputMenuApi$delegate = getInjectionAware().LJIIIZ(this, InputMenuApi.class, null);
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.singleChatBusinessServiceLogic$delegate = getInjectionAware().LJI(this, BaseChatBusinessServiceLogic.class, null);
        this.enterPriseDelegate$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 168));
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "showStrangerBar");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.showStrangerBar = zBooleanValue;
        this.strangerApi$delegate = getInjectionAware().LJI(this, SingleStrangerApiServiceLogic.class, null);
        this.strangerBarApi$delegate = getInjectionAware().LJI(this, StrangerBarApi.class, null);
        this.petAIServiceLogic$delegate = getInjectionAware().LJI(this, PetAIServiceLogic.class, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isNeedRefreshWhenGetNetUser(com.ss.android.ugc.aweme.im.service.model.IMUser r5, com.ss.android.ugc.aweme.im.service.model.IMUser r6) {
        /*
            r4 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r4.getSessionInfo()
            java.lang.String r0 = r0.getConversationId()
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            r3 = 0
            if (r0 == 0) goto L1a
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJIJI(r0)
            if (r0 == 0) goto L1a
            return r3
        L1a:
            r2 = 1
            if (r5 != 0) goto L1e
            return r2
        L1e:
            if (r6 == 0) goto L42
            boolean r0 = r6.isEnterprise()
            if (r0 != 0) goto L3b
            java.util.List r1 = r5.getRoleIds()
            if (r6 == 0) goto L37
            java.util.List r0 = r6.getRoleIds()
        L30:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L39
            return r2
        L37:
            r0 = 0
            goto L30
        L39:
            if (r6 == 0) goto L42
        L3b:
            boolean r0 = r6.isEnableWish()
            if (r0 != r2) goto L42
            return r2
        L42:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.SingleActionBarLogic.isNeedRefreshWhenGetNetUser(com.ss.android.ugc.aweme.im.service.model.IMUser, com.ss.android.ugc.aweme.im.service.model.IMUser):boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public void showActionBar(boolean z, String changeFrom, boolean z2) {
        LiveData<Boolean> strangerBarData;
        Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
        StrangerBarApi strangerBarApi = getStrangerBarApi();
        if (strangerBarApi != null && (strangerBarData = strangerBarApi.getStrangerBarData()) != null && Intrinsics.areEqual(strangerBarData.getValue(), Boolean.TRUE)) {
            setState(AFLambdaS392S0000000_34.get$arr$(21));
        } else {
            super.showActionBar(z, changeFrom, z2);
        }
    }
}

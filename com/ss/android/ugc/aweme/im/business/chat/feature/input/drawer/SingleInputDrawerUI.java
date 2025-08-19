package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer;

import X.C0K0A;
import X.C1716810ufU;
import X.C1718730uia;
import X.C1AK7;
import X.C779230Uak;
import X.InterfaceC1728110uxi;
import Y.AObjectS157S0100000_19;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.SingleStrangerApiServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerServiceApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleInputDrawerUI extends InputDrawerUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty disableInputActionApi$delegate;
    public final ReadOnlyProperty inputMenuAPi$delegate;
    public final ReadOnlyProperty mStrangerServiceApi$delegate;
    public final ReadOnlyProperty recommendQuestionApi$delegate;
    public final ReadOnlyProperty strangerBarApi$delegate;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final InputMenuApi getInputMenuAPi() {
        return (InputMenuApi) this.inputMenuAPi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final StrangerServiceApi getMStrangerServiceApi() {
        return (StrangerServiceApi) this.mStrangerServiceApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final RecommendQuestionApi getRecommendQuestionApi() {
        return (RecommendQuestionApi) this.recommendQuestionApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final StrangerBarApi getStrangerBarApi() {
        return (StrangerBarApi) this.strangerBarApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final SingleUserInfoServiceLogic getUserInfoServiceLogic() {
        return (SingleUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final DisableInputActionApi getDisableInputActionApi() {
        return (DisableInputActionApi) this.disableInputActionApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI
    public void handleDraftOnDestroy() {
        if (!getRecommendQuestionApi().hasContent()) {
            super.handleDraftOnDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI
    public void handleMsgSaveDraft() {
        if (getRecommendQuestionApi().hasContent()) {
            return;
        }
        super.handleMsgSaveDraft();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        listenMenu();
        listenStrangeState();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI
    public void bindRelatedWidget() {
        super.bindRelatedWidget();
        RecommendQuestionWidgetUI recommendQuestionWidgetUI = new RecommendQuestionWidgetUI(getRipsContext());
        linkToParent(recommendQuestionWidgetUI);
        getRipsContext().bindInternal(recommendQuestionWidgetUI, R.id.vmf, RecommendQuestionWidgetUI.class, RecommendQuestionWidgetLogic.class, C1716810ufU.class);
    }

    private final void listenMenu() {
        LiveData<C1718730uia> liveDataExposeState = getInputMenuAPi().exposeState();
        if (liveDataExposeState != null) {
            liveDataExposeState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0A(new ALambdaS918S0100000_34(this, 271)));
        }
    }

    private final void listenMenuDataApi() {
        LiveData<ServiceComponentConf> liveDataMenuDataExpose = getInputMenuAPi().menuDataExpose();
        if (liveDataMenuDataExpose != null) {
            liveDataMenuDataExpose.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0A(new ALambdaS918S0100000_34(this, 272)));
        }
    }

    private final void listenRecommendEvent() {
        LiveData liveDataLIZIZ;
        LiveData<C1716810ufU> liveDataRecommendQuestionEvent = getRecommendQuestionApi().recommendQuestionEvent();
        if (liveDataRecommendQuestionEvent != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(liveDataRecommendQuestionEvent, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.SingleInputDrawerUI.listenRecommendEvent.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1716810ufU) obj).a;
            }
        })) != null) {
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0A(new ALambdaS918S0100000_34(this, 273)));
        }
    }

    private final void listenStrangeState() {
        LiveData<Boolean> strangerBarData;
        StrangerBarApi strangerBarApi = getStrangerBarApi();
        if (strangerBarApi != null && (strangerBarData = strangerBarApi.getStrangerBarData()) != null) {
            strangerBarData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0A(new ALambdaS918S0100000_34(this, 274)));
        }
    }

    private final void observeNewStrangerApi() {
        LiveData<Boolean> liveDataIsStrangerHideChannel;
        StrangerServiceApi mStrangerServiceApi = getMStrangerServiceApi();
        if (mStrangerServiceApi != null && (liveDataIsStrangerHideChannel = mStrangerServiceApi.isStrangerHideChannel()) != null) {
            liveDataIsStrangerHideChannel.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0A(new ALambdaS918S0100000_34(this, 275)));
        }
    }

    private final void observeOtherInfoResponse() {
        C1AK7<IMUser> c1ak7;
        SingleUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7 = userInfoServiceLogic.k) != null) {
            c1ak7.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS157S0100000_19(new ALambdaS918S0100000_34(this, 276), (Function1<? super Boolean, Unit>) 65));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI
    public boolean checkSelfShow() {
        LiveData<Boolean> strangerBarData;
        C1718730uia value;
        LiveData<C1718730uia> liveDataExposeState = getInputMenuAPi().exposeState();
        if (liveDataExposeState != null && (value = liveDataExposeState.getValue()) != null && Intrinsics.areEqual(value.a, Boolean.TRUE)) {
            return false;
        }
        StrangerBarApi strangerBarApi = getStrangerBarApi();
        if ((strangerBarApi != null && (strangerBarData = strangerBarApi.getStrangerBarData()) != null && Intrinsics.areEqual(strangerBarData.getValue(), Boolean.TRUE)) || !super.checkSelfShow()) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleInputDrawerUI.class, "inputMenuAPi", "getInputMenuAPi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/menu/InputMenuApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleInputDrawerUI.class, "strangerBarApi", "getStrangerBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/stranger/strangerbar/StrangerBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleInputDrawerUI.class, "mStrangerServiceApi", "getMStrangerServiceApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/stranger/StrangerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleInputDrawerUI.class, "recommendQuestionApi", "getRecommendQuestionApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/b2c/recommendquestion/RecommendQuestionApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SingleInputDrawerUI.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/SingleUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SingleInputDrawerUI.class, "disableInputActionApi", "getDisableInputActionApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/DisableInputActionApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        listenMenuDataApi();
        listenRecommendEvent();
        observeNewStrangerApi();
        observeOtherInfoResponse();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI
    public void onRoomStateChanged(ChatRoomState chatroomState) {
        int i;
        DisableInputActionApi disableInputActionApi;
        LiveData<Boolean> liveDataExposeState;
        Intrinsics.checkNotNullParameter(chatroomState, "chatroomState");
        int i2 = 8;
        if (C779230Uak.LIZ[chatroomState.ordinal()] == 1) {
            i = 0;
        } else {
            getRefMsgApi().clear(true);
            getEditingMsgApi().clear(false);
            getRecommendQuestionApi().clear(true);
            i = 8;
        }
        if (!ABIMDisableActionExp.LIZ() || (disableInputActionApi = getDisableInputActionApi()) == null || (liveDataExposeState = disableInputActionApi.exposeState()) == null || !Intrinsics.areEqual(liveDataExposeState.getValue(), Boolean.TRUE)) {
            i2 = i;
        }
        getMyView().setVisibility(i2);
        ChatBottomApi chatBottomApi = getChatBottomApi();
        if (chatBottomApi != null) {
            chatBottomApi.changeRefContainerVisibility(i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleInputDrawerUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, null, displayTiming);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.inputMenuAPi$delegate = getInjectionAware().LJIIIZ(this, InputMenuApi.class, null);
        this.strangerBarApi$delegate = getInjectionAware().LJI(this, StrangerBarApi.class, null);
        this.mStrangerServiceApi$delegate = getInjectionAware().LJI(this, SingleStrangerApiServiceLogic.class, null);
        this.recommendQuestionApi$delegate = getInjectionAware().LJIIIZ(this, RecommendQuestionApi.class, null);
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, SingleUserInfoServiceLogic.class, null);
        this.disableInputActionApi$delegate = getInjectionAware().LJI(this, DisableInputActionApi.class, null);
    }
}

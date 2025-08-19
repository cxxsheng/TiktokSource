package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion;

import X.C1319604zH;
import X.C1710470uVG;
import X.C1716810ufU;
import X.C1716820ufV;
import X.C1716940ufh;
import X.C1717500ugb;
import X.C1718790uig;
import X.C1722330uoO;
import X.C1865790yXm;
import X.C568870MCs;
import X.InterfaceC1716930ufg;
import X.InterfaceC1728110uxi;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class RecommendQuestionWidgetUI extends NestedRipsUI<RecommendQuestionWidgetLogic, C1716810ufU> implements RecommendQuestionApi, InterfaceC1716930ufg {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatBottomApi$delegate;
    public final ReadOnlyProperty chatListApi$delegate;
    public ImageView closeIv;
    public final DraftServiceManager draftApi;
    public final ReadOnlyProperty drawerApi$delegate;
    public DmtTextView hintTv;
    public final int panelType;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty singleServiceCombineLogic$delegate;
    public DmtTextView titleTv;

    @Override // X.InterfaceC1716930ufg
    public ExternalRefInfo getExternalRef() {
        return null;
    }

    @Override // X.InterfaceC1716930ufg
    public Message getRefMsg() {
        return null;
    }

    @Override // X.InterfaceC1716930ufg
    public boolean onMsgAwemeStatusChange(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public boolean onMsgCracking(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public boolean onMsgDeleted(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public boolean onMsgEdited(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public boolean onMsgHidden(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public boolean onMsgReCalled(Message message) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1716930ufg
    public void updateByCurMsg() {
    }

    public final int getPanelType() {
        return this.panelType;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
    }

    @Override // X.InterfaceC1716930ufg
    public View getContainerView() {
        return getRootView();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "see ripsUI")
    public C1716810ufU initialState() {
        return new C1716810ufU(null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1716810ufU provideInitialState() {
        return new C1716810ufU(null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionApi
    public LiveData<C1716810ufU> recommendQuestionEvent() {
        return getUiState();
    }

    private final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ChatBottomApi getChatBottomApi() {
        return (ChatBottomApi) this.chatBottomApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // X.InterfaceC1716930ufg
    public View getDividerLine() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.line);
    }

    public final ISingleServiceCombineLogic getSingleServiceCombineLogic() {
        return (ISingleServiceCombineLogic) this.singleServiceCombineLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ) {
            return R.layout.__res_0x7f0d1b32;
        }
        return R.layout.__res_0x7f0d1b31;
    }

    @Override // X.InterfaceC1716930ufg
    public void hideNow() {
        if (!getViewInstalled()) {
            return;
        }
        View myView = getMyView();
        if (myView != null) {
            myView.setVisibility(8);
        }
        ChatBottomApi chatBottomApi = getChatBottomApi();
        if (chatBottomApi != null) {
            chatBottomApi.changeBgByRef(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionApi, X.InterfaceC1716930ufg
    public boolean hasContent() {
        DmtTextView dmtTextView;
        CharSequence text;
        if (!getViewInstalled() || getMyView().getVisibility() != 0 || (dmtTextView = this.hintTv) == null || (text = dmtTextView.getText()) == null || text.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1716930ufg
    public void panelClear() {
        this.sessionInfo.setRecommendQuestion(null);
        if (!getViewInstalled()) {
            return;
        }
        View myView = getMyView();
        if (myView != null) {
            myView.setVisibility(8);
        }
        DmtTextView dmtTextView = this.hintTv;
        if (dmtTextView != null) {
            dmtTextView.setText("");
        }
        clearInternal();
    }

    @Override // X.InterfaceC1716930ufg
    public void showNow() {
        ISingleServiceCombineLogic singleServiceCombineLogic;
        if (this.sessionInfo.getRecommendQuestion() != null) {
            boolean z = C1716820ufV.LIZ;
            if (C1716820ufV.LIZ && (singleServiceCombineLogic = getSingleServiceCombineLogic()) != null && singleServiceCombineLogic.isInputMenuShow()) {
                return;
            }
            C1718790uig.LIZ(this, new ALambdaS865S0100000_34(this, 184));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecommendQuestionWidgetUI.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecommendQuestionWidgetUI.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecommendQuestionWidgetUI.class, "chatBottomApi", "getChatBottomApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/ChatBottomApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecommendQuestionWidgetUI.class, "singleServiceCombineLogic", "getSingleServiceCombineLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/ISingleServiceCombineLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    private final void clearInternal() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        C1716940ufh c1716940ufh = InputUI.Companion;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        c1716940ufh.getClass();
        int iLIZIZ = C1716940ufh.LIZIZ(context, true);
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ABIMExperienceOptPart1.LJII();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.BGInput);
        }
        updateInputBg(iLIZIZ, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        ChatBottomApi chatBottomApi = getChatBottomApi();
        if (chatBottomApi != null) {
            chatBottomApi.changeBgByRef(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        LiveData liveDataLIZIZ;
        MutableLiveData mutableLiveData;
        super.onAttach();
        DraftServiceManager draftServiceManager = this.draftApi;
        if (draftServiceManager != null && (mutableLiveData = draftServiceManager.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1319604zH(new ALambdaS918S0100000_34(this, 137)));
        }
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionWidgetUI.onAttach.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        })) != null) {
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1319604zH(new ALambdaS918S0100000_34(this, 138)));
        }
        getChatListApi().getMessageOperation().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1319604zH(new ALambdaS918S0100000_34(this, 139)));
    }

    public void enlargeCloseIv(View view) {
        C1710470uVG.LIZ(view);
    }

    @Override // X.InterfaceC1716930ufg
    public void bindView(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        C1718790uig.LIZ(this, new ALambdaS559S0200000_34(any, this, 9));
    }

    @Override // X.InterfaceC1716930ufg
    public void onActivateStatusChange(boolean z) {
        if (getMyView().getVisibility() == 8) {
            return;
        }
        C1865790yXm.LJIILJJIL();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionApi
    public void clear(boolean z) {
        if (z) {
            getDrawerApi().clearInputMayHint(null);
        }
        if (!getViewInstalled()) {
            this.sessionInfo.setRecommendQuestion(null);
            getLogic().setState(AFLambdaS392S0000000_34.get$arr$(35));
            clearInternal();
        } else {
            panelClear();
            getLogic().setState(AFLambdaS392S0000000_34.get$arr$(36));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendQuestionWidgetUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.panelType = 3;
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.draftApi = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        this.chatListApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatBottomApi$delegate = getInjectionAware().LJI(this, ChatBottomApi.class, null);
        this.singleServiceCombineLogic$delegate = getInjectionAware().LJI(this, ISingleServiceCombineLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        View dividerLine;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.iv_close);
        this.closeIv = imageView;
        enlargeCloseIv(imageView);
        this.titleTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._249_res_0x7f0abcf5);
        this.hintTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.tv_hint);
        ImageView imageView2 = this.closeIv;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 2366));
        }
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ && this.sessionInfo.isConsultChat() && (dividerLine = getDividerLine()) != null) {
            dividerLine.setVisibility(8);
        }
    }

    public final void updateInputBg(int i, int i2) {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            getDrawerApi().setInputDrawerBGColor(i);
        } else {
            getDrawerApi().setInputDrawerBGColor(i2);
        }
    }
}

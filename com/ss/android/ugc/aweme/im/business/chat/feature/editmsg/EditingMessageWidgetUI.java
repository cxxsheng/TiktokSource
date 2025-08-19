package com.ss.android.ugc.aweme.im.business.chat.feature.editmsg;

import X.C1710440uVD;
import X.C1710460uVF;
import X.C1715320ud5;
import X.C1716740ufN;
import X.C1716820ufV;
import X.C1716840ufX;
import X.C1716940ufh;
import X.C1717500ugb;
import X.C1718790uig;
import X.C1722330uoO;
import X.C514560Jzv;
import X.C568870MCs;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS32S0310000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class EditingMessageWidgetUI extends NestedRipsUI<EditingMessageWidgetLogic, C1716840ufX> implements EditingMsgApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatBottomApi$delegate;
    public final ReadOnlyProperty chatListApi$delegate;
    public final DraftServiceManager draftApi;
    public final ReadOnlyProperty drawerApi$delegate;
    public C1710440uVD editingMsgPanel;
    public final int panelType;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty singleServiceCombineLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int getPanelType() {
        return this.panelType;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi
    public LiveData<C1716840ufX> editingMsgEvent() {
        return getUiState();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1716840ufX initialState() {
        return new C1716840ufX(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1716840ufX provideInitialState() {
        return new C1716840ufX(0);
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

    public final ISingleServiceCombineLogic getSingleServiceCombineLogic() {
        return (ISingleServiceCombineLogic) this.singleServiceCombineLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ) {
            return R.layout.__res_0x7f0d1b32;
        }
        return R.layout.__res_0x7f0d1aa0;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi
    public boolean isEditing() {
        C1716840ufX c1716840ufX = (C1716840ufX) getUiState().getValue();
        if (c1716840ufX != null && c1716840ufX.a != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        MutableLiveData mutableLiveData;
        super.onCreate();
        DraftServiceManager draftServiceManager = this.draftApi;
        if (draftServiceManager != null && (mutableLiveData = draftServiceManager.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514560Jzv(new ALambdaS918S0100000_34(this, 194)));
        }
    }

    public final void updateEditingInputBg() {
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
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditingMessageWidgetUI.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditingMessageWidgetUI.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditingMessageWidgetUI.class, "chatBottomApi", "getChatBottomApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/ChatBottomApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditingMessageWidgetUI.class, "singleServiceCombineLogic", "getSingleServiceCombineLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/ISingleServiceCombineLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void clearInternal() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.editingMsgPanel = null;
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

    public final void ensureMsgPanelInit() {
        C1710440uVD c1710440uVD;
        View dividerLine;
        if (this.editingMsgPanel == null) {
            this.editingMsgPanel = C1710460uVF.LIZ(getMyView(), this.sessionInfo, new ALambdaS865S0100000_34(this, 231), new ALambdaS865S0100000_34(this, 232), new ALambdaS918S0100000_34(this, BuildConfig.VERSION_CODE));
            boolean z = C568870MCs.LIZ;
            if (C568870MCs.LIZ && this.sessionInfo.isConsultChat() && (c1710440uVD = this.editingMsgPanel) != null && (dividerLine = c1710440uVD.getDividerLine()) != null) {
                dividerLine.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        LiveData liveDataLIZIZ;
        super.onAttach();
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMessageWidgetUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        })) != null) {
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514560Jzv(new ALambdaS918S0100000_34(this, 191)));
        }
        getChatListApi().getMessageOperation().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514560Jzv(new ALambdaS918S0100000_34(this, 192)));
        getChatListApi().getMessageChanged().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514560Jzv(new ALambdaS918S0100000_34(this, 193)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        IMLog2.LJIIJ(IMModuleTag.EditingMessageWidgetUI, "onViewCreated", null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi
    public void clear(boolean z) {
        C1710440uVD c1710440uVD;
        getLogic().setState(AFLambdaS392S0000000_34.get$arr$(49));
        if (getViewInstalled() && (c1710440uVD = this.editingMsgPanel) != null) {
            c1710440uVD.panelClear();
        } else {
            clearInternal();
        }
        if (z) {
            getDrawerApi().clearInputMayHint(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditingMessageWidgetUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.panelType = 2;
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.draftApi = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        this.chatListApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatBottomApi$delegate = getInjectionAware().LJI(this, ChatBottomApi.class, null);
        this.singleServiceCombineLogic$delegate = getInjectionAware().LJI(this, ISingleServiceCombineLogic.class, null);
    }

    private final void updateInputBg(int i, int i2) {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            getDrawerApi().setInputDrawerBGColor(i);
        } else {
            getDrawerApi().setInputDrawerBGColor(i2);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    public final void initEditMsgDraft(C1716740ufN c1716740ufN, Message message) {
        ISingleServiceCombineLogic singleServiceCombineLogic;
        if (c1716740ufN == null || message == null) {
            return;
        }
        if (C1716820ufV.LIZ && (singleServiceCombineLogic = getSingleServiceCombineLogic()) != null && singleServiceCombineLogic.isInputMenuShow()) {
            return;
        }
        getLogic().setState(new ALambdaS507S0200000_34(message, C1715320ud5.LIZ(message), 28));
        ThreadExtensionKt.postOnUiThread(new ALambdaS559S0200000_34(this, message, 17));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi
    public void startEditMsg(Message message, boolean z, C1716740ufN c1716740ufN) {
        ISingleServiceCombineLogic singleServiceCombineLogic;
        if (message == null) {
            return;
        }
        if (C1716820ufV.LIZ && (singleServiceCombineLogic = getSingleServiceCombineLogic()) != null && singleServiceCombineLogic.isInputMenuShow()) {
            return;
        }
        getLogic().setState(new ALambdaS32S0310000_34(message, C1715320ud5.LIZ(message), c1716740ufN, z, 0));
        C1718790uig.LIZ(this, new ALambdaS559S0200000_34(this, message, 18));
    }
}

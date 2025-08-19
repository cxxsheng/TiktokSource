package com.ss.android.ugc.aweme.im.business.chat.feature.refmsg;

import X.C0K0Y;
import X.C1716820ufV;
import X.C1716850ufY;
import X.C1716940ufh;
import X.C1716960ufj;
import X.C1716990ufm;
import X.C1717500ugb;
import X.C1718790uig;
import X.C1719990ukc;
import X.C1722330uoO;
import X.C1731680v3T;
import X.C568870MCs;
import X.C576640Mcl;
import X.C576700Mcr;
import X.InterfaceC1728110uxi;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgPart3;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS62S1300000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class RefMessageWidgetUI extends NestedRipsUI<RefMessageWidgetLogic, C1716850ufY> implements RefMsgApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatBottomApi$delegate;
    public final ReadOnlyProperty chatListApi$delegate;
    public final DraftServiceManager draftApi;
    public final ReadOnlyProperty drawerApi$delegate;
    public final int panelType;
    public C1716960ufj refMsgPanel;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty singChatAtApi$delegate;
    public final ReadOnlyProperty singleServiceCombineLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int getPanelType() {
        return this.panelType;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "see ripsUI")
    public C1716850ufY initialState() {
        return new C1716850ufY(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1716850ufY provideInitialState() {
        return new C1716850ufY(0);
    }

    @Override // com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi
    public LiveData<C1716850ufY> refMsgEvent() {
        return getUiState();
    }

    private final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ISingleChatAtApi getSingChatAtApi() {
        return (ISingleChatAtApi) this.singChatAtApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi
    public Map<String, String> fillMsgLocalExt() {
        C1716960ufj c1716960ufj = this.refMsgPanel;
        if (c1716960ufj != null) {
            return c1716960ufj.LIZLLL();
        }
        return null;
    }

    public final ChatBottomApi getChatBottomApi() {
        return (ChatBottomApi) this.chatBottomApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final ISingleServiceCombineLogic getSingleServiceCombineLogic() {
        return (ISingleServiceCombineLogic) this.singleServiceCombineLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi
    public boolean hasRefMsg() {
        C1716960ufj c1716960ufj = this.refMsgPanel;
        if (c1716960ufj == null || !c1716960ufj.hasContent()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ) {
            return R.layout.__res_0x7f0d1b32;
        }
        return R.layout.__res_0x7f0d1b31;
    }

    @Override // com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi
    public void onMsgSend() {
        Message message;
        C1716960ufj c1716960ufj = this.refMsgPanel;
        if (c1716960ufj != null && (message = c1716960ufj.j) != null) {
            C1731680v3T.LIZ(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        C1716960ufj c1716960ufj = this.refMsgPanel;
        if (c1716960ufj != null) {
            c1716960ufj.updateByCurMsg();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi
    public List<Attachment> fillAttachment() {
        Message message;
        C1716960ufj c1716960ufj = this.refMsgPanel;
        if (c1716960ufj == null || (message = c1716960ufj.j) == null) {
            return null;
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof StoryVideoContent) && !(baseContentLIZ instanceof StoryPictureContent)) {
            return null;
        }
        return message.getAttachments();
    }

    @Override // com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi
    public void tryClearRefMsg() {
        String string;
        Editable editText = getDrawerApi().getEditText();
        if (editText != null) {
            string = editText.toString();
        } else {
            string = null;
        }
        if (string == null || string.length() == 0) {
            onMsgSend();
            clear(false);
        }
    }

    private final void observeAwemeStatusChange() {
        LiveData<Message> liveDataAwemeStatusPreloadLiveData;
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ && (liveDataAwemeStatusPreloadLiveData = getChatListApi().awemeStatusPreloadLiveData()) != null) {
            liveDataAwemeStatusPreloadLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0Y(new ALambdaS918S0100000_34(this, 415)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        MutableLiveData mutableLiveData;
        super.onCreate();
        DraftServiceManager draftServiceManager = this.draftApi;
        if (draftServiceManager != null && (mutableLiveData = draftServiceManager.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0Y(new ALambdaS918S0100000_34(this, 419)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RefMessageWidgetUI.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RefMessageWidgetUI.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RefMessageWidgetUI.class, "chatBottomApi", "getChatBottomApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/ChatBottomApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RefMessageWidgetUI.class, "singleServiceCombineLogic", "getSingleServiceCombineLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/ISingleServiceCombineLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RefMessageWidgetUI.class, "singChatAtApi", "getSingChatAtApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/at/ISingleChatAtApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void clearInternal() {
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

    public final void initRefMsgPanelIfNeed() {
        C1716960ufj c1716960ufj;
        View view;
        if (this.refMsgPanel == null) {
            this.refMsgPanel = C1716990ufm.LIZIZ(getMyView(), this.sessionInfo.isGroupChat(), new ALambdaS865S0100000_34(this, 331), new ALambdaS865S0100000_34(this, 332), new ALambdaS918S0100000_34(this, 414));
            boolean z = C568870MCs.LIZ;
            if (C568870MCs.LIZ && this.sessionInfo.isConsultChat() && (c1716960ufj = this.refMsgPanel) != null && (view = c1716960ufj.b) != null) {
                view.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        LiveData liveDataLIZIZ;
        super.onAttach();
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        })) != null) {
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0Y(new ALambdaS918S0100000_34(this, 416)));
        }
        getChatListApi().getMessageOperation().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0Y(new ALambdaS918S0100000_34(this, 417)));
        getChatListApi().getMessageChanged().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0Y(new ALambdaS918S0100000_34(this, 418)));
        observeAwemeStatusChange();
    }

    public final void updateRefInputBg() {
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
            chatBottomApi.changeBgByRef(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi
    public ReferenceInfo generateRefMsgInfo(int... extraType) {
        MsgRefInfoWrapper msgRefInfoWrapperLJ;
        Intrinsics.checkNotNullParameter(extraType, "extraType");
        C1716960ufj c1716960ufj = this.refMsgPanel;
        if (c1716960ufj != null && (msgRefInfoWrapperLJ = c1716960ufj.LJ(Arrays.copyOf(extraType, extraType.length))) != null) {
            return msgRefInfoWrapperLJ.extractMsgRef();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        IMLog2.LJIIJ(IMModuleTag.RefMessageWidgetUI, "onViewCreated", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefMessageWidgetUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.panelType = 1;
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.draftApi = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        this.chatListApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatBottomApi$delegate = getInjectionAware().LJI(this, ChatBottomApi.class, null);
        this.singleServiceCombineLogic$delegate = getInjectionAware().LJI(this, ISingleServiceCombineLogic.class, null);
        this.singChatAtApi$delegate = getInjectionAware().LJI(this, ISingleChatAtApi.class, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    @Override // com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi
    public void clear(boolean z) {
        C1716960ufj c1716960ufj;
        getLogic().setState(AFLambdaS392S0000000_34.get$arr$(104));
        if (getViewInstalled() && (c1716960ufj = this.refMsgPanel) != null) {
            c1716960ufj.LIZJ();
        } else {
            ((RefMessageWidgetLogic) getLogic()).recordRefMsgId(-1L, null);
            clearInternal();
        }
        if (z) {
            getDrawerApi().clearInputMayHint(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi
    public void onReferenceMsg(Message message, String str) {
        IMModuleTag iMModuleTag = IMModuleTag.RefMessageWidgetUI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReferenceMsg(): enterFrom: ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        onReferenceMsg(message, "", null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void refMessageCome(Message message, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(message, "message");
        showRefMsgPanel(message, "refMessageCome");
        ((RefMessageWidgetLogic) getLogic()).recordRefMsgId(message.getMsgId(), map);
    }

    private final void showRefMsgPanel(Message message, String str) {
        IMModuleTag iMModuleTag = IMModuleTag.RefMessageWidgetUI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#showRefMsgPanel(),scene:");
        sb.append(str);
        sb.append("，time= ");
        sb.append(System.currentTimeMillis());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1718790uig.LIZ(this, new ALambdaS559S0200000_34(this, message, 31));
    }

    private final void updateInputBg(int i, int i2) {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            getDrawerApi().setInputDrawerBGColor(i);
        } else {
            getDrawerApi().setInputDrawerBGColor(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initRefDraft(X.C1716740ufN r9, com.bytedance.im.core.model.Message r10) {
        /*
            r8 = this;
            r2 = r10
            if (r2 != 0) goto L4
            return
        L4:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.ImVoiceEnterFirstTimeNotShowRefPanel.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r7 = 0
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi r0 = r8.getDrawerApi()
            androidx.lifecycle.LiveData r0 = r0.getExposureState()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r0.getValue()
            X.0ugb r0 = (X.C1717500ugb) r0
            if (r0 == 0) goto L5c
            int r1 = r0.LJ
            r0 = 5
            if (r1 != r0) goto L5c
            X.0Mcr r1 = X.C576700Mcr.LIZ
            int r0 = r2.getMsgType()
            r1.getClass()
            boolean r0 = X.C576700Mcr.LIZIZ(r0)
            if (r0 == 0) goto L5c
            r5 = 1
        L3a:
            com.ss.android.ugc.aweme.rips.BasicRipsLogic r1 = r8.getLogic()
            com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetLogic r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetLogic) r1
            if (r9 == 0) goto L5a
            java.lang.CharSequence r0 = r9.LIZ
            if (r0 == 0) goto L5a
            java.lang.String r3 = r0.toString()
        L4a:
            r4 = 0
            r6 = r4
            r1.onReferenceMsg(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.internal.ALambdaS559S0200000_34 r1 = new kotlin.jvm.internal.ALambdaS559S0200000_34
            r0 = 30
            r1.<init>(r8, r2, r0)
            com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt.postOnUiThread(r1)
            return
        L5a:
            r3 = 0
            goto L4a
        L5c:
            r5 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetUI.initRefDraft(X.0ufN, com.bytedance.im.core.model.Message):void");
    }

    private final void onReferencePetAIMsg(Message message, String str, Map<String, String> map, String str2) {
        Observable<IMMember> petAIMentionUser;
        ISingleChatAtApi singChatAtApi = getSingChatAtApi();
        if (singChatAtApi == null || (petAIMentionUser = singChatAtApi.getPetAIMentionUser(message, PetAIMsgAtUtil.LIZ(message, str2))) == null || petAIMentionUser.subscribe(new AConsumerS121S0100000_34(new ALambdaS62S1300000_34(this, (RefMessageWidgetUI) message, (Message) str, (String) map, (Map<String, String>) 3), 39), new AConsumerS121S0100000_34(new ALambdaS62S1300000_34(this, (RefMessageWidgetUI) message, (Message) str, (String) map, (Map<String, String>) 4), 39)) == null) {
            doRefMsg(message, str, map, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doRefMsg(com.bytedance.im.core.model.Message r9, java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember r12) {
        /*
            r8 = this;
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgPart3.LIZIZ()
            r2 = r9
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi r0 = r8.getDrawerApi()
            androidx.lifecycle.LiveData r0 = r0.getExposureState()
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r0.getValue()
            X.0ugb r0 = (X.C1717500ugb) r0
            if (r0 == 0) goto L4f
            int r1 = r0.LJ
            r0 = 5
            if (r1 != r0) goto L4f
            X.0Mcr r1 = X.C576700Mcr.LIZ
            int r0 = r2.getMsgType()
            r1.getClass()
            boolean r0 = X.C576700Mcr.LIZIZ(r0)
            if (r0 == 0) goto L4f
            r5 = 1
        L2e:
            r3 = r10
            if (r3 == 0) goto L3e
            int r0 = r3.length()
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi r0 = r8.getDrawerApi()
            r0.setInputText(r3)
        L3e:
            com.ss.android.ugc.aweme.rips.BasicRipsLogic r1 = r8.getLogic()
            com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetLogic r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetLogic) r1
            r7 = r5 ^ 1
            r6 = r12
            r4 = r11
            r1.onReferenceMsg(r2, r3, r4, r5, r6, r7)
            r8.refMessageCome(r2, r4)
            return
        L4f:
            r5 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetUI.doRefMsg(com.bytedance.im.core.model.Message, java.lang.String, java.util.Map, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi
    public void onReferenceMsg(Message message, String defaultInput, Map<String, String> map, String str) {
        LiveData<C1717500ugb> exposureState;
        C1717500ugb value;
        ISingleServiceCombineLogic singleServiceCombineLogic;
        Intrinsics.checkNotNullParameter(defaultInput, "defaultInput");
        if (message == null) {
            return;
        }
        if (C1716820ufV.LIZ && (singleServiceCombineLogic = getSingleServiceCombineLogic()) != null && singleServiceCombineLogic.isInputMenuShow()) {
            return;
        }
        if (ShareMergeMsgPart3.LIZIZ() && (exposureState = getDrawerApi().getExposureState()) != null && (value = exposureState.getValue()) != null && value.LJ == 5) {
            C576700Mcr c576700Mcr = C576700Mcr.LIZ;
            int msgType = message.getMsgType();
            c576700Mcr.getClass();
            C576700Mcr.LIZIZ(msgType);
        }
        if (C1719990ukc.LIZIZ.LIZIZ().LIZ(message)) {
            onReferencePetAIMsg(message, defaultInput, map, str);
            return;
        }
        IMMember iMMember = null;
        if (this.sessionInfo.isGroupChat()) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            String conversationId = this.sessionInfo.getConversationId();
            long sender = message.getSender();
            message.getSecSender();
            IMMember iMMemberLJI = GroupMemberManager.LJI(sender, conversationId, "onReferenceMsg");
            if (iMMemberLJI != null) {
                IMUser.Companion companion = IMUser.Companion;
                String uidS = iMMemberLJI.getUidS();
                companion.getClass();
                if (true ^ IMUser.Companion.LIZJ(uidS)) {
                    iMMember = iMMemberLJI;
                }
            }
        }
        doRefMsg(message, defaultInput, map, iMMember);
    }
}

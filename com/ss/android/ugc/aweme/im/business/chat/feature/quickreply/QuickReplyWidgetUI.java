package com.ss.android.ugc.aweme.im.business.chat.feature.quickreply;

import X.C0K0X;
import X.C1716940ufh;
import X.C1716990ufm;
import X.C1717030ufq;
import X.C1717040ufr;
import X.C1717080ufv;
import X.C1717500ugb;
import X.C1718790uig;
import X.C1722330uoO;
import X.C568870MCs;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMateApplyMessageReply;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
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
public final class QuickReplyWidgetUI extends NestedRipsUI<QuickReplyWidgetLogic, C1717040ufr> implements QuickReplyApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatBottomApi$delegate;
    public final ReadOnlyProperty chatListApi$delegate;
    public final DraftServiceManager draftApi;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty editingMsgApi$delegate;
    public C1717030ufq externalRefPanel;
    public final int panelType;
    public final ReadOnlyProperty refMsgApi$delegate;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty singleServiceCombineLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int getPanelType() {
        return this.panelType;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi
    public LiveData<C1717040ufr> exposeState() {
        return getUiState();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "see ripsUI")
    public C1717040ufr initialState() {
        return new C1717040ufr(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1717040ufr provideInitialState() {
        return new C1717040ufr(0);
    }

    private final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final EditingMsgApi getEditingMsgApi() {
        return (EditingMsgApi) this.editingMsgApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final RefMsgApi getRefMsgApi() {
        return (RefMsgApi) this.refMsgApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ChatBottomApi getChatBottomApi() {
        return (ChatBottomApi) this.chatBottomApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final ISingleServiceCombineLogic getSingleServiceCombineLogic() {
        return (ISingleServiceCombineLogic) this.singleServiceCombineLogic$delegate.getValue(this, $$delegatedProperties[5]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi
    public boolean hasContent() {
        C1717030ufq c1717030ufq = this.externalRefPanel;
        if (c1717030ufq == null || !c1717030ufq.hasContent()) {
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
        return R.layout.__res_0x7f0d1b2d;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi
    public ExternalRefInfo generateExternalRefInfo() {
        ExternalRefInfo externalRefInfo;
        C1717030ufq c1717030ufq = this.externalRefPanel;
        if (c1717030ufq == null || (externalRefInfo = c1717030ufq.j) == null) {
            return null;
        }
        MsgRefInfoWrapper.Companion.getClass();
        MsgRefInfoWrapper msgRefInfoWrapperLIZLLL = C1717080ufv.LIZLLL(externalRefInfo);
        if (msgRefInfoWrapperLIZLLL == null) {
            return null;
        }
        return msgRefInfoWrapperLIZLLL.extractExternalRef();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi
    public void tryClearQuickReply() {
        String string;
        Editable editText = getDrawerApi().getEditText();
        if (editText != null) {
            string = editText.toString();
        } else {
            string = null;
        }
        if (string == null || string.length() == 0) {
            clear(false);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(QuickReplyWidgetUI.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(QuickReplyWidgetUI.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(QuickReplyWidgetUI.class, "editingMsgApi", "getEditingMsgApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(QuickReplyWidgetUI.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(QuickReplyWidgetUI.class, "chatBottomApi", "getChatBottomApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/ChatBottomApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(QuickReplyWidgetUI.class, "singleServiceCombineLogic", "getSingleServiceCombineLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/ISingleServiceCombineLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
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

    public final void initPanelIfNeed() {
        C1717030ufq c1717030ufq;
        View view;
        if (this.externalRefPanel == null) {
            this.externalRefPanel = C1716990ufm.LIZ(getMyView(), this.sessionInfo, new ALambdaS865S0100000_34(this, 327), new ALambdaS865S0100000_34(this, 328), new ALambdaS918S0100000_34(this, 411));
            boolean z = C568870MCs.LIZ;
            if (C568870MCs.LIZ && this.sessionInfo.isConsultChat() && (c1717030ufq = this.externalRefPanel) != null && (view = c1717030ufq.b) != null) {
                view.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        LiveData liveDataLIZIZ;
        super.onAttach();
        HalfFastReplyInfo halfFastReplyInfo = this.sessionInfo.getHalfFastReplyInfo();
        if (halfFastReplyInfo != null && ABMateApplyMessageReply.LIZ(halfFastReplyInfo)) {
            onQuickReplyCome(halfFastReplyInfo);
        }
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyWidgetUI.onAttach.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        })) != null) {
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0X(new ALambdaS918S0100000_34(this, 412)));
        }
        getChatListApi().getMessageOperation().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0X(new ALambdaS918S0100000_34(this, 413)));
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

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        IMLog2.LJIIJ(IMModuleTag.QuickReplyWidgetUI, "onViewCreated", null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi
    public void clear(boolean z) {
        C1717030ufq c1717030ufq;
        getLogic().setState(AFLambdaS392S0000000_34.get$arr$(103));
        if (getViewInstalled() && (c1717030ufq = this.externalRefPanel) != null) {
            c1717030ufq.LIZJ();
        } else {
            clearInternal();
        }
        if (z) {
            getDrawerApi().clearInputMayHint(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickReplyWidgetUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.panelType = 4;
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.refMsgApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.editingMsgApi$delegate = getInjectionAware().LJIIIZ(this, EditingMsgApi.class, null);
        this.draftApi = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        this.chatListApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatBottomApi$delegate = getInjectionAware().LJI(this, ChatBottomApi.class, null);
        this.singleServiceCombineLogic$delegate = getInjectionAware().LJI(this, ISingleServiceCombineLogic.class, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onQuickReplyCome(com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo r15) {
        /*
            r14 = this;
            r9 = r15
            if (r9 == 0) goto Lb9
            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r0 = r9.getExternalRef()
            if (r0 == 0) goto Lb9
            boolean r0 = X.C1716820ufV.LIZ
            r1 = 1
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.ISingleServiceCombineLogic r0 = r14.getSingleServiceCombineLogic()
            if (r0 == 0) goto L1b
            boolean r0 = r0.isInputMenuShow()
            if (r0 != r1) goto L1b
            return
        L1b:
            com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi r0 = r14.getEditingMsgApi()
            r0.clear(r1)
            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r2 = r9.getExternalRef()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r0 = ""
            r14.showPanel(r9, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgPart3.LIZIZ()
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi r0 = r14.getDrawerApi()
            androidx.lifecycle.LiveData r0 = r0.getExposureState()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r0.getValue()
            X.0ugb r0 = (X.C1717500ugb) r0
            if (r0 == 0) goto L61
            int r1 = r0.LJ
            r0 = 5
            if (r1 != r0) goto L61
            X.0Mcr r0 = X.C576700Mcr.LIZ
            r0.getClass()
            java.lang.String r0 = "externalRefInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r1 = r2.getContentType()
            r0 = 8000(0x1f40, float:1.121E-41)
            if (r1 == r0) goto Lb7
            r0 = 8001(0x1f41, float:1.1212E-41)
            if (r1 == r0) goto Lb7
        L61:
            r10 = 0
        L62:
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            com.ss.android.ugc.aweme.im.service.model.MentionData r1 = r9.getMentionData()
            if (r1 == 0) goto La9
            int r0 = r1.getType()
            if (r0 != 0) goto La9
            java.lang.String r0 = r1.getId()
            if (r0 == 0) goto La9
            int r0 = r0.length()
            if (r0 == 0) goto La9
            java.lang.String r2 = "input.content"
            java.lang.String r3 = r1.getId()
            r4 = 0
            java.lang.String r5 = r1.getText()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r14.sessionInfo
            java.lang.String r6 = r0.getConversationId()
            r8 = 32
            r7 = r4
            java.lang.String r0 = X.C579200Mgt.LIZJ(r2, r3, r4, r5, r6, r7, r8)
            if (r0 == 0) goto La9
            r11.element = r0
            java.lang.String r0 = r1.getId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r12.element = r0
        La9:
            com.ss.android.ugc.aweme.rips.BasicRipsLogic r0 = r14.getLogic()
            kotlin.jvm.internal.ALambdaS32S0310000_34 r8 = new kotlin.jvm.internal.ALambdaS32S0310000_34
            r13 = 1
            r8.<init>(r9, r10, r11, r12, r13)
            r0.setState(r8)
            return
        Lb7:
            r10 = 1
            goto L62
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyWidgetUI.onQuickReplyCome(com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo):void");
    }

    private final void showPanel(HalfFastReplyInfo halfFastReplyInfo, String str) {
        IMModuleTag iMModuleTag = IMModuleTag.QuickReplyWidgetUI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#showPanel(),scene:");
        sb.append(str);
        sb.append("，time= ");
        sb.append(System.currentTimeMillis());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1718790uig.LIZ(this, new ALambdaS559S0200000_34(this, halfFastReplyInfo, 29));
    }

    private final void updateInputBg(int i, int i2) {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            getDrawerApi().setInputDrawerBGColor(i);
        } else {
            getDrawerApi().setInputDrawerBGColor(i2);
        }
    }
}

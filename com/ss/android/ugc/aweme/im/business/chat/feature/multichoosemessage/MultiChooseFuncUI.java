package com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage;

import X.C1319704zI;
import X.C1709420uTZ;
import X.C1709430uTa;
import X.C1711390uWk;
import X.C1723450uqC;
import X.C20861016dR;
import X.C558270LoE;
import X.C558280LoF;
import X.InterfaceC1728110uxi;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS46S0200000_34;
import Y.ACallableS127S0200000_34;
import Y.AComparatorS66S0000000_12;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.IMRecoverMsgDeleteExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class MultiChooseFuncUI extends NestedRipsUI<MultiChooseFuncLogic, C1709420uTZ> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1709430uTa actionParam;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public View combineShareBtn;
    public View deleteBtn;
    public View funcContainer;
    public View funcGroup;
    public final ReadOnlyProperty listLogicApi$delegate;
    public DmtButton msgPublishBtn;
    public View reportBtn;
    public final SessionInfo sessionInfo;
    public DmtButton singleShareBtn;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1b09;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // 
    public C1709430uTa getActionParam() {
        return this.actionParam;
    }

    public final View getCombineShareBtn() {
        return this.combineShareBtn;
    }

    public final View getDeleteBtn() {
        return this.deleteBtn;
    }

    public final View getFuncContainer() {
        return this.funcContainer;
    }

    public final View getFuncGroup() {
        return this.funcGroup;
    }

    public final DmtButton getMsgPublishBtn() {
        return this.msgPublishBtn;
    }

    public final View getReportBtn() {
        return this.reportBtn;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final DmtButton getSingleShareBtn() {
        return this.singleShareBtn;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1709420uTZ initialState() {
        return new C1709420uTZ(0);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final void setupDeleteButton() {
        View view = this.deleteBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 623));
        }
    }

    private final void setupSingleShareButton() {
        DmtButton dmtButton = this.singleShareBtn;
        if (dmtButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, new ACListenerS26S0200000_13(dmtButton, this, 29));
        }
    }

    public final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public MultiChooseFuncLogic provideLogic() {
        return new MultiChooseFuncLogic(getInjectionAware(), getActionParam());
    }

    private final void initViews() {
        findViews();
        setupCombineShareButton();
        setupSingleShareButton();
        setupDeleteButton();
        setupReportButton();
        setupMsgPublishButton();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MultiChooseFuncUI.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MultiChooseFuncUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MultiChooseFuncUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    private final void setupCombineShareButton() {
        View view = this.combineShareBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS26S0200000_13(view, this, 27));
        }
        DmtButton dmtButton = this.singleShareBtn;
        if (dmtButton != null) {
            TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(dmtButton, (Drawable) null, ContextCompat.getDrawable(dmtButton.getContext(), R.drawable.im_ic_single_share_icon2), (Drawable) null, (Drawable) null);
        }
    }

    private final void setupReportButton() {
        Function1<SessionInfo, Boolean> function1;
        View view = this.reportBtn;
        if (view != null) {
            C1709430uTa actionParam = getActionParam();
            int i = 0;
            if (actionParam == null || (function1 = actionParam.d) == null || !function1.invoke(this.sessionInfo).booleanValue()) {
                i = 8;
            }
            view.setVisibility(i);
        }
        View view2 = this.reportBtn;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS26S0200000_13(view2, this, 28));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1709420uTZ) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(329)).observe(getLifecycleOwner(), new C1319704zI(new ALambdaS918S0100000_34(this, 372)));
    }

    private final void findViews() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        DmtButton dmtButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.rns);
        this.funcContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        DmtButton dmtButton2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, R.id.jop);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.funcGroup = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.funcContainer;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fsm);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.deleteBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.funcContainer;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qsl);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.combineShareBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view3 = this.funcContainer;
        if (view3 != null) {
            dmtButton = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yfm);
        } else {
            dmtButton = null;
        }
        this.singleShareBtn = dmtButton;
        View view4 = this.funcContainer;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.v2z);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.reportBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view5 = this.funcContainer;
        if (view5 != null) {
            dmtButton2 = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.rmi);
        }
        this.msgPublishBtn = dmtButton2;
    }

    public void setupMsgPublishButton() {
        Function1<SessionInfo, Boolean> function1;
        String formatEnterFrom;
        SingleSessionInfo singleSessionInfo;
        FormatChatInfo formatRoomInfo;
        int i;
        Function1<SessionInfo, Boolean> function12;
        DmtButton dmtButton;
        String strLJIILLIIL = IMMsgPublishConfigSetting.LIZJ().LJIILLIIL();
        if (strLJIILLIIL != null && strLJIILLIIL.length() > 0 && (dmtButton = this.msgPublishBtn) != null) {
            dmtButton.setText(strLJIILLIIL);
        }
        DmtButton dmtButton2 = this.msgPublishBtn;
        if (dmtButton2 != null) {
            C1709430uTa actionParam = getActionParam();
            if (actionParam != null && (function12 = actionParam.f) != null && function12.invoke(this.sessionInfo).booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            dmtButton2.setVisibility(i);
        }
        C1709430uTa actionParam2 = getActionParam();
        if (actionParam2 != null && (function1 = actionParam2.f) != null && function1.invoke(this.sessionInfo).booleanValue() && this.sessionInfo.isFormatChat()) {
            SessionInfo sessionInfo = this.sessionInfo;
            if (!(sessionInfo instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfo) == null || (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) == null || (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) == null) {
                formatEnterFrom = "chat";
            }
            new C1711390uWk(sessionInfo, "show", formatEnterFrom, "bottom_tool_bar").report();
        }
        DmtButton dmtButton3 = this.msgPublishBtn;
        if (dmtButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton3, new ACListenerS46S0200000_34(dmtButton3, this, 4));
        }
    }

    public final void setCombineShareBtn(View view) {
        this.combineShareBtn = view;
    }

    public final void setDeleteBtn(View view) {
        this.deleteBtn = view;
    }

    public final void setFuncContainer(View view) {
        this.funcContainer = view;
    }

    public final void setFuncGroup(View view) {
        this.funcGroup = view;
    }

    public final void setMsgPublishBtn(DmtButton dmtButton) {
        this.msgPublishBtn = dmtButton;
    }

    public final void setReportBtn(View view) {
        this.reportBtn = view;
    }

    public final void setSingleShareBtn(DmtButton dmtButton) {
        this.singleShareBtn = dmtButton;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiChooseFuncUI(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    public final void setBg(boolean z) {
        int i;
        if (z) {
            if (this.sessionInfo.getFromHalfScreen()) {
                i = R.color.BGPrimary;
            } else {
                i = R.color.__res_0x7f060eb0;
            }
            View view = this.funcContainer;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMyView().getContext(), i));
                return;
            }
            return;
        }
        View view2 = this.funcContainer;
        if (view2 == null) {
            return;
        }
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMyView().getContext(), R.color.transparent));
    }

    public final void handleDeleteClick(View view) {
        final List listEmptyList;
        Message message;
        String str;
        Set<Message> value = getListLogicApi().getSelectedData().getValue();
        if (value == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(value)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (IMRecoverMsgDeleteExp.LIZ()) {
            message = (Message) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sortedWith(listEmptyList, new AComparatorS66S0000000_12(4)));
        } else {
            message = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (this.sessionInfo.getLoadingByHalfScreen()) {
            str = "chat_half";
        } else {
            str = "chat";
        }
        reportMultiSelectPageClickEvent$default(this, str, "delete", false, conversationLJII, null, 16, null);
        C20861016dR.LIZLLL(view.getContext(), 1, true, new Runnable() { // from class: X.0uPJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                List<Message> list = listEmptyList;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : list) {
                    String conversationId = ((Message) obj).getConversationId();
                    Object arrayList = linkedHashMap.get(conversationId);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(conversationId, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
                Set setKeySet = linkedHashMap.keySet();
                MultiChooseFuncUI multiChooseFuncUI = this;
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    List listEmptyList2 = (List) linkedHashMap.get(it.next());
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (!listEmptyList2.isEmpty()) {
                        Message message2 = (Message) CollectionsKt___CollectionsKt.first(listEmptyList2);
                        String conversationId2 = message2.getConversationId();
                        if (conversationId2 == null) {
                            conversationId2 = "";
                        }
                        if (message2.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                            str2 = "group";
                        } else {
                            str2 = "private";
                        }
                        int size = listEmptyList2.size();
                        HashMap map = new HashMap();
                        map.put("conversation_id", conversationId2);
                        map.put("chat_type", str2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(size);
                        sb.append("");
                        map.put("message_cnt", StringBuilderCache.release(sb));
                        C1866710yZG.LJFF("multi_delete_message", map);
                        if (listEmptyList2.size() > 0) {
                            C1745320vPT.LIZ().getClass();
                            C20433614qh.LJIIZILJ().r2(null, listEmptyList2, false);
                        }
                        ImTask.callInBackground("MultiChooseFuncUI_initViews", new ACallableS127S0200000_34(listEmptyList2, multiChooseFuncUI, 19));
                        EventBusWrapper.post(new C1706580uOz((SessionInfo) multiChooseFuncUI.getInjectionAware().get(SessionInfo.class, null), listEmptyList2));
                    }
                }
                ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.getChatRoomStateServiceLogic();
                if (chatRoomStateServiceLogic != null) {
                    chatRoomStateServiceLogic.LJIIZILJ(ChatRoomState.NORMAL, null, "long_click_panel");
                }
            }
        }, null, MapsKt__MapsKt.emptyMap(), conversationLJII, message);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initViews();
        getUiState().observe(getLifecycleOwner(), new C1319704zI(new ALambdaS918S0100000_34(this, 373)));
        LiveData<C558270LoE> chatBgChange = getChatRoomRootUIApi().getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1319704zI(new ALambdaS897S0100000_13(this, 195)));
        }
        setBg(C558280LoF.LJFF(this.sessionInfo.getConversationId()));
    }

    private final void updateViewVisibilityAndState(C1709420uTZ c1709420uTZ) {
        float f;
        int i;
        float f2;
        int i2 = 8;
        boolean z = false;
        if (c1709420uTZ.a) {
            View view = this.funcContainer;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View view2 = this.funcContainer;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        View view3 = this.funcGroup;
        float f3 = 1.0f;
        if (view3 != null) {
            if (c1709420uTZ.d) {
                f2 = 1.0f;
            } else {
                f2 = 0.34f;
            }
            view3.setAlpha(f2);
        }
        View view4 = this.deleteBtn;
        if (view4 != null) {
            view4.setEnabled(c1709420uTZ.d);
        }
        View view5 = this.combineShareBtn;
        if (view5 != null) {
            if (c1709420uTZ.c) {
                i = 0;
            } else {
                i = 8;
            }
            view5.setVisibility(i);
        }
        View view6 = this.combineShareBtn;
        if (view6 != null) {
            view6.setEnabled(c1709420uTZ.d);
        }
        DmtButton dmtButton = this.singleShareBtn;
        if (dmtButton != null) {
            if (c1709420uTZ.b) {
                i2 = 0;
            }
            dmtButton.setVisibility(i2);
        }
        DmtButton dmtButton2 = this.singleShareBtn;
        if (dmtButton2 != null) {
            dmtButton2.setEnabled(c1709420uTZ.d);
        }
        View view7 = this.reportBtn;
        if (view7 != null) {
            view7.setEnabled(c1709420uTZ.e);
        }
        View view8 = this.reportBtn;
        if (view8 != null) {
            if (!c1709420uTZ.e && c1709420uTZ.d) {
                f = 0.34f;
            } else {
                f = 1.0f;
            }
            view8.setAlpha(f);
        }
        DmtButton dmtButton3 = this.msgPublishBtn;
        if (dmtButton3 != null) {
            if (c1709420uTZ.d && c1709420uTZ.f) {
                z = true;
            }
            dmtButton3.setEnabled(z);
        }
        DmtButton dmtButton4 = this.msgPublishBtn;
        if (dmtButton4 != null) {
            if (!c1709420uTZ.f) {
                f3 = 0.34f;
            }
            dmtButton4.setAlpha(f3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiChooseFuncUI(InterfaceC1728110uxi ripsContext, C1709430uTa c1709430uTa) {
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.actionParam = c1709430uTa;
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    public final void reportMultiSelectPageClickEvent(final String enterFrom, final String enterMethod, boolean z, final Conversation conversation, List<Message> list) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        IMMobEvent iMMobEvent = new IMMobEvent(conversation, enterFrom, enterMethod) { // from class: X.0uWm
            public final Conversation LJI;

            @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
            public final List<InterfaceC1727360uwV> LIZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(new C1711760uXL(this.LJI));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("select_multi_message_btn_click", enterFrom, enterMethod);
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                this.LJI = conversation;
            }
        };
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        iMMobEvent.LIZJ("is_red_dot", str);
        iMMobEvent.report();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void reportMultiSelectPageClickEvent$default(MultiChooseFuncUI multiChooseFuncUI, String str, String str2, boolean z, Conversation conversation, List list, int i, Object obj) {
        if (obj == null) {
            if ((i & 16) != 0) {
                list = null;
            }
            multiChooseFuncUI.reportMultiSelectPageClickEvent(str, str2, z, conversation, list);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportMultiSelectPageClickEvent");
    }
}

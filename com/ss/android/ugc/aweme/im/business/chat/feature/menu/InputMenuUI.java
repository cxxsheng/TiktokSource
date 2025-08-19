package com.ss.android.ugc.aweme.im.business.chat.feature.menu;

import X.C0XNL;
import X.C1362860lSb;
import X.C1715400udD;
import X.C1717860uhB;
import X.C1718720uiZ;
import X.C1718730uia;
import X.C1718740uib;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1750190vXK;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2167408Uj;
import X.C2286408qp;
import X.C558270LoE;
import X.InterfaceC1728110uxi;
import X.InterfaceC559030LpS;
import X.ViewOnTouchListenerC1362880lSd;
import Y.ACListenerS0S0402000_4;
import Y.ACListenerS2S0301000_4;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.abtest.InputMenuAdditionalQuerySettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.platform.PlatformConfManager;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.InputMenuDataPreloader;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.view.ItemInputMenu;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.view.MenuBubbleLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.MenuItemOtherStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InputMenuStyle;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class InputMenuUI extends NestedRipsUI<InputMenuLogic, C1718730uia> implements InputMenuApi, ViewTreeObserver.OnGlobalLayoutListener {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final Conversation conversation;
    public final ReadOnlyProperty editingMsgApi$delegate;
    public final InputPanelParams inputPanelParams;
    public final MutableLiveData<ServiceComponentConf> menuNewData;
    public C1718720uiZ monitor;
    public int originRootBG;
    public final ReadOnlyProperty panelApi$delegate;
    public List<PopupWindow> popWindowList;
    public final ReadOnlyProperty quickReplyApi$delegate;
    public final ReadOnlyProperty recommendQuestionApi$delegate;
    public final ReadOnlyProperty refApi$delegate;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty singleEnterChatRequestServiceLogic$delegate;
    public ImageView switchBtn2;
    public View uiView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d18da;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1718720uiZ getMonitor() {
        return this.monitor;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi
    public LiveData<ServiceComponentConf> menuDataExpose() {
        return this.menuNewData;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi
    public LiveData<C1718730uia> exposeState() {
        return getUiState();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        checkMenuStatus();
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final AbsEnterChatRequestServiceLogic getSingleEnterChatRequestServiceLogic() {
        return (AbsEnterChatRequestServiceLogic) this.singleEnterChatRequestServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final void resetToNoWallpaper() {
        View view = this.uiView;
        if (view != null) {
            view.setBackgroundResource(this.originRootBG);
        }
    }

    public final EditingMsgApi getEditingMsgApi() {
        return (EditingMsgApi) this.editingMsgApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final QuickReplyApi getQuickReplyApi() {
        return (QuickReplyApi) this.quickReplyApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final RecommendQuestionApi getRecommendQuestionApi() {
        return (RecommendQuestionApi) this.recommendQuestionApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final RefMsgApi getRefApi() {
        return (RefMsgApi) this.refApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ImageView imageView = this.switchBtn2;
        if (imageView != null) {
            TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0uic
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    InputMenuUI inputMenuUI = this.a;
                    ImageView imageView2 = inputMenuUI.switchBtn2;
                    if (imageView2 != null) {
                        if (inputMenuUI.getPanelApi().getPanelType() != -1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        imageView2.setActivated(z);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        IMLog.e("InputMenu", "ui onResume");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi
    public void show() {
        getLogic().setState(new ALambdaS918S0100000_34(this, 346));
    }

    private final void adjustWallpaper() throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Resources resources;
        View view = this.uiView;
        if (view != null) {
            Context context = view.getContext();
            if (context != null && (resources = context.getResources()) != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060eb0);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
            }
            view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
    }

    public final void checkRootColor() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            adjustWallpaper();
        } else {
            resetToNoWallpaper();
        }
    }

    private final void listenChatBGChange() {
        LiveData<C558270LoE> chatBgChange;
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286408qp(new ALambdaS918S0100000_34(this, 342)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1718730uia initialState() {
        IMLog.e("InputMenu", "initialState");
        C1717860uhB c1717860uhB = InputMenuApi.Companion;
        List<ServiceComponentSingleConf> listLIZLLL = null;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        SessionInfo sessionInfo = this.sessionInfo;
        c1717860uhB.getClass();
        Boolean boolValueOf = Boolean.valueOf(C1717860uhB.LIZIZ(context, sessionInfo));
        ServiceComponentConf value = this.menuNewData.getValue();
        if (value != null) {
            listLIZLLL = value.LIZLLL();
        }
        return new C1718730uia(boolValueOf, true, listLIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        IMLog.e("InputMenu", "ui onAttach");
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286408qp(new ALambdaS918S0100000_34(this, 343)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        IMLog.e("InputMenu", "ui onCreate");
        this.menuNewData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286408qp(new ALambdaS918S0100000_34(this, 344)));
        requestMenuData();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1718730uia provideInitialState() {
        IMLog.e("InputMenu", "provideInitialState");
        C1717860uhB c1717860uhB = InputMenuApi.Companion;
        List<ServiceComponentSingleConf> listLIZLLL = null;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        SessionInfo sessionInfo = this.sessionInfo;
        c1717860uhB.getClass();
        Boolean boolValueOf = Boolean.valueOf(C1717860uhB.LIZIZ(context, sessionInfo));
        ServiceComponentConf value = this.menuNewData.getValue();
        if (value != null) {
            listLIZLLL = value.LIZLLL();
        }
        return new C1718730uia(boolValueOf, true, listLIZLLL);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputMenuUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputMenuUI.class, "singleEnterChatRequestServiceLogic", "getSingleEnterChatRequestServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InputMenuUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InputMenuUI.class, "refApi", "getRefApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InputMenuUI.class, "editingMsgApi", "getEditingMsgApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InputMenuUI.class, "recommendQuestionApi", "getRecommendQuestionApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/b2c/recommendquestion/RecommendQuestionApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InputMenuUI.class, "quickReplyApi", "getQuickReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickreply/QuickReplyApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    private final void checkMenuStatus() {
        boolean z;
        if (getViewInstalled()) {
            IMKevaConfig.Companion.getClass();
            IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
            String conversationId = this.sessionInfo.getConversationId();
            if (getMyView().getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            iMKevaConfigLIZ.setConvLastShowMenu(conversationId, z);
            C1750190vXK.LIZ().recordConvMenuStatus(this.sessionInfo.getConversationId());
        }
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setHasPrivateChatMenu(this.sessionInfo.getConversationId(), getViewInstalled());
    }

    private final void requestMenuData() {
        C1718720uiZ c1718720uiZ = new C1718720uiZ(this.sessionInfo);
        c1718720uiZ.LJ = ImPerfMonitor.LJJ(this.sessionInfo.getConversationId());
        this.monitor = c1718720uiZ;
        c1718720uiZ.LIZJ = System.currentTimeMillis();
        if (((C1715400udD) ConvCellSmartPredictConfig.LIZIZ.getValue()).LIZJ()) {
            InputMenuDataPreloader inputMenuDataPreloader = InputMenuDataPreloader.LIZIZ;
            String conversationId = this.sessionInfo.getConversationId();
            inputMenuDataPreloader.getClass();
            if (InputMenuDataPreloader.LJIIIZ(conversationId) != null) {
                IMLog2.LIZ(IMModuleTag.SMART_CLIENT, "get preload input menu data", null);
                IMLog2.LIZ(IMModuleTag.InputMenu, "postValue1", null);
                this.menuNewData.postValue(InputMenuDataPreloader.LJIIIZ(this.sessionInfo.getConversationId()));
                return;
            }
        }
        if (this.conversation == null && ((Boolean) InputMenuAdditionalQuerySettings.LIZ.getValue()).booleanValue()) {
            return;
        }
        PlatformConfManager.LIZ(this.sessionInfo, new ALambdaS918S0100000_34(this, 345));
    }

    public final void setMonitor(C1718720uiZ c1718720uiZ) {
        this.monitor = c1718720uiZ;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        IMLog.e("InputMenu", "ui onCreateView");
        View viewOnCreateView = super.onCreateView(parent);
        this.uiView = viewOnCreateView;
        if (viewOnCreateView != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.b_0)) != null) {
            imageView.setSelected(true);
        } else {
            imageView = null;
        }
        this.switchBtn2 = imageView;
        listenChatBGChange();
        View view = this.uiView;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        IMLog.e("InputMenu", "ui onViewCreated");
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        List<ServiceComponentSingleConf> listLIZLLL = null;
        if (singleEnterChatRequestServiceLogic != null) {
            singleEnterChatRequestServiceLogic.LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 40));
        }
        ServiceComponentConf value = this.menuNewData.getValue();
        if (value != null) {
            listLIZLLL = value.LIZLLL();
        }
        updateMenuPanel(listLIZLLL);
    }

    public final void updateMenuPanel(List<ServiceComponentSingleConf> list) {
        if (list != null && !list.isEmpty() && this.sessionInfo != null && getViewInstalled()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.jqf);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            addMenuListNew((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, list);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.b_0);
            C1717860uhB c1717860uhB = InputMenuApi.Companion;
            Context context = (Context) getInjectionAware().get(Context.class, null);
            SessionInfo sessionInfo = this.sessionInfo;
            c1717860uhB.getClass();
            if (C1717860uhB.LIZ(context, sessionInfo) == InputMenuStyle.SHOW_MENU_NOT_SWITCH_INPUT.getStyle()) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setEnabled(false);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.34f);
                }
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setEnabled(true);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuUI.updateMenuPanel.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    InputMenuUI.this.getLogic().setState(AFLambdaS392S0000000_34.get$arr$(78));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.men.InputMenuUI$updateMenuPanel$1", "com_ss_android_ugc_aweme_im_business_chat_feature_menu_InputMenuUI$updateMenuPanel$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    private final int addMenuListNew(LinearLayout linearLayout, List<ServiceComponentSingleConf> list) {
        int size;
        boolean z;
        List<MenuItemOtherStruct> subMenuItems;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        int i = 0;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ServiceComponentSingleConf serviceComponentSingleConf = (ServiceComponentSingleConf) obj;
            MenuItemOtherStruct menuItemOtherStructLJFF = serviceComponentSingleConf.LJFF();
            if (menuItemOtherStructLJFF != null && (subMenuItems = menuItemOtherStructLJFF.getSubMenuItems()) != null) {
                size = subMenuItems.size();
            } else {
                size = 0;
            }
            i += size;
            String title = null;
            ItemInputMenu itemInputMenuAddItemInputMenu = addItemInputMenu((Context) getInjectionAware().get(Context.class, null), linearLayout, false);
            MenuItemOtherStruct menuItemOtherStructLJFF2 = serviceComponentSingleConf.LJFF();
            if (menuItemOtherStructLJFF2 != null) {
                title = menuItemOtherStructLJFF2.getTitle();
            }
            MenuItemOtherStruct menuItemOtherStructLJFF3 = serviceComponentSingleConf.LJFF();
            if (menuItemOtherStructLJFF3 != null && menuItemOtherStructLJFF3.getSubMenuItems() != null && size > 0) {
                z = true;
            } else {
                z = false;
            }
            C1718740uib.LJ(itemInputMenuAddItemInputMenu, title, z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemInputMenuAddItemInputMenu, new ACListenerS2S0301000_4(i2, itemInputMenuAddItemInputMenu, serviceComponentSingleConf, this, 9));
            linearLayout.addView(itemInputMenuAddItemInputMenu);
            C1362860lSb.LJ(0.5f, itemInputMenuAddItemInputMenu);
            i2 = i3;
        }
        return i;
    }

    private final ItemInputMenu addPopWindowItem(LinearLayout linearLayout, int i) {
        if (i != 0) {
            View view = new View(linearLayout.getContext());
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, ZoomUtils.LJ(context, 0.5d));
            view.setBackground(ContextCompat.getDrawable(linearLayout.getContext(), R.color.__res_0x7f0600f2));
            linearLayout.addView(view, layoutParams);
        }
        ItemInputMenu itemInputMenuLIZ = C2167408Uj.LIZ(linearLayout, false);
        ViewGroup.LayoutParams layoutParams2 = itemInputMenuLIZ.getLayoutParams();
        Context context2 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        layoutParams2.height = ZoomUtils.LJI(context2, 44);
        return itemInputMenuLIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InputMenuUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, displayTiming2 == null ? DisplayTiming.Lazy : displayTiming2);
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.singleEnterChatRequestServiceLogic$delegate = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJI(this, ChatRoomRootUIApi.class, null);
        this.conversation = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.menuNewData = new MutableLiveData<>();
        this.popWindowList = new ArrayList();
        this.originRootBG = R.drawable.im_bg_layout_chat_foot_unselected;
        this.refApi$delegate = getInjectionAware().LJI(this, RefMsgApi.class, null);
        this.editingMsgApi$delegate = getInjectionAware().LJI(this, EditingMsgApi.class, null);
        this.recommendQuestionApi$delegate = getInjectionAware().LJI(this, RecommendQuestionApi.class, null);
        this.quickReplyApi$delegate = getInjectionAware().LJI(this, QuickReplyApi.class, null);
    }

    private final ItemInputMenu addItemInputMenu(Context context, ViewGroup viewGroup, boolean z) {
        View view = new View(viewGroup.getContext());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060188));
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iLJ = ZoomUtils.LJ(context2, 0.5d);
        Context context3 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        viewGroup.addView(view, new LinearLayout.LayoutParams(iLJ, ZoomUtils.LJI(context3, 17)));
        ItemInputMenu itemInputMenuLIZ = C2167408Uj.LIZ(viewGroup, true);
        if (z) {
            itemInputMenuLIZ.setTextSize(11.0f);
        }
        return itemInputMenuLIZ;
    }

    private final void bindPopWindowItem(ItemInputMenu itemInputMenu, String str, boolean z) {
        itemInputMenu.setText(str);
        if (z) {
            itemInputMenu.setTextSize(11.0f);
            Context context = itemInputMenu.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            itemInputMenu.setMinimumWidth(ZoomUtils.LJI(context, 80));
        } else {
            TextView textView = itemInputMenu.getTextView();
            if (textView != null) {
                Context context2 = itemInputMenu.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView.setMinWidth(ZoomUtils.LJI(context2, 80));
            }
            Context context3 = itemInputMenu.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            int iLJI = ZoomUtils.LJI(context3, 12);
            itemInputMenu.setPadding(iLJI, 0, iLJI, 0);
            new ViewOnTouchListenerC1362880lSd().LIZ(itemInputMenu);
        }
        itemInputMenu.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemInputMenu.getContext(), R.color.TextPrimary));
        itemInputMenu.measure(0, 0);
    }

    private final PopupWindow showPopWindow(ItemInputMenu itemInputMenu, ServiceComponentSingleConf serviceComponentSingleConf, MenuItemOtherStruct menuItemOtherStruct, int i) throws Throwable {
        int iMax;
        List<MenuItemOtherStruct> subMenuItems;
        String conversationId;
        Object objValueOf;
        String singleChatFromUserId;
        IMUser singleChatFromUser;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(itemInputMenu.getContext()), R.layout.__res_0x7f0d1b15, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qr2);
        MenuBubbleLayout menuBubbleLayout = (MenuBubbleLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.plp);
        menuBubbleLayout.isArrowInBottomAndCalculatePadding(true);
        Context context = itemInputMenu.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        menuBubbleLayout.setRADIUS(ZoomUtils.LJ(context, 8.0d));
        linearLayout.setBackgroundDrawable(null);
        if (menuItemOtherStruct != null && (subMenuItems = menuItemOtherStruct.getSubMenuItems()) != null) {
            int i2 = 0;
            iMax = 0;
            for (Object obj : subMenuItems) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MenuItemOtherStruct menuItemOtherStruct2 = (MenuItemOtherStruct) obj;
                Intrinsics.checkNotNull(linearLayout);
                ItemInputMenu itemInputMenuAddPopWindowItem = addPopWindowItem(linearLayout, i2);
                bindPopWindowItem(itemInputMenuAddPopWindowItem, menuItemOtherStruct2.getTitle(), false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemInputMenuAddPopWindowItem, new ACListenerS0S0402000_4(this, itemInputMenuAddPopWindowItem, serviceComponentSingleConf, menuItemOtherStruct2, i, i2, 0));
                linearLayout.addView(itemInputMenuAddPopWindowItem);
                iMax = Math.max(iMax, itemInputMenuAddPopWindowItem.getMeasuredWidth());
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                SessionInfo sessionInfo = this.sessionInfo;
                if (sessionInfo != null) {
                    conversationId = sessionInfo.getConversationId();
                } else {
                    conversationId = null;
                }
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJJIFFI("conversation_id", conversationId);
                c1849320y7D.LJJIFFI("enter_from", "chat");
                SessionInfo sessionInfo2 = this.sessionInfo;
                if (sessionInfo2 != null && (singleChatFromUser = sessionInfo2.getSingleChatFromUser()) != null) {
                    objValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                } else {
                    objValueOf = "";
                }
                c1849320y7D.LJI(objValueOf, "follow_status");
                SessionInfo sessionInfo3 = this.sessionInfo;
                if (sessionInfo3 != null) {
                    singleChatFromUserId = sessionInfo3.getSingleChatFromUserId();
                } else {
                    singleChatFromUserId = null;
                }
                c1849320y7D.LJJIFFI("author_id", singleChatFromUserId);
                c1849320y7D.LJJIFFI("menu_source", serviceComponentSingleConf.LIZJ());
                c1849320y7D.LJJIFFI("menu_type", menuItemOtherStruct2.getMobMenuType());
                c1849320y7D.LJJIFFI("menu_name", menuItemOtherStruct2.getTitle());
                C1866710yZG.LJFF("show_menu", c1849320y7D.builder());
                i2 = i3;
            }
        } else {
            iMax = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.measure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), View.MeasureSpec.makeMeasureSpec(ScreenUtils.getScreenHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext()) - itemInputMenu.getHeight(), Integer.MIN_VALUE));
        int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredHeight();
        PopupWindow popupWindow = new PopupWindow(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, iMax, measuredHeight);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setFocusable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setAnimationStyle(R.anim.__res_0x7f0101b3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, itemInputMenu, (itemInputMenu.getMeasuredWidth() - popupWindow.getWidth()) / 2, (-measuredHeight) - itemInputMenu.getHeight());
        return popupWindow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void clickMenuItem(ItemInputMenu itemInputMenu, ServiceComponentSingleConf serviceComponentSingleConf, MenuItemOtherStruct menuItemOtherStruct, String str, int i, int i2) throws Throwable {
        List<MenuItemOtherStruct> subMenuItems;
        if (menuItemOtherStruct != null && (subMenuItems = menuItemOtherStruct.getSubMenuItems()) != null && !subMenuItems.isEmpty()) {
            PopupWindow popupWindowShowPopWindow = showPopWindow(itemInputMenu, serviceComponentSingleConf, menuItemOtherStruct, i);
            if (popupWindowShowPopWindow != null) {
                this.popWindowList.add(popupWindowShowPopWindow);
            }
        } else {
            ((InputMenuLogic) getLogic()).doAction(serviceComponentSingleConf, menuItemOtherStruct);
            Iterator<T> it = this.popWindowList.iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss((PopupWindow) it.next());
            }
        }
        ((InputMenuLogic) getLogic()).logItemClick(serviceComponentSingleConf, menuItemOtherStruct, str, i, i2);
    }
}

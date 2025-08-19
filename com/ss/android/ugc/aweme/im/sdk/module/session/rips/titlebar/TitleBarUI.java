package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar;

import X.C08QN;
import X.C0UU2;
import X.C1708080uRP;
import X.C1720520ulT;
import X.C1721390ums;
import X.C1736950vBy;
import X.C1737540vCv;
import X.C1838770xqC;
import X.C1847510y4I;
import X.C1863310yTm;
import X.C1864330yVQ;
import X.C1864350yVS;
import X.C1864770yW8;
import X.C1864790yWA;
import X.C1864830yWE;
import X.C1864880yWJ;
import X.C1864890yWK;
import X.C1865360yX5;
import X.C1865420yXB;
import X.C579310Mh4;
import X.InterfaceC1728110uxi;
import X.InterfaceC1856230yIM;
import X.InterfaceC1864910yWM;
import X.InterfaceC1866480yYt;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS515S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.DraweeView;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.b2c.tab.ui.title.SessionEnterpriseModeLogic;
import com.ss.android.ugc.aweme.im.b2c.tab.ui.title.SessionEnterpriseModeTitleUI;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.PopupWindowCoordinator;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupImageUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creatorfeedback.CreatorFeedbackEntryLayoutUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creatorfeedback.CreatorFeedbackLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.fans.FansGroupAssistantEntry;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.fans.FansGroupAssistantLayoutUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.fans.FansGroupAssistantLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.leftback.MessagePageLeftBackLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.leftback.MessagePageLeftBackUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.message.bubbleguide.MessageFragmentBubbleGuideManager;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class TitleBarUI extends NestedRipsUI<TitleBarLogic, C1864890yWK> implements PopupWindowApi, TitleBarApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1864880yWJ Companion;
    public final C1864830yWE bubbleCloseable;
    public MessageFragmentBubbleGuideManager bubbleGuideManager;
    public View dividerLine;
    public boolean dividerVisible;
    public final EnterMessageListActivityParams enterParams;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public final Function0<Unit> innerCall;
    public final Lazy isChildrenMode$delegate;
    public final boolean isImReduction;
    public final Lazy orientationChangeListener$delegate;
    public final C1864770yW8 popupWindowCloseable;
    public final ReadOnlyProperty popupWindowCoordinator$delegate;
    public final Lazy popupWindowHelper$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.PopupWindowApi
    public void hideBubble() {
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final AObjectS515S0100000_36 getOrientationChangeListener() {
        return (AObjectS515S0100000_36) this.orientationChangeListener$delegate.getValue();
    }

    private final boolean isChildrenMode() {
        return ((Boolean) this.isChildrenMode$delegate.getValue()).booleanValue();
    }

    public final PopupWindowCoordinator getPopupWindowCoordinator() {
        return (PopupWindowCoordinator) this.popupWindowCoordinator$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final PopupWindowHelper getPopupWindowHelper() {
        return (PopupWindowHelper) this.popupWindowHelper$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.PopupWindowApi
    public void hidePlusPopupWindow() {
        C1864330yVQ c1864330yVQ = getPopupWindowHelper().e;
        if (c1864330yVQ != null) {
            c1864330yVQ.LIZJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0yWK] */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1864890yWK initialState() {
        return new State() { // from class: X.0yWK
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        Companion.getClass();
        return R.layout.__res_0x7f0d1850;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS867S0100000_36(this, 646));
    }

    private final void bindCreatorFeedbackExp() {
        bindCreateGroup();
        CreatorFeedbackEntryLayoutUI creatorFeedbackEntryLayoutUI = new CreatorFeedbackEntryLayoutUI(getRipsContext());
        linkToParent(creatorFeedbackEntryLayoutUI);
        getRipsContext().bindInternal(creatorFeedbackEntryLayoutUI, R.id.r5__res_0x7f0a77b1, CreatorFeedbackEntryLayoutUI.class, CreatorFeedbackLogic.class, C0UU2.class);
    }

    private final void bindCustomerServeEntranceExp() {
        bindCreateGroup();
        FansGroupAssistantEntry fansGroupAssistantEntry = new FansGroupAssistantEntry(getRipsContext());
        linkToParent(fansGroupAssistantEntry);
        getRipsContext().bindInternal(fansGroupAssistantEntry, R.id.r5__res_0x7f0a77b1, FansGroupAssistantEntry.class, FansGroupAssistantLogic.class, C1708080uRP.class);
    }

    private final void bindFansGroupBatchManagementExp() {
        bindCreateGroup();
        FansGroupAssistantLayoutUI fansGroupAssistantLayoutUI = new FansGroupAssistantLayoutUI(getRipsContext());
        linkToParent(fansGroupAssistantLayoutUI);
        getRipsContext().bindInternal(fansGroupAssistantLayoutUI, R.id.r5__res_0x7f0a77b1, FansGroupAssistantLayoutUI.class, FansGroupAssistantLogic.class, C1708080uRP.class);
    }

    private final void bindPrivateSessionManagerExp() {
        bindCreateGroup();
        FansGroupAssistantEntry fansGroupAssistantEntry = new FansGroupAssistantEntry(getRipsContext());
        linkToParent(fansGroupAssistantEntry);
        getRipsContext().bindInternal(fansGroupAssistantEntry, R.id.r5__res_0x7f0a77b1, FansGroupAssistantEntry.class, FansGroupAssistantLogic.class, C1708080uRP.class);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onBootFinished() {
        super.onBootFinished();
        if (getFragmentCompactApi().isInPadMode()) {
            getFragmentCompactApi().registerPadOrientationChange(getOrientationChangeListener());
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        if (getFragmentCompactApi().isInPadMode()) {
            getFragmentCompactApi().unregisterPadOrientationChange(getOrientationChangeListener());
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0yWJ] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TitleBarUI.class, "popupWindowCoordinator", "getPopupWindowCoordinator()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/PopupWindowCoordinator;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TitleBarUI.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0yWJ
        };
    }

    private final void bindEnterpriseRight() {
        if (!PlatformAbility.LIZIZ.getAccount().LJI()) {
            SearchUI searchUI = new SearchUI(getRipsContext(), -1);
            linkToParent(searchUI);
            getRipsContext().bindInternal(searchUI, R.id.r5__res_0x7f0a77b1, SearchUI.class, SearchLogic.class, C1708080uRP.class);
        }
    }

    private final void bindNewTabPlan1() {
        bindCreateGroup();
        if (C1838770xqC.LIZ()) {
            FansGroupAssistantEntry fansGroupAssistantEntry = new FansGroupAssistantEntry(getRipsContext());
            linkToParent(fansGroupAssistantEntry);
            getRipsContext().bindInternal(fansGroupAssistantEntry, R.id.r5__res_0x7f0a77b1, FansGroupAssistantEntry.class, FansGroupAssistantLogic.class, C1708080uRP.class);
        } else {
            if (PlatformAbility.LIZIZ.getAccount().LJI()) {
                return;
            }
            SearchUI searchUI = new SearchUI(getRipsContext(), -1);
            linkToParent(searchUI);
            getRipsContext().bindInternal(searchUI, R.id.r5__res_0x7f0a77b1, SearchUI.class, SearchLogic.class, C1708080uRP.class);
        }
    }

    private final void bindSearchEntranceExp() {
        bindCreateGroup();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866480yYt perfOpt = platformAbility.getPerfOpt();
        platformAbility.getPerfOpt().LJJIJIL();
        if (!perfOpt.LJJJJJ("message_page_search_icon") && !platformAbility.getAccount().LJI()) {
            SearchUI searchUI = new SearchUI(getRipsContext(), -1);
            linkToParent(searchUI);
            getRipsContext().bindInternal(searchUI, R.id.r5__res_0x7f0a77b1, SearchUI.class, SearchLogic.class, C1708080uRP.class);
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Activity topActivity = ActivityStack.getTopActivity();
        c1736950vByLIZJ.getClass();
        if (!C1736950vBy.LJIIIZ(topActivity) && Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LJIILLIIL(), Boolean.TRUE)) {
            IncentiveMessageTabTopUI incentiveMessageTabTopUI = new IncentiveMessageTabTopUI(getRipsContext(), 0);
            linkToParent(incentiveMessageTabTopUI);
            getRipsContext().bindInternal(incentiveMessageTabTopUI, R.id.c_8_res_0x7f0a1966, IncentiveMessageTabTopUI.class, IncentiveMessageTabTopLogic.class, C1847510y4I.class);
        }
    }

    private final void initBubbleGuide() {
        MessageFragmentBubbleGuideManager messageFragmentBubbleGuideManager = new MessageFragmentBubbleGuideManager(getMyView(), new ALambdaS867S0100000_36(this, 644));
        this.bubbleGuideManager = messageFragmentBubbleGuideManager;
        if (!IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            final View view = messageFragmentBubbleGuideManager.LIZ;
            messageFragmentBubbleGuideManager.LIZJ.add(new InterfaceC1864910yWM(view) { // from class: X.0yWB
                public final View LIZ;

                @Override // X.InterfaceC1864910yWM
                public final int getType() {
                    return 1;
                }

                {
                    Intrinsics.checkNotNullParameter(view, "itemView");
                    this.LIZ = view;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mtz);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mue);
                }
            });
            final View view2 = messageFragmentBubbleGuideManager.LIZ;
            messageFragmentBubbleGuideManager.LIZJ.add(new InterfaceC1864910yWM(view2) { // from class: X.0yWC
                public final View LIZ;

                @Override // X.InterfaceC1864910yWM
                public final int getType() {
                    return 0;
                }

                {
                    Intrinsics.checkNotNullParameter(view2, "itemView");
                    this.LIZ = view2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1_o_res_0x7f0ab7ac);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1_n_res_0x7f0ab7ab);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.my__res_0x7f0a5726);
                }
            });
            final View view3 = messageFragmentBubbleGuideManager.LIZ;
            messageFragmentBubbleGuideManager.LIZJ.add(new InterfaceC1864910yWM(view3) { // from class: X.0yWG
                @Override // X.InterfaceC1864910yWM
                public final int getType() {
                    return 4;
                }

                {
                    Intrinsics.checkNotNullParameter(view3, "itemView");
                }
            });
        }
        TimonTransmit.android_view_View_postDelayed(getMyView(), new Runnable() { // from class: X.0yW6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getPopupWindowCoordinator().onShow(this.a.bubbleCloseable);
            }
        }, 800L);
    }

    private final void bindCreateGroup() {
        if (!this.isImReduction && !isChildrenMode()) {
            C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
            Activity topActivity = ActivityStack.getTopActivity();
            c1736950vByLIZJ.getClass();
            if (C1736950vBy.LJIIIZ(topActivity)) {
                MessagePageLeftBackUI messagePageLeftBackUI = new MessagePageLeftBackUI(getRipsContext());
                linkToParent(messagePageLeftBackUI);
                getRipsContext().bindInternal(messagePageLeftBackUI, R.id.lnf, MessagePageLeftBackUI.class, MessagePageLeftBackLogic.class, C1708080uRP.class);
                CreateGroupImageUI createGroupImageUI = new CreateGroupImageUI(getRipsContext(), CreateGroupImageUI.POSITION_LEFT);
                linkToParent(createGroupImageUI);
                getRipsContext().bindInternal(createGroupImageUI, R.id.c_8_res_0x7f0a1966, CreateGroupImageUI.class, CreateGroupLogic.class, C1708080uRP.class);
                return;
            }
            if (C1864790yWA.LIZ()) {
                PlatformAbility.LIZIZ.getAwemeMain().G0(new C1721390ums(this));
                return;
            }
            CreateGroupImageUI createGroupImageUI2 = new CreateGroupImageUI(getRipsContext(), CreateGroupImageUI.POSITION_LEFT);
            linkToParent(createGroupImageUI2);
            getRipsContext().bindInternal(createGroupImageUI2, R.id.lnf, CreateGroupImageUI.class, CreateGroupLogic.class, C1708080uRP.class);
        }
    }

    public void bindTitle() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindTitle ");
        sb.append(hashCode());
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (this.isImReduction) {
            SessionTitleUI sessionTitleUI = new SessionTitleUI(getRipsContext());
            linkToParent(sessionTitleUI);
            getRipsContext().bindInternal(sessionTitleUI, R.id.bz8, SessionTitleUI.class, SessionTitleLogic.class, C1865420yXB.class);
            return;
        }
        if (EnterpriseModeManager.LIZLLL()) {
            SessionEnterpriseModeTitleUI sessionEnterpriseModeTitleUI = new SessionEnterpriseModeTitleUI(getRipsContext());
            linkToParent(sessionEnterpriseModeTitleUI);
            getRipsContext().bindInternal(sessionEnterpriseModeTitleUI, R.id.bz8, SessionEnterpriseModeTitleUI.class, SessionEnterpriseModeLogic.class, C1865360yX5.class);
        } else {
            SessionTitleUI sessionTitleUI2 = new SessionTitleUI(getRipsContext());
            linkToParent(sessionTitleUI2);
            getRipsContext().bindInternal(sessionTitleUI2, R.id.bz8, SessionTitleUI.class, SessionTitleLogic.class, C1865420yXB.class);
        }
        if (EnterpriseModeManager.LIZJ()) {
            bindEnterpriseLeft(false);
            bindEnterpriseRight();
        } else if (C1838770xqC.LIZ()) {
            bindPrivateSessionManagerExp();
        } else {
            bindSearchEntranceExp();
        }
    }

    private final void initIMDebugPanel(View view) {
        C1737540vCv.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleBarApi
    public void setDividerVisible(boolean z) {
        int i;
        this.dividerVisible = z;
        if (!getViewInstalled()) {
            return;
        }
        View view = this.dividerLine;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dividerLine");
            view = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    private final void bindEnterpriseLeft(boolean z) {
        if (C1864790yWA.LIZ()) {
            PlatformAbility.LIZIZ.getAwemeMain().G0(new C1721390ums(this));
            return;
        }
        CreateGroupImageUI createGroupImageUI = new CreateGroupImageUI(getRipsContext(), CreateGroupImageUI.POSITION_LEFT);
        linkToParent(createGroupImageUI);
        getRipsContext().bindInternal(createGroupImageUI, R.id.lnf, CreateGroupImageUI.class, CreateGroupLogic.class, C1708080uRP.class);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.evc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.dividerLine = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String enterFrom = null;
        if (!this.dividerVisible) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        initBubbleGuide();
        EnterMessageListActivityParams enterMessageListActivityParams = this.enterParams;
        if (enterMessageListActivityParams != null) {
            enterFrom = enterMessageListActivityParams.getEnterFrom();
        }
        if (C1863310yTm.LJFF(enterFrom)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._2au_res_0x7f0ab82b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff161616"));
            }
        } else {
            String str = C1720520ulT.LIZ;
            C1720520ulT.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._2au_res_0x7f0ab82b));
        }
        initIMDebugPanel(myView);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getBizSessionLegou().LIZIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._2au_res_0x7f0ab82b).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(myView.getResources(), R.color.transparent));
        }
        platformAbility.getBizSessionLegou().LJIJI(this.innerCall);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0yW8] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0yWE] */
    public TitleBarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.isChildrenMode$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(595));
        this.popupWindowCoordinator$delegate = getInjectionAware().LJIIIZ(this, PopupWindowCoordinator.class, null);
        this.enterParams = (EnterMessageListActivityParams) getInjectionAware().LIZ(EnterMessageListActivityParams.class, "key_enter_param");
        this.isImReduction = ((Boolean) getInjectionAware().get(Boolean.class, "is_im_reduction")).booleanValue();
        this.popupWindowHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 648));
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.orientationChangeListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 647));
        this.innerCall = new ALambdaS867S0100000_36(this, 645);
        this.popupWindowCloseable = new InterfaceC1856230yIM() { // from class: X.0yW8
            @Override // X.InterfaceC1856230yIM
            public final void close() {
                C1864330yVQ c1864330yVQ = this.LIZ.getPopupWindowHelper().e;
                if (c1864330yVQ != null) {
                    c1864330yVQ.LIZJ();
                }
            }
        };
        this.bubbleCloseable = new InterfaceC1856230yIM() { // from class: X.0yWE
            @Override // X.InterfaceC1856230yIM
            public final void close() {
                this.LIZ.hideBubble();
            }
        };
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0yVQ, X.0yVS, android.widget.PopupWindow, com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow] */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.PopupWindowApi
    public void showPlusPopupWindow(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        final PopupWindowHelper popupWindowHelper = getPopupWindowHelper();
        popupWindowHelper.getClass();
        C1864330yVQ c1864330yVQ = popupWindowHelper.e;
        if (c1864330yVQ != null) {
            c1864330yVQ.LIZJ();
        }
        final Context context = (Context) popupWindowHelper.a.get(Context.class, null);
        final List list = (List) popupWindowHelper.d.getValue();
        final ?? r4 = new C1864350yVS(context, list) { // from class: X.0yVQ
            public static boolean LJIILIIL;
            public final Context LJIIJJI;
            public final List<C1864340yVR> LJIIL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, list, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(list, "list");
                this.LJIIJJI = context;
                this.LJIIL = list;
                if (!LJIILIIL) {
                    LJIILIIL = true;
                    ImTask.callInBackground("PlusMixBusinessPopupWindow_tryPreloadMinigamelitePlugin", new Callable() { // from class: X.0kV7
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            PlatformAbility.LIZIZ.getPlugin().preload();
                            return Unit.INSTANCE;
                        }
                    });
                }
            }

            @Override // X.C1864350yVS
            public final void LJIIJ(C1864340yVR itemData, int i2) throws Throwable {
                ViewGroup viewGroup;
                String str;
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                if (IMExperienceOpt.LIZ(13)) {
                    ImageView imageView = this.LJI;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.im_ic_triangle_opt);
                    }
                } else {
                    ImageView imageView2 = this.LJI;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.drawable.im_ic_triangle_light);
                    }
                }
                if (IMExperienceOpt.LIZ(13)) {
                    LinearLayout linearLayout = this.LIZJ;
                    if (linearLayout != null) {
                        linearLayout.setDividerDrawable(AppCompatResources.getDrawable(this.LJIIJJI, R.drawable.im_bg_mix_business_popup_window_divider));
                    }
                } else {
                    LinearLayout linearLayout2 = this.LIZJ;
                    if (linearLayout2 != null) {
                        linearLayout2.setDividerDrawable(AppCompatResources.getDrawable(this.LJIIJJI, R.drawable.im_bg_mix_business_popup_window_divider_light));
                    }
                }
                if (IMExperienceOpt.LIZ(13)) {
                    LinearLayout linearLayout3 = this.LIZJ;
                    if (linearLayout3 != null) {
                        linearLayout3.setBackgroundResource(R.drawable.im_bg_plus_mix_business_popup_window_opt);
                    }
                } else {
                    LinearLayout linearLayout4 = this.LIZJ;
                    if (linearLayout4 != null) {
                        linearLayout4.setBackgroundResource(R.drawable.im_bg_plus_mix_business_popup_window_light);
                    }
                }
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ);
                View view2 = this.LIZLLL;
                Map<String, String> mapLIZLLL = null;
                if (view2 instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view2;
                } else {
                    viewGroup = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1b11, viewGroup, false);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setId(itemData.LIZ);
                SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "com.ss.android.ugc.aweme.message.widget.PlusMixBusinessPopupWindow.initItemView()");
                Object obj = itemData.LJII;
                if (obj != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(itemData.LJI, obj);
                }
                if (Intrinsics.areEqual(itemData.LIZLLL, "发起群聊")) {
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("enter_from", "message");
                    if (C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    pairArr[1] = TuplesKt.to("is_service_group", str);
                    C1866710yZG.LJFF("create_group_cell_show", MapsKt__MapsKt.mapOf(pairArr));
                }
                DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jsl);
                if (draweeView != null) {
                    if (itemData.LIZIZ != -1) {
                        Drawable drawable = AppCompatResources.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), itemData.LIZIZ);
                        if (!IMExperienceOpt.LIZ(13) && drawable != null) {
                            DrawableCompat.setTint(drawable.mutate(), ViewCompat.MEASURED_STATE_MASK);
                        }
                        draweeView.setImageDrawable(drawable);
                    } else {
                        String str2 = itemData.LIZJ;
                        if (str2 != null && str2.length() != 0) {
                            IndicatorExternalsKt.LIZ(draweeView, DuxUnitExtensionKt.dp2px(24));
                            IMExtKt.setHeight(draweeView, DuxUnitExtensionKt.dp2px(24));
                            C555440Ljf c555440Ljf = new C555440Ljf(draweeView);
                            c555440Ljf.LIZ("cause_BaseChatProfileSetAvatarAndNameDialog");
                            String str3 = itemData.LIZJ;
                            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                            frescoLoadParams.LIZLLL = str3;
                            ImFrescoHelper.loadFresco(frescoLoadParams);
                        }
                    }
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mfm);
                if (textView != null) {
                    textView.setText(itemData.LIZLLL);
                    if (IMExperienceOpt.LIZ(13)) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), R.color.TextPrimary));
                    } else {
                        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(itemData.LIZLLL);
                sb.append(", ");
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
                C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS42S0100000_4(this, 620));
                new C0MXZ().LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                LinearLayout linearLayout5 = this.LIZJ;
                if (linearLayout5 != null) {
                    linearLayout5.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i2);
                }
                Object obj2 = itemData.LJII;
                if (obj2 != null) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.b2c.config.TopLeftCornerMenu");
                    mapLIZLLL = ((C1864280yVL) obj2).LIZLLL();
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("action_name", itemData.LIZLLL);
                c1849320y7D.LIZ.appendParam(mapLIZLLL);
                C1866710yZG.LJFF("show_corner_plus_action_item", c1849320y7D.builder());
            }
        };
        r4.LJIIJ = new C08QN() { // from class: X.0yVM
            /* JADX WARN: Removed duplicated region for block: B:19:0x00a3  */
            @Override // X.C08QN
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r16) {
                /*
                    Method dump skipped, instructions count: 952
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1864290yVM.LIZ(android.view.View):void");
            }
        };
        r4.LJI(i);
        r4.LJII(view);
        r4.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0vEj
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZ("im_close_message_plus_popover", null, false);
            }
        });
        PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZ("im_open_message_plus_popover", new ALambdaS867S0100000_36(popupWindowHelper, 643), false);
        popupWindowHelper.e = r4;
        getPopupWindowCoordinator().onShow(this.popupWindowCloseable);
    }
}

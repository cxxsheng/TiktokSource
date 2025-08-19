package com.tt.miniapp.about;

import X.C0J68;
import X.C0XNL;
import X.C483960Irf;
import X.InterfaceC473120IaB;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.route.RouteService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.avatar.DuxAvatarQueueView;
import com.bytedance.dux.widget.DuxCircleImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.about.AboutView;
import com.tt.miniapp.debug.DebugInfoUtil;
import com.tt.miniapp.debug.DebugSettingHelper;
import com.tt.miniapp.easteregg.EasterEggService;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.permission.jointauth.JointAuthorizeService;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.titlemenu.item.MenuPage;
import com.tt.miniapp.trade.MicroAppCommentOverviewModel;
import com.tt.miniapp.trade.TradeEvaluationContextService;
import com.tt.miniapp.trade.TradeEvaluationHelper;
import com.tt.miniapp.trade.TradeEvaluationLayoutV2;
import com.tt.miniapp.trade.TradeEvaluationRequestKt;
import com.tt.miniapp.trust.BdpTrustService;
import com.tt.miniapp.trust.DistrustUIType;
import com.tt.miniapp.trust.DistrustedCallback;
import com.tt.miniapp.trust.ServerGuranteeDetailDialog;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.view.MultipleTimesClickListener;
import com.tt.miniapp.view.SubPageTitleBarKt;
import com.tt.miniapp.view.ViewUtils;
import com.tt.miniapphost.util.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AboutView extends MenuPage implements LifecycleOwner, IAboutView {
    public RelativeLayout aboutTrustServiceView;
    public final LifecycleRegistry aboutViewLifecycle;
    public final String appId;
    public DuxAvatarQueueView avatarQueueView;
    public C0J68 canCommentModel;
    public List<SuffixMetaEntity.Employee> employeeList;
    public boolean hasReportedAboutViewTradeShow;
    public boolean isSaas;
    public RoundedImageView ivMiniappIcon;
    public ImageView ivMiniappInfoGoto;
    public LinearLayout lyServiceCategory;
    public LinearLayout lySubjectInformation;
    public TextView mDebugInfoView;
    public boolean officialDyAccountLynxLoading;
    public final int renderViewId;
    public TradeEvaluationContextService.DataListener<MicroAppCommentOverviewModel> tradeDataListener;
    public LinearLayout tradeEvaluationContainer;
    public TradeEvaluationLayoutV2 tradeEvaluationLayout;
    public TradeEvaluationHelper tradeHelper;
    public TextView tradeWriteCommentView;
    public TextView tvMiniappCategory;
    public TextView tvMiniappName;
    public TextView tvMiniappSummary;
    public TextView tvSubjectInfor;

    public static /* synthetic */ Object LIZ(AboutView aboutView, C0J68 c0j68, Flow flow) {
        aboutView.lambda$initTradeEvaluationLayout$0(c0j68, flow);
        return c0j68;
    }

    public boolean com_tt_miniapp_about_AboutView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuPage, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_about_AboutView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.aboutViewLifecycle;
    }

    public void reportAboutViewTradeEvaluationShown() {
        if (!this.hasReportedAboutViewTradeShow) {
            this.hasReportedAboutViewTradeShow = true;
            this.tradeHelper.reportAboutViewTradeEvaluationShown();
        }
    }

    public void closeWindow() throws Resources.NotFoundException {
        AppbrandViewWindowRoot viewWindowRoot = ((MiniAppViewService) this.bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot();
        AppbrandViewWindowBase topMenuViewWindow = viewWindowRoot.getTopMenuViewWindow();
        if (topMenuViewWindow != null) {
            viewWindowRoot.closeViewWindowWithAnim(topMenuViewWindow, UIUtils.getSlideOutAnimation(), null);
        }
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuPage
    public void onDestroy() {
        this.aboutViewLifecycle.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        ((TradeEvaluationContextService) this.bdpAppContext.getService(TradeEvaluationContextService.class)).unregisterTradeDataListener(this.tradeDataListener);
    }

    public void showEasterEggEnterChangeGuide() {
        if (DebugSettingHelper.getSpecificVersionSp(getContext()).getString(this.appId, null) != null) {
            showEasterEggEnterChangeDialog();
        } else {
            ((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).getDevelopAppList(new BdpDevelopModeService.OnGetAppListListener() { // from class: com.tt.miniapp.about.AboutView.2
                @Override // com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService.OnGetAppListListener
                public void onResult(List<String> list) {
                    if (list.contains(AboutView.this.appId)) {
                        AboutView.this.showEasterEggEnterChangeDialog();
                    } else {
                        BdpLogger.d("AboutView", "open specified version switch fail, no permission");
                    }
                }
            }, false);
        }
    }

    private void initTradeEvaluationLayout() {
        if (this.bdpAppContext == null || this.isSaas) {
            return;
        }
        this.tradeDataListener = new TradeEvaluationContextService.DataListener<MicroAppCommentOverviewModel>() { // from class: com.tt.miniapp.about.AboutView.11
            @Override // com.tt.miniapp.trade.TradeEvaluationContextService.DataListener
            public void onFailure(Throwable th) {
            }

            @Override // com.tt.miniapp.trade.TradeEvaluationContextService.DataListener
            public void onSuccess(MicroAppCommentOverviewModel microAppCommentOverviewModel) {
                AboutView.this.tradeEvaluationLayout.update(microAppCommentOverviewModel);
                if (TradeEvaluationRequestKt.canShow(microAppCommentOverviewModel)) {
                    AboutView.this.tradeEvaluationContainer.setVisibility(0);
                    AboutView.this.reportAboutViewTradeEvaluationShown();
                }
            }
        };
        TradeEvaluationContextService tradeEvaluationContextService = (TradeEvaluationContextService) this.bdpAppContext.getService(TradeEvaluationContextService.class);
        tradeEvaluationContextService.registerTradeDataListener(this.tradeDataListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tradeEvaluationLayout, new View.OnClickListener() { // from class: com.tt.miniapp.about.AboutView.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Resources.NotFoundException {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_about_AboutView$12_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_about_AboutView$12__onClick$___twin___(View view) throws Resources.NotFoundException {
                AboutView aboutView = AboutView.this;
                aboutView.tradeHelper.toDetailPage(aboutView.bdpAppContext, "about", false, "");
                AboutView.this.closeWindow();
            }

            public static void com_tt_miniapp_about_AboutView$12_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass12 anonymousClass12, View view) throws Resources.NotFoundException {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_about_AboutView$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass12, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass12.getClass().getName());
                    com_tt_miniapp_about_AboutView$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass12, view);
                }
            }

            public static void com_tt_miniapp_about_AboutView$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass12 anonymousClass12, View view) throws Resources.NotFoundException {
                String simpleName;
                anonymousClass12.com_tt_miniapp_about_AboutView$12__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass12.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.abo.AboutView$12", "com_tt_miniapp_about_AboutView$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.tradeEvaluationLayout.setTradeEvaluationHelper(this.tradeHelper);
        Chain<C0J68> chainRequestCanComment = tradeEvaluationContextService.requestCanComment();
        chainRequestCanComment.runOnMain();
        chainRequestCanComment.map(new ICnCall() { // from class: X.0J69
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                C0J68 c0j68 = (C0J68) obj;
                AboutView.LIZ(this.LIZ, c0j68, flow);
                return c0j68;
            }
        }).start();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tradeWriteCommentView, new View.OnClickListener() { // from class: com.tt.miniapp.about.AboutView.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Resources.NotFoundException {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_about_AboutView$13_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_about_AboutView$13__onClick$___twin___(View view) throws Resources.NotFoundException {
                Long l = AboutView.this.canCommentModel.LIZIZ;
                if (l != null && l.longValue() == 1) {
                    AboutView aboutView = AboutView.this;
                    if (aboutView.canCommentModel.LIZJ != null) {
                        ((RouteService) aboutView.bdpAppContext.getService(RouteService.class)).navigateTo(AboutView.this.canCommentModel.LIZJ, false, new InterfaceC473120IaB() { // from class: com.tt.miniapp.about.AboutView.13.1
                            @Override // X.InterfaceC473120IaB
                            public void onSucceed() {
                            }

                            @Override // X.InterfaceC473120IaB
                            public void onFailed(C483960Irf c483960Irf) {
                                BdpLogger.e("AboutView", "navigateTo fail", c483960Irf);
                            }
                        });
                    }
                    AboutView.this.closeWindow();
                }
                Long l2 = AboutView.this.canCommentModel.LIZIZ;
                if (l2 != null && l2.longValue() == 0) {
                    AboutView aboutView2 = AboutView.this;
                    aboutView2.tradeHelper.toDetailPage(aboutView2.bdpAppContext, "about", true, aboutView2.canCommentModel.LIZJ);
                    AboutView.this.closeWindow();
                }
            }

            public static void com_tt_miniapp_about_AboutView$13_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass13 anonymousClass13, View view) throws Resources.NotFoundException {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_about_AboutView$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass13, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass13.getClass().getName());
                    com_tt_miniapp_about_AboutView$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass13, view);
                }
            }

            public static void com_tt_miniapp_about_AboutView$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass13 anonymousClass13, View view) throws Resources.NotFoundException {
                String simpleName;
                anonymousClass13.com_tt_miniapp_about_AboutView$13__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass13.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.abo.AboutView$13", "com_tt_miniapp_about_AboutView$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public void showEasterEggEnterChangeDialog() {
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setTitle(ResUtils.getString(R.string.__res_0x7f115acc));
        builder.setContent(ResUtils.getString(R.string.__res_0x7f115acb));
        builder.showCancel(true);
        builder.setCancelColor("#00000080");
        builder.setCancelText(ResUtils.getString(R.string.__res_0x7f115ac9));
        builder.setConfirmColor("#000000FF");
        builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f115aca));
        ((BasicUiService) this.bdpAppContext.getService(BasicUiService.class)).showModal(builder.build(), new BdpShowModalCallback() { // from class: com.tt.miniapp.about.AboutView.1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onConfirmClickWithContent(String str) {
                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onShow() {
                BdpShowModalCallback.CC.$default$onShow(this);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onCancelClick() {
                BdpLogger.i("AboutView", "onCancelClick");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onConfirmClick() {
                BdpLogger.i("AboutView", "onConfirmClick");
                ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(AboutView.this.getContext(), "//function_center?enter_from=open_platform_develop_mode&enter_more_page=1");
            }
        });
    }

    private void initAboutView() {
        final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24ad, this.targetView, true);
        this.ivMiniappIcon = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nmf);
        this.tvMiniappName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nq6);
        this.tvMiniappSummary = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nrb);
        this.aboutTrustServiceView = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q1q);
        this.tradeEvaluationContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p_4_res_0x7f0a6c5c);
        this.tradeEvaluationLayout = (TradeEvaluationLayoutV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p_3_res_0x7f0a6c5b);
        this.tradeWriteCommentView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3g__res_0x7f0abf7a);
        this.lyServiceCategory = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nph);
        this.tvMiniappCategory = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xpu);
        this.lySubjectInformation = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m5x);
        this.tvSubjectInfor = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nq__res_0x7f0a5c33);
        this.ivMiniappInfoGoto = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nmh);
        this.mDebugInfoView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nlm);
        this.avatarQueueView = (DuxAvatarQueueView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q5y);
        ((BdpTrustService) BdpManager.getInst().getService(BdpTrustService.class)).handleAppDistrusted(this.bdpAppContext, "firstPage", null, DistrustUIType.ABOUT_VIEW, null, new DistrustedCallback() { // from class: com.tt.miniapp.about.AboutView.3
            @Override // com.tt.miniapp.trust.DistrustedCallback
            public void distrustedUIContent(boolean z, Boolean bool, final ArrayList<String> arrayList) {
                MetaInfo metaInfo;
                if (z && (metaInfo = AboutView.this.bdpAppContext.getAppInfo().getMetaInfo()) != null) {
                    final TrustExtra trustExtra = metaInfo.trustExtra();
                    AboutView.this.aboutTrustServiceView.setVisibility(0);
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(AboutView.this.aboutTrustServiceView, R.id.q1j);
                    if (!trustExtra.isInTrustWhiteLevel()) {
                        if (trustExtra.isInTrustBlackLevel()) {
                            imageView.setImageResource(R.drawable.__res_0x7f08470f);
                        } else {
                            imageView.setImageResource(R.drawable.__res_0x7f084716);
                        }
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(AboutView.this.aboutTrustServiceView, R.id.q1l);
                    Drawable drawable = ContextCompat.getDrawable(AboutView.this.getContext(), R.drawable.__res_0x7f084626);
                    drawable.setBounds(0, (int) com.bytedance.bdp.bdpbase.util.UIUtils.sp2Px(AboutView.this.getContext(), 0.5f), (int) com.bytedance.bdp.bdpbase.util.UIUtils.sp2Px(AboutView.this.getContext(), 12.0f), (int) com.bytedance.bdp.bdpbase.util.UIUtils.sp2Px(AboutView.this.getContext(), 12.5f));
                    textView.setCompoundDrawables(null, null, drawable, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(AboutView.this.aboutTrustServiceView, new View.OnClickListener() { // from class: com.tt.miniapp.about.AboutView.3.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            com_tt_miniapp_about_AboutView$3$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                        }

                        public void com_tt_miniapp_about_AboutView$3$1__onClick$___twin___(View view) {
                            ServerGuranteeDetailDialog.Companion.show(AboutView.this.bdpAppContext, arrayList, trustExtra);
                        }

                        public static void com_tt_miniapp_about_AboutView$3$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                com_tt_miniapp_about_AboutView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                            } else {
                                OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                                com_tt_miniapp_about_AboutView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                            }
                        }

                        public static void com_tt_miniapp_about_AboutView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                            String simpleName;
                            anonymousClass1.com_tt_miniapp_about_AboutView$3$1__onClick$___twin___(view);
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
                                CatcherTrace.reportThrowable(e, "c.tt.m.abo.AboutView$3$1", "com_tt_miniapp_about_AboutView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
        });
        addHeader(SubPageTitleBarKt.initSubPageTitleBar(getContext(), ResUtils.getString(R.string.__res_0x7f1158f7), new Function1<View, Unit>() { // from class: com.tt.miniapp.about.AboutView.4
            @Override // kotlin.jvm.functions.Function1
            public Unit invoke(View view) {
                AboutView.this.onBackPressed(100);
                return Unit.INSTANCE;
            }
        }));
        if (DebugUtil.debug() && ChannelUtil.isLocalTest()) {
            updateDebugInfo(DebugInfoUtil.INSTANCE.generateDebugInfo(this.bdpAppContext, this.renderViewId));
        }
        int i = 10;
        long j = 300;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvMiniappName, new MultipleTimesClickListener(i, j) { // from class: com.tt.miniapp.about.AboutView.5
            @Override // com.tt.miniapp.view.MultipleTimesClickListener
            public void onMultipleClick(View view) {
                if (!DebugUtil.debug() || !ChannelUtil.isLocalTest()) {
                    AboutView aboutView = AboutView.this;
                    aboutView.updateDebugInfo(DebugInfoUtil.INSTANCE.generateDebugInfo(aboutView.bdpAppContext, aboutView.renderViewId));
                }
                AboutView.this.showEasterEggEnterChangeGuide();
                DebugSettingHelper.reportEasterEggUseInfo(AboutView.this.bdpAppContext, "easter_entrust", "entrust");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.ivMiniappIcon, new MultipleTimesClickListener(i, j) { // from class: com.tt.miniapp.about.AboutView.6
            @Override // com.tt.miniapp.view.MultipleTimesClickListener
            public void onMultipleClick(View view) {
                ((EasterEggService) AboutView.this.bdpAppContext.getService(EasterEggService.class)).openEasterPage(AboutView.this.getContext(), AboutView.this.bdpAppContext);
            }
        });
        final float microAppLogoCornerRadiusRatio = BdpCustomUiConfig.getMicroAppLogoCornerRadiusRatio();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.ivMiniappIcon.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tt.miniapp.about.AboutView.7
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(AboutView.this.ivMiniappIcon.getViewTreeObserver(), this);
                ViewUtils.setImageViewStyle(AboutView.this.ivMiniappIcon, (int) (microAppLogoCornerRadiusRatio * r2.getMeasuredHeight()));
            }
        });
        this.mDebugInfoView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewGroup.getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: com.tt.miniapp.about.AboutView.8
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                AboutView.this.mRefreshLayout.setScrollTop(!viewGroup.canScrollVertically(-1));
            }
        });
        initTradeEvaluationLayout();
        initJointAuthApplicationLayout(viewGroup);
        initOfficialDyAccountLayout(viewGroup);
    }

    public void updateDebugInfo(String str) {
        this.mDebugInfoView.setText(str);
    }

    private void bindListener(final AboutInfo aboutInfo) {
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tt.miniapp.about.AboutView.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_about_AboutView$14_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_about_AboutView$14__onClick$___twin___(View view) {
                AboutView.this.openMainSubjectInfoPage(aboutInfo);
            }

            public static void com_tt_miniapp_about_AboutView$14_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass14 anonymousClass14, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_about_AboutView$14_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass14, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass14.getClass().getName());
                    com_tt_miniapp_about_AboutView$14_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass14, view);
                }
            }

            public static void com_tt_miniapp_about_AboutView$14_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass14 anonymousClass14, View view) {
                String simpleName;
                anonymousClass14.com_tt_miniapp_about_AboutView$14__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass14.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.abo.AboutView$14", "com_tt_miniapp_about_AboutView$14_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.ivMiniappInfoGoto, onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.lySubjectInformation, onClickListener);
    }

    @Override // com.tt.miniapp.about.IAboutView
    public void showTargetView(final AboutInfo aboutInfo) {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.about.AboutView.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AboutView.this.showAboutView(aboutInfo);
            }
        });
        bindListener(aboutInfo);
    }

    private void initJointAuthApplicationLayout(ViewGroup viewGroup) {
        final View viewCreateJointAuthAppView;
        if (!this.isSaas && (viewCreateJointAuthAppView = ((JointAuthorizeService) this.bdpAppContext.getService(JointAuthorizeService.class)).createJointAuthAppView()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p_k_res_0x7f0a6c48);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.about.AboutView.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_about_AboutView$9_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_about_AboutView$9__onClick$___twin___(View view) {
                    BdpAppContext bdpAppContext = AboutView.this.bdpAppContext;
                    Event.builder("mp_united_auth_entrance_click", bdpAppContext, bdpAppContext.getAppInfo().getSchemeInfo(), AboutView.this.bdpAppContext.getAppInfo().getMetaInfo()).flush();
                    ((MiniAppViewService) AboutView.this.bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().navigateToMenuItemView(new JointAuthAppPageView(AboutView.this.bdpAppContext, viewCreateJointAuthAppView));
                }

                public static void com_tt_miniapp_about_AboutView$9_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass9 anonymousClass9, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_about_AboutView$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass9, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass9.getClass().getName());
                        com_tt_miniapp_about_AboutView$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass9, view);
                    }
                }

                public static void com_tt_miniapp_about_AboutView$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass9 anonymousClass9, View view) {
                    String simpleName;
                    anonymousClass9.com_tt_miniapp_about_AboutView$9__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass9.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.abo.AboutView$9", "com_tt_miniapp_about_AboutView$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public void openMainSubjectInfoPage(AboutInfo aboutInfo) {
        String str = aboutInfo.name;
        if (!aboutInfo.is_corp) {
            getContext().getString(R.string.__res_0x7f110cc4);
        }
        ((MiniAppViewService) this.bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().navigateToMenuItemView(new MicroAppSubjectInfoView(this.bdpAppContext, aboutInfo));
        AboutReporter.INSTANCE.reportAboutClick(this.bdpAppContext, str);
    }

    public AboutView(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.aboutViewLifecycle = new LifecycleRegistry(this);
        this.officialDyAccountLynxLoading = false;
        this.hasReportedAboutViewTradeShow = false;
        this.isSaas = ((BdpSaasService) BdpManager.getInst().getService(BdpSaasService.class)).isSaas();
        this.appId = bdpAppContext.getAppInfo().getAppId();
        if (bdpAppContext.getAppInfo().isInteractGame()) {
            this.renderViewId = 0;
        } else {
            this.renderViewId = ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getCurrentWebViewId();
        }
        this.tradeHelper = new TradeEvaluationHelper(bdpAppContext);
        initAboutView();
        ((AboutService) bdpAppContext.getService(AboutService.class)).getAndShowAboutInfo(getContext(), this.appId, this, bdpAppContext, Boolean.TRUE);
        this.aboutViewLifecycle.setCurrentState(Lifecycle.State.CREATED);
    }

    private void initOfficialDyAccountLayout(ViewGroup viewGroup) {
        if (this.isSaas) {
            return;
        }
        final SuffixMetaEntity suffixMetaEntity = ((SuffixMetaServiceInterface) this.bdpAppContext.getService(SuffixMetaServiceInterface.class)).get();
        List<SuffixMetaEntity.Employee> employeeList = parseEmployeeList(suffixMetaEntity.employeeListJson);
        this.employeeList = employeeList;
        if (employeeList != null && !employeeList.isEmpty()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p_r_res_0x7f0a6c4f);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q1h);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            textView.setText(OfficialDyAccountPageHelper.INSTANCE.getTitle());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.about.AboutView.10
                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_about_AboutView$10_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_about_AboutView$10__onClick$___twin___(View view) throws JSONException {
                    AboutView aboutView = AboutView.this;
                    if (!aboutView.officialDyAccountLynxLoading) {
                        aboutView.officialDyAccountLynxLoading = true;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("employee_list", suffixMetaEntity.employeeListJson);
                            jSONObject.put("official_account_enter_from", "app_profile");
                            jSONObject.put("mp_id", AboutView.this.appId);
                            jSONObject.put("mp_name", AboutView.this.bdpAppContext.getAppInfo().getAppName());
                            ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).openMiniAppDynamicContainer(AboutView.this.bdpAppContext, new StartUpParam("official_dy_account_page", "lynx_popup", "app", OfficialDyAccountPageHelper.INSTANCE.getSchema(), null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), false), new IBulletLifecycleListener() { // from class: com.tt.miniapp.about.AboutView.10.1
                                @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
                                public void onOpen() {
                                    BdpLogger.i("AboutView", "bullet onOpen");
                                }

                                @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
                                public void onLoadSuccess(String str) {
                                    BdpLogger.i("AboutView", "bullet onLoadSuccess");
                                }

                                @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
                                public void onClose(String str) {
                                    BdpLogger.i("AboutView", "bullet onClose");
                                    AboutView.this.officialDyAccountLynxLoading = false;
                                }

                                @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
                                public void onLoadFailed(String str) {
                                    BdpLogger.i("AboutView", "bullet onLoadFailed");
                                    AboutView.this.officialDyAccountLynxLoading = false;
                                }

                                @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
                                public void onLoadFailed(Throwable th) {
                                    BdpLogger.i("AboutView", "bullet onLoadFailed");
                                    AboutView.this.officialDyAccountLynxLoading = false;
                                }
                            });
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.abo.AboutView$10", "com_tt_miniapp_about_AboutView$10__onClick$___twin___", "org/json/JSONException", ProfileManager.VERSION);
                            BdpLogger.e("AboutView", e);
                        }
                    } else {
                        BdpLogger.d("AboutView", "user repeat opening when bullet loading");
                    }
                    InnerEventHelper.mpOfficialAccountClick(AboutView.this.bdpAppContext, "app_profile");
                }

                public static void com_tt_miniapp_about_AboutView$10_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass10 anonymousClass10, View view) throws JSONException {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_about_AboutView$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass10, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass10.getClass().getName());
                        com_tt_miniapp_about_AboutView$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass10, view);
                    }
                }

                public static void com_tt_miniapp_about_AboutView$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass10 anonymousClass10, View view) throws JSONException {
                    String simpleName;
                    anonymousClass10.com_tt_miniapp_about_AboutView$10__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass10.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.abo.AboutView$10", "com_tt_miniapp_about_AboutView$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            InnerEventHelper.mpOfficialAccountShow(this.bdpAppContext, "app_profile");
        }
    }

    public static List<SuffixMetaEntity.Employee> parseEmployeeList(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            try {
                if (!str.trim().isEmpty()) {
                    JSONArray jSONArray = new JSONArray(str);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        SuffixMetaEntity.Employee employee = new SuffixMetaEntity.Employee();
                        employee.order = jSONObjectOptJSONObject.optInt("order", Integer.MIN_VALUE);
                        employee.avatar = jSONObjectOptJSONObject.optString("avatar");
                        employee.followCount = jSONObjectOptJSONObject.optInt("follow_count", Integer.MIN_VALUE);
                        employee.nickName = jSONObjectOptJSONObject.optString("nickname");
                        employee.awemeUid = jSONObjectOptJSONObject.optInt("aweme_uid", Integer.MIN_VALUE);
                        employee.certType = jSONObjectOptJSONObject.optInt("cert_type", Integer.MIN_VALUE);
                        employee.awemeShortId = jSONObjectOptJSONObject.optString("aweme_short_id");
                        employee.secUid = jSONObjectOptJSONObject.optString("sec_uid");
                        arrayList.add(employee);
                    }
                }
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.abo.abo1", "paemp1li", "java/lang/NullPointerException", ProfileManager.VERSION);
                BdpLogger.e("AboutView", e);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.abo.abo1", "paemp1li", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("AboutView", e2);
                return arrayList;
            }
        }
        return arrayList;
    }

    public void showAboutView(AboutInfo aboutInfo) {
        if (!TextUtils.isEmpty(aboutInfo.icon)) {
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(aboutInfo.icon));
            bdpLoadImageOptions.into(this.ivMiniappIcon);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        } else {
            this.ivMiniappIcon.setImageDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f08465f));
        }
        if (!TextUtils.isEmpty(aboutInfo.name)) {
            this.tvMiniappName.setText(aboutInfo.name);
        }
        if (!TextUtils.isEmpty(aboutInfo.summary)) {
            this.tvMiniappSummary.setText(aboutInfo.summary);
        }
        if (!TextUtils.isEmpty(aboutInfo.service_category)) {
            this.lyServiceCategory.setVisibility(0);
            this.tvMiniappCategory.setText(aboutInfo.service_category);
        }
        if (aboutInfo.is_corp && !TextUtils.isEmpty(aboutInfo.corp_name)) {
            this.tvSubjectInfor.setText(aboutInfo.corp_name);
        } else if (!aboutInfo.is_corp && !TextUtils.isEmpty(aboutInfo.id_name)) {
            this.tvSubjectInfor.setText(ResUtils.getString(R.string.__res_0x7f110cc4));
        }
        List<SuffixMetaEntity.Employee> list = this.employeeList;
        if (list != null && !list.isEmpty()) {
            int iMin = Math.min(this.employeeList.size(), 3);
            this.avatarQueueView.configAvatarSize(DuxAvatar.AvatarSize.DP_24, iMin);
            for (int i = 0; i < iMin; i++) {
                try {
                    final DuxCircleImageView contentImageView = this.avatarQueueView.getAvatars().get((iMin - i) - 1).getContentImageView();
                    BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(Uri.parse(this.employeeList.get(i).avatar));
                    bdpLoadImageOptions2.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.tt.miniapp.about.AboutView.15
                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                        public void onFail(Exception exc) {
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                        public void onSuccess() {
                            DuxCircleImageView duxCircleImageView = contentImageView;
                            duxCircleImageView.setImageDrawable(duxCircleImageView.getDrawable());
                        }
                    });
                    bdpLoadImageOptions2.into(contentImageView);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions2);
                } catch (IndexOutOfBoundsException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.abo.abo1", "sabo2v", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                    BdpLogger.e("AboutView", e);
                }
            }
        }
    }

    public static boolean com_tt_miniapp_about_AboutView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AboutView aboutView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(aboutView.com_tt_miniapp_about_AboutView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, aboutView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.abo.abo1", "com_tt_miniapp_about_AboutView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private /* synthetic */ Object lambda$initTradeEvaluationLayout$0(C0J68 c0j68, Flow flow) {
        long jLongValue;
        if (c0j68 != null && c0j68.LIZ) {
            this.canCommentModel = c0j68;
            Long l = c0j68.LIZLLL;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (this.tradeHelper.getStartTime(this.bdpAppContext) >= jLongValue) {
                this.tradeWriteCommentView.setVisibility(0);
            }
            this.tradeEvaluationContainer.setVisibility(0);
            return c0j68;
        }
        this.tradeWriteCommentView.setVisibility(8);
        return c0j68;
    }
}

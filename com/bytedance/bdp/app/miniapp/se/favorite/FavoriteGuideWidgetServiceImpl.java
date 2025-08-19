package com.bytedance.bdp.app.miniapp.se.favorite;

import X.AbstractC491790JAg;
import X.C475990Ieo;
import X.C491770JAe;
import X.C491800JAh;
import X.InterfaceC487050Iwe;
import X.InterfaceC491960JAx;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS48S0100000_11;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteEvent;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.ApiResult;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.favorite.FavoriteGuideModel;
import com.tt.miniapp.favorite.FavoriteGuideWidgetService;
import com.tt.miniapp.thread.ThreadUtil;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class FavoriteGuideWidgetServiceImpl extends FavoriteGuideWidgetService {
    public C491800JAh mBarView;
    public C491770JAe mTipView;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.tt.miniapp.favorite.FavoriteGuideWidgetService
    public void dismissAll() {
        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JAv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismissTip();
                this.a.dismissBar();
            }
        });
    }

    public void dismissBar() {
        C491800JAh c491800JAh = this.mBarView;
        if (c491800JAh != null) {
            c491800JAh.LIZIZ(false);
            this.mBarView = null;
        }
    }

    public void dismissTip() {
        C491770JAe c491770JAe = this.mTipView;
        if (c491770JAe != null) {
            c491770JAe.LIZIZ(false);
            this.mTipView = null;
        }
    }

    public void addMiniAppToFavoriteListFail() {
        FavoriteEvent.LIZ(getAppContext(), false);
        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JAW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((FavoriteUtils) this.a.getAppContext().getService(FavoriteUtils.class)).onCollectFailed(this.a.getAppContext().getApplicationContext().getString(R.string.__res_0x7f110c95));
            }
        });
    }

    public void doAddMiniAppToFavoriteList() {
        String appId = getAppContext().getAppInfo().getAppId();
        FavoriteRequester favoriteRequester = new FavoriteRequester(getAppContext());
        if (appId == null) {
            appId = "";
        }
        Chain<NetResult<C475990Ieo>> chainLIZLLL = favoriteRequester.LIZLLL(appId);
        chainLIZLLL.onLifecycleOnlyDestroy(getAppContext());
        Chain<N> map = chainLIZLLL.map((ICnCall<NetResult<C475990Ieo>, N>) new ICnCall<NetResult<C475990Ieo>, Boolean>() { // from class: X.0JAO
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Boolean call(NetResult<C475990Ieo> netResult, Flow flow) {
                C475990Ieo c475990Ieo = netResult.data;
                if (c475990Ieo != null) {
                    this.LIZ.addMiniAppToFavoriteListSuccess(c475990Ieo.LIZ.LIZ);
                    return Boolean.TRUE;
                }
                this.LIZ.addMiniAppToFavoriteListFail();
                return Boolean.FALSE;
            }
        });
        map.runOnMain();
        map.map((ICnCall<N, N>) new ICnCall<Boolean, Object>() { // from class: X.0JAq
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Boolean bool, Flow flow) {
                if (bool.booleanValue()) {
                    this.LIZ.dismissAll();
                    return null;
                }
                return null;
            }
        }).start(null);
    }

    public FavoriteGuideWidgetServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public void addMiniAppToFavoriteListSuccess(final boolean z) {
        FavoriteEvent.LIZ(getAppContext(), true);
        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JAn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("FavoriteGuideWidget", "addMiniAppToFavoriteList", "firstFavorite");
                }
                ((FavoriteUtils) this.b.getAppContext().getService(FavoriteUtils.class)).onCollectSucceed(z, this.b.getAppContext().getApplicationContext().getString(R.string.__res_0x7f110c98));
            }
        });
    }

    @Override // com.tt.miniapp.favorite.FavoriteGuideWidgetService
    public void dismissFavoriteGuide(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    dismissBar();
                    return;
                }
                return;
            }
            dismissTip();
            return;
        }
        dismissAll();
    }

    public void addMiniAppToFavoriteList(final Activity activity) {
        if (((UserInfoManager) getAppContext().getService(UserInfoManager.class)).isLogin()) {
            doAddMiniAppToFavoriteList();
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("key_favorite_login_flag", "");
        ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginHostClient(activity, new InterfaceC487050Iwe() { // from class: X.0JAd
            @Override // X.InterfaceC487050Iwe
            public final void LIZJ() {
            }

            @Override // X.InterfaceC487050Iwe
            public final void onLoginUnSupport() {
            }

            @Override // X.InterfaceC487050Iwe
            public final void onLoginWhenBackground() {
            }

            @Override // X.InterfaceC487050Iwe
            public final void onLoginSuccess(BdpUserInfo bdpUserInfo) {
                this.LIZIZ.doAddMiniAppToFavoriteList();
            }

            @Override // X.InterfaceC487050Iwe
            public final void onLoginFail(String str) {
                FavoriteEvent.LIZ(this.LIZIZ.getAppContext(), false);
                ((BasicUiService) this.LIZIZ.getAppContext().getService(BasicUiService.class)).showToast(((BdpCollectService) BdpManager.getInst().getService(BdpCollectService.class)).getBdpCollectShowInfo(activity, false).getLoginHintText());
            }
        }, map, false, null);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0JAf] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0JAu] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0JAg, X.0JAh] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0JAe, X.0JAg] */
    @Override // com.tt.miniapp.favorite.FavoriteGuideWidgetService
    public ApiResult show(final Activity activity, final FavoriteGuideModel favoriteGuideModel) throws Throwable {
        ApiResult apiResultCheckCommonLimit = ((FavoriteUtils) getAppContext().getService(FavoriteUtils.class)).checkCommonLimit();
        if (!apiResultCheckCommonLimit.success) {
            return apiResultCheckCommonLimit;
        }
        if (((FavoriteUtils) getAppContext().getService(FavoriteUtils.class)).isFeedScene()) {
            return ApiResult.fail("launch from feed not support favorites tip");
        }
        if ("tip".equals(favoriteGuideModel.type)) {
            final ?? r1 = new InterfaceC491960JAx() { // from class: X.0JAu
                @Override // X.InterfaceC491960JAx
                public final Activity getActivity() {
                    return activity;
                }

                @Override // X.InterfaceC491960JAx
                public final void onClickAddButton() {
                    this.LIZIZ.addMiniAppToFavoriteList(activity);
                }

                @Override // X.InterfaceC491960JAx
                public final void onDismiss() {
                    this.LIZIZ.mTipView = null;
                }
            };
            final BdpAppContext appContext = getAppContext();
            ?? r2 = new AbstractC491790JAg(appContext, favoriteGuideModel, r1) { // from class: X.0JAe
                @Override // X.AbstractC491790JAg
                public final int LJ() {
                    return R.layout.__res_0x7f0d24dc;
                }

                @Override // X.AbstractC491790JAg
                public final int LJI() {
                    return 53;
                }

                @Override // X.AbstractC491790JAg
                public final boolean LJIIIZ() {
                    return true;
                }

                @Override // X.AbstractC491790JAg
                public final FavoriteService.Type LIZLLL() {
                    return FavoriteService.Type.DeveloperTop;
                }

                @Override // X.AbstractC491790JAg
                public final void LJIIJJI() throws Throwable {
                    super.LJIIJJI();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJ, new ACListenerS40S0100000_2(this, 1031));
                }

                @Override // X.AbstractC491790JAg
                public final ApiResult LIZ() {
                    if (!LJIIL()) {
                        return ApiResult.fail("invalid toolbar position");
                    }
                    return super.LIZ();
                }

                @Override // X.AbstractC491790JAg
                public final int LJII() throws Resources.NotFoundException {
                    int dimensionPixelSize = this.LIZLLL.getActivity().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07078b);
                    LJIIL();
                    return dimensionPixelSize;
                }

                public final boolean LJIIL() {
                    ImageView moreIcon;
                    try {
                        moreIcon = ((BdpTitleBarService) this.LIZ.getService(BdpTitleBarService.class)).getTopTitleBar().getMoreIcon();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fav3.fav7", "getMoreView", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("FavoriteGuideTipView", "getMoreView", e);
                        moreIcon = null;
                    }
                    Rect rect = new Rect();
                    if (moreIcon != null && moreIcon.getGlobalVisibleRect(rect)) {
                        return true;
                    }
                    return false;
                }

                @Override // X.AbstractC491790JAg
                public final int LJIIIIZZ() throws Resources.NotFoundException {
                    int dimensionPixelSize = 0;
                    try {
                        BdpTitleBar topTitleBar = ((BdpTitleBarService) this.LIZ.getService(BdpTitleBarService.class)).getTopTitleBar();
                        Rect rect = new Rect();
                        if (topTitleBar != null && topTitleBar.getGlobalVisibleRect(rect)) {
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(topTitleBar, iArr);
                            int measuredHeight = topTitleBar.getMeasuredHeight();
                            dimensionPixelSize = (iArr[1] + measuredHeight) - this.LIZLLL.getActivity().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07078c);
                            return dimensionPixelSize;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fav3.fav7", "gtip1topmar2", "java/lang/Exception", ProfileManager.VERSION);
                        Object[] objArr = new Object[2];
                        objArr[dimensionPixelSize] = "getTipTopMargin";
                        objArr[1] = e;
                        BdpLogger.e("FavoriteGuideTipView", objArr);
                    }
                    return dimensionPixelSize;
                }
            };
            ApiResult apiResultLIZ = r2.LIZ();
            if (apiResultLIZ.success) {
                dismissTip();
                r2.LJIIJJI();
                this.mTipView = r2;
                return ApiResult.success();
            }
            return apiResultLIZ;
        }
        ?? r22 = new AbstractC491790JAg(getAppContext(), favoriteGuideModel, new InterfaceC491960JAx() { // from class: X.0JAf
            @Override // X.InterfaceC491960JAx
            public final Activity getActivity() {
                return activity;
            }

            @Override // X.InterfaceC491960JAx
            public final void onDismiss() {
                this.LIZIZ.mBarView = null;
            }

            @Override // X.InterfaceC491960JAx
            public final void onClickAddButton() {
                BdpAppContext appContext2 = this.LIZIZ.getAppContext();
                FavoriteService.Type type = FavoriteService.Type.DeveloperBottom;
                Event.Builder builder = Event.builder("mp_collection_guidance_click", appContext2, null, null);
                builder.kv("type", type.getType());
                builder.flush();
                this.LIZIZ.addMiniAppToFavoriteList(activity);
            }
        }) { // from class: X.0JAh
            @Override // X.AbstractC491790JAg
            public final int LJ() {
                return R.layout.__res_0x7f0d24db;
            }

            @Override // X.AbstractC491790JAg
            public final int LJI() {
                return 81;
            }

            @Override // X.AbstractC491790JAg
            public final int LJII() {
                return 0;
            }

            @Override // X.AbstractC491790JAg
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // X.AbstractC491790JAg
            public final FavoriteService.Type LIZLLL() {
                return FavoriteService.Type.DeveloperBottom;
            }

            @Override // X.AbstractC491790JAg
            public final int LJIIIIZZ() {
                int i;
                if ("overtab".equals(this.LIZIZ.position)) {
                    i = R.dimen.__res_0x7f070789;
                } else {
                    i = R.dimen.__res_0x7f070788;
                }
                return this.LIZLLL.getActivity().getResources().getDimensionPixelSize(i);
            }

            @Override // X.AbstractC491790JAg
            public final void LJIIJ() {
                super.LJIIJ();
                View view = this.LJ;
                if (view != null) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(Math.min(view.getMeasuredWidth(), (int) UIUtils.dip2Px(view.getContext(), 343.0f)), -2));
                }
            }

            @Override // X.AbstractC491790JAg
            public final void LJIIJJI() throws Throwable {
                super.LJIIJJI();
                RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.a1d);
                roundedImageView.setBorderColor(ResUtils.getColor(this.LJ.getContext(), R.color.__res_0x7f061303));
                roundedImageView.setCornerRadius(DensityUtil.dip2px(this.LJ.getContext(), 6.0f));
                roundedImageView.setBorderWidth(1.0f);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.kj);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS48S0100000_11(this, 1));
                try {
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(this.LIZ.getAppInfo().getIcon()));
                    bdpLoadImageOptions.placeholder(R.drawable.__res_0x7f0809d2);
                    bdpLoadImageOptions.error(R.drawable.__res_0x7f0809d2);
                    bdpLoadImageOptions.into(roundedImageView);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.LIZLLL.getActivity(), bdpLoadImageOptions);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fav3.fav9", "loappic", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("FavoriteGuideBarView", "loadAppIcon", e);
                }
                try {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(this.LIZLLL.getActivity().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07078a));
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveColor()));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
                } catch (Resources.NotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.fav3.fav9", "seabutba", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    BdpLogger.e("FavoriteGuideBarView", "setAddButtonBackground", e2);
                }
            }
        };
        ApiResult apiResultLIZ2 = r22.LIZ();
        if (apiResultLIZ2.success) {
            dismissBar();
            r22.LJIIJJI();
            this.mBarView = r22;
            return ApiResult.success();
        }
        return apiResultLIZ2;
    }
}

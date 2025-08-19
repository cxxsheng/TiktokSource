package com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice;

import X.AbstractC491830JAk;
import X.C0HV1;
import X.C0IZ9;
import X.C0J9U;
import X.C0JBM;
import X.C0JBN;
import X.C473260IaP;
import X.C491740JAb;
import X.C491840JAl;
import X.C491850JAm;
import X.C491870JAo;
import X.C491900JAr;
import X.InterfaceC487020Iwb;
import X.InterfaceC491970JAy;
import X.SharedPreferencesC490270J4k;
import X.SharedPreferencesEditorC490300J4n;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS48S0100000_11;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectService;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnFavoriteStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AddCollectModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.favorite.CollectionDialog;
import com.minigame.merge.miniapp.favorite.CollectionToast;
import com.minigame.merge.miniapp.favorite.FavoriteRequester;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsBridge;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class FavoriteGuideWidget extends ContextService<BdpAppContext> {
    public BdpAppContext bdpContext;
    public ServiceCallback favoriteHandler;
    public C491840JAl mBarView;
    public Callback mCallback;
    public C491850JAm mTipView;
    public String sPreloadImage;

    public interface Callback {
        Activity getActivity();

        boolean isGame();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void dismissAllFavoriteGuide() {
        dismissFavoriteGuide(0);
    }

    public void dismissAll() {
        C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                FavoriteGuideWidget.this.dismissTip();
                FavoriteGuideWidget.this.dismissBar();
            }
        }, true);
    }

    public void dismissBar() {
        C491840JAl c491840JAl = this.mBarView;
        if (c491840JAl != null) {
            c491840JAl.LIZIZ(false);
            this.mBarView = null;
        }
    }

    public void dismissTip() {
        C491850JAm c491850JAm = this.mTipView;
        if (c491850JAm != null) {
            c491850JAm.LIZIZ(false);
            this.mTipView = null;
        }
    }

    public void addMiniAppToFavoriteListFail() {
        C0JBM.LIZIZ(getAppContext(), false);
        C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                ((FavoriteUtils) FavoriteGuideWidget.this.getAppContext().getService(FavoriteUtils.class)).onCollectFailed(FavoriteGuideWidget.this.getAppContext().getApplicationContext().getResources().getString(R.string.__res_0x7f11599f));
            }
        }, true);
    }

    public void addMiniAppToFavoriteList() throws NoSuchAlgorithmException {
        if (((UserInfoManager) getAppContext().getService(UserInfoManager.class)).isLogin()) {
            doAddMiniAppToFavoriteList();
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("key_favorite_login_flag", "");
        final Activity activity = this.mCallback.getActivity();
        ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginHostClient(activity, new InterfaceC487020Iwb() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.4
            @Override // X.InterfaceC487020Iwb
            public void onLoginUnSupport() {
            }

            @Override // X.InterfaceC487020Iwb
            public void onLoginWhenBackground() {
            }

            @Override // X.InterfaceC487020Iwb
            public void onTriggerHostClientLogin(String str) {
            }

            @Override // X.InterfaceC487020Iwb
            public void onLoginSuccess(BdpUserInfo bdpUserInfo) throws NoSuchAlgorithmException {
                FavoriteGuideWidget.this.doAddMiniAppToFavoriteList();
            }

            @Override // X.InterfaceC487020Iwb
            public void onLoginFail(String str) {
                C0JBM.LIZIZ(FavoriteGuideWidget.this.getAppContext(), false);
                ((BasicUiService) FavoriteGuideWidget.this.getAppContext().getService(BasicUiService.class)).showToast(((BdpGameCollectService) BdpManager.getInst().getService(BdpGameCollectService.class)).getBdpCollectShowInfo(activity, FavoriteGuideWidget.this.mCallback.isGame()).getLoginHintText());
            }
        }, map, false, null);
    }

    public void doAddMiniAppToFavoriteList() throws NoSuchAlgorithmException {
        String str;
        final String appId = getAppContext().getAppInfo().getAppId();
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(this.bdpContext.getApplicationContext(), "CollectDialogCount");
        String strLIZIZ = C0HV1.LIZIZ(((UserInfoManager) this.bdpContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJI);
        int i = sharedPreferencesC490270J4kLIZJ.getInt(strLIZIZ, 0);
        if (i < 3) {
            SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4kLIZJ.edit();
            sharedPreferencesEditorC490300J4n.putInt(strLIZIZ, i + 1);
            sharedPreferencesEditorC490300J4n.apply();
            if (this.sPreloadImage != null) {
                CollectionDialog collectionDialog = new CollectionDialog(new C0JBN() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.5
                    @Override // X.C0JBN
                    public void onClickClose() {
                        FavoriteRequester favoriteRequester = new FavoriteRequester(FavoriteGuideWidget.this.getAppContext());
                        String str2 = appId;
                        if (str2 == null) {
                            str2 = "";
                        }
                        Chain<N> map = favoriteRequester.LIZ(str2).map((ICnCall<NetResult<AddCollectModel>, N>) new ICnCall<NetResult<AddCollectModel>, Boolean>() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.5.2
                            @Override // com.bytedance.bdp.appbase.chain.ICnCall
                            public Boolean call(NetResult<AddCollectModel> netResult, Flow flow) {
                                if (netResult.data != null) {
                                    SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                                    Boolean bool = Boolean.TRUE;
                                    sandboxJsonObject.put("isFavorited", bool);
                                    ServiceCallback serviceCallback = FavoriteGuideWidget.this.favoriteHandler;
                                    if (serviceCallback != null) {
                                        serviceCallback.callBack(sandboxJsonObject);
                                    }
                                    return bool;
                                }
                                FavoriteGuideWidget.this.addMiniAppToFavoriteListFail();
                                return Boolean.FALSE;
                            }
                        });
                        map.onLifecycleOnlyDestroy(FavoriteGuideWidget.this.getAppContext());
                        map.runOnMain();
                        map.map((ICnCall<N, N>) new ICnCall<Boolean, Object>() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.5.1
                            @Override // com.bytedance.bdp.appbase.chain.ICnCall
                            public Object call(Boolean bool, Flow flow) {
                                if (bool.booleanValue()) {
                                    FavoriteGuideWidget.this.dismissAll();
                                    return null;
                                }
                                return null;
                            }
                        }).start();
                    }

                    @Override // X.C0JBN
                    public boolean onClickExit() {
                        Activity currentActivity = FavoriteGuideWidget.this.bdpContext.getCurrentActivity();
                        if (currentActivity != null) {
                            ((FavoriteUtils) FavoriteGuideWidget.this.bdpContext.getService(FavoriteUtils.class)).clickRemoveMiniAppFromFavoriteList(currentActivity, appId, false).start();
                        }
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("isFavorited", Boolean.FALSE);
                        ServiceCallback serviceCallback = FavoriteGuideWidget.this.favoriteHandler;
                        if (serviceCallback != null) {
                            serviceCallback.callBack(sandboxJsonObject);
                        }
                        return false;
                    }

                    @Override // X.C0JBN
                    public void onClickIKnow() {
                        FavoriteRequester favoriteRequester = new FavoriteRequester(FavoriteGuideWidget.this.getAppContext());
                        String str2 = appId;
                        if (str2 == null) {
                            str2 = "";
                        }
                        Chain<N> map = favoriteRequester.LIZ(str2).map((ICnCall<NetResult<AddCollectModel>, N>) new ICnCall<NetResult<AddCollectModel>, Boolean>() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.5.4
                            @Override // com.bytedance.bdp.appbase.chain.ICnCall
                            public Boolean call(NetResult<AddCollectModel> netResult, Flow flow) {
                                if (netResult.data != null) {
                                    SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                                    Boolean bool = Boolean.TRUE;
                                    sandboxJsonObject.put("isFavorited", bool);
                                    ServiceCallback serviceCallback = FavoriteGuideWidget.this.favoriteHandler;
                                    if (serviceCallback != null) {
                                        serviceCallback.callBack(sandboxJsonObject);
                                    }
                                    return bool;
                                }
                                FavoriteGuideWidget.this.addMiniAppToFavoriteListFail();
                                return Boolean.FALSE;
                            }
                        });
                        map.onLifecycleOnlyDestroy(FavoriteGuideWidget.this.getAppContext());
                        map.runOnMain();
                        map.map((ICnCall<N, N>) new ICnCall<Boolean, Object>() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.5.3
                            @Override // com.bytedance.bdp.appbase.chain.ICnCall
                            public Object call(Boolean bool, Flow flow) {
                                if (bool.booleanValue()) {
                                    FavoriteGuideWidget.this.dismissAll();
                                    return null;
                                }
                                return null;
                            }
                        }).start();
                    }
                }, this.bdpContext, 5, this.sPreloadImage);
                Activity currentActivity = this.bdpContext.getCurrentActivity();
                if (currentActivity != null) {
                    collectionDialog.show((FragmentActivity) currentActivity);
                    return;
                }
                return;
            }
        }
        FavoriteRequester favoriteRequester = new FavoriteRequester(getAppContext());
        if (appId == null) {
            str = "";
        } else {
            str = appId;
        }
        Chain<N> map = favoriteRequester.LIZ(str).map(new ICnCall() { // from class: X.0JAw
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                return this.LIZ.lambda$doAddMiniAppToFavoriteList$0(appId, (NetResult) obj, flow);
            }
        });
        map.onLifecycleOnlyDestroy(getAppContext());
        map.runOnMain();
        map.map((ICnCall<N, N>) new ICnCall() { // from class: X.0JB0
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                return this.LIZ.lambda$doAddMiniAppToFavoriteList$1((Boolean) obj, flow);
            }
        }).start();
    }

    public void registerCallback(Callback callback) {
        this.mCallback = callback;
    }

    public FavoriteGuideWidget(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.bdpContext = bdpAppContext;
    }

    private C491740JAb showCustomize(C491900JAr c491900JAr) throws NoSuchAlgorithmException {
        addMiniAppToFavoriteList();
        return new C491740JAb(true, "");
    }

    private void addMiniAppToFavoriteListSuccess(final boolean z) {
        C0JBM.LIZIZ(getAppContext(), true);
        C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AppBrandLogger.d("FavoriteGuideWidget", "addMiniAppToFavoriteList", "firstFavorite");
                FavoriteGuideWidget.this.onCollectSucceed(z, FavoriteGuideWidget.this.getAppContext().getApplicationContext().getResources().getString(R.string.__res_0x7f1159a6));
            }
        }, true);
    }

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

    private void notifyCollectResult(final boolean z) {
        String str;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_collect_result", getAppContext(), null, null);
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        c473260IaPLIZ.LIZ.kv("result_type", str);
        c473260IaPLIZ.LIZ();
        JsRuntime orNull = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        if (orNull != null) {
            final JsBridge jsBridge = orNull.jsBridge;
            C0J9U.LIZIZ(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    IApiRuntimeBase jSCoreApiRuntime = jsBridge.getJSCoreApiRuntime();
                    OnFavoriteStateChangeApiInvokeParamBuilder onFavoriteStateChangeApiInvokeParamBuilderCreate = OnFavoriteStateChangeApiInvokeParamBuilder.create();
                    if (jSCoreApiRuntime != null) {
                        onFavoriteStateChangeApiInvokeParamBuilderCreate.isFavorited(Boolean.valueOf(z));
                        jSCoreApiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(jSCoreApiRuntime, "onFavoriteStateChange", onFavoriteStateChangeApiInvokeParamBuilderCreate.build()).build());
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0JAk, X.0JAl] */
    private C491740JAb showBar(final C491900JAr c491900JAr) throws Throwable {
        final BdpAppContext appContext = getAppContext();
        final InterfaceC491970JAy interfaceC491970JAy = new InterfaceC491970JAy() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.1
            @Override // X.InterfaceC491970JAy
            public void onClickAddButton() throws NoSuchAlgorithmException {
                FavoriteGuideWidget.this.addMiniAppToFavoriteList();
            }

            @Override // X.InterfaceC491970JAy
            public void onDismiss() {
                FavoriteGuideWidget.this.mBarView = null;
            }

            @Override // X.InterfaceC491970JAy
            public Activity getActivity() {
                return FavoriteGuideWidget.this.mCallback.getActivity();
            }

            public boolean isGame() {
                return FavoriteGuideWidget.this.mCallback.isGame();
            }
        };
        ?? r2 = new AbstractC491830JAk(appContext, c491900JAr, interfaceC491970JAy) { // from class: X.0JAl
            @Override // X.AbstractC491830JAk
            public final int LIZLLL() {
                return R.layout.__res_0x7f0d2585;
            }

            @Override // X.AbstractC491830JAk
            public final int LJI() {
                return 81;
            }

            @Override // X.AbstractC491830JAk
            public final int LJII() {
                return 0;
            }

            @Override // X.AbstractC491830JAk
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // X.AbstractC491830JAk
            public final int LJIIIIZZ() {
                int i;
                if ("overtab".equals(this.LIZIZ.LIZJ)) {
                    i = R.dimen.__res_0x7f070789;
                } else {
                    i = R.dimen.__res_0x7f070788;
                }
                return this.LIZ.getApplicationContext().getResources().getDimensionPixelSize(i);
            }

            @Override // X.AbstractC491830JAk
            public final void LJIIJ() {
                View view = this.LJ;
                if (view != null) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    view.getContext();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(Math.min(view.getMeasuredWidth(), (int) C496360JRv.LIZIZ(343.0f)), -2));
                }
            }

            @Override // X.AbstractC491830JAk
            public final void LJIIJJI() throws Throwable {
                super.LJIIJJI();
                RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.qtw);
                roundedImageView.setBorderColor(ResUtils.getColor(this.LJ.getContext(), R.color.__res_0x7f061303));
                roundedImageView.setCornerRadius(C492840JEh.LIZ(this.LJ.getContext(), 6.0f));
                roundedImageView.setBorderWidth(1.0f);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.kj);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS48S0100000_11(this, 15));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.cya), new ACListenerS40S0100000_2(this, 1217));
                try {
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(this.LIZ.getAppInfo().getIcon()));
                    bdpLoadImageOptions.placeholder(R.drawable.__res_0x7f084807);
                    bdpLoadImageOptions.error(R.drawable.__res_0x7f084807);
                    bdpLoadImageOptions.into(roundedImageView);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.LIZLLL.getActivity(), bdpLoadImageOptions);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.fav3.fav9", "loappic", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.eWithThrowable("FavoriteGuideBarView", "loadAppIcon", e);
                }
                try {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(this.LIZ.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07078a));
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getMglPositiveColor()));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
                } catch (Resources.NotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.mi.me.m.fav3.fav9", "seabutba", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    AppBrandLogger.eWithThrowable("FavoriteGuideBarView", "setAddButtonBackground", e2);
                }
                C482310Ip0.LJJIJ(this.LIZ, "collect_bar");
            }
        };
        C491740JAb c491740JAbLIZ = r2.LIZ();
        if (!c491740JAbLIZ.LIZ) {
            return c491740JAbLIZ;
        }
        dismissBar();
        r2.LJIIJJI();
        this.mBarView = r2;
        return new C491740JAb(true, "");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0JAk, X.0JAm] */
    private C491740JAb showTip(final C491900JAr c491900JAr) throws Throwable {
        final BdpAppContext appContext = getAppContext();
        final InterfaceC491970JAy interfaceC491970JAy = new InterfaceC491970JAy() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.2
            @Override // X.InterfaceC491970JAy
            public void onClickAddButton() throws NoSuchAlgorithmException {
                FavoriteGuideWidget.this.addMiniAppToFavoriteList();
            }

            @Override // X.InterfaceC491970JAy
            public void onDismiss() {
                FavoriteGuideWidget.this.mTipView = null;
            }

            @Override // X.InterfaceC491970JAy
            public Activity getActivity() {
                return FavoriteGuideWidget.this.mCallback.getActivity();
            }

            public boolean isGame() {
                return FavoriteGuideWidget.this.mCallback.isGame();
            }
        };
        ?? r2 = new AbstractC491830JAk(appContext, c491900JAr, interfaceC491970JAy) { // from class: X.0JAm
            @Override // X.AbstractC491830JAk
            public final int LIZLLL() {
                return R.layout.__res_0x7f0d2586;
            }

            @Override // X.AbstractC491830JAk
            public final int LJI() {
                return 53;
            }

            @Override // X.AbstractC491830JAk
            public final boolean LJIIIZ() {
                return true;
            }

            @Override // X.AbstractC491830JAk
            public final C491740JAb LIZ() {
                return super.LIZ();
            }

            @Override // X.AbstractC491830JAk
            public final void LJIIJJI() throws Throwable {
                super.LJIIJJI();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJ, new ACListenerS40S0100000_2(this, 1218));
            }

            @Override // X.AbstractC491830JAk
            public final int LJII() {
                return this.LIZ.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07078b);
            }

            @Override // X.AbstractC491830JAk
            public final int LJIIIIZZ() throws Resources.NotFoundException {
                int dimensionPixelSize = 0;
                try {
                    AbsBdpTitleBar topTitleBar = ((BdpTitleBarService) this.LIZ.getService(BdpTitleBarService.class)).getTopTitleBar();
                    Rect rect = new Rect();
                    if (topTitleBar != null && topTitleBar.getGlobalVisibleRect(rect)) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(topTitleBar, iArr);
                        int measuredHeight = topTitleBar.getMeasuredHeight();
                        dimensionPixelSize = (iArr[1] + measuredHeight) - this.LIZ.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0707f9);
                        return dimensionPixelSize;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.fav3.fav7", "gtip1topmar2", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.eWithThrowable("FavoriteGuideTipView", "getTipTopMargin", e);
                }
                return dimensionPixelSize;
            }
        };
        C491740JAb c491740JAbLIZ = r2.LIZ();
        if (!c491740JAbLIZ.LIZ) {
            return c491740JAbLIZ;
        }
        dismissTip();
        r2.LJIIJJI();
        this.mTipView = r2;
        return new C491740JAb(true, "");
    }

    public void preload(Context context) {
        CollectionDialog.Companion.getClass();
        final String strLIZ = C491870JAo.LIZ();
        if (TextUtils.isEmpty(strLIZ)) {
            return;
        }
        final ImageView imageView = new ImageView(context);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(strLIZ);
        bdpLoadImageOptions.placeholder(new ColorDrawable(0));
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.9
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public void onSuccess() {
                FavoriteGuideWidget.this.sPreloadImage = strLIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("retrieve window: preload: succeed.");
                sb.append(imageView.hashCode());
                AppBrandLogger.d("FavoriteGuideWidget", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public void onFail(Exception exc) {
                FavoriteGuideWidget.this.sPreloadImage = null;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("retrieve window: preload: failed.");
                sb.append(imageView.hashCode());
                AppBrandLogger.d("FavoriteGuideWidget", StringBuilderCache.release(sb));
            }
        });
        bdpLoadImageOptions.into(imageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$doAddMiniAppToFavoriteList$1(Boolean bool, Flow flow) {
        if (bool.booleanValue()) {
            dismissAll();
            return null;
        }
        return null;
    }

    public void onCollectSucceed(boolean z, String str) {
        if (TextUtils.isEmpty(str)) {
            str = ((BdpGameCollectService) BdpManager.getInst().getService(BdpGameCollectService.class)).getBdpCollectShowInfo(getAppContext().getApplicationContext(), getAppContext().getAppInfo().isGame()).getCollectSuccessText();
        }
        ((BasicUiService) getAppContext().getService(BasicUiService.class)).showToast(str, 0L, BdpToast.TOAST_ICON_TYPE_SUCCESS);
        notifyCollectResult(true);
    }

    public C491740JAb show(C491900JAr c491900JAr, ServiceCallback serviceCallback) {
        C491740JAb c491740JAbCheckCommonLimit = ((FavoriteUtils) getAppContext().getService(FavoriteUtils.class)).checkCommonLimit();
        this.favoriteHandler = serviceCallback;
        if (!c491740JAbCheckCommonLimit.LIZ) {
            if ("customize".equals(c491900JAr.LIZ)) {
                return showCustomize(c491900JAr);
            }
            return c491740JAbCheckCommonLimit;
        }
        if (((FavoriteUtils) getAppContext().getService(FavoriteUtils.class)).isFeedScene()) {
            return C491740JAb.LIZ("launch from feed not support favorites tip");
        }
        if ("tip".equals(c491900JAr.LIZ)) {
            return showTip(c491900JAr);
        }
        if ("bar".equals(c491900JAr.LIZ)) {
            return showBar(c491900JAr);
        }
        return showCustomize(c491900JAr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$doAddMiniAppToFavoriteList$0(String str, NetResult netResult, Flow flow) {
        if (netResult.data != 0) {
            CollectionToast collectionToast = new CollectionToast(this.bdpContext, str, true, this.favoriteHandler);
            Activity currentActivity = this.bdpContext.getCurrentActivity();
            if (currentActivity != null) {
                collectionToast.showDialog((FragmentActivity) currentActivity);
            }
            return Boolean.TRUE;
        }
        addMiniAppToFavoriteListFail();
        return Boolean.FALSE;
    }
}

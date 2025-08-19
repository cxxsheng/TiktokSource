package com.tt.miniapp.business.route;

import X.InterfaceC857550Xdm;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.approute.contextservice.AppRouterService;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.game.CallMGNavToResult;
import com.tt.miniapp.game.MoreGameNavigationService;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S5320000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS48S1400000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS71S0500000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class MiniAppAppRouterServiceImpl extends AppRouterService {
    public final String BDP_NAVIGATE_MINIAPP_TOAST_CONFIG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppAppRouterServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.BDP_NAVIGATE_MINIAPP_TOAST_CONFIG = "bdp_navigate_miniapp_toast_config";
    }

    private final void showPausedTipWhenLiveCasting(String str) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        Chain<N> map = chainCreate.map(new ALambdaS142S1000000_11(str, 50));
        map.runOnMain();
        map.map(new ALambdaS948S0100000_11(this, 518)).start();
    }

    @Override // com.bytedance.bdp.appbase.approute.contextservice.AppRouterService
    public void navigateToMiniApp(NavigateToMiniAppEntity navigateToMiniAppEntity, ExtendOperateListener<NavigateToMiniAppError> navigateMiniAppListener) {
        SchemaInfo.VersionType versionType;
        MetaInfo metaInfo;
        MetaInfo metaInfo2;
        MetaInfo metaInfo3;
        Intrinsics.checkNotNullParameter(navigateToMiniAppEntity, "navigateToMiniAppEntity");
        Intrinsics.checkNotNullParameter(navigateMiniAppListener, "navigateMiniAppListener");
        final String appId = navigateToMiniAppEntity.getAppId();
        IAppInfo appInfo = getAppContext().getAppInfo();
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        if (schemeInfo == null || !schemeInfo.isGame() || ((metaInfo3 = appInfo.getMetaInfo()) != null && metaInfo3.isWhite)) {
            if (StringsKt__StringsJVMKt.equals("more_game", navigateToMiniAppEntity.getCallFrom(), true) && (metaInfo2 = appInfo.getMetaInfo()) != null && metaInfo2.isGameCenter) {
                CallMGNavToResult callMGNavToResultCallMGNavTo = ((MoreGameNavigationService) getAppContext().getService(MoreGameNavigationService.class)).callMGNavTo(getAppContext(), navigateToMiniAppEntity);
                if (callMGNavToResultCallMGNavTo.success) {
                    navigateMiniAppListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createOK());
                    return;
                }
                ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
                String str = callMGNavToResultCallMGNavTo.extraInfo;
                Intrinsics.checkNotNullExpressionValue(str, "callMGNavToResult.extraInfo");
                navigateMiniAppListener.onCompleted((ExtendOperateResult) companion.createInternalError(str));
                return;
            }
            if (TextUtils.equals(appId, appInfo.getAppId())) {
                navigateMiniAppListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(NavigateToMiniAppError.CANNOT_JUMP_SELF));
                return;
            }
            if (appInfo.isLocalTest() && !appInfo.isAudit() && TextUtils.equals("latest", navigateToMiniAppEntity.getVersionType())) {
                versionType = SchemaInfo.VersionType.latest;
            } else {
                versionType = SchemaInfo.VersionType.current;
            }
            AppConfig appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
            if (appConfigCache == null) {
                navigateMiniAppListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createInternalError("appConfig is null"));
                return;
            }
            if (Intrinsics.areEqual(navigateToMiniAppEntity.get_from(), "industrySDK") || Intrinsics.areEqual(navigateToMiniAppEntity.get_from(), "tmar") || appConfigCache.getNaviToAppList().contains(appId) || ((metaInfo = appInfo.getMetaInfo()) != null && metaInfo.isWhite)) {
                Chain map = appConfigCache.loadNaviAppsMetaTask().map(new Function2<Flow, Map<String, ? extends MiniAppMetaInfo>, MiniAppMetaInfo>() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl.navigateToMiniApp.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ MiniAppMetaInfo invoke(Flow map2, Map<String, ? extends MiniAppMetaInfo> map3) {
                        Map<String, ? extends MiniAppMetaInfo> map4 = map3;
                        Intrinsics.checkNotNullParameter(map2, "$this$map");
                        Intrinsics.checkNotNullParameter(map4, "map");
                        return map4.get(appId);
                    }
                }).nullJoin(new ALambdaS180S1200000_11(appId, versionType, this, 35)).map(new ALambdaS71S0500000_11(appInfo, (IAppInfo) this, (MiniAppAppRouterServiceImpl) navigateToMiniAppEntity, (NavigateToMiniAppEntity) versionType, (SchemaInfo.VersionType) navigateMiniAppListener, (ExtendOperateListener<NavigateToMiniAppError>) 12));
                final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(navigateMiniAppListener, (ExtendOperateListener<OpenSchemaError>) 517);
                Chain chainCatchJava = map.catchJava(MetaInvalidEvent.class, new ICnCall() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl$navigateToMiniApp$$inlined$catch$1
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final R call(MetaInvalidEvent param, Flow flow) {
                        Function2 function2 = aLambdaS948S0100000_11;
                        Intrinsics.checkNotNullExpressionValue(flow, "flow");
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        return (R) function2.invoke(flow, param);
                    }
                });
                final ALambdaS587S0200000_11 aLambdaS587S0200000_11 = new ALambdaS587S0200000_11(this, (MiniAppAppRouterServiceImpl) navigateMiniAppListener, (ExtendOperateListener<NavigateToMiniAppError>) 204);
                chainCatchJava.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl$navigateToMiniApp$$inlined$catch$2
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final R call(Throwable param, Flow flow) {
                        Function2 function2 = aLambdaS587S0200000_11;
                        Intrinsics.checkNotNullExpressionValue(flow, "flow");
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        return (R) function2.invoke(flow, param);
                    }
                }).start();
                return;
            }
            navigateMiniAppListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(NavigateToMiniAppError.NAVIGATE_APP_ID_NOT_IN_JUMP_LIST));
            return;
        }
        navigateMiniAppListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(NavigateToMiniAppError.UN_SUPPORT_ON_GAME));
    }

    public final void openJump(NavigateToMiniAppEntity navigateToMiniAppEntity, String str, MiniAppMetaInfo miniAppMetaInfo, ExtendOperateListener<NavigateToMiniAppError> extendOperateListener) {
        String appId;
        boolean z;
        boolean z2;
        if (miniAppMetaInfo == null || (appId = miniAppMetaInfo.appId) == null) {
            appId = navigateToMiniAppEntity.getAppId();
        }
        String appId2 = getAppContext().getAppInfo().getAppId();
        if (appId2 == null) {
            appId2 = "";
        }
        String startPage = navigateToMiniAppEntity.getStartPage();
        String query = navigateToMiniAppEntity.getQuery();
        if (miniAppMetaInfo != null) {
            z = miniAppMetaInfo.isLandScape;
        } else {
            z = false;
        }
        if (miniAppMetaInfo != null && miniAppMetaInfo.isGame) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", appId2);
            jSONObject.put("appName", getAppContext().getAppInfo().getAppName());
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath());
            jSONObject.put("extraData", navigateToMiniAppEntity.getExtraData());
            jSONObject.put("__origin_wg_or_app", true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.rou.min84", "opju", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e(getTAG(), "openJump", e);
        }
        final ALambdaS0S5320000_11 aLambdaS0S5320000_11 = new ALambdaS0S5320000_11(appId, (String) this, (MiniAppAppRouterServiceImpl) appId2, startPage, query, (String) jSONObject, (JSONObject) str, (String) z, z2, (boolean) extendOperateListener, (ExtendOperateListener<NavigateToMiniAppError>) 1);
        if (getAppContext().getAppInfo().isLandScape() && !z2 && !WindowAdapterUtil.isAdaptLargeScreenAndEnableOrientation(getAppContext().getCurrentActivity())) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl.openJump.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity currentActivity = MiniAppAppRouterServiceImpl.this.getAppContext().getCurrentActivity();
                    if (currentActivity != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(currentActivity, 1);
                    }
                    final Function0<Unit> function0 = aLambdaS0S5320000_11;
                    BdpThreadUtil.runOnWorkThread(new Runnable(function0) { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl$sam$java_lang_Runnable$0
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 function;

                        {
                            Intrinsics.checkNotNullParameter(function0, "function");
                            this.function = function0;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.function.invoke();
                        }
                    });
                }
            });
        } else {
            BdpPool.postLogic(200L, new Runnable() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl.openJump.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS0S5320000_11.invoke();
                }
            });
        }
        showPausedTipWhenLiveCasting(appId2);
    }

    public final void showDuxDialog(final NavigateToMiniAppEntity navigateToMiniAppEntity, final String str, final MiniAppMetaInfo miniAppMetaInfo, final ExtendOperateListener<NavigateToMiniAppError> extendOperateListener) {
        int i;
        final String string;
        final Activity currentActivity = getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (miniAppMetaInfo.isGame) {
            i = R.string.__res_0x7f115a26;
        } else {
            i = R.string.__res_0x7f115a25;
        }
        String string2 = UIUtils.getString(currentActivity, i);
        String str2 = miniAppMetaInfo.appName;
        StringBuilder sb = new StringBuilder();
        String strSubstring = str2.substring(0, Math.min(str2.length(), 4));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        if (str2.length() > 4) {
            sb.append("…");
        }
        String string3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        String string4 = UIUtils.getString(currentActivity, R.string.__res_0x7f1159cd);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(activity, R.st…microapp_m_isopening_sth)");
        String str3 = String.format(string4, Arrays.copyOf(new Object[]{string3}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        sb2.append(str3);
        sb2.append(string2);
        final String strRelease = StringBuilderCache.release(sb2);
        String navigateReason = navigateToMiniAppEntity.getNavigateReason();
        if (navigateReason != null) {
            StringBuilder sb3 = new StringBuilder();
            String strSubstring2 = navigateReason.substring(0, Math.min(navigateReason.length(), 30));
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb3.append(strSubstring2);
            if (navigateReason.length() > 30) {
                sb3.append("…");
            }
            string = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        final int iDip2Px = (int) UIUtils.dip2Px(currentActivity, 60.0f);
        final float fDip2Px = UIUtils.dip2Px(currentActivity, 12.0f);
        final float fDip2Px2 = UIUtils.dip2Px(currentActivity, 0.5f);
        TimonTransmit.android_app_Activity_runOnUiThread(currentActivity, new Runnable() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl.showDuxDialog.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r1v7, types: [T, android.app.Dialog, com.bytedance.dux.dialog.base.AbstractDialog] */
            @Override // java.lang.Runnable
            public final void run() {
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(currentActivity);
                String str4 = strRelease;
                String str5 = string;
                final Activity activity = currentActivity;
                final MiniAppMetaInfo miniAppMetaInfo2 = miniAppMetaInfo;
                final float f = fDip2Px;
                final float f2 = fDip2Px2;
                final int i2 = iDip2Px;
                duxAlertDialogBuilder.LJIILL(new InterfaceC857550Xdm() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl$showDuxDialog$1$1$1
                    @Override // X.InterfaceC857550Xdm
                    public void loadTopImg(final ImageView imageView) {
                        Intrinsics.checkNotNullParameter(imageView, "imageView");
                        final Activity activity2 = activity;
                        final MiniAppMetaInfo miniAppMetaInfo3 = miniAppMetaInfo2;
                        final float f3 = f;
                        final float f4 = f2;
                        final int i3 = i2;
                        final Ref.BooleanRef booleanRef2 = booleanRef;
                        final Ref.ObjectRef<DuxAlertDialog> objectRef2 = objectRef;
                        TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl$showDuxDialog$1$1$1$loadTopImg$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final ImageView imageView2 = imageView;
                                final int i4 = i3;
                                imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
                                TimonTransmit.android_view_View_post(imageView2, new Runnable() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl$showDuxDialog$1$1$1$loadTopImg$1$1$1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ImageView imageView3 = imageView2;
                                        ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
                                        int i5 = i4;
                                        layoutParams.height = i5;
                                        layoutParams.width = i5;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams);
                                    }
                                });
                                BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(miniAppMetaInfo3.icon);
                                bdpLoadImageOptions.fitXY();
                                bdpLoadImageOptions.angle(f3);
                                bdpLoadImageOptions.border(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E161823"), f4);
                                final Ref.BooleanRef booleanRef3 = booleanRef2;
                                final Ref.ObjectRef<DuxAlertDialog> objectRef3 = objectRef2;
                                bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl$showDuxDialog$1$1$1$loadTopImg$1$options$1
                                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                                    public void onSuccess() {
                                        booleanRef3.element = true;
                                        DuxAlertDialog duxAlertDialog = objectRef3.element;
                                        if (duxAlertDialog != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialog);
                                        }
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                                    public void onFail(Exception exc) {
                                        booleanRef3.element = true;
                                        DuxAlertDialog duxAlertDialog = objectRef3.element;
                                        if (duxAlertDialog != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialog);
                                        }
                                    }
                                });
                                bdpLoadImageOptions.into(imageView);
                                ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(activity2, bdpLoadImageOptions);
                            }
                        });
                    }
                }, 0);
                duxAlertDialogBuilder.title(str4);
                if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
                    duxAlertDialogBuilder.message(str5);
                }
                String string5 = UIUtils.getString(currentActivity, R.string.__res_0x7f115a1c);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(activity, R.st…oapp_m_map_dialog_cancel)");
                duxAlertDialogBuilder.negativeButton(string5, new ALambdaS172S0400000_11((ExtendOperateListener) extendOperateListener, (ExtendOperateListener<NavigateToMiniAppError>) this, (MiniAppAppRouterServiceImpl) miniAppMetaInfo, (MiniAppMetaInfo) navigateToMiniAppEntity, (NavigateToMiniAppEntity) 31));
                String string6 = UIUtils.getString(currentActivity, R.string.__res_0x7f115958);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(activity, R.st…pp_m_brand_permission_ok)");
                duxAlertDialogBuilder.positiveButton(string6, new ALambdaS48S1400000_11(this, (MiniAppAppRouterServiceImpl) navigateToMiniAppEntity, (NavigateToMiniAppEntity) str, (String) miniAppMetaInfo, (MiniAppMetaInfo) extendOperateListener, (ExtendOperateListener<NavigateToMiniAppError>) 5));
                final MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl = this;
                final MiniAppMetaInfo miniAppMetaInfo3 = miniAppMetaInfo;
                final NavigateToMiniAppEntity navigateToMiniAppEntity2 = navigateToMiniAppEntity;
                DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl.showDuxDialog.1.4
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        boolean z;
                        Event.Builder builder = Event.builder("mp_jump_popup_show", miniAppAppRouterServiceImpl.getAppContext(), null, null);
                        builder.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((MiniAppViewService) miniAppAppRouterServiceImpl.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath());
                        builder.kv("to_mp_id", miniAppMetaInfo3.appId);
                        builder.kv("to_mp_name", miniAppMetaInfo3.appName);
                        builder.kv("to_mp_path", navigateToMiniAppEntity2.getStartPage());
                        builder.kv("popup_version", 1);
                        String navigateReason2 = navigateToMiniAppEntity2.getNavigateReason();
                        if (navigateReason2 != null && !StringsKt__StringsKt.isBlank(navigateReason2)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        builder.kv("has_reason", Boolean.valueOf(true ^ z));
                        String navigateReason3 = navigateToMiniAppEntity2.getNavigateReason();
                        if (navigateReason3 == null) {
                            navigateReason3 = "";
                        }
                        builder.kv("navigate_reason", navigateReason3);
                        builder.flush();
                    }
                };
                duxAlertDialogBuilder.getClass();
                duxAlertDialogBuilder.LIZIZ = onShowListener;
                ?? Build = duxAlertDialogBuilder.build();
                objectRef.element = Build;
                if (booleanRef.element) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(Build);
                }
            }
        });
    }

    public final void showDialog(final NavigateToMiniAppEntity navigateToMiniAppEntity, final String str, final MiniAppMetaInfo miniAppMetaInfo, final ExtendOperateListener<NavigateToMiniAppError> extendOperateListener) {
        int i;
        Activity currentActivity = getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (miniAppMetaInfo.isGame) {
            i = R.string.__res_0x7f115a26;
        } else {
            i = R.string.__res_0x7f115a25;
        }
        String string = UIUtils.getString(currentActivity, i);
        StringBuilder sb = StringBuilderCache.get();
        String string2 = UIUtils.getString(currentActivity, R.string.__res_0x7f1159cd);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(activity, R.st…microapp_m_isopening_sth)");
        boolean z = false;
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{miniAppMetaInfo.appName}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        sb.append(string);
        String strRelease = StringBuilderCache.release(sb);
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        String str3 = "";
        builder.setTitle("");
        builder.setContent(strRelease);
        builder.showCancel(true);
        builder.setCancelText(UIUtils.getString(currentActivity, R.string.__res_0x7f115a1c));
        builder.setCancelColor("");
        builder.setConfirmText(UIUtils.getString(currentActivity, R.string.__res_0x7f115958));
        builder.setConfirmColor("");
        BdpModalConfig bdpModalConfigBuild = builder.build();
        Event.Builder builder2 = Event.builder("mp_jump_popup_show", getAppContext(), null, null);
        builder2.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath());
        builder2.kv("to_mp_id", miniAppMetaInfo.appId);
        builder2.kv("to_mp_name", miniAppMetaInfo.appName);
        builder2.kv("to_mp_path", navigateToMiniAppEntity.getStartPage());
        builder2.kv("popup_version", 0);
        String navigateReason = navigateToMiniAppEntity.getNavigateReason();
        if (navigateReason == null || StringsKt__StringsKt.isBlank(navigateReason)) {
            z = true;
        }
        builder2.kv("has_reason", Boolean.valueOf(!z));
        String navigateReason2 = navigateToMiniAppEntity.getNavigateReason();
        if (navigateReason2 != null) {
            str3 = navigateReason2;
        }
        builder2.kv("navigate_reason", str3);
        builder2.flush();
        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(currentActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl.showDialog.1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onConfirmClickWithContent(String str4) {
                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str4);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onShow() {
                BdpShowModalCallback.CC.$default$onShow(this);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onCancelClick() {
                extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(NavigateToMiniAppError.CANCEL));
                Event.Builder builder3 = Event.builder("mp_jump_popup_click", this.getAppContext(), null, null);
                builder3.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((MiniAppViewService) this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath());
                builder3.kv("click_type", "cancel");
                builder3.kv("to_mp_id", miniAppMetaInfo.appId);
                builder3.kv("to_mp_name", miniAppMetaInfo.appName);
                builder3.kv("to_mp_path", navigateToMiniAppEntity.getStartPage());
                boolean z2 = false;
                builder3.kv("popup_version", 0);
                String navigateReason3 = navigateToMiniAppEntity.getNavigateReason();
                if (navigateReason3 == null || StringsKt__StringsKt.isBlank(navigateReason3)) {
                    z2 = true;
                }
                builder3.kv("has_reason", Boolean.valueOf(!z2));
                String navigateReason4 = navigateToMiniAppEntity.getNavigateReason();
                if (navigateReason4 == null) {
                    navigateReason4 = "";
                }
                builder3.kv("navigate_reason", navigateReason4);
                builder3.flush();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onConfirmClick() {
                this.openJump(navigateToMiniAppEntity, str, miniAppMetaInfo, extendOperateListener);
                Event.Builder builder3 = Event.builder("mp_jump_popup_click", this.getAppContext(), null, null);
                builder3.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((MiniAppViewService) this.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath());
                builder3.kv("click_type", "confirm");
                builder3.kv("to_mp_id", miniAppMetaInfo.appId);
                builder3.kv("to_mp_name", miniAppMetaInfo.appName);
                builder3.kv("to_mp_path", navigateToMiniAppEntity.getStartPage());
                boolean z2 = false;
                builder3.kv("popup_version", 0);
                String navigateReason3 = navigateToMiniAppEntity.getNavigateReason();
                if (navigateReason3 == null || StringsKt__StringsKt.isBlank(navigateReason3)) {
                    z2 = true;
                }
                builder3.kv("has_reason", Boolean.valueOf(!z2));
                String navigateReason4 = navigateToMiniAppEntity.getNavigateReason();
                if (navigateReason4 == null) {
                    navigateReason4 = "";
                }
                builder3.kv("navigate_reason", navigateReason4);
                builder3.flush();
            }
        });
    }
}

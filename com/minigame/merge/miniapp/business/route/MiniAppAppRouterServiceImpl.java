package com.minigame.merge.miniapp.business.route;

import X.C472780IZd;
import X.C485530IuC;
import X.C496360JRv;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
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
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.approute.contextservice.AppRouterService;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS0S5320000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS71S0500000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppAppRouterServiceImpl extends AppRouterService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppAppRouterServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.minigame.merge.appbase.approute.contextservice.AppRouterService
    public void navigateToMiniApp(NavigateToMiniAppEntity navigateToMiniAppEntity, ExtendOperateListener<NavigateToMiniAppError> navigateMiniAppListener) {
        SchemaInfo.VersionType versionType;
        boolean z;
        Chain map;
        MetaInfo metaInfo;
        JSONArray jSONArrayOptJSONArray;
        MetaInfo metaInfo2;
        Intrinsics.checkNotNullParameter(navigateToMiniAppEntity, "navigateToMiniAppEntity");
        Intrinsics.checkNotNullParameter(navigateMiniAppListener, "navigateMiniAppListener");
        if (((MiniGameLiveCastService) getAppContext().getService(MiniGameLiveCastService.class)).isLiveAnchor()) {
            navigateMiniAppListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(NavigateToMiniAppError.UN_SUPPORT_IN_LIVE));
            return;
        }
        final String appId = navigateToMiniAppEntity.getAppId();
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (StringsKt__StringsJVMKt.equals("more_game", navigateToMiniAppEntity.getCallFrom(), true) && (metaInfo2 = appInfo.getMetaInfo()) != null && metaInfo2.isGameCenter) {
            C485530IuC c485530IuCCallMGNavTo = ((IGameModuleManagerService) getAppContext().getService(IGameModuleManagerService.class)).callMGNavTo(navigateToMiniAppEntity);
            Intrinsics.checkNotNullExpressionValue(c485530IuCCallMGNavTo, "appContext.getService(IG…(navigateToMiniAppEntity)");
            if (c485530IuCCallMGNavTo.LIZ) {
                navigateMiniAppListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createOK());
                return;
            }
            ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
            String str = c485530IuCCallMGNavTo.LIZIZ;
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
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_NAVIGATE_TO_MINI_PROGRAM_WHITE_LIST.toString());
        if (jSONObjectLIZLLL != null && (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("appid_white_list")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                if (TextUtils.equals(appId, jSONArrayOptJSONArray.optString(i))) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        AppConfig appConfigCache = ((PkgSources) getAppContext().getService(PkgSources.class)).getAppConfigCache();
        if (z || ((metaInfo = appInfo.getMetaInfo()) != null && metaInfo.isWhite)) {
            if (!getAppContext().getAppInfo().isSCGame() && appConfigCache != null) {
                map = appConfigCache.loadNaviAppsMetaTask().map(new Function2<Flow, Map<String, ? extends MiniAppMetaInfo>, MiniAppMetaInfo>() { // from class: com.minigame.merge.miniapp.business.route.MiniAppAppRouterServiceImpl$navigateToMiniApp$localMeta$2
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
                });
            } else {
                map = Chain.Companion.create().map(AFLambdaS424S0000000_11.get$arr$(138));
            }
            Chain map2 = map.nullJoin(new ALambdaS180S1200000_11(appId, versionType, this, 29)).map(new ALambdaS71S0500000_11(appInfo, (IAppInfo) this, (MiniAppAppRouterServiceImpl) navigateToMiniAppEntity, (NavigateToMiniAppEntity) versionType, (SchemaInfo.VersionType) navigateMiniAppListener, (ExtendOperateListener<NavigateToMiniAppError>) 11));
            final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(navigateMiniAppListener, (ExtendOperateListener<OpenSchemaError>) 353);
            Chain chainCatchJava = map2.catchJava(MetaInvalidEvent.class, new ICnCall() { // from class: X.0Hoy
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object param, Flow flow) {
                    Function2 function2 = aLambdaS948S0100000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return function2.invoke(flow, param);
                }
            });
            final ALambdaS587S0200000_11 aLambdaS587S0200000_11 = new ALambdaS587S0200000_11(this, (MiniAppAppRouterServiceImpl) navigateMiniAppListener, (ExtendOperateListener<NavigateToMiniAppError>) 157);
            chainCatchJava.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hoz
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object param, Flow flow) {
                    Function2 function2 = aLambdaS587S0200000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return function2.invoke(flow, param);
                }
            }).start();
            return;
        }
        navigateMiniAppListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(NavigateToMiniAppError.UN_SUPPORT_ON_GAME));
    }

    public final void openJump(NavigateToMiniAppEntity navigateToMiniAppEntity, String str, MetaInfo metaInfo, ExtendOperateListener<NavigateToMiniAppError> extendOperateListener) {
        String appId;
        boolean z;
        boolean z2;
        if (metaInfo == null || (appId = metaInfo.appId) == null) {
            appId = navigateToMiniAppEntity.getAppId();
        }
        String appId2 = getAppContext().getAppInfo().getAppId();
        if (appId2 == null) {
            appId2 = "";
        }
        String startPage = navigateToMiniAppEntity.getStartPage();
        String query = navigateToMiniAppEntity.getQuery();
        if (metaInfo != null) {
            z = metaInfo.isLandScape;
        } else {
            z = false;
        }
        if (metaInfo != null && metaInfo.isGame) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", appId2);
            jSONObject.put("extraData", navigateToMiniAppEntity.getExtraData());
            jSONObject.put("__origin_wg_or_app", true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.rou.min84", "opju", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e(getTAG(), "openJump", e);
        }
        final ALambdaS0S5320000_11 aLambdaS0S5320000_11 = new ALambdaS0S5320000_11(appId, (String) this, (MiniAppAppRouterServiceImpl) appId2, startPage, query, (String) jSONObject, (JSONObject) str, (String) z, z2, (boolean) extendOperateListener, (ExtendOperateListener<NavigateToMiniAppError>) 0);
        if (getAppContext().getAppInfo().isLandScape() && !z2) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0Iu9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity currentActivity = this.a.getAppContext().getCurrentActivity();
                    if (currentActivity != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(currentActivity, 1);
                    }
                    final Function0<Unit> function0 = aLambdaS0S5320000_11;
                    BdpThreadUtil.runOnWorkThread(new Runnable(function0) { // from class: X.0IuA
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 a;

                        {
                            Intrinsics.checkNotNullParameter(function0, "function");
                            this.a = function0;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.a.invoke();
                        }
                    });
                }
            });
        } else {
            BdpPool.postLogic(200L, new Runnable() { // from class: X.0IuB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS0S5320000_11.invoke();
                }
            });
        }
    }

    public final void showDialog(final NavigateToMiniAppEntity navigateToMiniAppEntity, final String str, final MetaInfo metaInfo, final ExtendOperateListener<NavigateToMiniAppError> extendOperateListener) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f1159cd);
        Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getString(R.string.microapp_m_isopening_sth)");
        String str2 = String.format(strLJIIJJI, Arrays.copyOf(new Object[]{metaInfo.appName}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        if (metaInfo.isGame) {
            i = R.string.__res_0x7f115a26;
        } else {
            i = R.string.__res_0x7f115a25;
        }
        sb.append(C496360JRv.LJIIJJI(i));
        String strRelease = StringBuilderCache.release(sb);
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        builder.setTitle("");
        builder.setContent(strRelease);
        builder.showCancel(true);
        builder.setCancelText(C496360JRv.LJIIJJI(R.string.__res_0x7f115a1c));
        builder.setCancelColor("");
        builder.setConfirmText(C496360JRv.LJIIJJI(R.string.__res_0x7f115958));
        builder.setConfirmColor("");
        BdpModalConfig bdpModalConfigBuild = builder.build();
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(NavigateToMiniAppError.CANCEL));
        } else {
            ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(currentActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: X.0Iu8
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str3) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str3);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final void onCancelClick() {
                    extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(NavigateToMiniAppError.CANCEL));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final void onConfirmClick() {
                    this.openJump(navigateToMiniAppEntity, str, metaInfo, extendOperateListener);
                }
            });
        }
    }
}

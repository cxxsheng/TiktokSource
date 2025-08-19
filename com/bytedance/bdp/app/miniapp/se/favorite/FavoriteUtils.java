package com.bytedance.bdp.app.miniapp.se.favorite;

import X.C0JAR;
import X.C475800IeV;
import X.C475990Ieo;
import X.C491810JAi;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder.OnFavoriteStateChangeApiInvokeParamBuilder;
import com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectService;
import com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectShowInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.tt.frontendapiinterface.ApiResult;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.favorite.FavoriteGuideWidgetService;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class FavoriteUtils extends ContextService<BdpAppContext> {
    public final FavoriteRequester mFavoriteRequester;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public boolean isCollected() {
        return ((FavoriteService) getAppContext().getService(FavoriteService.class)).isFavoriteCurrentMiniApp();
    }

    public boolean isDisplayFavoriteEnterHostLevel() {
        return ((BdpCollectService) BdpManager.getInst().getService(BdpCollectService.class)).getBdpCollectShowInfo(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), false).isEntranceVisible();
    }

    public boolean isFeedScene() {
        C491810JAi c491810JAi = new C491810JAi();
        String scene = getAppContext().getAppInfo().getScene();
        Iterator it = ((ArrayList) c491810JAi.LIZJ).iterator();
        while (it.hasNext()) {
            if (TextUtils.equals((String) it.next(), scene)) {
                return true;
            }
        }
        return false;
    }

    public ApiResult checkCommonLimit() {
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo == null) {
            return ApiResult.fail("common env error");
        }
        if (TextUtils.isEmpty(appInfo.getAppId())) {
            return ApiResult.fail("get appId error");
        }
        if (!isDisplayFavoriteEnterHostLevel()) {
            return ApiResult.fail("favorites function offline");
        }
        if (!isDisplayFavoriteEnterPlatformLevel()) {
            return ApiResult.fail("favorites function offline");
        }
        if (isCollected()) {
            return ApiResult.fail("had added to favorites list");
        }
        return ApiResult.success();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isDisplayFavoriteEnterPlatformLevel() {
        /*
            r10 = this;
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService> r0 = com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService r0 = (com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService) r0
            android.app.Application r2 = r0.getHostApplication()
            r8 = 2
            java.lang.Enum[] r1 = new java.lang.Enum[r8]
            com.tt.miniapp.settings.keys.Settings r0 = com.tt.miniapp.settings.keys.Settings.TT_TMA_SWITCH
            r7 = 0
            r1[r7] = r0
            com.tt.miniapp.settings.keys.Settings$TmaSwitch r0 = com.tt.miniapp.settings.keys.Settings.TmaSwitch.FAVORITES
            r6 = 1
            r1[r6] = r0
            r0 = 0
            java.lang.String r0 = com.tt.miniapp.settings.data.SettingsDAO.getString(r2, r0, r1)
            java.lang.String r5 = "FavoriteUtils"
            if (r0 == 0) goto L3a
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L3d
            r1.<init>(r0)     // Catch: org.json.JSONException -> L3d
            java.lang.String r0 = "tma"
            int r4 = r1.optInt(r0, r7)     // Catch: org.json.JSONException -> L3d
            java.lang.String r0 = "tmg"
            int r9 = r1.optInt(r0, r7)     // Catch: org.json.JSONException -> L38
            goto L52
        L38:
            r9 = move-exception
            goto L3f
        L3a:
            r4 = 0
            r9 = 0
            goto L52
        L3d:
            r9 = move-exception
            r4 = 0
        L3f:
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bd.ap.m.se.fav3.FavoriteUtils"
            java.lang.String r0 = "isDisplayFavoriteEnterPlatformLevel"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r1, r0, r3, r2)
            java.lang.Object[] r0 = new java.lang.Object[r6]
            r0[r7] = r9
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r0)
            r9 = 0
        L52:
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG
            java.lang.String r3 = "isDisplayFavoriteEnter"
            r2 = 3
            if (r0 == 0) goto L6a
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r1[r7] = r3
            java.lang.String r0 = "tmaFavoritesSwitch == "
            r1[r6] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1[r8] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r5, r1)
        L6a:
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG
            if (r0 == 0) goto L7f
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r1[r7] = r3
            java.lang.String r0 = "tmgFavoritesSwitch == "
            r1[r6] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r1[r8] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r5, r1)
        L7f:
            if (r6 != r4) goto L82
            r7 = 1
        L82:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.favorite.FavoriteUtils.isDisplayFavoriteEnterPlatformLevel():boolean");
    }

    public FavoriteUtils(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mFavoriteRequester = new FavoriteRequester(bdpAppContext);
    }

    public boolean isDisplayFavoriteEnter(boolean z) {
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if ((z && metaInfo != null && metaInfo.isBox) || !isDisplayFavoriteEnterPlatformLevel() || !isDisplayFavoriteEnterHostLevel()) {
            return false;
        }
        return true;
    }

    public final void notifyCollectResult(final boolean z) {
        String str;
        Event.Builder builder = Event.builder("mp_collect_result", getAppContext(), null, null);
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        builder.kv("result_type", str);
        builder.flush();
        Chain<JsRuntime> chainLoadJsRuntime = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime();
        chainLoadJsRuntime.runOnAsync();
        chainLoadJsRuntime.join((IJoinCall<JsRuntime, N>) new IJoinCall<JsRuntime, Throwable>() { // from class: X.0JAT
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain<Throwable> call(JsRuntime jsRuntime, Flow flow) {
                OnFavoriteStateChangeApiInvokeParamBuilder onFavoriteStateChangeApiInvokeParamBuilderCreate = OnFavoriteStateChangeApiInvokeParamBuilder.create();
                onFavoriteStateChangeApiInvokeParamBuilderCreate.isFavorited(Boolean.valueOf(z));
                return jsRuntime.sendJsonDataToJsCore("onFavoriteStateChange", onFavoriteStateChangeApiInvokeParamBuilderCreate.build().toJson().toJson(), null);
            }
        }).start();
    }

    public void onCollectFailed(String str) {
        MenuDialog menuDialog = ((MenuService) getAppContext().getService(MenuService.class)).getMenuDialog();
        if (menuDialog != null) {
            menuDialog.setOpenSource(FavoriteService.Type.NoBubble);
        }
        if (TextUtils.isEmpty(str)) {
            str = ((BdpCollectService) BdpManager.getInst().getService(BdpCollectService.class)).getBdpCollectShowInfo(getAppContext().getApplicationContext(), false).getCollectFailText();
        }
        showFavoriteResultToast(str, 0, null);
        notifyCollectResult(false);
    }

    public static String endEllipsize(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (i < 0) {
            return "";
        }
        if (str.length() <= i) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str.substring(0, i - 1));
        sb.append("…");
        return StringBuilderCache.release(sb);
    }

    public void onClickFavoriteAction(Context context, boolean z) {
        String appId = getAppContext().getAppInfo().getAppId();
        boolean zIsCollected = isCollected();
        boolean z2 = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().isLogin;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null && (context instanceof Activity)) {
            currentActivity = (Activity) context;
        }
        if (z2) {
            doClickFavoriteAction(currentActivity, appId, zIsCollected, z);
            return;
        }
        C0JAR c0jar = new C0JAR(this, context, currentActivity, appId, zIsCollected, z);
        HashMap<String, Object> map = new HashMap<>();
        map.put("key_favorite_login_flag", "");
        if (currentActivity != null) {
            ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginHostClient(currentActivity, c0jar, map, false, "favorite");
        } else {
            ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginHostClient(c0jar, map, "favorite");
        }
    }

    public void onCollectSucceed(boolean z, String str) {
        JSONObject jSONObject;
        String openSource;
        String collectSuccessText = str;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            jSONObject = schemeInfo.getBdpLog();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put(Scene.SCENE_SERVICE, schemeInfo.getScene());
                jSONObject.put("launch_from", schemeInfo.getLaunchFrom());
                jSONObject.put("location", schemeInfo.getLocation());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fav3.FavoriteUtils", "onCollectSucceed", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("FavoriteUtils", e);
            }
        } else {
            jSONObject = null;
        }
        MenuDialog menuDialog = ((MenuService) getAppContext().getService(MenuService.class)).getMenuDialog();
        BdpCollectService bdpCollectService = (BdpCollectService) BdpManager.getInst().getService(BdpCollectService.class);
        String appId = getAppContext().getAppInfo().getAppId();
        Activity currentActivity = getAppContext().getCurrentActivity();
        String string = ResUtils.getString(R.string.__res_0x7f1159a3);
        String string2 = ResUtils.getString(R.string.__res_0x7f1159a2);
        String string3 = ResUtils.getString(R.string.bdpapp_m_know);
        if (menuDialog == null) {
            openSource = FavoriteService.Type.NoBubble.getType();
        } else {
            openSource = menuDialog.getOpenSource();
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean zHandleCollectResult = bdpCollectService.handleCollectResult(true, z, appId, false, currentActivity, string, string2, string3, openSource, jSONObject);
        if (menuDialog != null) {
            menuDialog.setOpenSource(FavoriteService.Type.NoBubble);
        }
        if (!zHandleCollectResult) {
            if (TextUtils.isEmpty(collectSuccessText)) {
                collectSuccessText = ((BdpCollectService) BdpManager.getInst().getService(BdpCollectService.class)).getBdpCollectShowInfo(getAppContext().getApplicationContext(), false).getCollectSuccessText();
            }
            showFavoriteResultToast(collectSuccessText, 0, BdpToast.TOAST_ICON_TYPE_SUCCESS);
        }
        notifyCollectResult(true);
        ((RevisitGuideService) getAppContext().getService(RevisitGuideService.class)).recordCollectSuccess();
    }

    public void showFavoriteResultToast(String str, Integer num, String str2) {
        long jIntValue;
        BasicUiService basicUiService = (BasicUiService) getAppContext().getService(BasicUiService.class);
        if (num == null) {
            jIntValue = 0;
        } else {
            jIntValue = num.intValue();
        }
        basicUiService.showToast(str, jIntValue, str2);
    }

    public void doClickFavoriteAction(Activity activity, String str, boolean z, boolean z2) {
        final String str2 = "inside";
        if (z) {
            if (!z2) {
                str2 = "outside";
            }
            Event.Builder builder = Event.builder("mp_collect_cancel", getAppContext(), null, null);
            builder.kv("button_location", str2);
            builder.flush();
            BdpCollectShowInfo bdpCollectShowInfo = ((BdpCollectService) BdpManager.getInst().getService(BdpCollectService.class)).getBdpCollectShowInfo(activity, false);
            final String removeSuccessText = bdpCollectShowInfo.getRemoveSuccessText();
            final String removeFailText = bdpCollectShowInfo.getRemoveFailText();
            FavoriteRequester favoriteRequester = new FavoriteRequester(getAppContext());
            if (str == null) {
                str = "";
            }
            Chain<N> map = favoriteRequester.LIZIZ(new C475800IeV(str)).map(new ALambdaS142S1000000_11(str, 20));
            map.runOnMain();
            map.map((ICnCall<N, N>) new ICnCall<NetResult<JSONObject>, Boolean>() { // from class: X.0JAQ
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Boolean call(NetResult<JSONObject> netResult, Flow flow) {
                    NetResult<JSONObject> netResult2 = netResult;
                    MenuDialog menuDialog = ((MenuService) this.LIZLLL.getAppContext().getService(MenuService.class)).getMenuDialog();
                    if (menuDialog != null) {
                        menuDialog.setOpenSource(FavoriteService.Type.NoBubble);
                    }
                    if (netResult2.data != null) {
                        Event.Builder builder2 = Event.builder("mp_collect_cancel_result", this.LIZLLL.getAppContext(), null, null);
                        builder2.kv("button_location", str2);
                        builder2.kv("result_type", "success");
                        builder2.flush();
                        this.LIZLLL.showFavoriteResultToast(removeSuccessText, null, null);
                        return null;
                    }
                    Event.Builder builder3 = Event.builder("mp_collect_cancel_result", this.LIZLLL.getAppContext(), null, null);
                    builder3.kv("button_location", str2);
                    builder3.kv("result_type", "fail");
                    builder3.flush();
                    this.LIZLLL.showFavoriteResultToast(removeFailText, null, null);
                    return null;
                }
            }).start(null);
            return;
        }
        if (!z2) {
            str2 = "outside";
        }
        Event.Builder builder2 = Event.builder("mp_collect_click", getAppContext(), null, null);
        builder2.kv("button_location", str2);
        builder2.flush();
        BdpCollectShowInfo bdpCollectShowInfo2 = ((BdpCollectService) BdpManager.getInst().getService(BdpCollectService.class)).getBdpCollectShowInfo(activity, false);
        final String collectSuccessText = bdpCollectShowInfo2.getCollectSuccessText();
        final String collectFailText = bdpCollectShowInfo2.getCollectFailText();
        FavoriteRequester favoriteRequester2 = new FavoriteRequester(getAppContext());
        if (str == null) {
            str = "";
        }
        Chain<NetResult<C475990Ieo>> chainLIZLLL = favoriteRequester2.LIZLLL(str);
        chainLIZLLL.runOnMain();
        Chain<N> map2 = chainLIZLLL.map((ICnCall<NetResult<C475990Ieo>, N>) new ICnCall<NetResult<C475990Ieo>, Boolean>() { // from class: X.0JAM
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Boolean call(NetResult<C475990Ieo> netResult, Flow flow) {
                NetResult<C475990Ieo> netResult2 = netResult;
                if (netResult2.data != null) {
                    Event.Builder builder3 = Event.builder("mp_collect_click_result", this.LIZLLL.getAppContext(), null, null);
                    builder3.kv("button_location", str2);
                    builder3.kv("result_type", "success");
                    builder3.flush();
                    this.LIZLLL.onCollectSucceed(netResult2.data.LIZ.LIZ, collectSuccessText);
                    return Boolean.TRUE;
                }
                Event.Builder builder4 = Event.builder("mp_collect_click_result", this.LIZLLL.getAppContext(), null, null);
                builder4.kv("button_location", str2);
                builder4.kv("result_type", "fail");
                builder4.flush();
                this.LIZLLL.onCollectFailed(collectFailText);
                return Boolean.FALSE;
            }
        });
        map2.runOnMain();
        map2.map((ICnCall<N, N>) new ICnCall<Boolean, Object>() { // from class: X.0JAU
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Boolean bool, Flow flow) {
                if (bool.booleanValue()) {
                    ((FavoriteGuideWidgetService) this.LIZ.getAppContext().getService(FavoriteGuideWidgetService.class)).dismissFavoriteGuide(0);
                    return null;
                }
                return null;
            }
        }).start(null);
    }
}

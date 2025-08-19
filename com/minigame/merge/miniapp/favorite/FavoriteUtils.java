package com.minigame.merge.miniapp.favorite;

import X.C0HV1;
import X.C0IZ9;
import X.C0J9U;
import X.C0JAX;
import X.C0JBN;
import X.C473260IaP;
import X.C483820IrR;
import X.C491740JAb;
import X.C491820JAj;
import X.C491870JAo;
import X.SharedPreferencesC490270J4k;
import X.SharedPreferencesEditorC490300J4n;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectService;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectShowInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnFavoriteStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AddCollectModel;
import com.minigame.merge.miniapp.favorite.CollectionToast;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsBridge;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.MiniGameSettings;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class FavoriteUtils extends ContextService<BdpAppContext> {
    public final FavoriteRequester mFavoriteRequester;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public boolean isCollected() {
        return isCollected(C483820IrR.LIZ());
    }

    public boolean isDisplayFavoriteEnter() {
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if ((metaInfo != null && metaInfo.isBox) || !isDisplayFavoriteEnterPlatformLevel() || !isDisplayFavoriteEnterHostLevel()) {
            return false;
        }
        return true;
    }

    public boolean isDisplayFavoriteEnterHostLevel() {
        return ((BdpGameCollectService) BdpManager.getInst().getService(BdpGameCollectService.class)).getBdpCollectShowInfo(HostAppInfoUtil.getHostApplication(), getAppContext().getAppInfo().isGame()).isEntranceVisible();
    }

    public boolean isFeedScene() {
        C491820JAj c491820JAj = new C491820JAj();
        String scene = getAppContext().getAppInfo().getScene();
        Iterator it = ((ArrayList) c491820JAj.LIZJ).iterator();
        while (it.hasNext()) {
            if (TextUtils.equals((String) it.next(), scene)) {
                return true;
            }
        }
        return false;
    }

    public C491740JAb checkCommonLimit() {
        MetaInfo metaInfo;
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo == null) {
            return C491740JAb.LIZ("common env error");
        }
        if (TextUtils.isEmpty(appInfo.getAppId())) {
            return C491740JAb.LIZ("get appId error");
        }
        if (appInfo.getType() != 7 && (metaInfo = appInfo.getMetaInfo()) != null && metaInfo.isBox) {
            return C491740JAb.LIZ("box app not support");
        }
        if (!isDisplayFavoriteEnterHostLevel()) {
            return C491740JAb.LIZ("favorites function offline");
        }
        if (!isDisplayFavoriteEnterPlatformLevel()) {
            return C491740JAb.LIZ("favorites function offline");
        }
        if (isCollected()) {
            return C491740JAb.LIZ("had added to favorites list");
        }
        return new C491740JAb(true, "");
    }

    public boolean isDisplayFavoriteEnterPlatformLevel() {
        int iOptInt;
        int iOptInt2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject settings = MiniGameSettings.INSTANCE.getSettings("tt_tma_switch");
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("favorites")) != null) {
            iOptInt2 = jSONObjectOptJSONObject.optInt("tma", 0);
            iOptInt = jSONObjectOptJSONObject.optInt("tmg", 0);
        } else {
            iOptInt = 0;
            iOptInt2 = 0;
        }
        BdpLogger.d("FavoriteUtils", "isDisplayFavoriteEnter", "tmaFavoritesSwitch == ", Integer.valueOf(iOptInt2));
        BdpLogger.d("FavoriteUtils", "isDisplayFavoriteEnter", "tmgFavoritesSwitch == ", Integer.valueOf(iOptInt));
        if (getAppContext().getAppInfo().isGame()) {
            if (1 != iOptInt) {
                return false;
            }
        } else if (1 != iOptInt2) {
            return false;
        }
        return true;
    }

    public FavoriteUtils(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mFavoriteRequester = new FavoriteRequester(bdpAppContext);
    }

    public boolean isCollected(Set<String> set) {
        if (set == null) {
            return false;
        }
        String appId = getAppContext().getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId) || !set.contains(appId)) {
            return false;
        }
        return true;
    }

    public final void notifyCollectResult(final boolean z) {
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
            C0J9U.LIZIZ(new Runnable() { // from class: X.0JAc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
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

    public void onCollectFailed(String str) {
        if (TextUtils.isEmpty(str)) {
            str = ((BdpGameCollectService) BdpManager.getInst().getService(BdpGameCollectService.class)).getBdpCollectShowInfo(getAppContext().getApplicationContext(), getAppContext().getAppInfo().isGame()).getCollectFailText();
        }
        ((BasicUiService) getAppContext().getService(BasicUiService.class)).showToast(str, 0L);
        notifyCollectResult(false);
    }

    public void showWindow(final String str) throws NoSuchAlgorithmException {
        if (getAppContext().getCurrentActivity() == null) {
            return;
        }
        CollectionDialog.Companion.getClass();
        String strLIZ = C491870JAo.LIZ();
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(getAppContext().getApplicationContext(), "CollectDialogCount");
        String strLIZIZ = C0HV1.LIZIZ(((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJI);
        int i = sharedPreferencesC490270J4kLIZJ.getInt(strLIZIZ, 0);
        if (i < 3) {
            SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4kLIZJ.edit();
            sharedPreferencesEditorC490300J4n.putInt(strLIZIZ, i + 1);
            sharedPreferencesEditorC490300J4n.apply();
            if (strLIZ != null) {
                new CollectionDialog(new C0JBN() { // from class: X.0JAZ
                    @Override // X.C0JBN
                    public final void onClickClose() {
                    }

                    @Override // X.C0JBN
                    public final void onClickIKnow() {
                    }

                    @Override // X.C0JBN
                    public final boolean onClickExit() {
                        ((FavoriteUtils) this.LIZIZ.getAppContext().getService(FavoriteUtils.class)).clickRemoveMiniAppFromFavoriteList(this.LIZIZ.getAppContext().getCurrentActivity(), str, false).start(null);
                        return false;
                    }
                }, getAppContext(), 5, strLIZ).show((FragmentActivity) getAppContext().getCurrentActivity());
                return;
            }
        }
        new CollectionToast(getAppContext(), str, true, null).showDialog((FragmentActivity) getAppContext().getCurrentActivity());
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
        boolean z2 = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJFF;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null && (context instanceof Activity)) {
            currentActivity = (Activity) context;
        }
        if (z2) {
            doClickFavoriteAction(currentActivity, appId, zIsCollected, z);
            return;
        }
        C0JAX c0jax = new C0JAX(this, context, currentActivity, appId, zIsCollected, z);
        HashMap<String, Object> map = new HashMap<>();
        map.put("key_favorite_login_flag", "");
        if (currentActivity != null) {
            ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginHostClient(currentActivity, c0jax, map, false, "favorite");
        } else {
            ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginHostClient(c0jax, map, "favorite");
        }
    }

    public void onCollectSucceed(boolean z, String str) {
        if (TextUtils.isEmpty(str)) {
            str = ((BdpGameCollectService) BdpManager.getInst().getService(BdpGameCollectService.class)).getBdpCollectShowInfo(getAppContext().getApplicationContext(), getAppContext().getAppInfo().isGame()).getCollectSuccessText();
        }
        ((BasicUiService) getAppContext().getService(BasicUiService.class)).showToast(str, 0L, BdpToast.TOAST_ICON_TYPE_SUCCESS);
        notifyCollectResult(true);
    }

    public Chain<Boolean> clickRemoveMiniAppFromFavoriteList(Activity activity, final String str, boolean z) {
        final String str2;
        String str3;
        if (z) {
            str2 = "inside";
        } else {
            str2 = "outside";
        }
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_collect_cancel", getAppContext(), null, null);
        c473260IaPLIZ.LIZ.kv("button_location", str2);
        c473260IaPLIZ.LIZ();
        BdpGameCollectShowInfo bdpCollectShowInfo = ((BdpGameCollectService) BdpManager.getInst().getService(BdpGameCollectService.class)).getBdpCollectShowInfo(activity, getAppContext().getAppInfo().isGame());
        bdpCollectShowInfo.getRemoveSuccessText();
        final String removeFailText = bdpCollectShowInfo.getRemoveFailText();
        FavoriteRequester favoriteRequester = new FavoriteRequester(getAppContext());
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        Chain<NetResult<JSONObject>> chainLIZJ = favoriteRequester.LIZJ(str3);
        chainLIZJ.runOnMain();
        return chainLIZJ.map((ICnCall<NetResult<JSONObject>, N>) new ICnCall<NetResult<JSONObject>, Boolean>() { // from class: X.0JAY
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Boolean call(NetResult<JSONObject> netResult, Flow flow) {
                if (netResult.data != null) {
                    C473260IaP c473260IaPLIZ2 = C0IZ9.LIZ("mp_collect_cancel_result", this.LIZLLL.getAppContext(), null, null);
                    c473260IaPLIZ2.LIZ.kv("button_location", str2);
                    c473260IaPLIZ2.LIZ.kv("result_type", "success");
                    c473260IaPLIZ2.LIZ();
                    CollectionToast collectionToast = new CollectionToast(this.LIZLLL.getAppContext(), str, false, null);
                    if (this.LIZLLL.getAppContext().getCurrentActivity() != null) {
                        collectionToast.showDialog((FragmentActivity) this.LIZLLL.getAppContext().getCurrentActivity());
                    }
                    return null;
                }
                C473260IaP c473260IaPLIZ3 = C0IZ9.LIZ("mp_collect_cancel_result", this.LIZLLL.getAppContext(), null, null);
                c473260IaPLIZ3.LIZ.kv("button_location", str2);
                c473260IaPLIZ3.LIZ.kv("result_type", "fail");
                c473260IaPLIZ3.LIZ();
                ((BasicUiService) this.LIZLLL.getAppContext().getService(BasicUiService.class)).showToast(removeFailText, 0L);
                return null;
            }
        });
    }

    public void doClickFavoriteAction(Activity activity, final String str, boolean z, boolean z2) {
        final String str2;
        String str3;
        if (z) {
            clickRemoveMiniAppFromFavoriteList(activity, str, z2).start(null);
            return;
        }
        if (z2) {
            str2 = "inside";
        } else {
            str2 = "outside";
        }
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_collect_click", getAppContext(), null, null);
        c473260IaPLIZ.LIZ.kv("button_location", str2);
        c473260IaPLIZ.LIZ();
        BdpGameCollectShowInfo bdpCollectShowInfo = ((BdpGameCollectService) BdpManager.getInst().getService(BdpGameCollectService.class)).getBdpCollectShowInfo(activity, getAppContext().getAppInfo().isGame());
        final String collectSuccessText = bdpCollectShowInfo.getCollectSuccessText();
        final String collectFailText = bdpCollectShowInfo.getCollectFailText();
        FavoriteRequester favoriteRequester = new FavoriteRequester(getAppContext());
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        Chain<NetResult<AddCollectModel>> chainLIZ = favoriteRequester.LIZ(str3);
        chainLIZ.runOnMain();
        Chain<N> map = chainLIZ.map((ICnCall<NetResult<AddCollectModel>, N>) new ICnCall<NetResult<AddCollectModel>, Boolean>() { // from class: X.0JAN
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Boolean call(NetResult<AddCollectModel> netResult, Flow flow) throws NoSuchAlgorithmException {
                NetResult<AddCollectModel> netResult2 = netResult;
                if (netResult2.data != null) {
                    C473260IaP c473260IaPLIZ2 = C0IZ9.LIZ("mp_collect_click_result", this.LJ.getAppContext(), null, null);
                    c473260IaPLIZ2.LIZ.kv("button_location", str2);
                    c473260IaPLIZ2.LIZ.kv("result_type", "success");
                    c473260IaPLIZ2.LIZ();
                    this.LJ.onCollectSucceed(netResult2.data.data.isFirst, collectSuccessText);
                    this.LJ.showWindow(str);
                    return Boolean.TRUE;
                }
                C473260IaP c473260IaPLIZ3 = C0IZ9.LIZ("mp_collect_click_result", this.LJ.getAppContext(), null, null);
                c473260IaPLIZ3.LIZ.kv("button_location", str2);
                c473260IaPLIZ3.LIZ.kv("result_type", "fail");
                c473260IaPLIZ3.LIZ();
                this.LJ.onCollectFailed(collectFailText);
                return Boolean.FALSE;
            }
        });
        map.runOnMain();
        map.map((ICnCall<N, N>) new ICnCall<Boolean, Object>() { // from class: X.0J0s
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Boolean bool, Flow flow) {
                if (bool.booleanValue()) {
                    ((FavoriteGuideWidget) this.LIZ.getAppContext().getService(FavoriteGuideWidget.class)).dismissAllFavoriteGuide();
                    return null;
                }
                return null;
            }
        }).start();
    }
}

package com.ss.android.ugc.aweme;

import X.C11N2;
import X.C11NJ;
import X.C11NR;
import X.C11NS;
import X.C11OS;
import X.C11OZ;
import X.C11PG;
import X.C120R;
import X.C19534611Ob;
import X.C19534811Od;
import X.C19537211Pb;
import X.C19537311Pc;
import X.C19537411Pd;
import X.C19537511Pe;
import X.C19537611Pf;
import X.C19537711Pg;
import X.C811790VmA;
import X.InterfaceC19528811Lv;
import X.InterfaceC19531711My;
import X.InterfaceC19534911Oe;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GAppOrderDownloader;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.order.GWaitDownloadSDKInit;
import com.bytedance.gamecenter.base.order.OrderConstant$RESERVE_TYPE;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class GameCenterServiceImpl implements IGameCenterService {
    public static boolean LIZ;
    public static volatile GameCenterServiceImpl LIZIZ;

    public static GameCenterServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (GameCenterServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GameCenterServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final LegoTask getInitGameCenterTask() {
        return new InitGameCenterTask();
    }

    public static IGameCenterService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGameCenterService.class, false);
        if (serviceFromMap != null) {
            return (IGameCenterService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void onDownloadSdkInitFinish() {
        GameCenterBase.LJIIIIZZ().getClass();
        AtomicBoolean atomicBoolean = GWaitDownloadSDKInit.LIZIZ;
        synchronized (atomicBoolean) {
            atomicBoolean.set(true);
            Iterator it = ((CopyOnWriteArrayList) GWaitDownloadSDKInit.LIZ.getValue()).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ((C11NJ) it.next()).LIZ(false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void initGameCenterConfig(Context context) {
        LJ(context);
    }

    public static void LJ(Context context) {
        if (!LIZ) {
            C11NS c11ns = new C11NS();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            c11ns.LIZIZ = String.valueOf(appContextManager.getAppId());
            c11ns.LIZ = appContextManager.getAppName();
            c11ns.LIZJ = false;
            c11ns.LIZLLL = GameCenterRouteCertDataUtil.LIZ;
            c11ns.LJ = GameCenterRouteCertDataUtil.LIZIZ;
            C11NR c11nr = new C11NR(c11ns);
            GameCenterBase.LJIIIIZZ().LJIIIZ(context, C19534811Od.LIZ.LIZ(), c11nr);
            LIZ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final List<IBridgeMethod> registerGameCenterBridge(ContextProviderFactory contextProviderFactory) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C19537311Pc(contextProviderFactory));
        arrayList.add(new C19537711Pg(contextProviderFactory));
        arrayList.add(new C19537511Pe(contextProviderFactory));
        arrayList.add(new C19537411Pd(contextProviderFactory));
        arrayList.add(new C19537611Pf(contextProviderFactory));
        arrayList.add(new C811790VmA(contextProviderFactory));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void registerMiniAppMethod(Context context) {
        C120R c120r = new C120R(context);
        BdpHostMethodManager bdpHostMethodManager = BdpHostMethodManager.getInstance();
        Iterator it = ((ArrayList) c120r.c).iterator();
        while (it.hasNext()) {
            bdpHostMethodManager.registerHostMethod((BdpHostMethod) it.next());
        }
    }

    public static void LIZ(Context context, JSONObject jSONObject) throws JSONException {
        LJ(context);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("download_info").optJSONObject("download_settings");
        if (jSONObjectOptJSONObject == null) {
            GameCenterBase.LJIIIIZZ().LJII();
        } else {
            GameCenterBase.LJIIIIZZ().LJIIJ(jSONObjectOptJSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void orderGame(Context context, JSONObject jSONObject) throws JSONException {
        GameCenterBase gameCenterBaseLJIIIIZZ = GameCenterBase.LJIIIIZZ();
        gameCenterBaseLJIIIIZZ.getClass();
        if (jSONObject.optInt("action_type") == 1) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("order_info");
            if (gameCenterBaseLJIIIIZZ.LJII == null) {
                gameCenterBaseLJIIIIZZ.LJII = new C11OZ(context);
            }
            gameCenterBaseLJIIIIZZ.LJII.LJFF(context, jSONObjectOptJSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void registerJavaMethod(DMTJsBridge dMTJsBridge, WeakReference<Context> weakReference) {
        C19537211Pb c19537211Pb = new C19537211Pb(dMTJsBridge.getIesJsBridge());
        c19537211Pb.attach(weakReference);
        dMTJsBridge.registerJavaMethod("gsdk.subscribeApp", c19537211Pb);
        dMTJsBridge.registerJavaMethod("gsdk.unsubscribeApp", c19537211Pb);
        dMTJsBridge.registerJavaMethod("gsdk.downloadApp", c19537211Pb);
        dMTJsBridge.registerJavaMethod("gsdk.cancelDownloadApp", c19537211Pb);
        dMTJsBridge.registerJavaMethod("gsdk.orderApp", c19537211Pb);
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void cancelOrder(Context context, JSONObject jSONObject) {
        GameCenterBase gameCenterBaseLJIIIIZZ = GameCenterBase.LJIIIIZZ();
        if (gameCenterBaseLJIIIIZZ.LJII == null) {
            gameCenterBaseLJIIIIZZ.LJII = new C11OZ(context);
        }
        C11OZ c11oz = gameCenterBaseLJIIIIZZ.LJII;
        c11oz.getClass();
        C11OS c11os = new C11OS();
        if (jSONObject != null) {
            c11os.LIZLLL = jSONObject.optString("game_id", "");
            c11os.LJ = jSONObject.optInt("reserve_type", OrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType());
            c11os.LIZJ = jSONObject.optInt("promote_scene", 0);
        }
        c11oz.LIZ.getClass();
        GAppOrderDownloader.getInstance().LJFF(c11os);
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void action(Context context, JSONObject params, JSONObject extra) throws JSONException {
        LIZLLL(context, params, extra);
        if (C19534611Ob.LIZ(params)) {
            LIZ(context, params);
            LiveAdOuterService.LJIIL().LJIIIIZZ().LIZ(context, params, extra);
        } else {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(extra, "extra");
            GameCenterBase.LJIIIIZZ().LIZ(context, params, extra);
        }
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void getDownloadList(Context context, JSONObject jSONObject, InterfaceC19534911Oe interfaceC19534911Oe) {
        GameCenterBase gameCenterBaseLJIIIIZZ = GameCenterBase.LJIIIIZZ();
        InterfaceC19531711My interfaceC19531711My = new InterfaceC19531711My() { // from class: X.11Oc
            @Override // X.InterfaceC19531711My
            public final void onResult(JSONObject jSONObject2) {
                throw null;
            }
        };
        if (gameCenterBaseLJIIIIZZ.LJII == null) {
            gameCenterBaseLJIIIIZZ.LJII = new C11OZ(context);
        }
        C11OZ c11oz = gameCenterBaseLJIIIIZZ.LJII;
        c11oz.getClass();
        if (context != null && jSONObject != null) {
            DownloadComponentManager.getInstance().submitCPUTask(new C11N2(c11oz, context, jSONObject, interfaceC19531711My));
        }
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void unSubscribe(Context context, JSONObject params, JSONObject extra) throws JSONException {
        LIZLLL(context, params, extra);
        if (C19534611Ob.LIZ(params)) {
            LIZ(context, params);
            LiveAdOuterService.LJIIL().LJIIIIZZ().LJI(context, params, extra);
        } else {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(extra, "extra");
            GameCenterBase.LJIIIIZZ().LJIIL(context, params, extra);
        }
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void cancelDownload(Context context, JSONObject params, JSONObject extra) throws JSONException {
        LIZLLL(context, params, extra);
        if (C19534611Ob.LIZ(params)) {
            LIZ(context, params);
            LiveAdOuterService.LJIIL().LJIIIIZZ().LIZIZ(context, params, extra);
            return;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        GameCenterBase gameCenterBaseLJIIIIZZ = GameCenterBase.LJIIIIZZ();
        gameCenterBaseLJIIIIZZ.getClass();
        if (params.optInt("action_type") != 0) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("download_info");
        GameCenterBase.LIZIZ(jSONObjectOptJSONObject, extra);
        C11OZ c11oz = gameCenterBaseLJIIIIZZ.LJII;
        if (c11oz == null) {
            return;
        }
        c11oz.LIZ(context, jSONObjectOptJSONObject);
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void updateDownloadConfig(Context context, JSONObject params, JSONObject extra) throws JSONException {
        DownloadInfo downloadInfo;
        LIZLLL(context, params, extra);
        if (C19534611Ob.LIZ(params)) {
            LIZ(context, params);
            LiveAdOuterService.LJIIL().LJIIIIZZ().LJII(context, params, extra);
            return;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        GameCenterBase gameCenterBaseLJIIIIZZ = GameCenterBase.LJIIIIZZ();
        gameCenterBaseLJIIIIZZ.getClass();
        if (params.optInt("action_type") != 0) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("download_info");
        GameCenterBase.LIZIZ(jSONObjectOptJSONObject, extra);
        C11OZ c11oz = gameCenterBaseLJIIIIZZ.LJII;
        if (c11oz == null || jSONObjectOptJSONObject == null) {
            return;
        }
        c11oz.LIZ.getClass();
        List<DownloadInfo> downloadInfoList = Downloader.getInstance(context).getDownloadInfoList(jSONObjectOptJSONObject.optString("download_url"));
        if (downloadInfoList.isEmpty() || (downloadInfo = downloadInfoList.get(0)) == null) {
            return;
        }
        Downloader.getInstance(context).setThrottleNetSpeed(downloadInfo.getId(), jSONObjectOptJSONObject.optLong("throttle_net_speed", 0L));
    }

    public static void LIZLLL(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        Map<String, ?> all;
        Object value;
        boolean z;
        try {
            if (GameCenterBase.LJIIIIZZ().LJI().optInt("enable_task_group", 1) == 0) {
                return;
            }
            String strOptString = jSONObject.optString("task_group");
            if (TextUtils.isEmpty(strOptString) || (all = KevaSpAopHook.getSharedPreferences(context, "sp_download_task_info", 0).getAll()) == null) {
                return;
            }
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "sp_task_info_key_url", 0);
            SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context, "sp_task_group_info", 0);
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String string = sharedPreferences.getString(key, "");
                    if (!TextUtils.isEmpty(string)) {
                        key = string;
                    }
                    String string2 = sharedPreferences2.getString(key, "");
                    if (!TextUtils.isEmpty(string2) && TextUtils.equals(string2, strOptString) && (value = entry.getValue()) != null) {
                        try {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(value.toString()).optJSONObject("raw_data");
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("download_info");
                            boolean zLIZ = C19534611Ob.LIZ(jSONObject);
                            if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optJSONObject("ad_info") == null) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (zLIZ == z) {
                                if (z) {
                                    jSONObjectOptJSONObject2.put("ad_info", jSONObjectOptJSONObject.optJSONObject("ad_info"));
                                    return;
                                }
                                return;
                            } else if (z) {
                                jSONObjectOptJSONObject2.put("ad_info", jSONObjectOptJSONObject.optJSONObject("ad_info"));
                                jSONObject2.put("gamecp_is_ad", 1);
                                return;
                            } else {
                                jSONObjectOptJSONObject2.put("ad_info", (Object) null);
                                jSONObject2.put("gamecp_is_ad", 0);
                                return;
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gam17", "htagr", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gam17", "htagr", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ss.android.ugc.aweme.IGameCenterService
    public final void subscribe(Context context, JSONObject params, JSONObject extra, final C11PG iDownloadListener) throws JSONException {
        LIZLLL(context, params, extra);
        if (C19534611Ob.LIZ(params)) {
            LIZ(context, params);
            LiveAdOuterService.LJIIL().LJIIIIZZ().LJFF(context, params, extra, iDownloadListener);
            return;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(iDownloadListener, "iDownloadListener");
        LJ(context);
        GameCenterBase.LJIIIIZZ().LJIIJJI(context, params, extra, new InterfaceC19528811Lv() { // from class: X.11PD
            @Override // X.InterfaceC19528811Lv
            public final void k(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener2
            public final void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onIdle() {
                C11PE.LIZ(0, null, iDownloadListener);
            }

            @Override // X.InterfaceC19528811Lv
            public final void onUpdate() {
                C11PE.LIZ(7, null, iDownloadListener);
            }

            @Override // X.InterfaceC19528811Lv
            public final void onShow() {
                iDownloadListener.LIZ(new C11QX(11, 0L, 0L, 0L, 0L, null, 0, false, null, null, 2046));
            }

            @Override // X.InterfaceC19528811Lv
            public final void C0(DownloadShortInfo downloadShortInfo) {
                C11PE.LIZ(4, downloadShortInfo, iDownloadListener);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                C11PE.LIZ(5, downloadShortInfo, iDownloadListener);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                C11PE.LIZ(3, downloadShortInfo, iDownloadListener);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onInstalled(DownloadShortInfo downloadShortInfo) {
                C11PE.LIZ(6, downloadShortInfo, iDownloadListener);
            }

            @Override // X.InterfaceC19528811Lv
            public final void LLLFF(JSONObject jSONObject) {
                iDownloadListener.LIZ(new C11QX(10, 0L, 0L, 0L, 0L, null, 0, false, jSONObject, null, 1534));
            }

            @Override // X.InterfaceC19528811Lv
            public final void Q0(JSONObject jSONObject) {
                iDownloadListener.LIZ(new C11QX(9, 0L, 0L, 0L, 0L, null, 0, false, null, jSONObject, 1022));
            }

            @Override // X.InterfaceC19528811Lv
            public final void S0(JSONObject jSONObject) {
                iDownloadListener.LIZ(new C11QX(8, 0L, 0L, 0L, 0L, null, 0, false, null, jSONObject, 1022));
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
                C11PE.LIZ(1, downloadShortInfo, iDownloadListener);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
                C11PE.LIZ(2, downloadShortInfo, iDownloadListener);
            }

            @Override // X.InterfaceC19528811Lv
            public final void onInstallFailed(DownloadShortInfo downloadShortInfo, int i) {
                if (downloadShortInfo != null) {
                    downloadShortInfo.failStatus = i;
                }
                C11PE.LIZ(13, downloadShortInfo, iDownloadListener);
            }

            @Override // X.InterfaceC19528811Lv
            public final void onJumpInstall(DownloadShortInfo downloadShortInfo, int i) {
                if (downloadShortInfo != null) {
                    downloadShortInfo.failStatus = i;
                }
                C11PE.LIZ(12, downloadShortInfo, iDownloadListener);
            }
        });
    }
}

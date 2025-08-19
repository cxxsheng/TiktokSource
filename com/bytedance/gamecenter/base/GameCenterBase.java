package com.bytedance.gamecenter.base;

import X.C11M0;
import X.C11NB;
import X.C11ND;
import X.C11NH;
import X.C11NK;
import X.C11NR;
import X.C11OZ;
import X.C11P1;
import X.C19528311Lq;
import X.C19529011Lx;
import X.C19529111Ly;
import X.C19533711Ns;
import X.C19536311Os;
import X.C406610FqC;
import X.InterfaceC19528811Lv;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.order.GWaitDownloadSDKInit;
import com.bytedance.gamecenter.base.order.GlobalDownloadCompleteListener;
import com.bytedance.gamecenter.base.order.SdkInitStatusEnum;
import com.bytedance.gamecenter.base.order.ws.OrderDownloadByWebSocketManager;
import com.bytedance.gamecenter.base.order.ws.impl.OrderDownloadByWebSocketImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class GameCenterBase {
    public static volatile GameCenterBase LJIIJ;
    public volatile boolean LIZ;
    public boolean LIZIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public Map<String, Object> LJFF;
    public IGameCPBridge LJI;
    public C11OZ LJII;
    public final C19529111Ly LJIIIIZZ = new C19529111Ly();
    public C11NR LJIIIZ;

    public final JSONObject LJI() {
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public static GameCenterBase LJIIIIZZ() {
        if (LJIIJ == null) {
            synchronized (GameCenterBase.class) {
                if (LJIIJ == null) {
                    LJIIJ = new GameCenterBase();
                }
            }
        }
        return LJIIJ;
    }

    public final JSONObject LJFF() {
        JSONObject jSONObject = this.LIZLLL;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = this.LIZJ;
        if (jSONObject2 != null) {
            this.LIZLLL = jSONObject2.optJSONObject("download_settings");
        }
        if (this.LIZLLL == null) {
            this.LIZLLL = new JSONObject();
        }
        return this.LIZLLL;
    }

    public final JSONObject LJII() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.LJ;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        JSONObject jSONObject3 = this.LIZJ;
        if (jSONObject3 != null) {
            jSONObject = jSONObject3.optJSONObject("h5_download_settings");
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectLJFF = LJFF();
        Iterator<String> itKeys = jSONObjectLJFF.keys();
        while (itKeys != null) {
            try {
                if (!itKeys.hasNext()) {
                    break;
                }
                String next = itKeys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.put(next, jSONObjectLJFF.opt(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gam28", "gh5dowset1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.LJ = jSONObject;
        return jSONObject;
    }

    public void prepareLiveSettings(Map<String, Object> map) {
        this.LJFF = map;
    }

    public void setGameCPBridge(IGameCPBridge iGameCPBridge) {
        this.LJI = iGameCPBridge;
    }

    public void handleWsMessage(JSONObject jSONObject) {
        OrderDownloadByWebSocketImpl orderDownloadByWebSocketImpl = OrderDownloadByWebSocketManager.LIZ;
        orderDownloadByWebSocketImpl.getClass();
        if (C19533711Ns.LJIIJ()) {
            GWaitDownloadSDKInit.LIZ(new C11ND(orderDownloadByWebSocketImpl, jSONObject));
        } else {
            orderDownloadByWebSocketImpl.LJI(jSONObject, SdkInitStatusEnum.DEFAULT);
        }
    }

    public final JSONObject LJIIJ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectLJFF = LJFF();
        Iterator<String> itKeys = jSONObjectLJFF.keys();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    if (!jSONObject.has(next)) {
                        jSONObject.put(next, jSONObjectLJFF.opt(next));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gam28", "merdowset1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return jSONObject;
    }

    public static void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject == null) {
                try {
                    jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gam28", "aex", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            ToolUtils.copyJson(jSONObject2, jSONObjectOptJSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, java.lang.String> LIZLLL(java.lang.String r8, java.util.Map<java.lang.String, java.lang.Object> r9) {
        /*
            r7 = this;
            boolean r0 = r7.LIZIZ
            java.lang.String r6 = ""
            if (r0 != 0) goto L2f
            X.11NR r0 = r7.LJIIIZ     // Catch: java.lang.Exception -> L31
            if (r0 == 0) goto L2f
            kotlin.jvm.functions.Function1<java.lang.String, java.lang.String> r1 = r0.LIZJ     // Catch: java.lang.Exception -> L31
            if (r1 == 0) goto L16
            r0 = 0
            java.lang.Object r5 = r1.invoke(r0)     // Catch: java.lang.Exception -> L31
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L31
            goto L17
        L16:
            r5 = r6
        L17:
            X.11NR r0 = r7.LJIIIZ     // Catch: java.lang.Exception -> L2d
            kotlin.jvm.functions.Function2<java.lang.String, java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.LIZLLL     // Catch: java.lang.Exception -> L2d
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r0.invoke(r8, r6)     // Catch: java.lang.Exception -> L2d
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Exception -> L2d
            if (r9 == 0) goto L28
            r0.putAll(r9)     // Catch: java.lang.Exception -> L2d
        L28:
            java.lang.String r2 = X.C0PKN.LIZ(r0)     // Catch: java.lang.Exception -> L2d
            goto L3f
        L2d:
            r4 = move-exception
            goto L33
        L2f:
            r2 = r6
            goto L40
        L31:
            r4 = move-exception
            r5 = r6
        L33:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.gam1.ba.gam28"
            java.lang.String r0 = "createRouteOutCertData"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L3e:
            r2 = r6
        L3f:
            r6 = r5
        L40:
            kotlin.Pair r1 = new kotlin.Pair
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L4a
            java.lang.String r6 = "1026220034"
        L4a:
            r1.<init>(r6, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecenter.base.GameCenterBase.LIZLLL(java.lang.String, java.util.Map):kotlin.Pair");
    }

    public final void LJIIIZ(Context context, JSONObject jSONObject, C11NR c11nr) {
        if (!this.LIZ) {
            synchronized (this) {
                if (!this.LIZ) {
                    LJ(context, jSONObject, c11nr);
                    this.LIZ = true;
                }
            }
        }
    }

    public static void LIZJ(String str, List list, JSONObject jSONObject) {
        List<String> listLIZIZ;
        List<String> listLIZIZ2;
        if (!list.isEmpty()) {
            String strOptString = jSONObject.optString("compressed_download_url");
            String strOptString2 = jSONObject.optString("micro_pkg_download_url");
            String strOptString3 = jSONObject.optString("patch_download_url");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("micro_pkg_backup_urls");
            List<String> listLIZIZ3 = null;
            if (jSONArrayOptJSONArray != null) {
                listLIZIZ = C11NK.LIZIZ(jSONArrayOptJSONArray);
            } else {
                listLIZIZ = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("compressed_backup_urls");
            if (jSONArrayOptJSONArray2 != null) {
                listLIZIZ2 = C11NK.LIZIZ(jSONArrayOptJSONArray2);
            } else {
                listLIZIZ2 = null;
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("patch_backup_urls");
            if (jSONArrayOptJSONArray3 != null) {
                listLIZIZ3 = C11NK.LIZIZ(jSONArrayOptJSONArray3);
            }
            C406610FqC.LIZ(str, list, strOptString, listLIZIZ, strOptString2, listLIZIZ2, strOptString3, listLIZIZ3);
        }
    }

    public final void LJ(Context context, JSONObject jSONObject, C11NR c11nr) {
        if (C19533711Ns.LJI() && context != null) {
            C11NB.LIZ = context.getApplicationContext();
        }
        this.LIZLLL = null;
        this.LJ = null;
        this.LIZJ = jSONObject;
        this.LJIIIZ = c11nr;
        this.LIZIZ = c11nr.LIZIZ;
        this.LJIIIIZZ.getClass();
        if (context != null) {
            try {
                TTDownloader.inst(context).addDownloadCompletedListener(new GlobalDownloadCompleteListener());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gap3", "in", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        final C19536311Os c19536311OsLJIIIIZZ = C19536311Os.LJIIIIZZ();
        c19536311OsLJIIIIZZ.getClass();
        if (LJIIIIZZ().LIZIZ) {
            DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: X.11NC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c19536311OsLJIIIIZZ.LJIILL();
                }
            }, 5000L);
        } else {
            c19536311OsLJIIIIZZ.LJIILL();
        }
    }

    public final void LJIIL(Context context, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int iOptInt = jSONObject.optInt("action_type");
        if (iOptInt == 0) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("download_info");
            LIZIZ(jSONObjectOptJSONObject, jSONObject2);
            C11OZ c11oz = this.LJII;
            if (c11oz != null) {
                c11oz.LJII(context, jSONObjectOptJSONObject);
                return;
            }
            return;
        }
        if (iOptInt == 1) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("order_info");
            LIZIZ(jSONObjectOptJSONObject2, jSONObject2);
            C19529111Ly c19529111Ly = this.LJIIIIZZ;
            if (jSONObjectOptJSONObject2 == null) {
                c19529111Ly.getClass();
                return;
            }
            ((HashMap) c19529111Ly.LIZ).remove(jSONObjectOptJSONObject2.optString("order_id"));
            return;
        }
        if (iOptInt != 3) {
            return;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("download_info");
        LIZIZ(jSONObjectOptJSONObject3, jSONObject2);
        C19536311Os c19536311OsLJIIIIZZ = C19536311Os.LJIIIIZZ();
        c19536311OsLJIIIIZZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unSubscribe params = ");
        sb.append(jSONObjectOptJSONObject3);
        StringBuilderCache.release(sb);
        if (jSONObjectOptJSONObject3 == null) {
            return;
        }
        int iOptInt2 = jSONObjectOptJSONObject3.optInt("token", -1);
        String strOptString = jSONObjectOptJSONObject3.optString("download_url");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unSubscribe token = ");
        sb2.append(iOptInt2);
        StringBuilderCache.release(sb2);
        Map map = (Map) ((ConcurrentHashMap) c19536311OsLJIIIIZZ.LJ).get(strOptString);
        if (map != null) {
            map.remove(Integer.valueOf(iOptInt2));
            if (map.isEmpty()) {
                ((ConcurrentHashMap) c19536311OsLJIIIIZZ.LJ).remove(strOptString);
            }
        }
        ((ConcurrentHashMap) c19536311OsLJIIIIZZ.LJIIIZ(iOptInt2, null, strOptString).a).remove(Integer.valueOf(iOptInt2));
    }

    public final boolean LIZ(Context context, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String strOptString;
        Boolean bool;
        int iOptInt = jSONObject.optInt("action_type");
        if (iOptInt == 0) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("download_info");
            LIZIZ(jSONObjectOptJSONObject, jSONObject2);
            C11OZ c11oz = this.LJII;
            if (c11oz != null) {
                c11oz.LIZIZ(context, jSONObjectOptJSONObject);
            }
        } else if (iOptInt == 1) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("order_info");
            LIZIZ(jSONObjectOptJSONObject2, jSONObject2);
            C19529111Ly c19529111Ly = this.LJIIIIZZ;
            c19529111Ly.getClass();
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString2 = jSONObjectOptJSONObject2.optString("order_id");
                String strOptString3 = jSONObjectOptJSONObject2.optString("has_reserve_url");
                if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                    HashMap map = new HashMap();
                    map.put("unified_game_id", strOptString2);
                    DownloadComponentManager.getInstance().submitCPUTask(new C11M0(C19529111Ly.LIZ(strOptString3, map), new C19529011Lx(c19529111Ly, jSONObjectOptJSONObject2)));
                    return false;
                }
            }
        } else if (iOptInt == 3) {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("download_info");
            LIZIZ(jSONObjectOptJSONObject3, jSONObject2);
            C19536311Os c19536311OsLJIIIIZZ = C19536311Os.LJIIIIZZ();
            if (jSONObjectOptJSONObject3 == null) {
                c19536311OsLJIIIIZZ.getClass();
                return false;
            }
            if (c19536311OsLJIIIIZZ.LIZJ(jSONObjectOptJSONObject3, null, 2)) {
                long id = 0;
                if (c19536311OsLJIIIIZZ.LJII(jSONObjectOptJSONObject3) != 4 && ToolUtils.getExternalAvailableSpaceBytes(0L) < jSONObjectOptJSONObject3.optLong("size")) {
                    Map<Integer, InterfaceC19528811Lv> mapLJIIJJI = c19536311OsLJIIIIZZ.LJIIJJI(jSONObjectOptJSONObject3.optString("download_url"));
                    DownloadShortInfo downloadShortInfo = new DownloadShortInfo();
                    downloadShortInfo.fileName = "";
                    downloadShortInfo.realPercent = 0;
                    downloadShortInfo.failStatus = 3;
                    C19536311Os.LJIIL(mapLJIIJJI, downloadShortInfo, -1);
                    C11P1.LIZ(3, "pre_fail_start", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject3));
                    return false;
                }
                String strOptString4 = jSONObjectOptJSONObject3.optString("download_url");
                boolean zOptBoolean = jSONObjectOptJSONObject3.optBoolean("only_wifi");
                AdDownloadModel adDownloadModelLIZLLL = (AdDownloadModel) ((ConcurrentHashMap) c19536311OsLJIIIIZZ.LIZJ).get(strOptString4);
                if (adDownloadModelLIZLLL == null) {
                    adDownloadModelLIZLLL = C19536311Os.LIZLLL(jSONObjectOptJSONObject3);
                    if (adDownloadModelLIZLLL != null) {
                    }
                    C11NH.LIZJ(jSONObjectOptJSONObject3, false);
                    TTDownloader.inst(C11NB.LIZ()).action(strOptString4, id, 2, c19536311OsLJIIIIZZ.LIZ, new AdDownloadController.Builder().build());
                    strOptString = jSONObjectOptJSONObject3.optString("md5");
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_click_start", 0);
                    if (strOptString == null && strOptString.length() != 0) {
                        try {
                            Map<String, ?> all = sharedPreferences.getAll();
                            if (!all.isEmpty()) {
                                Intrinsics.checkNotNull(all);
                                for (Map.Entry<String, ?> entry : all.entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (Intrinsics.areEqual(key, strOptString)) {
                                        if ((value instanceof Boolean) && (bool = (Boolean) value) != null) {
                                            if (!bool.booleanValue()) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                            C11P1.LIZ(0, "pre_click_start", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject3));
                            C11NH.LIZIZ(jSONObjectOptJSONObject3, false);
                            return true;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.gam71", "canrclst", "java/lang/Throwable", ProfileManager.VERSION);
                            return true;
                        }
                    }
                }
                adDownloadModelLIZLLL.setNeedWifi(zOptBoolean);
                id = adDownloadModelLIZLLL.getId();
                C11NH.LIZJ(jSONObjectOptJSONObject3, false);
                TTDownloader.inst(C11NB.LIZ()).action(strOptString4, id, 2, c19536311OsLJIIIIZZ.LIZ, new AdDownloadController.Builder().build());
                strOptString = jSONObjectOptJSONObject3.optString("md5");
                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_click_start", 0);
                return strOptString == null ? true : true;
            }
        }
        return false;
    }

    public final void LJIIJJI(Context context, JSONObject jSONObject, JSONObject jSONObject2, InterfaceC19528811Lv interfaceC19528811Lv) throws JSONException {
        int iOptInt = jSONObject.optInt("action_type");
        if (iOptInt == 0) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("download_info");
            LIZIZ(jSONObjectOptJSONObject, jSONObject2);
            if (this.LJII == null) {
                this.LJII = new C11OZ(context);
            }
            this.LJII.LJI(context, jSONObjectOptJSONObject, interfaceC19528811Lv, false);
            return;
        }
        if (iOptInt == 1) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("order_info");
            LIZIZ(jSONObjectOptJSONObject2, jSONObject2);
            C19529111Ly c19529111Ly = this.LJIIIIZZ;
            c19529111Ly.getClass();
            if (jSONObjectOptJSONObject2 == null || interfaceC19528811Lv == null) {
                return;
            }
            String strOptString = jSONObjectOptJSONObject2.optString("order_id");
            String strOptString2 = jSONObjectOptJSONObject2.optString("has_reserve_url");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                return;
            }
            HashMap map = new HashMap();
            map.put("unified_game_id", strOptString);
            DownloadComponentManager.getInstance().submitCPUTask(new C11M0(C19529111Ly.LIZ(strOptString2, map), new C19528311Lq(c19529111Ly, interfaceC19528811Lv)));
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            ((HashMap) c19529111Ly.LIZ).put(strOptString, interfaceC19528811Lv);
            return;
        }
        if (iOptInt == 2) {
            if (interfaceC19528811Lv == null) {
                return;
            }
            interfaceC19528811Lv.onShow();
        } else {
            if (iOptInt != 3) {
                return;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("download_info");
            LIZIZ(jSONObjectOptJSONObject3, jSONObject2);
            C19536311Os c19536311OsLJIIIIZZ = C19536311Os.LJIIIIZZ();
            c19536311OsLJIIIIZZ.getClass();
            if (jSONObjectOptJSONObject3 == null) {
                return;
            }
            int iOptInt2 = jSONObjectOptJSONObject3.optInt("token");
            String strOptString3 = jSONObjectOptJSONObject3.optString("download_url");
            if (!c19536311OsLJIIIIZZ.LIZJ(jSONObjectOptJSONObject3, interfaceC19528811Lv, 1)) {
                return;
            }
            c19536311OsLJIIIIZZ.LJIIZILJ(strOptString3, jSONObjectOptJSONObject3, iOptInt2, interfaceC19528811Lv);
        }
    }
}

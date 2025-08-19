package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.AbstractC481060Imz;
import X.C472370IXo;
import X.C481100In3;
import X.C489900J2z;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.MiscModule;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.ScGameEventService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class NavigateGameModule implements IBridgeModule {
    public final JSONObject LIZ = new JSONObject();
    public final C481100In3 LIZIZ = new AbstractC481060Imz() { // from class: X.0In3
        @Override // X.AbstractC481060Imz
        public final String LIZ(String str, String str2) {
            return null;
        }

        @Override // X.AbstractC481060Imz
        public final String LIZLLL(String str, String str2) {
            return null;
        }

        @Override // X.AbstractC481060Imz
        public final String LJ(String str, String str2) {
            return null;
        }

        @Override // X.AbstractC481060Imz
        public final String LJIIIIZZ(String str, String str2) {
            return null;
        }

        @Override // X.AbstractC481060Imz
        public final boolean LJIIIZ() {
            return false;
        }

        @Override // X.AbstractC481060Imz
        public final String[] LJIIJJI(String str, String str2, String str3) {
            return new String[0];
        }

        @Override // X.AbstractC481060Imz
        public final String LJIIL(String str, String str2, String str3) {
            return null;
        }

        @Override // X.AbstractC481060Imz
        public final void LJIILIIL(String str, String str2, String str3) {
        }

        @Override // X.AbstractC481060Imz
        public final String LJIILJJIL(String str, String str2) {
            return null;
        }

        @Override // X.AbstractC481060Imz
        public final String LIZJ(String str, String str2) {
            return AbstractC481060Imz.LIZIZ(LJI(), str2, "navigate_game");
        }
    };
    public final String LIZJ;
    public final BdpAppContext LIZLLL;

    public String getLastNavigateMsg() {
        return this.LIZJ;
    }

    public final String LIZ() {
        String strLIZJ = LIZJ("", "current");
        File file = new File(strLIZJ);
        if (!file.exists()) {
            file.mkdirs();
        }
        return strLIZJ;
    }

    public void onResume(String str) {
        SchemaInfo schemaInfo = SchemaInfo.parse(str);
        HashMap map = new HashMap();
        attachRefererInfoToMap(str, map);
        String strLIZIZ = LIZIZ(schemaInfo.getAppId());
        if (!TextUtils.isEmpty(strLIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OnResume: ");
            sb.append(strLIZIZ);
            BdpLogger.d("NavigateGameModule", StringBuilderCache.release(sb));
            map.put("navigate_msg", strLIZIZ);
        }
        if (MiscModule.LJFF == MiscModule.eContainerType.Unity) {
            UNBridge.call("OnGameResumeEvent", map);
        }
        HashMap map2 = new HashMap();
        map2.put("onShow", Boolean.TRUE);
        attachRefererInfoToMapV2(str, map2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OnAppShowEvent-->");
        sb2.append(map2);
        BdpLogger.d("NavigateGameModule", StringBuilderCache.release(sb2));
        UNBridge.call("OnAppShowEvent", map2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ(java.lang.String r12) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r12)
            java.lang.String r0 = "_navigate_msg.txt"
            r1.append(r0)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r11.LIZ()
            r1.<init>(r0, r7)
            boolean r0 = r1.exists()
            r10 = 0
            if (r0 == 0) goto La4
            java.lang.String r8 = "java/io/IOException"
            java.lang.String r6 = "1"
            java.lang.String r5 = "lo"
            java.lang.String r4 = "c.mi.me.min1.ubasicbase.sta.sta2.mod1.nav1"
            java.lang.String r9 = ""
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            java.lang.String r0 = r11.LIZ()     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            r1.<init>(r0, r7)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            if (r0 == 0) goto L61
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L94
            r0.<init>(r3)     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L94
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L94
            r2.<init>(r0)     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L94
        L48:
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L94
            if (r1 == 0) goto L60
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L94
            r0.<init>()     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L94
            r0.append(r9)     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L94
            r0.append(r1)     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L94
            java.lang.String r9 = r0.toString()     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L94
            goto L48
        L5e:
            r1 = move-exception
            goto L6b
        L60:
            r10 = r3
        L61:
            if (r10 == 0) goto L80
            r10.close()     // Catch: java.io.IOException -> L79
            goto L80
        L67:
            r1 = move-exception
            goto L96
        L69:
            r1 = move-exception
            r3 = r10
        L6b:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Throwable -> L94
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L94
            if (r3 == 0) goto L80
            r3.close()     // Catch: java.io.IOException -> L79
            goto L80
        L79:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r8, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L80:
            r10 = r9
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r11.LIZ()
            r1.<init>(r0, r7)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L93
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r1)
        L93:
            return r10
        L94:
            r1 = move-exception
            r10 = r3
        L96:
            if (r10 == 0) goto La3
            r10.close()     // Catch: java.io.IOException -> L9c
            throw r1
        L9c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r8, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        La3:
            throw r1
        La4:
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "loadAndClearNavigateMsg: 游戏"
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = "不包含未消费的拉起信息"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "NavigateGameModule"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r0, r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.NavigateGameModule.LIZIZ(java.lang.String):java.lang.String");
    }

    public void onResumeByCloud(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResumeByCloud scheme = ");
        sb.append(str);
        BdpLogger.e("imcz", StringBuilderCache.release(sb));
        SchemaInfo schemaInfo = SchemaInfo.parse(str);
        HashMap map = new HashMap();
        attachRefererInfoToMap(str, map);
        String strLIZIZ = LIZIZ(schemaInfo.getAppId());
        if (!TextUtils.isEmpty(strLIZIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("OnResume: ");
            sb2.append(strLIZIZ);
            BdpLogger.d("NavigateGameModule", StringBuilderCache.release(sb2));
            map.put("navigate_msg", strLIZIZ);
        }
        if (MiscModule.LJFF == MiscModule.eContainerType.Unity) {
            UNBridge.call("OnGameResumeEvent", map);
        }
        HashMap map2 = new HashMap();
        map2.put("onShow", Boolean.TRUE);
        attachRefererInfoToMapV2(str, map2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("OnAppShowEvent-->");
        sb3.append(map2);
        BdpLogger.d("NavigateGameModule", StringBuilderCache.release(sb3));
        C489900J2z.LIZ().LJIJI("OnAppShowEvent", map2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0In3] */
    public NavigateGameModule(Activity activity, BdpAppContext bdpAppContext) throws Throwable {
        this.LIZLLL = bdpAppContext;
        String strLIZIZ = LIZIZ((String) C472370IXo.LIZ("appID", ""));
        this.LIZJ = strLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Last:");
        sb.append(strLIZIZ);
        BdpLogger.d("NavigateGameModule", StringBuilderCache.release(sb));
    }

    public void attachRefererInfoToMap(String str, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        JSONObject refererInfo = SchemaInfo.parse(str).getRefererInfo();
        if (refererInfo != null) {
            if (refererInfo.has("appid") && refererInfo.optString("appid") != null) {
                String strOptString = refererInfo.optString("appid");
                strOptString.toString();
                if (!TextUtils.isEmpty(strOptString)) {
                    String strOptString2 = refererInfo.optString("appid");
                    strOptString2.toString();
                    map.put("navigate_from_appId", strOptString2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResume: navigate_from_appId: ");
                    String strOptString3 = refererInfo.optString("appid");
                    strOptString3.toString();
                    sb.append(strOptString3);
                    BdpLogger.d("NavigateGameModule", StringBuilderCache.release(sb));
                }
            }
            if (refererInfo.has("extraData") && refererInfo.optString("extraData") != null) {
                String strOptString4 = refererInfo.optString("extraData");
                strOptString4.toString();
                map.put("extraData", strOptString4);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onResume: extraData: ");
                String strOptString5 = refererInfo.optString("extraData");
                strOptString5.toString();
                sb2.append(strOptString5);
                BdpLogger.d("NavigateGameModule", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        BdpLogger.d("NavigateGameModule", "onResume: no referer info");
    }

    public void attachRefererInfoToMapV2(String str, Map<String, Object> map) {
        if (map != null && !TextUtils.isEmpty(str)) {
            SchemaInfo schemaInfo = SchemaInfo.parse(str);
            if (schemaInfo == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("schema parse error: ");
                sb.append(str);
                BdpLogger.d("NavigateGameModule", StringBuilderCache.release(sb));
                return;
            }
            String scene = schemaInfo.getScene();
            if (!TextUtils.isEmpty(scene)) {
                map.put(Scene.SCENE_SERVICE, scene);
            } else {
                BdpLogger.d("NavigateGameModule", "onResume: schema not contains scene");
            }
            Object query = schemaInfo.getQuery();
            if (query != null) {
                map.put("query", query);
            } else {
                BdpLogger.d("NavigateGameModule", "onResume: schema not contains query");
            }
            JSONObject refererInfo = schemaInfo.getRefererInfo();
            if (refererInfo != null) {
                HashMap map2 = new HashMap();
                String strOptString = refererInfo.optString("appId");
                if (!TextUtils.isEmpty(strOptString)) {
                    map2.put("appId", strOptString);
                } else {
                    BdpLogger.d("NavigateGameModule", "onResume: schema not contains appid");
                }
                String strOptString2 = refererInfo.optString("extraData");
                if (!TextUtils.isEmpty(strOptString2)) {
                    map2.put("extraData", strOptString2);
                } else {
                    BdpLogger.d("NavigateGameModule", "onResume: schema not contains extraData");
                }
                map.put("refererInfo", map2);
            } else {
                BdpLogger.d("NavigateGameModule", "onResume: no refererInfo");
            }
            map.put("launch_from", schemaInfo.getLaunchFrom());
            map.put("location", schemaInfo.getLocation());
            return;
        }
        BdpLogger.d("NavigateGameModule", "map or schema is null");
    }

    @UNBridgeMethod
    public void onNavigateToGame(@UNBridgeParam("appId") String str, @UNBridgeParam("query") JSONArray jSONArray, @UNBridgeParam("extraData") String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appid : ");
        sb.append(str);
        BdpLogger.d("NavigateGameModule", StringBuilderCache.release(sb));
        ((ScGameEventService) this.LIZLLL.getService(ScGameEventService.class)).navigateToGame(str, jSONArray, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @UNBridgeMethod
    public void saveNavigateMsg(@UNBridgeParam("time") int i, @UNBridgeParam("cp_customize_msg") String str, @UNBridgeParam("from_app_id") String str2) throws JSONException, IOException {
        FileOutputStream fileOutputStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time : ");
        sb.append(i);
        sb.append(", cp_customize_msg : ");
        sb.append(str);
        sb.append(", from :");
        sb.append(str2);
        BdpLogger.d("NavigateGameModule", StringBuilderCache.release(sb));
        try {
            this.LIZ.put("time", i);
            this.LIZ.put("cp_customize_msg", str);
            this.LIZ.put("navigate_to_app_id", C472370IXo.LIZ("appID", ""));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.nav1", "sanav2ms", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ?? r2 = {"saveNavigateMsg: " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ)};
        BdpLogger.d("NavigateGameModule", r2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ);
        File file = new File(LIZ(), str2 + "_navigate_msg.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.nav1", "sa", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        if (file.exists()) {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes());
                        r2 = fileOutputStream;
                    } catch (IOException e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.nav1", "sa", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        r2 = fileOutputStream;
                        if (fileOutputStream == null) {
                            return;
                        }
                        r2.close();
                    }
                } catch (Throwable th) {
                    if (r2 != 0) {
                        try {
                            r2.close();
                            throw th;
                        } catch (IOException e4) {
                            CatcherTrace.reportThrowable(e4, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.nav1", "sa", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                fileOutputStream = null;
            } catch (Throwable th2) {
                throw th2;
            }
            try {
                r2.close();
            } catch (IOException e6) {
                CatcherTrace.reportThrowable(e6, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.nav1", "sa", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
            }
        }
    }
}

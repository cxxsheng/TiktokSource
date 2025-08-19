package com.tt.miniapp.secure;

import android.app.Application;
import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.secure.HttpSecureControlResult;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class HttpSecureController {
    public static final HttpSecureController INSTANCE = new HttpSecureController();
    public static final HashMap<String, Boolean> upgradeRecords = new HashMap<>();

    public final boolean isHttpScheme(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null);
    }

    private final List<String> jsonArrayToList(JSONArray jSONArray) {
        if (jSONArray != null) {
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.optString(i));
            }
            return arrayList;
        }
        return null;
    }

    private final void mpHttpIntercept(BdpAppContext bdpAppContext, String str, String str2) {
        Event.Builder builder = Event.builder("mp_http_intercept_monitor", bdpAppContext, null, null);
        builder.kv("url", str);
        builder.kv("scene_type", str2);
        builder.flush();
    }

    public final void mpHttpAutoUpgrade(BdpAppContext bdpAppContext, String str, HttpAutoUpgradeResult httpAutoUpgradeResult) {
        String str2;
        if (httpAutoUpgradeResult.isSuccess()) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        String host = Uri.parse(httpAutoUpgradeResult.getHttpsUrl()).getHost();
        Event.Builder builder = Event.builder("mp_http_auto_upgrade_monitor", bdpAppContext, null, null);
        builder.kv("result_type", str2);
        builder.kv("host", host);
        builder.kv("cost_time", Long.valueOf(httpAutoUpgradeResult.getCostTime()));
        builder.kv("error_msg", httpAutoUpgradeResult.getErrMsg());
        builder.kv(PushMessageHelper.ERROR_TYPE, httpAutoUpgradeResult.getErrType());
        builder.kv("scene_type", str);
        builder.flush();
    }

    public final HttpSecureControlResult execSecureControl(BdpAppContext bdpAppContext, String str, Map<String, String> map, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!isHttpScheme(str)) {
            return null;
        }
        HttpSecureControlResult.Builder builder = new HttpSecureControlResult.Builder(str, scene);
        if (!tryIntercept(bdpAppContext, str, scene, builder)) {
            tryAutoUpgrade(bdpAppContext, str, map, scene, !Intrinsics.areEqual(scene, "web-view"), builder);
        }
        return builder.build();
    }

    private final boolean tryIntercept(BdpAppContext bdpAppContext, String str, String str2, HttpSecureControlResult.Builder builder) {
        boolean z;
        boolean zContains;
        boolean zContains2;
        boolean zContains3;
        if (bdpAppContext == null) {
            return false;
        }
        String appId = bdpAppContext.getAppInfo().getAppId();
        JSONObject jSONObject = SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_HTTP_REQUEST_CONFIG, Settings.BdpHttpRequestConfig.HTTP_INTERCEPT_CONFIG);
        if (jSONObject != null) {
            if (jSONObject.optInt("main_switch") == 1) {
                z = true;
            } else {
                z = false;
            }
            HttpSecureController httpSecureController = INSTANCE;
            List<String> listJsonArrayToList = httpSecureController.jsonArrayToList(jSONObject.optJSONArray("white_list"));
            List<String> listJsonArrayToList2 = httpSecureController.jsonArrayToList(jSONObject.optJSONArray("black_list"));
            List<String> listJsonArrayToList3 = httpSecureController.jsonArrayToList(jSONObject.optJSONArray("white_list_scene"));
            if (listJsonArrayToList != null) {
                zContains = CollectionsKt___CollectionsKt.contains(listJsonArrayToList, appId);
            } else {
                zContains = false;
            }
            if (listJsonArrayToList2 != null) {
                zContains2 = CollectionsKt___CollectionsKt.contains(listJsonArrayToList2, appId);
            } else {
                zContains2 = false;
            }
            if (listJsonArrayToList3 != null) {
                zContains3 = listJsonArrayToList3.contains(str2);
            } else {
                zContains3 = false;
            }
            if (((z && !zContains) || zContains2) && !zContains3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept http request,config = ");
                sb.append(jSONObject);
                sb.append(",  appId = ");
                sb.append(appId);
                sb.append(" , url = ");
                sb.append(str);
                BdpLogger.i("HttpSecureController", StringBuilderCache.release(sb));
                httpSecureController.mpHttpIntercept(bdpAppContext, str, str2);
                if (builder != null) {
                    builder.setShouldIntercept(true);
                }
                return true;
            }
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setting config not intercept http , appId = ");
            sb2.append(appId);
            sb2.append(", url = ");
            sb2.append(str);
            BdpLogger.d("HttpSecureController", StringBuilderCache.release(sb2));
        }
        if (builder != null) {
            builder.setShouldIntercept(false);
        }
        return false;
    }

    private final void monitorAutoUpgradeHttpsAsync(final BdpAppContext bdpAppContext, final String str, final Map<String, String> map, final long j, final String str2) {
        if (bdpAppContext == null) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.secure.HttpSecureController.monitorAutoUpgradeHttpsAsync.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:23:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0130  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 310
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.secure.HttpSecureController.AnonymousClass1.run():void");
            }
        });
    }

    private final HttpAutoUpgradeResult tryAutoUpgrade(BdpAppContext bdpAppContext, String str, Map<String, String> map, String str2, boolean z, HttpSecureControlResult.Builder builder) {
        String appId;
        long jOptLong;
        boolean zContains;
        boolean z2;
        long jOptLong2;
        boolean z3;
        boolean z4;
        boolean zContains2;
        boolean zContains3;
        boolean zContains4;
        IAppInfo appInfo;
        if (!isHttpScheme(str)) {
            return null;
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (bdpAppContext == null || (appInfo = bdpAppContext.getAppInfo()) == null || (appId = appInfo.getAppId()) == null) {
            appId = "";
        }
        Settings settings = Settings.BDP_HTTP_REQUEST_CONFIG;
        JSONObject jSONObject = SettingsDAO.getJSONObject(hostApplication, settings, Settings.BdpHttpRequestConfig.HTTP_AUTO_UPGRADE_CONFIG);
        JSONObject jSONObject2 = SettingsDAO.getJSONObject(hostApplication, settings, Settings.BdpHttpRequestConfig.HTTP_UPGRADE_MONITOR_CONFIG);
        if (jSONObject2 != null) {
            if (jSONObject2.optInt("main_switch") == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            jOptLong = jSONObject2.optLong("timeout", 1500L);
            List<String> listJsonArrayToList = INSTANCE.jsonArrayToList(jSONObject2.optJSONArray("white_list_scene"));
            if (listJsonArrayToList != null) {
                zContains = listJsonArrayToList.contains(str2);
            } else {
                zContains = false;
            }
        } else {
            jOptLong = 1500;
            zContains = false;
            z2 = false;
        }
        if (jSONObject != null) {
            if (jSONObject.optInt("main_switch") == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            HttpSecureController httpSecureController = INSTANCE;
            List<String> listJsonArrayToList2 = httpSecureController.jsonArrayToList(jSONObject.optJSONArray("white_list"));
            List<String> listJsonArrayToList3 = httpSecureController.jsonArrayToList(jSONObject.optJSONArray("accept_list"));
            List<String> listJsonArrayToList4 = httpSecureController.jsonArrayToList(jSONObject.optJSONArray("white_list_scene"));
            jOptLong2 = jSONObject.optLong("timeout", 1000L);
            if (listJsonArrayToList2 != null) {
                zContains2 = listJsonArrayToList2.contains(appId);
            } else {
                zContains2 = false;
            }
            if (listJsonArrayToList3 != null) {
                zContains3 = listJsonArrayToList3.contains(appId);
            } else {
                zContains3 = false;
            }
            if (listJsonArrayToList4 != null) {
                zContains4 = listJsonArrayToList4.contains(str2);
            } else {
                zContains4 = false;
            }
            if (((z4 && !zContains2) || zContains3) && !zContains4) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (builder != null) {
                builder.setShouldAutoUpgrade(z3);
            }
        } else {
            jOptLong2 = 1000;
            z3 = false;
        }
        Intrinsics.checkNotNull(str);
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "http://", "https://", false, 4, (Object) null);
        if (!z3) {
            if (z2 && !zContains) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("only  monitor auto upgrade https async， appId = ");
                sb.append(appId);
                sb.append(", url = ");
                sb.append(str);
                BdpLogger.i("HttpSecureController", StringBuilderCache.release(sb));
                if (builder != null) {
                    builder.setShouldAsyncMonitor(true);
                }
                monitorAutoUpgradeHttpsAsync(bdpAppContext, strReplace$default, map, jOptLong, str2);
                return null;
            }
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setting config not async monitor and not auto http upgrade https , appId = ");
                sb2.append(appId);
                sb2.append(", scene = ");
                sb2.append(str2);
                sb2.append("  url = ");
                sb2.append(str);
                BdpLogger.d("HttpSecureController", StringBuilderCache.release(sb2));
            }
            return null;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setting config auto upgrade https, config = ");
        sb3.append(jSONObject);
        sb3.append(", appId = ");
        sb3.append(appId);
        sb3.append(", url = ");
        sb3.append(str);
        BdpLogger.i("HttpSecureController", StringBuilderCache.release(sb3));
        HttpAutoUpgradeResult httpAutoUpgradeResultProcessAutoUpgradeHttp = processAutoUpgradeHttp(bdpAppContext, strReplace$default, map, jOptLong2, z, str2, z2);
        if (builder != null) {
            builder.setAutoUpgradeResult(httpAutoUpgradeResultProcessAutoUpgradeHttp);
        }
        return httpAutoUpgradeResultProcessAutoUpgradeHttp;
    }

    private final HttpAutoUpgradeResult processAutoUpgradeHttp(BdpAppContext bdpAppContext, String str, Map<String, String> map, long j, boolean z, String str2, boolean z2) {
        String host;
        BdpNetResponse bdpNetResponseHead;
        HttpAutoUpgradeResult httpAutoUpgradeResult;
        Map<String, String> map2 = map;
        if (bdpAppContext == null || (host = Uri.parse(str).getHost()) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process auto upgrade http, isUpgradeTest = ");
        sb.append(z);
        sb.append(", scene = ");
        sb.append(str2);
        sb.append(" , url = ");
        sb.append(str);
        BdpLogger.i("HttpSecureController", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            Boolean bool = upgradeRecords.get(host);
            if (bool != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("already test auto upgrade  host = ");
                sb2.append(host);
                sb2.append(", result = ");
                sb2.append(bool);
                BdpLogger.i("HttpSecureController", StringBuilderCache.release(sb2));
                return new HttpAutoUpgradeResult(str, bool.booleanValue(), 0L, null, "", "success");
            }
            bdpNetResponseHead = BdpNetworkManager.Companion.with(bdpAppContext.getApplicationContext()).head(bdpAppContext, str, BdpFromSource.cp_http_secure, map2, j);
        } else {
            BdpNetworkManager bdpNetworkManagerWith = BdpNetworkManager.Companion.with(bdpAppContext.getApplicationContext());
            BdpFromSource bdpFromSource = BdpFromSource.cp_http_secure;
            if (map2 == null) {
                map2 = new HashMap<>();
            }
            bdpNetResponseHead = bdpNetworkManagerWith.get(bdpAppContext, str, bdpFromSource, map2, j);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (bdpNetResponseHead.isSuccessful()) {
            httpAutoUpgradeResult = new HttpAutoUpgradeResult(str, true, jCurrentTimeMillis2, bdpNetResponseHead, "", "success");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("auto upgrade http request success, costTime = ");
            sb3.append(jCurrentTimeMillis2);
            sb3.append(" ,url = ");
            sb3.append(str);
            BdpLogger.i("HttpSecureController", StringBuilderCache.release(sb3));
            upgradeRecords.put(host, Boolean.TRUE);
        } else {
            httpAutoUpgradeResult = httpAutoUpgradeResult;
            HttpAutoUpgradeResult httpAutoUpgradeResult2 = new HttpAutoUpgradeResult(str, false, jCurrentTimeMillis2, bdpNetResponseHead, "others", "fail");
            if (bdpNetResponseHead.getThrowable() != null) {
                httpAutoUpgradeResult2.setErrType("ssl");
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("auto upgrade http request fail, costTime = ");
            sb4.append(jCurrentTimeMillis2);
            sb4.append("  , url = ");
            sb4.append(str);
            BdpLogger.i("HttpSecureController", StringBuilderCache.release(sb4));
            upgradeRecords.put(host, Boolean.FALSE);
        }
        if (z2) {
            mpHttpAutoUpgrade(bdpAppContext, str2, httpAutoUpgradeResult);
        }
        return httpAutoUpgradeResult;
    }
}

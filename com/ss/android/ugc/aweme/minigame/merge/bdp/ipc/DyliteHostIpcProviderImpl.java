package com.ss.android.ugc.aweme.minigame.merge.bdp.ipc;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.utils.ClipboardHelper;
import com.ss.android.ugc.aweme.miniapp.utils.JSBResponseUtils;
import com.ss.android.ugc.aweme.miniapp.utils.ThirdApkUtils;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DyliteHostIpcProviderImpl implements DyliteHostIpcProvider {
    @Override // com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.DyliteHostIpcProvider
    public String getExtendParams() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(new HashMap()));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.DyliteHostIpcProvider
    public String invokeLuckyCatMethod(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            JSONObject jSONObject = new JSONObject(params);
            String string = JSONObjectProtectorUtils.getString(jSONObject, "luckycat_method");
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
            Intrinsics.checkNotNull(string);
            Intrinsics.checkNotNull(jSONObject2);
            return LIZ(string, jSONObject2);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.ip.dyl5", "inv1luc1cat3met", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mi.me.bd.ip.dyl5", "inv1luc1cat3met", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static String LIZ(String str, JSONObject jSONObject) throws JSONException {
        int i;
        JSONObject failResponse;
        boolean zOpenThirdApp = false;
        if (TextUtils.equals("luckycatOpenApp", str)) {
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("pkg_name", "");
                String strOptString2 = jSONObject.optString(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, "");
                String strOptString3 = jSONObject.optString("url", "");
                if (!TextUtils.isEmpty(strOptString3)) {
                    zOpenThirdApp = LuckyCatConfigManager.getInstance().openHostSchema(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication(), strOptString3);
                } else {
                    zOpenThirdApp = ThirdApkUtils.openThirdApp(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication(), strOptString, strOptString2);
                }
            }
            if (zOpenThirdApp) {
                failResponse = JSBResponseUtils.getSuccessResponse();
            } else {
                failResponse = JSBResponseUtils.getFailResponse();
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(failResponse);
        }
        if (TextUtils.equals("luckycatActivate", str)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSBResponseUtils.getSuccessResponse());
        }
        if (TextUtils.equals("luckycatSyncTime", str)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSBResponseUtils.getSuccessResponse());
        }
        if (TextUtils.equals("luckycatCopyToClipboard", str)) {
            if (jSONObject != null) {
                String strOptString4 = jSONObject.optString("text");
                if (jSONObject.optBoolean("isAppend", false)) {
                    ClipboardHelper.appendText(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication(), strOptString4);
                } else {
                    ClipboardHelper.setText(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication(), "", strOptString4);
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSBResponseUtils.getSuccessResponse());
        }
        if (TextUtils.equals("luckycatCheckAppsInstalled", str)) {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "pkg_list");
            if (jSONArray != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i2);
                    jSONObject3.put(string, ThirdApkUtils.isInstalledApp(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication(), string) ? 1 : 0);
                }
                jSONObject2.put("apps_installed", jSONObject3);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSBResponseUtils.getSuccessResponse(jSONObject2));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSBResponseUtils.getFailResponse());
        }
        if (TextUtils.equals("luckycatCheckAppsInfo", str)) {
            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, "pkg_list");
            if (jSONArray2 != null) {
                JSONObject jSONObject4 = new JSONObject();
                JSONObject jSONObject5 = new JSONObject();
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    JSONObject jSONObject6 = new JSONObject();
                    String string2 = JSONArrayProtectorUtils.getString(jSONArray2, i3);
                    if (!TextUtils.isEmpty(string2)) {
                        try {
                            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication().getPackageManager(), string2, 0);
                            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                                if (Build.VERSION.SDK_INT >= 28) {
                                    jSONObject6.put("version_code", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode());
                                } else {
                                    jSONObject6.put("version_code", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode);
                                }
                                jSONObject6.put("version_name", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
                                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.enabled) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                jSONObject6.put("is_install", i);
                            } else {
                                jSONObject6.put("is_install", 0);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.luc56.che16", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject6.put("is_install", 0);
                        }
                    }
                    jSONObject5.put(string2, jSONObject6);
                }
                jSONObject4.put("apps_info", jSONObject5);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSBResponseUtils.getSuccessResponse(jSONObject4));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSBResponseUtils.getFailResponse());
        }
        return null;
    }
}

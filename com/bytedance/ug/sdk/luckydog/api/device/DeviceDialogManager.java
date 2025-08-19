package com.bytedance.ug.sdk.luckydog.api.device;

import O.O;
import X.C1162160gEt;
import X.C1162170gEu;
import X.C461440HwR;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import com.bytedance.ug.sdk.luckydog.tokenunion.TokenUnionSDK;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionHelper;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class DeviceDialogManager {
    public volatile String LIZ;
    public final Map<String, FromAppUnionInfo> LIZIZ = new HashMap();

    public static class FromAppUnionInfo {
        public String curActHash;
        public String curAppId;
        public String fromActHash;
        public String fromAppId;

        public FromAppUnionInfo() {
        }

        public FromAppUnionInfo(String str, String str2) {
            this.fromAppId = str;
            this.fromActHash = str2;
            this.curAppId = String.valueOf(LuckyDogApiConfigManager.INSTANCE.getAppId());
        }
    }

    public static DeviceDialogManager getInstance() {
        return C1162170gEu.LIZ;
    }

    public synchronized void deleteFromAppUnionInfo(String str) {
        Map<String, FromAppUnionInfo> map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteFromAppUnionInfo() 清除账号冲突信息 activityId = ");
        sb.append(str);
        LuckyDogLogger.i("DeviceDialogManager", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str) && (map = this.LIZIZ) != null && ((HashMap) map).containsKey(str)) {
            ((HashMap) this.LIZIZ).remove(str);
        }
    }

    public synchronized FromAppUnionInfo getFromAppUnionInfo(String str) {
        Map<String, FromAppUnionInfo> map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFromAppUnionInfo() on call; activityId = ");
        sb.append(str);
        LuckyDogLogger.i("DeviceDialogManager", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str) && (map = this.LIZIZ) != null && ((HashMap) map).containsKey(str)) {
            FromAppUnionInfo fromAppUnionInfo = (FromAppUnionInfo) ((HashMap) this.LIZIZ).get(str);
            NetworkManager.getInstance().getClass();
            fromAppUnionInfo.curActHash = TokenUnionSDK.getActHash(str);
            return fromAppUnionInfo;
        }
        return null;
    }

    public static void LIZIZ(C1162160gEt c1162160gEt) {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", c1162160gEt.LJIIJJI);
            jSONObject.put("luckydog_from_aid", c1162160gEt.LIZIZ);
            jSONObject.put("luckydog_to_aid", c1162160gEt.LIZJ);
            jSONObject.put("luckydog_from_token", c1162160gEt.LIZLLL);
            jSONObject.put("luckydog_cur_token", c1162160gEt.LJ);
            jSONObject.put("luckydog_activity_id", c1162160gEt.LIZ);
            jSONObject.put("luckydog_token_is_union", c1162160gEt.LJFF);
            jSONObject.put("luckydog_from_did", c1162160gEt.LJI);
            jSONObject.put("luckydog_cur_did", c1162160gEt.LJII);
            jSONObject.put("luckydog_did_is_union", c1162160gEt.LJIIIIZZ);
            jSONObject.put("luckydog_cross_ack_time", c1162160gEt.LJIIIZ);
            jSONObject.put("luckydog_cross_reack_install", c1162160gEt.LJIIJ);
            jSONObject.put("luckydog_task_id", c1162160gEt.LJIIL);
            if (LuckyDogSDKApiManager.getInstance().LJ()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("agree_privacy", i);
            jSONObject.put("luckydog_target_app_version", LuckyDogUtils.LIZ(LuckyDogApiConfigManager.INSTANCE.getAppContext()));
            LuckyDogLogger.i("DeviceDialogManager", O.C("sendTokenCheckEvent() EventName = luckydog_token_check; params = ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.dev.DeviceDialogManager", "sendTokenCheckEvent", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("DeviceDialogManager", th.getMessage());
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_token_check", jSONObject);
    }

    public final void LIZ(String str) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAccountConflict() schema = ");
        sb.append(str);
        LuckyDogLogger.i("DeviceDialogManager", StringBuilderCache.release(sb));
        if (!LuckyDogSDKApiManager.getInstance().LJ()) {
            LuckyDogLogger.i("DeviceDialogManager", "checkAccountConflict() 隐私弹窗未同意，pending");
            this.LIZ = str;
            return;
        }
        this.LIZ = "";
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return;
            }
            String queryParameter = uri.getQueryParameter("luckydog_activity_id");
            String queryParameter2 = uri.getQueryParameter("luckydog_token");
            String queryParameter3 = uri.getQueryParameter("luckydog_hash");
            String queryParameter4 = uri.getQueryParameter("luckydog_from_aid");
            String queryParameter5 = uri.getQueryParameter("luckydog_from_did");
            String queryParameter6 = uri.getQueryParameter("luckydog_cross_ack_time");
            String queryParameter7 = uri.getQueryParameter("luckydog_cross_reack_install");
            String queryParameter8 = uri.getQueryParameter("luckydog_task_id");
            NetworkManager.getInstance().getClass();
            String actHash = TokenUnionSDK.getActHash("90000");
            List<C461440HwR> activityInfoList = TokenUnionHelper.getInstance().getActivityInfoList();
            if ((activityInfoList == null || activityInfoList.isEmpty()) && TextUtils.isEmpty(actHash)) {
                this.LIZ = str;
                LuckyDogLogger.i("DeviceDialogManager", "checkAccountConflict() is pending return");
                return;
            }
            if (!TextUtils.isEmpty(queryParameter3) && !queryParameter3.equals(actHash)) {
                LuckyDogLogger.i("DeviceDialogManager", "checkAccountConflict() 账号冲突；");
            } else {
                LuckyDogLogger.i("DeviceDialogManager", "checkAccountConflict()账号一致；");
            }
            if (!TextUtils.isEmpty(queryParameter)) {
                LuckyDogLogger.i("DeviceDialogManager", "checkAccountConflict() 账号冲突的activityId不为空");
                ((HashMap) this.LIZIZ).put(queryParameter, new FromAppUnionInfo(queryParameter4, queryParameter3));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkAccountConflict() schema里面activityId为空了 schema = ");
                sb2.append(str);
                LuckyDogLogger.e("DeviceDialogManager", StringBuilderCache.release(sb2));
            }
            C1162160gEt c1162160gEt = new C1162160gEt();
            c1162160gEt.LIZ = queryParameter;
            c1162160gEt.LIZIZ = queryParameter4;
            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
            c1162160gEt.LIZJ = String.valueOf(luckyDogApiConfigManager.getAppId());
            c1162160gEt.LIZLLL = queryParameter2;
            c1162160gEt.LJ = TokenUnionManager.getInstance().getDeviceTokenLocal();
            if (TextUtils.isEmpty(c1162160gEt.LIZLLL) || TextUtils.isEmpty(c1162160gEt.LJ) || !c1162160gEt.LIZLLL.equals(c1162160gEt.LJ)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c1162160gEt.LJFF = str2;
            c1162160gEt.LJI = queryParameter5;
            c1162160gEt.LJII = luckyDogApiConfigManager.getDeviceId();
            if (TextUtils.isEmpty(c1162160gEt.LJI) || TextUtils.isEmpty(c1162160gEt.LJII) || !c1162160gEt.LJI.equals(c1162160gEt.LJII)) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            c1162160gEt.LJIIIIZZ = str3;
            if (TextUtils.isEmpty(queryParameter6)) {
                queryParameter6 = "0";
            }
            c1162160gEt.LJIIIZ = queryParameter6;
            if (TextUtils.isEmpty(queryParameter7)) {
                queryParameter7 = "0";
            }
            c1162160gEt.LJIIJ = queryParameter7;
            c1162160gEt.LJIIJJI = str;
            c1162160gEt.LJIIL = queryParameter8;
            LIZIZ(c1162160gEt);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.dev.DeviceDialogManager", "checkAccountConflict", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("DeviceDialogManager", th.getMessage());
        }
    }
}

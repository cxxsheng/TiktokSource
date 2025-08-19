package com.ss.android.ugc.aweme.dsp.luna;

import X.C19518511Hw;
import android.os.Build;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.MusicApi;
import com.bytedance.iac.iacGen.impl.MusicImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class BaseLunaLaunchLogParams {
    public String LIZIZ;
    public final String LIZ = "";
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 358));

    public HashMap<String, String> LIZIZ() {
        return null;
    }

    public String LJ() {
        return null;
    }

    public Integer LJFF() {
        return null;
    }

    public String LJI() {
        return null;
    }

    public String LIZJ() {
        return this.LIZIZ;
    }

    public String LIZLLL() {
        return this.LIZ;
    }

    public HashMap<String, String> LJIIIIZZ() throws JSONException {
        MusicApi musicApiLIZIZ;
        Object obj;
        HashMap<String, String> map = new HashMap<>();
        map.put("guide_uid", AccountService.LIZLLL().userService().getCurUserId());
        map.put("last_guide_uid", AccountService.LIZLLL().userService().getLastUid());
        map.put("group_id", LIZLLL());
        String strLIZJ = LIZJ();
        if (strLIZJ != null) {
            map.put("from_action", strLIZJ);
        }
        String strLJI = LJI();
        if (strLJI != null) {
            map.put("process_id", strLJI);
        }
        String strLJ = LJ();
        if (strLJ != null) {
            map.put("pop_scene", strLJ);
        }
        Integer numLJFF = LJFF();
        if (numLJFF != null) {
            map.put("pop_style", String.valueOf(numLJFF.intValue()));
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        map.put("from_app_id", String.valueOf(appContextManager.getAppId()));
        Intrinsics.checkNotNullParameter(IaC.INSTANCE, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(MusicApi.class, false);
        if (serviceFromMap != null) {
            musicApiLIZIZ = (MusicApi) serviceFromMap;
        } else {
            musicApiLIZIZ = MusicImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(musicApiLIZIZ, "getService(...)");
        musicApiLIZIZ.LIZ().LIZ.getClass();
        map.put("from_app_name", "aweme");
        String packageName = appContextManager.getApplicationContext().getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        map.put("from_app_package_name", packageName);
        HashMap<String, String> mapLIZIZ = LIZIZ();
        if (mapLIZIZ != null) {
            map.putAll(mapLIZIZ);
        }
        map.put(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getBussinessVersionName());
        map.put("app_version_minor", String.valueOf(appContextManager.getBussinessVersionCode()));
        map.put("os_name", "android");
        map.put("os_version", Build.VERSION.RELEASE);
        map.put("app_channel", appContextManager.getChannel());
        JSONObject deviceInfoJson = DeviceidManager.INSTANCE.getDeviceInfoJson();
        if (deviceInfoJson != null) {
            obj = deviceInfoJson.get("platform");
        } else {
            obj = null;
        }
        map.put("platform", String.valueOf(obj));
        map.put("ab_version", TeaAgent.getAbSDKVersion());
        return map;
    }

    public void LJII(String str) {
        this.LIZIZ = str;
    }

    public final void LIZ(C19518511Hw dialogLaunchLogInfo) {
        Intrinsics.checkNotNullParameter(dialogLaunchLogInfo, "dialogLaunchLogInfo");
        LJII(dialogLaunchLogInfo.LIZ);
    }
}

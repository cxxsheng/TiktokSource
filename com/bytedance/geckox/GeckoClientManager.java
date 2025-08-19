package com.bytedance.geckox;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "废弃，请求更新使用IESGurdKit.updateResource代替")
/* loaded from: classes26.dex */
public final class GeckoClientManager {
    public static final GeckoClientManager INSTANCE = new GeckoClientManager();
    public static final Map<String, GeckoClient> geckoClientRegister = new ConcurrentHashMap();

    public final GeckoClient getGeckoClientFromRegister(String str) {
        Object objCreateFailure;
        Object obj = null;
        if (str == null) {
            return null;
        }
        Map<String, GeckoClient> map = geckoClientRegister;
        if (map.get(str) != null) {
            return map.get(str);
        }
        try {
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            Map<String, String> accessKeyDirs = geckoGlobalManagerInst.getAccessKeyDirs();
            GeckoGlobalManager geckoGlobalManagerInst2 = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst2, "GeckoGlobalManager.inst()");
            GeckoGlobalConfig globalConfig = geckoGlobalManagerInst2.getGlobalConfig();
            if (globalConfig != null && accessKeyDirs.containsKey(str)) {
                GeckoConfig.Builder builder = new GeckoConfig.Builder(globalConfig.getContext());
                builder.appId(globalConfig.getAppId());
                builder.deviceId(globalConfig.getDeviceId());
                builder.host(globalConfig.getHost());
                builder.accessKey(str);
                builder.resRootDir(new File(accessKeyDirs.get(str)));
                objCreateFailure = GeckoClient.create(builder.build());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gec5.GeckoClientManager", "getGeckoClientFromRegister", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (GeckoClient) obj;
    }

    public final void registerGeckoClient(String str, GeckoClient geckoClient) {
        Map<String, GeckoClient> map = geckoClientRegister;
        if (map.get(str) == null) {
            map.put(str, geckoClient);
        }
    }
}

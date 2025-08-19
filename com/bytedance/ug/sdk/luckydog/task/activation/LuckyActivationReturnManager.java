package com.bytedance.ug.sdk.luckydog.task.activation;

import X.C20484614yv;
import X.C20486714zG;
import X.C20489114ze;
import android.app.Activity;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS41S2200000_20;

/* loaded from: classes37.dex */
public final class LuckyActivationReturnManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C20489114ze c20489114ze, String str) {
        String strLIZIZ;
        C20484614yv c20484614yv;
        Activity topActivity = LifecycleSDK.getTopActivity();
        if (topActivity == null) {
            LuckyDogApiConfigManager.INSTANCE.getClass();
            ILuckyDogAppConfig iLuckyDogAppConfig = LuckyDogApiConfigManager.LJFF;
            if (iLuckyDogAppConfig == null || (topActivity = iLuckyDogAppConfig.getTopActivity()) == null) {
                return;
            }
        }
        Map<String, C20484614yv> mapLJIIJJI = c20489114ze.LJIIJJI();
        if (mapLJIIJJI == null || (c20484614yv = mapLJIIJJI.get("4")) == null || (strLIZIZ = c20484614yv.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        UIExtKt.ensureMainThread(new ALambdaS41S2200000_20(topActivity, C20486714zG.LIZ(c20489114ze.LJIIIZ()), strLIZIZ, str, 0));
    }
}

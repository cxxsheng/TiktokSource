package com.ss.android.ugc.aweme.innerpush.manager.evade;

import X.C1748690vUu;
import android.app.Activity;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class EvadeSceneMap {
    public static final Companion Companion = new Companion();
    public static final Map<String, Map<String, Method>> methodCachedMap = new LinkedHashMap();

    public static final class Companion {
    }

    private final boolean checkBulletPage(String str) {
        String queryParameter;
        Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
        if (currentActivity == null || !(currentActivity instanceof AbsBulletContainerActivity)) {
            return false;
        }
        Uri schema = ((AbsBulletContainerActivity) currentActivity).getSchema();
        if (schema != null) {
            queryParameter = schema.getQueryParameter("inner_push_page_id");
        } else {
            queryParameter = null;
        }
        return Intrinsics.areEqual(str, queryParameter);
    }

    public final boolean checkScene(String sceneKey) throws SecurityException {
        boolean z;
        String strValue;
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        Map<String, Method> map = methodCachedMap.get(getClass().getName());
        Map<String, Method> map2 = map;
        if (map2 != null && !map2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        Map<String, Method> map3 = map;
        if (z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                Method[] methods = getClass().getMethods();
                Intrinsics.checkNotNull(methods);
                for (Method method : methods) {
                    SceneKey sceneKey2 = (SceneKey) method.getAnnotation(SceneKey.class);
                    if (sceneKey2 != null) {
                        strValue = sceneKey2.value();
                    } else {
                        strValue = null;
                    }
                    if (C1748690vUu.LIZ(strValue)) {
                        linkedHashMap.put(sceneKey2.value(), method);
                    }
                }
                methodCachedMap.put(getClass().getName(), linkedHashMap);
                map3 = linkedHashMap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.man.eva4.eva5", "chsce", "java/lang/Exception", ProfileManager.VERSION);
                map3 = linkedHashMap;
            }
        }
        try {
            if (map3.get(sceneKey) != null) {
                Method method2 = map3.get(sceneKey);
                if (method2 != null) {
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, this, new Object[0]);
                }
                Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Boolean");
                return ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
            }
            return checkBulletPage(sceneKey);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.man.eva4.eva5", "chsce", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}

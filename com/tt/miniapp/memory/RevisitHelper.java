package com.tt.miniapp.memory;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RevisitHelper {
    public static final RevisitHelper INSTANCE = new RevisitHelper();

    @JvmStatic
    public static final long queryLastTime(String str) {
        byte[] bytes;
        JSONObject jSONObjectSafeToJsonObj;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (str == null || (bytes = IOUtils.readBytes(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(BdpBaseApp.getApplication()), "bdp/revisit/revisit.json").getAbsolutePath())) == null || (jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(new String(bytes, Charsets.UTF_8))) == null || (jSONObjectOptJSONObject = jSONObjectSafeToJsonObj.optJSONObject("app")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str)) == null) {
            return 0L;
        }
        return jSONObjectOptJSONObject2.optLong("na_app_revisit_ts");
    }

    private final void cleanByValue(JSONObject jSONObject, long j) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            if (j - jSONObject.optLong(itKeys.next()) > 15552000000L) {
                itKeys.remove();
            }
        }
    }

    @JvmStatic
    public static final void processRevisit(BdpAppContext appContext, JSONObject dst, long j) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(dst, "dst");
        String appId = appContext.getAppInfo().getAppId();
        if (appId == null) {
            return;
        }
        String scene = appContext.getAppInfo().getScene();
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContext.getApplicationContext()), "bdp/revisit/revisit.json");
        try {
            String absolutePath = file.getAbsolutePath();
            byte[] bytes = IOUtils.readBytes(absolutePath);
            if (bytes == null || (jSONObject = JsonUtils.Companion.safeToJsonObj(new String(bytes, Charsets.UTF_8))) == null) {
                jSONObject = new JSONObject();
            }
            if (jSONObject.has("na_revisit_ts")) {
                dst.put("na_revisit_ts", jSONObject.optLong("na_revisit_ts"));
            }
            jSONObject.put("na_revisit_ts", j);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(Scene.SCENE_SERVICE);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, jSONObjectOptJSONObject);
            }
            if (jSONObjectOptJSONObject.has(scene)) {
                dst.put("na_scene_revisit_ts", jSONObjectOptJSONObject.optLong(scene));
            }
            jSONObjectOptJSONObject.put(scene, j);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
                jSONObject.put("app", jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(appId);
            if (jSONObjectOptJSONObject3 == null) {
                jSONObjectOptJSONObject3 = new JSONObject();
                jSONObjectOptJSONObject2.put(appId, jSONObjectOptJSONObject3);
            }
            if (jSONObjectOptJSONObject3.has("na_app_revisit_ts")) {
                dst.put("na_app_revisit_ts", jSONObjectOptJSONObject3.optLong("na_app_revisit_ts"));
            }
            jSONObjectOptJSONObject3.put("na_app_revisit_ts", j);
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(Scene.SCENE_SERVICE);
            if (jSONObjectOptJSONObject4 == null) {
                jSONObjectOptJSONObject4 = new JSONObject();
                jSONObjectOptJSONObject3.put(Scene.SCENE_SERVICE, jSONObjectOptJSONObject4);
            }
            if (jSONObjectOptJSONObject4.has(scene)) {
                dst.put("na_app_scene_revisit_ts", jSONObjectOptJSONObject4.optLong(scene));
            }
            jSONObjectOptJSONObject4.put(scene, j);
            INSTANCE.cleanByValue(jSONObjectOptJSONObject, j);
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "appJo.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject(next);
                if (jSONObjectOptJSONObject5 != null) {
                    if (j - jSONObjectOptJSONObject5.optLong("na_app_revisit_ts") > 15552000000L) {
                        jSONObjectOptJSONObject5.remove("na_app_revisit_ts");
                    }
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(Scene.SCENE_SERVICE);
                    if (jSONObjectOptJSONObject6 != null) {
                        INSTANCE.cleanByValue(jSONObjectOptJSONObject6, j);
                        if (jSONObjectOptJSONObject5.length() <= 0) {
                            jSONObjectOptJSONObject2.remove(next);
                        }
                    }
                }
            }
            IOUtils.mkdirs(file.getParentFile());
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "revisitJo.toString()");
            byte[] bytes2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            IOUtils.writeBytesToFile(absolutePath, bytes2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.mem.rev33", "prrev1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("RevisitHelper", "catch error", e);
        }
    }
}

package com.ss.android.ugc.aweme.ml.ab;

import X.C19937212sp;
import X.C20012013Br;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

@ABKey("smart_dynamic_service_settings")
/* loaded from: classes36.dex */
public final class SmartDynamicServiceSettings {

    @Group(isDefault = true, value = "动态智能服务配置集合")
    public static final JsonObject DEFAULT = null;
    public static boolean hasInit;
    public static JsonObject serviceSettings;
    public static final SmartDynamicServiceSettings INSTANCE = new SmartDynamicServiceSettings();
    public static final ConcurrentHashMap<String, C19937212sp> sceneConfigCache = new ConcurrentHashMap<>();

    public final JsonObject getDEFAULT() {
        return DEFAULT;
    }

    private final JsonObject getSmartServiceSettings() {
        if (!hasInit) {
            ABManager aBManager = ABManager.getInstance();
            JsonObject jsonObject = DEFAULT;
            JsonObject jsonObject2 = (JsonObject) aBManager.getValueSafely(true, "smart_dynamic_service_settings", 31744, JsonObject.class, jsonObject);
            if (jsonObject2 != null) {
                jsonObject = jsonObject2;
            }
            serviceSettings = jsonObject;
            hasInit = true;
        }
        return serviceSettings;
    }

    public final List<String> getInitServiceSceneConfigs(String type) {
        JsonObject jsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList = new ArrayList();
        JsonObject smartServiceSettings = getSmartServiceSettings();
        if (smartServiceSettings != null) {
            for (String str : smartServiceSettings.keySet()) {
                JsonElement jsonElement2 = smartServiceSettings.get(str);
                String asString = null;
                if ((jsonElement2 instanceof JsonObject) && (jsonObject = (JsonObject) jsonElement2) != null && (jsonElement = jsonObject.get("dynamic_init_type")) != null) {
                    asString = jsonElement.getAsString();
                }
                if (Intrinsics.areEqual(asString, type)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final SmartSceneConfig getSmartServiceSceneConfig(String serviceName) {
        final JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        ConcurrentHashMap<String, C19937212sp> concurrentHashMap = sceneConfigCache;
        C19937212sp c19937212sp = concurrentHashMap.get(serviceName);
        if (c19937212sp != null) {
            if (c19937212sp.LIZIZ) {
                return c19937212sp.LIZ;
            }
        } else {
            synchronized (concurrentHashMap) {
                if (!concurrentHashMap.containsKey(serviceName)) {
                    concurrentHashMap.put(serviceName, new C19937212sp());
                }
            }
        }
        final C19937212sp c19937212sp2 = concurrentHashMap.get(serviceName);
        if (c19937212sp2 != null) {
            synchronized (c19937212sp2) {
                if (!c19937212sp2.LIZIZ) {
                    JsonObject smartServiceSettings = INSTANCE.getSmartServiceSettings();
                    if (smartServiceSettings != null && (jsonElement = smartServiceSettings.get(serviceName)) != null && (jsonElement instanceof JsonObject)) {
                        Runnable runnable = new Runnable() { // from class: X.12sq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Object objFromJson;
                                C19937212sp c19937212sp3 = c19937212sp2;
                                JsonElement jsonElement2 = jsonElement;
                                if (jsonElement2 == null) {
                                    objFromJson = null;
                                } else {
                                    Gson gson = C19953412vR.LIZ;
                                    Gson gson2 = C19953412vR.LIZ;
                                    synchronized (gson2) {
                                        objFromJson = gson2.fromJson(jsonElement2, (Class<Object>) SmartSceneConfig.class);
                                    }
                                }
                                c19937212sp3.LIZ = (SmartSceneConfig) objFromJson;
                                SmartSceneConfig smartSceneConfig = c19937212sp2.LIZ;
                                if (smartSceneConfig != null) {
                                    smartSceneConfig.setDynamicOriginJsonConfig((JsonObject) jsonElement);
                                }
                            }
                        };
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getSmartServiceSceneConfig ");
                        sb.append(serviceName);
                        C20012013Br.LIZ(runnable, StringBuilderCache.release(sb));
                    }
                    c19937212sp2.LIZIZ = true;
                }
            }
            return c19937212sp2.LIZ;
        }
        return null;
    }
}

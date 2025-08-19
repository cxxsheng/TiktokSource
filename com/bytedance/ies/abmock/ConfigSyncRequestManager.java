package com.bytedance.ies.abmock;

import X.AbstractC1630430sQA;
import X.AnonymousClass0000;
import X.C01SJ;
import X.C02EL;
import X.C02F1;
import X.C02F2;
import X.C02KV;
import X.C02KW;
import X.C02KX;
import X.C02KY;
import X.C02KZ;
import X.C612402Kh;
import X.C612502Ki;
import X.C612602Kj;
import X.C612702Kk;
import X.C612802Kl;
import X.InterfaceC610702Jq;
import X.InterfaceC611002Jt;
import X.InterfaceC611702Ka;
import X.InterfaceC611802Kb;
import X.InterfaceC612002Kd;
import X.InterfaceC612102Ke;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigSyncRequestManager;
import com.bytedance.ies.abmock.datacenter.storage.ConfigCacheManager;
import com.bytedance.ies.abmock.sync.IConfigSyncCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final class ConfigSyncRequestManager {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final ConfigSyncRequestManager INSTANCE;
    public static long appStartUpTimeStamp;
    public static List<IConfigSyncCallback> configSyncCallbacks;
    public static final C612502Ki configSyncMob$delegate;
    public static final C612602Kj configSyncNetwork$delegate;
    public static final C612402Kh coverTypeMessageReceivedCallbacksLazy$delegate;
    public static final C612702Kk dynamicConfigSyncListener$delegate;
    public static final JsonParser jsonParser;
    public static long lastSyncTimeStamp;
    public static C02KX recentSyncEntity;
    public static final BehaviorSubject<C02KX> requestSubject;
    public static final List<C02KV> stickyCoverList;
    public static final List<C02KW> stickyDynamicCoverList;
    public static final List<C02KX> stickyRequestList;
    public static final C612802Kl syncListener$delegate;

    public final InterfaceC611802Kb getConfigSyncMob() {
        C612502Ki c612502Ki = configSyncMob$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (InterfaceC611802Kb) c612502Ki.LIZ();
    }

    public final InterfaceC612002Kd getConfigSyncNetwork() {
        C612602Kj c612602Kj = configSyncNetwork$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (InterfaceC612002Kd) c612602Kj.LIZ();
    }

    public final InterfaceC611702Ka getDynamicConfigSyncListener() {
        C612702Kk c612702Kk = dynamicConfigSyncListener$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (InterfaceC611702Ka) c612702Kk.LIZ();
    }

    public final C02KZ getSyncListener() {
        C612802Kl c612802Kl = syncListener$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (C02KZ) c612802Kl.LIZ();
    }

    public final JsonParser getJsonParser() {
        return jsonParser;
    }

    public final C02KX getRecentSyncEntity() {
        return recentSyncEntity;
    }

    public final List<InterfaceC612102Ke> getCoverTypeMessageReceivedCallbacks() {
        return getCoverTypeMessageReceivedCallbacksLazy();
    }

    private final List<InterfaceC612102Ke> getCoverTypeMessageReceivedCallbacksLazy() {
        C612402Kh c612402Kh = coverTypeMessageReceivedCallbacksLazy$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        List<InterfaceC612102Ke> list = (List) c612402Kh.LIZ();
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final long getLastSyncConfigFinishTime() {
        if (lastSyncTimeStamp == 0) {
            lastSyncTimeStamp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getLongValue(C02F2.INSTANCE, "lastSyncTimeStamp", lastSyncTimeStamp);
        }
        return lastSyncTimeStamp;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.02Kj] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.02Kl] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.02Ki] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.02Kk] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.02Kh] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ConfigSyncRequestManager.class), "configSyncNetwork", "getConfigSyncNetwork()Lcom/bytedance/ies/abmock/sync/IConfigSyncNetwork;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ConfigSyncRequestManager.class), "syncListener", "getSyncListener()Lcom/bytedance/ies/abmock/ConfigSyncListener;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ConfigSyncRequestManager.class), "configSyncMob", "getConfigSyncMob()Lcom/bytedance/ies/abmock/sync/IConfigSyncMob;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ConfigSyncRequestManager.class), "dynamicConfigSyncListener", "getDynamicConfigSyncListener()Lcom/bytedance/ies/abmock/sync/DynamicConfigSyncListener;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ConfigSyncRequestManager.class), "coverTypeMessageReceivedCallbacksLazy", "getCoverTypeMessageReceivedCallbacksLazy()Ljava/util/List;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5};
        INSTANCE = new ConfigSyncRequestManager();
        BehaviorSubject<C02KX> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(behaviorSubjectCreate, "BehaviorSubject.create<PullSyncEntity>()");
        requestSubject = behaviorSubjectCreate;
        configSyncNetwork$delegate = new C02KY<Object, InterfaceC612002Kd>() { // from class: X.02Kj
            @Override // X.C02KY
            public final InterfaceC612002Kd LIZIZ() {
                return InitSyncConfigImpl.LJFF().LIZ();
            }
        };
        syncListener$delegate = new C02KY<Object, C02KZ>() { // from class: X.02Kl
            @Override // X.C02KY
            public final C02KZ LIZIZ() {
                return InitSyncConfigImpl.LJFF().LIZJ();
            }
        };
        configSyncMob$delegate = new C02KY<Object, InterfaceC611802Kb>() { // from class: X.02Ki
            @Override // X.C02KY
            public final InterfaceC611802Kb LIZIZ() {
                return InitSyncConfigImpl.LJFF().LIZIZ();
            }
        };
        dynamicConfigSyncListener$delegate = new C02KY<Object, InterfaceC611702Ka>() { // from class: X.02Kk
            @Override // X.C02KY
            public final InterfaceC611702Ka LIZIZ() {
                return InitSyncConfigImpl.LJFF().LIZLLL();
            }
        };
        jsonParser = new JsonParser();
        stickyRequestList = new ArrayList();
        stickyCoverList = new ArrayList();
        stickyDynamicCoverList = new ArrayList();
        coverTypeMessageReceivedCallbacksLazy$delegate = new C02KY<Object, List<InterfaceC612102Ke>>() { // from class: X.02Kh
            @Override // X.C02KY
            public final List<InterfaceC612102Ke> LIZIZ() {
                ArrayList arrayList = new ArrayList();
                InterfaceC612102Ke interfaceC612102KeLJ = InitSyncConfigImpl.LJFF().LJ();
                if (interfaceC612102KeLJ != null) {
                    arrayList.add(interfaceC612102KeLJ);
                }
                return arrayList;
            }
        };
        configSyncCallbacks = new ArrayList();
        try {
            behaviorSubjectCreate.filter(new Predicate<C02KX>() { // from class: X.02KU
                @Override // io.reactivex.functions.Predicate
                public final boolean test(C02KX c02kx) {
                    InterfaceC611802Kb configSyncMob;
                    C02KX c02kx2 = c02kx;
                    ConfigSyncRequestManager configSyncRequestManager = ConfigSyncRequestManager.INSTANCE;
                    boolean zShouldRequest = configSyncRequestManager.shouldRequest(c02kx2.LIZJ);
                    if (!zShouldRequest && (configSyncMob = configSyncRequestManager.getConfigSyncMob()) != null) {
                        configSyncMob.LIZ(1, c02kx2.LIZJ, c02kx2.LIZ);
                    }
                    return zShouldRequest;
                }
            }).map(new Function<T, R>() { // from class: X.02KS
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    String str;
                    C02KX c02kx = (C02KX) obj;
                    ConfigSyncRequestManager configSyncRequestManager = ConfigSyncRequestManager.INSTANCE;
                    if (configSyncRequestManager.getRecentSyncEntity() == null) {
                        configSyncRequestManager.setRecentSyncEntity(c02kx);
                    } else {
                        C02KX recentSyncEntity2 = configSyncRequestManager.getRecentSyncEntity();
                        String str2 = null;
                        if (recentSyncEntity2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            C02KX recentSyncEntity3 = configSyncRequestManager.getRecentSyncEntity();
                            if (recentSyncEntity3 != null) {
                                str = recentSyncEntity3.LIZIZ;
                            } else {
                                str = null;
                            }
                            sb.append(str);
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            sb.append(c02kx.LIZIZ);
                            recentSyncEntity2.LIZIZ = StringBuilderCache.release(sb);
                        }
                        C02KX recentSyncEntity4 = configSyncRequestManager.getRecentSyncEntity();
                        if (recentSyncEntity4 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            C02KX recentSyncEntity5 = configSyncRequestManager.getRecentSyncEntity();
                            if (recentSyncEntity5 != null) {
                                str2 = recentSyncEntity5.LIZ;
                            }
                            sb2.append(str2);
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            sb2.append(c02kx.LIZ);
                            recentSyncEntity4.LIZ = StringBuilderCache.release(sb2);
                        }
                    }
                    return configSyncRequestManager.getRecentSyncEntity();
                }
            }).debounce(5000L, TimeUnit.MILLISECONDS).map(new Function<T, R>() { // from class: X.02KT
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    C02KX c02kx = (C02KX) obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sync config, taskId: ");
                    sb.append(c02kx.LIZ);
                    sb.append(", proxyItemIds: ");
                    sb.append(c02kx.LIZIZ);
                    StringBuilderCache.release(sb);
                    InterfaceC612002Kd configSyncNetwork = ConfigSyncRequestManager.INSTANCE.getConfigSyncNetwork();
                    if (configSyncNetwork != null) {
                        return configSyncNetwork.LIZ(c02kx.LIZ, c02kx.LIZIZ);
                    }
                    return null;
                }
            }).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new AbstractC1630430sQA<String>() { // from class: X.02KQ
                @Override // io.reactivex.Observer
                public final void onComplete() {
                    ConfigSyncRequestManager.INSTANCE.setRecentSyncEntity(null);
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable th) {
                    C02KZ syncListener;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request error: ");
                    sb.append(th);
                    StringBuilderCache.release(sb);
                    ConfigSyncRequestManager configSyncRequestManager = ConfigSyncRequestManager.INSTANCE;
                    C02KX recentSyncEntity2 = configSyncRequestManager.getRecentSyncEntity();
                    if (recentSyncEntity2 != null && (syncListener = configSyncRequestManager.getSyncListener()) != null) {
                        syncListener.LIZIZ(recentSyncEntity2.LIZJ, recentSyncEntity2.LIZ);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(Object obj) {
                    JsonObject jsonObject;
                    JsonObject asJsonObject;
                    long asLong;
                    JsonPrimitive asJsonPrimitive;
                    String str = (String) obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request finish: ");
                    sb.append(str);
                    StringBuilderCache.release(sb);
                    try {
                        ConfigSyncRequestManager configSyncRequestManager = ConfigSyncRequestManager.INSTANCE;
                        JsonElement jsonElement = configSyncRequestManager.getJsonParser().parse(str);
                        Intrinsics.checkExpressionValueIsNotNull(jsonElement, "jsonParser.parse(t)");
                        JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("response: ");
                        sb2.append(asJsonObject2);
                        StringBuilderCache.release(sb2);
                        asJsonObject = asJsonObject2.getAsJsonObject("data");
                        if (asJsonObject != null && (asJsonPrimitive = asJsonObject.getAsJsonPrimitive("settings_time")) != null) {
                            asLong = asJsonPrimitive.getAsLong();
                        } else {
                            asLong = 0;
                        }
                        configSyncRequestManager.markSyncConfigFinish(asLong);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.abm.ConfigSyncRequestManager$4", "onex", "java/lang/Exception", ProfileManager.VERSION);
                        jsonObject = new JsonObject();
                    }
                    if (asJsonObject != null) {
                        jsonObject = asJsonObject.getAsJsonObject("settings");
                        if (jsonObject != null) {
                            ConfigSyncRequestManager configSyncRequestManager2 = ConfigSyncRequestManager.INSTANCE;
                            C02KX recentSyncEntity2 = configSyncRequestManager2.getRecentSyncEntity();
                            if (recentSyncEntity2 != null) {
                                InterfaceC611802Kb configSyncMob = configSyncRequestManager2.getConfigSyncMob();
                                if (configSyncMob != null) {
                                    configSyncMob.LIZIZ(1, recentSyncEntity2.LIZJ, recentSyncEntity2.LIZ);
                                }
                                C02KZ syncListener = configSyncRequestManager2.getSyncListener();
                                if (syncListener != null) {
                                    syncListener.onSuccess(recentSyncEntity2.LIZ, recentSyncEntity2.LIZJ);
                                }
                            }
                            configSyncRequestManager2.saveConfig(jsonObject);
                        }
                    }
                    ConfigSyncRequestManager.INSTANCE.setRecentSyncEntity(null);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.ConfigSyncRequestManager", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ConfigSyncRequestManager init error : ");
            sb.append(th);
            StringBuilderCache.release(sb);
        }
    }

    public final void setRecentSyncEntity(C02KX c02kx) {
        recentSyncEntity = c02kx;
    }

    public final void registerConfigSyncCallback(IConfigSyncCallback iConfigSyncCallback) {
        configSyncCallbacks.add(iConfigSyncCallback);
    }

    public final void registerCoverTypeMessageReceivedCallback(InterfaceC612102Ke interfaceC612102Ke) {
        getCoverTypeMessageReceivedCallbacksLazy().add(interfaceC612102Ke);
    }

    public final void unregisterConfigSyncCallback(IConfigSyncCallback iConfigSyncCallback) {
        configSyncCallbacks.remove(iConfigSyncCallback);
    }

    public final void unregisterCoverTypeMessageReceivedCallback(InterfaceC612102Ke interfaceC612102Ke) {
        getCoverTypeMessageReceivedCallbacksLazy().remove(interfaceC612102Ke);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setCoverTypeMessageReceivedCallbacksLazy(List<InterfaceC612102Ke> list) {
        C612402Kh c612402Kh = coverTypeMessageReceivedCallbacksLazy$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        c612402Kh.LIZ = list;
        c612402Kh.LIZIZ = true;
    }

    public final void markSyncConfigFinish(long j) {
        lastSyncTimeStamp = j;
        C02F2.INSTANCE.storeLongValue("lastSyncTimeStamp", lastSyncTimeStamp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setConfigSyncMob(InterfaceC611802Kb interfaceC611802Kb) {
        C612502Ki c612502Ki = configSyncMob$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        c612502Ki.LIZ = interfaceC611802Kb;
        c612502Ki.LIZIZ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setConfigSyncNetwork(InterfaceC612002Kd interfaceC612002Kd) {
        C612602Kj c612602Kj = configSyncNetwork$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        c612602Kj.LIZ = interfaceC612002Kd;
        c612602Kj.LIZIZ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setDynamicConfigSyncListener(InterfaceC611702Ka interfaceC611702Ka) {
        C612702Kk c612702Kk = dynamicConfigSyncListener$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        c612702Kk.LIZ = interfaceC611702Ka;
        c612702Kk.LIZIZ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSyncListener(C02KZ c02kz) {
        C612802Kl c612802Kl = syncListener$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        c612802Kl.LIZ = c02kz;
        c612802Kl.LIZIZ = true;
    }

    private final JsonElement convertArrayToJson(String[] strArr) {
        JsonArray jsonArray = new JsonArray();
        for (String str : strArr) {
            jsonArray.add(new JsonPrimitive(str));
        }
        return jsonArray;
    }

    public final boolean shouldRequest(long j) {
        Math.max(lastSyncTimeStamp, appStartUpTimeStamp);
        if (Math.max(lastSyncTimeStamp, appStartUpTimeStamp) <= j) {
            return true;
        }
        return false;
    }

    private final void enqueueRequest(C02KX c02kx) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enqueueRequest() called with: taskId = ");
        sb.append(c02kx.LIZ);
        sb.append(", proxyItemIds = ");
        sb.append(c02kx.LIZIZ);
        sb.append(", timeStamp = ");
        sb.append(c02kx.LIZJ);
        sb.append(", appStartUpTimeStamp = ");
        sb.append(appStartUpTimeStamp);
        StringBuilderCache.release(sb);
        if (appStartUpTimeStamp != 0) {
            requestSubject.onNext(c02kx);
        } else {
            stickyRequestList.add(c02kx);
        }
    }

    private final void saveCoverConfig(C02KV c02kv) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveCoverConfig() called with: taskId = ");
        sb.append(c02kv.LIZ);
        sb.append(", data = ");
        sb.append(c02kv.LIZIZ);
        sb.append(", timeStamp = ");
        sb.append(c02kv.LIZJ);
        sb.append(", appStartUpTimeStamp = ");
        sb.append(appStartUpTimeStamp);
        StringBuilderCache.release(sb);
        if (appStartUpTimeStamp != 0) {
            if (shouldRequest(c02kv.LIZJ)) {
                InterfaceC611802Kb configSyncMob = getConfigSyncMob();
                if (configSyncMob != null) {
                    configSyncMob.LIZIZ(2, c02kv.LIZJ, c02kv.LIZ);
                }
                saveConfig(c02kv.LIZIZ);
                return;
            }
            InterfaceC611802Kb configSyncMob2 = getConfigSyncMob();
            if (configSyncMob2 == null) {
                return;
            }
            configSyncMob2.LIZ(2, c02kv.LIZJ, c02kv.LIZ);
            return;
        }
        stickyCoverList.add(c02kv);
    }

    private final void saveDynamicConfig(JsonObject jsonObject) {
        JsonElement jsonElement = jsonObject.get("__null");
        if (jsonElement != null) {
            Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
            while (it.hasNext()) {
                JsonElement item = it.next();
                Intrinsics.checkExpressionValueIsNotNull(item, "item");
                String key = item.getAsString();
                Map<String, ConfigItem> map = AnonymousClass0000.LIZ;
                if (((HashMap) map).containsKey(key)) {
                    ABManager.getInstance().removeCacheForKey(key);
                    C02EL.LJFF().LJIJ(key);
                    ConfigItem configItem = (ConfigItem) ((HashMap) map).get(key);
                    Intrinsics.checkExpressionValueIsNotNull(key, "key");
                    if (configItem == null) {
                        Intrinsics.throwNpe();
                    }
                    updateConfig(key, configItem);
                }
            }
        }
        saveConfig(jsonObject);
    }

    public final void markAppStart(long j) {
        if (appStartUpTimeStamp != 0) {
            return;
        }
        appStartUpTimeStamp = j;
        Iterator<T> it = stickyRequestList.iterator();
        while (it.hasNext()) {
            INSTANCE.enqueueRequest((C02KX) it.next());
        }
        stickyRequestList.clear();
        Iterator<T> it2 = stickyCoverList.iterator();
        while (it2.hasNext()) {
            INSTANCE.saveCoverConfig((C02KV) it2.next());
        }
        Iterator<T> it3 = stickyDynamicCoverList.iterator();
        while (it3.hasNext()) {
            INSTANCE.saveDynamicCoverConfig((C02KW) it3.next());
        }
        stickyCoverList.clear();
        stickyDynamicCoverList.clear();
    }

    public final void saveDynamicCoverConfig(C02KW c02kw) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveCoverConfig() called with: taskId = ");
        sb.append(c02kw.LIZ);
        sb.append(", data = ");
        sb.append(c02kw.LIZIZ);
        sb.append(", timeStamp = ");
        sb.append(c02kw.LIZJ);
        sb.append(", appStartUpTimeStamp = ");
        sb.append(appStartUpTimeStamp);
        StringBuilderCache.release(sb);
        if (appStartUpTimeStamp != 0 && getDynamicConfigSyncListener() != null) {
            InterfaceC611702Ka dynamicConfigSyncListener = getDynamicConfigSyncListener();
            if (dynamicConfigSyncListener != null && dynamicConfigSyncListener.LIZ(c02kw)) {
                saveDynamicConfig(c02kw.LIZIZ);
                return;
            }
            return;
        }
        stickyDynamicCoverList.add(c02kw);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065 A[Catch: all -> 0x00bb, TryCatch #0 {all -> 0x00bb, blocks: (B:15:0x0046, B:17:0x0052, B:21:0x005a, B:22:0x0062, B:25:0x007c, B:24:0x006d, B:26:0x0085, B:27:0x008e, B:28:0x0097, B:29:0x00a0, B:30:0x00a9, B:31:0x00b2, B:23:0x0065), top: B:41:0x0046, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void saveConfig(com.google.gson.JsonObject r9) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.abmock.ConfigSyncRequestManager.saveConfig(com.google.gson.JsonObject):void");
    }

    private final void updateCustomType(String str, String str2) {
        C02F2.INSTANCE.storeStringValue(str, str2);
        if (C02F1.LIZ()) {
            ConfigCacheManager.LIZLLL(str2, str);
        }
        ABManager aBManager = ABManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
        aBManager.getABValueProvider().LIZLLL(str, str2);
        SettingsManager settingsManager = SettingsManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
        settingsManager.getSettingsValueProvider().LIZLLL(str, str2);
        ABManager.getInstance().removeCacheForKey(str);
        C02EL.LJFF().LJIJ(str);
    }

    private final void updateString(String str, String str2) {
        C02F2.INSTANCE.storeStringValue(str, str2);
        if (C02F1.LIZ()) {
            ConfigCacheManager.LIZLLL(str2, str);
        }
        ABManager aBManager = ABManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
        aBManager.getABValueProvider().LJIIIZ(str, str2);
        SettingsManager settingsManager = SettingsManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
        settingsManager.getSettingsValueProvider().LJIIIZ(str, str2);
        ABManager.getInstance().removeCacheForKey(str);
        C02EL.LJFF().LJIJ(str);
    }

    private final void saveBooleanValue(JsonObject jsonObject, String str) {
        boolean asBoolean;
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            C02EL c02elLJFF = C02EL.LJFF();
            Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
            Boolean bool = (Boolean) c02elLJFF.LJIIIZ().LIZ(str, jsonElement, Boolean.TYPE);
            if (bool != null) {
                asBoolean = bool.booleanValue();
            } else {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                Intrinsics.checkExpressionValueIsNotNull(asJsonPrimitive, "asJsonPrimitive");
                if (asJsonPrimitive.isNumber()) {
                    asBoolean = !Intrinsics.areEqual((Object) asJsonPrimitive.getAsNumber(), (Object) 0);
                } else {
                    asBoolean = asJsonPrimitive.getAsBoolean();
                }
            }
            C02F2.INSTANCE.storeBooleanValue(str, asBoolean);
            if (C02F1.LIZ()) {
                Object obj = ConfigCacheManager.LIZ;
                ConfigCacheManager.LIZLLL(Boolean.valueOf(asBoolean), str);
            }
            ABManager aBManager = ABManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
            aBManager.getABValueProvider().LJIIIIZZ(str, asBoolean);
            SettingsManager settingsManager = SettingsManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
            settingsManager.getSettingsValueProvider().LJIIIIZZ(str, asBoolean);
        }
    }

    private final void saveCustomType(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            C02EL c02elLJFF = C02EL.LJFF();
            Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
            String string = (String) c02elLJFF.LJIIIZ().LIZ(str, jsonElement, String.class);
            if (string == null) {
                string = jsonElement.toString();
            }
            Intrinsics.checkExpressionValueIsNotNull(string, "DataProvider.getInstance…?: jsonElement.toString()");
            C02F2.INSTANCE.storeStringValue(str, string);
            if (C02F1.LIZ()) {
                ConfigCacheManager.LIZLLL(string, str);
            }
            ABManager aBManager = ABManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
            aBManager.getABValueProvider().LIZLLL(str, string);
            SettingsManager settingsManager = SettingsManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
            settingsManager.getSettingsValueProvider().LIZLLL(str, string);
        }
    }

    private final void saveDouble(JsonObject jsonObject, String str) {
        double asDouble;
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            C02EL c02elLJFF = C02EL.LJFF();
            Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
            Double d = (Double) c02elLJFF.LJIIIZ().LIZ(str, jsonElement, Double.TYPE);
            if (d != null) {
                asDouble = d.doubleValue();
            } else {
                asDouble = jsonElement.getAsDouble();
            }
            C02F2.INSTANCE.storeDoubleValue(str, asDouble);
            if (C02F1.LIZ()) {
                Object obj = ConfigCacheManager.LIZ;
                ConfigCacheManager.LIZLLL(Double.valueOf(asDouble), str);
            }
            ABManager aBManager = ABManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
            aBManager.getABValueProvider().LJ(asDouble, str);
            SettingsManager settingsManager = SettingsManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
            settingsManager.getSettingsValueProvider().LJ(asDouble, str);
        }
    }

    private final void saveFloat(JsonObject jsonObject, String str) {
        float asFloat;
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            C02EL c02elLJFF = C02EL.LJFF();
            Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
            Float f = (Float) c02elLJFF.LJIIIZ().LIZ(str, jsonElement, Float.TYPE);
            if (f != null) {
                asFloat = f.floatValue();
            } else {
                asFloat = jsonElement.getAsFloat();
            }
            C02F2.INSTANCE.storeFloatValue(str, asFloat);
            if (C02F1.LIZ()) {
                Object obj = ConfigCacheManager.LIZ;
                ConfigCacheManager.LIZLLL(Float.valueOf(asFloat), str);
            }
            ABManager aBManager = ABManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
            aBManager.getABValueProvider().LIZIZ(asFloat, str);
            SettingsManager settingsManager = SettingsManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
            settingsManager.getSettingsValueProvider().LIZIZ(asFloat, str);
        }
    }

    private final void saveInt(JsonObject jsonObject, String str) {
        int asInt;
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            C02EL c02elLJFF = C02EL.LJFF();
            Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
            Integer num = (Integer) c02elLJFF.LJIIIZ().LIZ(str, jsonElement, Integer.TYPE);
            if (num != null) {
                asInt = num.intValue();
            } else {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                Intrinsics.checkExpressionValueIsNotNull(asJsonPrimitive, "asJsonPrimitive");
                if (asJsonPrimitive.isBoolean()) {
                    if (asJsonPrimitive.getAsBoolean()) {
                        asInt = 1;
                    } else {
                        asInt = 0;
                    }
                } else {
                    asInt = asJsonPrimitive.getAsInt();
                }
            }
            C02F2.INSTANCE.storeIntValue(str, asInt);
            if (C02F1.LIZ()) {
                Object obj = ConfigCacheManager.LIZ;
                ConfigCacheManager.LIZLLL(Integer.valueOf(asInt), str);
            }
            ABManager aBManager = ABManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
            aBManager.getABValueProvider().LJIIJJI(asInt, str);
            SettingsManager settingsManager = SettingsManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
            settingsManager.getSettingsValueProvider().LJIIJJI(asInt, str);
        }
    }

    private final void saveLong(JsonObject jsonObject, String str) {
        long asLong;
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            C02EL c02elLJFF = C02EL.LJFF();
            Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
            Long l = (Long) c02elLJFF.LJIIIZ().LIZ(str, jsonElement, Long.TYPE);
            if (l != null) {
                asLong = l.longValue();
            } else {
                asLong = jsonElement.getAsLong();
            }
            C02F2.INSTANCE.storeLongValue(str, asLong);
            if (C02F1.LIZ()) {
                Object obj = ConfigCacheManager.LIZ;
                ConfigCacheManager.LIZLLL(Long.valueOf(asLong), str);
            }
            ABManager aBManager = ABManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
            aBManager.getABValueProvider().LIZ(asLong, str);
            SettingsManager settingsManager = SettingsManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
            settingsManager.getSettingsValueProvider().LIZ(asLong, str);
        }
    }

    private final void saveString(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            C02EL c02elLJFF = C02EL.LJFF();
            Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
            String asString = (String) c02elLJFF.LJIIIZ().LIZ(str, jsonElement, String.class);
            if (asString == null) {
                asString = jsonElement.getAsString();
                Intrinsics.checkExpressionValueIsNotNull(asString, "jsonElement.asString");
            }
            C02F2.INSTANCE.storeStringValue(str, asString);
            if (C02F1.LIZ()) {
                ConfigCacheManager.LIZLLL(asString, str);
            }
            ABManager aBManager = ABManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
            aBManager.getABValueProvider().LJIIIZ(str, asString);
            SettingsManager settingsManager = SettingsManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
            settingsManager.getSettingsValueProvider().LJIIIZ(str, asString);
        }
    }

    private final void saveStringArray(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            C02EL c02elLJFF = C02EL.LJFF();
            Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
            String[] value = (String[]) c02elLJFF.LJIIIZ().LIZ(str, jsonElement, String[].class);
            if (value == null) {
                C02F2 c02f2 = C02F2.INSTANCE;
                Intrinsics.checkExpressionValueIsNotNull(c02f2, "ConfigCenterRepo.INSTANCE");
                value = (String[]) GsonProtectorUtils.fromJson(c02f2.getGson(), jsonElement, String[].class);
            }
            C02F2.INSTANCE.storeStringArrayValue(str, value);
            if (C02F1.LIZ()) {
                ConfigCacheManager.LIZLLL(value, str);
            }
            ABManager aBManager = ABManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
            InterfaceC611002Jt aBValueProvider = aBManager.getABValueProvider();
            Intrinsics.checkExpressionValueIsNotNull(value, "value");
            aBValueProvider.LJIILIIL(str, convertArrayToJson(value));
            SettingsManager settingsManager = SettingsManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
            InterfaceC610702Jq settingsValueProvider = settingsManager.getSettingsValueProvider();
            C02F2 c02f22 = C02F2.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(c02f22, "ConfigCenterRepo.INSTANCE");
            settingsValueProvider.LIZLLL(str, GsonProtectorUtils.toJson(c02f22.getGson(), value));
        }
    }

    private final void updateBooleanValue(String str, boolean z) {
        C02F2.INSTANCE.storeBooleanValue(str, z);
        if (C02F1.LIZ()) {
            Object obj = ConfigCacheManager.LIZ;
            ConfigCacheManager.LIZLLL(Boolean.valueOf(z), str);
        }
        ABManager aBManager = ABManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
        aBManager.getABValueProvider().LJIIIIZZ(str, z);
        SettingsManager settingsManager = SettingsManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
        settingsManager.getSettingsValueProvider().LJIIIIZZ(str, z);
        ABManager.getInstance().removeCacheForKey(str);
        C02EL.LJFF().LJIJ(str);
    }

    private final void updateDoubleValue(String str, double d) {
        C02F2.INSTANCE.storeDoubleValue(str, d);
        if (C02F1.LIZ()) {
            Object obj = ConfigCacheManager.LIZ;
            ConfigCacheManager.LIZLLL(Double.valueOf(d), str);
        }
        ABManager aBManager = ABManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
        aBManager.getABValueProvider().LJ(d, str);
        SettingsManager settingsManager = SettingsManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
        settingsManager.getSettingsValueProvider().LJ(d, str);
        ABManager.getInstance().removeCacheForKey(str);
        C02EL.LJFF().LJIJ(str);
    }

    private final void updateFloatValue(String str, float f) {
        C02F2.INSTANCE.storeFloatValue(str, f);
        if (C02F1.LIZ()) {
            Object obj = ConfigCacheManager.LIZ;
            ConfigCacheManager.LIZLLL(Float.valueOf(f), str);
        }
        ABManager aBManager = ABManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
        aBManager.getABValueProvider().LIZIZ(f, str);
        SettingsManager settingsManager = SettingsManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
        settingsManager.getSettingsValueProvider().LIZIZ(f, str);
        ABManager.getInstance().removeCacheForKey(str);
        C02EL.LJFF().LJIJ(str);
    }

    private final void updateIntValue(String str, int i) {
        C02F2.INSTANCE.storeIntValue(str, i);
        if (C02F1.LIZ()) {
            Object obj = ConfigCacheManager.LIZ;
            ConfigCacheManager.LIZLLL(Integer.valueOf(i), str);
        }
        ABManager aBManager = ABManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
        aBManager.getABValueProvider().LJIIJJI(i, str);
        SettingsManager settingsManager = SettingsManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
        settingsManager.getSettingsValueProvider().LJIIJJI(i, str);
        ABManager.getInstance().removeCacheForKey(str);
        C02EL.LJFF().LJIJ(str);
    }

    private final void updateLongValue(String str, long j) {
        C02F2.INSTANCE.storeLongValue(str, j);
        if (C02F1.LIZ()) {
            Object obj = ConfigCacheManager.LIZ;
            ConfigCacheManager.LIZLLL(Long.valueOf(j), str);
        }
        ABManager aBManager = ABManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
        aBManager.getABValueProvider().LIZ(j, str);
        SettingsManager settingsManager = SettingsManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
        settingsManager.getSettingsValueProvider().LIZ(j, str);
        ABManager.getInstance().removeCacheForKey(str);
        C02EL.LJFF().LJIJ(str);
    }

    private final void updateStringArray(String str, String[] strArr) {
        C02F2.INSTANCE.storeStringArrayValue(str, strArr);
        if (C02F1.LIZ()) {
            ConfigCacheManager.LIZLLL(strArr, str);
        }
        ABManager aBManager = ABManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(aBManager, "ABManager.getInstance()");
        aBManager.getABValueProvider().LJIILIIL(str, convertArrayToJson(strArr));
        SettingsManager settingsManager = SettingsManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(settingsManager, "SettingsManager.getInstance()");
        settingsManager.getSettingsValueProvider().LIZLLL(str, strArr.toString());
        ABManager.getInstance().removeCacheForKey(str);
        C02EL.LJFF().LJIJ(str);
    }

    private final void updateConfig(String str, ConfigItem configItem) {
        SaveConfigType$ConfigType saveConfigType$ConfigType = configItem.type;
        if (saveConfigType$ConfigType != null) {
            switch (C01SJ.LIZIZ[saveConfigType$ConfigType.ordinal()]) {
                case 1:
                    Object obj = configItem.defaultValue;
                    if (obj != null) {
                        updateBooleanValue(str, ((Boolean) obj).booleanValue());
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                case 2:
                    Object obj2 = configItem.defaultValue;
                    if (obj2 != null) {
                        updateIntValue(str, ((Integer) obj2).intValue());
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                case 3:
                    Object obj3 = configItem.defaultValue;
                    if (obj3 != null) {
                        updateLongValue(str, ((Long) obj3).longValue());
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                case 4:
                    Object obj4 = configItem.defaultValue;
                    if (obj4 != null) {
                        updateFloatValue(str, ((Float) obj4).floatValue());
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
                case 5:
                    Object obj5 = configItem.defaultValue;
                    if (obj5 != null) {
                        updateDoubleValue(str, ((Double) obj5).doubleValue());
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Double");
                case 6:
                    Object obj6 = configItem.defaultValue;
                    if (obj6 != null) {
                        updateString(str, (String) obj6);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                case 7:
                    Object obj7 = configItem.defaultValue;
                    if (obj7 != null) {
                        updateStringArray(str, (String[]) obj7);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
        }
        Object obj8 = configItem.defaultValue;
        if (obj8 != null) {
            updateCustomType(str, (String) obj8);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }

    public final void enqueueRequest(int i, String str, long j) {
        enqueueRequest(new C02KX(String.valueOf(i), str, j));
    }

    public final void saveCoverConfig(int i, JsonObject jsonObject, long j) {
        saveCoverConfig(new C02KV(j, jsonObject, String.valueOf(i)));
    }
}

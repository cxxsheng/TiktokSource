package com.ss.android.ugc.aweme.ml.llm.service;

import X.C0UR1;
import X.C1288430jWY;
import X.C13JG;
import X.C13JH;
import X.C13JI;
import X.C13JL;
import X.C13JN;
import X.C13JO;
import X.C13JQ;
import X.C13JR;
import X.C13JS;
import X.C13JT;
import X.C13JX;
import X.C19948512ue;
import X.C200000137b;
import X.C20011013Bh;
import X.C20011913Bq;
import X.InterfaceC19936012sd;
import X.InterfaceC200001137c;
import android.app.Application;
import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.aweme.android.bytenn.llm.IByteNNSpi;
import com.aweme.android.bytenn.llm.jni.ByteNNSpiImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.llm.ab.SmartClientLLMConfig;
import com.ss.android.ugc.aweme.ml.llm.download.LangResourceDownloadSpi;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ugc.android.clientai.lang.forward.ByteLangDeviceExecution;
import com.ugc.android.clientai.lang.model.engine.ILangEngineReflect;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class SmartClientLLMServiceImpl extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int q = 0;
    public boolean e;
    public SmartClientLLMConfig f;
    public final ConcurrentHashMap<String, ByteLangDeviceExecution> g;
    public final ConcurrentHashMap<String, C13JN> h;
    public final ConcurrentHashMap<String, C13JO> i;
    public final ConcurrentHashSet<String> j;
    public final ConcurrentHashSet<String> k;
    public final ConcurrentHashMap<String, C0UR1> l;

    /* renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap<String, Long> f11325m;
    public boolean n;
    public final C13JH o;
    public final Lazy p;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        if (this.f != null) {
            return true;
        }
        return false;
    }

    public SmartClientLLMServiceImpl() {
        super("smart_client_llm");
        this.g = new ConcurrentHashMap<>();
        this.h = new ConcurrentHashMap<>();
        this.i = new ConcurrentHashMap<>();
        this.j = new ConcurrentHashSet<>();
        this.k = new ConcurrentHashSet<>();
        this.l = new ConcurrentHashMap<>();
        this.f11325m = new ConcurrentHashMap<>();
        this.o = new C13JH(this);
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(326));
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        Collection<String> collectionEmptyList;
        Map<String, SmartClientLLMConfig.SceneConfig> sceneConfigMap;
        SmartClientLLMConfig.SceneConfig sceneConfig;
        SmartClientLLMConfig.ResourceConfig resourceConfig;
        Map<String, SmartClientLLMConfig.SceneConfig> sceneConfigMap2;
        SmartClientLLMConfig smartClientLLMConfig = this.f;
        if (smartClientLLMConfig == null || (sceneConfigMap2 = smartClientLLMConfig.getSceneConfigMap()) == null || (collectionEmptyList = sceneConfigMap2.keySet()) == null) {
            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (String str : collectionEmptyList) {
            SmartClientLLMConfig smartClientLLMConfig2 = this.f;
            if (smartClientLLMConfig2 != null && (sceneConfigMap = smartClientLLMConfig2.getSceneConfigMap()) != null && (sceneConfig = sceneConfigMap.get(str)) != null && (resourceConfig = sceneConfig.getResourceConfig()) != null && resourceConfig.getPreloadBeforeForward() && LJIILLIIL(str)) {
                ((ExecutorService) this.p.getValue()).execute(new C13JQ(this, str));
            }
        }
    }

    public final boolean LJIILLIIL(String str) {
        Map<String, SmartClientLLMConfig.SceneConfig> sceneConfigMap;
        SmartClientLLMConfig.SceneConfig sceneConfig;
        String modelName;
        SmartClientLLMConfig smartClientLLMConfig = this.f;
        if (smartClientLLMConfig != null && (sceneConfigMap = smartClientLLMConfig.getSceneConfigMap()) != null && (sceneConfig = sceneConfigMap.get(str)) != null) {
            SmartClientLLMConfig.ResourceConfig resourceConfig = sceneConfig.getResourceConfig();
            if (resourceConfig == null || (modelName = resourceConfig.getModelName()) == null) {
                modelName = "";
            }
            return C13JS.LIZLLL(str, modelName);
        }
        return false;
    }

    public final void LJIIZILJ(String str) {
        try {
            ByteLangDeviceExecution byteLangDeviceExecution = this.g.get(str);
            if (byteLangDeviceExecution == null) {
                return;
            }
            synchronized (byteLangDeviceExecution) {
                byteLangDeviceExecution.LIZLLL();
            }
            Result.m1866constructorimpl(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.llm.se.SmartClientLLMServiceImpl", "releaseResource", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Map<String, String> LJIILJJIL(String str) {
        int i;
        float f;
        long jLJIJ = DeviceInfo.LJIJ(ApplicationHolder.getApplication());
        int iLJIJI = DeviceInfo.LJIJI(ApplicationHolder.getApplication());
        long jLJII = DeviceInfo.LJII(ApplicationHolder.getApplication());
        float fLIZ = (float) C1288430jWY.LIZ();
        C0UR1 c0ur1 = this.l.get(str);
        int i2 = -1;
        if (c0ur1 != null) {
            i = c0ur1.LIZ;
        } else {
            i = -1;
        }
        float f2 = -1.0f;
        if (c0ur1 != null) {
            f = c0ur1.LIZIZ;
        } else {
            f = -1.0f;
        }
        if (i >= 0) {
            i2 = iLJIJI - i;
        }
        if (f >= 0.0f) {
            f2 = fLIZ - f;
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("app_mem_delta", String.valueOf(i2)), TuplesKt.to("app_mem", String.valueOf(iLJIJI)), TuplesKt.to("total_mem", String.valueOf(jLJIJ)), TuplesKt.to("available_mem", String.valueOf(jLJII)), TuplesKt.to("app_gpu_usage", String.valueOf(fLIZ)), TuplesKt.to("before_app_mem", String.valueOf(i)), TuplesKt.to("before_app_gpu_usage", String.valueOf(f)), TuplesKt.to("app_gpu_usage_delta", String.valueOf(f2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        Object obj;
        String str;
        Object obj2;
        long jLongValue;
        Number number;
        if (this.n || smartInputData == null) {
            return null;
        }
        if (C20011013Bh.LIZ) {
            System.currentTimeMillis();
        }
        Map<String, Object> map = smartInputData.LJ;
        if (map != null) {
            obj = ((HashMap) map).get("scene_model");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (map != null) {
            obj2 = ((HashMap) map).get("timeout_ms");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Number) && (number = (Number) obj2) != null) {
            jLongValue = number.longValue();
        } else {
            jLongValue = -1;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C13JH c13jh = this.o;
        InterfaceC200001137c interfaceC200001137c = new InterfaceC200001137c() { // from class: X.137d
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC200001137c
            public final void onResult(String str2) {
                objectRef.element = str2;
            }
        };
        c13jh.getClass();
        c13jh.LIZ(new C13JI(c13jh.LIZJ, smartInputData, interfaceC200001137c, true, jLongValue));
        SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        if (StringExtKt.isNotNullOrEmpty((String) objectRef.element) && !Intrinsics.areEqual(objectRef.element, C200000137b.LIZIZ)) {
            Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_output");
            mapLIZJ.put(StringBuilderCache.release(sb), objectRef.element);
            smartOutputData.LJ = 0;
            return smartOutputData;
        }
        smartOutputData.LJ = -5;
        return smartOutputData;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final C19948512ue LIZLLL(String method, C19948512ue c19948512ue) {
        String strLJIIIZ;
        String strLJIIIZ2;
        Intrinsics.checkNotNullParameter(method, "method");
        int iHashCode = method.hashCode();
        if (iHashCode != -1251627987) {
            String str = "";
            if (iHashCode != 916749623) {
                if (iHashCode == 1589532981 && method.equals("releaseResource")) {
                    if (c19948512ue != null && (strLJIIIZ2 = c19948512ue.LJIIIZ("scene_model")) != null) {
                        str = strLJIIIZ2;
                    }
                    if (StringExtKt.isNotNullOrEmpty(str)) {
                        C13JH c13jh = this.o;
                        c13jh.getClass();
                        Iterator<C13JI> it = c13jh.LIZ.iterator();
                        while (it.hasNext()) {
                            C13JI next = it.next();
                            if (next.LIZIZ(str)) {
                                next.LIZLLL();
                            }
                        }
                        Iterator<C13JR> it2 = c13jh.LIZIZ.iterator();
                        while (it2.hasNext()) {
                            C13JR next2 = it2.next();
                            Future<?> future = next2.LIZIZ;
                            if (future != null && !future.isDone() && !future.isCancelled() && next2.LIZ.LIZIZ(str)) {
                                next2.LIZ.LIZLLL();
                            }
                        }
                        LJIIZILJ(str);
                        return null;
                    }
                }
            } else if (method.equals("preloadResource")) {
                if (c19948512ue != null && (strLJIIIZ = c19948512ue.LJIIIZ("scene_model")) != null) {
                    str = strLJIIIZ;
                }
                if (StringExtKt.isNotNullOrEmpty(str) && LJIILLIIL(str)) {
                    ((ExecutorService) this.p.getValue()).execute(new C13JQ(this, str));
                    return null;
                }
            }
        } else if (method.equals("clearTaskGroup") && c19948512ue != null) {
            String strLJIIIZ3 = c19948512ue.LJIIIZ("scene_model");
            String strLJIIIZ4 = c19948512ue.LJIIIZ("task_group_name");
            if (strLJIIIZ3 != null && strLJIIIZ4 != null) {
                C13JH c13jh2 = this.o;
                c13jh2.getClass();
                Iterator<C13JI> it3 = c13jh2.LIZ.iterator();
                while (it3.hasNext()) {
                    C13JI next3 = it3.next();
                    if (next3.LIZJ(strLJIIIZ3, strLJIIIZ4)) {
                        next3.LIZLLL();
                    }
                }
                Iterator<C13JR> it4 = c13jh2.LIZIZ.iterator();
                while (it4.hasNext()) {
                    C13JR next4 = it4.next();
                    Future<?> future2 = next4.LIZIZ;
                    if (future2 != null && !future2.isDone() && !future2.isCancelled() && next4.LIZ.LIZJ(strLJIIIZ3, strLJIIIZ4)) {
                        next4.LIZ.LIZLLL();
                    }
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        SmartClientLLMConfig smartClientLLMConfig;
        Map<String, SmartClientLLMConfig.SceneConfig> sceneConfigMap;
        SmartClientLLMConfig.SceneConfig sceneConfig;
        SmartClientLLMConfig.ResourceConfig resourceConfig;
        Map<String, SmartClientLLMConfig.SceneConfig> sceneConfigMap2;
        SmartClientLLMConfig.SceneConfig sceneConfig2;
        SmartClientLLMConfig.ResourceConfig resourceConfig2;
        Map<String, SmartClientLLMConfig.SceneConfig> sceneConfigMap3;
        SmartClientLLMConfig.SceneConfig sceneConfig3;
        SmartClientLLMConfig.ResourceConfig resourceConfig3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background")) {
            if (AppMonitor.INSTANCE.isAppBackground()) {
                if (!this.n) {
                    Iterator<String> it = this.j.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        String next = it.next();
                        SmartClientLLMConfig smartClientLLMConfig2 = this.f;
                        if (smartClientLLMConfig2 != null && (sceneConfigMap3 = smartClientLLMConfig2.getSceneConfigMap()) != null && (sceneConfig3 = sceneConfigMap3.get(next)) != null && (resourceConfig3 = sceneConfig3.getResourceConfig()) != null) {
                            Intrinsics.checkNotNull(next);
                            LangResourceDownloadSpi.LIZ.getClass();
                            LangResourceDownloadSpi langResourceDownloadSpi = C13JX.LIZIZ;
                            if (langResourceDownloadSpi != null) {
                                langResourceDownloadSpi.LJ(next, resourceConfig3);
                            }
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            Iterator<String> it2 = this.j.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                String next2 = it2.next();
                SmartClientLLMConfig smartClientLLMConfig3 = this.f;
                if (smartClientLLMConfig3 != null && (sceneConfigMap2 = smartClientLLMConfig3.getSceneConfigMap()) != null && (sceneConfig2 = sceneConfigMap2.get(next2)) != null && (resourceConfig2 = sceneConfig2.getResourceConfig()) != null) {
                    SmartClientLLMConfig.DownloadConfig downloadConfig = resourceConfig2.getDownloadConfig();
                    if (downloadConfig != null && !downloadConfig.getDownloadAtForward()) {
                        LangResourceDownloadSpi.LIZ.getClass();
                        LangResourceDownloadSpi langResourceDownloadSpi2 = C13JX.LIZIZ;
                        if (langResourceDownloadSpi2 != null) {
                            Intrinsics.checkNotNull(next2);
                            langResourceDownloadSpi2.LIZJ(next2);
                        }
                    }
                } else {
                    return;
                }
            }
            return;
        }
        if (Intrinsics.areEqual(event, "play_first_frame")) {
            for (Map.Entry<String, Long> entry : this.f11325m.entrySet()) {
                String key = entry.getKey();
                long jLongValue = entry.getValue().longValue();
                if (StringExtKt.isNotNullOrEmpty(key) && jLongValue > 0 && (smartClientLLMConfig = this.f) != null && (sceneConfigMap = smartClientLLMConfig.getSceneConfigMap()) != null && (sceneConfig = sceneConfigMap.get(key)) != null && (resourceConfig = sceneConfig.getResourceConfig()) != null) {
                    long releaseForIdleTime = resourceConfig.getReleaseForIdleTime();
                    if (releaseForIdleTime > 0 && System.currentTimeMillis() - jLongValue > releaseForIdleTime) {
                        LJIIZILJ(key);
                    }
                }
            }
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, SmartInputData smartInputData, final SmartService.Callback callback) {
        Object obj;
        final String str;
        long jLongValue;
        Number number;
        Object obj2 = null;
        if (!this.n && smartInputData != null) {
            if (C20011013Bh.LIZ) {
                System.currentTimeMillis();
            }
            Map<String, Object> map = smartInputData.LJ;
            if (map != null) {
                obj = ((HashMap) map).get("scene_model");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            if (map != null) {
                obj2 = ((HashMap) map).get("timeout_ms");
            }
            if ((obj2 instanceof Number) && (number = (Number) obj2) != null) {
                jLongValue = number.longValue();
            } else {
                jLongValue = -1;
            }
            C13JH c13jh = this.o;
            InterfaceC200001137c interfaceC200001137c = new InterfaceC200001137c() { // from class: X.137a
                @Override // X.InterfaceC200001137c
                public final void onResult(String str2) {
                    SmartOutputData smartOutputData = new SmartOutputData((Object) null);
                    if (StringExtKt.isNotNullOrEmpty(str2) && !Intrinsics.areEqual(str2, C200000137b.LIZIZ)) {
                        Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append("_output");
                        mapLIZJ.put(StringBuilderCache.release(sb), str2);
                        smartOutputData.LJ = 0;
                    } else {
                        smartOutputData.LJ = -5;
                    }
                    SmartService.Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.onSmartResult(smartOutputData);
                    }
                }
            };
            c13jh.getClass();
            c13jh.LIZ.add(new C13JI(c13jh.LIZJ, smartInputData, interfaceC200001137c, false, jLongValue));
            C20011913Bq.LIZ(new C13JL(c13jh));
            return;
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ByteLangDeviceExecution LJIILL(String scene, SmartClientLLMConfig.ResourceConfig resourceConfig, SmartClientLLMConfig.EngineConfig engineConfig) {
        IByteNNSpi iByteNNSpiLIZIZ;
        Class<? extends ILangEngineReflect> clsLIZ;
        Integer intOrNull;
        List listSplit$default;
        Integer intOrNull2;
        Integer intOrNull3;
        BdFile parentFile;
        ByteLangDeviceExecution byteLangDeviceExecution;
        if (this.g.containsKey(scene) && (byteLangDeviceExecution = this.g.get(scene)) != null) {
            return byteLangDeviceExecution;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IByteNNSpi.class, false);
        if (serviceFromMap != null) {
            iByteNNSpiLIZIZ = (IByteNNSpi) serviceFromMap;
        } else {
            iByteNNSpiLIZIZ = ByteNNSpiImpl.LIZIZ();
        }
        BdFile bdFile = null;
        if (iByteNNSpiLIZIZ != null) {
            clsLIZ = iByteNNSpiLIZIZ.LIZ();
        } else {
            clsLIZ = null;
        }
        C13JO c13jo = new C13JO(this, scene, resourceConfig);
        this.i.put(scene, c13jo);
        C13JN c13jn = new C13JN(this, scene, resourceConfig);
        this.h.put(scene, c13jn);
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C13JT c13jt = new C13JT(application, scene);
        String modelName = resourceConfig.getModelName();
        if (modelName == null) {
            modelName = "";
        }
        C13JG c13jg = c13jt.LIZLLL;
        String scene2 = c13jt.LIZIZ;
        Intrinsics.checkNotNullParameter(scene2, "scene");
        if (C13JS.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C13JS.LIZ);
            String str = File.separator;
            sb.append(str);
            sb.append(C13JS.LIZIZ);
            sb.append(str);
            sb.append(scene2);
            sb.append(str);
            sb.append(modelName);
            bdFile = new BdFile(StringBuilderCache.release(sb));
            BdFile parentFile2 = bdFile.getParentFile();
            if ((parentFile2 == null || !parentFile2.exists()) && (parentFile = bdFile.getParentFile()) != null) {
                parentFile.mkdirs();
            }
        }
        c13jg.LIZ = bdFile;
        Map<String, String> map = engineConfig.getLoadParams();
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(map, "map");
        String str2 = map.get("backend");
        if (str2 != null) {
            C13JG c13jg2 = c13jt.LIZLLL;
            c13jg2.getClass();
            c13jg2.LJ = str2;
        }
        String str3 = map.get("gpu_layer");
        if (str3 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
            c13jt.LIZLLL.LIZIZ = intOrNull3.intValue();
        }
        String str4 = map.get("max_kv_length");
        if (str4 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
            c13jt.LIZLLL.LJI = intOrNull2.intValue();
        }
        String str5 = map.get("open_profiling");
        if (str5 != null) {
            c13jt.LIZLLL.LJII = Boolean.parseBoolean(str5);
        }
        String str6 = map.get("memory");
        if (str6 != null) {
            C13JG c13jg3 = c13jt.LIZLLL;
            c13jg3.getClass();
            c13jg3.LJIIIIZZ = str6;
        }
        String str7 = map.get("prompt_cache_path");
        if (str7 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str7, new String[]{";"}, false, 0, 6, (Object) null)) != null) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                c13jt.LIZLLL.LIZJ.add(it.next());
            }
        }
        String str8 = map.get("open_profile");
        if (str8 != null) {
            c13jt.LIZLLL.LJII = Boolean.parseBoolean(str8);
        }
        String str9 = map.get("num_thread");
        if (str9 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str9)) != null) {
            c13jt.LIZLLL.LJFF = intOrNull.intValue();
        }
        c13jt.LJ = c13jo;
        c13jt.LJFF = c13jn;
        c13jt.LIZJ = clsLIZ;
        String str10 = c13jt.LIZIZ;
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(c13jt.LIZ).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        C13JS.LIZJ(str10, absolutePath);
        Class<? extends ILangEngineReflect> cls = c13jt.LIZJ;
        if (cls != null) {
            ByteLangDeviceExecution byteLangDeviceExecution2 = new ByteLangDeviceExecution(c13jt.LIZLLL.LIZ(), cls, c13jt.LIZLLL, c13jt.LIZIZ, c13jt.LJ, c13jt.LJFF);
            this.g.put(scene, byteLangDeviceExecution2);
            return byteLangDeviceExecution2;
        }
        throw new RuntimeException("pls set engine clazz");
    }
}

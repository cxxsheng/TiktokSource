package com.bytedance.ies.bullet.forest;

import X.C1252650iaq;
import X.C1503180p6v;
import X.C1526890pjA;
import X.C1528570pls;
import X.C1528590plu;
import X.C1528600plv;
import X.C1528630ply;
import X.C1528640plz;
import X.C1529640pnb;
import X.C1529670pne;
import android.app.Application;
import android.net.Uri;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.interceptor.ForestMonitor;
import com.bytedance.forest.interceptor.GlobalInterceptor;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.postprocessor.ForestPostProcessor;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.preloadv2.redirect.RedirectManager;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS24S2300000_31;
import kotlin.jvm.internal.ALambdaS42S1400000_31;
import kotlin.jvm.internal.ALambdaS4S2210000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ForestLoader {
    public static final ForestLoader INSTANCE = new ForestLoader();
    public static final C1528630ply<String, RequestOperation> LIZ = new C1528630ply<>();
    public static final C1528630ply<String, Response> LIZIZ = new C1528630ply<>();
    public static final Map<String, Set<String>> LIZJ = new LinkedHashMap();
    public static final C1528570pls LIZLLL = new C1528570pls();
    public static final C1528590plu LJ = new ForestMonitor() { // from class: X.0plu
        public final C1528630ply<String, C01FR> LIZIZ = new C1528630ply<>();

        @Override // com.bytedance.forest.interceptor.ForestMonitor
        public final void onLoadStart(String url, RequestParams requestParams) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        }

        @Override // com.bytedance.forest.interceptor.ForestMonitor
        public final void onLoadFinished(Response response) {
            boolean z;
            String groupId;
            Object obj;
            Intrinsics.checkNotNullParameter(response, "response");
            if (!response.LJIIJJI) {
                return;
            }
            if (response.isSucceed() && response.LJIILLIIL.getScene() == Scene.LYNX_IMAGE && LoaderUtils.INSTANCE.isNotNullOrEmpty(response.getFilePath())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String str = new C1528600plv(response.LJIILLIIL.getOriginUrl()).LIZIZ;
                RedirectManager redirectManager = RedirectManager.INSTANCE;
                String filePath = response.getFilePath();
                Intrinsics.checkNotNull(filePath);
                ResourceFrom from = response.getFrom();
                if (from == ResourceFrom.MEMORY || from == null) {
                    from = response.getOriginFrom();
                }
                redirectManager.putRedirectPath(str, redirectManager.wrapRedirectPath(filePath, from));
            }
            Object obj2 = response.LJIILLIIL.getCustomParams().get("rl_container_uuid");
            if (!(obj2 instanceof String) || (groupId = (String) obj2) == null) {
                groupId = response.LJIILLIIL.getGroupId();
            }
            C1528630ply<String, C01FR> c1528630ply = this.LIZIZ;
            String originUrl = response.LJIILLIIL.getOriginUrl();
            Map mapLIZIZ = C1528630ply.LIZIZ(groupId, c1528630ply.LIZ, false);
            if (mapLIZIZ != null && (obj = mapLIZIZ.get(originUrl)) != null) {
                obj.getClass();
                obj.getClass();
                throw null;
            }
        }
    };
    public static volatile Forest LJFF;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0plu] */
    static {
        C1252650iaq.LIZ();
        EventCenter.registerJsEventSubscriber("client_ai_forest_preload", new JsEventSubscriber() { // from class: X.0pli
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws Throwable {
                Object obj;
                Map map;
                boolean z;
                PreloadType preloadType;
                Map<String, Object> map2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map2 = params.toMap()) != null) {
                    obj = map2.get("data");
                } else {
                    obj = null;
                }
                if (obj instanceof Map) {
                    map = (Map) obj;
                } else {
                    map = null;
                }
                if (map != null && !map.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("data from ");
                    sb.append(jsEvent);
                    sb.append(" is empty or null!");
                    String strRelease = StringBuilderCache.release(sb);
                    hybridLogger.getClass();
                    HybridLogger.LJIIIIZZ("ForestAIEventSubscriber", strRelease, null, null);
                    return;
                }
                String str = (String) map.get("main_url");
                if (str != null && str.length() != 0) {
                    String str2 = (String) map.get("engine_type");
                    if (Intrinsics.areEqual(str2, "lynx")) {
                        preloadType = PreloadType.LYNX;
                    } else if (Intrinsics.areEqual(str2, "web")) {
                        preloadType = PreloadType.WEB;
                    } else {
                        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("engine_type:");
                        sb2.append(str2);
                        sb2.append(" from ");
                        sb2.append(map);
                        sb2.append(" can not be identified!");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        hybridLogger2.getClass();
                        HybridLogger.LJIIIIZZ("ForestAIEventSubscriber", strRelease2, null, null);
                        return;
                    }
                    map.get("bid");
                    ForestLoader forestLoader = ForestLoader.INSTANCE;
                    TaskConfig taskConfig = new TaskConfig("");
                    taskConfig.setCustomMaxAge(300);
                    AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
                    HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                    hybridLogger3.e("AnnieXJSWorkerManager", "storage is null", null, null);
                    if (Intrinsics.areEqual("", "")) {
                        hybridLogger3.e("AnnieXJSWorkerManager", "ua is null", null, null);
                    }
                    taskConfig.setInjectedUserAgent("");
                    ForestLoader.LJ(forestLoader, null, str, true, "", preloadType, true, "client_ai", taskConfig, true, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
                    return;
                }
                HybridLogger hybridLogger4 = HybridLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("mainUrl from ");
                sb3.append(map);
                sb3.append(" is empty!");
                String strRelease3 = StringBuilderCache.release(sb3);
                hybridLogger4.getClass();
                HybridLogger.LJIIIIZZ("ForestAIEventSubscriber", strRelease3, null, null);
            }
        });
    }

    public final Forest getDefault() throws Throwable {
        Object objCreateFailure;
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null) {
            if (LJFF == null) {
                try {
                    LJFF = new Forest(application, C1529670pne.LIZIZ);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.for2.for30", "gdef", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl == null) {
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        GlobalInterceptor.INSTANCE.registerMonitor(LJ);
                    }
                } else {
                    LogUtils.INSTANCE.getClass();
                    LogUtils.LIZJ("ForestLoader", "Init forest instance failed!", thM1869exceptionOrNullimpl, true, null, "", null);
                    throw thM1869exceptionOrNullimpl;
                }
            }
            return LJFF;
        }
        throw new IllegalStateException("MUST attach application via BulletSdk#init!");
    }

    public final String getForestPreloadKey(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new C1528600plv(url).LIZIZ;
    }

    public static boolean LIZIZ(String str) {
        if (!Uri.parse(str).isHierarchical()) {
            LogUtils logUtils = LogUtils.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" is not a hierarchical uri");
            String strRelease = StringBuilderCache.release(sb);
            logUtils.getClass();
            LogUtils.LIZJ("ForestLoader", strRelease, null, true, null, "", null);
            return false;
        }
        return true;
    }

    public final void release(String str) {
        Set<Map.Entry<String, RequestOperation>> setEntrySet;
        if (str != null && str.length() != 0) {
            ConcurrentHashMap<String, RequestOperation> concurrentHashMapLIZ = LIZ.LIZ(str);
            if (concurrentHashMapLIZ != null && (setEntrySet = concurrentHashMapLIZ.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    ((RequestOperation) ((Map.Entry) it.next()).getValue()).LIZ();
                }
            }
            LIZIZ.LIZ(str);
            LIZLLL.LIZ.LIZ(str);
            Map<String, Set<String>> map = LIZJ;
            synchronized (map) {
                Iterator it2 = ((LinkedHashMap) map).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    String str2 = (String) entry.getKey();
                    Set set = (Set) entry.getValue();
                    set.remove(str);
                    if (set.isEmpty()) {
                        Forest forest = INSTANCE.getDefault();
                        if (forest != null) {
                            forest.closeSession(str2);
                        }
                        it2.remove();
                    }
                }
            }
        }
    }

    public static void LJIIIZ(final Function0 function0, boolean z) {
        if (z) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0JaE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    public final Response fetchImageCache(String str, String imgPath) {
        Object obj;
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Map mapLIZIZ = C1528630ply.LIZIZ(str, LIZIZ.LIZ, false);
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get(imgPath);
        } else {
            obj = null;
        }
        return (Response) obj;
    }

    public static boolean LIZ(String str, Forest forest) {
        if (forest == null) {
            LogUtils.INSTANCE.getClass();
            LogUtils.LIZJ("ForestLoader", "Neither argument nor default of forest is NULL!", null, true, null, "", null);
            if (!BulletEnv.Companion.getInstance().LIZ) {
                return false;
            }
            throw new IllegalArgumentException("Neither argument nor default of forest is NULL!");
        }
        if (!LIZIZ(str)) {
            return false;
        }
        return true;
    }

    public static void LJIIIIZZ(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            Map<String, Set<String>> map = LIZJ;
            synchronized (map) {
                Set<String> linkedHashSet = (Set) ((LinkedHashMap) map).get(str);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet<>();
                }
                linkedHashSet.add(str2);
                map.put(str, linkedHashSet);
            }
        }
    }

    public final void putImageToCache(String str, String imgPath, Response response) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(response, "response");
        LIZIZ.LIZJ(imgPath, response, str);
    }

    public static int LIZLLL(Forest forest, String str, JSONObject jSONObject, String from, String str2, PreloadType type, TaskConfig taskConfig, boolean z) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(type, "type");
        C1526890pjA c1526890pjALIZ = null;
        if (forest == null) {
            LogUtils.INSTANCE.getClass();
            LogUtils.LIZJ("ForestLoader", "Neither argument nor default of forest is NULL!", null, true, null, "", null);
            return -1;
        }
        if (from.length() == 0) {
            LogUtils.INSTANCE.getClass();
            LogUtils.LIZJ("ForestLoader", "from is NULL!", null, true, null, "", null);
            return -2;
        }
        LogUtils logUtils = LogUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke preload from ");
        sb.append(from);
        String strRelease = StringBuilderCache.release(sb);
        logUtils.getClass();
        LogUtils.LJFF("ForestLoader", strRelease, false, null, "", null);
        if (str != null) {
            INSTANCE.getClass();
            if (!LIZIZ(str)) {
                return -3;
            }
        }
        if (type == PreloadType.LYNX && jSONObject != null) {
            jSONObject.remove(UGCMonitor.TYPE_VIDEO);
        }
        if (str != null) {
            c1526890pjALIZ = LIZLLL.LIZ(str, true, null, C1503180p6v.LIZ(type), str2, taskConfig);
            c1526890pjALIZ.LIZLLL.LJIIJJI(from);
            ForestLoader forestLoader = INSTANCE;
            String str3 = c1526890pjALIZ.LIZLLL.LJIIJ;
            forestLoader.getClass();
            LJIIIIZZ(str3, str2);
            strLIZ = c1526890pjALIZ.LIZ(forest);
        } else {
            strLIZ = null;
        }
        LJIIIZ(new ALambdaS42S1400000_31(forest, strLIZ, c1526890pjALIZ, type, jSONObject, 0), z);
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJFF(com.bytedance.forest.Forest r15, java.lang.String r16, org.json.JSONObject r17, java.lang.String r18, java.lang.String r19, com.bytedance.forest.model.PreloadType r20, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r21, X.C1528520pln r22, boolean r23) {
        /*
            java.lang.String r0 = "from"
            r1 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "type"
            r2 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "processor"
            r4 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r5 = "ForestLoader"
            r7 = 0
            r15 = r15
            if (r15 != 0) goto L2c
            com.bytedance.forest.utils.LogUtils r0 = com.bytedance.forest.utils.LogUtils.INSTANCE
            java.lang.String r6 = "Neither argument nor default of forest is NULL!"
            r8 = 1
            java.lang.String r10 = ""
            r0.getClass()
            r9 = r7
            r11 = r7
            com.bytedance.forest.utils.LogUtils.LIZJ(r5, r6, r7, r8, r9, r10, r11)
            r0 = -1
            return r0
        L2c:
            int r0 = r1.length()
            r6 = 0
            if (r0 != 0) goto L44
            com.bytedance.forest.utils.LogUtils r0 = com.bytedance.forest.utils.LogUtils.INSTANCE
            java.lang.String r6 = "from is NULL!"
            r8 = 1
            java.lang.String r10 = ""
            r0.getClass()
            r9 = r7
            r11 = r7
            com.bytedance.forest.utils.LogUtils.LIZJ(r5, r6, r7, r8, r9, r10, r11)
            r0 = -2
            return r0
        L44:
            r9 = r16
            if (r9 == 0) goto L55
            com.bytedance.ies.bullet.forest.ForestLoader r0 = com.bytedance.ies.bullet.forest.ForestLoader.INSTANCE
            r0.getClass()
            boolean r0 = LIZIZ(r9)
            if (r0 != 0) goto L55
            r0 = -3
            return r0
        L55:
            com.bytedance.forest.model.PreloadType r0 = com.bytedance.forest.model.PreloadType.LYNX
            r3 = r17
            if (r2 != r0) goto L62
            if (r3 == 0) goto L62
            java.lang.String r0 = "video"
            r3.remove(r0)
        L62:
            if (r9 == 0) goto La7
            X.0pls r8 = com.bytedance.ies.bullet.forest.ForestLoader.LIZLLL
            com.bytedance.forest.model.Scene r12 = X.C1503180p6v.LIZ(r2)
            r10 = 1
            r14 = r21
            r13 = r19
            r11 = r7
            X.0pjA r5 = r8.LIZ(r9, r10, r11, r12, r13, r14)
            com.bytedance.forest.model.RequestParams r0 = r5.LIZLLL
            r0.LJIIJJI(r1)
            com.bytedance.ies.bullet.forest.ForestLoader r1 = com.bytedance.ies.bullet.forest.ForestLoader.INSTANCE
            com.bytedance.forest.model.RequestParams r0 = r5.LIZLLL
            java.lang.String r0 = r0.LJIIJ
            r1.getClass()
            LJIIIIZZ(r0, r13)
            if (r5 == 0) goto La7
            java.lang.String r16 = r5.LIZ(r15)
            com.bytedance.forest.model.RequestParams r0 = r5.LIZLLL
            if (r0 == 0) goto L94
            X.0plz r7 = new X.0plz
            r7.<init>(r0, r4)
        L94:
            kotlin.jvm.internal.ALambdaS42S1400000_31 r14 = new kotlin.jvm.internal.ALambdaS42S1400000_31
            r20 = 1
            r17 = r7
            r19 = r3
            r18 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r0 = r23
            LJIIIZ(r14, r0)
            return r6
        La7:
            r16 = r7
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.forest.ForestLoader.LJFF(com.bytedance.forest.Forest, java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String, com.bytedance.forest.model.PreloadType, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig, X.0pln, boolean):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0173  */
    /* JADX WARN: Type inference failed for: r2v13, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int preload$default(com.bytedance.ies.bullet.forest.ForestLoader r18, com.bytedance.forest.Forest r19, com.bytedance.forest.model.PreloadConfig r20, java.lang.String r21, java.lang.String r22, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r23, boolean r24, int r25, java.lang.Object r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.forest.ForestLoader.preload$default(com.bytedance.ies.bullet.forest.ForestLoader, com.bytedance.forest.Forest, com.bytedance.forest.model.PreloadConfig, java.lang.String, java.lang.String, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig, boolean, int, java.lang.Object):int");
    }

    public static void LIZJ(ForestLoader forestLoader, String url, String str, Scene scene, String str2, TaskConfig taskConfig, ForestPostProcessor processor, Function1 function1, Function1 callback, int i) throws Throwable {
        Forest forest;
        String str3 = str;
        TaskConfig taskConfig2 = taskConfig;
        Function1 function12 = null;
        if ((i & 1) != 0) {
            forest = forestLoader.getDefault();
        } else {
            forest = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            taskConfig2 = null;
        }
        if ((i & 256) == 0) {
            function12 = function1;
        }
        forestLoader.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZ(url, forest)) {
            C1526890pjA c1526890pjALIZ = LIZLLL.LIZ(url, false, str3, scene, str2, taskConfig2);
            if (function12 != null) {
                function12.invoke(c1526890pjALIZ.LIZLLL);
            }
            Intrinsics.checkNotNull(forest);
            String strLIZ = c1526890pjALIZ.LIZ(forest);
            C1528640plz c1528640plz = new C1528640plz(c1526890pjALIZ.LIZLLL, processor);
            ForestLoader forestLoader2 = INSTANCE;
            String str4 = c1528640plz.LJIIJ;
            forestLoader2.getClass();
            LJIIIIZZ(str4, str2);
            LJIIIZ(new ALambdaS24S2300000_31(forest, (Forest) strLIZ, (String) c1528640plz, (C1528640plz<Object>) str2, (String) callback, (Function1<? super C1529640pnb<Object>, Unit>) 1), false);
        }
    }

    public static Response loadSync$default(ForestLoader forestLoader, Forest forest, String url, String str, Scene scene, String str2, TaskConfig taskConfig, Function1 function1, int i, Object obj) throws Throwable {
        Function1 function12 = function1;
        TaskConfig taskConfig2 = taskConfig;
        String str3 = str;
        if ((i & 1) != 0) {
            forest = forestLoader.getDefault();
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            taskConfig2 = null;
        }
        if ((i & 64) != 0) {
            function12 = null;
        }
        forestLoader.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!LIZ(url, forest)) {
            return null;
        }
        C1526890pjA c1526890pjALIZ = LIZLLL.LIZ(url, false, str3, scene, str2, taskConfig2);
        if (function12 != null) {
            function12.invoke(c1526890pjALIZ.LIZLLL);
        }
        ForestLoader forestLoader2 = INSTANCE;
        String str4 = c1526890pjALIZ.LIZLLL.LJIIJ;
        forestLoader2.getClass();
        LJIIIIZZ(str4, str2);
        Intrinsics.checkNotNull(forest);
        RequestOperation requestOperationCreateSyncRequest = forest.createSyncRequest(c1526890pjALIZ.LIZ(forest), c1526890pjALIZ.LIZLLL);
        if (requestOperationCreateSyncRequest == null) {
            return null;
        }
        return requestOperationCreateSyncRequest.execute();
    }

    public static int LJII(ForestLoader forestLoader, String url, final boolean z, final String str, PreloadType type, String from, TaskConfig taskConfig, boolean z2, ForestPostProcessor processor, int i) {
        final Forest forest;
        boolean z3 = z2;
        TaskConfig taskConfig2 = taskConfig;
        if ((i & 1) != 0) {
            forest = forestLoader.getDefault();
        } else {
            forest = null;
        }
        if ((i & 128) != 0) {
            taskConfig2 = null;
        }
        if ((i & 256) != 0) {
            z3 = false;
        }
        forestLoader.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(processor, "processor");
        if (forest == null) {
            LogUtils.INSTANCE.getClass();
            LogUtils.LIZJ("ForestLoader", "Neither argument nor default of forest is NULL!", null, true, null, "", null);
            return -1;
        }
        if (from.length() == 0) {
            LogUtils.INSTANCE.getClass();
            LogUtils.LIZJ("ForestLoader", "from is NULL!", null, true, null, "", null);
            return -2;
        }
        if (!LIZIZ(url)) {
            return -3;
        }
        final C1526890pjA c1526890pjALIZ = LIZLLL.LIZ(url, true, null, C1503180p6v.LIZ(type), str, taskConfig2);
        c1526890pjALIZ.LIZLLL.LJIIJJI(from);
        c1526890pjALIZ.LIZLLL.LJIILLIIL = NetWorker.TTNet;
        final String strLIZ = c1526890pjALIZ.LIZ(forest);
        final C1528640plz c1528640plz = new C1528640plz(c1526890pjALIZ.LIZLLL, processor);
        ForestLoader forestLoader2 = INSTANCE;
        String str2 = c1528640plz.LJIIJ;
        forestLoader2.getClass();
        LJIIIIZZ(str2, str);
        LJIIIZ(new Function0<Unit>() { // from class: com.bytedance.ies.bullet.forest.ForestLoader$preloadWithProcessor$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                forest.preload(strLIZ, c1528640plz, z, str, c1526890pjALIZ.LIZLLL.LJIIJ, AFLambdaS389S0000000_31.get$arr$(29));
                return Unit.INSTANCE;
            }
        }, z3);
        return 0;
    }

    public static int LJ(ForestLoader forestLoader, Forest forest, String url, boolean z, String str, PreloadType type, boolean z2, String from, TaskConfig taskConfig, boolean z3, int i) throws Throwable {
        boolean z4 = z3;
        TaskConfig taskConfig2 = taskConfig;
        Forest forest2 = forest;
        if ((i & 1) != 0) {
            forest2 = forestLoader.getDefault();
        }
        if ((i & 128) != 0) {
            taskConfig2 = null;
        }
        if ((i & 256) != 0) {
            z4 = false;
        }
        forestLoader.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(from, "from");
        if (forest2 == null) {
            LogUtils.INSTANCE.getClass();
            LogUtils.LIZJ("ForestLoader", "Neither argument nor default of forest is NULL!", null, true, null, "", null);
            return -1;
        }
        if (from.length() == 0) {
            LogUtils.INSTANCE.getClass();
            LogUtils.LIZJ("ForestLoader", "from is NULL!", null, true, null, "", null);
            return -2;
        }
        LogUtils logUtils = LogUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke preload from ");
        sb.append(from);
        String strRelease = StringBuilderCache.release(sb);
        logUtils.getClass();
        LogUtils.LJFF("ForestLoader", strRelease, false, null, "", null);
        if (!LIZIZ(url)) {
            return -3;
        }
        C1526890pjA c1526890pjALIZ = LIZLLL.LIZ(url, true, null, C1503180p6v.LIZ(type), str, taskConfig2);
        c1526890pjALIZ.LIZLLL.LJIIJJI(from);
        if (z2) {
            c1526890pjALIZ.LIZLLL.LJIILLIIL = NetWorker.TTNet;
        }
        ForestLoader forestLoader2 = INSTANCE;
        String str2 = c1526890pjALIZ.LIZLLL.LJIIJ;
        forestLoader2.getClass();
        LJIIIIZZ(str2, str);
        LJIIIZ(new ALambdaS4S2210000_31(forest2, c1526890pjALIZ.LIZ(forest2), c1526890pjALIZ, z, str, 4), z4);
        return 0;
    }

    public static void loadAsync$default(ForestLoader forestLoader, Forest forest, String url, String str, Scene scene, String str2, TaskConfig taskConfig, boolean z, Function1 function1, Function1 callback, int i, Object obj) throws Throwable {
        String str3 = str;
        TaskConfig taskConfig2 = taskConfig;
        Forest forest2 = forest;
        boolean z2 = z;
        if ((i & 1) != 0) {
            forest2 = forestLoader.getDefault();
        }
        Function1 function12 = null;
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            taskConfig2 = null;
        }
        if ((i & 64) != 0) {
            z2 = false;
        }
        if ((i & 128) == 0) {
            function12 = function1;
        }
        forestLoader.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZ(url, forest2)) {
            C1526890pjA c1526890pjALIZ = LIZLLL.LIZ(url, false, str3, scene, str2, taskConfig2);
            if (function12 != null) {
                function12.invoke(c1526890pjALIZ.LIZLLL);
            }
            ForestLoader forestLoader2 = INSTANCE;
            String str4 = c1526890pjALIZ.LIZLLL.LJIIJ;
            forestLoader2.getClass();
            LJIIIIZZ(str4, str2);
            Intrinsics.checkNotNull(forest2);
            LJIIIZ(new ALambdaS24S2300000_31(forest2, (Forest) c1526890pjALIZ.LIZ(forest2), (String) c1526890pjALIZ, (C1526890pjA) str2, (String) callback, (Function1<? super Response, Unit>) 0), z2);
        }
    }
}

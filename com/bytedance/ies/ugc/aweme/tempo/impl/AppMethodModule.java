package com.bytedance.ies.ugc.aweme.tempo.impl;

import X.AbstractC812540VnN;
import X.C1002310c54;
import X.C1015870cQw;
import X.C1015900cQz;
import X.C116C;
import X.C1868210ybg;
import X.C1871130ygO;
import X.C601202Fz;
import X.C802890VUu;
import X.C807920Vfv;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import com.bytedance.ies.ugc.aweme.script.core.jni.JData;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsPropertyMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.AbsScriptMethodModule;
import com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule;
import com.bytedance.ies.ugc.aweme.tempo.impl.bridge.BulletPreloadBridge;
import com.bytedance.ies.ugc.aweme.tempo.impl.bridge.LoginBridge;
import com.bytedance.ies.ugc.aweme.tempo.impl.bridge.ShowActionSheetBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostExternalStorageDepend;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.life_service.im.ILifeServiceImService;
import com.ss.android.ugc.aweme.life_service.im.LifeServiceImProxy;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppPreloadUtils;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.TempoProxyImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tempo.ITempoProxy;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class AppMethodModule extends AbsScriptMethodModule {
    public static final C1871130ygO Companion;
    public static final C802890VUu broadCastEvent;
    public final String REPO_NAME;
    public final Gson gson;

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public String name() {
        return "App";
    }

    public final Gson getGson() {
        return this.gson;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ygO, java.lang.Object] */
    static {
        ?? r1 = new Object() { // from class: X.0ygO
            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onBulletBroadCastEvent(C1225040hsJ bulletBroadCastEvent) {
                Map mapLIZLLL;
                Intrinsics.checkNotNullParameter(bulletBroadCastEvent, "bulletBroadCastEvent");
                C802890VUu c802890VUu = AppMethodModule.broadCastEvent;
                String str = bulletBroadCastEvent.LIZ;
                JSONObject jSONObject = bulletBroadCastEvent.LIZIZ;
                if (jSONObject != null) {
                    mapLIZLLL = C601202Fz.LIZLLL(jSONObject);
                } else {
                    mapLIZLLL = null;
                }
                C0UPQ c0upq = new C0UPQ(str, mapLIZLLL);
                c802890VUu.getClass();
                C802890VUu.LIZ(c0upq, null);
            }
        };
        Companion = r1;
        broadCastEvent = new C802890VUu();
        EventBusWrapper.register(r1);
    }

    public AppMethodModule() {
        this(new Gson());
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void loadModule() {
        registerMethod("openURL", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.1
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                final String str;
                final AppMethodModule appMethodModule;
                C1868210ybg c1868210ybg;
                View view;
                Context context;
                if (list != null && list.size() > 0) {
                    Object obj = null;
                    if (list != null) {
                        obj = list.get(0);
                    }
                    if ((obj instanceof String) && (str = (String) obj) != null && (c1868210ybg = (appMethodModule = AppMethodModule.this).hostInfo) != null && (view = c1868210ybg.LIZIZ) != null && (context = view.getContext()) != null) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
                        smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule$loadModule$1$invoke$1$1$1
                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onSuccess() {
                                LogMonitor logMonitor;
                                C1868210ybg c1868210ybg2 = appMethodModule.hostInfo;
                                if (c1868210ybg2 != null && (logMonitor = c1868210ybg2.LJII) != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("openURL调用成功，已打开页面：");
                                    sb.append(str);
                                    logMonitor.logInfo("app", 1, StringBuilderCache.release(sb), new Pair<>("open_url", str));
                                }
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onActionResult(final Object obj2) {
                                LogMonitor logMonitor;
                                C1868210ybg c1868210ybg2 = appMethodModule.hostInfo;
                                if (c1868210ybg2 != null && (logMonitor = c1868210ybg2.LJII) != null) {
                                    final String str2 = str;
                                    logMonitor.logDebug("app", new Function0<String>() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule$loadModule$1$invoke$1$1$1$onActionResult$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ String invoke() {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("openURL调用过程日志，Action路由的执行结果是");
                                            sb.append(obj2);
                                            sb.append((char) 65306);
                                            sb.append(str2);
                                            return StringBuilderCache.release(sb);
                                        }
                                    });
                                }
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onIntercept(String str2) {
                                LogMonitor logMonitor;
                                C1868210ybg c1868210ybg2 = appMethodModule.hostInfo;
                                if (c1868210ybg2 != null && (logMonitor = c1868210ybg2.LJII) != null) {
                                    logMonitor.logDebug("app", new ALambdaS105S1000000_7(str2, 92));
                                }
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onMatched(String str2) {
                                LogMonitor logMonitor;
                                C1868210ybg c1868210ybg2 = appMethodModule.hostInfo;
                                if (c1868210ybg2 != null && (logMonitor = c1868210ybg2.LJII) != null) {
                                    logMonitor.logDebug("app", new ALambdaS105S1000000_7(str2, 93));
                                }
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onMissed(String str2) {
                                LogMonitor logMonitor;
                                C1868210ybg c1868210ybg2 = appMethodModule.hostInfo;
                                if (c1868210ybg2 != null && (logMonitor = c1868210ybg2.LJII) != null) {
                                    logMonitor.logDebug("app", new ALambdaS105S1000000_7(str2, 94));
                                }
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onFail(String str2, String str3) {
                                LogMonitor logMonitor;
                                C1868210ybg c1868210ybg2 = appMethodModule.hostInfo;
                                if (c1868210ybg2 != null && (logMonitor = c1868210ybg2.LJII) != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("openURL调用失败，未能打开页面：");
                                    sb.append(str2);
                                    logMonitor.logError("app", 0, StringBuilderCache.release(sb), new Pair<>("open_url", str2), new Pair<>(MiPushCommandMessage.KEY_REASON, str3));
                                }
                            }
                        });
                        smartRouteBuildRoute.open();
                        if (Unit.INSTANCE != null) {
                            return Boolean.TRUE;
                        }
                    }
                    return Boolean.FALSE;
                }
                return Boolean.FALSE;
            }
        });
        registerMethod("toast", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.2
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                final String str;
                View view;
                final Context context;
                if (list != null && list.size() > 0) {
                    Object obj = null;
                    if (list != null) {
                        obj = list.get(0);
                    }
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        C1868210ybg c1868210ybg = AppMethodModule.this.hostInfo;
                        if (c1868210ybg != null && (view = c1868210ybg.LIZIZ) != null && (context = view.getContext()) != null) {
                            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                                DmtToast.makeNeutralToast(context, str, 0).show();
                            } else {
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.086m
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        DmtToast.makeNeutralToast(context, str, 0).show();
                                    }
                                });
                            }
                        } else {
                            return Boolean.FALSE;
                        }
                    }
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
        });
        registerMethod("trackV2", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.3
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Object obj;
                String str;
                Object orNull;
                Map<Object, ? extends Object> map;
                Object orNull2;
                Map<Object, ? extends Object> map2;
                Object obj2;
                Object obj3;
                Map map3;
                JData jData;
                if (list != null && list.size() > 0) {
                    String str2 = null;
                    if (list != null) {
                        obj = list.get(0);
                    } else {
                        obj = null;
                    }
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (list != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    } else {
                        orNull = null;
                    }
                    if (orNull instanceof Map) {
                        map = (Map) orNull;
                    } else {
                        map = null;
                    }
                    if (list != null) {
                        orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 2);
                    } else {
                        orNull2 = null;
                    }
                    if (orNull2 instanceof Map) {
                        map2 = (Map) orNull2;
                    } else {
                        map2 = null;
                    }
                    C1868210ybg c1868210ybg = AppMethodModule.this.hostInfo;
                    if (c1868210ybg != null && (jData = c1868210ybg.LIZJ) != null) {
                        obj2 = jData.get("__extraData");
                    } else {
                        obj2 = null;
                    }
                    if ((obj2 instanceof Map) && (map3 = (Map) obj2) != null) {
                        obj3 = map3.get("sessionID");
                    } else {
                        obj3 = null;
                    }
                    if (obj3 instanceof String) {
                        str2 = (String) obj3;
                    }
                    Map<Object, Object> mapMergeBtmData = AppMethodModule.this.mergeBtmData(AppMethodModule.this.mergeSessionData(str2, map), map2);
                    if (str != null) {
                        C1002310c54.LIZJ(str, C601202Fz.LIZIZ(C601202Fz.LIZ(mapMergeBtmData)));
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }
                return Boolean.FALSE;
            }
        });
        registerMethod("track", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.4
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Object obj;
                String str;
                Object orNull;
                Map<Object, ? extends Object> map;
                Object orNull2;
                Map<Object, ? extends Object> map2;
                Object obj2;
                Object obj3;
                Map map3;
                JData jData;
                if (list != null && list.size() > 0) {
                    String str2 = null;
                    if (list != null) {
                        obj = list.get(0);
                    } else {
                        obj = null;
                    }
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (list != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    } else {
                        orNull = null;
                    }
                    if (orNull instanceof Map) {
                        map = (Map) orNull;
                    } else {
                        map = null;
                    }
                    if (list != null) {
                        orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 2);
                    } else {
                        orNull2 = null;
                    }
                    if (orNull2 instanceof Map) {
                        map2 = (Map) orNull2;
                    } else {
                        map2 = null;
                    }
                    C1868210ybg c1868210ybg = AppMethodModule.this.hostInfo;
                    if (c1868210ybg != null && (jData = c1868210ybg.LIZJ) != null) {
                        obj2 = jData.get("__extraData");
                    } else {
                        obj2 = null;
                    }
                    if ((obj2 instanceof Map) && (map3 = (Map) obj2) != null) {
                        obj3 = map3.get("sessionID");
                    } else {
                        obj3 = null;
                    }
                    if (obj3 instanceof String) {
                        str2 = (String) obj3;
                    }
                    Map<Object, Object> mapMergeBtmData = AppMethodModule.this.mergeBtmData(AppMethodModule.this.mergeSessionData(str2, map), map2);
                    if (str != null) {
                        C1002310c54.LIZLLL(str, C601202Fz.LIZJ(mapMergeBtmData));
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }
                return Boolean.FALSE;
            }
        });
        registerMethod("trackWithoutSessionV2", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.5
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Object obj;
                String str;
                Object orNull;
                Map<Object, ? extends Object> map;
                Object orNull2;
                if (list != null && list.size() > 0) {
                    Map<Object, ? extends Object> map2 = null;
                    if (list != null) {
                        obj = list.get(0);
                    } else {
                        obj = null;
                    }
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (list != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    } else {
                        orNull = null;
                    }
                    if (orNull instanceof Map) {
                        map = (Map) orNull;
                    } else {
                        map = null;
                    }
                    if (list != null) {
                        orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 2);
                    } else {
                        orNull2 = null;
                    }
                    if (orNull2 instanceof Map) {
                        map2 = (Map) orNull2;
                    }
                    Map<Object, Object> mapMergeBtmData = AppMethodModule.this.mergeBtmData(map, map2);
                    if (str != null) {
                        C1002310c54.LIZJ(str, C601202Fz.LIZIZ(C601202Fz.LIZ(mapMergeBtmData)));
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }
                return Boolean.FALSE;
            }
        });
        registerMethod("trackWithoutSession", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.6
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Object obj;
                String str;
                Object orNull;
                Map<Object, ? extends Object> map;
                Object orNull2;
                if (list != null && list.size() > 0) {
                    Map<Object, ? extends Object> map2 = null;
                    if (list != null) {
                        obj = list.get(0);
                    } else {
                        obj = null;
                    }
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (list != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    } else {
                        orNull = null;
                    }
                    if (orNull instanceof Map) {
                        map = (Map) orNull;
                    } else {
                        map = null;
                    }
                    if (list != null) {
                        orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 2);
                    } else {
                        orNull2 = null;
                    }
                    if (orNull2 instanceof Map) {
                        map2 = (Map) orNull2;
                    }
                    Map<Object, Object> mapMergeBtmData = AppMethodModule.this.mergeBtmData(map, map2);
                    if (str != null) {
                        C1002310c54.LIZLLL(str, C601202Fz.LIZJ(mapMergeBtmData));
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }
                return Boolean.FALSE;
            }
        });
        registerPropertyMethod("session", new AbsPropertyMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.7
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsPropertyMethodInvoker
            public Object invoke(Object obj) {
                Object obj2;
                Object obj3;
                String str;
                Map map;
                JData jData;
                C1868210ybg c1868210ybg = AppMethodModule.this.hostInfo;
                if (c1868210ybg != null && (jData = c1868210ybg.LIZJ) != null) {
                    obj2 = jData.get("__extraData");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                    obj3 = map.get("sessionID");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof String) {
                    str = (String) obj3;
                } else {
                    str = null;
                }
                JSONObject jSONObjectSessionGet = AppMethodModule.this.sessionGet(str);
                if (jSONObjectSessionGet == null) {
                    return null;
                }
                return C601202Fz.LIZLLL(jSONObjectSessionGet);
            }
        });
        registerPropertyMethod("hasLocationPermission", new AbsPropertyMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.8
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsPropertyMethodInvoker
            public Object invoke(Object obj) {
                return Boolean.valueOf(SimpleLocationHelper.Companion.isLocationEnabled());
            }
        });
        registerMethod("getSettings", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.9
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                String str;
                if (list == null) {
                    return null;
                }
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                if (!(orNull instanceof String) || (str = (String) orNull) == null) {
                    return null;
                }
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                Object valueByKey = ConfigCenter.getInstance().getValueByKey(str, true);
                if (valueByKey != null) {
                    return valueByKey;
                }
                return orNull2;
            }
        });
        registerMethod("setNativeItem", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.10
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                String str;
                if (list == null) {
                    return Boolean.FALSE;
                }
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                String str2 = null;
                if ((orNull instanceof String) && (str = (String) orNull) != null) {
                    Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    if (orNull2 == null) {
                        return Boolean.FALSE;
                    }
                    Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(list, 2);
                    if (orNull3 instanceof String) {
                        str2 = (String) orNull3;
                    }
                    if (Intrinsics.areEqual("lynx", str2)) {
                        C807920Vfv.LIZ.LIZIZ(str, orNull2);
                        return Boolean.TRUE;
                    }
                    if (!LoaderUtils.INSTANCE.isNotNullOrEmpty(str2)) {
                        str2 = AppMethodModule.this.REPO_NAME;
                    }
                    Keva repo = Keva.getRepo(str2);
                    if (orNull2 instanceof Boolean) {
                        repo.storeBoolean(str, ((Boolean) orNull2).booleanValue());
                    } else if (orNull2 instanceof String) {
                        repo.storeString(str, (String) orNull2);
                    } else if (orNull2 instanceof Long) {
                        repo.storeLong(str, ((Number) orNull2).longValue());
                    } else if (orNull2 instanceof Integer) {
                        repo.storeInt(str, ((Number) orNull2).intValue());
                    } else if (orNull2 instanceof Double) {
                        repo.storeDouble(str, ((Number) orNull2).doubleValue());
                    } else if (orNull2 instanceof Float) {
                        repo.storeFloat(str, ((Number) orNull2).floatValue());
                    } else {
                        return Boolean.FALSE;
                    }
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
        });
        registerMethod("getNativeItem", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.11
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                String str;
                String str2;
                String str3 = null;
                if (list == null) {
                    return null;
                }
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                if (!(orNull instanceof String) || (str = (String) orNull) == null) {
                    return null;
                }
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 2);
                if (orNull2 instanceof String) {
                    str2 = (String) orNull2;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual("lynx", str2)) {
                    return C807920Vfv.LIZ.LIZ(str, "");
                }
                if (!LoaderUtils.INSTANCE.isNotNullOrEmpty(str2)) {
                    str2 = AppMethodModule.this.REPO_NAME;
                }
                Keva repo = Keva.getRepo(str2);
                Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                if (orNull3 instanceof Long) {
                    return Long.valueOf(repo.getLong(str, ((Number) orNull3).longValue()));
                }
                if (orNull3 instanceof Integer) {
                    return Integer.valueOf(repo.getInt(str, ((Number) orNull3).intValue()));
                }
                if (orNull3 instanceof Boolean) {
                    return Boolean.valueOf(repo.getBoolean(str, ((Boolean) orNull3).booleanValue()));
                }
                if (orNull3 instanceof Double) {
                    return Double.valueOf(repo.getDouble(str, ((Number) orNull3).doubleValue()));
                }
                if (orNull3 instanceof Float) {
                    return Float.valueOf(repo.getFloat(str, ((Number) orNull3).floatValue()));
                }
                if (orNull3 instanceof String) {
                    str3 = (String) orNull3;
                }
                return repo.getString(str, str3);
            }
        });
        registerMethod("getTextWidth", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.12
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                String str;
                Number number;
                boolean z;
                Integer numValueOf = null;
                if (list == null) {
                    return null;
                }
                boolean z2 = false;
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                if (orNull instanceof String) {
                    str = (String) orNull;
                } else {
                    str = null;
                }
                if (str == null) {
                    return null;
                }
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                if (orNull2 instanceof Number) {
                    number = (Number) orNull2;
                } else {
                    number = null;
                }
                if (number != null) {
                    double dDoubleValue = number.doubleValue();
                    Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        return null;
                    }
                    try {
                        if (str.length() > 0) {
                            z2 = true;
                        }
                        if (z2 && dDoubleValue > 0.0d) {
                            Paint paint = new Paint();
                            paint.setTextSize(UIUtils.sp2px(currentActivity, (float) dDoubleValue) + 0.5f);
                            numValueOf = Integer.valueOf(UIUtils.px2dip(currentActivity, paint.measureText(str)));
                            return numValueOf;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.tem1.im.AppMethodModule$loadModule$12", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return numValueOf;
            }
        });
        registerMethod("splitText", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.13
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                String str;
                Number number;
                Number number2;
                String strSubstring;
                float fMeasureText;
                if (list == null) {
                    return null;
                }
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                if (!(orNull instanceof String) || (str = (String) orNull) == null) {
                    return null;
                }
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                if ((orNull2 instanceof Number) && (number = (Number) orNull2) != null) {
                    float fFloatValue = number.floatValue();
                    Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(list, 2);
                    if ((orNull3 instanceof Number) && (number2 = (Number) orNull3) != null) {
                        float fFloatValue2 = number2.floatValue();
                        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity == null) {
                            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        float fDip2Px = UIUtils.dip2Px(currentActivity, fFloatValue);
                        float fSp2px = UIUtils.sp2px(currentActivity, fFloatValue2) + 0.5f;
                        Paint paint = new Paint();
                        paint.setTextSize(fSp2px);
                        int length = str.length() - 1;
                        int i = 0;
                        while (length - i > 1) {
                            int i2 = (i + length) / 2;
                            String strSubstring2 = str.substring(0, i2 + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            float fMeasureText2 = paint.measureText(strSubstring2);
                            if (fMeasureText2 == fDip2Px) {
                                return strSubstring2;
                            }
                            if (fMeasureText2 < fDip2Px) {
                                i = i2;
                            } else {
                                length = i2;
                            }
                        }
                        String strSubstring3 = str.substring(0, i + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        float fMeasureText3 = paint.measureText(strSubstring3);
                        if (i != length) {
                            strSubstring = str.substring(0, length + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            fMeasureText = paint.measureText(strSubstring);
                        } else {
                            strSubstring = strSubstring3;
                            fMeasureText = fMeasureText3;
                        }
                        if (fMeasureText <= fDip2Px) {
                            return strSubstring;
                        }
                        if (fMeasureText3 > fDip2Px) {
                            return "";
                        }
                        return strSubstring3;
                    }
                }
                return null;
            }
        });
        registerMethod("showActionSheet", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.14
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new ShowActionSheetBridge().LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("vibrate", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.15
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0p3p
                    /* JADX WARN: Removed duplicated region for block: B:55:0x0091 A[Catch: Exception -> 0x00a1, TryCatch #0 {Exception -> 0x00a1, blocks: (B:6:0x0007, B:7:0x000b, B:9:0x000f, B:14:0x0018, B:15:0x001e, B:17:0x0022, B:26:0x0036, B:28:0x003a, B:33:0x0044, B:34:0x0048, B:40:0x005b, B:48:0x0076, B:50:0x007a, B:52:0x007e, B:53:0x0084, B:55:0x0091, B:56:0x0098, B:58:0x009b, B:43:0x0066, B:46:0x0071, B:25:0x0030), top: B:63:0x0007 }] */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x009b A[Catch: Exception -> 0x00a1, TryCatch #0 {Exception -> 0x00a1, blocks: (B:6:0x0007, B:7:0x000b, B:9:0x000f, B:14:0x0018, B:15:0x001e, B:17:0x0022, B:26:0x0036, B:28:0x003a, B:33:0x0044, B:34:0x0048, B:40:0x005b, B:48:0x0076, B:50:0x007a, B:52:0x007e, B:53:0x0084, B:55:0x0091, B:56:0x0098, B:58:0x009b, B:43:0x0066, B:46:0x0071, B:25:0x0030), top: B:63:0x0007 }] */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
                    @Override // X.AbstractC812540VnN
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LIZ(java.util.List<?> r8) {
                        /*
                            r7 = this;
                            r5 = 0
                            if (r8 == 0) goto L5
                            r0 = 0
                            goto L7
                        L5:
                            r1 = r5
                            goto Lb
                        L7:
                            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r8, r0)     // Catch: java.lang.Exception -> La1
                        Lb:
                            boolean r0 = r1 instanceof java.util.Map     // Catch: java.lang.Exception -> La1
                            if (r0 == 0) goto L12
                            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> La1
                            goto L13
                        L12:
                            r1 = r5
                        L13:
                            if (r1 == 0) goto L16
                            goto L18
                        L16:
                            r6 = r5
                            goto L1e
                        L18:
                            java.lang.String r0 = "style"
                            java.lang.Object r6 = r1.get(r0)     // Catch: java.lang.Exception -> La1
                        L1e:
                            boolean r0 = r6 instanceof java.lang.String     // Catch: java.lang.Exception -> La1
                            if (r0 == 0) goto L25
                            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> La1
                            goto L26
                        L25:
                            r6 = r5
                        L26:
                            java.lang.String r4 = "medium"
                            if (r6 != 0) goto L2b
                            r6 = r4
                        L2b:
                            if (r1 == 0) goto L2e
                            goto L30
                        L2e:
                            r1 = r5
                            goto L36
                        L30:
                            java.lang.String r0 = "duration"
                            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> La1
                        L36:
                            boolean r0 = r1 instanceof java.lang.Long     // Catch: java.lang.Exception -> La1
                            if (r0 == 0) goto L3d
                            java.lang.Long r1 = (java.lang.Long) r1     // Catch: java.lang.Exception -> La1
                            goto L3e
                        L3d:
                            r1 = r5
                        L3e:
                            if (r1 == 0) goto L41
                            goto L44
                        L41:
                            r2 = 300(0x12c, double:1.48E-321)
                            goto L48
                        L44:
                            long r2 = r1.longValue()     // Catch: java.lang.Exception -> La1
                        L48:
                            int r1 = r6.hashCode()     // Catch: java.lang.Exception -> La1
                            r0 = -1078030475(0xffffffffbfbe8f75, float:-1.488753)
                            if (r1 == r0) goto L71
                            r0 = 99152071(0x5e8f0c7, float:2.1905623E-35)
                            if (r1 == r0) goto L66
                            r0 = 102970646(0x6233516, float:3.0695894E-35)
                            if (r1 != r0) goto L74
                            java.lang.String r0 = "light"
                            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> La1
                            if (r0 == 0) goto L74
                            r6 = 50
                            goto L76
                        L66:
                            java.lang.String r0 = "heavy"
                            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> La1
                            if (r0 == 0) goto L74
                            r6 = 255(0xff, float:3.57E-43)
                            goto L76
                        L71:
                            r6.equals(r4)     // Catch: java.lang.Exception -> La1
                        L74:
                            r6 = 125(0x7d, float:1.75E-43)
                        L76:
                            X.0ybg r0 = r7.LIZ     // Catch: java.lang.Exception -> La1
                            if (r0 == 0) goto L9f
                            android.content.Context r1 = r0.LIZLLL     // Catch: java.lang.Exception -> La1
                            if (r1 == 0) goto L9f
                            java.lang.String r0 = "vibrator"
                            java.lang.Object r4 = r1.getSystemService(r0)     // Catch: java.lang.Exception -> La1
                        L84:
                            java.lang.String r0 = "null cannot be cast to non-null type android.os.Vibrator"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)     // Catch: java.lang.Exception -> La1
                            android.os.Vibrator r4 = (android.os.Vibrator) r4     // Catch: java.lang.Exception -> La1
                            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> La1
                            r0 = 26
                            if (r1 < r0) goto L9b
                            android.os.VibrationEffect r0 = android.os.VibrationEffect.createOneShot(r2, r6)     // Catch: java.lang.Exception -> La1
                            r4.vibrate(r0, r5)     // Catch: java.lang.Exception -> La1
                        L98:
                            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> La1
                            return r0
                        L9b:
                            r4.vibrate(r2)     // Catch: java.lang.Exception -> La1
                            goto L98
                        L9f:
                            r4 = r5
                            goto L84
                        La1:
                            r4 = move-exception
                            java.lang.String r3 = "c.b.ie.u.aw.tem1.im.br.vib2"
                            java.lang.String r2 = "h"
                            java.lang.String r1 = "java/lang/Exception"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                            X.C814310VqE.LIZ(r4)
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1501260p3p.LIZ(java.util.List):java.lang.Object");
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("getUserInfo", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.16
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0Kqv
                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) throws NumberFormatException {
                        long j;
                        String str;
                        String nickname;
                        String bindPhone;
                        String curSecUserId;
                        String uniqueId;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        User curUser = AccountProxyService.userService().getCurUser();
                        boolean z = false;
                        String str2 = "";
                        if (curUser != null && AccountProxyService.userService().isLogin()) {
                            j = Long.parseLong(AccountProxyService.userService().getCurUserId());
                            nickname = curUser.getNickname();
                            if (nickname == null) {
                                nickname = "";
                            }
                            if (!TextUtils.isEmpty(curUser.getUniqueId()) ? (uniqueId = curUser.getUniqueId()) == null : (uniqueId = curUser.getShortId()) == null) {
                                uniqueId = "";
                            }
                            bindPhone = curUser.getBindPhone();
                            if (bindPhone == null) {
                                bindPhone = "";
                            }
                            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                            if (iAccountUserServiceUserService == null || (curSecUserId = iAccountUserServiceUserService.getCurSecUserId()) == null) {
                                curSecUserId = "";
                            }
                            UrlModel avatarMedium = curUser.getAvatarMedium();
                            if (avatarMedium != null && avatarMedium.getUrlList() != null) {
                                Intrinsics.checkNotNull(avatarMedium.getUrlList());
                                if (!r0.isEmpty()) {
                                    List<String> urlList = avatarMedium.getUrlList();
                                    Intrinsics.checkNotNull(urlList);
                                    linkedHashMap2.put("avatarURL", urlList.get(0));
                                }
                            }
                            String shortId = curUser.getShortId();
                            if (shortId != null) {
                                str2 = shortId;
                            }
                            str = str2;
                            str2 = uniqueId;
                            z = true;
                        } else {
                            j = -1;
                            str = "";
                            nickname = "";
                            bindPhone = "";
                            curSecUserId = "";
                        }
                        linkedHashMap.put("hasLoggedIn", Boolean.valueOf(z));
                        linkedHashMap.put("isLogin", Boolean.valueOf(z));
                        linkedHashMap2.put("userID", String.valueOf(j));
                        linkedHashMap2.put("uniqueID", str2);
                        linkedHashMap2.put("nickname", nickname);
                        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
                        linkedHashMap2.put("hasBoundPhone", Boolean.valueOf(loaderUtils.isNotNullOrEmpty(bindPhone)));
                        linkedHashMap2.put("isBoundPhone", Boolean.valueOf(loaderUtils.isNotNullOrEmpty(bindPhone)));
                        linkedHashMap2.put("secUserID", curSecUserId);
                        linkedHashMap2.put("shortID", str);
                        linkedHashMap.put("userInfo", linkedHashMap2);
                        return linkedHashMap;
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("copy", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.17
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0VqD
                    public static final TokenCert LIZIZ = TokenCert.Companion.with("bpea-poi_tempo_bridge_copy");

                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        Object orNull;
                        Map map;
                        Object obj;
                        boolean z;
                        Context context;
                        boolean z2 = false;
                        String str = null;
                        if (list2 != null) {
                            orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                        } else {
                            orNull = null;
                        }
                        if (orNull instanceof Map) {
                            map = (Map) orNull;
                        } else {
                            map = null;
                        }
                        if (map != null) {
                            obj = map.get(MiPushMessage.KEY_CONTENT);
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            str = (String) obj;
                        }
                        if (str != null && str.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            return Boolean.FALSE;
                        }
                        try {
                            C1868210ybg c1868210ybg = this.LIZ;
                            if (c1868210ybg != null && (context = c1868210ybg.LIZLLL) != null) {
                                ClipData clipDataNewPlainText = ClipData.newPlainText(str, str);
                                Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
                                ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                                TokenCert tokenCert = LIZIZ;
                                TMClipboardSuiteAbWrapper.setPrimaryClip(clipboardManager, tokenCert, clipDataNewPlainText);
                                ClipboardManager clipboardManager2 = (ClipboardManager) context.getSystemService("clipboard");
                                if (clipboardManager2 != null && ClipboardEntry.Companion.hasPrimaryClip(clipboardManager2, tokenCert)) {
                                    z2 = true;
                                }
                                if (!z2) {
                                    return Boolean.FALSE;
                                }
                                return Boolean.TRUE;
                            }
                            return Boolean.FALSE;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.tem1.im.br.cop8", "h", "java/lang/Exception", ProfileManager.VERSION);
                            C814310VqE.LIZ(e);
                            return Boolean.FALSE;
                        }
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("login", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.18
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new LoginBridge().LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("broadcast", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.19
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0Kr0
                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        Object orNull;
                        Map map;
                        ITempoProxy iTempoProxyLIZIZ;
                        Object objCreateFailure = null;
                        Context context = null;
                        if (list2 == null) {
                            orNull = null;
                        } else {
                            try {
                                orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.tem1.im.br.bro26", "h", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                        }
                        if (orNull instanceof Map) {
                            map = (Map) orNull;
                        } else {
                            map = null;
                        }
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITempoProxy.class, false);
                        if (serviceFromMap != null) {
                            iTempoProxyLIZIZ = (ITempoProxy) serviceFromMap;
                        } else {
                            iTempoProxyLIZIZ = TempoProxyImpl.LIZIZ();
                        }
                        if (iTempoProxyLIZIZ != null) {
                            JSONObject jSONObject = new JSONObject(map);
                            C1868210ybg c1868210ybg = this.LIZ;
                            if (c1868210ybg != null) {
                                context = c1868210ybg.LIZLLL;
                            }
                            iTempoProxyLIZIZ.LIZ(context, jSONObject);
                            objCreateFailure = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            C814310VqE.LIZ(thM1869exceptionOrNullimpl);
                            return Boolean.FALSE;
                        }
                        return Boolean.TRUE;
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("wakeUpDitoView", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.20
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0zaS
                    public static BaseDitoView LIZLLL(View view) {
                        View view2 = null;
                        if (view == null) {
                            return null;
                        }
                        if (view instanceof BaseDitoView) {
                            return (BaseDitoView) view;
                        }
                        Object parent = view.getParent();
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                        return LIZLLL(view2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0033  */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
                    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
                    @Override // X.AbstractC812540VnN
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LIZ(java.util.List<?> r6) {
                        /*
                            r5 = this;
                            X.0ybg r0 = r5.LIZ
                            r4 = 0
                            if (r0 == 0) goto L10
                            android.view.View r0 = r0.LIZIZ
                        L7:
                            com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView r3 = LIZLLL(r0)
                            if (r3 != 0) goto L12
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            return r0
                        L10:
                            r0 = r4
                            goto L7
                        L12:
                            if (r6 == 0) goto L52
                            r0 = 0
                            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r6, r0)
                        L19:
                            boolean r0 = r1 instanceof java.util.Map
                            if (r0 == 0) goto L4f
                            java.util.Map r1 = (java.util.Map) r1
                            if (r1 == 0) goto L50
                            java.lang.String r0 = "nodeTag"
                            java.lang.Object r2 = r1.get(r0)
                        L27:
                            boolean r0 = r2 instanceof java.lang.String
                            if (r0 == 0) goto L2f
                            java.lang.String r2 = (java.lang.String) r2
                            if (r2 != 0) goto L31
                        L2f:
                            java.lang.String r2 = ""
                        L31:
                            if (r1 == 0) goto L4d
                            java.lang.String r0 = "extraData"
                            java.lang.Object r1 = r1.get(r0)
                        L39:
                            boolean r0 = r1 instanceof java.util.Map
                            if (r0 == 0) goto L3e
                            r4 = r1
                        L3e:
                            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r3.getDitoViewModel()
                            X.0zaT r0 = r0.LJJ(r4, r2)
                            boolean r0 = r0.LIZ
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                            return r0
                        L4d:
                            r1 = r4
                            goto L39
                        L4f:
                            r1 = r4
                        L50:
                            r2 = r4
                            goto L27
                        L52:
                            r1 = r4
                            goto L19
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1905890zaS.LIZ(java.util.List):java.lang.Object");
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("fetch", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.21
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0pC3
                    public static JsMsg LIZLLL(JSONObject params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        JsMsg jsMsg = new JsMsg();
                        jsMsg.params = params;
                        JSONObject jSONObjectOptJSONObject = params.optJSONObject("jsMsg");
                        if (jSONObjectOptJSONObject != null) {
                            jsMsg.type = jSONObjectOptJSONObject.optString("type");
                            jsMsg.func = jSONObjectOptJSONObject.optString("func");
                            jsMsg.callback_id = jSONObjectOptJSONObject.optString("callback_id");
                            jsMsg.version = jSONObjectOptJSONObject.optInt("version");
                            jsMsg.needCallback = jSONObjectOptJSONObject.optBoolean("needCallback");
                            jsMsg.permissionGroup = jSONObjectOptJSONObject.optString("permissionGroup");
                        }
                        return jsMsg;
                    }

                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        Object orNull;
                        Map mapEmptyMap;
                        Object orNull2;
                        final FunctionToken functionToken;
                        try {
                            if (list2 != null) {
                                orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                            } else {
                                orNull = null;
                            }
                            if (orNull instanceof Map) {
                                mapEmptyMap = (Map) orNull;
                            } else {
                                mapEmptyMap = null;
                            }
                            if (mapEmptyMap == null) {
                                mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            JSONObject jSONObject = new JSONObject(mapEmptyMap);
                            if (list2 == null) {
                                orNull2 = null;
                            } else {
                                orNull2 = CollectionsKt___CollectionsKt.getOrNull(list2, 1);
                            }
                            if (orNull2 instanceof FunctionToken) {
                                functionToken = (FunctionToken) orNull2;
                            } else {
                                functionToken = null;
                            }
                            C1507710pEE.LIZIZ(LIZLLL(jSONObject), null, null, new InterfaceC1506450pCC() { // from class: X.0pC7
                                @Override // X.InterfaceC1506450pCC
                                public final void LIZ(JSONObject jSONObject2) throws JSONException {
                                    if (jSONObject2.has("response")) {
                                        jSONObject2.put("raw", jSONObject2.optJSONObject("response"));
                                    }
                                    FunctionToken functionToken2 = functionToken;
                                    if (functionToken2 != null) {
                                        C1506360pC3 c1506360pC3 = this;
                                        Intrinsics.checkNotNull(jSONObject2);
                                        c1506360pC3.LIZIZ(functionToken2, C601202Fz.LIZLLL(jSONObject2));
                                    }
                                }
                            }, null).execute();
                            return Boolean.TRUE;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.tem1.im.br.fet16", "h", "java/lang/Exception", ProfileManager.VERSION);
                            C814310VqE.LIZ(e);
                            return Boolean.FALSE;
                        }
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("openBrowser", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.22
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0qKC
                    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
                    @Override // X.AbstractC812540VnN
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LIZ(java.util.List<?> r16) {
                        /*
                            r15 = this;
                            java.lang.String r12 = "open_url_app"
                            java.lang.String r7 = "1"
                            java.lang.String r6 = "java/lang/Exception"
                            java.lang.String r5 = "h"
                            java.lang.String r4 = "c.b.ie.u.aw.tem1.im.br.ope57"
                            X.0ybg r0 = r15.LIZ     // Catch: java.lang.Exception -> Lc1
                            r14 = 0
                            if (r0 == 0) goto L12
                            android.content.Context r10 = r0.LIZLLL     // Catch: java.lang.Exception -> Lc1
                            goto L13
                        L12:
                            r10 = r14
                        L13:
                            r8 = 0
                            r2 = r16
                            if (r2 == 0) goto L19
                            goto L1b
                        L19:
                            r1 = r14
                            goto L1f
                        L1b:
                            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r2, r8)     // Catch: java.lang.Exception -> Lc1
                        L1f:
                            boolean r0 = r1 instanceof java.util.Map     // Catch: java.lang.Exception -> Lc1
                            if (r0 == 0) goto L26
                            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> Lc1
                            goto L27
                        L26:
                            r1 = r14
                        L27:
                            if (r1 != 0) goto L2c
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> Lc1
                            return r0
                        L2c:
                            r9 = 1
                            if (r2 == 0) goto L30
                            goto L32
                        L30:
                            r3 = r14
                            goto L36
                        L32:
                            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r2, r9)     // Catch: java.lang.Exception -> Lc1
                        L36:
                            boolean r0 = r3 instanceof com.bytedance.ies.ugc.aweme.script.core.FunctionToken     // Catch: java.lang.Exception -> Lc1
                            if (r0 == 0) goto L4e
                            com.bytedance.ies.ugc.aweme.script.core.FunctionToken r3 = (com.bytedance.ies.ugc.aweme.script.core.FunctionToken) r3     // Catch: java.lang.Exception -> Lc1
                        L3c:
                            org.json.JSONObject r11 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lc1
                            r11.<init>(r1)     // Catch: java.lang.Exception -> Lc1
                            java.lang.String r0 = "url"
                            java.lang.String r2 = r11.optString(r0)     // Catch: java.lang.Exception -> Lc1
                            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> Lc1
                            if (r0 != 0) goto Lae
                            goto L50
                        L4e:
                            r3 = r14
                            goto L3c
                        L50:
                            if (r2 == 0) goto L5c
                            java.lang.String r13 = r2.toLowerCase()     // Catch: java.lang.Exception -> Lc1
                            java.lang.String r0 = "toLowerCase(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r0)     // Catch: java.lang.Exception -> Lc1
                            goto L5e
                        L5c:
                            java.lang.String r13 = ""
                        L5e:
                            java.lang.String r0 = "http://"
                            r1 = 2
                            boolean r0 = kotlin.text.StringsKt.startsWith$default(r13, r0, r8, r1, r14)     // Catch: java.lang.Exception -> Lc1
                            if (r0 != 0) goto Laa
                            java.lang.String r0 = "https://"
                            boolean r0 = kotlin.text.StringsKt.startsWith$default(r13, r0, r8, r1, r14)     // Catch: java.lang.Exception -> Lc1
                            if (r0 != 0) goto Laa
                            if (r10 == 0) goto Lae
                            X.0qKg r1 = new X.0qKg     // Catch: java.lang.Exception -> Lc1
                            r1.<init>()     // Catch: java.lang.Exception -> Lc1
                            r1.LIZJ = r2     // Catch: java.lang.Exception -> Lc1
                            org.json.JSONObject r13 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lc1
                            java.lang.String r0 = "open_url"
                            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)     // Catch: java.lang.Exception -> Lc1
                            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)     // Catch: java.lang.Exception -> Lc1
                            r13.<init>(r0)     // Catch: java.lang.Exception -> Lc1
                            r1.LJI = r13     // Catch: java.lang.Exception -> Lc1
                            java.lang.String r0 = "draw_ad"
                            r1.LJ = r0     // Catch: java.lang.Exception -> Lc1
                            boolean r0 = r11.has(r12)     // Catch: java.lang.Exception -> L9a
                            if (r0 == 0) goto La1
                            org.json.JSONObject r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r11, r12)     // Catch: java.lang.Exception -> L9a
                            r1.LJIIIZ = r0     // Catch: java.lang.Exception -> L9a
                            goto La1
                        L9a:
                            r0 = move-exception
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Exception -> Lc1
                            X.C814310VqE.LIZ(r0)     // Catch: java.lang.Exception -> Lc1
                        La1:
                            com.ss.android.ugc.aweme.main.service.ICommerceService r0 = com.ss.android.ugc.aweme.app.services.CommerceService.LJIILLIIL()     // Catch: java.lang.Exception -> Lc1
                            boolean r0 = r0.LJ(r10, r2, r1)     // Catch: java.lang.Exception -> Lc1
                            goto Lb1
                        Laa:
                            LIZLLL(r10, r11)     // Catch: java.lang.Exception -> Lc1
                            goto Lb0
                        Lae:
                            r0 = 0
                            goto Lb1
                        Lb0:
                            r0 = 1
                        Lb1:
                            if (r3 == 0) goto Lbe
                            java.lang.Object[] r1 = new java.lang.Object[r9]     // Catch: java.lang.Exception -> Lc1
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> Lc1
                            r1[r8] = r0     // Catch: java.lang.Exception -> Lc1
                            r15.LIZIZ(r3, r1)     // Catch: java.lang.Exception -> Lc1
                        Lbe:
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> Lc1
                            return r0
                        Lc1:
                            r0 = move-exception
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                            X.C814310VqE.LIZ(r0)
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1549850qKC.LIZ(java.util.List):java.lang.Object");
                    }

                    public static void LIZLLL(Context context, JSONObject jSONObject) throws JSONException {
                        String string = JSONObjectProtectorUtils.getString(jSONObject, "url");
                        if (context != null && jSONObject.optBoolean("use_external_browser", false)) {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string));
                            intent.addFlags(268435456);
                            intent.addCategory("android.intent.category.BROWSABLE");
                            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                            if (resolveInfoResolveActivity != null) {
                                ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                                intent.setClassName(activityInfo.packageName, activityInfo.name);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                                return;
                            }
                        }
                        jSONObject.put("type", "webview");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("url", string);
                        jSONObject.put("args", jSONObject2);
                        C815780Vsb.LIZIZ(context, jSONObject);
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("launchChat", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.23
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new C116C().LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("checkLsImPluginStatus", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.24
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0p3n
                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        boolean z = false;
                        ILifeServiceImService realServiceSync = LifeServiceImProxy.INSTANCE.getRealServiceSync(false);
                        C1002310c54.LIZJ("im_jsb_monitor", MapsKt__MapsKt.mapOf(TuplesKt.to("jsb_name", "checkLsImPluginStatus_tempo"), TuplesKt.to("params", null), TuplesKt.to("error_code", String.valueOf(0)), TuplesKt.to("error", null), TuplesKt.to("ext", null), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis))));
                        if (realServiceSync != null) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("sendLog", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.25
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0qKi
                    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
                    /* JADX WARN: Removed duplicated region for block: B:61:0x010d  */
                    /* JADX WARN: Removed duplicated region for block: B:64:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // X.AbstractC812540VnN
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LIZ(java.util.List<?> r19) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 271
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1550170qKi.LIZ(java.util.List):java.lang.Object");
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("setStorageItem", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.26
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0Kqx
                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        Context context;
                        Map mapEmptyMap;
                        boolean storageItem;
                        C1868210ybg c1868210ybg = this.LIZ;
                        Object orNull = null;
                        if (c1868210ybg != null) {
                            context = c1868210ybg.LIZLLL;
                        } else {
                            context = null;
                        }
                        boolean z = false;
                        if (list2 != null) {
                            orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                        }
                        if (!(orNull instanceof Map) || (mapEmptyMap = (Map) orNull) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        JSONObject jSONObject = new JSONObject(mapEmptyMap);
                        String strOptString = jSONObject.optString("key");
                        String strOptString2 = jSONObject.optString("biz");
                        Object objOpt = jSONObject.opt("data");
                        if (context == null) {
                            return Boolean.FALSE;
                        }
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() == 0) {
                            return Boolean.FALSE;
                        }
                        INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(context);
                        if (strOptString2 != null && strOptString2.length() != 0 && (iNativeStorageProviderNativeStorage instanceof InterfaceC525700Kcn)) {
                            Intrinsics.checkNotNull(strOptString2);
                            storageItem = ((InterfaceC525700Kcn) iNativeStorageProviderNativeStorage).LIZIZ(strOptString2, strOptString, objOpt, "", "");
                        } else {
                            storageItem = iNativeStorageProviderNativeStorage.setStorageItem(strOptString, objOpt, null, "", "");
                        }
                        if ((strOptString2 == null || strOptString2.length() == 0) && (objOpt instanceof String)) {
                            IHostExternalStorageDepend iHostExternalStorageDependLIZIZ = C0KVJ.LIZIZ();
                            if ((iHostExternalStorageDependLIZIZ != null && iHostExternalStorageDependLIZIZ.setStorageValue(strOptString, objOpt)) || storageItem) {
                                z = true;
                            }
                            storageItem = z;
                        }
                        return Boolean.valueOf(storageItem);
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("getStorageItem", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.27
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0Kqy
                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        Context context;
                        Object orNull;
                        Map mapEmptyMap;
                        boolean z;
                        C1868210ybg c1868210ybg = this.LIZ;
                        if (c1868210ybg == null || (context = c1868210ybg.LIZLLL) == null) {
                            return null;
                        }
                        if (list2 != null) {
                            orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                        } else {
                            orNull = null;
                        }
                        if (!(orNull instanceof Map) || (mapEmptyMap = (Map) orNull) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        JSONObject jSONObject = new JSONObject(mapEmptyMap);
                        String strOptString = jSONObject.optString("key");
                        String strOptString2 = jSONObject.optString("biz");
                        if (strOptString == null || strOptString.length() == 0) {
                            return null;
                        }
                        if (strOptString2 != null && strOptString2.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            Intrinsics.checkNotNull(strOptString2);
                            INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(context);
                            if (strOptString2 != null && strOptString2.length() != 0 && (iNativeStorageProviderNativeStorage instanceof InterfaceC525700Kcn)) {
                                Intrinsics.checkNotNull(strOptString2);
                                return ((InterfaceC525700Kcn) iNativeStorageProviderNativeStorage).LIZ(strOptString2, strOptString, "", "");
                            }
                            return iNativeStorageProviderNativeStorage.getStorageItem(strOptString, "", "");
                        }
                        Object storageItem = NativeProviderFactory.providerNativeStorage(context).getStorageItem(strOptString, "", "");
                        if (storageItem == null) {
                            IHostExternalStorageDepend iHostExternalStorageDependLIZIZ = C0KVJ.LIZIZ();
                            if (iHostExternalStorageDependLIZIZ == null) {
                                return null;
                            }
                            return iHostExternalStorageDependLIZIZ.readStorageValue(strOptString);
                        }
                        return storageItem;
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("setSessionInfo", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.28
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.03g9
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
                    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
                    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
                    @Override // X.AbstractC812540VnN
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LIZ(java.util.List<?> r7) {
                        /*
                            r6 = this;
                            r0 = 0
                            r2 = 0
                            if (r7 == 0) goto L6f
                            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r7, r0)
                        L8:
                            boolean r0 = r1 instanceof java.util.Map
                            if (r0 == 0) goto L6c
                            java.util.Map r1 = (java.util.Map) r1
                            if (r1 == 0) goto L6d
                            java.lang.String r0 = "identifier"
                            java.lang.Object r5 = r1.get(r0)
                        L16:
                            boolean r0 = r5 instanceof java.lang.String
                            if (r0 == 0) goto L6a
                            java.lang.String r5 = (java.lang.String) r5
                        L1c:
                            if (r1 == 0) goto L68
                            java.lang.String r0 = "info"
                            java.lang.Object r1 = r1.get(r0)
                        L24:
                            boolean r0 = r1 instanceof java.util.Map
                            if (r0 == 0) goto L2b
                            r2 = r1
                            java.util.Map r2 = (java.util.Map) r2
                        L2b:
                            if (r5 == 0) goto L81
                            int r0 = r5.length()
                            if (r0 == 0) goto L81
                            if (r2 == 0) goto L7e
                            java.util.HashMap r4 = new java.util.HashMap
                            r4.<init>()
                            java.util.Set r0 = r2.entrySet()
                            java.util.Iterator r3 = r0.iterator()
                        L42:
                            boolean r0 = r3.hasNext()
                            if (r0 == 0) goto L71
                            java.lang.Object r2 = r3.next()
                            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                            java.lang.Object r1 = r2.getKey()
                            boolean r0 = r1 instanceof java.lang.String
                            if (r0 == 0) goto L42
                            java.lang.Object r0 = r2.getValue()
                            if (r0 == 0) goto L62
                            java.lang.String r0 = r0.toString()
                            if (r0 != 0) goto L64
                        L62:
                            java.lang.String r0 = ""
                        L64:
                            r4.put(r1, r0)
                            goto L42
                        L68:
                            r1 = r2
                            goto L24
                        L6a:
                            r5 = r2
                            goto L1c
                        L6c:
                            r1 = r2
                        L6d:
                            r5 = r2
                            goto L16
                        L6f:
                            r1 = r2
                            goto L8
                        L71:
                            com.ss.android.ugc.aweme.poi.service.IPoiService r0 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
                            boolean r0 = r0.LJJIIZI(r5, r4)
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                            return r0
                        L7e:
                            java.lang.Boolean r0 = java.lang.Boolean.TRUE
                            return r0
                        L81:
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C946203g9.LIZ(java.util.List):java.lang.Object");
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("publishEvent", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.29
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0Kqz
                    public static double LIZLLL(Number origin) {
                        Intrinsics.checkNotNullParameter(origin, "origin");
                        if (origin instanceof Double) {
                            return origin.doubleValue();
                        }
                        if (origin instanceof Integer) {
                            return origin.intValue();
                        }
                        if (origin instanceof Float) {
                            return origin.floatValue();
                        }
                        if (origin instanceof Long) {
                            return origin.longValue();
                        }
                        throw new IllegalArgumentException("Dynamic is not Double");
                    }

                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        Object orNull;
                        Map mapEmptyMap;
                        try {
                            boolean z = false;
                            if (list2 != null) {
                                orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                            } else {
                                orNull = null;
                            }
                            if (orNull instanceof Map) {
                                mapEmptyMap = (Map) orNull;
                            } else {
                                mapEmptyMap = null;
                            }
                            if (mapEmptyMap == null) {
                                mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            JSONObject jSONObject = new JSONObject(mapEmptyMap);
                            String strOptString = jSONObject.optString("eventName");
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
                            Map mapLIZLLL = C601202Fz.LIZLLL(jSONObjectOptJSONObject);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator it = mapLIZLLL.entrySet().iterator();
                            while (true) {
                                boolean z2 = true;
                                if (!it.hasNext()) {
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                if (entry.getValue() == null) {
                                    z2 = false;
                                }
                                if (z2) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            boolean zOptBoolean = jSONObject.optBoolean("isBroadcast");
                            Object objOpt = jSONObject.opt("timestamp");
                            if (strOptString == null || strOptString.length() == 0) {
                                z = true;
                            }
                            if (z) {
                                return Boolean.FALSE;
                            }
                            if ((objOpt instanceof Number) || (objOpt instanceof Integer)) {
                                double dLIZLLL = LIZLLL((Number) objOpt);
                                Event event = new Event(strOptString, (long) dLIZLLL, null);
                                event.setMapParams(linkedHashMap);
                                event.setBroadcast(zOptBoolean);
                                EventCenter.enqueueEvent(event);
                                return Boolean.TRUE;
                            }
                            return Boolean.FALSE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.tem1.im.br.pub35", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                C814310VqE.LIZ(thM1869exceptionOrNullimpl);
                                return Boolean.FALSE;
                            }
                            throw new KotlinNothingValueException();
                        }
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("preloadMiniApp", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.30
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0Kqw
                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        Map mapEmptyMap;
                        Object orNull = null;
                        if (list2 != null) {
                            orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                        }
                        if (!(orNull instanceof Map) || (mapEmptyMap = (Map) orNull) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        return Boolean.valueOf(MiniAppPreloadUtils.preloadMiniAppForJsb(new JSONObject(mapEmptyMap)));
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("minigameShow", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.31
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0fGi
                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        Map mapEmptyMap;
                        Object orNull = null;
                        boolean z = false;
                        if (list2 != null) {
                            orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                        }
                        if (!(orNull instanceof Map) || (mapEmptyMap = (Map) orNull) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        String strOptString = new JSONObject(mapEmptyMap).optString("schema");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        if (!TextUtils.isEmpty(strOptString)) {
                            INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
                            if (iNearbyServiceLIZIZ != null) {
                                iNearbyServiceLIZIZ.LJJJ(strOptString);
                            }
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("bulletPrefetchV2", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.32
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.03gA
                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        Map mapEmptyMap;
                        Object orNull = null;
                        if (list2 != null) {
                            orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                        }
                        if (!(orNull instanceof Map) || (mapEmptyMap = (Map) orNull) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        final JSONObject jSONObject = new JSONObject(mapEmptyMap);
                        final String strOptString = jSONObject.optString("schema");
                        if (strOptString != null && strOptString.length() != 0) {
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0KYi
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    JSONObject jSONObject2 = jSONObject;
                                    String str = strOptString;
                                    try {
                                        String strOptString2 = jSONObject2.optString("bid");
                                        Uri uri = Uri.parse(str);
                                        if (strOptString2 != null) {
                                            PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
                                            Intrinsics.checkNotNull(uri);
                                            prefetchV2.prefetchBySchemaUri(uri, null, strOptString2);
                                        } else {
                                            PrefetchV2 prefetchV22 = PrefetchV2.INSTANCE;
                                            Intrinsics.checkNotNull(uri);
                                            prefetchV22.prefetchBySchemaUri(uri, null, "default_bid");
                                        }
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.tem1.im.br.BulletPrefetchV2Bridge$handle$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                            });
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("bulletPreload", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.33
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new BulletPreloadBridge().LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
        registerMethod("bulletPreloadResource", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule.loadModule.34
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                return new AbstractC812540VnN() { // from class: X.0fGh
                    @Override // X.AbstractC812540VnN
                    public final Object LIZ(List<?> list2) {
                        Object orNull;
                        Map mapEmptyMap;
                        Object orNull2;
                        boolean z;
                        boolean z2 = false;
                        FunctionToken functionToken = null;
                        if (list2 != null) {
                            orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                        } else {
                            orNull = null;
                        }
                        if (orNull instanceof Map) {
                            mapEmptyMap = (Map) orNull;
                        } else {
                            mapEmptyMap = null;
                        }
                        if (mapEmptyMap == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        JSONObject jSONObject = new JSONObject(mapEmptyMap);
                        if (list2 != null) {
                            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list2, 1);
                        } else {
                            orNull2 = null;
                        }
                        if (orNull2 instanceof FunctionToken) {
                            functionToken = (FunctionToken) orNull2;
                        }
                        try {
                            String strOptString = jSONObject.optString("bid");
                            if (strOptString != null && strOptString.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                strOptString = "default_bid";
                            }
                            String strOptString2 = jSONObject.optString("schema");
                            if (strOptString2 == null || strOptString2.length() == 0) {
                                z2 = true;
                            }
                            if (!z2) {
                                PreloadV2.LIZ.getClass();
                                PreloadV2.LJFF(strOptString2, strOptString);
                            } else {
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
                                if (jSONObjectOptJSONObject != null) {
                                    PreloadV2 preloadV2 = PreloadV2.LIZ;
                                    C1530230poY c1530230poY = new C1530230poY(jSONObjectOptJSONObject);
                                    preloadV2.getClass();
                                    PreloadV2.LJ(c1530230poY, strOptString);
                                }
                            }
                            if (functionToken != null) {
                                LIZLLL(functionToken, 1, "success");
                            }
                            return Boolean.TRUE;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.tem1.im.br.bul34", "h", "java/lang/Exception", ProfileManager.VERSION);
                            if (functionToken != null) {
                                LIZLLL(functionToken, -1, e.toString());
                            }
                            return Boolean.TRUE;
                        }
                    }

                    public final void LIZLLL(FunctionToken functionToken, int i, String str) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("code", Integer.valueOf(i));
                        linkedHashMap.put("msg", str);
                        LIZIZ(functionToken, linkedHashMap);
                    }
                }.LIZJ(AppMethodModule.this.hostInfo, list);
            }
        });
    }

    public AppMethodModule(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.gson = gson;
        this.REPO_NAME = "Tempo";
    }

    public final JSONObject sessionGet(String str) {
        if (str != null) {
            return PoiServiceImpl.LLJJJJLIIL().LIZJ(str);
        }
        return null;
    }

    public final Map<Object, Object> mergeSessionData(String str, Map<Object, ? extends Object> map) {
        Map mapLIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectSessionGet = sessionGet(str);
        if (jSONObjectSessionGet != null && (mapLIZLLL = C601202Fz.LIZLLL(jSONObjectSessionGet)) != null) {
            linkedHashMap.putAll(mapLIZLLL);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        return linkedHashMap;
    }

    public final Map<Object, Object> mergeBtmData(Map<Object, ? extends Object> map, Map<Object, ? extends Object> map2) {
        Object obj;
        View view;
        boolean zBooleanValue;
        Map map3;
        Object obj2;
        JData jData;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map == null) {
            return linkedHashMap;
        }
        if (map2 == null) {
            return map;
        }
        linkedHashMap.putAll(map);
        Object obj3 = map2.get("btm");
        Object obj4 = map2.get("btm_event_type");
        Object obj5 = map2.get("btm_enter_page");
        Object obj6 = map2.get("btm_add_chain");
        Object obj7 = map2.get("btm_chain_length");
        int iIntValue = 0;
        if (obj7 == null) {
            obj7 = 0;
        }
        if (obj3 != null && (obj3 instanceof String) && obj5 != null && (obj5 instanceof Boolean)) {
            C1015900cQz c1015900cQz = new C1015900cQz((String) obj3, (Boolean) obj5);
            C1868210ybg c1868210ybg = this.hostInfo;
            View view2 = null;
            if (c1868210ybg != null && (jData = c1868210ybg.LIZJ) != null) {
                obj = jData.get("__extraData");
            } else {
                obj = null;
            }
            if ((obj instanceof Map) && (map3 = (Map) obj) != null && (obj2 = map3.get("btm_page_id")) != null && (obj2 instanceof String)) {
                c1015900cQz.LIZIZ = (String) obj2;
            } else {
                C1868210ybg c1868210ybg2 = this.hostInfo;
                if (c1868210ybg2 != null && c1868210ybg2.LIZIZ != null) {
                    if (c1868210ybg2 != null) {
                        view = c1868210ybg2.LIZIZ;
                    } else {
                        view = null;
                    }
                    String strLJ = C1015870cQw.LJ(view);
                    if (strLJ != null) {
                        c1015900cQz.LIZIZ = strLJ;
                    } else {
                        C1868210ybg c1868210ybg3 = this.hostInfo;
                        if (c1868210ybg3 != null) {
                            view2 = c1868210ybg3.LIZIZ;
                        }
                        c1015900cQz.LIZIZ(view2);
                    }
                }
            }
            if (obj6 != null && (obj6 instanceof Boolean)) {
                zBooleanValue = ((Boolean) obj6).booleanValue();
            } else {
                zBooleanValue = false;
            }
            c1015900cQz.LIZJ.setAddBtmChain(zBooleanValue);
            if (obj7 instanceof Integer) {
                iIntValue = ((Number) obj7).intValue();
            }
            c1015900cQz.LIZJ.setBtmChainLength(iIntValue);
            JSONObject jSONObjectLIZ = c1015900cQz.LIZ();
            Iterator<String> itKeys = jSONObjectLIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObjectLIZ.optString(next));
            }
            linkedHashMap.put("life_event_type", obj4);
        }
        return linkedHashMap;
    }
}

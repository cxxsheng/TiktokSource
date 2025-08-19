package com.ss.android.ugc.aweme.live;

import X.AbstractC937130aNw;
import X.C04O2;
import X.C0ZVU;
import X.C936980aNh;
import X.C936990aNi;
import X.C937030aNm;
import X.C937060aNp;
import X.C937070aNq;
import X.InterfaceC289920BHv;
import X.InterfaceC925620a5N;
import X.InterfaceC925660a5R;
import X.InterfaceC936920aNb;
import android.content.Context;
import android.os.Build;
import android.util.LruCache;
import com.bytedance.apm.ApmAgent;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.gson.Gson;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveMiddleLayerInit {
    public static volatile boolean LIZIZ;
    public static final LiveMiddleLayerInit LIZ = new LiveMiddleLayerInit();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(902));

    @JvmStatic
    public static final void LIZ() {
        if (!LIZIZ) {
            synchronized (LiveMiddleLayerInit.class) {
                if (LIZIZ) {
                    return;
                }
                C937030aNm c937030aNm = new C937030aNm();
                c937030aNm.LIZ = new InterfaceC925620a5N() { // from class: X.0aN9
                    @Override // X.InterfaceC925620a5N
                    public final void LIZ(StackTraceElement[] traceElement) {
                        Intrinsics.checkNotNullParameter(traceElement, "traceElement");
                        ALogService.LJ(6, "ttlive_exception", traceElement);
                    }

                    @Override // X.InterfaceC925620a5N
                    public final void d(String tag, String str) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        C1EWD.LIZJ(3, tag, str);
                    }

                    @Override // X.InterfaceC925620a5N
                    public final void e(String tag, String str) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        C1EWD.LIZJ(6, tag, str);
                    }

                    @Override // X.InterfaceC925620a5N
                    public final void i(String tag, String str) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        C1EWD.LIZJ(4, tag, str);
                    }

                    @Override // X.InterfaceC925620a5N
                    public final void w(String tag, String str) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        C1EWD.LIZJ(5, tag, str);
                    }

                    @Override // X.InterfaceC925620a5N
                    public final void e(String tag, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        C1EWD.LIZ(tag, throwable);
                    }

                    @Override // X.InterfaceC925620a5N
                    public final void e(String tag, String str, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        C1EWD.LIZLLL(tag, str, throwable);
                    }
                };
                c937030aNm.LIZIZ = new C04O2() { // from class: X.0aNy
                    @Override // X.C04O2
                    public final boolean needDropEventBySampling(String eventName) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        return MobClickHelper.needDropEventBySampling(eventName);
                    }

                    @Override // X.C04O2
                    public final void logV3(String eventName, Map<String, String> map) {
                        String str;
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        if (map != null) {
                            map.put("live_os_version", String.valueOf(Build.VERSION.SDK_INT));
                            if (PadCommonServiceImpl.LIZJ().isPad()) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            map.put("is_android_pad", str);
                        }
                        if (Intrinsics.areEqual("livesdk_live_duration", eventName) && ((Boolean) C338801Db.LIZ.getValue()).booleanValue() && map != null && !map.containsKey("cwz_event_index")) {
                            map.put("cwz_event_index", String.valueOf(C937170aO0.LIZ()));
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, map, "com.bytedance.livesdk.impl.middlelayer.AppLogServiceImpl", "com.bytedance.livesdk.impl.middlelayer.AppLogServiceImpl", "logV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                        C19512111Fk.LIZIZ.recordLiveComponentAction(eventName, map);
                    }
                };
                c937030aNm.LIZLLL = new InterfaceC289920BHv() { // from class: X.0aNo
                    @Override // X.InterfaceC289920BHv
                    public final void isLocalTest() {
                    }

                    @Override // X.InterfaceC289920BHv
                    public final Context getContext() {
                        return AppContextManager.INSTANCE.getApplicationContext();
                    }
                };
                c937030aNm.LIZJ = new InterfaceC936920aNb() { // from class: X.0alh
                    @Override // X.InterfaceC936920aNb
                    public final void LIZ(float f) {
                        TerminalMonitor.monitorOnTimer("hotsoon_image_load", "load_time", f);
                    }

                    @Override // X.InterfaceC936920aNb
                    public final void ensureNotReachHere(Throwable th, String str) {
                        ExceptionMonitor.ensureNotReachHere(th, str);
                    }

                    @Override // X.InterfaceC936920aNb
                    public final void monitorCommonLog(String str, JSONObject jSONObject) {
                        TerminalMonitor.monitorCommonLog(str, jSONObject);
                    }

                    @Override // X.InterfaceC936920aNb
                    public final void monitorCommonLog(String str, String str2, JSONObject jSONObject) {
                        C1271630j5S.monitorCommonLog(str, str2, jSONObject);
                    }

                    @Override // X.InterfaceC936920aNb
                    public final void monitorStatusRate(String str, int i, JSONObject jSONObject) {
                        TerminalMonitor.monitorStatusRate(str, i, jSONObject);
                    }

                    @Override // X.InterfaceC936920aNb
                    public final void monitorEvent(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                        ApmAgent.monitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
                    }

                    @Override // X.InterfaceC936920aNb
                    public final void monitorStatusAndDuration(String serviceName, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                        TerminalMonitor.monitorStatusAndDuration(serviceName, i, jSONObject, jSONObject2);
                    }
                };
                InterfaceC925660a5R interfaceC925660a5R = new InterfaceC925660a5R() { // from class: X.0aNn
                    public final LruCache<String, IRetrofit> LIZ = new LruCache<>(10);

                    @Override // X.InterfaceC925660a5R
                    public final Object LIZ(Class cls, String baseUrl) {
                        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                        Intrinsics.checkNotNullParameter(cls, "cls");
                        IRetrofit iRetrofitCreate = this.LIZ.get(baseUrl);
                        if (iRetrofitCreate == null) {
                            iRetrofitCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(baseUrl);
                            this.LIZ.put(baseUrl, iRetrofitCreate);
                            Intrinsics.checkNotNull(iRetrofitCreate);
                        }
                        return iRetrofitCreate.create(cls);
                    }
                };
                C936990aNi c936990aNi = new C936990aNi(c937030aNm.LIZ, c937030aNm.LIZIZ, c937030aNm.LIZJ, new C0ZVU() { // from class: X.0Znd
                    @Override // X.C0ZVU
                    public final <T> T LIZ(C914630Zne<T> setting) {
                        Intrinsics.checkNotNullParameter(setting, "setting");
                        String str = setting.LIZ;
                        Type type = setting.LIZLLL;
                        T t2 = setting.LIZIZ;
                        boolean z = setting.LJ;
                        Gson gson = C937190aO2.LIZ;
                        return (T) C937180aO1.LJ(str, type, t2, z);
                    }
                }, interfaceC925660a5R, c937030aNm.LIZLLL, new AbstractC937130aNw() { // from class: X.0aNv
                });
                if (!C936980aNh.LIZLLL) {
                    C936980aNh.LIZJ = c936990aNi;
                    C936980aNh.LIZLLL = true;
                }
                AFLambdaS380S0000000_22 init = AFLambdaS380S0000000_22.get$arr$(212);
                Intrinsics.checkNotNullParameter(init, "init");
                C937060aNp c937060aNp = new C937060aNp();
                init.invoke(c937060aNp);
                C937070aNq.LIZ(c937060aNp);
                LIZIZ = true;
            }
        }
    }
}

package com.ss.android.ugc.aweme.experiment;

import X.C20469814wX;
import X.InterfaceC540501wu;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.applog.monitor.exception.ExceptionScene;
import com.bytedance.applog.monitor.exception.ExceptionType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.AppLogExceptionNotify;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AppLogExceptionNotify {
    public static final AppLogExceptionNotify INSTANCE = new AppLogExceptionNotify();
    public static final Lazy isLocalTest$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AppLogExceptionNotify.isLocalTest.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(AppContextManager.INSTANCE.getChannel(), "local_test"));
        }
    });
    public static final Lazy commonNotify$delegate = LazyKt__LazyJVMKt.lazy((AppLogExceptionNotify$commonNotify$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AppLogExceptionNotify$commonNotify$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = AppLogExceptionCommonNotify.LIZ;
            return Boolean.valueOf(((Boolean) AppLogExceptionCommonNotify.LIZ.getValue()).booleanValue());
        }
    });
    public static final Lazy internalNotify$delegate = LazyKt__LazyJVMKt.lazy((AppLogExceptionNotify$internalNotify$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AppLogExceptionNotify$internalNotify$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = AppLogExceptionInternalNotify.LIZ;
            return Boolean.valueOf(((Boolean) AppLogExceptionInternalNotify.LIZ.getValue()).booleanValue());
        }
    });

    public final boolean getCommonNotify() {
        return ((Boolean) commonNotify$delegate.getValue()).booleanValue();
    }

    public final boolean getInternalNotify() {
        return ((Boolean) internalNotify$delegate.getValue()).booleanValue();
    }

    public final boolean isLocalTest() {
        return ((Boolean) isLocalTest$delegate.getValue()).booleanValue();
    }

    public final void setExceptionHandler() {
        Lazy lazy = AppLogExceptionNotifyAB.LIZ;
        if (!((Boolean) AppLogExceptionNotifyAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        C20469814wX c20469814wX = C20469814wX.LIZJ;
        c20469814wX.LIZ = true;
        c20469814wX.LIZIZ = new InterfaceC540501wu() { // from class: X.01wt
            @Override // X.InterfaceC540501wu
            public final void LIZ(ExceptionScene exceptionScene, ExceptionType exceptionType, String str, Map map) throws JSONException {
                int i;
                Object obj;
                if (exceptionScene == null) {
                    i = -1;
                } else {
                    i = C20469914wY.LIZIZ[exceptionScene.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4 && exceptionType != null && C20469914wY.LIZ[exceptionType.ordinal()] == 4) {
                                AppLogExceptionNotify appLogExceptionNotify = AppLogExceptionNotify.INSTANCE;
                                if (appLogExceptionNotify.isLocalTest() && appLogExceptionNotify.getInternalNotify()) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("无效did：");
                                    sb.append(str);
                                    appLogExceptionNotify.toast(StringBuilderCache.release(sb));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (exceptionType == null || C20469914wY.LIZ[exceptionType.ordinal()] != 3) {
                            return;
                        }
                        AppLogExceptionNotify appLogExceptionNotify2 = AppLogExceptionNotify.INSTANCE;
                        if (appLogExceptionNotify2.getCommonNotify()) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("errorMsg", str);
                            appLogExceptionNotify2.slardar("applog_big_logdata", jSONObject);
                        }
                        if (!appLogExceptionNotify2.isLocalTest() || !appLogExceptionNotify2.getInternalNotify()) {
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("log_data打包过大丢弃：");
                        sb2.append(str);
                        appLogExceptionNotify2.toast(StringBuilderCache.release(sb2));
                        return;
                    }
                    if (exceptionType == null) {
                        return;
                    }
                    int i2 = C20469914wY.LIZ[exceptionType.ordinal()];
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        AppLogExceptionNotify appLogExceptionNotify3 = AppLogExceptionNotify.INSTANCE;
                        if (!appLogExceptionNotify3.isLocalTest() || !appLogExceptionNotify3.getCommonNotify() || (obj = ((HashMap) map).get("tag")) == null) {
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("eventName", obj);
                        appLogExceptionNotify3.slardar("applog_big_event", jSONObject2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("超大埋点丢弃:");
                        sb3.append(obj);
                        sb3.append("; msg:");
                        sb3.append(str);
                        appLogExceptionNotify3.toast(StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("超大埋点丢弃:");
                        sb4.append(obj);
                        sb4.append("; msg:");
                        sb4.append(str);
                        StringBuilderCache.release(sb4);
                        return;
                    }
                    AppLogExceptionNotify appLogExceptionNotify4 = AppLogExceptionNotify.INSTANCE;
                    if (appLogExceptionNotify4.isLocalTest() && appLogExceptionNotify4.getCommonNotify()) {
                        appLogExceptionNotify4.slardar("applog_cache_full", null);
                    }
                    if (!appLogExceptionNotify4.isLocalTest() || !appLogExceptionNotify4.getInternalNotify()) {
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("AppLog缓存队列满:");
                    sb5.append(str);
                    appLogExceptionNotify4.toast(StringBuilderCache.release(sb5));
                    return;
                }
                if (exceptionType == null || C20469914wY.LIZ[exceptionType.ordinal()] != 1) {
                    return;
                }
                AppLogExceptionNotify appLogExceptionNotify5 = AppLogExceptionNotify.INSTANCE;
                if (appLogExceptionNotify5.isLocalTest() && appLogExceptionNotify5.getCommonNotify()) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("errorMsg", str);
                    appLogExceptionNotify5.slardar("applog_exception_common", jSONObject3);
                }
                if (!appLogExceptionNotify5.isLocalTest() || !appLogExceptionNotify5.getInternalNotify()) {
                    return;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("AppLog内部异常:");
                sb6.append(str);
                appLogExceptionNotify5.toast(StringBuilderCache.release(sb6));
            }
        };
    }

    public final void toast(final String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppLogExceptionNotify_toast");
        transmitHandler.post(new Runnable() { // from class: X.01x6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(ApplicationHolder.getApplication(), str, 1));
            }
        });
    }

    public final void slardar(String str, JSONObject jSONObject) {
        ApmAgent.monitorEvent(str, jSONObject, null, null);
    }
}

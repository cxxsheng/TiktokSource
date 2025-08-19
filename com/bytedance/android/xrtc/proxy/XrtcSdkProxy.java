package com.bytedance.android.xrtc.proxy;

import X.C1302320jsx;
import X.InterfaceC1302190jsk;
import android.os.SystemClock;
import com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrsdk.api.sdk.XrtcSdkServiceEmptyImpl;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class XrtcSdkProxy {
    public static final XrtcSdkProxy LIZ = new XrtcSdkProxy();
    public static volatile boolean LIZIZ;

    public static boolean LJI() {
        IXrtcSdkService iXrtcSdkServiceLJ = LJ();
        if (iXrtcSdkServiceLJ != null) {
            return iXrtcSdkServiceLJ.isInit();
        }
        return false;
    }

    @JvmStatic
    public static final IXrtcJsbService LIZJ() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        return (IXrtcJsbService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IXrtcJsbService.class));
    }

    public static IXrtcSdkInquireService LIZLLL() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        return (IXrtcSdkInquireService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IXrtcSdkInquireService.class));
    }

    @JvmStatic
    public static final IXrtcSdkService LJ() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        return (IXrtcSdkService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IXrtcSdkService.class));
    }

    public static final void LIZIZ(Function0 function0, boolean z) {
        if (z) {
            ThreadExtensionKt.postOnUiThread(new ALambdaS859S0100000_28(function0, (Function0<Unit>) 18));
        } else {
            function0.invoke();
        }
    }

    public static void LJFF(InitScene initScene, int i, String str, InterfaceC1302190jsk interfaceC1302190jsk, boolean z, int i2) {
        boolean z2 = z;
        String str2 = str;
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            interfaceC1302190jsk = null;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(initScene, "initScene");
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrtcSdkProxy # initXRtcIfNeed_1 initScene=");
        sb.append(initScene);
        sb.append(", mode=");
        sb.append(i);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        LIZ(i, z2, str2, new ALambdaS501S0200000_28(initScene, interfaceC1302190jsk, 3), new ALambdaS553S0200000_28(initScene, interfaceC1302190jsk, 6), new ALambdaS553S0200000_28(initScene, interfaceC1302190jsk, 7));
    }

    public static void LIZ(final int i, final boolean z, String str, final Function1 function1, final Function0 function0, Function0 function02) {
        String str2;
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrtcSdkProxy # ensureSdkService, pluginMode, mode=");
        sb.append(i);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IXrtcSdkService iXrtcSdkService = (IXrtcSdkService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IXrtcSdkService.class));
        if (iXrtcSdkService != null && (!(iXrtcSdkService instanceof XrtcSdkServiceEmptyImpl))) {
            LIZIZ(new ALambdaS553S0200000_28(function1, (Function1<? super IXrtcSdkService, Unit>) iXrtcSdkService, (IXrtcSdkService) 3), z);
            if (iXrtcSdkService != null && iXrtcSdkService.isInit()) {
                str2 = "init";
            } else {
                str2 = "downloaded";
            }
            C1302320jsx.LIZ(i, str, str2);
            return;
        }
        C1302320jsx.LIZ(i, str, "none");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            Hive.INSTANCE.loadService(IXrtcSdkService.class).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0jso
                                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                                public final void onSuccess(Object obj, String str3) {
                                    XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("XrtcSdkProxy # ensureSdkService mode=");
                                    sb2.append(i);
                                    sb2.append(" onSuccess ");
                                    sb2.append(obj);
                                    xrALogGlobal2.LJ("XrtcEntrance", StringBuilderCache.release(sb2), true);
                                }
                            }).addOnFail(new PluginLoadFailCallback() { // from class: X.0jsq
                                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                                public final /* synthetic */ void onInternalFail(String str3, Integer num, Throwable th) {
                                    PluginLoadFailCallback.CC.$default$onInternalFail(this, str3, num, th);
                                }

                                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                                public final void onFail(String str3, int i2) {
                                    XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("XrtcSdkProxy # ensureSdkService mode=");
                                    sb2.append(i);
                                    sb2.append(" onFailure, msg = ");
                                    sb2.append(i2);
                                    xrALogGlobal2.LJ("XrtcEntrance", StringBuilderCache.release(sb2), true);
                                }
                            }).LIZJ();
                            LIZIZ(new ALambdaS859S0100000_28(function02, (Function0<Unit>) 14), z);
                        }
                    } else {
                        C1302320jsx.LIZIZ("video_call_dev_xrtc_plugin_load_start", new JSONObject());
                        xrALogGlobal.LJ("XrtcEntrance", "XrtcSdkProxy # ensureSdkService withDialog", true);
                        final long jElapsedRealtime = SystemClock.elapsedRealtime();
                        Hive.INSTANCE.loadService(IXrtcSdkService.class).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0jsp
                            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                            public final void onSuccess(Object obj, String str3) throws JSONException {
                                IXrtcSdkService iXrtcSdkService2 = (IXrtcSdkService) obj;
                                XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("XrtcSdkProxy # ensureSdkService mode=");
                                sb2.append(i);
                                sb2.append(" onSuccess ");
                                sb2.append(XrtcSdkProxy.LIZ);
                                xrALogGlobal2.LJ("XrtcEntrance", StringBuilderCache.release(sb2), true);
                                if (i == 3) {
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("is_success", true);
                                    jSONObject.put("duration", jElapsedRealtime2);
                                    C1302320jsx.LIZIZ("video_call_dev_xrtc_plugin_load_end", jSONObject);
                                }
                                XrtcSdkProxy.LIZIZ(new ALambdaS553S0200000_28((Function1) function1, (Function1<? super IXrtcSdkService, Unit>) iXrtcSdkService2, (IXrtcSdkService) 2), z);
                            }
                        }).addOnFail(new PluginLoadFailCallback() { // from class: com.bytedance.android.xrtc.proxy.XrtcSdkProxy$ensureSdkService$13
                            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                            public final /* synthetic */ void onInternalFail(String str3, Integer num, Throwable th) {
                                PluginLoadFailCallback.CC.$default$onInternalFail(this, str3, num, th);
                            }

                            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                            public final void onFail(String str3, int i2) throws JSONException {
                                XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("XrtcSdkProxy # ensureSdkService mode=");
                                sb2.append(i);
                                sb2.append(" onFailure");
                                xrALogGlobal2.LJI("XrtcEntrance", StringBuilderCache.release(sb2), true);
                                if (i == 3) {
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("is_success", false);
                                    jSONObject.put("duration", jElapsedRealtime2);
                                    C1302320jsx.LIZIZ("video_call_dev_xrtc_plugin_load_end", jSONObject);
                                }
                                XrtcSdkProxy.LIZIZ(new ALambdaS859S0100000_28(function0, (Function0<Unit>) 15), z);
                            }
                        }).requireByUser("ensureSdkService foreground mode");
                    }
                } else {
                    Hive.INSTANCE.loadService(IXrtcSdkService.class).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0jsm
                        @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                        public final void onSuccess(Object obj, String str3) {
                            IXrtcSdkService iXrtcSdkService2 = (IXrtcSdkService) obj;
                            XrtcSdkProxy.LIZIZ(new ALambdaS553S0200000_28((Function1) function1, (Function1<? super IXrtcSdkService, Unit>) iXrtcSdkService2, (IXrtcSdkService) 4), z);
                            XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("XrtcSdkProxy # ensureSdkService mode=");
                            sb2.append(i);
                            sb2.append(" onSuccess ");
                            sb2.append(iXrtcSdkService2);
                            xrALogGlobal2.LJ("XrtcEntrance", StringBuilderCache.release(sb2), true);
                        }
                    }).addOnFail(new PluginLoadFailCallback() { // from class: X.0jsr
                        @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                        public final /* synthetic */ void onInternalFail(String str3, Integer num, Throwable th) {
                            PluginLoadFailCallback.CC.$default$onInternalFail(this, str3, num, th);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                        public final void onFail(String str3, int i2) {
                            XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("XrtcSdkProxy # ensureSdkService mode=");
                            sb2.append(i);
                            sb2.append(" onFailure, msg = ");
                            sb2.append(i2);
                            xrALogGlobal2.LJ("XrtcEntrance", StringBuilderCache.release(sb2), true);
                        }
                    }).LIZJ();
                }
            } else {
                Hive.INSTANCE.loadService(IXrtcSdkService.class).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0jsn
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                    public final void onSuccess(Object obj, String str3) {
                        XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("XrtcSdkProxy # ensureSdkService mode=");
                        sb2.append(i);
                        sb2.append(" onSuccess ");
                        sb2.append(obj);
                        xrALogGlobal2.LJ("XrtcEntrance", StringBuilderCache.release(sb2), true);
                    }
                }).addOnFail(new PluginLoadFailCallback() { // from class: X.0jss
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final /* synthetic */ void onInternalFail(String str3, Integer num, Throwable th) {
                        PluginLoadFailCallback.CC.$default$onInternalFail(this, str3, num, th);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final void onFail(String str3, int i2) {
                        XrALogGlobal xrALogGlobal2 = XrALogGlobal.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("XrtcSdkProxy # ensureSdkService mode=");
                        sb2.append(i);
                        sb2.append(" onFailure, msg = ");
                        sb2.append(i2);
                        xrALogGlobal2.LJ("XrtcEntrance", StringBuilderCache.release(sb2), true);
                    }
                }).LIZJ();
                ServiceManager serviceManager2 = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
                IXrtcSdkService iXrtcSdkService2 = (IXrtcSdkService) ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(IXrtcSdkService.class));
                if (iXrtcSdkService2 != null && (!(iXrtcSdkService2 instanceof XrtcSdkServiceEmptyImpl))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("XrtcSdkProxy # ensureSdkService mode=");
                    sb2.append(i);
                    sb2.append(" onSuccess ");
                    sb2.append(iXrtcSdkService2);
                    xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb2), true);
                    LIZIZ(new ALambdaS553S0200000_28(function1, (Function1<? super IXrtcSdkService, Unit>) iXrtcSdkService2, (IXrtcSdkService) 5), z);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("XrtcSdkProxy # ensureSdkService mode=");
                    sb3.append(i);
                    sb3.append(" onFailure222");
                    xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb3), true);
                    LIZIZ(new ALambdaS859S0100000_28(function0, (Function0<Unit>) 17), z);
                }
            }
            LIZIZ = true;
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("XrtcSdkProxy # ensureSdkService mode=");
        sb4.append(i);
        sb4.append(" onFailure");
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb4), true);
        LIZIZ(new ALambdaS859S0100000_28(function0, (Function0<Unit>) 16), z);
    }
}

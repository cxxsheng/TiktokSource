package com.ss.android.ugc.aweme.projectscreen_api.init;

import X.C1109390erm;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastPluginPreloadExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastUIInitHelper {
    public static final CastUIInitHelper INSTANCE = new CastUIInitHelper();
    public static boolean LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void initCastUI() {
        int i;
        if (LIZ) {
            return;
        }
        LIZ = true;
        Application application = ApplicationHolder.getApplication();
        if (application == null) {
            return;
        }
        CastSourceUILog.INSTANCE.setImpl(new ICastSourceUILog() { // from class: X.1D7E
            @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
            public final void dumpLog() {
                ICastSourceUILog.DefaultImpls.dumpLog(this);
            }

            @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
            public final boolean isDebugMode() {
                return ICastSourceUILog.DefaultImpls.isDebugMode(this);
            }

            @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
            public final void d(String tag, String message) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                ALog.d(tag, message);
            }

            @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
            public final void e(String tag, String message) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                ALog.e(tag, message);
            }

            @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
            public final void i(String tag, String message) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                ALog.i(tag, message);
            }

            @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
            public final void v(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.v(tag, msg);
            }

            @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
            public final void w(String tag, String message) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                ALog.w(tag, message);
            }
        });
        CastSourceUIConfig.Builder builder = new CastSourceUIConfig.Builder(application, CastSourceUIGlobalDependImpl.LIZ);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "13642";
        }
        String str = (String) callScope.getCallResult().value;
        String str2 = "none";
        if (str == null) {
            str = "none";
        }
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = "e34557ea684f6c6fb02835453b5494c9";
        }
        String str3 = (String) callScope2.getCallResult().value;
        if (str3 != null) {
            str2 = str3;
        }
        builder.withLeBoAppKeyAndSecret(str, str2);
        builder.withDebugMode(false);
        builder.withPluginDepend(CastSourceUIPluginDependImpl.LIZ);
        builder.withWebCastDepend(C1109390erm.LIZ);
        builder.withEnableJMDNS(false);
        builder.withEnableSSDP(true);
        builder.withEnableSSDPBroadcast(1);
        builder.withEnableSSDPCycleSearch(1);
        String string = Keva.getRepo("CastLocalProtocolsTestTool").getString("cast_local_protocols", "");
        if ((string == null || !(!StringsKt__StringsKt.isBlank(string))) && ((string = ABManager.getInstance().getStringValue(true, "cast_local_protocols_client_android", 31744, "")) == null || !(!StringsKt__StringsKt.isBlank(string)))) {
            string = null;
        }
        builder.withLocalProtocols(string);
        builder.withEnableDLNACache(true);
        builder.withEnableDLNACycleSearch(false);
        builder.withBDLinkDiskCacheConnectInterval(-1L);
        try {
            String string2 = Keva.getRepo("CastPluginLoadingTestTool").getString("cast_plugin_loading_test", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = Integer.parseInt(string2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ini.cas16", "pluloates", "java/lang/Throwable", ProfileManager.VERSION);
            i = 0;
        }
        builder.withPluginLoadingTest(i);
        builder.withEnableNotification(R.drawable.status_icon_l);
        CastSourceUIConfig castSourceUIConfigBuild = builder.build();
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        castSourceUIManager.init(castSourceUIConfigBuild);
        C1109390erm c1109390erm = C1109390erm.LIZ;
        if (C1109390erm.LIZJ.compareAndSet(false, true)) {
            EventCenter.registerJsEventSubscriber("invokeCastNative", new JsEventSubscriber() { // from class: X.0foj
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    Map<String, Object> mapEmptyMap;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    try {
                        CastSourceUIManager castSourceUIManager2 = CastSourceUIManager.INSTANCE;
                        XReadableMap params = jsEvent.getParams();
                        if (params == null || (mapEmptyMap = params.toMap()) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        castSourceUIManager2.sendWebCastEvent(new JSONObject(mapEmptyMap));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pro11.ini.web.WebCastDependImpl$init$1", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CastUIInitHelper_initCastUI");
        transmitHandler.post(new Runnable() { // from class: X.093D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ICastService.LIZ.getInstance().init();
            }
        });
        if (((Boolean) CastPluginPreloadExperiment.LIZ.getValue()).booleanValue()) {
            castSourceUIManager.tryLoadPlugin();
        }
    }
}

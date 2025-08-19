package com.ss.android.ugc.flow.impl.router;

import X.C222500mi;
import X.C2249551CuU;
import X.C2249571CuW;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.ss.android.ugc.flow.impl.FlowBizServiceImpl;
import com.ss.android.ugc.flow.impl.PluginExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS73S1300000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FlowRouteAction extends BaseDeeplinkRouter {
    public static final C2249571CuW Companion = new Object() { // from class: X.1CuW
    };

    public final void handleChatPageNitaPreload() {
        IFlowPluginService iFlowPluginService;
        if (C222500mi.LIZ == 1 && (iFlowPluginService = (IFlowPluginService) ServiceManagerExt.getOrNull(IFlowPluginService.class)) != null) {
            iFlowPluginService.preloadChatPageView();
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get intent, url=");
        sb.append(str);
        sb.append(", extra=");
        sb.append(bundle);
        ALog.i("FlowRouteAction", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            Intent intent = new Intent(context, (Class<?>) FlowDeepLinkActivity.class);
            intent.putExtra("flow_extra", bundle);
            intent.putExtra("flow_url", str);
            intent.putExtra("flow_silent", true);
            return intent;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, final Bundle bundle) {
        if (context != null) {
            boolean z = false;
            if (str != null && str.length() != 0) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                WsChannelBridgeService wsChannelBridgeService = WsServiceManager.INSTANCE.getWsChannelBridgeService();
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                wsChannelBridgeService.initAndConnect((Application) applicationContext, "enter_flow");
                IFlowBizService iFlowBizServiceLJIL = FlowBizServiceImpl.LJIL();
                if (iFlowBizServiceLJIL != null && !iFlowBizServiceLJIL.isFlowPluginReady()) {
                    ALog.i("FlowRouteAction", "open check: Flow plugin is not installed");
                }
                if (Intrinsics.areEqual(Uri.parse(str).getQueryParameter("enter_chat_method"), "inner_push")) {
                    if (bundle != null) {
                        bundle.putString("argPreviousPage", "inner_push");
                        bundle.putString("enter_method", "inner_push");
                        z = bundle.getBoolean("flow_silent");
                    }
                } else if (bundle != null) {
                    z = bundle.getBoolean("flow_silent");
                }
                final C2249551CuU c2249551CuU = new C2249551CuU(context, z);
                if (!c2249551CuU.LIZIZ) {
                    TransmitHandler transmitHandler = c2249551CuU.LIZJ;
                    if (transmitHandler == null) {
                        synchronized (c2249551CuU) {
                            transmitHandler = c2249551CuU.LIZJ;
                            if (transmitHandler == null) {
                                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler2, "LoadingHelper_getHandler");
                                transmitHandler = transmitHandler2;
                                c2249551CuU.LIZJ = transmitHandler;
                            }
                        }
                    }
                    transmitHandler.postDelayed(new Runnable() { // from class: X.1CuV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c2249551CuU.LIZ();
                        }
                    }, 100L);
                }
                final ALambdaS73S1300000_48 aLambdaS73S1300000_48 = new ALambdaS73S1300000_48(c2249551CuU, bundle, context, str, 14);
                final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                final boolean zIsFlowPluginReady = IFlowBizService.Companion.get().isFlowPluginReady();
                PluginExtKt.LIZ(new Function1<IFlowPluginService, Unit>() { // from class: com.ss.android.ugc.flow.impl.router.FlowRouteAction.open.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(IFlowPluginService iFlowPluginService) {
                        FlowRouteAction.this.handleChatPageNitaPreload();
                        FlowRouteAction.this.appendTracingPageInfo(bundle, zIsFlowPluginReady, jElapsedRealtime, jElapsedRealtime2);
                        aLambdaS73S1300000_48.invoke(iFlowPluginService);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    public final void appendTracingPageInfo(Bundle bundle, boolean z, long j, long j2) {
        if (bundle != null && !bundle.containsKey("is_plugin_ready_when_click")) {
            bundle.putBoolean("is_plugin_ready_when_click", z);
        }
        if (bundle != null) {
            if (!bundle.containsKey("click_douyin_entrance_timestamp")) {
                bundle.putLong("click_douyin_entrance_timestamp", j);
            }
            if (!bundle.containsKey("plugin_ready_to_flow_sdk_ready_cost")) {
                bundle.putLong("click_entrance_to_plugin_ready_cost", SystemClock.elapsedRealtime() - j2);
            }
        }
    }
}

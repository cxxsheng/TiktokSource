package com.tt.miniapp.view.webcore;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS77S0010000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class WebViewWarmUpHelper {
    public static final WebViewWarmUpHelper INSTANCE = new WebViewWarmUpHelper();
    public static boolean mInit;
    public static long warmupBrowserProcessCpuTime;
    public static long warmupLibLoadCpuTime;

    public final long getWarmupBrowserProcessCpuTime() {
        return warmupBrowserProcessCpuTime;
    }

    public final long getWarmupLibLoadCpuTime() {
        return warmupLibLoadCpuTime;
    }

    @JvmStatic
    public static final int getWarmupType() {
        JSONObject settingJson;
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService == null || (settingJson = bdpHostSettingService.getSettingJson("bdp_webview_warmup_config")) == null) {
            return 0;
        }
        return settingJson.optInt("warmup_type", 0);
    }

    private final boolean enableWarmup() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_host_warmup_ab");
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableWarmup: ");
            sb.append(settingJson);
            BdpLogger.i("WebViewWarmUpHelper", StringBuilderCache.release(sb));
        }
        if (settingJson == null) {
            return true;
        }
        return settingJson.optBoolean("enable", true);
    }

    public final void setWarmupBrowserProcessCpuTime(long j) {
        warmupBrowserProcessCpuTime = j;
    }

    public final void setWarmupLibLoadCpuTime(long j) {
        warmupLibLoadCpuTime = j;
    }

    public final void safeRun(Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.v.web8.web76", "safru", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.logOrThrow("WebViewWarmUpHelper", th);
        }
    }

    public final Chain<Unit> warmupWebViewBrowserProcess(boolean z) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        return chainCreate.map(new ALambdaS77S0010000_47(z, 1));
    }

    @JvmStatic
    public static final Chain<Unit> warmupWebView(Context context, final boolean z, final int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        WebViewWarmUpHelper webViewWarmUpHelper = INSTANCE;
        synchronized (webViewWarmUpHelper) {
            if (mInit) {
                return Chain.Companion.simple(Unit.INSTANCE);
            }
            if (z && !webViewWarmUpHelper.enableWarmup()) {
                BdpLogger.i("WebViewWarmUpHelper", "disable by settings");
                return Chain.Companion.simple(Unit.INSTANCE);
            }
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnCPU();
            return chainCreate.map(new Function2<Flow, Object, Unit>() { // from class: com.tt.miniapp.view.webcore.WebViewWarmUpHelper.warmupWebView.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Object obj) {
                    Flow map = flow;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    synchronized (map) {
                        if (!WebViewWarmUpHelper.mInit) {
                            WebViewWarmUpHelper.mInit = true;
                            int warmupType = WebViewWarmUpHelper.getWarmupType();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("warmup config");
                            sb.append(warmupType);
                            BdpLogger.i("WebViewWarmUpHelper", StringBuilderCache.release(sb));
                            if (warmupType == 0) {
                                BdpLogger.i("WebViewWarmUpHelper", "warm up closed");
                            } else if (warmupType == 2 && z && i != 2) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("warmup config is ");
                                sb2.append(warmupType);
                                sb2.append(" isMainProcess:");
                                sb2.append(z);
                                sb2.append(" triggerType:");
                                sb2.append(i);
                                BdpLogger.i("WebViewWarmUpHelper", StringBuilderCache.release(sb2));
                            } else {
                                WebViewWarmUpHelper.INSTANCE.safeRun(AFLambdaS345S0000000_47.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }).join(new ALambdaS77S0010000_47(z, 0));
        }
    }
}

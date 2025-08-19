package com.bytedance.minigame.merge.app.miniapp.core.launch;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.preload.AbsBdpAppPreloadListener;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS9S3000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MiniGameOutProcessPreload {
    public static final MiniGameOutProcessPreload INSTANCE = new MiniGameOutProcessPreload();
    public static final MiniGameOutProcessPreload$preloadReceiver$1 preloadReceiver = new BroadcastReceiver() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameOutProcessPreload$preloadReceiver$1
        public AsyncContext _async_context;

        public void com_bytedance_minigame_merge_app_miniapp_core_launch_MiniGameOutProcessPreload$preloadReceiver$1_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_bytedance_minigame_merge_app_miniapp_core_launch_MiniGameOutProcessPreload$preloadReceiver$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_minigame_merge_app_miniapp_core_launch_MiniGameOutProcessPreload$preloadReceiver$1_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_bytedance_minigame_merge_app_miniapp_core_launch_MiniGameOutProcessPreload$preloadReceiver$1__onReceive$___twin___(Context context, Intent intent) {
            String stringExtra;
            if (intent != null && Intrinsics.areEqual(intent.getAction(), "com.bytedance.minigame.preload.action")) {
                MiniGameOutProcessPreload miniGameOutProcessPreload = MiniGameOutProcessPreload.INSTANCE;
                if (miniGameOutProcessPreload.getEnable()) {
                    String stringExtra2 = intent.getStringExtra("key_preload_code");
                    if (stringExtra2 == null || (stringExtra = intent.getStringExtra("key_preload_info")) == null) {
                        return;
                    }
                    miniGameOutProcessPreload.realPreload(stringExtra2, stringExtra, intent.getPackage());
                    return;
                }
            }
            BdpLogger.d("OutProcessPreload", "onReceive preload action error or disable!!");
        }

        public static void com_bytedance_minigame_merge_app_miniapp_core_launch_MiniGameOutProcessPreload$preloadReceiver$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(MiniGameOutProcessPreload$preloadReceiver$1 miniGameOutProcessPreload$preloadReceiver$1, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_minigame_merge_app_miniapp_core_launch_MiniGameOutProcessPreload$preloadReceiver$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(miniGameOutProcessPreload$preloadReceiver$1, context, intent);
        }

        public static void com_bytedance_minigame_merge_app_miniapp_core_launch_MiniGameOutProcessPreload$preloadReceiver$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(MiniGameOutProcessPreload$preloadReceiver$1 miniGameOutProcessPreload$preloadReceiver$1, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            miniGameOutProcessPreload$preloadReceiver$1.com_bytedance_minigame_merge_app_miniapp_core_launch_MiniGameOutProcessPreload$preloadReceiver$1__onReceive$___twin___(context, intent);
        }
    };
    public static final MiniGameOutProcessPreload$preloadListener$1 preloadListener = new AbsBdpAppPreloadListener() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameOutProcessPreload$preloadListener$1
        @Override // com.bytedance.bdp.bdpbase.core.preload.AbsBdpAppPreloadListener, com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener
        public void onPreloadFinish(int i, String msg, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPreloadFinish code: ");
            sb.append(i);
            sb.append(" msg: ");
            sb.append(msg);
            BdpLogger.d("OutProcessPreload", StringBuilderCache.release(sb));
        }
    };
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(85));
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(86));
    public static final Lazy preloadProcess$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(87));

    public final JSONObject getConfig() {
        return (JSONObject) config$delegate.getValue();
    }

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final boolean getPreloadProcess() {
        return ((Boolean) preloadProcess$delegate.getValue()).booleanValue();
    }

    public final void registerOutPreloadReceiver() throws Exception {
        if (Build.VERSION.SDK_INT < 26) {
            BdpLogger.d("OutProcessPreload", "registerOutPreloadReceiver ignore <26");
            return;
        }
        if (!getEnable()) {
            BdpLogger.d("OutProcessPreload", "registerOutPreloadReceiver ignore enable=0");
            return;
        }
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.bytedance.minigame.preload.action");
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(hostApplication, preloadReceiver, intentFilter, null, null, 2);
    }

    public final void realPreload(String str, String str2, String str3) {
        BdpPool.execute(new ALambdaS9S3000000_11(str, str2, str3, 1));
    }
}

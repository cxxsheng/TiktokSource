package com.minigame.merge.miniapp.broadcast;

import X.C439190H3y;
import X.C439200H3z;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class AppbrandBroadcastServiceImpl extends AppbrandBroadcastService {
    public final C439190H3y a;
    public final C439200H3z[] mBroadCastObjs;

    @Override // com.tt.miniapp.broadcast.AppbrandBroadcastService
    public void onAppCreate() throws Exception {
        IntentFilter intentFilter = new IntentFilter();
        for (C439200H3z c439200H3z : this.mBroadCastObjs) {
            intentFilter.addAction(c439200H3z.LIZJ);
        }
        if (Build.VERSION.SDK_INT > 33) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(HostAppInfoUtil.getHostApplication(), this.a, intentFilter, 2);
        } else {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(HostAppInfoUtil.getHostApplication(), this.a, intentFilter);
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        try {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(HostAppInfoUtil.getHostApplication(), this.a);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bro.app72", "odes", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e.getLocalizedMessage());
            sb.append("Caused by: java.lang.IllegalArgumentException: Receiver not registered: com.minigame.merge.miniapp.broadcast.AppbrandBroadcastServiceImpl");
            BdpLogger.e("AppbrandBroadcastService", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0H3y] */
    public AppbrandBroadcastServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mBroadCastObjs = new C439200H3z[]{new C439200H3z(0, "android.intent.action.TIME_SET", LivePhotoEditExperiments.DEFAULT), new C439200H3z(1, "android.intent.action.TIMEZONE_CHANGED", 1000)};
        this.a = new BroadcastReceiver() { // from class: X.0H3y
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                String action = intent.getAction();
                for (C439200H3z c439200H3z : this.LIZ.mBroadCastObjs) {
                    if (TextUtils.equals(c439200H3z.LIZJ, action) && c439200H3z.LJ != null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        if (jUptimeMillis >= c439200H3z.LIZLLL + c439200H3z.LIZIZ) {
                            c439200H3z.LIZLLL = jUptimeMillis;
                            AppBrandLogger.i("AppbrandBroadcastService", "receive broadcast", intent.getAction());
                            Iterator<AppbrandBroadcastService.LightBroadcastReceiver> it = c439200H3z.LJ.iterator();
                            while (it.hasNext()) {
                                it.next().onReceive(c439200H3z.LIZ, context, intent);
                            }
                        }
                    }
                }
            }
        };
    }

    @Override // com.tt.miniapp.broadcast.AppbrandBroadcastService
    public void registerReceiver(int i, AppbrandBroadcastService.LightBroadcastReceiver lightBroadcastReceiver) {
        for (C439200H3z c439200H3z : this.mBroadCastObjs) {
            if (c439200H3z.LIZ == i) {
                if (c439200H3z.LJ == null) {
                    synchronized (c439200H3z) {
                        if (c439200H3z.LJ == null) {
                            c439200H3z.LJ = new CopyOnWriteArrayList<>();
                        }
                    }
                }
                c439200H3z.LJ.addIfAbsent(lightBroadcastReceiver);
                return;
            }
        }
        AppBrandLogger.e("AppbrandBroadcastService", "LightBroadcastObj is null at register: ", Integer.valueOf(i));
    }

    @Override // com.tt.miniapp.broadcast.AppbrandBroadcastService
    public void unregisterReceiver(int i, AppbrandBroadcastService.LightBroadcastReceiver lightBroadcastReceiver) {
        for (C439200H3z c439200H3z : this.mBroadCastObjs) {
            if (c439200H3z.LIZ == i) {
                if (c439200H3z.LJ != null) {
                    c439200H3z.LJ.remove(lightBroadcastReceiver);
                    return;
                }
                return;
            }
        }
        AppBrandLogger.e("AppbrandBroadcastService", "LightBroadcastObj is null at unregister: ", Integer.valueOf(i));
    }
}

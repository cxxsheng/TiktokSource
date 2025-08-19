package com.tt.miniapp.broadcast;

import O.O;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class AppbrandBroadcastServiceImpl extends AppbrandBroadcastService {
    public BroadcastReceiver innerReceiver;
    public Throwable lastTrace;
    public final LightBroadcastObj[] mBroadCastObjs;
    public int onDestroyTimes;

    @Override // com.tt.miniapp.broadcast.AppbrandBroadcastService
    public void onAppCreate() throws Exception {
        IntentFilter intentFilter = new IntentFilter();
        for (LightBroadcastObj lightBroadcastObj : this.mBroadCastObjs) {
            intentFilter.addAction(lightBroadcastObj.mAction);
        }
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), this.innerReceiver, intentFilter);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        String strC;
        try {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), this.innerReceiver);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bro.app72", "odes", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(new Throwable());
            if (this.lastTrace != null) {
                strC = O.C("[count:]", Integer.valueOf(this.onDestroyTimes), "[now:]", stackTraceString, "[last:]", this.lastTrace.toString());
            } else {
                strC = O.C("[count:]", Integer.valueOf(this.onDestroyTimes), "[now:]", stackTraceString, "[last:] is empty");
            }
            BdpAppMonitor.reportError(null, "AppbrandBroadcastService", "unregister receiver error ", strC);
        }
        this.lastTrace = new Throwable();
        this.onDestroyTimes++;
    }

    public static class LightBroadcastObj {
        public final String mAction;
        public final long mInterval;
        public long mLastReceiveTimeStamp;
        public volatile CopyOnWriteArrayList<AppbrandBroadcastService.LightBroadcastReceiver> mReceiverList;
        public final int mType;

        public void removeReceiver(AppbrandBroadcastService.LightBroadcastReceiver lightBroadcastReceiver) {
            if (this.mReceiverList == null) {
                return;
            }
            this.mReceiverList.remove(lightBroadcastReceiver);
        }

        public void addReceiver(AppbrandBroadcastService.LightBroadcastReceiver lightBroadcastReceiver) {
            if (this.mReceiverList == null) {
                synchronized (this) {
                    if (this.mReceiverList == null) {
                        this.mReceiverList = new CopyOnWriteArrayList<>();
                    }
                }
            }
            this.mReceiverList.addIfAbsent(lightBroadcastReceiver);
        }

        public void onReceive(Context context, Intent intent) {
            if (this.mReceiverList == null) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis < this.mLastReceiveTimeStamp + this.mInterval) {
                return;
            }
            this.mLastReceiveTimeStamp = jUptimeMillis;
            BdpLogger.i("AppbrandBroadcastService", "receive broadcast", intent.getAction());
            Iterator<AppbrandBroadcastService.LightBroadcastReceiver> it = this.mReceiverList.iterator();
            while (it.hasNext()) {
                it.next().onReceive(this.mType, context, intent);
            }
        }

        public LightBroadcastObj(int i, String str, int i2) {
            this.mType = i;
            this.mAction = str;
            this.mInterval = i2;
        }
    }

    private LightBroadcastObj getBroadcastObjForType(int i) {
        for (LightBroadcastObj lightBroadcastObj : this.mBroadCastObjs) {
            if (lightBroadcastObj.mType == i) {
                return lightBroadcastObj;
            }
        }
        return null;
    }

    public AppbrandBroadcastServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mBroadCastObjs = new LightBroadcastObj[]{new LightBroadcastObj(0, "android.intent.action.TIME_SET", LivePhotoEditExperiments.DEFAULT), new LightBroadcastObj(1, "android.intent.action.TIMEZONE_CHANGED", 1000)};
        this.innerReceiver = new BroadcastReceiver() { // from class: com.tt.miniapp.broadcast.AppbrandBroadcastServiceImpl.1
            public AsyncContext _async_context;

            public void com_tt_miniapp_broadcast_AppbrandBroadcastServiceImpl$1_fork_by_transmit_onReceive(Context context, Intent intent) {
                com_tt_miniapp_broadcast_AppbrandBroadcastServiceImpl$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_tt_miniapp_broadcast_AppbrandBroadcastServiceImpl$1_fork_by_transmit_onReceive(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_tt_miniapp_broadcast_AppbrandBroadcastServiceImpl$1__onReceive$___twin___(Context context, Intent intent) {
                String action = intent.getAction();
                for (LightBroadcastObj lightBroadcastObj : AppbrandBroadcastServiceImpl.this.mBroadCastObjs) {
                    if (TextUtils.equals(lightBroadcastObj.mAction, action)) {
                        lightBroadcastObj.onReceive(context, intent);
                    }
                }
            }

            public static void com_tt_miniapp_broadcast_AppbrandBroadcastServiceImpl$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_tt_miniapp_broadcast_AppbrandBroadcastServiceImpl$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context, intent);
            }

            public static void com_tt_miniapp_broadcast_AppbrandBroadcastServiceImpl$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                anonymousClass1.com_tt_miniapp_broadcast_AppbrandBroadcastServiceImpl$1__onReceive$___twin___(context, intent);
            }
        };
    }

    @Override // com.tt.miniapp.broadcast.AppbrandBroadcastService
    public void registerReceiver(int i, AppbrandBroadcastService.LightBroadcastReceiver lightBroadcastReceiver) {
        LightBroadcastObj broadcastObjForType = getBroadcastObjForType(i);
        if (broadcastObjForType != null) {
            broadcastObjForType.addReceiver(lightBroadcastReceiver);
        } else {
            BdpLogger.e("AppbrandBroadcastService", "LightBroadcastObj is null at register: ", Integer.valueOf(i));
        }
    }

    @Override // com.tt.miniapp.broadcast.AppbrandBroadcastService
    public void unregisterReceiver(int i, AppbrandBroadcastService.LightBroadcastReceiver lightBroadcastReceiver) {
        LightBroadcastObj broadcastObjForType = getBroadcastObjForType(i);
        if (broadcastObjForType != null) {
            broadcastObjForType.removeReceiver(lightBroadcastReceiver);
        } else {
            BdpLogger.e("AppbrandBroadcastService", "LightBroadcastObj is null at unregister: ", Integer.valueOf(i));
        }
    }
}

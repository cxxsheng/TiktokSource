package com.tt.miniapp.monitor;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.monitor.NetworkLevelMonitor;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NetworkLevelMonitor {
    public static final NetworkLevelMonitor INSTANCE = new NetworkLevelMonitor();
    public static final BdpHandler handler;
    public static Runnable levelChangeTask;
    public static final HashSet<OnNetworkLevelChangeListener> mListener;
    public static final Observer<Pair<Integer, Integer>> observer;

    public interface OnNetworkLevelChangeListener {
        void onNetworkLevelChange(int i);
    }

    public static final class LevelChangeTask implements Runnable {
        public CallbackRunnable _d_p;
        public final int level;

        public final int getLevel() {
            return this.level;
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network level: ");
            sb.append(this.level);
            BdpLogger.d("NetworkLevelMonitor", StringBuilderCache.release(sb));
            NetworkLevelMonitor.INSTANCE.onNetworkLevelChange(this.level);
        }

        public LevelChangeTask(int i) {
            this.level = i;
        }
    }

    static {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper()");
        BdpHandler bdpHandler = new BdpHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        QmiHandler.setName2(bdpHandler, "NetworkLevelMonitor_<clinit>_handler");
        handler = bdpHandler;
        mListener = new HashSet<>();
        observer = new Observer() { // from class: com.tt.miniapp.monitor.NetworkLevelMonitor$observer$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Pair<Integer, Integer> pair) {
                Runnable runnable = NetworkLevelMonitor.levelChangeTask;
                if (runnable != null) {
                    QmiHandler.removeCallbacks2(NetworkLevelMonitor.handler, runnable);
                }
                NetworkLevelMonitor.levelChangeTask = new NetworkLevelMonitor.LevelChangeTask(pair.getSecond().intValue());
                if (NetworkMonitor.INSTANCE.getLastChangeTime() <= 200) {
                    Runnable runnable2 = NetworkLevelMonitor.levelChangeTask;
                    Intrinsics.checkNotNull(runnable2);
                    runnable2.run();
                } else {
                    BdpHandler bdpHandler2 = NetworkLevelMonitor.handler;
                    Runnable runnable3 = NetworkLevelMonitor.levelChangeTask;
                    Intrinsics.checkNotNull(runnable3);
                    bdpHandler2.postDelayed(runnable3, 200L);
                }
            }
        };
    }

    public final void onNetworkLevelChange(int i) {
        Iterator<OnNetworkLevelChangeListener> it = mListener.iterator();
        while (it.hasNext()) {
            it.next().onNetworkLevelChange(i);
        }
    }

    public final void register(OnNetworkLevelChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        mListener.add(l);
        ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).observeNetworkState(observer);
    }

    public final void unRegister(OnNetworkLevelChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        mListener.remove(l);
        ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).removeObserveNetworkState(observer);
    }
}

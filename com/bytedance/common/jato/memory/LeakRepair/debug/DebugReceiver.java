package com.bytedance.common.jato.memory.LeakRepair.debug;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.memory.LeakRepair.ActivityUtils;
import com.bytedance.common.jato.memory.LeakRepair.RenderNodeReclaimer;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class DebugReceiver {
    public HashMap<Integer, Activity> mActivityStack = new HashMap<>();
    public RenderNodeReclaimer mRenderNodeReclaimer = RenderNodeReclaimer.getInstance();
    public BroadcastReceiver myDebugReclaimReceiver = new BroadcastReceiver() { // from class: com.bytedance.common.jato.memory.LeakRepair.debug.DebugReceiver.1
        public AsyncContext _async_context;

        public void com_bytedance_common_jato_memory_LeakRepair_debug_DebugReceiver$1_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_bytedance_common_jato_memory_LeakRepair_debug_DebugReceiver$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_common_jato_memory_LeakRepair_debug_DebugReceiver$1_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_bytedance_common_jato_memory_LeakRepair_debug_DebugReceiver$1__onReceive$___twin___(Context context, Intent intent) {
            if (intent.getAction().equals("com.jato.debug.reclaim_activity")) {
                Activity activity = DebugReceiver.this.mActivityStack.get(Integer.valueOf(intent.getIntExtra("act_id", 0)));
                if (activity != null) {
                    DebugReceiver.this.mRenderNodeReclaimer.reclaimRenderNodeViewGroup(ActivityUtils.getActivityRootView(activity), activity.toString());
                    return;
                }
                return;
            }
            if (intent.getAction().equals("com.jato.debug.dump_activity")) {
                Iterator<Map.Entry<Integer, Activity>> it = DebugReceiver.this.mActivityStack.entrySet().iterator();
                while (it.hasNext()) {
                    it.next();
                }
                return;
            }
            intent.getAction().equals("com.jato.debug.reclaim_leaked_activity");
        }

        public static void com_bytedance_common_jato_memory_LeakRepair_debug_DebugReceiver$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_common_jato_memory_LeakRepair_debug_DebugReceiver$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context, intent);
        }

        public static void com_bytedance_common_jato_memory_LeakRepair_debug_DebugReceiver$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            anonymousClass1.com_bytedance_common_jato_memory_LeakRepair_debug_DebugReceiver$1__onReceive$___twin___(context, intent);
        }
    };

    public interface Callback {
        void newView(View view);
    }

    public HashMap<Integer, Activity> getActivityStack() {
        return this.mActivityStack;
    }

    public DebugReceiver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.jato.debug.reclaim_activity");
        intentFilter.addAction("com.jato.debug.dump_activity");
        intentFilter.addAction("com.jato.debug.reclaim_leaked_activity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.myDebugReclaimReceiver, intentFilter);
    }

    private void dumpActivityInfos(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        final HashMap map = new HashMap();
        viewViewGroup(viewGroup, new Callback() { // from class: com.bytedance.common.jato.memory.LeakRepair.debug.DebugReceiver.2
            @Override // com.bytedance.common.jato.memory.LeakRepair.debug.DebugReceiver.Callback
            public void newView(View view) {
                String name = view.getClass().getName();
                Integer num = (Integer) map.get(name);
                if (num == null) {
                    map.put(name, 1);
                } else {
                    map.put(name, Integer.valueOf(num.intValue() + 1));
                }
            }
        });
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, new Comparator<Map.Entry<String, Integer>>() { // from class: com.bytedance.common.jato.memory.LeakRepair.debug.DebugReceiver.3
            @Override // java.util.Comparator
            public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
                return entry2.getValue().compareTo(entry.getValue());
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public static void viewViewGroup(ViewGroup viewGroup, Callback callback) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null) {
                callback.newView(childAt);
                if (childAt instanceof ViewGroup) {
                    viewViewGroup((ViewGroup) childAt, callback);
                }
            }
        }
    }
}

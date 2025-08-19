package com.bytedance.unitm.adapter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unitm.core.BaseThermalStatusGenerator;
import com.bytedance.unitm.util.TLog;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes36.dex */
public class CommonThermalStatusAdapter extends BaseThermalStatusGenerator {
    public float debugTemp;
    public MyBroadcastReceiver receiver;

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public float getCurrentTemp() {
        if (this.mListener == null) {
            return getCurrentTempFromIntent();
        }
        return this.mTemp;
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public void removeStatusListener() {
        MyBroadcastReceiver myBroadcastReceiver = this.receiver;
        if (myBroadcastReceiver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.mContext, myBroadcastReceiver);
            this.receiver = null;
        }
    }

    private float getCurrentTempFromIntent() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) == null) {
            return 0.0f;
        }
        return r2.getIntExtra("temperature", 0) / 10.0f;
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public int getCurrentThermalStatus() {
        if (this.mListener == null) {
            return getThermalStatusFromTemp(getCurrentTempFromIntent(), true);
        }
        return this.mStatus;
    }

    private void initThermalStatusList() {
        this.thermalThresholdList.add(new Pair<>(Float.valueOf(35.0f), Float.valueOf(34.0f)));
        this.thermalThresholdList.add(new Pair<>(Float.valueOf(38.0f), Float.valueOf(37.0f)));
        this.thermalThresholdList.add(new Pair<>(Float.valueOf(41.0f), Float.valueOf(40.0f)));
        this.thermalThresholdList.add(new Pair<>(Float.valueOf(45.0f), Float.valueOf(43.0f)));
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public boolean addStatusListener() {
        if (this.receiver == null) {
            try {
                MyBroadcastReceiver myBroadcastReceiver = new MyBroadcastReceiver();
                this.receiver = myBroadcastReceiver;
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, myBroadcastReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED")) == null) {
                    return false;
                }
                float intExtra = r2.getIntExtra("temperature", 0) / 10.0f;
                this.mTemp = intExtra;
                this.mStatus = getThermalStatusFromTemp(intExtra, true);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.unitm.ada.CommonThermalStatusAdapter", "addStatusListener", "java/lang/Exception", ProfileManager.VERSION);
                TLog.w(Log.getStackTraceString(e));
            }
        }
        return true;
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public void setDebugTemp(float f) {
        this.debugTemp = f;
    }

    public class MyBroadcastReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_bytedance_unitm_adapter_CommonThermalStatusAdapter$MyBroadcastReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_bytedance_unitm_adapter_CommonThermalStatusAdapter$MyBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_unitm_adapter_CommonThermalStatusAdapter$MyBroadcastReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public MyBroadcastReceiver() {
        }

        public void com_bytedance_unitm_adapter_CommonThermalStatusAdapter$MyBroadcastReceiver__onReceive$___twin___(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            boolean z = false;
            float intExtra = intent.getIntExtra("temperature", 0) / 10.0f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceive battery temp:");
            sb.append(intExtra);
            sb.append(" lastTemp:");
            sb.append(CommonThermalStatusAdapter.this.mTemp);
            sb.append(" debugTemp:");
            sb.append(CommonThermalStatusAdapter.this.debugTemp);
            TLog.i(StringBuilderCache.release(sb));
            CommonThermalStatusAdapter commonThermalStatusAdapter = CommonThermalStatusAdapter.this;
            float f = commonThermalStatusAdapter.debugTemp;
            if (f > 0.0f) {
                intExtra = f;
            }
            float f2 = commonThermalStatusAdapter.mTemp;
            if (intExtra == f2) {
                return;
            }
            float fAbs = Math.abs(f2 - intExtra);
            if (fAbs < 0.5f) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("not handle temp changed, delta ");
                sb2.append(fAbs);
                TLog.d(StringBuilderCache.release(sb2));
                return;
            }
            CommonThermalStatusAdapter commonThermalStatusAdapter2 = CommonThermalStatusAdapter.this;
            if (intExtra > commonThermalStatusAdapter2.mTemp) {
                z = true;
            }
            commonThermalStatusAdapter2.mStatus = commonThermalStatusAdapter2.getThermalStatusFromTemp(intExtra, z);
            CommonThermalStatusAdapter commonThermalStatusAdapter3 = CommonThermalStatusAdapter.this;
            commonThermalStatusAdapter3.mTemp = intExtra;
            BaseThermalStatusGenerator.IListener iListener = commonThermalStatusAdapter3.mListener;
            if (iListener != null) {
                iListener.onStatusGenerate(commonThermalStatusAdapter3.mStatus, intExtra);
            }
        }

        public static void com_bytedance_unitm_adapter_CommonThermalStatusAdapter$MyBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(MyBroadcastReceiver myBroadcastReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_unitm_adapter_CommonThermalStatusAdapter$MyBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(myBroadcastReceiver, context, intent);
        }

        public static void com_bytedance_unitm_adapter_CommonThermalStatusAdapter$MyBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(MyBroadcastReceiver myBroadcastReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            myBroadcastReceiver.com_bytedance_unitm_adapter_CommonThermalStatusAdapter$MyBroadcastReceiver__onReceive$___twin___(context, intent);
        }
    }

    public CommonThermalStatusAdapter(Context context, Looper looper) {
        super(context, looper);
        this.debugTemp = -1.0f;
        initThermalStatusList();
    }
}

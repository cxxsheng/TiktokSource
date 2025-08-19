package com.ss.android.ugc.aweme.lancet;

import X.C459540HtN;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes3.dex */
public class ReceiverTarget34Lancet {
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        Context context = (Context) This.get();
        C459540HtN.LIZ((Context) This.get(), broadcastReceiver);
        if (Build.VERSION.SDK_INT >= 34) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, 2);
        }
        return (Intent) Origin.call();
    }
}

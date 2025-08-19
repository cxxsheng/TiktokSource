package com.bytedance.timonbase.scene;

import X.C0IV4;
import X.C0IV6;
import X.C0IV7;
import X.C0IV8;
import X.C0IV9;
import X.C0IVA;
import X.C1243720iMR;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timonbase.scene.synchronizer.AppForegroundStatusSynchronizer;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS156S0101000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SensesUpdateBroadcastReceiver extends BroadcastReceiver {
    public static Application LIZ;
    public AsyncContext _async_context;
    public static final C0IVA LIZJ = new C0IVA();
    public static final Map<Integer, C0IV4<? extends Object>> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(0, C0IV8.LIZIZ), TuplesKt.to(1, C0IV9.LIZIZ), TuplesKt.to(2, C0IV6.LIZIZ), TuplesKt.to(3, AppForegroundStatusSynchronizer.LJ), TuplesKt.to(4, C0IV7.LIZIZ));

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public SensesUpdateBroadcastReceiver(Application application) {
        LIZ = application;
    }

    public static void LIZ(Intent intent) {
        String action;
        int intExtra;
        Object obj;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        String simpleName = null;
        if (intent != null) {
            action = intent.getAction();
        } else {
            action = null;
        }
        if (!(!Intrinsics.areEqual(action, "com.bytedance.timon.base.APP_SENSE_UPDATE_ACTION")) && (intExtra = intent.getIntExtra("sense_type", -1)) != -1) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                obj = extras.get("sense_value");
            } else {
                obj = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceive: ");
            C0IV4<? extends Object> c0iv4 = LIZIZ.get(Integer.valueOf(intExtra));
            if (c0iv4 != null) {
                simpleName = c0iv4.getClass().getSimpleName();
            }
            sb.append(simpleName);
            sb.append(':');
            sb.append(obj);
            sb.append(", type: ");
            sb.append(intExtra);
            sb.append(", pid:");
            sb.append(Process.myPid());
            C1243720iMR.LIZ("SensesUpdateBroadcastRe", StringBuilderCache.release(sb));
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS156S0101000_11(intExtra, obj, 11));
        }
    }
}

package ms.bd.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Process;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class a1 extends BroadcastReceiver {
    public static final String a;
    public static final String b;
    public static a1 c;
    public static boolean d;
    public AsyncContext _async_context;

    static {
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "6a77c4", new byte[]{41, 108, 80, 74, 90, 42, 54, 65, 114, 110, 40, 109});
        a = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "8024ef", new byte[]{42, 61, 76, 14, 88, 104, 47, 20, 103, 101, 39, 49, 68, 14, 87, 116, 47, 16, 112, 97, 42, 124, 79, 79, 78, 120, 61, 24, 96, 101, 61, 59, 78, 78, 20, 125, 50, 7, 102, 42, 38, 60});
        b = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "3a24db", new byte[]{33, 108, 76, 14, 89, 108, 36, 69, 103, 101, 44, 96, 68, 14, 86, 112, 36, 65, 112, 97, 33, 45, 79, 79, 79, 124, 54, 73, 96, 101, 54, 106, 78, 78, 21, 121, 57, 86, 102, 42, 45, 101, 71});
        d = false;
    }

    public final void ms_bd_c_a1__onReceive$___twin___(Context context, Intent intent) {
        String action = intent.getAction();
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b4a2d9", new byte[]{93, 57, 6, 79, 93, 39, 98, 20, 36, 107, 124, 56, 82, 84, 94, 45, 100, 28, 38, 103, 119, 108, 82, 71, 88, 58, 104, 26, 62, 34, 46, 118, 87, 85, 21});
        if (action == null) {
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -1125048048) {
            if (iHashCode == -516751266 && action.equals(b)) {
                l0.a();
                return;
            }
        } else if (action.equals(a)) {
            l0.b(context.getApplicationContext(), intent);
            return;
        }
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "28ff03", new byte[]{22, 52, 30, 28, 0, 51, 63, 89, 57, 57, 55, 51, 19, 27, 12, 37, 37, 16, 56, 56, 99, 40, 16, 17, 10, 45, 39, 28, 51, 120});
    }

    public final void ms_bd_c_a1_fork_by_transmit_onReceive(Context context, Intent intent) {
        ms_bd_c_a1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            ms_bd_c_a1_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void a(Context context) {
        if (!d) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(String.format(Locale.US, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d03448", new byte[]{58, 34, 82, 79, 8, 96, 34, 21, 45, 103, 120, 54, 76, 73, 5, 42}), Integer.valueOf(Process.myPid()))));
                String strTrim = bufferedReader.readLine().trim();
                try {
                    bufferedReader.close();
                } catch (Exception unused) {
                }
                if (strTrim != null && strTrim.equals(context.getPackageName())) {
                    com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d9a5d4", new byte[]{71, 62, 21, 72, 72, 55, 98, 10, 112, 107, 122, 47, 27, 71, 82, 32, 102, 12, 57, 106, 123, 40, 92});
                    c = new a1();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction(a);
                    intentFilter.addAction(b);
                    LocalBroadcastManager.getInstance(context).registerReceiver(c, intentFilter);
                    d = true;
                }
            } catch (Exception unused2) {
            }
        }
    }

    public static void ms_bd_c_a1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(a1 a1Var, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        ms_bd_c_a1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(a1Var, context, intent);
    }

    public static void ms_bd_c_a1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(a1 a1Var, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        a1Var.ms_bd_c_a1__onReceive$___twin___(context, intent);
    }
}

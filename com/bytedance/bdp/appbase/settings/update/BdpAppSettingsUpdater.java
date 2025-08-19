package com.bytedance.bdp.appbase.settings.update;

import X.C492260JCb;
import X.C492280JCd;
import X.InterfaceC492270JCc;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.settings.dao.BdpSettingsDao;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS0S1220000_11;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpAppSettingsUpdater {
    public final Context LIZ;
    public final String LIZIZ;
    public final BdpSettingsDao LIZJ;
    public final InterfaceC492270JCc LIZLLL;
    public final String LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public volatile long LJII;

    public final void LIZ() {
        BdpPool.executeQuickly(new ALambdaS842S0100000_11(this, 262));
    }

    public final void LIZIZ(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(key, "key");
        BdpPool.executeQuickly(new ALambdaS140S1200000_11(this, key, jSONObject, 3));
    }

    public BdpAppSettingsUpdater(Context mContext, String mBdpAppId, BdpSettingsDao mBdpSettingsDao, C492260JCb mUpdateCallback) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mBdpAppId, "mBdpAppId");
        Intrinsics.checkNotNullParameter(mBdpSettingsDao, "mBdpSettingsDao");
        Intrinsics.checkNotNullParameter(mUpdateCallback, "mUpdateCallback");
        this.LIZ = mContext;
        this.LIZIZ = mBdpAppId;
        this.LIZJ = mBdpSettingsDao;
        this.LIZLLL = mUpdateCallback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpAppSettingsUpdater_");
        sb.append(mBdpAppId);
        this.LJ = StringBuilderCache.release(sb);
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(216));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 263));
        this.LJI = lazy;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(mContext, (C492280JCd) lazy.getValue(), new IntentFilter("com.bytedance.bdp.settings.update"), null, null, 4);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(mContext, (C492280JCd) lazy.getValue(), new IntentFilter("com.bytedance.bdp.settings.update"), null, null);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.set1.upd.bdp109", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(this.LJ, "register settings receiver", th);
            BdpAppMonitor.statusRate(null, "mp_special_error", 8, null);
        }
    }

    public final void LIZJ(long j, String from, Function0 paramsFetcher, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(paramsFetcher, "paramsFetcher");
        Intrinsics.checkNotNullParameter(from, "from");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJII;
        if (!z && jCurrentTimeMillis < 60000) {
            String str = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot update ");
            sb.append(jCurrentTimeMillis);
            BdpLogger.i(str, StringBuilderCache.release(sb));
            return;
        }
        this.LJII = System.currentTimeMillis();
        BdpLogger.i(this.LJ, "start update", Boolean.valueOf(z), from);
        ALambdaS0S1220000_11 aLambdaS0S1220000_11 = new ALambdaS0S1220000_11(this, (BdpAppSettingsUpdater) paramsFetcher, (Function0<? extends Map<String, String>>) z, (boolean) from, (String) z2, false);
        if (j > 0) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onCPU();
            builder.delayedMillis(j);
            builder.runnable(aLambdaS0S1220000_11);
            builder.start();
            return;
        }
        BdpPool.executeQuickly(aLambdaS0S1220000_11);
    }
}

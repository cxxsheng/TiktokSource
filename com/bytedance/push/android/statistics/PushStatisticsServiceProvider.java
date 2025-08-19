package com.bytedance.push.android.statistics;

import X.C0HBG;
import X.C0HZA;
import X.C440770HAa;
import X.C449770Hdc;
import X.C449790Hde;
import X.C449800Hdf;
import X.C449850Hdk;
import android.content.Context;
import android.util.Log;
import com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class PushStatisticsServiceProvider implements IPushStatisticsExternalService {
    public final String TAG = "PushStatisticsTag-->PushStatisticsServiceProvider";

    @Override // com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService
    public boolean isEnablePushStatistics() {
        return ((C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ()).LJFF();
    }

    @Override // com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService
    public void onProcessStart() {
        C449770Hdc c449770Hdc = (C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ();
        if (c449770Hdc.LJFF()) {
            if (((ArrayList) c449770Hdc.LIZIZ.LJIILLIIL).contains(ToolUtils.LJIIJ(c449770Hdc.LIZ))) {
                C449850Hdk c449850Hdk = (C449850Hdk) C449850Hdk.LIZLLL();
                if (c449850Hdk.LIZIZ == null) {
                    synchronized (c449850Hdk) {
                        if (c449850Hdk.LIZIZ == null) {
                            c449850Hdk.LIZIZ = new C449790Hde();
                        }
                    }
                }
                C449790Hde c449790Hde = c449850Hdk.LIZIZ;
                if (!c449790Hde.a.compareAndSet(false, true)) {
                    C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "cur process has started PushStatisticsService, do nothing");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("开始统计");
                sb.append(ToolUtils.LJIIJ(c449790Hde.j));
                sb.append(" 进程的数据");
                C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb));
                C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "onProcessStart in PushStatisticsService");
                c449790Hde.e = ToolUtils.LJIIJ(c449790Hde.j);
                c449790Hde.h = C0HBG.LIZLLL();
                C0HBG.LIZ().addObserver(c449790Hde);
                C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "send MSG_ON_NEW_PROCESS_START message");
                c449790Hde.c.sendEmptyMessage(1281955);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onProcessStart: isEnablePushStatistics is false, do nothing:");
        sb2.append(Log.getStackTraceString(new Throwable()));
        C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceProvider", StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService
    public void onPushStart() {
        boolean zContains;
        C449770Hdc c449770Hdc = (C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ();
        if (!c449770Hdc.LJFF()) {
            zContains = false;
        } else {
            zContains = ((ArrayList) c449770Hdc.LIZIZ.LJIILLIIL).contains(ToolUtils.LJIIJ(c449770Hdc.LIZ));
        }
        if (!zContains) {
            C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceProvider", "onPushStart: isEnablePushStatistics is false, do nothing");
            return;
        }
        C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceProvider", "onPushStart");
        C449850Hdk c449850Hdk = (C449850Hdk) C449850Hdk.LIZLLL();
        if (c449850Hdk.LIZIZ == null) {
            synchronized (c449850Hdk) {
                if (c449850Hdk.LIZIZ == null) {
                    c449850Hdk.LIZIZ = new C449790Hde();
                }
            }
        }
        C449790Hde c449790Hde = c449850Hdk.LIZIZ;
        if (!c449790Hde.b.compareAndSet(false, true)) {
            C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "cur process has started push, do nothing");
        } else {
            if (!ToolUtils.LJJIFFI(c449790Hde.j)) {
                return;
            }
            C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "onPushStart in PushStatisticsService, start report last data");
            final C449800Hdf c449800Hdf = (C449800Hdf) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZIZ();
            c449800Hdf.getClass();
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hdg
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:25:0x00d6 A[Catch: JSONException -> 0x026b, TryCatch #4 {JSONException -> 0x026b, blocks: (B:22:0x00b0, B:24:0x00bc, B:20:0x00a7, B:25:0x00d6, B:26:0x00ff, B:28:0x0105, B:30:0x0138, B:31:0x015d, B:33:0x016c, B:35:0x0191, B:36:0x0196, B:37:0x01ab, B:39:0x01ba, B:40:0x01e0, B:42:0x022d, B:44:0x024e, B:45:0x0252, B:14:0x0091, B:16:0x009a), top: B:109:0x00bc, inners: #1 }] */
                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 1499
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC449810Hdg.run():void");
                }
            });
        }
    }

    @Override // com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService
    public long getValidDeviceDozeDuration(Context context) {
        long j;
        C449770Hdc c449770Hdc = (C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ();
        synchronized (c449770Hdc) {
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", "[getValidDeviceDozeDuration]");
            j = c449770Hdc.LIZIZ(context).LIZJ;
        }
        return j;
    }

    @Override // com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService
    public long getValidDeviceKillDuration(Context context) {
        return ((C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ()).LIZIZ(context).LJ;
    }
}

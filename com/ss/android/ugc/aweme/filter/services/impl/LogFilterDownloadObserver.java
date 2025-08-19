package com.ss.android.ugc.aweme.filter.services.impl;

import X.AbstractC1368560lbn;
import X.C1339120kqJ;
import X.C1368780lc9;
import X.C1375680lnH;
import X.C1G59;
import X.InterfaceC1368550lbm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS11S1200100_29;
import kotlin.jvm.internal.ALambdaS55S0100100_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class LogFilterDownloadObserver implements InterfaceC1368550lbm {
    @Override // X.InterfaceC1368550lbm
    public final void LIZ(C1368780lc9 filterMeta, String url, long j, AbstractC1368560lbn downloader) {
        Intrinsics.checkNotNullParameter(filterMeta, "filterMeta");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tools_use_downloader", downloader instanceof C1375680lnH);
            jSONObject.put("url", url);
            jSONObject.put("duration", String.valueOf(j));
            TerminalMonitor.monitorStatusRate("filter_download_error_rate", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fi.ser.im.log25", "ofildowsu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS55S0100100_29(j, filterMeta, 3));
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download filter name= ");
        sb.append(filterMeta.LIZJ);
        sb.append(", uri= ");
        sb.append(filterMeta.LJIIIIZZ);
        C1G59.LIZLLL(c1339120kqJ, "filter", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1368550lbm
    public final void LIZIZ(C1368780lc9 filterMeta, String url, long j, AbstractC1368560lbn downloader, Exception e, Integer num) {
        Intrinsics.checkNotNullParameter(filterMeta, "filterMeta");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        Intrinsics.checkNotNullParameter(e, "e");
        String strLJIIL = C1G59.LJIIL(e);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, strLJIIL);
            jSONObject.put("tools_use_downloader", downloader instanceof C1375680lnH);
            jSONObject.put("url", url);
            jSONObject.put("filter_id", filterMeta.LIZ);
            jSONObject.put("filter_name", filterMeta.LIZJ);
            TerminalMonitor.monitorStatusRate("filter_download_error_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fi.ser.im.log25", "ofildowfai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS11S1200100_29(j, filterMeta, num, strLJIIL, 0));
    }
}

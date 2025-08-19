package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.C1785210wRo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS1S2110100_17;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class StickPointMonitorHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(int i, boolean z) {
        if (z) {
            i = 0;
        }
        try {
            TerminalMonitor.monitorStatusRate("stickpoint_default_alg", i, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.cut2.sti2.sti4", "modefalg1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!z) {
            Throwable th2 = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th2, "default alg fail");
        }
    }

    public static void LJ(boolean z, Exception exc) {
        String strLIZ;
        int i = !z ? 1 : 0;
        try {
            JSONObject jSONObject = new JSONObject();
            if (exc == null) {
                strLIZ = "";
            } else {
                strLIZ = C1785210wRo.LIZ(exc);
            }
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, strLIZ);
            TerminalMonitor.monitorStatusRate("stickpoint_musiclist", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.cut2.sti2.sti4", "momuli", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(int i, String str, boolean z) {
        if (z) {
            i = 0;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            TerminalMonitor.monitorStatusRate("stickpoint_beats_alg", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.cut2.sti2.sti4", "mobea4alg1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!z) {
            Throwable th2 = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th2, "beats_alg fail");
        }
    }

    public static void LJI(int i, String str, boolean z) {
        if (z) {
            i = 0;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            TerminalMonitor.monitorStatusRate("stickpoint_successively_alg", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.cut2.sti2.sti4", "mosuc7alg1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!z) {
            Throwable th2 = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th2, "successively_alg fail");
        }
    }

    public static void LIZLLL(boolean z, AVMusic aVMusic, Exception exc) {
        String path;
        String musicId;
        int i = !z ? 1 : 0;
        try {
            JSONObject jSONObject = new JSONObject();
            String strLIZ = "";
            if (aVMusic == null) {
                path = "";
            } else {
                path = aVMusic.getPath();
            }
            jSONObject.put("url", path);
            if (aVMusic == null || (musicId = aVMusic.getMusicId()) == null) {
                musicId = "";
            }
            jSONObject.put("music_id", musicId);
            if (exc != null) {
                strLIZ = C1785210wRo.LIZ(exc);
            }
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, strLIZ);
            TerminalMonitor.monitorStatusRate("stickpoint_download_music", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.cut2.sti2.sti4", "momufidow", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJFF(long j, boolean z, boolean z2) {
        int i;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 1;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cast_time", j / 1000);
            if (z2) {
                i2 = 1;
            }
            jSONObject.put("cancel", i2);
            TerminalMonitor.monitorStatusRate("stickpoint_smart", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.cut2.sti2.sti4", "mosmasti2poi1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!z) {
            Throwable th2 = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th2, "smart stick point fail");
        }
    }

    public static void LIZ(boolean z, String str, String str2, Exception exc, long j) {
        CreativeMonitorExperiment.LJII("stickpoint_download_alg", new ALambdaS1S2110100_17(z, str, str2, exc, j, 0));
    }
}

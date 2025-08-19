package com.ss.android.ugc.aweme.tools.draft.monitor;

import X.C0GFS;
import X.C1G59;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C427180GiH;
import X.C427250GiO;
import X.C427260GiP;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DBTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker;
import com.ss.android.ugc.aweme.tools.draft.utils.OldDatabaseCorruption;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS12S1100100_9;
import kotlin.jvm.internal.ALambdaS38S0100100_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class DraftDBTrackService {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJI(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(throwable, "query draft crash happened");
        CreativeMonitorExperiment.LJII("draft_db_query_crash", new ALambdaS893S0100000_9(throwable, OpenOptimizeTakePhotoMaxW.OPTION_W));
        DraftMonitorLog.LJIILLIIL(throwable);
    }

    public static void LIZIZ(SQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        DraftDBLog draftDBLog = DraftDBLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("draft db onCreate, path: ");
        sb.append(db.getPath());
        DraftDBLog.LIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        DraftDBLog.LIZLLL().storeLong("short_creation_time", jCurrentTimeMillis);
        DraftDBLog.LJ(new C427260GiP("db_create", -1, -1, DraftDBLog.LIZJ(), jCurrentTimeMillis, DraftDBLog.LIZIZ(draftDBLog, jCurrentTimeMillis)));
        DraftEventTracker draftEventTracker = DraftEventTracker.LIZ;
        DraftEventTracker.LIZ(new C427180GiH(DBTrackNode.CREATED));
    }

    public static void LIZ(SQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        DraftDBLog draftDBLog = DraftDBLog.LIZ;
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("draft db corruption deleted, path: ");
        sb.append(db.getPath());
        sb.append(", isOpen: ");
        sb.append(db.isOpen());
        sb.append(", isReadOnly: ");
        sb.append(db.isReadOnly());
        sb.append('}');
        C1G59.LJII(c0gfs, "aweme-draft-monitor", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("draft db corruption trace: ");
        sb2.append(Log.getStackTraceString(new Throwable()));
        C1G59.LJII(c0gfs, "aweme-draft-monitor", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        DraftDBLog.LJ(new C427260GiP("db_corruption_deleted", -1, -1, DraftDBLog.LIZJ(), jCurrentTimeMillis, DraftDBLog.LIZIZ(draftDBLog, jCurrentTimeMillis)));
        DraftEventTracker draftEventTracker = DraftEventTracker.LIZ;
        DraftEventTracker.LIZ(new C427180GiH(DBTrackNode.CORRUPTED));
        CreativeMonitorExperiment.LJII("db_corruption_deleted", new ALambdaS893S0100000_9(db, 719));
        try {
            int iLJFF = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJFF();
            EnsureManager.ensureNotReachHere(new OldDatabaseCorruption(), "draft_database_not_tagged; db path = " + db.getPath() + "; app version = " + iLJFF);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.dra22", "modbcor4del", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZJ(SQLiteDatabase db, int i, int i2) {
        Intrinsics.checkNotNullParameter(db, "db");
        DraftDBLog draftDBLog = DraftDBLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("draft db onDowngrade, path: ");
        sb.append(db.getPath());
        DraftDBLog.LIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        DraftDBLog.LJ(new C427260GiP("db_downgrade", i, i2, DraftDBLog.LIZJ(), jCurrentTimeMillis, DraftDBLog.LIZIZ(draftDBLog, jCurrentTimeMillis)));
        DraftEventTracker draftEventTracker = DraftEventTracker.LIZ;
        DraftEventTracker.LIZ(new C427180GiH(DBTrackNode.DOWNGRADED));
    }

    public static void LIZLLL(SQLiteDatabase db, int i, int i2) {
        Intrinsics.checkNotNullParameter(db, "db");
        DraftDBLog draftDBLog = DraftDBLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("draft db onUpgrade, path: ");
        sb.append(db.getPath());
        DraftDBLog.LIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        DraftDBLog.LJ(new C427260GiP("db_upgrade", i, i2, DraftDBLog.LIZJ(), jCurrentTimeMillis, DraftDBLog.LIZIZ(draftDBLog, jCurrentTimeMillis)));
        DraftEventTracker draftEventTracker = DraftEventTracker.LIZ;
        DraftEventTracker.LIZ(new C427180GiH(DBTrackNode.UPGRADED));
    }

    public static void LJ(int i, String source, String primaryKey) {
        int i2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(primaryKey, "primaryKey");
        if (Intrinsics.areEqual(source, "publish_auto_trigger")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitor draft delete: source=");
            sb.append(source);
            sb.append(", primaryKey=");
            sb.append(primaryKey);
            DraftDBLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        if (!Intrinsics.areEqual(source, "user_click")) {
            return;
        }
        if (i <= 0) {
            i2 = -400;
        } else {
            i2 = 0;
        }
        if (i2 == 0) {
            RuntimeBehaviorManager.LJIIIIZZ("draft_delete_success");
        } else {
            RuntimeBehaviorManager.LJ("draft_delete_error", String.valueOf(i2), null, 12);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("monitor draft delete: source=");
        sb2.append(source);
        sb2.append(", primaryKey=");
        sb2.append(primaryKey);
        DraftDBLog.LIZ(StringBuilderCache.release(sb2));
    }

    public static void LJFF(boolean z, AwemeDraft draft, long j, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(draft, "draft");
        int i = 0;
        if (z) {
            CreativeMonitorExperiment.LJII("save_draft_to_db", new ALambdaS38S0100100_9(draft, j, 4));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("creative_id", draft.LJJIII());
                jSONObject.put("duration", j);
                TerminalMonitor.monitorStatusRate("aweme_draft_create_fail_rate", 0, jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.dra22", "modrdbsa", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            CreativeMonitorExperiment.LJII("save_draft_to_db", new ALambdaS12S1100100_9(draft, j, str2, 1));
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("creative_id", draft.LJJIII());
                jSONObject2.put("duration", j);
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject2.put("error_msg", str2);
                TerminalMonitor.monitorStatusRate("aweme_draft_create_fail_rate", 1, jSONObject2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dr.mon.dra22", "modrdbsa", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            i = -300;
        }
        C427250GiO.LIZ(i, "save db failed");
    }
}

package com.ss.android.ugc.aweme.tools.draft.database.utils;

import X.C426560GhH;
import X.C426570GhI;
import X.C751260TSf;
import android.database.sqlite.SQLiteDatabase;
import com.ss.android.ugc.aweme.tools.draft.monitor.DraftDBTrackService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS96S0400000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class DBVersionController {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SQLiteDatabase database, C751260TSf tables) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tables, "tables");
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ("draft_db_version_controller", "数据库版本", "创建");
        c426560GhHLIZ.LIZJ("aweme.db create start: 23");
        ALambdaS96S0400000_18 aLambdaS96S0400000_18 = new ALambdaS96S0400000_18(c426560GhHLIZ, new Ref.IntRef(), tables, database, 6);
        tables.getClass();
        Iterator it = ((LinkedHashMap) tables.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            aLambdaS96S0400000_18.invoke(((Map.Entry) it.next()).getValue());
        }
        c426560GhHLIZ.LIZJ("aweme.db create end: 23");
        DraftDBTrackService.LIZIZ(database);
    }
}

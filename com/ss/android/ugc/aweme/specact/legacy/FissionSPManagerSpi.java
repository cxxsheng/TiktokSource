package com.ss.android.ugc.aweme.specact.legacy;

import X.C14HQ;
import X.C19920412q7;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.specact.pendant.IFissionSPManager;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FissionSPManagerSpi implements IFissionSPManager {
    public static volatile FissionSPManagerSpi LIZ;

    public static FissionSPManagerSpi LIZIZ() {
        if (LIZ == null) {
            synchronized (FissionSPManagerSpi.class) {
                if (LIZ == null) {
                    LIZ = new FissionSPManagerSpi();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IFissionSPManager
    public final boolean LIZ(Context context, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        C19920412q7.LIZ.getClass();
        Cursor cursorQuery = null;
        SQLiteDatabase sQLiteDatabaseLJIIIIZZ = ShareExtServiceImpl.LJJIJL().LJIIIIZZ();
        Intrinsics.checkNotNull(sQLiteDatabaseLJIIIIZZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open_time");
        sb.append(" > ?");
        boolean z = true;
        Cursor cursorQuery2 = sQLiteDatabaseLJIIIIZZ.query(true, "app_open", null, StringBuilderCache.release(sb), new String[]{String.valueOf(C14HQ.LIZ() - (i * 86400000))}, null, null, null, null);
        if (cursorQuery2 == null) {
            return false;
        }
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(C14HQ.LIZ());
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("open_time");
            sb2.append(" = ?");
            cursorQuery = sQLiteDatabaseLJIIIIZZ.query(true, "app_open", null, StringBuilderCache.release(sb2), new String[]{String.valueOf(calendar.getTimeInMillis())}, null, null, null, null);
            if (cursorQuery.getCount() > 0) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (cursorQuery2.getCount() + i3 < i2) {
                z = false;
            }
            cursorQuery2.close();
            cursorQuery.close();
            return z;
        } catch (Throwable th) {
            cursorQuery2.close();
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }
}

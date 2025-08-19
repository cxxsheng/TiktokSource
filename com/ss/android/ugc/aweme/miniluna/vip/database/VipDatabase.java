package com.ss.android.ugc.aweme.miniluna.vip.database;

import X.C21713119ra;
import X.InterfaceC1791380wbl;
import X.InterfaceC1791400wbn;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes30.dex */
public abstract class VipDatabase extends RoomDatabase {
    public abstract InterfaceC1791380wbl LIZJ();

    public abstract InterfaceC1791400wbn LIZLLL();

    public static final class DefaultCallback extends RoomDatabase.Callback {
        public static final DefaultCallback LIZ = new DefaultCallback();

        @Override // androidx.room.RoomDatabase.Callback
        public final void onOpen(SupportSQLiteDatabase db) throws JSONException {
            Intrinsics.checkNotNullParameter(db, "db");
            super.onOpen(db);
            C21713119ra.LIZIZ.LJ("EntitlementDatabase", new ALambdaS866S0100000_35(db, 270));
        }
    }
}

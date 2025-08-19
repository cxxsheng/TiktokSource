package com.ss.android.ugc.aweme.im.incentive_chat.impl.db;

import X.C0FQE;
import X.C1740710vI2;
import X.C1789580wYr;
import X.C1789590wYs;
import X.C1789600wYt;
import X.C1789610wYu;
import X.C1855030yGQ;
import X.C559630LqQ;
import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class IncentiveChatDbHelper {
    public static IncentiveChatDatabase LIZIZ;
    public static String LIZJ;
    public static final IncentiveChatDbHelper LIZ = new IncentiveChatDbHelper();
    public static final C1789580wYr LIZLLL = new Migration() { // from class: X.0wYr
        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE progress ADD COLUMN `special_bonus` INTEGER NOT NULL DEFAULT 0");
        }
    };
    public static final C1789590wYs LJ = new Migration() { // from class: X.0wYs
        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE progress ADD COLUMN `cool_down_status` TEXT");
            database.execSQL("ALTER TABLE progress ADD COLUMN `activation_status` TEXT");
        }
    };
    public static final C1789600wYt LJFF = new Migration() { // from class: X.0wYt
        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE progress ADD COLUMN `suppression_info` TEXT");
        }
    };
    public static final C1789610wYu LJI = new Migration() { // from class: X.0wYu
        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE chat_relation ADD COLUMN `indicator_info` TEXT");
        }
    };

    public static String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive_chat__");
        sb.append(C0FQE.LIZ());
        sb.append(".db");
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ() {
        boolean zDeleteDatabase = false;
        try {
            String strLIZLLL = LIZLLL();
            Context contextLIZJ = C1740710vI2.LIZJ();
            if (contextLIZJ.getDatabasePath(strLIZLLL).exists()) {
                zDeleteDatabase = contextLIZJ.deleteDatabase(strLIZLLL);
                return zDeleteDatabase;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.db.inc10", "delcuusdb", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, zDeleteDatabase, zDeleteDatabase, 14);
            C1855030yGQ.LIZJ("del_db_error", new ALambdaS920S0100000_36(e, 210));
        }
        return zDeleteDatabase;
    }

    public final synchronized IncentiveChatDatabase LIZJ() {
        try {
            String strLIZLLL = LIZLLL();
            if (LIZIZ == null) {
                LIZIZ = LIZ(C1740710vI2.LIZJ(), strLIZLLL);
            } else if (!Intrinsics.areEqual(LIZJ, strLIZLLL)) {
                IncentiveChatDatabase incentiveChatDatabase = LIZIZ;
                if (incentiveChatDatabase != null) {
                    incentiveChatDatabase.close();
                }
                LIZIZ = LIZ(C1740710vI2.LIZJ(), strLIZLLL);
            }
            LIZJ = strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.db.inc10", "gcuusdb", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZLLL("IncentiveChatDbHelper", "getCurrentUserDb error", e);
            C1855030yGQ.LIZJ("get_db_error", new ALambdaS920S0100000_36(e, 211));
        }
        return LIZIZ;
    }

    public static IncentiveChatDatabase LIZ(Context context, final String str) {
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context, IncentiveChatDatabase.class, str);
        builderDatabaseBuilder.addMigrations(LIZLLL);
        builderDatabaseBuilder.addMigrations(LJ);
        builderDatabaseBuilder.addMigrations(LJFF);
        builderDatabaseBuilder.addMigrations(LJI);
        builderDatabaseBuilder.fallbackToDestructiveMigration();
        builderDatabaseBuilder.addCallback(new RoomDatabase.Callback() { // from class: X.0wVf
            @Override // androidx.room.RoomDatabase.Callback
            public final void onCreate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreate,dbName=");
                sb.append(str);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // androidx.room.RoomDatabase.Callback
            public final void onDestructiveMigration(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDestructiveMigration,dbName=");
                sb.append(str);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // androidx.room.RoomDatabase.Callback
            public final void onOpen(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpen,dbName=");
                sb.append(str);
                IMLog.i(StringBuilderCache.release(sb));
            }
        });
        RoomDatabase roomDatabaseBuild = builderDatabaseBuilder.build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        return (IncentiveChatDatabase) roomDatabaseBuild;
    }
}

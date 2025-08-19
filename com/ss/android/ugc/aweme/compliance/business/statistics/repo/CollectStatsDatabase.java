package com.ss.android.ugc.aweme.compliance.business.statistics.repo;

import X.C1786630wU6;
import X.C1786640wU7;
import X.InterfaceC1786600wU3;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class CollectStatsDatabase extends RoomDatabase {
    public static volatile CollectStatsDatabase LIZIZ;
    public static final C1786630wU6 LIZ = new Object() { // from class: X.0wU6
    };
    public static final C1786640wU7 LIZJ = new Migration() { // from class: X.0wU7
        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE `new_device_info_stats`(`date` TEXT NOT NULL, `type` INTEGER NOT NULL, `counter` INTEGER NOT NULL,  PRIMARY KEY(`date`,`type`) )");
            database.execSQL("INSERT INTO new_device_info_stats(date, type, counter) SELECT date, type, counter FROM device_info_stats");
            database.execSQL("DROP TABLE device_info_stats");
            database.execSQL("ALTER TABLE new_device_info_stats RENAME TO device_info_stats");
        }
    };

    public abstract InterfaceC1786600wU3 LIZJ();
}

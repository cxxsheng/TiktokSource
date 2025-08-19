package com.ss.android.ugc.aweme.pizza_impl.db;

import X.AbstractC1789980wZV;
import X.C1788550wXC;
import X.C1789620wYv;
import X.InterfaceC1789810wZE;
import X.InterfaceC1789820wZF;
import X.InterfaceC1789830wZG;
import X.InterfaceC1789840wZH;
import X.InterfaceC1789850wZI;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class PzDatabase extends RoomDatabase {
    public static PzDatabase LIZIZ;
    public static final C1789620wYv LIZ = new C1789620wYv();
    public static final C1788550wXC LIZJ = new Migration() { // from class: X.0wXC
        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            C1789680wZ1.LIZIZ("start MIGRATION_1_2");
            database.execSQL("CREATE TABLE `pz_service_config` (`service_config_key` TEXT NOT NULL, `key_type` INTEGER NOT NULL, `hash` TEXT NOT NULL, `content` TEXT NOT NULL, `domain` TEXT NOT NULL, `info` TEXT NOT NULL, PRIMARY KEY(`service_config_key`))");
            C1789680wZ1.LIZIZ("end MIGRATION_1_2");
        }
    };

    public abstract InterfaceC1789850wZI LIZJ();

    public abstract InterfaceC1789830wZG LIZLLL();

    public abstract InterfaceC1789810wZE LJ();

    public abstract AbstractC1789980wZV LJFF();

    public abstract InterfaceC1789840wZH LJI();

    public abstract InterfaceC1789820wZF LJII();
}

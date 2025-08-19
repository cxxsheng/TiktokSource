package com.ss.android.ugc.aweme.ml.video.db;

import X.InterfaceC2220301BoP;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class MLVideoDatabase extends RoomDatabase {
    public static final MLVideoDatabase LIZ;

    public abstract InterfaceC2220301BoP LIZJ();

    static {
        RoomDatabase roomDatabaseBuild = Room.databaseBuilder(AppContextManager.INSTANCE.getApplicationContext(), MLVideoDatabase.class, "ml_video_common.db").build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        LIZ = (MLVideoDatabase) roomDatabaseBuild;
    }
}

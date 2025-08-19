package com.ss.android.ugc.aweme.openplatform.manager.db;

import X.C545210LJs;
import X.InterfaceC545200LJr;
import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class OpenPlatformDbHelper {
    public static final Lazy<OpenPlatformDbHelper> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS309S0000000_12.get$arr$(339));
    public final OpenPlatformDataBase LIZ;

    public OpenPlatformDbHelper(Context context) {
        RoomDatabase roomDatabaseBuild = Room.databaseBuilder(context, OpenPlatformDataBase.class, "open_platform_data_base").build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        this.LIZ = (OpenPlatformDataBase) roomDatabaseBuild;
    }

    public final void LIZ(long j, String clientKey, String openId, String uid, String key) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC545200LJr interfaceC545200LJrLIZJ = this.LIZ.LIZJ();
        C545210LJs c545210LJs = new C545210LJs();
        c545210LJs.LIZ = clientKey;
        c545210LJs.LIZIZ = openId;
        c545210LJs.LIZJ = uid;
        c545210LJs.LIZLLL = key;
        c545210LJs.LJ = j;
        interfaceC545200LJrLIZJ.LIZ(c545210LJs);
    }

    public final void LIZIZ(long j, String clientKey, String openId, String uid, String key) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC545200LJr interfaceC545200LJrLIZJ = this.LIZ.LIZJ();
        C545210LJs c545210LJs = new C545210LJs();
        c545210LJs.LIZ = clientKey;
        c545210LJs.LIZIZ = openId;
        c545210LJs.LIZJ = uid;
        c545210LJs.LIZLLL = key;
        c545210LJs.LJ = j;
        interfaceC545200LJrLIZJ.LIZIZ(c545210LJs);
    }
}

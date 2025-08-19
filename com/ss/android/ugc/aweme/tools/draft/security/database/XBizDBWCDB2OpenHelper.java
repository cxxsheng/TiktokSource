package com.ss.android.ugc.aweme.tools.draft.security.database;

import X.C2268221DjV;
import X.C415260G9x;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draft.security.database.entity.CreationXBizEntity;
import com.tencent.wcdb.compat.DatabaseErrorHandler;
import com.tencent.wcdb.compat.SQLiteCipherSpec;
import com.tencent.wcdb.compat.SQLiteDatabase;
import com.tencent.wcdb.compat.SQLiteOpenHelper;
import com.tencent.wcdb.core.Database;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes37.dex */
public final class XBizDBWCDB2OpenHelper extends SQLiteOpenHelper {
    public static final Lazy<XBizDBWCDB2OpenHelper> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(674));

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        String currentUserID;
        InterfaceC497690JWy accountService;
        XBizDBService xBizDBService = XBizDBService.LIZIZ;
        Keva keva = C415260G9x.LIZ;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            currentUserID = accountService.getCurrentUserID();
        } else {
            currentUserID = null;
        }
        int iLIZ = XbizExprVersion.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva2 = C415260G9x.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xb_");
        sb.append(iLIZ);
        sb.append('_');
        sb.append(currentUserID);
        keva2.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
        xBizDBService.getClass();
        XBizDBService.LIZJ = jCurrentTimeMillis;
        String strBuildCreateSQL = new CreationXBizEntity().buildCreateSQL();
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL(strBuildCreateSQL);
        }
    }

    public XBizDBWCDB2OpenHelper(Context context, String name, String psw) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(psw, "psw");
        byte[] bytes = psw.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        SQLiteCipherSpec sQLiteCipherSpec = new SQLiteCipherSpec();
        sQLiteCipherSpec.setSQLCipherVersion(Database.CipherVersion.version3.ordinal());
        super(context, name, bytes, sQLiteCipherSpec, 1, new DatabaseErrorHandler() { // from class: X.14tU
            @Override // com.tencent.wcdb.compat.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                Database innerDB;
                try {
                    Keva keva = C415260G9x.LIZ;
                    C415260G9x.LIZ.clear();
                    if (sQLiteDatabase != null && (innerDB = sQLiteDatabase.getInnerDB()) != null) {
                        innerDB.removeFiles();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.sec.dat1.XBizDBWCDB2OpenHelper$1", "ocor4", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }
}

package com.ss.android.ugc.aweme.legoImp.task.kmp.sql;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.kmp.sqlite.IKmpSQLiteService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class KmpSQLiteServiceImpl implements IKmpSQLiteService {
    public static volatile KmpSQLiteServiceImpl LIZ;

    public static KmpSQLiteServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KmpSQLiteServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new KmpSQLiteServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public KmpSQLiteServiceImpl() {
        final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        new IKmpSQLiteService(applicationContext) { // from class: X.02zX
            {
                Intrinsics.checkNotNullParameter(applicationContext, "context");
            }
        };
    }
}

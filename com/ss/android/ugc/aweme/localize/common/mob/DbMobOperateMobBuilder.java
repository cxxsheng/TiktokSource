package com.ss.android.ugc.aweme.localize.common.mob;

import X.C377670Ekc;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DbMobOperateMobBuilder {
    public static final Lazy<SecureRandom> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(262));
    public final String LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public long LIZLLL;

    public DbMobOperateMobBuilder(String str) {
        this.LIZ = str;
    }

    public final boolean LIZ(C377670Ekc<?> result, boolean z) {
        String message;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!z && LJ.getValue().nextDouble() >= OutAbilityKt.LIZIZ().LIZJ().LIZ()) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action", this.LIZ);
        linkedHashMap.put("sub_action", this.LIZJ);
        linkedHashMap.put("duration", Long.valueOf(this.LIZLLL));
        if (this.LIZIZ.length() > 0) {
            linkedHashMap.put("table", this.LIZIZ);
        }
        linkedHashMap.put("success", Integer.valueOf(result.LIZJ() ? 1 : 0));
        if (!result.LIZJ()) {
            linkedHashMap.put("error_code", Integer.valueOf(result.LIZ()));
            LocalizeDbException localizeDbException = result.LIZIZ;
            if (localizeDbException == null || (message = localizeDbException.getMessage()) == null) {
                message = "";
            }
            linkedHashMap.put("error_msg", message);
        }
        OutAbilityKt.LIZ().LIZJ("uc_db_init", linkedHashMap);
        return true;
    }
}

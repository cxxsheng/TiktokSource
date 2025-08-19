package com.ss.android.ugc.aweme.localize.common.mob;

import X.C376850EjI;
import X.C377670Ekc;
import X.C377860Ekv;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import com.xiaomi.mipush.sdk.Constants;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DbSqlOperateMobBuilder {
    public static final Lazy<SecureRandom> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(263));
    public static final Lazy<SecureRandom> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(264));
    public final String LIZ;
    public final boolean LIZIZ;
    public long LIZLLL;
    public List<String> LJI;
    public String LIZJ = "";
    public String LJ = "";
    public String LJFF = "";

    public final void LIZ(StorageOperateParam param) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.LIZIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "";
        if (z && StorageOperateParam.LIZLLL.getValue().contains(param.LIZIZ)) {
            str = param.LIZIZ;
        } else if (param.LIZ == null) {
            str = "";
        } else {
            str = "business";
        }
        this.LJ = str;
        C377860Ekv c377860Ekv = param.LIZ;
        if (c377860Ekv != null && (str2 = c377860Ekv.LIZ) != null) {
            str3 = str2;
        }
        this.LJFF = str3;
    }

    public final void LIZIZ(C377670Ekc<?> result) {
        boolean z;
        String str;
        String message;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!this.LIZIZ && LJII.getValue().nextDouble() >= OutAbilityKt.LIZIZ().LIZJ().LIZJ()) {
            return;
        }
        if (this.LIZIZ && LJIIIIZZ.getValue().nextDouble() >= OutAbilityKt.LIZIZ().LIZJ().LIZLLL()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action", this.LIZJ);
        linkedHashMap.put("table", this.LIZ);
        List<String> list = this.LJI;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            List<String> list2 = this.LJI;
            if (list2 == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(239), 30, null)) == null) {
                strJoinToString$default = "";
            }
            linkedHashMap.put("tables", strJoinToString$default);
        }
        linkedHashMap.put("duration", Long.valueOf(this.LIZLLL));
        linkedHashMap.put("success", Integer.valueOf(result.LIZJ() ? 1 : 0));
        if (!result.LIZJ()) {
            linkedHashMap.put("error_code", Integer.valueOf(result.LIZ()));
            LocalizeDbException localizeDbException = result.LIZIZ;
            if (localizeDbException != null && (message = localizeDbException.getMessage()) != null) {
                str2 = message;
            }
            linkedHashMap.put("error_msg", str2);
        }
        linkedHashMap.put("enter_from", this.LJ);
        if (this.LJFF.length() > 0) {
            linkedHashMap.put("biz_enter_from", this.LJFF);
        }
        if (!this.LIZIZ) {
            linkedHashMap.put("has_sync", Integer.valueOf(C376850EjI.LIZIZ(this.LIZ) ? 1 : 0));
            linkedHashMap.put("uc_init", Integer.valueOf(LocalizeLaunchTask.LJFF ? 1 : 0));
            long j = result.LIZLLL;
            if (j >= 0) {
                linkedHashMap.put("duration_mc_deslz", Long.valueOf(j));
            }
        }
        if (this.LIZIZ) {
            str = "uc_db_data_operate_write";
        } else {
            str = "uc_db_data_operate_read";
        }
        OutAbilityKt.LIZ().LIZJ(str, linkedHashMap);
    }

    public DbSqlOperateMobBuilder(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}

package com.ss.android.ugc.aweme.localize.service.storage;

import X.C376530Eim;
import X.C376620Eiv;
import X.C376680Ej1;
import X.C376760Ej9;
import X.C376790EjC;
import X.C376850EjI;
import X.C377360Ek7;
import X.C377590EkU;
import X.C377670Ekc;
import X.C378290Elc;
import X.InterfaceC376920EjP;
import X.InterfaceC377340Ek5;
import X.InterfaceC377620EkX;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class LocalizeDataClearTask {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String table) {
        InterfaceC377620EkX interfaceC377620EkXLJ;
        Intrinsics.checkNotNullParameter(table, "table");
        Lazy<Set<String>> lazy = StorageOperateParam.LIZLLL;
        StorageOperateParam storageOperateParamLIZIZ = C377360Ek7.LIZIZ(null, "auto_clear");
        InterfaceC376920EjP interfaceC376920EjPLIZ = C376620Eiv.LIZ(table, OutAbilityKt.LIZ().LIZ());
        if (interfaceC376920EjPLIZ != null && (interfaceC377620EkXLJ = interfaceC376920EjPLIZ.LJ()) != null) {
            interfaceC377620EkXLJ.LIZLLL(new C376680Ej1(new C378290Elc("deleted", 1)), storageOperateParamLIZIZ);
            C377670Ekc<Integer> c377670EkcLJ = interfaceC377620EkXLJ.LJ(C377590EkU.LIZ(), storageOperateParamLIZIZ);
            C376760Ej9 c376760Ej9LJ = TableConfigHelper.LJ(table);
            if (c376760Ej9LJ == null) {
                return;
            }
            OutAbilityKt.LIZ().LJIIL(new C376530Eim(c376760Ej9LJ, new ALambdaS892S0100000_8(interfaceC377620EkXLJ, (InterfaceC377620EkX<? extends Object>) 307)));
            Integer num = interfaceC377620EkXLJ.LJ(C377590EkU.LIZ(), storageOperateParamLIZIZ).LIZ;
            ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearTableData ");
            sb.append(table);
            sb.append(" finish, count change ");
            sb.append(c377670EkcLJ.LIZ);
            sb.append(" -> ");
            sb.append(num);
            LocalizeLog.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    public final Object LIZIZ(Continuation<? super Unit> continuation) {
        Object objWithContext;
        long jLJIIJ = OutAbilityKt.LIZIZ().LJ().LJIIJ() * 1000;
        if (jLJIIJ <= 0) {
            LocalizeLog.LIZIZ("clearTableData skip, disable");
            return Unit.INSTANCE;
        }
        if (System.currentTimeMillis() - C376790EjC.LIZ().getLong("last_time_clear_table_rows", 0L) < jLJIIJ) {
            LocalizeLog.LIZIZ("clearTableData skip, has trigger in interval");
            return Unit.INSTANCE;
        }
        LocalizeLog.LIZIZ("clearTableData start");
        List listLIZJ = TableConfigHelper.LIZJ();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLIZJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C376760Ej9 c376760Ej9 = (C376760Ej9) next;
            if (c376760Ej9.LJI != null && C376850EjI.LIZ(c376760Ej9.LIZ, false)) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty() || (objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeDataClearTask$startForce$2(arrayList, this, null), continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objWithContext = Unit.INSTANCE;
        }
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}

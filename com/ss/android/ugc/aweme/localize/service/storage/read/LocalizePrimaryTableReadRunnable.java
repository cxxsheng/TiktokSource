package com.ss.android.ugc.aweme.localize.service.storage.read;

import X.C376900EjN;
import X.C377390EkA;
import X.C377410EkC;
import X.C377420EkD;
import X.C377440EkF;
import X.C377460EkH;
import X.C378090ElI;
import X.InterfaceC377530EkO;
import X.InterfaceC377610EkW;
import X.InterfaceC377620EkX;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class LocalizePrimaryTableReadRunnable<V extends InterfaceC377530EkO> implements InterfaceC377610EkW<C378090ElI<List<? extends V>>> {
    public final C377440EkF LIZ;

    @Override // X.InterfaceC378420Elp
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final C378090ElI<List<V>> commit() {
        InterfaceC377620EkX interfaceC377620EkXLIZLLL = C376900EjN.LIZ(this.LIZ.LIZ).LIZLLL();
        C377440EkF c377440EkF = this.LIZ;
        C378090ElI<List<V>> c378090ElILIZ = C377420EkD.LIZ(interfaceC377620EkXLIZLLL.LJIIIIZZ(c377440EkF.LIZIZ, C377390EkA.LIZ(c377440EkF.LIZJ)));
        Intrinsics.checkNotNull(c378090ElILIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.localize.storage.model.LocalizeResult<kotlin.collections.List<V of com.ss.android.ugc.aweme.localize.service.storage.read.LocalizePrimaryTableReadRunnable>>");
        return c378090ElILIZ;
    }

    public LocalizePrimaryTableReadRunnable(C377440EkF primaryTableInfo) {
        Intrinsics.checkNotNullParameter(primaryTableInfo, "primaryTableInfo");
        this.LIZ = primaryTableInfo;
    }

    @Override // X.InterfaceC378420Elp
    public final Object LIZIZ(Continuation<? super C378090ElI<List<V>>> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizePrimaryTableReadRunnable$commitSuspend$2(this, null), continuation);
    }

    @Override // X.InterfaceC377610EkW
    public final InterfaceC377610EkW LIZ(C377460EkH param, Class tableEntity) {
        Intrinsics.checkNotNullParameter(tableEntity, "tableEntity");
        Intrinsics.checkNotNullParameter(param, "param");
        return new LocalizeJoinTableQueryRunnable(this.LIZ, CollectionsKt__CollectionsJVMKt.listOf(new C377410EkC(tableEntity, param.LIZ, true)));
    }
}

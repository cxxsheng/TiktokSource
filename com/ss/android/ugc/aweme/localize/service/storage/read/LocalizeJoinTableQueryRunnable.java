package com.ss.android.ugc.aweme.localize.service.storage.read;

import X.C377410EkC;
import X.C377430EkE;
import X.C377440EkF;
import X.C377460EkH;
import X.C378090ElI;
import X.InterfaceC377610EkW;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.localize.service.storage.read.query.MultiTableJoinQueryTask;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class LocalizeJoinTableQueryRunnable implements InterfaceC377610EkW<C378090ElI<List<? extends C377430EkE>>> {
    public final C377440EkF LIZ;
    public final List<C377410EkC> LIZIZ;

    @Override // X.InterfaceC378420Elp
    public final Object commit() {
        return new MultiTableJoinQueryTask(this.LIZ, this.LIZIZ).LIZLLL();
    }

    @Override // X.InterfaceC378420Elp
    public final Object LIZIZ(Continuation<? super C378090ElI<List<C377430EkE>>> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeJoinTableQueryRunnable$commitSuspend$2(this, null), continuation);
    }

    public LocalizeJoinTableQueryRunnable(C377440EkF primaryInfo, List<C377410EkC> _joinTableList) {
        Intrinsics.checkNotNullParameter(primaryInfo, "primaryInfo");
        Intrinsics.checkNotNullParameter(_joinTableList, "_joinTableList");
        this.LIZ = primaryInfo;
        this.LIZIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) _joinTableList);
    }

    @Override // X.InterfaceC377610EkW
    public final InterfaceC377610EkW LIZ(C377460EkH param, Class tableEntity) {
        Intrinsics.checkNotNullParameter(tableEntity, "tableEntity");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZIZ.add(new C377410EkC(tableEntity, param.LIZ, true));
        return this;
    }
}

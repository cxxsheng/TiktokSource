package com.ss.android.ugc.aweme.localize.core.sync.fronted;

import X.C376740Ej7;
import X.C376770EjA;
import X.C376780EjB;
import X.C376850EjI;
import X.InterfaceC376810EjE;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager;
import com.ss.android.ugc.aweme.localize.core.sync.SyncTask;
import com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncDataLoadedHandler;
import com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode;
import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.fronted.LocalizeFrontedDataHelper$onReceive$1", f = "LocalizeFrontedDataHelper.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeFrontedDataHelper$onReceive$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $tables;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeFrontedDataHelper$onReceive$1(List<String> list, Continuation<? super LocalizeFrontedDataHelper$onReceive$1> continuation) {
        super(2, continuation);
        this.$tables = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeFrontedDataHelper$onReceive$1(this.$tables, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            LocalizeSyncManager localizeSyncManager = LocalizeSyncManager.LIZ;
            List<String> list = this.$tables;
            C376740Ej7 c376740Ej7 = new C376740Ej7(2);
            this.label = 1;
            if (!LocalizeUtils.LIZJ() || LocalizeSyncManager.LIZIZ.LIZ) {
                objLIZ = Unit.INSTANCE;
            } else {
                final ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    String table = (String) obj2;
                    if (TableConfigHelper.LIZLLL(table).LIZJ == SyncMode.Single && C376850EjI.LIZJ(table)) {
                        C376770EjA c376770EjA = LocalizeSyncManager.LIZIZ;
                        c376770EjA.getClass();
                        Intrinsics.checkNotNullParameter(table, "table");
                        if (!c376770EjA.LIZIZ.contains(table)) {
                            arrayList.add(obj2);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    objLIZ = Unit.INSTANCE;
                } else {
                    InterfaceC376810EjE interfaceC376810EjE = new InterfaceC376810EjE(arrayList) { // from class: X.0EjD
                        public final List<String> LIZ;

                        {
                            Intrinsics.checkNotNullParameter(arrayList, "tables");
                            this.LIZ = arrayList;
                        }

                        @Override // X.InterfaceC376810EjE
                        public final Object LIZ(C376740Ej7 c376740Ej72, Continuation<? super Result<C376820EjF>> continuation) {
                            C376820EjF c376820EjF = new C376820EjF(this.LIZ, null);
                            Result.m1866constructorimpl(c376820EjF);
                            return c376820EjF;
                        }
                    };
                    SingleSyncNode singleSyncNode = new SingleSyncNode();
                    singleSyncNode.LIZ = new SingleSyncDataLoadedHandler(c376740Ej7);
                    singleSyncNode.LIZIZ = new C376780EjB();
                    objLIZ = new SyncTask(c376740Ej7, interfaceC376810EjE, singleSyncNode).LIZ(this);
                    if (objLIZ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objLIZ = Unit.INSTANCE;
                    }
                }
            }
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

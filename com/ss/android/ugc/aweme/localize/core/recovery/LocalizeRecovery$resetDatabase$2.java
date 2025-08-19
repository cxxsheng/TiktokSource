package com.ss.android.ugc.aweme.localize.core.recovery;

import O.O;
import X.C376590Eis;
import X.C376620Eiv;
import X.C376760Ej9;
import X.C376970EjU;
import X.C377800Ekp;
import X.InterfaceC376580Eir;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.core.storage.db.LocalizeDbManager;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery$resetDatabase$2", f = "LocalizeRecovery.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeRecovery$resetDatabase$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public LocalizeRecovery$resetDatabase$2(Continuation<? super LocalizeRecovery$resetDatabase$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeRecovery$resetDatabase$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String uid = OutAbilityKt.LIZ().LIZ();
            Intrinsics.checkNotNullParameter(uid, "uid");
            C376620Eiv.LIZJ();
            ConcurrentHashMap<String, InterfaceC376580Eir> concurrentHashMap = LocalizeDbManager.LIZ;
            LocalizeDbManager.LJ().lock();
            try {
                LocalizeDbManager.LIZIZ = true;
                String strLIZJ = LocalizeDbManager.LIZJ(uid);
                LocalizeLog.LIZ().LIZ(C376970EjU.LIZIZ, O.C("closeAllAndDelete, ", strLIZJ));
                LocalizeDbManager.LIZ();
                C377800Ekp.LIZIZ.LIZJ().deleteDatabase(strLIZJ);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.co.sto1.db.LocalizeDbManager", "closeAllAndDeleteUserDb", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LocalizeDbManager.LIZIZ = false;
            LocalizeDbManager.LJ().unlock();
            C376620Eiv.LIZJ();
            Iterator it = ((ArrayList) TableConfigHelper.LIZJ()).iterator();
            while (it.hasNext()) {
                C376590Eis.LIZ(((C376760Ej9) it.next()).LIZ);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

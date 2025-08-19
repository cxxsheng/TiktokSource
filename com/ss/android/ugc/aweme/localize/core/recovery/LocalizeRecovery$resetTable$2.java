package com.ss.android.ugc.aweme.localize.core.recovery;

import X.C376590Eis;
import X.C376620Eiv;
import X.C376630Eiw;
import X.C376760Ej9;
import X.InterfaceC376580Eir;
import X.InterfaceC376920EjP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.core.storage.db.LocalizeDbManager;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery$resetTable$2", f = "LocalizeRecovery.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeRecovery$resetTable$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ boolean $resetFlag;
    public final /* synthetic */ String $table;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeRecovery$resetTable$2(String str, boolean z, Continuation<? super LocalizeRecovery$resetTable$2> continuation) {
        super(2, continuation);
        this.$table = str;
        this.$resetFlag = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeRecovery$resetTable$2(this.$table, this.$resetFlag, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = TableConfigHelper.LIZ;
            C376760Ej9 c376760Ej9LIZLLL = TableConfigHelper.LIZLLL(this.$table);
            Intrinsics.checkNotNullParameter(c376760Ej9LIZLLL, "<this>");
            boolean z = false;
            if (!StringsKt__StringsKt.isBlank(c376760Ej9LIZLLL.LIZ)) {
                ConcurrentHashMap<String, InterfaceC376580Eir> concurrentHashMap = LocalizeDbManager.LIZ;
                String table = this.$table;
                String uid = OutAbilityKt.LIZ().LIZ();
                Intrinsics.checkNotNullParameter(table, "table");
                Intrinsics.checkNotNullParameter(uid, "uid");
                InterfaceC376580Eir interfaceC376580EirLIZLLL = LocalizeDbManager.LIZLLL(uid);
                LocalizeDbManager.LJ().lock();
                try {
                    LocalizeDbManager.LIZIZ = true;
                    interfaceC376580EirLIZLLL.LIZ(table);
                    Result.m1866constructorimpl(interfaceC376580EirLIZLLL.LIZIZ(table, c376760Ej9LIZLLL));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.co.sto1.db.LocalizeDbManager", "reCreateTable", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                LocalizeDbManager.LIZIZ = false;
                LocalizeDbManager.LJ().unlock();
                String tableName = this.$table;
                Intrinsics.checkNotNullParameter(tableName, "tableName");
                Iterator<Map.Entry<String, C376630Eiw>> it = C376620Eiv.LIZ.entrySet().iterator();
                while (it.hasNext()) {
                    C376630Eiw value = it.next().getValue();
                    value.getClass();
                    InterfaceC376920EjP<?> interfaceC376920EjPRemove = value.LIZIZ.remove(tableName);
                    if (interfaceC376920EjPRemove != null) {
                        interfaceC376920EjPRemove.release();
                    }
                }
                if (this.$resetFlag) {
                    C376590Eis.LIZ(this.$table);
                }
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

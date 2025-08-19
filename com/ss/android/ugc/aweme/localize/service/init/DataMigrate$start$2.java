package com.ss.android.ugc.aweme.localize.service.init;

import X.C376620Eiv;
import X.C376700Ej3;
import X.C376760Ej9;
import X.C376790EjC;
import X.C376850EjI;
import X.C377360Ek7;
import X.C377590EkU;
import X.C377670Ekc;
import X.C378640EmB;
import X.InterfaceC376920EjP;
import X.InterfaceC377340Ek5;
import X.InterfaceC377620EkX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS90S1200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.init.DataMigrate$start$2", f = "DataMigrate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DataMigrate$start$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DataMigrate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataMigrate$start$2(DataMigrate dataMigrate, Continuation<? super DataMigrate$start$2> continuation) {
        super(2, continuation);
        this.this$0 = dataMigrate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataMigrate$start$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (OutAbilityKt.LIZIZ().getConfig().LIZJ() && LocalizeUtils.LIZJ()) {
                LocalizeLog.LIZIZ("try start DataMigrate");
                this.this$0.LIZ = true;
                List listLIZJ = TableConfigHelper.LIZJ();
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) listLIZJ).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    C376760Ej9 c376760Ej9 = (C376760Ej9) next;
                    if (C376850EjI.LIZ(c376760Ej9.LIZ, false) && !C376850EjI.LIZIZ(c376760Ej9.LIZ) && c376760Ej9.LIZJ.isSingleMode() && C376790EjC.LIZLLL(c376760Ej9.LIZ) == 0) {
                        arrayList.add(next);
                    }
                }
                DataMigrate dataMigrate = this.this$0;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String tableName = ((C376760Ej9) it2.next()).LIZ;
                    dataMigrate.getClass();
                    ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("try migrate ");
                    sb.append(tableName);
                    LocalizeLog.LIZIZ(StringBuilderCache.release(sb));
                    OutAbilityKt.LIZ().LJIIJJI();
                    C378640EmB c378640EmB = C378640EmB.LIZ;
                    C376760Ej9 c376760Ej9LJ = TableConfigHelper.LJ(tableName);
                    if (c376760Ej9LJ != null) {
                        Object objLIZJ = c378640EmB.LIZJ(c376760Ej9LJ.LIZIZ, tableName);
                        String message = null;
                        if (Result.m1872isFailureimpl(objLIZJ)) {
                            obj2 = null;
                        } else {
                            obj2 = objLIZJ;
                        }
                        C376700Ej3 c376700Ej3 = (C376700Ej3) obj2;
                        if (c376700Ej3 == null) {
                            C376790EjC.LJIIIIZZ(1, tableName);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("try migrate ");
                            sb2.append(tableName);
                            sb2.append(", loadTableDataForMigrate failed, ");
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLIZJ);
                            if (thM1869exceptionOrNullimpl != null) {
                                message = thM1869exceptionOrNullimpl.getMessage();
                            }
                            sb2.append(message);
                            LocalizeLog.LIZIZ(StringBuilderCache.release(sb2));
                        } else {
                            Intrinsics.checkNotNullParameter(tableName, "tableName");
                            if (C376790EjC.LJFF(tableName)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("try migrate ");
                                sb3.append(tableName);
                                sb3.append(" skip, already sync at new arch");
                                LocalizeLog.LIZIZ(StringBuilderCache.release(sb3));
                            } else {
                                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                InterfaceC376920EjP interfaceC376920EjPLIZ = C376620Eiv.LIZ(tableName, OutAbilityKt.LIZ().LIZ());
                                if (interfaceC376920EjPLIZ != null) {
                                    if (c376700Ej3.LIZ.length() > 0 && (!c376700Ej3.LIZIZ.isEmpty())) {
                                        try {
                                            objCreateFailure = c376700Ej3.LIZIZ;
                                            Intrinsics.checkNotNull(objCreateFailure, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Nothing>");
                                            Result.m1866constructorimpl(objCreateFailure);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.se.ini.DataMigrate", "migrateOne", "java/lang/Throwable", ProfileManager.VERSION);
                                            String message2 = th.getMessage();
                                            if (message2 == null) {
                                                message2 = "";
                                            }
                                            LocalizeUtils.LIZLLL(message2);
                                            objCreateFailure = ResultKt.createFailure(th);
                                            Result.m1866constructorimpl(objCreateFailure);
                                        }
                                        if (Result.m1873isSuccessimpl(objCreateFailure)) {
                                            InterfaceC377620EkX interfaceC377620EkXLIZLLL = interfaceC376920EjPLIZ.LIZLLL();
                                            Lazy<Set<String>> lazy = StorageOperateParam.LIZLLL;
                                            C377670Ekc<Unit> c377670EkcLIZIZ = interfaceC377620EkXLIZLLL.LIZIZ((List) objCreateFailure, C377360Ek7.LIZIZ(null, "migrate"));
                                            ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap2 = LocalizeLog.LIZ;
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("real migrate ");
                                            sb4.append(tableName);
                                            sb4.append(", rows:");
                                            sb4.append(c376700Ej3.LIZIZ.size());
                                            sb4.append(", isSuccess:");
                                            sb4.append(c377670EkcLIZIZ.LIZJ());
                                            LocalizeLog.LIZIZ(StringBuilderCache.release(sb4));
                                            if (c377670EkcLIZIZ.LIZJ()) {
                                                interfaceC376920EjPLIZ.LJ().LJ(C377590EkU.LIZ(), C377360Ek7.LIZIZ(null, "migrate")).LIZLLL(new ALambdaS90S1200000_8(booleanRef, tableName, c376700Ej3, 5));
                                            }
                                        }
                                        Result.m1865boximpl(objCreateFailure);
                                    } else {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("try migrate ");
                                        sb5.append(tableName);
                                        sb5.append(" skip, data empty, row_count:");
                                        sb5.append(c376700Ej3.LIZIZ.size());
                                        LocalizeLog.LIZIZ(StringBuilderCache.release(sb5));
                                    }
                                    if (!booleanRef.element) {
                                        C376790EjC.LJIIIIZZ(1, tableName);
                                    }
                                }
                            }
                        }
                    }
                }
                this.this$0.LIZ = false;
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

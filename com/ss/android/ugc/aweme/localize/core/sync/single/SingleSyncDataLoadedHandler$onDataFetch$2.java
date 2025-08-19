package com.ss.android.ugc.aweme.localize.core.sync.single;

import X.C376540Ein;
import X.C376550Eio;
import X.C376620Eiv;
import X.C376670Ej0;
import X.C376720Ej5;
import X.C376750Ej8;
import X.C376790EjC;
import X.C376880EjL;
import X.C377360Ek7;
import X.InterfaceC376920EjP;
import X.InterfaceC377340Ek5;
import X.InterfaceC377620EkX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncDataLoadedHandler$onDataFetch$2", f = "SingleSyncDataLoadedHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SingleSyncDataLoadedHandler$onDataFetch$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C376750Ej8 $data;
    public int label;
    public final /* synthetic */ SingleSyncDataLoadedHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSyncDataLoadedHandler$onDataFetch$2(SingleSyncDataLoadedHandler singleSyncDataLoadedHandler, C376750Ej8 c376750Ej8, Continuation<? super SingleSyncDataLoadedHandler$onDataFetch$2> continuation) {
        super(2, continuation);
        this.this$0 = singleSyncDataLoadedHandler;
        this.$data = c376750Ej8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleSyncDataLoadedHandler$onDataFetch$2(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SingleSyncDataLoadedHandler singleSyncDataLoadedHandler = this.this$0;
            C376750Ej8 c376750Ej8 = this.$data;
            singleSyncDataLoadedHandler.getClass();
            String str2 = "";
            String str3 = c376750Ej8.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDataFetch, ");
            sb.append(c376750Ej8);
            String strRelease = StringBuilderCache.release(sb);
            InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL = LocalizeLog.LIZLLL(str3);
            C376880EjL c376880EjL = C376880EjL.LIZIZ;
            interfaceC377340Ek5LIZLLL.LIZ(c376880EjL, strRelease);
            if (str3.length() != 0) {
                if (C376720Ej5.LIZ(singleSyncDataLoadedHandler.LIZ)) {
                    LocalizeLog.LIZLLL(str3).LIZ(c376880EjL, "uidChange, before write data");
                } else {
                    InterfaceC376920EjP interfaceC376920EjPLIZ = C376620Eiv.LIZ(str3, singleSyncDataLoadedHandler.LIZ.LIZIZ);
                    if (interfaceC376920EjPLIZ == null) {
                        LocalizeLog.LIZLLL(str3).LIZ(c376880EjL, "onDataFetch, write failed, empty storage");
                    } else {
                        InterfaceC377620EkX interfaceC377620EkXLIZJ = interfaceC376920EjPLIZ.LIZJ();
                        try {
                            objCreateFailure = c376750Ej8.LIZJ;
                            Intrinsics.checkNotNull(objCreateFailure, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Nothing>");
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.co.sy.sin.SingleSyncDataLoadedHandler", "rea1h", "java/lang/Throwable", ProfileManager.VERSION);
                            String message = th.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            LocalizeUtils.LIZLLL(message);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            List listEmptyList = (List) objCreateFailure;
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            if (c376750Ej8.LJFF) {
                                if (c376750Ej8.LJI) {
                                    Lazy<Set<String>> lazy = StorageOperateParam.LIZLLL;
                                    interfaceC377620EkXLIZJ.LIZJ(listEmptyList, C377360Ek7.LIZ(true), new ALambdaS184S1100000_8(str3, c376750Ej8, 8));
                                } else {
                                    Lazy<Set<String>> lazy2 = StorageOperateParam.LIZLLL;
                                    interfaceC377620EkXLIZJ.LIZIZ(listEmptyList, C377360Ek7.LIZ(true));
                                    String str4 = c376750Ej8.LJ;
                                    if (str4 != null) {
                                        str2 = str4;
                                    }
                                    C376790EjC.LJII(str3, str2, SyncSampleEntry.TYPE);
                                    C376790EjC.LJIIJ(str3, true);
                                }
                            } else {
                                if (!c376750Ej8.LIZLLL.isEmpty()) {
                                    C376670Ej0 c376670Ej0 = new C376670Ej0(c376750Ej8.LIZLLL);
                                    Lazy<Set<String>> lazy3 = StorageOperateParam.LIZLLL;
                                    interfaceC377620EkXLIZJ.LIZLLL(c376670Ej0, C377360Ek7.LIZ(false));
                                }
                                Lazy<Set<String>> lazy4 = StorageOperateParam.LIZLLL;
                                interfaceC377620EkXLIZJ.LIZIZ(listEmptyList, C377360Ek7.LIZ(false));
                                String str5 = c376750Ej8.LJ;
                                if (str5 != null) {
                                    str2 = str5;
                                }
                                C376790EjC.LJII(str3, str2, SyncSampleEntry.TYPE);
                                if (!C376790EjC.LJFF(str3)) {
                                    C376790EjC.LJIIJ(str3, true);
                                }
                            }
                            if (singleSyncDataLoadedHandler.LIZ.LIZ == 1) {
                                boolean z = C376540Ein.LIZIZ;
                                if (C376540Ein.LIZ != 0) {
                                    Set<String> set = C376540Ein.LIZJ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(str3);
                                    sb2.append('_');
                                    sb2.append(OutAbilityKt.LIZ().LIZ());
                                    if (!set.contains(StringBuilderCache.release(sb2))) {
                                        C376550Eio c376550Eio = new C376550Eio(str3);
                                        if (C376540Ein.LIZIZ) {
                                            str = "switch_account";
                                        } else {
                                            str = "launch";
                                        }
                                        c376550Eio.LIZIZ = str;
                                        c376550Eio.LIZJ = true;
                                        C376540Ein.LIZ(c376550Eio);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

package com.bytedance.oscar.channel;

import O.O;
import X.C0WE2;
import X.C823930WDs;
import X.C857760Xe7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.channel.model.ServerCmd;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.oscar.channel.CmdManager$initPrepareCaseRecordData$1", f = "CmdManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class CmdManager$initPrepareCaseRecordData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $prepareCaseRecordCmd;
    public int label;
    public CoroutineScope p$;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdManager$initPrepareCaseRecordData$1(String str, Continuation continuation) {
        super(2, continuation);
        this.$prepareCaseRecordCmd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CmdManager$initPrepareCaseRecordData$1 cmdManager$initPrepareCaseRecordData$1 = new CmdManager$initPrepareCaseRecordData$1(this.$prepareCaseRecordCmd, continuation);
        cmdManager$initPrepareCaseRecordData$1.p$ = (CoroutineScope) obj;
        return cmdManager$initPrepareCaseRecordData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        Object objInvoke;
        DirectorModuleApi directorModuleApi;
        Object objInvoke2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (((ServerCmd) GsonProtectorUtils.fromJson(C857760Xe7.LIZ, this.$prepareCaseRecordCmd, ServerCmd.class)).getData().getSessionType() == 0) {
                Object obj2 = null;
                if (C0WE2.LIZ) {
                    Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                    if (function0 != null) {
                        objInvoke2 = function0.invoke();
                    } else {
                        objInvoke2 = null;
                    }
                    if (objInvoke2 instanceof DirectorModuleApi) {
                        obj2 = objInvoke2;
                    }
                    directorModuleApi = (DirectorModuleApi) obj2;
                    if (directorModuleApi == null) {
                        throw new RuntimeException(O.C("get ", DirectorModuleApi.class.getName(), " before init, please check your init logic, and ensure deploy by reflect in SpearCollector"));
                    }
                } else {
                    try {
                        Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                        if (function02 != null) {
                            objInvoke = function02.invoke();
                        } else {
                            objInvoke = null;
                        }
                        if (!(objInvoke instanceof DirectorModuleApi)) {
                            objInvoke = null;
                        }
                        directorModuleApi = (DirectorModuleApi) objInvoke;
                        if (directorModuleApi != null) {
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.os.cha1.CmdManager$initPrepareCaseRecordData$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                directorModuleApi.startCapture();
            }
            CmdManager cmdManager = CmdManager.LJJI;
            String str = this.$prepareCaseRecordCmd;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            CmdManager.LJII(str, true, true);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

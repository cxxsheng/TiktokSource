package com.ss.android.ugc.aweme.localize.service.init;

import X.C376500Eij;
import X.C376760Ej9;
import X.C376790EjC;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$doSthOnAppLaunch$2", f = "LocalizeLaunchTask.kt", i = {}, l = {52, 58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeLaunchTask$doSthOnAppLaunch$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LocalizeLaunchTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeLaunchTask$doSthOnAppLaunch$2(LocalizeLaunchTask localizeLaunchTask, Continuation<? super LocalizeLaunchTask$doSthOnAppLaunch$2> continuation) {
        super(2, continuation);
        this.this$0 = localizeLaunchTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeLaunchTask$doSthOnAppLaunch$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            LocalizeLog.LIZIZ("doSthOnAppLaunch");
            LocalizeRecovery localizeRecovery = new LocalizeRecovery();
            this.label = 1;
            obj = localizeRecovery.LIZLLL(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!((C376500Eij) obj).LIZ && !(!r8.LIZIZ.isEmpty())) {
            z = false;
            if (!this.this$0.LIZ) {
            }
            return Unit.INSTANCE;
        }
        z = true;
        this.this$0.LIZLLL.getValue().getClass();
        Iterator it = ((ArrayList) TableConfigHelper.LIZJ()).iterator();
        while (it.hasNext()) {
            C376790EjC.LJIIIIZZ(1, ((C376760Ej9) it.next()).LIZ);
        }
        LocalizeLaunchTask localizeLaunchTask = this.this$0;
        InitTaskFrom initTaskFrom = InitTaskFrom.ColdLaunch;
        this.label = 2;
        localizeLaunchTask.getClass();
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeLaunchTask$initData$2(localizeLaunchTask, initTaskFrom, z, null), this);
        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objWithContext = Unit.INSTANCE;
        }
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}

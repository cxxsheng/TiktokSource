package com.ss.android.ugc.aweme.im.sdk.core;

import X.C1848800y6N;
import X.C23471091m;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$getUser$4", f = "IMUserRepository.kt", i = {}, l = {323}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$getUser$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<IMUser, Unit> $callback;
    public final /* synthetic */ boolean $isMainThread;
    public final /* synthetic */ UserRequestParam $p;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMUserRepository$getUser$4(Function1<? super IMUser, Unit> function1, UserRequestParam userRequestParam, boolean z, long j, Continuation<? super IMUserRepository$getUser$4> continuation) {
        super(2, continuation);
        this.$callback = function1;
        this.$p = userRequestParam;
        this.$isMainThread = z;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$getUser$4(this.$callback, this.$p, this.$isMainThread, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            IMUserRepository.LIZ.getClass();
            CoroutineContext coroutineContextLJJIIJ = IMUserRepository.LJJIIJ(true);
            IMUserRepository$getUser$4$dbUser$1 iMUserRepository$getUser$4$dbUser$1 = new IMUserRepository$getUser$4$dbUser$1(this.$p, null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineContextLJJIIJ, iMUserRepository$getUser$4$dbUser$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (objWithContext != null) {
            UserRequestParam userRequestParam = this.$p;
            IMContactAdaptDataLayer.LIZ.getClass();
            if (!IMContactAdaptDataLayer.LJIIJ()) {
                IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(objWithContext);
                iMUserRepository.getClass();
                IMUserRepository.LJJJJ(listMutableListOf);
            } else if (!userRequestParam.LJFF) {
                IMUserRepository iMUserRepository2 = IMUserRepository.LIZ;
                List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(objWithContext);
                iMUserRepository2.getClass();
                IMUserRepository.LJJJJ(listMutableListOf2);
            }
            IMUserRepository iMUserRepository3 = IMUserRepository.LIZ;
            Function1<IMUser, Unit> function1 = this.$callback;
            UserRequestParam userRequestParam2 = this.$p;
            String str = userRequestParam2.LJ;
            UserRequestParam.Scene scene = userRequestParam2.LJI;
            boolean z3 = this.$isMainThread;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
            if (function1 != 0) {
                function1.invoke(objWithContext);
            }
            String str2 = C1848800y6N.LIZ;
            if (function1 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1848800y6N.LLIIIL(true, str, scene, "db", false, z3, jCurrentTimeMillis, z2, 1, 1);
            if (this.$p.LJIIIIZZ) {
                IMUserRepository iMUserRepository4 = IMUserRepository.LIZ;
                UserRequestParam.Scene scene2 = UserRequestParam.Scene.CACHE_DB;
                List listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(objWithContext);
                iMUserRepository4.getClass();
                IMUserRepository.LJJIIZI(scene2, listMutableListOf3);
            }
            return Unit.INSTANCE;
        }
        int i2 = C23471091m.LIZ[this.$p.LJI.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                IMUserRepository iMUserRepository5 = IMUserRepository.LIZ;
                UserRequestParam userRequestParam3 = this.$p;
                long j = this.$startTime;
                Function1<IMUser, Unit> function12 = this.$callback;
                iMUserRepository5.getClass();
                IMUserRepository.LJI(userRequestParam3, j, function12);
            }
        } else {
            IMUserRepository iMUserRepository6 = IMUserRepository.LIZ;
            Function1<IMUser, Unit> function13 = this.$callback;
            UserRequestParam userRequestParam4 = this.$p;
            String str3 = userRequestParam4.LJ;
            UserRequestParam.Scene scene3 = userRequestParam4.LJI;
            boolean z4 = this.$isMainThread;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.$startTime;
            if (function13 != null) {
                function13.invoke(null);
            }
            String str4 = C1848800y6N.LIZ;
            if (function13 != null) {
                z = true;
            } else {
                z = false;
            }
            C1848800y6N.LLIIIL(false, str3, scene3, "db", false, z4, jCurrentTimeMillis2, z, 1, 0);
        }
        return Unit.INSTANCE;
    }
}

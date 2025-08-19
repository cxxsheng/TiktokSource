package com.ss.android.ugc.aweme.setting.ui;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$cleanAppCache$2$cleanAppCache$1", f = "IMDBRepairActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class IMDBRepairActivityV2$cleanAppCache$2$cleanAppCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Double>, Object> {
    public int label;

    public IMDBRepairActivityV2$cleanAppCache$2$cleanAppCache$1(Continuation<? super IMDBRepairActivityV2$cleanAppCache$2$cleanAppCache$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMDBRepairActivityV2$cleanAppCache$2$cleanAppCache$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Double> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.DoubleRef doubleRef = new Ref.DoubleRef();
            try {
                doubleRef.element = DiskCacheService.LJII().LJ("IMDBRepairActivityV2", null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$cleanAppCache$2$cleanAppCache$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boxing.boxDouble(doubleRef.element);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

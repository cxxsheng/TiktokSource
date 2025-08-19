package com.ss.android.ugc.aweme.bullet.bridge.framework.detail;

import X.InterfaceC537170KvI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer$handle$1", f = "FEDataContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FEDataContainer$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC537170KvI $iReturn;
    public final /* synthetic */ JSONObject $params;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FEDataContainer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FEDataContainer$handle$1(FEDataContainer fEDataContainer, JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI, Continuation<? super FEDataContainer$handle$1> continuation) {
        super(2, continuation);
        this.this$0 = fEDataContainer;
        this.$params = jSONObject;
        this.$iReturn = interfaceC537170KvI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FEDataContainer$handle$1 fEDataContainer$handle$1 = new FEDataContainer$handle$1(this.this$0, this.$params, this.$iReturn, continuation);
        fEDataContainer$handle$1.L$0 = obj;
        return fEDataContainer$handle$1;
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
            this.this$0.g.lock();
            try {
                this.this$0.LIZ(this.$iReturn, this.$params);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.fra1.de.FEDataContainer$handle$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.this$0.g.unlock();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

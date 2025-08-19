package com.ss.android.ugc.aweme.poi.anchor.task.publish;

import X.C16XC;
import X.C16XH;
import X.C16YA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.task.publish.PoiTaskExtensionViewModel$fetchEntranceInfo$1", f = "PoiTaskExtensionViewModel.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class PoiTaskExtensionViewModel$fetchEntranceInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $contentType;
    public int label;
    public final /* synthetic */ C16YA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiTaskExtensionViewModel$fetchEntranceInfo$1(C16YA c16ya, String str, Continuation<? super PoiTaskExtensionViewModel$fetchEntranceInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = c16ya;
        this.$contentType = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiTaskExtensionViewModel$fetchEntranceInfo$1(this.this$0, this.$contentType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C16XH c16xh = this.this$0.a;
                String str = this.$contentType;
                this.label = 1;
                obj = c16xh.LIZJ(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C16XC c16xc = (C16XC) obj;
            C16YA c16ya = this.this$0;
            c16ya.b = c16xc;
            c16ya.c.postValue(Boxing.boxBoolean(c16xc.LIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.PoiTaskExtensionViewModel$fetchEntranceInfo$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.this$0.c.postValue(Boxing.boxBoolean(false));
        }
        return Unit.INSTANCE;
    }
}

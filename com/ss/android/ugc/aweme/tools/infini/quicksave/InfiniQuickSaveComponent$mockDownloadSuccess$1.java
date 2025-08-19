package com.ss.android.ugc.aweme.tools.infini.quicksave;

import X.C2268221DjV;
import X.C2274291DtI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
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
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$mockDownloadSuccess$1", f = "InfiniQuickSaveComponent.kt", i = {}, l = {1012}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfiniQuickSaveComponent$mockDownloadSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bizTag;
    public final /* synthetic */ long $time;
    public int label;
    public final /* synthetic */ InfiniQuickSaveComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniQuickSaveComponent$mockDownloadSuccess$1(InfiniQuickSaveComponent infiniQuickSaveComponent, String str, long j, Continuation<? super InfiniQuickSaveComponent$mockDownloadSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniQuickSaveComponent;
        this.$bizTag = str;
        this.$time = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniQuickSaveComponent$mockDownloadSuccess$1(this.this$0, this.$bizTag, this.$time, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C2274291DtI.LJ(this.this$0);
        if (C2274291DtI.LJ(this.this$0).isFinishing()) {
            return Unit.INSTANCE;
        }
        String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f117744);
        Intrinsics.checkNotNull(string);
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), string);
        this.this$0.s0(this.$bizTag, true);
        return Unit.INSTANCE;
    }
}

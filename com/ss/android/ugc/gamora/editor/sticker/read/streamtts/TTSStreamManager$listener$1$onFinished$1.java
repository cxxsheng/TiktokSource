package com.ss.android.ugc.gamora.editor.sticker.read.streamtts;

import X.InterfaceC1101350eeo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.read.streamtts.TTSStreamManager$listener$1$onFinished$1", f = "TTSStreamManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class TTSStreamManager$listener$1$onFinished$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $filePath;
    public final /* synthetic */ String $taskId;
    public int label;
    public final /* synthetic */ TTSStreamManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTSStreamManager$listener$1$onFinished$1(TTSStreamManager tTSStreamManager, String str, String str2, Continuation<? super TTSStreamManager$listener$1$onFinished$1> continuation) {
        super(2, continuation);
        this.this$0 = tTSStreamManager;
        this.$filePath = str;
        this.$taskId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TTSStreamManager$listener$1$onFinished$1(this.this$0, this.$filePath, this.$taskId, continuation);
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
            TTSStreamManager tTSStreamManager = this.this$0;
            InterfaceC1101350eeo interfaceC1101350eeo = tTSStreamManager.LJ;
            if (interfaceC1101350eeo != null) {
                interfaceC1101350eeo.LIZIZ(tTSStreamManager.LIZIZ, this.$filePath, "", this.$taskId, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

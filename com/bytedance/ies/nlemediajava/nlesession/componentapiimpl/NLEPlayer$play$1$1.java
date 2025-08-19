package com.bytedance.ies.nlemediajava.nlesession.componentapiimpl;

import com.bytedance.ies.nle.editor_jni.NLEMonitor;
import com.ss.android.vesdk.VEEditor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.ies.nlemediajava.nlesession.componentapiimpl.NLEPlayer$play$1$1", f = "NLEPlayer.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class NLEPlayer$play$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $ret;
    public final /* synthetic */ VEEditor $veEditor;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEPlayer$play$1$1(VEEditor vEEditor, int i, Continuation<? super NLEPlayer$play$1$1> continuation) {
        super(2, continuation);
        this.$veEditor = vEEditor;
        this.$ret = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NLEPlayer$play$1$1(this.$veEditor, this.$ret, continuation);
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
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.$veEditor.getState() == VEEditor.VEState.STARTED) {
            NLEMonitor.LIZ().onEvent("nle_media_play_fps", this.$ret, "", (long) this.$veEditor.getPlayFps());
        }
        return Unit.INSTANCE;
    }
}

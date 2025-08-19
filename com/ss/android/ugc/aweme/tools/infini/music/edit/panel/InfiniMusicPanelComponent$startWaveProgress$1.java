package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C723090SHw;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS45S0100100_17;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent$startWaveProgress$1", f = "InfiniMusicPanelComponent.kt", i = {}, l = {1239}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniMusicPanelComponent$startWaveProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InfiniMusicPanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMusicPanelComponent$startWaveProgress$1(InfiniMusicPanelComponent infiniMusicPanelComponent, Continuation<? super InfiniMusicPanelComponent$startWaveProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniMusicPanelComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniMusicPanelComponent$startWaveProgress$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objBoxLong;
        C723090SHw musicInfo;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            long jLLJILLL = this.this$0.N0().LLJILLL();
            long j = 0;
            if (this.this$0.c1() && (musicInfo = this.this$0.vd0().getData().getAudioData().getMusicInfo()) != null && (infiniMusicPlayInfo = musicInfo.LIZJ) != null) {
                j = infiniMusicPlayInfo.LIZ;
            }
            long j2 = jLLJILLL - j;
            C723090SHw musicInfo2 = this.this$0.vd0().getData().getAudioData().getMusicInfo();
            if (musicInfo2 != null) {
                InfiniMusicPanelComponent infiniMusicPanelComponent = this.this$0;
                InfiniMusicPlayInfo infiniMusicPlayInfo2 = musicInfo2.LIZJ;
                if (infiniMusicPlayInfo2.LIZJ && infiniMusicPlayInfo2.LIZIZ < infiniMusicPanelComponent.getPlayDuration()) {
                    objBoxLong = Boxing.boxLong(infiniMusicPanelComponent.getPlayDuration());
                } else {
                    objBoxLong = Boxing.boxInt(musicInfo2.LIZ.duration);
                }
            } else {
                objBoxLong = Boxing.boxLong(this.this$0.getPlayDuration());
            }
            this.this$0.setState(new ALambdaS45S0100100_17(j2, objBoxLong, 4));
            this.label = 1;
        } while (DelayKt.delay(50L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}

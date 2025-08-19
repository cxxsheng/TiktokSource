package com.ss.ugc.android.editor.track.fuctiontrack.audio;

import X.C522840KVr;
import X.C721270SAw;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView$updateMusicWave$1", f = "AudioItemHolder.kt", i = {}, l = {316}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AudioItemView$updateMusicWave$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NLETrackSlot $slot;
    public final /* synthetic */ long $start;
    public int label;
    public final /* synthetic */ AudioItemView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioItemView$updateMusicWave$1(AudioItemView audioItemView, NLETrackSlot nLETrackSlot, long j, Continuation<? super AudioItemView$updateMusicWave$1> continuation) {
        super(2, continuation);
        this.this$0 = audioItemView;
        this.$slot = nLETrackSlot;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AudioItemView$updateMusicWave$1(this.this$0, this.$slot, this.$start, continuation);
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
            AudioItemView audioItemView = this.this$0;
            NLETrackSlot nLETrackSlot = this.$slot;
            audioItemView.getClass();
            int iLJIIIZ = AudioItemView.LJIIIZ(nLETrackSlot);
            String strLJ = this.$slot.LJJLIIIJILLIZJL().getResource().LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
            this.label = 1;
            obj = C522840KVr.LIZIZ(iLJIIIZ, strLJ, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        float[] fArr = (float[]) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timeCost ");
        sb.append(System.currentTimeMillis() - this.$start);
        C721270SAw.LIZIZ("getWave", StringBuilderCache.release(sb));
        AudioItemView audioItemView2 = this.this$0;
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            audioItemView2.getAllWavePoints().add(new Pair<>(Boxing.boxLong(i3 * 33), Boxing.boxFloat(fArr[i2])));
            i2++;
            i3++;
        }
        this.this$0.requestLayout();
        this.this$0.postInvalidate();
        return Unit.INSTANCE;
    }
}

package com.ss.ugc.android.editor.track.fuctiontrack.audio;

import X.C522840KVr;
import X.C726130STo;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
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

@DebugMetadata(c = "com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemViewNew$updateUnionMusicWaveNormal$1$1", f = "AudioItemViewNew.kt", i = {0, 0, 0}, l = {135}, m = "invokeSuspend", n = {"pointStartIndex", "pointClipStartIndex", "pointClipEndIndex"}, s = {"F$0", "I$0", "I$1"})
/* loaded from: classes6.dex */
public final class AudioItemViewNew$updateUnionMusicWaveNormal$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NLESegmentAudio $audioSegment;
    public final /* synthetic */ String $resFile;
    public final /* synthetic */ NLETrackSlot $slot;
    public final /* synthetic */ long $unionStartTime;
    public float F$0;
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C726130STo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioItemViewNew$updateUnionMusicWaveNormal$1$1(String str, NLETrackSlot nLETrackSlot, long j, NLESegmentAudio nLESegmentAudio, C726130STo c726130STo, Continuation<? super AudioItemViewNew$updateUnionMusicWaveNormal$1$1> continuation) {
        super(2, continuation);
        this.$resFile = str;
        this.$slot = nLETrackSlot;
        this.$unionStartTime = j;
        this.$audioSegment = nLESegmentAudio;
        this.this$0 = c726130STo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AudioItemViewNew$updateUnionMusicWaveNormal$1$1(this.$resFile, this.$slot, this.$unionStartTime, this.$audioSegment, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C726130STo c726130STo;
        float fRint;
        int iRint;
        int iRint2;
        NLETrackSlot nLETrackSlot;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                iRint2 = this.I$1;
                iRint = this.I$0;
                fRint = this.F$0;
                c726130STo = (C726130STo) this.L$1;
                Object obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
                nLETrackSlot = obj2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            String audioPath = this.$resFile;
            Intrinsics.checkNotNull(audioPath);
            Intrinsics.checkNotNullParameter(audioPath, "audioPath");
            if (VEUtils.getAudioFileInfo(audioPath) != null) {
                NLETrackSlot nLETrackSlot2 = this.$slot;
                long j = this.$unionStartTime;
                NLESegmentAudio nLESegmentAudio = this.$audioSegment;
                c726130STo = this.this$0;
                long jLJIIJJI = nLETrackSlot2.LJIIJJI() - j;
                long j2 = 1000;
                fRint = (float) Math.rint((jLJIIJJI / j2) / 33.0f);
                float f = 33;
                iRint = (int) Math.rint(((nLESegmentAudio.getTimeClipStart() / j2) / c726130STo.getSpeed()) / f);
                iRint2 = (int) Math.rint(((nLESegmentAudio.getTimeClipEnd() / j2) / c726130STo.getSpeed()) / f);
                String strLJ = nLETrackSlot2.LJJLIIIJILLIZJL().getResource().LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                int speed = ((int) ((r6.duration / 33) / c726130STo.getSpeed())) + 1;
                this.L$0 = nLETrackSlot2;
                this.L$1 = c726130STo;
                this.F$0 = fRint;
                this.I$0 = iRint;
                this.I$1 = iRint2;
                this.label = 1;
                obj = C522840KVr.LIZIZ(speed, strLJ, this);
                nLETrackSlot = nLETrackSlot2;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        float[] fArr = (float[]) obj;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c726130STo.V;
        Object arrayList = linkedHashMap.get(nLETrackSlot);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(nLETrackSlot, arrayList);
        }
        List list = (List) arrayList;
        if (iRint <= iRint2) {
            int i2 = iRint;
            while (true) {
                if (i2 >= 0 && i2 < fArr.length) {
                    list.add(new Pair(Boxing.boxLong(((long) ((i2 + fRint) - iRint)) * 33), Boxing.boxFloat(fArr[i2])));
                }
                if (i2 == iRint2) {
                    break;
                }
                i2++;
            }
        }
        c726130STo.requestLayout();
        c726130STo.postInvalidate();
        return Unit.INSTANCE;
    }
}

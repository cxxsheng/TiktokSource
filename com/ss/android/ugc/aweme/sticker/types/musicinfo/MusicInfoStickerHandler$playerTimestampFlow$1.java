package com.ss.android.ugc.aweme.sticker.types.musicinfo;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$playerTimestampFlow$1", f = "MusicInfoStickerHandler.kt", i = {0, 1}, l = {181, 183}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes54.dex */
public final class MusicInfoStickerHandler$playerTimestampFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super Pair<? extends Duration, ? extends Duration>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Integer> $curMusicPlayTime;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicInfoStickerHandler$playerTimestampFlow$1(Function0<Integer> function0, Continuation<? super MusicInfoStickerHandler$playerTimestampFlow$1> continuation) {
        super(2, continuation);
        this.$curMusicPlayTime = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MusicInfoStickerHandler$playerTimestampFlow$1 musicInfoStickerHandler$playerTimestampFlow$1 = new MusicInfoStickerHandler$playerTimestampFlow$1(this.$curMusicPlayTime, continuation);
        musicInfoStickerHandler$playerTimestampFlow$1.L$0 = obj;
        return musicInfoStickerHandler$playerTimestampFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Pair<? extends Duration, ? extends Duration>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Pair<Duration, Duration>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Pair<Duration, Duration>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x005b -> B:7:0x0015). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r5 = 2
            r4 = 1
            if (r0 == 0) goto L5e
            if (r0 == r4) goto L4a
            if (r0 != r5) goto L66
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r9)
        L15:
            kotlin.jvm.functions.Function0<java.lang.Integer> r1 = r8.$curMusicPlayTime
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            int r2 = r1.intValue()
            if (r2 < 0) goto L51
            kotlin.time.Duration$Companion r1 = kotlin.time.Duration.Companion
            kotlin.time.DurationUnit r7 = kotlin.time.DurationUnit.MILLISECONDS
            long r1 = kotlin.time.DurationKt.toDuration(r2, r7)
            kotlin.time.Duration r3 = kotlin.time.Duration.m3339boximpl(r1)
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = kotlin.time.DurationKt.toDuration(r1, r7)
            kotlin.time.Duration r1 = kotlin.time.Duration.m3339boximpl(r1)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r3, r1)
            r8.L$0 = r0
            r8.label = r4
            java.lang.Object r1 = r0.emit(r1, r8)
            if (r1 != r6) goto L51
            return r6
        L4a:
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r9)
        L51:
            r8.L$0 = r0
            r8.label = r5
            r1 = 50
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r1, r8)
            if (r1 != r6) goto L15
            return r6
        L5e:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            goto L15
        L66:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$playerTimestampFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

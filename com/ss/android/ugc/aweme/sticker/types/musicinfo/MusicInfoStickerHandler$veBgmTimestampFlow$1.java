package com.ss.android.ugc.aweme.sticker.types.musicinfo;

import X.C2320661Flt;
import X.InterfaceC688790QtG;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEInfo;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$veBgmTimestampFlow$1", f = "MusicInfoStickerHandler.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class MusicInfoStickerHandler$veBgmTimestampFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super Pair<? extends Duration, ? extends Duration>>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MusicInfoStickerHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicInfoStickerHandler$veBgmTimestampFlow$1(MusicInfoStickerHandler musicInfoStickerHandler, Continuation<? super MusicInfoStickerHandler$veBgmTimestampFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = musicInfoStickerHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MusicInfoStickerHandler$veBgmTimestampFlow$1 musicInfoStickerHandler$veBgmTimestampFlow$1 = new MusicInfoStickerHandler$veBgmTimestampFlow$1(this.this$0, continuation);
        musicInfoStickerHandler$veBgmTimestampFlow$1.L$0 = obj;
        return musicInfoStickerHandler$veBgmTimestampFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super Pair<? extends Duration, ? extends Duration>> producerScope, Continuation<? super Unit> continuation) {
        return invoke2((ProducerScope<? super Pair<Duration, Duration>>) producerScope, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProducerScope<? super Pair<Duration, Duration>> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0QtG, X.1Flt] */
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
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            ?? r3 = new InterfaceC688790QtG() { // from class: X.1Flt
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i2, int i3, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i2, i3, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i2, int i3, float f, String str) {
                    if (i2 == VEInfo.TE_INFO_RECORD_RECORDING_BGM_TIMESTAMP) {
                        ProducerScope<Pair<Duration, Duration>> producerScope2 = producerScope;
                        Duration.Companion companion = Duration.Companion;
                        ChannelResult.m3534isSuccessimpl(producerScope2.mo3514trySendJP2dKIU(TuplesKt.to(Duration.m3339boximpl(DurationKt.toDuration(i3, DurationUnit.MICROSECONDS)), Duration.m3339boximpl(DurationKt.toDuration(System.currentTimeMillis(), DurationUnit.MILLISECONDS)))));
                    }
                }
            };
            this.this$0.f.getRecordCallbackRegistry().LJIIIIZZ(r3);
            ALambdaS562S0200000_37 aLambdaS562S0200000_37 = new ALambdaS562S0200000_37(this.this$0, (C2320661Flt) r3, 106);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aLambdaS562S0200000_37, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

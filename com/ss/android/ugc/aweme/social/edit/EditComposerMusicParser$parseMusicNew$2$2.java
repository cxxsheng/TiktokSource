package com.ss.android.ugc.aweme.social.edit;

import X.C2268221DjV;
import X.C415120G9j;
import X.C432030Gq6;
import X.C432040Gq7;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import com.ss.ugc.aweme.music.MusicType;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$parseMusicNew$2$2", f = "EditComposerMusicParser.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditComposerMusicParser$parseMusicNew$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<C432040Gq7> $continuation;
    public Object L$0;
    public int label;
    public final /* synthetic */ EditComposerMusicParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerMusicParser$parseMusicNew$2$2(Continuation<? super C432040Gq7> continuation, EditComposerMusicParser editComposerMusicParser, Continuation<? super EditComposerMusicParser$parseMusicNew$2$2> continuation2) {
        super(2, continuation2);
        this.$continuation = continuation;
        this.this$0 = editComposerMusicParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerMusicParser$parseMusicNew$2$2(this.$continuation, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Continuation<C432040Gq7> continuation;
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                continuation = (Continuation) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            continuation = this.$continuation;
            EditComposerMusicParser editComposerMusicParser = this.this$0;
            this.L$0 = continuation;
            this.label = 1;
            editComposerMusicParser.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            MusicType musicType = editComposerMusicParser.LIZIZ.getMusicType();
            if (musicType != null && C432030Gq6.LIZ[musicType.ordinal()] == 1) {
                i = 2;
            } else {
                i = 0;
            }
            C2268221DjV.LIZ().LJLJLLL().LJJJJL(i, null, null).take(1L).map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(388), 7)).flatMap(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(editComposerMusicParser, 589), 7)).timeout(20L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load music time out"))).subscribeOn(Schedulers.io()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(safeContinuation, (Continuation<? super C415120G9j>) 590), 59), new AConsumerS97S0100000_9((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$loadHotMusicNew$2$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Continuation<C432040Gq7> continuation2 = safeContinuation;
                    Intrinsics.checkNotNull(th2);
                    Object objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                    continuation2.resumeWith(objCreateFailure);
                    return Unit.INSTANCE;
                }
            }, 59));
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.m1866constructorimpl(obj);
        continuation.resumeWith(obj);
        return Unit.INSTANCE;
    }
}

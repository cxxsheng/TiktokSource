package com.ss.android.ugc.aweme.tools.music;

import X.C415120G9j;
import Y.AConsumerS97S0100000_9;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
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
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicValidAndIfNeedChange$1$musicJob$1", f = "MusicServiceImpl.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MusicServiceImpl$checkMusicValidAndIfNeedChange$1$musicJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AVMusic>, Object> {
    public final /* synthetic */ VideoPublishEditModel $model;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ MusicServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicServiceImpl$checkMusicValidAndIfNeedChange$1$musicJob$1(VideoPublishEditModel videoPublishEditModel, MusicServiceImpl musicServiceImpl, Continuation<? super MusicServiceImpl$checkMusicValidAndIfNeedChange$1$musicJob$1> continuation) {
        super(2, continuation);
        this.$model = videoPublishEditModel;
        this.this$0 = musicServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicServiceImpl$checkMusicValidAndIfNeedChange$1$musicJob$1(this.$model, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AVMusic> continuation) {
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
            VideoPublishEditModel videoPublishEditModel = this.$model;
            MusicServiceImpl musicServiceImpl = this.this$0;
            this.L$0 = videoPublishEditModel;
            this.L$1 = musicServiceImpl;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            String str = videoPublishEditModel.musicId;
            if (str != null && str.length() != 0) {
                String musicId = videoPublishEditModel.musicId;
                Intrinsics.checkNotNullExpressionValue(musicId, "musicId");
                musicServiceImpl.queryMusicById(musicId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(safeContinuation, (Continuation<? super C415120G9j>) 1007), 95), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(safeContinuation, (Continuation<? super C415120G9j>) 1008), 95));
            } else {
                Result.m1866constructorimpl(null);
                safeContinuation.resumeWith(null);
            }
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}

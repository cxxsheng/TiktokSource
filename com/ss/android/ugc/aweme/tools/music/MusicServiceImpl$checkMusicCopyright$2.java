package com.ss.android.ugc.aweme.tools.music;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicCopyright$2", f = "MusicServiceImpl.kt", i = {}, l = {440}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MusicServiceImpl$checkMusicCopyright$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, String, Unit> $clearMusic;
    public final /* synthetic */ VideoPublishEditModel $model;
    public final /* synthetic */ Function1<String, Unit> $onMusicInvalid;
    public int label;
    public final /* synthetic */ MusicServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MusicServiceImpl$checkMusicCopyright$2(MusicServiceImpl musicServiceImpl, VideoPublishEditModel videoPublishEditModel, Function2<? super Boolean, ? super String, Unit> function2, Function1<? super String, Unit> function1, Continuation<? super MusicServiceImpl$checkMusicCopyright$2> continuation) {
        super(2, continuation);
        this.this$0 = musicServiceImpl;
        this.$model = videoPublishEditModel;
        this.$clearMusic = function2;
        this.$onMusicInvalid = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicServiceImpl$checkMusicCopyright$2(this.this$0, this.$model, this.$clearMusic, this.$onMusicInvalid, continuation);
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
            MusicServiceImpl musicServiceImpl = this.this$0;
            String str = this.$model.musicId;
            this.label = 1;
            obj = musicServiceImpl.LJJL(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            this.$clearMusic.invoke(Boxing.boxBoolean(false), this.$model.musicId);
            Function1<String, Unit> function1 = this.$onMusicInvalid;
            String musicId = this.$model.musicId;
            Intrinsics.checkNotNullExpressionValue(musicId, "musicId");
            function1.invoke(musicId);
        }
        return Unit.INSTANCE;
    }
}

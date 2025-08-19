package com.ss.android.ugc.aweme.tools.music;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicCopyright$1", f = "MusicServiceImpl.kt", i = {0, 0, 0, 1}, l = {419, 426}, m = "invokeSuspend", n = {"invalidMusicCount", "music", "index$iv", "invalidMusicCount"}, s = {"L$0", "L$4", "I$0", "L$0"})
/* loaded from: classes2.dex */
public final class MusicServiceImpl$checkMusicCopyright$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, String, Unit> $clearMusic;
    public final /* synthetic */ VideoPublishEditModel $model;
    public final /* synthetic */ Function1<String, Unit> $onMusicInvalid;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ MusicServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MusicServiceImpl$checkMusicCopyright$1(VideoPublishEditModel videoPublishEditModel, MusicServiceImpl musicServiceImpl, Function2<? super Boolean, ? super String, Unit> function2, Function1<? super String, Unit> function1, Continuation<? super MusicServiceImpl$checkMusicCopyright$1> continuation) {
        super(2, continuation);
        this.$model = videoPublishEditModel;
        this.this$0 = musicServiceImpl;
        this.$clearMusic = function2;
        this.$onMusicInvalid = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicServiceImpl$checkMusicCopyright$1(this.$model, this.this$0, this.$clearMusic, this.$onMusicInvalid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0087 -> B:29:0x00a3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicCopyright$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.ss.android.ugc.aweme.tools.music;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkInfiniMusicValid$1", f = "MusicServiceImpl.kt", i = {0, 1}, l = {580, 581}, m = "invokeSuspend", n = {"detectSuccessJob", "music"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class MusicServiceImpl$checkInfiniMusicValid$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, String, Unit> $clearMusic;
    public final /* synthetic */ AVMusic $curMusic;
    public final /* synthetic */ Function0<Unit> $finished;
    public final /* synthetic */ Function1<List<String>, Unit> $musicChange;
    public final /* synthetic */ Function0<Unit> $musicInvalid;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MusicServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MusicServiceImpl$checkInfiniMusicValid$1(AVMusic aVMusic, Function2<? super Boolean, ? super String, Unit> function2, MusicServiceImpl musicServiceImpl, Function0<Unit> function0, Function0<Unit> function02, Function1<? super List<String>, Unit> function1, Continuation<? super MusicServiceImpl$checkInfiniMusicValid$1> continuation) {
        super(2, continuation);
        this.$curMusic = aVMusic;
        this.$clearMusic = function2;
        this.this$0 = musicServiceImpl;
        this.$musicInvalid = function0;
        this.$finished = function02;
        this.$musicChange = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MusicServiceImpl$checkInfiniMusicValid$1 musicServiceImpl$checkInfiniMusicValid$1 = new MusicServiceImpl$checkInfiniMusicValid$1(this.$curMusic, this.$clearMusic, this.this$0, this.$musicInvalid, this.$finished, this.$musicChange, continuation);
        musicServiceImpl$checkInfiniMusicValid$1.L$0 = obj;
        return musicServiceImpl$checkInfiniMusicValid$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkInfiniMusicValid$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

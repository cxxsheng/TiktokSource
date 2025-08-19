package com.ss.android.ugc.aweme.tools.music;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicValidAndIfNeedChange$1", f = "MusicServiceImpl.kt", i = {0, 1}, l = {527, 528}, m = "invokeSuspend", n = {"detectSuccessJob", "music"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class MusicServiceImpl$checkMusicValidAndIfNeedChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $clearMusic;
    public final /* synthetic */ VideoPublishEditModel $model;
    public final /* synthetic */ Function2<AVMusic, String, Unit> $musicChange;
    public final /* synthetic */ Function0<Unit> $musicInvalid;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MusicServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MusicServiceImpl$checkMusicValidAndIfNeedChange$1(Function2<? super AVMusic, ? super String, Unit> function2, VideoPublishEditModel videoPublishEditModel, Function0<Unit> function0, MusicServiceImpl musicServiceImpl, Function0<Unit> function02, Continuation<? super MusicServiceImpl$checkMusicValidAndIfNeedChange$1> continuation) {
        super(2, continuation);
        this.$musicChange = function2;
        this.$model = videoPublishEditModel;
        this.$clearMusic = function0;
        this.this$0 = musicServiceImpl;
        this.$musicInvalid = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MusicServiceImpl$checkMusicValidAndIfNeedChange$1 musicServiceImpl$checkMusicValidAndIfNeedChange$1 = new MusicServiceImpl$checkMusicValidAndIfNeedChange$1(this.$musicChange, this.$model, this.$clearMusic, this.this$0, this.$musicInvalid, continuation);
        musicServiceImpl$checkMusicValidAndIfNeedChange$1.L$0 = obj;
        return musicServiceImpl$checkMusicValidAndIfNeedChange$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r5 = 2
            r7 = 0
            r3 = 1
            if (r0 == 0) goto L77
            if (r0 == r3) goto La9
            if (r0 != r5) goto Lc1
            java.lang.Object r3 = r12.L$0
            com.ss.android.ugc.aweme.shortvideo.AVMusic r3 = (com.ss.android.ugc.aweme.shortvideo.AVMusic) r3
            kotlin.ResultKt.throwOnFailure(r13)
        L16:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
            X.0RXo r0 = X.C701690RXo.LJ()
            com.ss.android.ugc.aweme.shortvideo.AVMusic r2 = r0.LIZ
            if (r3 != 0) goto L3a
            if (r1 == 0) goto L34
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.shortvideo.AVMusic, java.lang.String, kotlin.Unit> r1 = r12.$musicChange
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r12.$model
            java.lang.String r0 = r0.getMusicPath()
            r1.invoke(r2, r0)
        L31:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L34:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r12.$clearMusic
            r0.invoke()
            goto L31
        L3a:
            com.ss.android.ugc.aweme.tools.music.MusicServiceImpl r0 = r12.this$0
            boolean r0 = r0.LJJJJLI(r3)
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.playUrl
            if (r0 == 0) goto L4a
            java.lang.String r7 = X.C414940G8r.LIZ(r0)
        L4a:
            if (r1 == 0) goto L58
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.shortvideo.AVMusic, java.lang.String, kotlin.Unit> r1 = r12.$musicChange
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r12.$model
            java.lang.String r0 = r0.getMusicPath()
            r1.invoke(r2, r0)
            goto L31
        L58:
            if (r7 == 0) goto L66
            int r0 = r7.length()
            if (r0 == 0) goto L66
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.shortvideo.AVMusic, java.lang.String, kotlin.Unit> r0 = r12.$musicChange
            r0.invoke(r3, r7)
            goto L31
        L66:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r12.$clearMusic
            r0.invoke()
            goto L31
        L6c:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r12.$clearMusic
            r0.invoke()
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r12.$musicInvalid
            r0.invoke()
            goto L31
        L77:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r6 = r12.L$0
            kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
            com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicValidAndIfNeedChange$1$musicJob$1 r9 = new com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicValidAndIfNeedChange$1$musicJob$1
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = r12.$model
            com.ss.android.ugc.aweme.tools.music.MusicServiceImpl r0 = r12.this$0
            r9.<init>(r1, r0, r7)
            r10 = 3
            r8 = r7
            r11 = r7
            kotlinx.coroutines.Deferred r2 = kotlinx.coroutines.BuildersKt.async$default(r6, r7, r8, r9, r10, r11)
            com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicValidAndIfNeedChange$1$detectSuccessJob$1 r9 = new com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicValidAndIfNeedChange$1$detectSuccessJob$1
            com.ss.android.ugc.aweme.tools.music.MusicServiceImpl r1 = r12.this$0
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r12.$model
            r9.<init>(r1, r0, r7)
            r10 = 3
            r8 = r7
            r11 = r7
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r6, r7, r8, r9, r10, r11)
            r12.L$0 = r0
            r12.label = r3
            java.lang.Object r13 = r2.await(r12)
            if (r13 != r4) goto Lb0
            return r4
        La9:
            java.lang.Object r0 = r12.L$0
            kotlinx.coroutines.Deferred r0 = (kotlinx.coroutines.Deferred) r0
            kotlin.ResultKt.throwOnFailure(r13)
        Lb0:
            com.ss.android.ugc.aweme.shortvideo.AVMusic r13 = (com.ss.android.ugc.aweme.shortvideo.AVMusic) r13
            r12.L$0 = r13
            r12.label = r5
            java.lang.Object r0 = r0.await(r12)
            if (r0 != r4) goto Lbd
            return r4
        Lbd:
            r3 = r13
            r13 = r0
            goto L16
        Lc1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicValidAndIfNeedChange$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

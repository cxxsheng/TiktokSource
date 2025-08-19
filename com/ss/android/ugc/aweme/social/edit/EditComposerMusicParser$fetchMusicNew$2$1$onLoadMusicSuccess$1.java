package com.ss.android.ugc.aweme.social.edit;

import X.C1DR4;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C432040Gq7;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$fetchMusicNew$2$1$onLoadMusicSuccess$1", f = "EditComposerMusicParser.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditComposerMusicParser$fetchMusicNew$2$1$onLoadMusicSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<C432040Gq7> $continuation;
    public final /* synthetic */ AVMusic $music;
    public int label;
    public final /* synthetic */ EditComposerMusicParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerMusicParser$fetchMusicNew$2$1$onLoadMusicSuccess$1(EditComposerMusicParser editComposerMusicParser, AVMusic aVMusic, Continuation<? super C432040Gq7> continuation, Continuation<? super EditComposerMusicParser$fetchMusicNew$2$1$onLoadMusicSuccess$1> continuation2) {
        super(2, continuation2);
        this.this$0 = editComposerMusicParser;
        this.$music = aVMusic;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerMusicParser$fetchMusicNew$2$1$onLoadMusicSuccess$1(this.this$0, this.$music, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(orThrow);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(orThrow);
            EditComposerMusicParser editComposerMusicParser = this.this$0;
            final AVMusic aVMusic = this.$music;
            this.label = 1;
            editComposerMusicParser.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            final String strLJIJJLI = C2268221DjV.LIZ().LJLJLLL().LJIJJLI(aVMusic);
            if (FileUtils.LIZJ(strLJIJJLI) && new File(strLJIJJLI).length() > 0) {
                aVMusic.path = strLJIJJLI;
                C432040Gq7 c432040Gq7 = new C432040Gq7(aVMusic);
                Result.m1866constructorimpl(c432040Gq7);
                safeContinuation.resumeWith(c432040Gq7);
            } else {
                C2317371Fga.LJII.LJJJLIIL(editComposerMusicParser.LIZ, aVMusic, 6, false, new C1DR4() { // from class: X.0Gq4
                    @Override // X.C1DR4
                    public final void onProgress(int i2) {
                    }

                    @Override // X.C1DR4
                    public final void onStart() {
                    }

                    @Override // X.C1DR4
                    public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                        AVMusic aVMusic2 = aVMusic;
                        aVMusic2.path = strLJIJJLI;
                        Continuation<C432040Gq7> continuation = safeContinuation;
                        C432040Gq7 c432040Gq72 = new C432040Gq7(aVMusic2);
                        Result.m1866constructorimpl(c432040Gq72);
                        continuation.resumeWith(c432040Gq72);
                    }

                    @Override // X.C1DR4
                    public final void LIZIZ(Integer num, String str) {
                        Continuation<C432040Gq7> continuation = safeContinuation;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("errorMsg = ");
                        sb.append(str);
                        sb.append(", errorCode = ");
                        sb.append(num);
                        Object objCreateFailure = ResultKt.createFailure(new IllegalStateException(StringBuilderCache.release(sb)));
                        Result.m1866constructorimpl(objCreateFailure);
                        continuation.resumeWith(objCreateFailure);
                    }
                });
            }
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Continuation<C432040Gq7> continuation = this.$continuation;
        Result.m1866constructorimpl(orThrow);
        continuation.resumeWith(orThrow);
        return Unit.INSTANCE;
    }
}

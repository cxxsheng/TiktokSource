package com.ss.android.ugc.aweme.social.edit;

import X.C1AOH;
import X.C1G59;
import X.C2317371Fga;
import X.C432040Gq7;
import X.C530450KkS;
import X.InterfaceC1347030l34;
import com.bytedance.memoryx.StringBuilderCache;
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
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$parseMusicNew$2$1", f = "EditComposerMusicParser.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditComposerMusicParser$parseMusicNew$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<C432040Gq7> $continuation;
    public Object L$0;
    public int label;
    public final /* synthetic */ EditComposerMusicParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerMusicParser$parseMusicNew$2$1(Continuation<? super C432040Gq7> continuation, EditComposerMusicParser editComposerMusicParser, Continuation<? super EditComposerMusicParser$parseMusicNew$2$1> continuation2) {
        super(2, continuation2);
        this.$continuation = continuation;
        this.this$0 = editComposerMusicParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerMusicParser$parseMusicNew$2$1(this.$continuation, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Continuation<C432040Gq7> continuation;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                continuation = (Continuation) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            continuation = this.$continuation;
            final EditComposerMusicParser editComposerMusicParser = this.this$0;
            this.L$0 = continuation;
            this.label = 1;
            editComposerMusicParser.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            editComposerMusicParser.LIZIZ.setMusicType(null);
            String musicId = editComposerMusicParser.LIZIZ.getMusicId();
            if (musicId != null && !StringsKt__StringsKt.isBlank(musicId)) {
                C1AOH c1aoh = C2317371Fga.LJII;
                String musicId2 = editComposerMusicParser.LIZIZ.getMusicId();
                if (musicId2 == null) {
                    musicId2 = new String();
                }
                c1aoh.LJIIIIZZ(musicId2, new InterfaceC1347030l34() { // from class: com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$fetchMusicNew$2$1
                    @Override // X.InterfaceC1347030l34
                    public final void LIZ(Exception exc) {
                        String message;
                        String message2;
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(EditComposerMusicParser.class.getSimpleName());
                        sb.append(" : download music failed ");
                        if (exc != null) {
                            message = exc.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                        Continuation<C432040Gq7> continuation2 = safeContinuation;
                        if (exc == null || (message2 = exc.getMessage()) == null) {
                            message2 = "";
                        }
                        Object objCreateFailure = ResultKt.createFailure(new Throwable(message2));
                        Result.m1866constructorimpl(objCreateFailure);
                        continuation2.resumeWith(objCreateFailure);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
                    @Override // X.InterfaceC1347030l34
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic r9) {
                        /*
                            r8 = this;
                            X.0Tsv r0 = X.C2268221DjV.LIZ()
                            X.0JWz r0 = r0.getCommerceService()
                            boolean r0 = r0.shouldUseCommerceMusic()
                            if (r0 == 0) goto L17
                            r1 = 0
                            if (r9 == 0) goto L41
                            boolean r0 = r9.isCommerceMusic()
                            if (r0 != 0) goto L18
                        L17:
                            r1 = 1
                        L18:
                            if (r9 == 0) goto L41
                            if (r1 == 0) goto L41
                            X.1AOH r1 = X.C2317371Fga.LJII
                            com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser r0 = r1
                            android.content.Context r0 = r0.LIZ
                            boolean r0 = r1.LJJJJJ(r9, r0)
                            if (r0 == 0) goto L41
                            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
                            kotlinx.coroutines.CoroutineScope r2 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
                            r3 = 0
                            com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$fetchMusicNew$2$1$onLoadMusicSuccess$1 r5 = new com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$fetchMusicNew$2$1$onLoadMusicSuccess$1
                            com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser r1 = r1
                            kotlin.coroutines.Continuation<X.0Gq7> r0 = r2
                            r5.<init>(r1, r9, r0, r3)
                            r6 = 3
                            r4 = r3
                            r7 = r3
                            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
                            return
                        L41:
                            kotlin.coroutines.Continuation<X.0Gq7> r2 = r2
                            java.lang.Throwable r1 = new java.lang.Throwable
                            java.lang.String r0 = "music is null"
                            r1.<init>(r0)
                            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)
                            kotlin.Result.m1866constructorimpl(r0)
                            r2.resumeWith(r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$fetchMusicNew$2$1.LIZIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic):void");
                    }
                }, null);
            } else {
                Object objCreateFailure = ResultKt.createFailure(new Throwable("MusicParser.fetchMusic musicId is null or blank"));
                Result.m1866constructorimpl(objCreateFailure);
                safeContinuation.resumeWith(objCreateFailure);
            }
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

package com.ss.android.ugc.aweme.tools.music;

import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicCopyrightEditProInfini$1", f = "MusicServiceImpl.kt", i = {0, 0, 0}, l = {459}, m = "invokeSuspend", n = {"invalidMusicCount", "music", "index$iv"}, s = {"L$0", "L$4", "I$0"})
/* loaded from: classes2.dex */
public final class MusicServiceImpl$checkMusicCopyrightEditProInfini$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, String, Unit> $clearMusic;
    public final /* synthetic */ AdvanceEditorModel $model;
    public final /* synthetic */ Function0<Unit> $musicInvalid;
    public final /* synthetic */ Function0<Unit> $onSuccess;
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
    public MusicServiceImpl$checkMusicCopyrightEditProInfini$1(AdvanceEditorModel advanceEditorModel, Function0<Unit> function0, Function0<Unit> function02, MusicServiceImpl musicServiceImpl, Function2<? super Boolean, ? super String, Unit> function2, Continuation<? super MusicServiceImpl$checkMusicCopyrightEditProInfini$1> continuation) {
        super(2, continuation);
        this.$model = advanceEditorModel;
        this.$musicInvalid = function0;
        this.$onSuccess = function02;
        this.this$0 = musicServiceImpl;
        this.$clearMusic = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicServiceImpl$checkMusicCopyrightEditProInfini$1(this.$model, this.$musicInvalid, this.$onSuccess, this.this$0, this.$clearMusic, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0069 -> B:6:0x0024). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r4 = 1
            if (r0 == 0) goto L6c
            if (r0 != r4) goto L96
            int r8 = r10.I$0
            java.lang.Object r9 = r10.L$4
            com.ss.android.ugc.aweme.music.model.Music r9 = (com.ss.android.ugc.aweme.music.model.Music) r9
            java.lang.Object r7 = r10.L$3
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r6 = r10.L$2
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r3 = r10.L$1
            com.ss.android.ugc.aweme.tools.music.MusicServiceImpl r3 = (com.ss.android.ugc.aweme.tools.music.MusicServiceImpl) r3
            java.lang.Object r2 = r10.L$0
            kotlin.jvm.internal.Ref$IntRef r2 = (kotlin.jvm.internal.Ref.IntRef) r2
            kotlin.ResultKt.throwOnFailure(r11)
        L24:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r0 = r11.booleanValue()
            r0 = r0 ^ 1
            if (r0 == 0) goto L3f
            int r0 = r2.element
            int r0 = r0 + 1
            r2.element = r0
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            java.lang.String r0 = r9.getMid()
            r6.invoke(r1, r0)
        L3f:
            r1 = r8
        L40:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r9 = r7.next()
            int r8 = r1 + 1
            if (r1 >= 0) goto L51
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L51:
            com.ss.android.ugc.aweme.music.model.Music r9 = (com.ss.android.ugc.aweme.music.model.Music) r9
            java.lang.String r0 = r9.getMid()
            r10.L$0 = r2
            r10.L$1 = r3
            r10.L$2 = r6
            r10.L$3 = r7
            r10.L$4 = r9
            r10.I$0 = r8
            r10.label = r4
            java.lang.Object r11 = r3.LJJL(r0, r10)
            if (r11 != r5) goto L24
            return r5
        L6c:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
            r2.<init>()
            com.ss.ugc.aweme.creative.AdvanceEditorModel r0 = r10.$model
            java.util.List r0 = r0.getMusicList()
            com.ss.android.ugc.aweme.tools.music.MusicServiceImpl r3 = r10.this$0
            kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit> r6 = r10.$clearMusic
            java.util.Iterator r7 = r0.iterator()
            r1 = 0
            goto L40
        L84:
            int r0 = r2.element
            if (r0 <= 0) goto L90
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r10.$musicInvalid
            r0.invoke()
        L8d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L90:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r10.$onSuccess
            r0.invoke()
            goto L8d
        L96:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkMusicCopyrightEditProInfini$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

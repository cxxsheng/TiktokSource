package com.ss.android.ugc.aweme.tools.music;

import X.C414940G8r;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$checkInfiniMusicValid$1$detectSuccessJob$1", f = "MusicServiceImpl.kt", i = {}, l = {579}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MusicServiceImpl$checkInfiniMusicValid$1$detectSuccessJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ AVMusic $curMusic;
    public int label;
    public final /* synthetic */ MusicServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicServiceImpl$checkInfiniMusicValid$1$detectSuccessJob$1(MusicServiceImpl musicServiceImpl, AVMusic aVMusic, Continuation<? super MusicServiceImpl$checkInfiniMusicValid$1$detectSuccessJob$1> continuation) {
        super(2, continuation);
        this.this$0 = musicServiceImpl;
        this.$curMusic = aVMusic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicServiceImpl$checkInfiniMusicValid$1$detectSuccessJob$1(this.this$0, this.$curMusic, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZ;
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
            UrlModel urlModel = this.$curMusic.playUrl;
            if (urlModel != null) {
                strLIZ = C414940G8r.LIZ(urlModel);
            } else {
                strLIZ = null;
            }
            this.label = 1;
            obj = musicServiceImpl.LJJLI(strLIZ, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}

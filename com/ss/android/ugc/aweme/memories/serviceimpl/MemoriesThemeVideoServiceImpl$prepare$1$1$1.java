package com.ss.android.ugc.aweme.memories.serviceimpl;

import com.ss.android.ugc.aweme.memories.utils.IMusicDownloadHelper$MusicDownloadStatus;
import com.ss.android.ugc.aweme.memories.utils.MusicDownloadHelperImpl;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$prepare$1$1$1", f = "MemoriesThemeVideoServiceImpl.kt", i = {}, l = {373}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class MemoriesThemeVideoServiceImpl$prepare$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MemoriesThemeVideoServerInfo $it;
    public int label;
    public final /* synthetic */ MemoriesThemeVideoServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThemeVideoServiceImpl$prepare$1$1$1(MemoriesThemeVideoServiceImpl memoriesThemeVideoServiceImpl, MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo, Continuation<? super MemoriesThemeVideoServiceImpl$prepare$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = memoriesThemeVideoServiceImpl;
        this.$it = memoriesThemeVideoServerInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesThemeVideoServiceImpl$prepare$1$1$1(this.this$0, this.$it, continuation);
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
            if (this.this$0.LJ.LIZLLL(this.$it.getMusicID()) == IMusicDownloadHelper$MusicDownloadStatus.NONE) {
                MusicDownloadHelperImpl musicDownloadHelperImpl = this.this$0.LJ;
                String musicID = this.$it.getMusicID();
                this.label = 1;
                if (musicDownloadHelperImpl.LIZ(musicID, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}

package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C407880FsF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$generateChapter$2", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME}, m = "invokeSuspend", n = {"response"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$generateChapter$2 extends SuspendLambda implements Function2<C407880FsF, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<List<C407880FsF>> $responseList;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$generateChapter$2(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Ref.ObjectRef<List<C407880FsF>> objectRef, Continuation<? super GenerateSmartChapterWithFlowHelper$generateChapter$2> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
        this.$responseList = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GenerateSmartChapterWithFlowHelper$generateChapter$2 generateSmartChapterWithFlowHelper$generateChapter$2 = new GenerateSmartChapterWithFlowHelper$generateChapter$2(this.this$0, this.$responseList, continuation);
        generateSmartChapterWithFlowHelper$generateChapter$2.L$0 = obj;
        return generateSmartChapterWithFlowHelper$generateChapter$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C407880FsF c407880FsF, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c407880FsF, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        C407880FsF c407880FsF;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c407880FsF = (C407880FsF) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            c407880FsF = (C407880FsF) this.L$0;
            GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.this$0;
            int i2 = GenerateSmartChapterWithFlowHelper.LJJIIZ;
            this.L$0 = c407880FsF;
            this.label = 1;
            if (GenerateSmartChapterWithFlowHelper.LJIILJJIL(generateSmartChapterWithFlowHelper, 0, null, i2, this, 3) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (c407880FsF.LIZ() == 0) {
            this.$responseList.element.add(c407880FsF);
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response fail, code ");
        sb.append(c407880FsF.LIZ());
        throw new Throwable(StringBuilderCache.release(sb));
    }
}

package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask$getCoverPath$4$1", f = "ShareMsgTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ShareMsgTask$getCoverPath$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<String> $cont;
    public final /* synthetic */ ShareMsgParam $param;
    public final /* synthetic */ String $videoPath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareMsgTask$getCoverPath$4$1(ShareMsgParam shareMsgParam, Continuation<? super String> continuation, String str, Continuation<? super ShareMsgTask$getCoverPath$4$1> continuation2) {
        super(2, continuation2);
        this.$param = shareMsgParam;
        this.$cont = continuation;
        this.$videoPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareMsgTask$getCoverPath$4$1(this.$param, this.$cont, this.$videoPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String curCoverPath;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            VideoPublishEditModel videoPublishEditModel = this.$param.LIZ;
            if (videoPublishEditModel.isOriginTextMode()) {
                Continuation<String> continuation = this.$cont;
                String str = this.$videoPath;
                Result.m1866constructorimpl(str);
                continuation.resumeWith(str);
            } else {
                Continuation<String> continuation2 = this.$cont;
                GrootStickerModel grootStickerModel = videoPublishEditModel.grootStickerModel;
                if (grootStickerModel == null || (curCoverPath = grootStickerModel.getCurCoverPath()) == null) {
                    curCoverPath = "";
                }
                Result.m1866constructorimpl(curCoverPath);
                continuation2.resumeWith(curCoverPath);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

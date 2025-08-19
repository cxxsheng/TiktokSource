package com.ss.android.ugc.closefriends.camera.publish;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel", f = "MomentPublishViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3}, l = {776, 789, 796, 797}, m = "nleExport", n = {"this", "dir", "stickerTracks", "pngFiles", "photoFile", "width", "height", "this", "stickerTracks", "pngFiles", "textFile", "width", "height", "this", "stickerTracks", "pngFiles", "videoPath", "width", "height", "this", "stickerTracks", "pngFiles", "videoPath"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes30.dex */
public final class MomentPublishViewModel$nleExport$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MomentPublishViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPublishViewModel$nleExport$1(MomentPublishViewModel momentPublishViewModel, Continuation<? super MomentPublishViewModel$nleExport$1> continuation) {
        super(continuation);
        this.this$0 = momentPublishViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.al1(this);
    }
}

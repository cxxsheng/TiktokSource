package com.ss.android.ugc.aweme.album.check;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.check.MediaCheckHelper", f = "MediaCheckHelper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {660, 667, 690}, m = "checkMediaForReorder", n = {"this", "tarot", "tarotV2", "videoImageMixedController", "modelList", "cutSameExtraList", "mediaModel", "end", "i", "this", "tarot", "tarotV2", "videoImageMixedController", "modelList", "cutSameExtraList", "mediaModel", "end", "i", "this", "tarot", "tarotV2", "videoImageMixedController", "modelList", "cutSameExtraList", "end", "i"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"})
/* loaded from: classes9.dex */
public final class MediaCheckHelper$checkMediaForReorder$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MediaCheckHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCheckHelper$checkMediaForReorder$1(MediaCheckHelper mediaCheckHelper, Continuation<? super MediaCheckHelper$checkMediaForReorder$1> continuation) {
        super(continuation);
        this.this$0 = mediaCheckHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, null, null, 0, 0, this);
    }
}

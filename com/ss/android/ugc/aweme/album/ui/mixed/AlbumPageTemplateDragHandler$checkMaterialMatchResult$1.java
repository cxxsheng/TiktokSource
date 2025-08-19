package com.ss.android.ugc.aweme.album.ui.mixed;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.ui.mixed.AlbumPageTemplateDragHandler", f = "AlbumPageTemplateDragHandler.kt", i = {0}, l = {120}, m = "checkMaterialMatchResult$suspendImpl", n = {"time"}, s = {"J$0"})
/* loaded from: classes9.dex */
public final class AlbumPageTemplateDragHandler$checkMaterialMatchResult$1 extends ContinuationImpl {
    public long J$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AlbumPageTemplateDragHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumPageTemplateDragHandler$checkMaterialMatchResult$1(AlbumPageTemplateDragHandler albumPageTemplateDragHandler, Continuation<? super AlbumPageTemplateDragHandler$checkMaterialMatchResult$1> continuation) {
        super(continuation);
        this.this$0 = albumPageTemplateDragHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AlbumPageTemplateDragHandler.LJFF(this.this$0, 0, 0, this);
    }
}

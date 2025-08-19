package com.ss.android.ugc.aweme.album.als.livephoto;

import com.ss.android.ugc.aweme.album.als.livephoto.AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$3;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.livephoto.AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$3$1", f = "AlbumLivePhotoApi.kt", i = {}, l = {118}, m = "emit", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$3$1$emit$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$3.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$3$1$emit$1(AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$3.AnonymousClass1<? super T> anonymousClass1, Continuation<? super AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$3$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}

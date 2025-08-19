package com.ss.android.ugc.aweme.album.als.search;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent", f = "AlbumSearchComponent.kt", i = {0, 0, 0, 0, 0}, l = {601}, m = "albumSearch", n = {"this", "searchData", "input", "cancelFlag", "startTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes9.dex */
public final class AlbumSearchComponent$albumSearch$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AlbumSearchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchComponent$albumSearch$1(AlbumSearchComponent albumSearchComponent, Continuation<? super AlbumSearchComponent$albumSearch$1> continuation) {
        super(continuation);
        this.this$0 = albumSearchComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.s0(null, this);
    }
}

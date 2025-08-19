package com.ss.android.ugc.aweme.im.picker.data.repository;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository", f = "SegmentRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9}, l = {156, 182, 183, 184, 201, 204, 206, 208, 265, 220}, m = "loadOrSearch-5dDjBWM", n = {"this", "keyword", "cursor", "canLoadSearchMore", "onLoadSearchFinish", "fullRawList", "fullUiList", "fullListMutex", "isSearching", "isPageLoadSearchingMore", "isSegmentLoadSearchingMore", "loadSearchLimit", "this", "cursor", "canLoadSearchMore", "onLoadSearchFinish", "fullRawList", "fullUiList", "fullListMutex", "result", "dataContext", "pageRawList", "isSegmentLoadSearchingMore", "loadSearchLimit", "this", "cursor", "canLoadSearchMore", "onLoadSearchFinish", "fullRawList", "fullUiList", "fullListMutex", "result", "dataContext", "destination$iv$iv", "element$iv$iv", "isSegmentLoadSearchingMore", "loadSearchLimit", "this", "cursor", "canLoadSearchMore", "onLoadSearchFinish", "fullRawList", "fullUiList", "fullListMutex", "result", "dataContext", "pageFilteredList", "isSegmentLoadSearchingMore", "loadSearchLimit", "this", "cursor", "canLoadSearchMore", "onLoadSearchFinish", "fullRawList", "fullUiList", "fullListMutex", "result", "dataContext", "pageSortedList", "isSegmentLoadSearchingMore", "overflow", "this", "cursor", "canLoadSearchMore", "onLoadSearchFinish", "fullRawList", "fullUiList", "fullListMutex", "result", "dataContext", "pageSortedList", "isSegmentLoadSearchingMore", "overflow", "this", "cursor", "canLoadSearchMore", "onLoadSearchFinish", "fullRawList", "fullUiList", "fullListMutex", "result", "dataContext", "pageSortedList", "destination$iv$iv", "isSegmentLoadSearchingMore", "overflow", "cursor", "canLoadSearchMore", "onLoadSearchFinish", "fullRawList", "fullUiList", "fullListMutex", "result", "pageSortedList", "pageUiList", "isSegmentLoadSearchingMore", "overflow", "cursor", "canLoadSearchMore", "onLoadSearchFinish", "fullRawList", "fullUiList", "result", "pageSortedList", "pageUiList", "$this$withLock_u24default$iv", "isSegmentLoadSearchingMore", "overflow", "pageUiList"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "L$0"})
/* loaded from: classes6.dex */
public final class SegmentRepository$loadOrSearch$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$11;
    public Object L$12;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public boolean Z$0;
    public boolean Z$1;
    public boolean Z$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SegmentRepository<DataType> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentRepository$loadOrSearch$1(SegmentRepository<DataType> segmentRepository, Continuation<? super SegmentRepository$loadOrSearch$1> continuation) {
        super(continuation);
        this.this$0 = segmentRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJI = this.this$0.LJI(false, null, false, false, 0, 0, null, null, null, null, null, null, null, this);
        return objLJI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJI : Result.m1865boximpl(objLJI);
    }
}

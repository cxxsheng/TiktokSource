package com.ss.android.ugc.aweme.feed.presenter;

import com.ss.android.ugc.aweme.o.c2feed.core.utils.FixSizeExpirationLinkedList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedErrorList extends FixSizeExpirationLinkedList<FeedApiErrorData> {
    public final int capacity;
    public final long expirationTime;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.utils.FixSizeExpirationLinkedList, java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(FeedApiErrorData element) {
        Intrinsics.checkNotNullParameter(element, "element");
        FeedApiErrorData feedApiErrorDataFind = find(element);
        if (feedApiErrorDataFind != null) {
            Object objFirst = CollectionsKt___CollectionsKt.first(element.getErrorCodeList());
            Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
            feedApiErrorDataFind.addErrorCode(((Number) objFirst).intValue());
            Object objFirst2 = CollectionsKt___CollectionsKt.first(element.getErrorMsgList());
            Intrinsics.checkNotNullExpressionValue(objFirst2, "first(...)");
            feedApiErrorDataFind.addErrorMsg((String) objFirst2);
            feedApiErrorDataFind.setCreateTime(element.getCreateTime());
            feedApiErrorDataFind.setProvider(element.getProvider());
            return true;
        }
        return super.add((FeedErrorList) element);
    }

    public FeedErrorList(int i, long j) {
        super(i, j);
        this.capacity = i;
        this.expirationTime = j;
    }
}

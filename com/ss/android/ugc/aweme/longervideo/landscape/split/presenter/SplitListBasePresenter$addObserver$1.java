package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter$addObserver$1", f = "SplitListBasePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SplitListBasePresenter$addObserver$1 extends SuspendLambda implements Function2<EzPagingEvent.Success<LandscapeFeedItem>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SplitListBasePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitListBasePresenter$addObserver$1(SplitListBasePresenter splitListBasePresenter, Continuation<? super SplitListBasePresenter$addObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = splitListBasePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SplitListBasePresenter$addObserver$1 splitListBasePresenter$addObserver$1 = new SplitListBasePresenter$addObserver$1(this.this$0, continuation);
        splitListBasePresenter$addObserver$1.L$0 = obj;
        return splitListBasePresenter$addObserver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EzPagingEvent.Success<LandscapeFeedItem> success, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter$addObserver$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

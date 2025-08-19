package com.ss.android.ugc.aweme.feed.cocreate;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.FeedCocreateStatusTitlePresenter", f = "FeedCocreateStatusTitlePresenter.kt", i = {0}, l = {247}, m = "produceCocreatorAvatarsBitmap", n = {"this"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class FeedCocreateStatusTitlePresenter$produceCocreatorAvatarsBitmap$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FeedCocreateStatusTitlePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCocreateStatusTitlePresenter$produceCocreatorAvatarsBitmap$1(FeedCocreateStatusTitlePresenter feedCocreateStatusTitlePresenter, Continuation<? super FeedCocreateStatusTitlePresenter$produceCocreatorAvatarsBitmap$1> continuation) {
        super(continuation);
        this.this$0 = feedCocreateStatusTitlePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJJJLI(null, null, this);
    }
}

package com.ss.android.ugc.aweme.longervideo.landscape.split.module;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.module.SpiltRelatedVideoListPresenter$requestRelatedVideoList$1", f = "SplitRelatedVideoListModule.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SpiltRelatedVideoListPresenter$requestRelatedVideoList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ LandscapeFeedItem $feedItem;
    public int label;
    public final /* synthetic */ SpiltRelatedVideoListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpiltRelatedVideoListPresenter$requestRelatedVideoList$1(SpiltRelatedVideoListPresenter spiltRelatedVideoListPresenter, String str, LandscapeFeedItem landscapeFeedItem, Aweme aweme, Continuation<? super SpiltRelatedVideoListPresenter$requestRelatedVideoList$1> continuation) {
        super(2, continuation);
        this.this$0 = spiltRelatedVideoListPresenter;
        this.$aid = str;
        this.$feedItem = landscapeFeedItem;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpiltRelatedVideoListPresenter$requestRelatedVideoList$1(this.this$0, this.$aid, this.$feedItem, this.$aweme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.module.SpiltRelatedVideoListPresenter$requestRelatedVideoList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

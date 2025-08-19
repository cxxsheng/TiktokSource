package com.ss.android.ugc.aweme.profile.tab2.fav_tab;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel", f = "FavAwemeModel.kt", i = {0, 0}, l = {268}, m = "removeFavoriteVideos", n = {"this", "set"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class FavAwemeModel$removeFavoriteVideos$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FavAwemeModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavAwemeModel$removeFavoriteVideos$1(FavAwemeModel favAwemeModel, Continuation<? super FavAwemeModel$removeFavoriteVideos$1> continuation) {
        super(continuation);
        this.this$0 = favAwemeModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJJJJL(null, this);
    }
}

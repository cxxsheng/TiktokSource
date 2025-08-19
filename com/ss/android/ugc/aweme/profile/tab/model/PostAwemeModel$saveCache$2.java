package com.ss.android.ugc.aweme.profile.tab.model;

import X.C10HR;
import X.C2262601DaR;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$saveCache$2", f = "PostAwemeModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PostAwemeModel$saveCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FeedItemList $feedItemList;
    public final /* synthetic */ C2262601DaR $requestParam;
    public int label;
    public final /* synthetic */ PostAwemeModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostAwemeModel$saveCache$2(C2262601DaR c2262601DaR, FeedItemList feedItemList, PostAwemeModel postAwemeModel, Continuation<? super PostAwemeModel$saveCache$2> continuation) {
        super(2, continuation);
        this.$requestParam = c2262601DaR;
        this.$feedItemList = feedItemList;
        this.this$0 = postAwemeModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PostAwemeModel$saveCache$2(this.$requestParam, this.$feedItemList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String uid;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$requestParam.LIZIZ;
            User user = C10HR.LIZ;
            User user2 = C10HR.LIZ;
            List<Aweme> listSubList = null;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(str, uid)) {
                C2262601DaR c2262601DaR = this.$requestParam;
                if (c2262601DaR.LJIILLIIL == 1 && c2262601DaR.LJIILJJIL == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchList() cachePostList other thread: ");
                    sb.append(ThreadMethodProxy.currentThread());
                    PandaLog.LIZLLL("PostAwemeModel", StringBuilderCache.release(sb));
                    FeedItemList feedItemList = this.$feedItemList;
                    if (feedItemList.size() > 9) {
                        List<Aweme> items = feedItemList.getItems();
                        if (items != null) {
                            listSubList = items.subList(0, 9);
                        }
                        feedItemList.setItems(listSubList);
                    }
                    PostAwemeModel postAwemeModel = this.this$0;
                    postAwemeModel.LJJJJ(feedItemList, postAwemeModel.e);
                    PandaLog.LIZLLL("PostAwemeModel", "fetchList() cachePostList other thread end");
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

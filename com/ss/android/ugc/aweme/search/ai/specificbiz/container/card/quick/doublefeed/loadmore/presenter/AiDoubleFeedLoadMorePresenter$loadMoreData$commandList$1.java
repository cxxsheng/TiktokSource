package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter;

import X.C0YYD;
import X.C1200500hEj;
import X.C1208790hS6;
import X.C261560A6t;
import X.C898510Z6o;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$loadMoreData$commandList$1", f = "AiDoubleFeedLoadMorePresenter.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class AiDoubleFeedLoadMorePresenter$loadMoreData$commandList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AiStreamCommand>>, Object> {
    public final /* synthetic */ C1208790hS6 $data;
    public final /* synthetic */ JSONArray $docList;
    public final /* synthetic */ int $offset;
    public int label;
    public final /* synthetic */ AiDoubleFeedLoadMorePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiDoubleFeedLoadMorePresenter$loadMoreData$commandList$1(C1208790hS6 c1208790hS6, int i, JSONArray jSONArray, AiDoubleFeedLoadMorePresenter aiDoubleFeedLoadMorePresenter, Continuation<? super AiDoubleFeedLoadMorePresenter$loadMoreData$commandList$1> continuation) {
        super(2, continuation);
        this.$data = c1208790hS6;
        this.$offset = i;
        this.$docList = jSONArray;
        this.this$0 = aiDoubleFeedLoadMorePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiDoubleFeedLoadMorePresenter$loadMoreData$commandList$1(this.$data, this.$offset, this.$docList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AiStreamCommand>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<AiStreamCommand>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<AiStreamCommand>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLJIIIIZZ;
        String searchId;
        String conversationId;
        String strLIZJ;
        String strLIZIZ;
        Integer numBoxInt;
        String strLIZLLL;
        String strLJI;
        Object objPostSearchAiDoubleFeedLoadMore = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ?? LIZ = 0;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objPostSearchAiDoubleFeedLoadMore);
            } else {
                ResultKt.throwOnFailure(objPostSearchAiDoubleFeedLoadMore);
                SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
                C1208790hS6 c1208790hS6 = this.$data;
                if (c1208790hS6 != null) {
                    strLJIIIIZZ = c1208790hS6.LJIIIIZZ();
                } else {
                    strLJIIIIZZ = null;
                }
                C1208790hS6 c1208790hS62 = this.$data;
                if (c1208790hS62 != null) {
                    searchId = c1208790hS62.getSearchId();
                } else {
                    searchId = null;
                }
                C1208790hS6 c1208790hS63 = this.$data;
                if (c1208790hS63 != null) {
                    conversationId = c1208790hS63.getConversationId();
                } else {
                    conversationId = null;
                }
                C1208790hS6 c1208790hS64 = this.$data;
                if (c1208790hS64 != null) {
                    strLIZJ = c1208790hS64.LIZJ();
                } else {
                    strLIZJ = null;
                }
                C1208790hS6 c1208790hS65 = this.$data;
                if (c1208790hS65 != null) {
                    strLIZIZ = c1208790hS65.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                C1208790hS6 c1208790hS66 = this.$data;
                if (c1208790hS66 != null) {
                    numBoxInt = Boxing.boxInt(c1208790hS66.LJFF());
                } else {
                    numBoxInt = null;
                }
                Integer numBoxInt2 = Boxing.boxInt(this.$offset);
                C1208790hS6 c1208790hS67 = this.$data;
                if (c1208790hS67 != null) {
                    strLIZLLL = c1208790hS67.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                JSONArray jSONArray = this.$docList;
                C1208790hS6 c1208790hS68 = this.$data;
                if (c1208790hS68 != null) {
                    strLJI = c1208790hS68.LJI();
                } else {
                    strLJI = null;
                }
                this.label = 1;
                objPostSearchAiDoubleFeedLoadMore = realApiLIZ.postSearchAiDoubleFeedLoadMore(strLJIIIIZZ, searchId, conversationId, strLIZJ, strLIZIZ, numBoxInt, numBoxInt2, strLIZLLL, jSONArray, strLJI, this);
                if (objPostSearchAiDoubleFeedLoadMore == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C261560A6t c261560A6t = (C261560A6t) objPostSearchAiDoubleFeedLoadMore;
            List<AiStreamCommand> listLIZ = c261560A6t.LIZ();
            if (listLIZ != null) {
                Iterator it = listLIZ.iterator();
                while (it.hasNext()) {
                    C898510Z6o containerInfo = ((AiStreamCommand) it.next()).getContainerInfo();
                    if (containerInfo != null) {
                        containerInfo.LJIIL();
                    }
                    C0YYD.LIZIZ(containerInfo);
                }
            }
            LIZ = c261560A6t.LIZ();
            return LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.doublefeed.loa19.pre.AiDoubleFeedLoadMorePresenter$loadMoreData$commandList$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.this$0.a;
            Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("获取loadMoreDoubleFeedCard失败: ");
            sb.append(e.getMessage());
            C1200500hEj.LJ(str, StringBuilderCache.release(sb), LIZ);
            return LIZ;
        }
    }
}

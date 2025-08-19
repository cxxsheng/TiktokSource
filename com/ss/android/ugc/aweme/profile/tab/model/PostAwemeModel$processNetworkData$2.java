package com.ss.android.ugc.aweme.profile.tab.model;

import X.C0M4Z;
import X.C1292900jdl;
import X.C2262451DaC;
import X.C2262601DaR;
import X.C566680M4h;
import X.CallableC566620M4b;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$processNetworkData$2", f = "PostAwemeModel.kt", i = {}, l = {840}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PostAwemeModel$processNetworkData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FeedItemList $feedItemList;
    public final /* synthetic */ C2262601DaR $requestParam;
    public int label;
    public final /* synthetic */ PostAwemeModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostAwemeModel$processNetworkData$2(FeedItemList feedItemList, C2262601DaR c2262601DaR, PostAwemeModel postAwemeModel, Continuation<? super PostAwemeModel$processNetworkData$2> continuation) {
        super(2, continuation);
        this.$feedItemList = feedItemList;
        this.$requestParam = c2262601DaR;
        this.this$0 = postAwemeModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PostAwemeModel$processNetworkData$2(this.$feedItemList, this.$requestParam, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String imprId;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestDataUseRxjava() subscribe: from network, list: ");
            sb.append(this.$feedItemList.size());
            PandaLog.LIZLLL("PostAwemeModel", StringBuilderCache.release(sb));
            C2262451DaC.LIZJ(this.$feedItemList, new C1292900jdl());
            C2262601DaR c2262601DaR = this.$requestParam;
            Task.call(new CallableC566620M4b(c2262601DaR.LIZ, this.$feedItemList, c2262601DaR.LIZIZ), MobClickHelper.getExecutorService());
            C0M4Z c0m4z = C0M4Z.LIZ;
            FeedItemList feedItemList = this.$feedItemList;
            c0m4z.getClass();
            C0M4Z.LIZ(feedItemList);
            C566680M4h.LIZ(this.$feedItemList, this.$requestParam.LIZIZ);
            this.$feedItemList.setFetchType(this.$requestParam.LIZ);
            List<Aweme> items = this.$feedItemList.getItems();
            if (items != null) {
                FeedItemList feedItemList2 = this.$feedItemList;
                for (Aweme aweme : items) {
                    LogPbBean logPb = feedItemList2.getLogPb();
                    if (logPb != null) {
                        imprId = logPb.getImprId();
                    } else {
                        imprId = null;
                    }
                    aweme.setRequestId(imprId);
                }
            }
            this.this$0.LJJLIIIJ(this.$feedItemList);
            PostAwemeModel postAwemeModel = this.this$0;
            C2262601DaR c2262601DaR2 = this.$requestParam;
            FeedItemList feedItemListM841clone = this.$feedItemList.m841clone();
            Intrinsics.checkNotNullExpressionValue(feedItemListM841clone, "clone(...)");
            this.label = 1;
            postAwemeModel.getClass();
            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PostAwemeModel$saveCache$2(c2262601DaR2, feedItemListM841clone, postAwemeModel, null), this);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

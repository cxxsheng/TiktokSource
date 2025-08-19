package com.ss.android.ugc.aweme.watchlater.fragment;

import X.InterfaceC1659530tB6;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterPlayPanelFragment$doLoadMoreUpwards$1", f = "WatchLaterPlayPanelFragment.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WatchLaterPlayPanelFragment$doLoadMoreUpwards$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ WatchLaterPlayPanelFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterPlayPanelFragment$doLoadMoreUpwards$1(WatchLaterPlayPanelFragment watchLaterPlayPanelFragment, Continuation<? super WatchLaterPlayPanelFragment$doLoadMoreUpwards$1> continuation) {
        super(2, continuation);
        this.this$0 = watchLaterPlayPanelFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchLaterPlayPanelFragment$doLoadMoreUpwards$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IDetailFeedContext<FeedParam> iDetailFeedContext;
        IDetailDataContext iDetailDataContextDataContext;
        InterfaceC1659530tB6 feedContextNullable;
        IFeedDataContext iFeedDataContextFeedDataContext;
        List<Aweme> listV3;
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
            this.this$0.g.LIZJ = true;
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            WatchLaterPlayPanelFragment$doLoadMoreUpwards$1$awemeList$1 watchLaterPlayPanelFragment$doLoadMoreUpwards$1$awemeList$1 = new WatchLaterPlayPanelFragment$doLoadMoreUpwards$1$awemeList$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, watchLaterPlayPanelFragment$doLoadMoreUpwards$1$awemeList$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        IDetailFeedContext<FeedParam> iDetailFeedContext2 = this.this$0.c;
        if (iDetailFeedContext2 != null && (feedContextNullable = iDetailFeedContext2.getFeedContextNullable()) != null && (iFeedDataContextFeedDataContext = feedContextNullable.feedDataContext()) != null && (listV3 = iFeedDataContextFeedDataContext.v3()) != null) {
            if (list != null) {
                Boxing.boxBoolean(list.removeAll(listV3));
                if (!list.isEmpty()) {
                    Boxing.boxBoolean(iDetailDataContextDataContext.A0("default", list));
                }
            }
        } else if (list != null) {
            if (!list.isEmpty() && (iDetailFeedContext = this.this$0.c) != null && (iDetailDataContextDataContext = iDetailFeedContext.dataContext()) != null) {
                Boxing.boxBoolean(iDetailDataContextDataContext.A0("default", list));
            }
        }
        return Unit.INSTANCE;
    }
}

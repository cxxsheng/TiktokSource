package com.ss.android.ugc.aweme.feed.presenter.handler.refresh;

import X.AbstractC1020580cYX;
import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.experiment.OpenPushReplaceApiExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class FeedDetailApiLoadHandler extends RecommendFeedFetchHandler {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedDetailApiLoadHandler$handle$2", f = "FeedDetailApiLoadHandler.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedDetailApiLoadHandler$handle$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> $chain;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$chain = interfaceC1020340cY9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeedDetailApiLoadHandler.this.new AnonymousClass2(this.$chain, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                FeedDetailApiLoadHandler feedDetailApiLoadHandler = FeedDetailApiLoadHandler.this;
                C1020630cYc c1020630cYcLIZIZ = this.$chain.LIZIZ();
                this.label = 1;
                if (feedDetailApiLoadHandler.loadDataFromDetailPrefetch(c1020630cYcLIZIZ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        OpenPushReplaceApiExp openPushReplaceApiExp = OpenPushReplaceApiExp.LIZ;
        if (((Number) OpenPushReplaceApiExp.LIZIZ.getValue()).intValue() > 0) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass2(interfaceC1020340cY9, null), 3, null);
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    public final Object loadDataFromDetailPrefetch(C1020630cYc c1020630cYc, Continuation<? super Unit> continuation) {
        Aweme aweme;
        synchronized (OpenPushReplaceApiExp.LIZ) {
            aweme = OpenPushReplaceApiExp.LIZJ;
            OpenPushReplaceApiExp.LIZJ = null;
        }
        if (aweme == null) {
            return Unit.INSTANCE;
        }
        FeedItemList feedItemList = new FeedItemList();
        ArrayList arrayList = new ArrayList();
        arrayList.add(aweme);
        feedItemList.setItems(arrayList);
        feedItemList.setLogPb(aweme.logPb);
        feedItemList.setHasMore(1);
        feedItemList.setRefreshClear(1);
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_from_boot_prefetch", true);
        C1020750cYo.LIZLLL.getClass();
        Object objEmit = c1020630cYc.LJIILIIL().emit(new C1020750cYo<>(feedItemList, null, bundle), continuation);
        if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objEmit;
        }
        return Unit.INSTANCE;
    }
}

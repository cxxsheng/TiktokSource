package com.ss.android.ugc.aweme.feed.model.insert;

import X.C0G0D;
import X.C1020750cYo;
import X.C1023370cd2;
import X.C1023390cd4;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import com.ss.android.ugc.aweme.feed.preload.refactor.FTTolerateManager;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedSuccessHandler", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarTolerateInsertHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.insert.FamiliarTolerateInsertHandler", f = "FamiliarTolerateInsertHandler.kt", i = {1}, l = {MotionEventCompat.AXIS_GENERIC_12, 48, BaseNotice.CREATOR}, m = "handle", n = {"chain"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.model.insert.FamiliarTolerateInsertHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FamiliarTolerateInsertHandler.this.handle(null, this);
        }
    }

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return C1023390cd4.LIZ;
    }

    public final void log(String str) {
        FamiliarRefactor.LIZ(FamiliarRefactor.INSTANCE, this, str);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.insert.FamiliarTolerateInsertHandler$tryAddTolerateData$2", f = "FamiliarTolerateInsertHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.model.insert.FamiliarTolerateInsertHandler$tryAddTolerateData$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> $chain;
        public final /* synthetic */ CompletableDeferred<Unit> $deferred;
        public final /* synthetic */ FamiliarFeedList $tolerateData;
        public final /* synthetic */ List<FamiliarFeed> $tolerateItems;
        public int label;
        public final /* synthetic */ FamiliarTolerateInsertHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, List<FamiliarFeed> list, FamiliarFeedList familiarFeedList, CompletableDeferred<Unit> completableDeferred, FamiliarTolerateInsertHandler familiarTolerateInsertHandler, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$chain = interfaceC1020340cY9;
            this.$tolerateItems = list;
            this.$tolerateData = familiarFeedList;
            this.$deferred = completableDeferred;
            this.this$0 = familiarTolerateInsertHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$chain, this.$tolerateItems, this.$tolerateData, this.$deferred, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C1023370cd2 c1023370cd2LJJLL;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                FTTolerateManager.LIZ(this.$chain.LIZIZ(), this.$tolerateItems, new ALambdaS907S0100000_23(this.this$0, 377));
                FamiliarFeedList familiarFeedList = this.$chain.request().LIZ;
                if (familiarFeedList != null) {
                    c1023370cd2LJJLL = familiarFeedList.LJJLL();
                } else {
                    c1023370cd2LJJLL = null;
                }
                FamiliarFeedList familiarFeedList2 = this.$tolerateData;
                if (familiarFeedList2 != null) {
                    familiarFeedList2.LJLIL(c1023370cd2LJJLL);
                }
                List<FamiliarFeed> list = this.$tolerateItems;
                if (list != null && !list.isEmpty()) {
                    Iterator<T> it = this.$tolerateItems.iterator();
                    while (it.hasNext()) {
                        AwemeService.LJIJI().LLIIIZ(((BaseFlowFeed) it.next()).getAweme());
                    }
                    this.$chain.LIZIZ().LJJIZ(this.$tolerateData, this.$tolerateItems);
                }
                CompletableDeferred<Unit> completableDeferred = this.$deferred;
                Unit unit = Unit.INSTANCE;
                completableDeferred.complete(unit);
                return unit;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object tryAddTolerateData(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        String strLIZ;
        Boolean boolBoxBoolean;
        List<FamiliarFeed> items;
        C1023370cd2 c1023370cd2LJJLL;
        C1023370cd2 c1023370cd2LJJLL2;
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList != null && (c1023370cd2LJJLL2 = familiarFeedList.LJJLL()) != null) {
            strLIZ = c1023370cd2LJJLL2.LIZ();
        } else {
            strLIZ = null;
        }
        FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList2 != null && (c1023370cd2LJJLL = familiarFeedList2.LJJLL()) != null) {
            boolBoxBoolean = Boxing.boxBoolean(c1023370cd2LJJLL.LIZLLL());
        } else {
            boolBoxBoolean = null;
        }
        FamiliarFeedList familiarFeedListLIZIZ = FTTolerateManager.LIZIZ("server_downgrade", strLIZ, C0G0D.LIZLLL(boolBoxBoolean));
        if (familiarFeedListLIZIZ != null) {
            items = familiarFeedListLIZIZ.getItems();
        } else {
            items = null;
        }
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(interfaceC1020340cY9, items, familiarFeedListLIZIZ, completableDeferredCompletableDeferred$default, this, null), 3, null);
        Object objAwait = completableDeferredCompletableDeferred$default.await(continuation);
        if (objAwait == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objAwait;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fa  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList>, com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel<X.InterfaceC1020390cYE>> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.insert.FamiliarTolerateInsertHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

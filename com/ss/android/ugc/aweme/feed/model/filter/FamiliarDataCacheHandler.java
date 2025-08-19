package com.ss.android.ugc.aweme.feed.model.filter;

import X.C1020750cYo;
import X.C1024120ceF;
import X.C1024130ceG;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import com.ss.android.ugc.aweme.feed.preload.refactor.FTTolerateManager;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedCacheProcessor#finishResponse", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarDataCacheHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCacheHandler$handle$2", f = "FamiliarDataCacheHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCacheHandler$handle$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> $chain;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$chain = interfaceC1020340cY9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$chain, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C1024120ceF.h.LJJIJIIJIL(this.$chain.LIZIZ().getData(), this.$chain.LIZIZ().getListQueryType(), -1);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        FamiliarRefactor familiarRefactor = FamiliarRefactor.INSTANCE;
        FamiliarRefactor.LIZ(familiarRefactor, this, "cache Handler");
        if (FTTolerateManager.LIZJ(interfaceC1020340cY9.request().LIZ)) {
            FamiliarRefactor.LIZ(familiarRefactor, this, "降级场景，不更新缓存");
            Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZ;
            }
            return Unit.INSTANCE;
        }
        if (ABManager.getInstance().getBooleanValue(true, "more_familiar_preload_save_opt", 31744, false) || !Intrinsics.areEqual(interfaceC1020340cY9.LIZIZ().LJJJJJL(), Boxing.boxBoolean(true))) {
            C1024130ceG.h.LJJIJIIJIL(interfaceC1020340cY9.LIZIZ().getData(), interfaceC1020340cY9.LIZIZ().getListQueryType(), -1);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass2(interfaceC1020340cY9, null), 3, null);
        }
        Object objLIZ2 = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ2;
        }
        return Unit.INSTANCE;
    }
}

package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.poi;

import X.C1002150c4o;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.poi.SearchParamsProvider_RealtimeUserActions$getPoiRealtimeUserActions$1", f = "SearchParamsProvider_RealtimeUserActions.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class SearchParamsProvider_RealtimeUserActions$getPoiRealtimeUserActions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $userRealtimeActions;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchParamsProvider_RealtimeUserActions$getPoiRealtimeUserActions$1(Ref.ObjectRef<String> objectRef, Continuation<? super SearchParamsProvider_RealtimeUserActions$getPoiRealtimeUserActions$1> continuation) {
        super(2, continuation);
        this.$userRealtimeActions = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchParamsProvider_RealtimeUserActions$getPoiRealtimeUserActions$1(this.$userRealtimeActions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<String> objectRef;
        T t2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t2 = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            NearbyPageType nearbyPageType = NearbyPageType.PAGE_GROUP_BUY;
            objectRef = this.$userRealtimeActions;
            C1002150c4o c1002150c4o = C1002150c4o.LIZIZ;
            this.L$0 = objectRef;
            this.label = 1;
            Object objLJFF = c1002150c4o.LJFF("groupon_homepage_search", nearbyPageType, this);
            t2 = objLJFF;
            if (objLJFF == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (t2 == 0) {
            t2 = "";
        }
        objectRef.element = t2;
        return Unit.INSTANCE;
    }
}

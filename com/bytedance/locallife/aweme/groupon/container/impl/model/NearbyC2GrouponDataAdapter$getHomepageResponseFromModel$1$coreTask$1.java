package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C973690bKu;
import X.C975700bO9;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$getHomepageResponseFromModel$1$coreTask$1", f = "NearbyC2GrouponDataAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2GrouponDataAdapter$getHomepageResponseFromModel$1$coreTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C973690bKu $model;
    public final /* synthetic */ NearbyPageType $pageType;
    public final /* synthetic */ C975700bO9 $params;
    public final /* synthetic */ NearbyC2HomepageResponse $response;
    public int label;
    public final /* synthetic */ NearbyC2GrouponDataAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2GrouponDataAdapter$getHomepageResponseFromModel$1$coreTask$1(NearbyC2GrouponDataAdapter nearbyC2GrouponDataAdapter, NearbyC2HomepageResponse nearbyC2HomepageResponse, C973690bKu c973690bKu, C975700bO9 c975700bO9, NearbyPageType nearbyPageType, Continuation<? super NearbyC2GrouponDataAdapter$getHomepageResponseFromModel$1$coreTask$1> continuation) {
        super(2, continuation);
        this.this$0 = nearbyC2GrouponDataAdapter;
        this.$response = nearbyC2HomepageResponse;
        this.$model = c973690bKu;
        this.$params = c975700bO9;
        this.$pageType = nearbyPageType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2GrouponDataAdapter$getHomepageResponseFromModel$1$coreTask$1(this.this$0, this.$response, this.$model, this.$params, this.$pageType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x04a8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x02ab A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 1298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$getHomepageResponseFromModel$1$coreTask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
